import org.example.evitarduplicados.Persona;

void main()
{
    HashSet<Persona> personaSet = new HashSet<>();

    BlockingDeque<Persona> lista= new LinkedBlockingDeque<>(123123);

    Persona personaUno = new Persona("Jorge","Nitales",67);
    Persona personaDos = new Persona("Jorge","Nitales",67);
    Persona personaTres = new Persona("Jorge","Nitales",67);
    Persona personaCuatro = new Persona("Jorge","Nitales",67);
    Persona personaCinco = new Persona("Jorge","Nitales",67);
    Persona personaSeis = new Persona("Jorge","Nitales",67);
    Persona personaSeven = new Persona("Jorge","Nitales",67);
    Persona personaSeisSeven = new Persona("Jorge","Nitales",67);

    personaSet.add(personaUno);
    personaSet.add(personaDos);
    personaSet.add(personaTres);
    personaSet.add(personaCuatro);
    personaSet.add(personaCinco);
    personaSet.add(personaSeis);
    personaSet.add(personaSeven);
    personaSet.add(personaSeisSeven);
    //=========================Duplicacion del hashSet========
    HashSet<Persona> jokerSet = new HashSet<>(personaSet);
    //========================================================
    int sizePersona = jokerSet.size();
    int contador = 0;
    jokerSet.forEach(joker -> joker.setEstatus("Cachirula"));
    while( contador < sizePersona)
    {
        jokerSet.iterator().next().setEstatus("la novia de mexico");
        contador+=1;
    }

    jokerSet.iterator().forEachRemaining(lista::offerFirst);
    IO.println("Tama;o del PERSONA "+jokerSet.size());
    IO.println("MODIFICACION DEL PERSONA");
    //IO.println(lista.stream().map(x->x.toString()).collect(Collectors.joining(",")));
    lista.stream().forEach(IO::println);





}