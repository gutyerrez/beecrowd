var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

function maxAlphabetical(candidates) {
  return candidates.reduce((best, current) =>
    current.toLowerCase() > best.toLowerCase() ? current : best
  );
}

const candidates = lines
  .map(line => line.replace(/\r$/, ''))
  .filter(line => line.trim() !== '');

console.log(maxAlphabetical(candidates));
