public class Particle{//superclass of Particle, containing common attributes of all Particle
    private double mass;
    private double maxSpin;
    private double charge;
    private double spin;
    public Particle(){//empty constructor for COLLECTION OF Particle

    }
    public Particle(double maxSpin, double charge, double mass, double spin){//constructor of Particle and initialization
        this.maxSpin = maxSpin;
        this.charge = charge;
        this.mass = mass;
        this.spin = spin;
    }
    public boolean isValid(){//general version of checking whether a particle is valid
        if(mass>=0&&maxSpin/0.5 ==(int)(maxSpin/0.5)&&maxSpin>=0&&spin<=maxSpin&&spin>=-maxSpin&&(maxSpin-spin)==(int)(maxSpin-spin)){
            return true;
        }

        return false;
    }
    public boolean equals(Particle other){//general version of checking whether two particles are equal
        if(this.mass==other.mass&&this.charge==other.charge&&this.maxSpin==other.maxSpin&&this.spin==other.spin){
            return true;
        }
        return false;
    }
    public double getMaxSpin(){
        return maxSpin;
    }//accessor of maxspin
    public double getCharge(){
        return charge;
    }//accessor of charge
    public double getSpin(){
        return spin;
    }//accessor of spin
    public double getMass(){
        return mass;
    }//accessor of mass
}
