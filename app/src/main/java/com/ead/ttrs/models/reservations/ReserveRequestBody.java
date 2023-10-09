package com.ead.ttrs.models.reservations;
public class ReserveRequestBody {
    public String id;
    public String userId;
    public String trainId;
    public String reservationDate;
    public String status;
    public String createdAt;
    public String updatedAt;

    public ReserveRequestBody(String id, String userId, String trainId, String reservationDate, String status, String createdAt, String updatedAt){
        this.id = id;
        this.userId = userId;
        this.trainId = trainId;
        this.reservationDate = reservationDate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
