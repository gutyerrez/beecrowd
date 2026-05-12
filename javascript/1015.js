var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const DECIMAL_PLACES = 4;

function parsePoint(line) {
  const [x, y] = line.trim().split(' ').map(Number);
  return { x, y };
}

function euclideanDistance(a, b) {
  const dx = b.x - a.x;
  const dy = b.y - a.y;
  return Math.sqrt(dx * dx + dy * dy);
}

const pointA = parsePoint(lines[0]);
const pointB = parsePoint(lines[1]);

console.log(euclideanDistance(pointA, pointB).toFixed(DECIMAL_PLACES));
