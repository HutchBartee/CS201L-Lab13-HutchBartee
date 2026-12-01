public class GroupInfo{
    int groupID;
    int groupCount;

    public GroupInfo(){
        this.groupID = -1;
        this.groupCount = -1;
    }

    public GroupInfo(int ID, int count){
        this.groupID = ID;
        this.groupCount = count;
    }

    public int getGroupID(){return groupID;}
    public int getGroupCount(){return groupCount;}

    public void setGroupID(int ID){this.groupID = ID;}
    public void setGroupCount(int count){this.groupCount = count;}
}