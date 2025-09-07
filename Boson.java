public class Boson extends Particle{//subclass of Particle, containing attributes of Boson
    private double charge;
    public Boson(double maxSpin, double charge, double mass, int spin){//constructor of Boson and initialization
        super(maxSpin,charge,mass,spin);
        this.charge =charge;

    }
    public boolean isValid(){//Boson's version of checking whether a Boson is valid
        if(super.getMaxSpin()==(int)super.getMaxSpin()&&super.isValid()&&(int)charge == charge){
            return true;
        }
        return false;
    }
    public boolean equals(Particle other){//Boson's version of checking whether a Boson is equal to another particle
        if(super.equals(other)){
            return true;
        }
        return false;
    }
}
