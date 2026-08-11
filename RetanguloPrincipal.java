class RetanguloPrincipal{
    public static void main(String[] args){
        Retangulo obRetangulo;
        double diagonal,area,altura,largura;

        obRetangulo = new Retangulo();

        obRetangulo.largura = 5;
        obRetangulo.altura = 4;
        
        area = obRetangulo.area();
        diagonal = obRetangulo.diagonal();
        altura = obRetangulo.getAltura();
        largura = obRetangulo.getLargura();

        System.out.println("Altura: "+altura);
        System.out.println("Largura: "+largura);
        System.out.println("Area: "+area);
        System.out.println("Diagonal: "+diagonal);

    }
}