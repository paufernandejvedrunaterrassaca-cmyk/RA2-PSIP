Activitat 06: Espera wait

1- Per què s'atura l'execució al cap d'un temps?

Es queda penjat. Com que ferReserva no mira si l'assistent ja té una reserva, un assistent que ja en té una pot demanar-ne una altra. Si no queden places fa wait() i es queda esperant, però sense deixar anar la que ja tenia. Això passa amb tots els fils fins que acaben tots esperant amb 0 places. Com que ningú pot cancel·lar, ningú fa notifyAll() i no es desperta ningú. Això és un interbloqueig (deadlock).

2- Què passa si canviem les probabilitats?

Només s'ha de tocar la condició del if dins del run() d'Assistent.

70% ferReserva i 30% cancel·lar
java
if (random.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}

Es reserva més del que es cancel·la, així que les places s'omplen de seguida i els fils es passen molt de temps esperant. El deadlock arriba bastant abans que amb el 50-50.

Sortida:

(enganxar aquí la sortida)
30% ferReserva i 70% cancel·lar
java
if (random.nextInt(100) < 30) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}

Ara passa al revés: es cancel·la més del que es reserva. Surten un munt de missatges de "reserva inexistent" i gairebé mai s'omple l'esdeveniment, així que és molt difícil que es pengi.

Sortida:

(enganxar aquí la sortida)
3-  Per què cal la llista i no val només una variable amb el nombre de reserves?

Perquè amb un número només saps quantes places hi ha ocupades, però no qui les té. Amb la llista pots comprovar si un assistent en concret té reserva, i així només pot cancel·lar el que ha reservat abans. Si fos només un enter, qualsevol podria cancel·lar sense haver reservat i els números no quadrarien. A més, sense llista no podríem treure el missatge de "reserva inexistent".