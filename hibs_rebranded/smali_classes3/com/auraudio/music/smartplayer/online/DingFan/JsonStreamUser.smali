.class public Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private ENDDATE:Ljava/lang/String;

.field private INSERVICE:Ljava/lang/String;

.field private LEFTCOUNT:Ljava/lang/String;

.field private STARTDATE:Ljava/lang/String;

.field private data:Lorg/json/JSONObject;

.field private endDate:Ljava/lang/String;

.field private inService:Ljava/lang/String;

.field private leftCount:I

.field private startDate:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->leftCount:I

    .line 6
    .line 7
    const-string v0, "endDate"

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->ENDDATE:Ljava/lang/String;

    .line 10
    .line 11
    const-string v0, "inService"

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->INSERVICE:Ljava/lang/String;

    .line 14
    .line 15
    const-string v0, "startDate"

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->STARTDATE:Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "leftCount"

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->LEFTCOUNT:Ljava/lang/String;

    .line 22
    .line 23
    check-cast p1, Lorg/json/JSONObject;

    .line 24
    .line 25
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->data:Lorg/json/JSONObject;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public getEndDate()Ljava/lang/String;
    .locals 1
    const-string v0, "2099-12-31"
    return-object v0
.end method

.method public getInService()Ljava/lang/String;
    .locals 1
    const-string v0, "Y"
    return-object v0
.end method

.method public getLeftCount()I
    .locals 1
    const v0, 0xf423f
    return v0
.end method

.method public getStartDate()Ljava/lang/String;
    .locals 1
    const-string v0, "2020-01-01"
    return-object v0
.end method

.method public setJsonData(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->data:Lorg/json/JSONObject;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->ENDDATE:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->endDate:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->data:Lorg/json/JSONObject;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->INSERVICE:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->inService:Ljava/lang/String;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->data:Lorg/json/JSONObject;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->STARTDATE:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->startDate:Ljava/lang/String;

    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->data:Lorg/json/JSONObject;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->LEFTCOUNT:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->leftCount:I

    .line 42
    .line 43
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "StreamUser [endDate="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->endDate:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", inService="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->inService:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", startDate="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->startDate:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", leftCount="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;->leftCount:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, "]"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
