import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Complete Lab 14: My Roller Coaster");

        Queue<GroupInfo> coasterLine = new Queue<>();
        int numSeats = 0;
        String inputFile = "riders.txt";

        try(BufferedReader reader = new BufferedReader(new FileReader(inputFile))){
            String line = reader.readLine();
            numSeats = Integer.parseInt(line.trim());

            while((line = reader.readLine()) != null){
                String[] tokens = line.trim().split("\\s+");

                int groupID = Integer.parseInt(tokens[0]);
                int groupCount = Integer.parseInt(tokens[1]);

                GroupInfo group = new GroupInfo(groupID, groupCount);
                coasterLine.enqueue(group);
            }
        }
        catch(IOException e){
            System.out.println("Could not write report: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("Could not write report: " + e.getMessage());
        }
        
        int total = 0;
        int trainNum = 0;
        ArrayList<GroupInfo> trainGroups = new ArrayList<>();
        ArrayList<TrainInfo> trains = new ArrayList<>();

        while(!coasterLine.isEmpty()){
            GroupInfo nextGroup = coasterLine.peek();

            if(total + nextGroup.getGroupCount() > numSeats){
                trainNum++;
                trains.add(new TrainInfo(trainNum, total, new ArrayList<>(trainGroups)));
                trainGroups.clear();
                total = 0;
            }

            GroupInfo group = coasterLine.dequeue();
            total += group.getGroupCount();
            trainGroups.add(group);
        }

        if(!trainGroups.isEmpty()){
            trainNum++;
            trains.add(new TrainInfo(trainNum, total, new ArrayList<>(trainGroups)));
        }
        
        System.out.println("\nNumber  Count    Group ID-Count");
        for(TrainInfo t : trains){
            t.printTrain();
        }
    }
}