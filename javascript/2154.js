var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const TERM_PATTERN = /^(\d+)x(\d+)$/;
const LINEAR_EXPONENT = 1;
const TERM_SEPARATOR = ' + ';

function differentiateTerm(term) {
  const match = term.match(TERM_PATTERN);
  if (!match) return null;
  const coefficient = parseInt(match[1]);
  const exponent = parseInt(match[2]);
  const newCoefficient = coefficient * exponent;
  const newExponent = exponent - 1;
  return newExponent === LINEAR_EXPONENT
    ? `${newCoefficient}x`
    : `${newCoefficient}x${newExponent}`;
}

function differentiatePolynomial(expression) {
  return expression
    .split(TERM_SEPARATOR)
    .map(differentiateTerm)
    .filter(term => term !== null)
    .join(TERM_SEPARATOR);
}

const trimmed = lines.map(line => line.trim()).filter(line => line !== '');
const output = [];
let cursor = 0;

while (cursor < trimmed.length) {
  const testCaseNumber = parseInt(trimmed[cursor++]);
  if (isNaN(testCaseNumber)) continue;
  if (cursor >= trimmed.length) break;
  output.push(differentiatePolynomial(trimmed[cursor++]));
}

console.log(output.join('\n'));
