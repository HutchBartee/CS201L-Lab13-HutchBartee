import java.util.*;

public class TrainInfo{
    int trainID;
    int trainCount;
    ArrayList<GroupInfo> trainGroups;

    public TrainInfo(int ID, int count, ArrayList<GroupInfo> groups){
        this.trainID = ID;
        this.trainCount = count;
        this.trainGroups = groups;
    }

    public int getTrainID(){return trainID;}
    public int getTrainCount(){return trainCount;}
    public ArrayList<GroupInfo> getTrainGroups(){return trainGroups;}

    public void setTrainID(int ID){this.trainID = ID;}
    public void setTrainCount(int count){this.trainCount = count;}
    public void setTrainGropus(ArrayList<GroupInfo> groups){this.trainGroups = groups;}

    public void printTrain(){
        String groups = "";
        ArrayList<String> lines = new ArrayList<>();
        for(GroupInfo i : trainGroups){
            String line = i.getGroupID() + "-" + i.getGroupCount();
            lines.add(line);
        }
        groups = String.join(", ", lines);
        System.out.println(String.format("%5d%8d     %-30s", trainID, trainCount, groups));
    }
}