void main(){

    double consumo, diasRegistrados, media, aux;

    consumo = Double.parseDouble(IO.readln("Informe o consumo diário de água (em litros): "));
    aux = consumo;
    diasRegistrados = 1;


    while (consumo != 0){
        consumo = Double.parseDouble(IO.readln("Continue informando o consumo diário de água (em litros), ao terminar digite 0 para finalizar a operação: "));
        aux = consumo + aux;
        diasRegistrados = diasRegistrados + 1;
        media = (aux / diasRegistrados);
        if (consumo == 0)
            diasRegistrados = diasRegistrados - 1;
    }

    media = (aux / diasRegistrados);


    if (media < 100.0) 
        IO.println("Consumo sustentável");
    else
        if ((media >= 100.0) && (media <= 175.0))
            IO.println("Consumo moderado");
        else
            IO.println("Consumo excessivo");


}


