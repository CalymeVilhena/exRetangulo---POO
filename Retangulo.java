 class Retangulo {
    double largura,altura,area,diagonal;

    double area(){
        area = largura * altura;
        return area;
    }
    double diagonal(){
        diagonal = Math.sqrt((altura*altura)+(largura*largura));
        return diagonal;
    }
    double getLargura(){
        return largura;
    }
    double getAltura(){
        return altura;
    }
}



