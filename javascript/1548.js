var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

function countAlreadyRanked(scores, size) {
  const ranking = scores.slice().sort((a, b) => b - a);
  let matches = 0;
  for (let i = 0; i < size; i++) {
    if (scores[i] === ranking[i]) matches++;
  }
  return matches;
}

const trimmed = lines.map(line => line.trim()).filter(line => line !== '');
let cursor = 0;
const testCases = parseInt(trimmed[cursor++]);
const output = [];

for (let test = 0; test < testCases; test++) {
  const size = parseInt(trimmed[cursor++]);
  const scores = trimmed[cursor++].split(' ').map(Number);
  output.push(countAlreadyRanked(scores, size));
}

console.log(output.join('\n'));
