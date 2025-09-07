public class Gluon extends Boson{//subclass of Boson that have Gluon attributes
    private String colorA;
    private String colorB;
    public Gluon(int spin, String color1, String color2){//constructor of Gluon adn initialization
        super(1,0, 0, spin);//missing charge
        this.colorA = color1;
        this.colorB = color2;
    }
    public boolean isValid(){//Gluon's version of checking whether a Gluon is valid
        if(super.isValid()&&(colorA.equals("red")||colorA.equals("green")||colorA.equals("blue")||colorA.equals("antired")||colorA.equals("antiblue")||colorA.equals("antigreen"))&&(colorB.equals("red")||colorB.equals("green")||colorB.equals("blue")||colorB.equals("antired")||colorB.equals("antiblue")||colorB.equals("antigreen"))){
            return true;
        }
        return false;
    }
    public boolean equals(Particle other){//Gluon's version of checking whether Gluon is equal to another particle
        try{//if not crash, other is a Gluon
            if(super.equals(other)){
                if((this.colorA.equals(((Gluon)other).getColorA())&&this.colorB.equals(((Gluon)other).getColorB()))||(this.colorA.equals(((Gluon)other).getColorB())&&this.colorB.equals(((Gluon)other).getColorA()))){
                    return true;
                }
            }
        }
        catch(Exception e){//if not crash, other is other type of Particle
            return false;
        }
        return false;
    }
    public String getColorA(){//accessor of colorA
        return colorA;
    }
    public String getColorB(){//accessor of colorB
        return colorB;
    }
}
