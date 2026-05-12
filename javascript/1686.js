var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const TERMINATOR = 0;

function manacherRadii(text) {
  const length = text.length;
  const oddRadii = new Int32Array(length);
  let left = 0;
  let right = -1;

  for (let i = 0; i < length; i++) {
    let radius = i > right ? 1 : Math.min(oddRadii[left + right - i], right - i + 1);
    while (i - radius >= 0 && i + radius < length && text[i - radius] === text[i + radius]) {
      radius++;
    }
    oddRadii[i] = radius;
    if (i + radius - 1 > right) {
      left = i - radius + 1;
      right = i + radius - 1;
    }
  }

  const evenRadii = new Int32Array(length);
  left = 0;
  right = -1;

  for (let i = 0; i < length; i++) {
    let radius = i > right ? 0 : Math.min(evenRadii[left + right - i + 1], right - i + 1);
    while (i - radius - 1 >= 0 && i + radius < length && text[i - radius - 1] === text[i + radius]) {
      radius++;
    }
    evenRadii[i] = radius;
    if (i + radius - 1 > right) {
      left = i - radius;
      right = i + radius - 1;
    }
  }

  return { oddRadii, evenRadii };
}

function largestRectangleInHistogram(heights) {
  const stack = [];
  let best = 0;

  for (let i = 0; i <= heights.length; i++) {
    const current = i === heights.length ? 0 : heights[i];
    while (stack.length > 0 && heights[stack[stack.length - 1]] >= current) {
      const top = stack.pop();
      const left = stack.length === 0 ? -1 : stack[stack.length - 1];
      const candidate = heights[top] * (i - left - 1);
      if (candidate > best) best = candidate;
    }
    stack.push(i);
  }

  return best;
}

function buildCenterLengths(length, oddRadii, evenRadii) {
  const totalCenters = 2 * length - 1;
  const maxLength = new Int32Array(totalCenters);
  for (let i = 0; i < length; i++) {
    maxLength[2 * i] = 2 * oddRadii[i] - 1;
    if (i > 0) maxLength[2 * i - 1] = 2 * evenRadii[i];
  }
  return maxLength;
}

function maxPalindromicRectangle(length, dimension, text) {
  const { oddRadii, evenRadii } = manacherRadii(text);
  const maxLength = buildCenterLengths(length, oddRadii, evenRadii);
  const totalCenters = maxLength.length;
  const step = 2 * dimension;
  const limit = Math.min(step, totalCenters);
  let answer = 0;

  for (let residue = 0; residue < limit; residue++) {
    const requiredParity = (residue + 1) & 1;
    const heights = [];
    for (let center = residue; center < totalCenters; center += step) {
      let height = Math.min(maxLength[center], dimension);
      if ((height & 1) !== requiredParity) height--;
      heights.push(height);
    }
    const candidate = largestRectangleInHistogram(heights);
    if (candidate > answer) answer = candidate;
  }

  return answer;
}

const tokens = input.trim().split(/\s+/);
const output = [];
let cursor = 0;

while (cursor < tokens.length) {
  const length = Number(tokens[cursor++]);
  const dimension = Number(tokens[cursor++]);
  if (length === TERMINATOR && dimension === TERMINATOR) break;
  output.push(String(maxPalindromicRectangle(length, dimension, tokens[cursor++])));
}

console.log(output.join('\n'));
