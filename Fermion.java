public class Fermion extends Particle{//subclass of Particle, containing all attributes of Fermion
    private double maxSpin;
    public Fermion(double maxSpin, double charge, double mass, double spin){//constructor of Fermion and initialization
        super(maxSpin,charge,mass,spin);
        this. maxSpin = maxSpin;
    }
    public boolean isValid(){//Fermion's version of checking whether a Fermion is valid
        if(super.isValid()&&maxSpin-(int)maxSpin==0.5){
            return true;
        }
        return false;
    }
    public boolean equals(Particle other){//Fermion's version of checking whether a Fermion is equal to another particle
        if(super.equals(other)){
            return true;
        }
        return false;
    }
}
