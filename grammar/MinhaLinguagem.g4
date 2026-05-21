grammar MinhaLinguagem;

prog: expr EOF;

expr: expr '+' term
    | term
    ;

term: NUM;

NUM: [0-9]+;
WS: [ \t\r\n]+ -> skip;