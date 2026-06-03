void main() {
    List<String> apellidos = new ArrayList<String>();
    apellidos.add("Sanchez");
    apellidos.add("Sciurano");
    apellidos.add("Miguel");
    apellidos.add("Mesa");
    apellidos.add("Collado");

    ImprimirApellidos(apellidos);
}

private static void ImprimirApellidos(List<String> apellidos){
    System.out.println("***************  Apellidos   *******************");
    for (int posicion = 0; posicion < apellidos.size(); posicion++){
        String Ape = apellidos.get(posicion);
        System.out.println("Apellido: " + Ape);

    }
}