public class CollectionOfParticles extends Particle{//class of list of particles that have collection's version of
    private double totalMass;
    private double totalCharge;
    private double totalSpin;
    private double totalMaxSpin;
    private int[] totalLeptonNum = {0,0,0};//[ElectronNum, MuonNum, TauNum] in total
    private int[] totalColor = {0,0,0};//[red/antired, green/antigreen, blue/antiblue] for Quark+Gluon, +1 when positive, -1 when negative
    public CollectionOfParticles(Particle[] parts){//constructor that put all attributes together as a group
        super();
        for(int i = 0;i<parts.length;i++){
            totalMass+=parts[i].getMass();
            totalCharge+=parts[i].getCharge();
            totalSpin+=parts[i].getSpin();
            totalMaxSpin+=parts[i].getMaxSpin();
            try{//is Lepton
                totalLeptonNum[0]+=((Lepton)parts[i]).getElectronNum();
            }
            catch(Exception e ){//not Lepton

            }
            try{//is Lepton
                totalLeptonNum[1]+=((Lepton)parts[i]).getMuonNum();
            }
            catch(Exception e){//not Lepton

            }
            try{//is Lepton
                totalLeptonNum[2]+=((Lepton)parts[i]).getTauNum();
            }
            catch(Exception e){//not Lepton

            }

            try{//this is Quark
                if(((Quark)parts[i]).getColor().equals("red")){
                    totalColor[0]++;
                }
                else if(((Quark)parts[i]).getColor().equals("green")){
                    totalColor[1]++;
                }
                else if(((Quark)parts[i]).getColor().equals("blue")){
                    totalColor[2]++;
                }
                else if(((Quark)parts[i]).getColor().equals("antired")){
                    totalColor[0]--;
                }
                else if(((Quark)parts[i]).getColor().equals("antigreen")){
                    totalColor[1]--;
                }
                else if(((Quark)parts[i]).getColor().equals("antiblue")){
                    totalColor[2]--;
                }
            }
            catch(Exception e){//this is not Quark

            }
            try{//this is a Gluon
                if(((Gluon)parts[i]).getColorA().equals("red")){
                    totalColor[0]++;
                }
                else if(((Quark)parts[i]).getColor().equals("green")){
                    totalColor[1]++;
                }
                else if(((Quark)parts[i]).getColor().equals("blue")){
                    totalColor[2]++;
                }
                else if(((Quark)parts[i]).getColor().equals("antired")){
                    totalColor[0]--;
                }
                else if(((Quark)parts[i]).getColor().equals("antigreen")){
                    totalColor[1]--;
                }
                else if(((Quark)parts[i]).getColor().equals("antiblue")){
                    totalColor[2]--;
                }

                if(((Gluon)parts[i]).getColorB().equals("red")){
                    totalColor[0]++;
                }
                else if(((Gluon)parts[i]).getColorB().equals("green")){
                    totalColor[1]++;
                }
                else if(((Gluon)parts[i]).getColorB().equals("blue")){
                    totalColor[2]++;
                }
                else if(((Gluon)parts[i]).getColorB().equals("antired")){
                    totalColor[0]--;
                }
                else if(((Gluon)parts[i]).getColorB().equals("antigreen")){
                    totalColor[1]--;
                }
                else if(((Gluon)parts[i]).getColorB().equals("antiblue")){
                    totalColor[2]--;
                }
            }
            catch(Exception e){//this is not a Gluon

            }
        }
//        while((totalColor[0]>0&&totalColor[1]>0&&totalColor[2]>0)||(totalColor[0]<0&&totalColor[1]<0&&totalColor[2]<0)){
//            if(totalColor[0]>0&&totalColor[1]>0&&totalColor[2]>0){//cancel (red+green+blue)
//                totalColor[0]--;
//                totalColor[1]--;
//                totalColor[2]--;
//            }
//            if(totalColor[0]<0&&totalColor[1]<0&&totalColor[2]<0){//cancel (antired+antigreen+antiblue)
//                totalColor[0]++;
//                totalColor[1]++;
//                totalColor[2]++;
//            }
//            if(totalColor[0]==0||totalColor[1]==0||totalColor[2]==0){//cannot simplify anymore
//                break;
//            }
//        }
        int temp = 0;
        if(totalColor[0]!=0){
            temp = totalColor[0];
            totalColor[0]-=temp;
            totalColor[1]-=temp;
            totalColor[2]-=temp;
        }
    }
    public boolean isValid(){//method that checks whether the collection is valid based on total color
        if(get0()==0&&get1()==0&&get2()==0){//adjust first number to 0 to help compare in same standard
            return true;
        }
        return false;

    }
    public boolean equals(CollectionOfParticles other){//method that checks whether two collection equal to each other with all attributes
//        System.out.println(1);
        if(this.totalMass==other.totalMass&&this.totalSpin==other.totalSpin&&this.totalCharge==other.totalCharge){
            System.out.println(1);
            if(this.totalColor[0]==other.get0()&&this.totalColor[1]==other.get1()&&this.totalColor[2]==other.get2()){
                System.out.println(1);
                return true;
            }

            return false;
        }
        return false;
    }
    public int get0(){//accessor method of number of red
        return totalColor[0];
    }
    public int get1(){//accessor method of number of green
        return totalColor[1];
    }
    public int get2(){//accessor method of number of blue
        return totalColor[2];
    }
    public double getTotalMass(){//accessor method of total mass
        return totalMass;
    }
    public double getTotalCharge(){//accessor method of total charge
        return totalCharge;
    }
    public double getTotalSpin(){//accessor method of total spin
        return totalCharge;
    }
    public double getTotalMaxSpin(){//accessor method of total maxSpin
        return totalMaxSpin;
    }
}