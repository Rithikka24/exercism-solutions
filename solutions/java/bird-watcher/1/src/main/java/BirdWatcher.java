
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
        return birdsPerDay;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length-1];
    }

    public void incrementTodaysCount() {
        System.out.println(birdsPerDay[birdsPerDay.length-1]++);
    }

    public boolean hasDayWithoutBirds() {
        for(int i=0;i<birdsPerDay.length;i++){
            if(birdsPerDay[i]==0){
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int numberOfBirds=0;
        for(int i=0;i<numberOfDays;i++){
            if(i>birdsPerDay.length-1){
                break;
            }
            numberOfBirds+=birdsPerDay[i];
            }
         return numberOfBirds;
        }
    
    public int getBusyDays() {
         int busyDays=0;
        for(int i=0;i<birdsPerDay.length;i++){
            if(birdsPerDay[i]>=5){
               busyDays++;
            }
        }
        return busyDays;
    }
}
