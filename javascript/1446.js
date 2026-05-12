var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const COLOR_MODULO = 16;
const AREA_EPSILON = 1e-4;
const INSIDE_EPSILON = -1e-10;
const TERMINATOR = 0;
const AREA_DECIMAL_PLACES = 2;
const HALF_FACTOR = 2.0;

class Point {
  constructor(x, y) {
    this.x = x;
    this.y = y;
  }
}

function createTokenizer(text) {
  const tokens = text.split(/\s+/);
  let cursor = 0;
  return function next() {
    while (cursor < tokens.length && tokens[cursor] === '') cursor++;
    return cursor < tokens.length ? tokens[cursor++] : undefined;
  };
}

function polygonArea(polygon) {
  let area = 0;
  for (let i = 0; i < polygon.length; i++) {
    const j = (i + 1) % polygon.length;
    area += polygon[i].x * polygon[j].y;
    area -= polygon[j].x * polygon[i].y;
  }
  return Math.abs(area) / HALF_FACTOR;
}

function ensureCounterClockwise(polygon) {
  let signedSum = 0;
  for (let i = 0; i < polygon.length; i++) {
    const j = (i + 1) % polygon.length;
    signedSum += (polygon[j].x - polygon[i].x) * (polygon[j].y + polygon[i].y);
  }
  if (signedSum > 0) polygon.reverse();
}

function isInsideEdge(edgeStart, edgeEnd, point) {
  const cross = (edgeEnd.x - edgeStart.x) * (point.y - edgeStart.y)
              - (edgeEnd.y - edgeStart.y) * (point.x - edgeStart.x);
  return cross >= INSIDE_EPSILON;
}

function lineIntersection(a, b, c, d) {
  const denominator = (d.y - c.y) * (b.x - a.x) - (d.x - c.x) * (b.y - a.y);
  const t = ((d.x - c.x) * (a.y - c.y) - (d.y - c.y) * (a.x - c.x)) / denominator;
  return new Point(a.x + t * (b.x - a.x), a.y + t * (b.y - a.y));
}

function clipPolygon(subject, clipper) {
  if (!subject.length || !clipper.length) return [];
  let output = subject;
  for (let i = 0; i < clipper.length; i++) {
    const edgeStart = clipper[i];
    const edgeEnd = clipper[(i + 1) % clipper.length];
    const currentInput = output;
    output = [];
    if (currentInput.length === 0) break;
    let previous = currentInput[currentInput.length - 1];
    for (const vertex of currentInput) {
      if (isInsideEdge(edgeStart, edgeEnd, vertex)) {
        if (!isInsideEdge(edgeStart, edgeEnd, previous)) {
          output.push(lineIntersection(edgeStart, edgeEnd, previous, vertex));
        }
        output.push(vertex);
      } else if (isInsideEdge(edgeStart, edgeEnd, previous)) {
        output.push(lineIntersection(edgeStart, edgeEnd, previous, vertex));
      }
      previous = vertex;
    }
  }
  return output;
}

function readPolygon(next) {
  const vertexCount = parseInt(next());
  const colorCode = parseInt(next());
  const polygon = [];
  for (let i = 0; i < vertexCount; i++) {
    polygon.push(new Point(parseFloat(next()), parseFloat(next())));
  }
  ensureCounterClockwise(polygon);
  return { polygon, colorCode };
}

function accumulateColorArea(colorAreas, colorCode, area) {
  if (area < AREA_EPSILON) return;
  const key = colorCode % COLOR_MODULO;
  colorAreas[key] = (colorAreas[key] || 0) + area;
}

function sortByAreaDescThenColor(a, b) {
  if (Math.abs(a.area - b.area) > AREA_EPSILON) return b.area - a.area;
  return a.color - b.color;
}

const next = createTokenizer(input);
const output = [];
let instance = 1;

while (true) {
  const token = next();
  if (token === undefined) break;
  const firstCount = parseInt(token);
  if (firstCount === TERMINATOR) break;

  const firstColor = parseInt(next());
  const first = [];
  for (let i = 0; i < firstCount; i++) {
    first.push(new Point(parseFloat(next()), parseFloat(next())));
  }
  ensureCounterClockwise(first);

  const { polygon: second, colorCode: secondColor } = readPolygon(next);
  const { polygon: third, colorCode: thirdColor } = readPolygon(next);

  const intersection12 = clipPolygon(first, second);
  const intersection13 = clipPolygon(first, third);
  const intersection23 = clipPolygon(second, third);
  const intersection123 = clipPolygon(intersection12, third);

  const area1 = polygonArea(first);
  const area2 = polygonArea(second);
  const area3 = polygonArea(third);
  const area12 = polygonArea(intersection12);
  const area13 = polygonArea(intersection13);
  const area23 = polygonArea(intersection23);
  const area123 = polygonArea(intersection123);

  const region123 = area123;
  const region12 = Math.max(0, area12 - region123);
  const region13 = Math.max(0, area13 - region123);
  const region23 = Math.max(0, area23 - region123);
  const region1 = Math.max(0, area1 - (region12 + region13 + region123));
  const region2 = Math.max(0, area2 - (region12 + region23 + region123));
  const region3 = Math.max(0, area3 - (region13 + region23 + region123));

  const colorAreas = {};
  accumulateColorArea(colorAreas, firstColor, region1);
  accumulateColorArea(colorAreas, secondColor, region2);
  accumulateColorArea(colorAreas, thirdColor, region3);
  accumulateColorArea(colorAreas, firstColor + secondColor, region12);
  accumulateColorArea(colorAreas, firstColor + thirdColor, region13);
  accumulateColorArea(colorAreas, secondColor + thirdColor, region23);
  accumulateColorArea(colorAreas, firstColor + secondColor + thirdColor, region123);

  const ranked = Object.keys(colorAreas)
    .map(key => ({ color: parseInt(key), area: colorAreas[key] }))
    .sort(sortByAreaDescThenColor);

  output.push(`Instancia ${instance++}`);
  for (const { color, area } of ranked) {
    output.push(`${color} ${area.toFixed(AREA_DECIMAL_PLACES)}`);
  }
  output.push('');
}

console.log(output.join('\n'));
