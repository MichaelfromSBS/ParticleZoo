public class Lepton extends Fermion{//subclass of Fermion, containing all attributes of Lepton
    private int electronNum;
    private int muonNum;
    private int tauNum;
    private double charge;

    public Lepton(int charge, double mass, double spin, int electronNum, int muonNum, int tauNum){//constructor of Lepton and initialization
        super(0.5,charge,mass,spin);
        this. electronNum = electronNum;
        this.muonNum = muonNum;
        this.tauNum = tauNum;
        this.charge =charge;
    }
    public boolean isValid(){//Lepton's version of checking whether a Lepton is valid
        if(super.isValid()&&(int)charge==charge&&(electronNum==-1||electronNum==0||electronNum==1)&&(muonNum==-1||muonNum==0||muonNum==1)&&(tauNum==-1||tauNum==0||tauNum==1)){
            if((electronNum==0&&muonNum==0&&tauNum!=0)||(electronNum==0&&muonNum!=0&&tauNum==0)||(electronNum!=0&&muonNum==0&&tauNum==0)||(electronNum==0&&muonNum==0&&tauNum==0)){
                return true;
            }
        }
        return false;
    }
    public boolean equals(Particle other){//Lepton's version of checking whether a Lepton is equal to another particle
        if(super.equals(other)){
            try{
                if(this.electronNum==((Lepton)other).electronNum){//if not crash, other is a Lepton
                    if(this.electronNum==((Lepton) other).electronNum&&this.muonNum==((Lepton) other).muonNum&&this.tauNum==((Lepton) other).tauNum){
                        return true;
                    }
                }
            }
            catch(Exception e){//if crash, other is other type of particle
                if(this.electronNum==0&&this.muonNum==0&&tauNum==0){
                    return true;
                }
            }
        }
        return false;
    }
    public int getElectronNum(){//accessor of electronNum
        return electronNum;
    }
    public int getMuonNum(){//accessor of MuonNum
        return muonNum;
    }
    public int getTauNum(){//accessor of TauNum
        return tauNum;
    }
}
