package com.ead.ttrs.models.train;

public enum TrainStatus {
    PENDING,
    ACTIVE,
    PUBLISHED;

    public static TrainStatus fromInteger(int status){
        switch(status){
            case 1: return TrainStatus.PENDING;
            case 2: return TrainStatus.ACTIVE;
            default: return TrainStatus.PUBLISHED;
        }
    }

    public int toInteger(){
        switch(this){
            case PENDING: return 1;
            case PUBLISHED: return 2;
            default: return 0;
        }
    }

}
