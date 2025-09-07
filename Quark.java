public class Quark extends Fermion{//subclass of Fermion, containing all attributes of Quark
    private String color = "";
    private double charge;
    public Quark(double charge, double mass, double spin, String color){//constructor of Quark and initialization
        super(0.5,charge,mass,spin);
        this.color = color;
        this.charge = charge;
    }
    public boolean isValid(){//Quark's version of checking whether a Quark is valid
        if(((charge==(double)2/3||charge==-1/(double)3||charge==((double)-2)/3||charge==1/(double)3)&&super.isValid()&&(color.equals("red")||color.equals("green")||color.equals("blue")||color.equals("antired")|color.equals("antiblue")||color.equals("antigreen")))){
            return true;
        }
        return false;
    }
    public boolean equals(Particle other){//Quark's version of checking whether a Quark is equal to another particle
        try{//if not crash, other is a Quark
            if(this.color.equals(((Quark)other).color)){
                if(super.equals(other)){
                    return true;
                }
            }
        }
        catch(Exception e){//if crash, other is other type of Particle
            return false;
        }
        return false;
    }
    public String getColor(){
        return color;
    }//accessor of color
}
