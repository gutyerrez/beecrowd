var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const BINARY_PREFIX = '0b';
const MIN_SHARED_DIVISOR = 2n;
const ZERO_BIG = 0n;
const LINES_PER_PAIR = 2;

function gcdBig(a, b) {
  while (b !== ZERO_BIG) {
    const temp = b;
    b = a % b;
    a = temp;
  }
  return a;
}

function sharesNonTrivialFactor(first, second) {
  return gcdBig(first, second) >= MIN_SHARED_DIVISOR;
}

const tokens = lines.map(line => line.trim()).filter(line => line !== '');
const pairCount = parseInt(tokens[0]);
const output = [];

for (let pair = 1; pair <= pairCount; pair++) {
  const baseIndex = (pair - 1) * LINES_PER_PAIR + 1;
  const first = BigInt(BINARY_PREFIX + tokens[baseIndex]);
  const second = BigInt(BINARY_PREFIX + tokens[baseIndex + 1]);
  const message = sharesNonTrivialFactor(first, second)
    ? 'All you need is love!'
    : 'Love is not all you need!';
  output.push(`Pair #${pair}: ${message}`);
}

console.log(output.join('\n'));
