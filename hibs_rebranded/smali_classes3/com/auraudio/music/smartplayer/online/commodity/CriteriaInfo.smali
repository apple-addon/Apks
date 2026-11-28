.class public Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private billNo:Ljava/lang/String;

.field private channel:Ljava/lang/String;

.field private mjson:Lorg/json/JSONObject;

.field private pagerNumber:I

.field private status:Ljava/lang/String;

.field private user_id:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->billNo:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->user_id:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->channel:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->pagerNumber:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->status:Ljava/lang/String;

    .line 13
    .line 14
    new-instance v0, Lorg/json/JSONObject;

    .line 15
    .line 16
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->mjson:Lorg/json/JSONObject;

    .line 20
    .line 21
    :try_start_0
    const-string v1, "billNo"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->mjson:Lorg/json/JSONObject;

    .line 27
    .line 28
    const-string v0, "user_id"

    .line 29
    .line 30
    invoke-virtual {p1, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->mjson:Lorg/json/JSONObject;

    .line 34
    .line 35
    const-string p2, "channel"

    .line 36
    .line 37
    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->mjson:Lorg/json/JSONObject;

    .line 41
    .line 42
    const-string p2, "pagerNumber"

    .line 43
    .line 44
    invoke-virtual {p1, p2, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->mjson:Lorg/json/JSONObject;

    .line 48
    .line 49
    const-string p2, "status"

    .line 50
    .line 51
    invoke-virtual {p1, p2, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception p1

    .line 56
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method


# virtual methods
.method public getBillNo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->billNo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getChannel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->channel:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPagerNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->pagerNumber:I

    .line 2
    .line 3
    return v0
.end method

.method public getStatus()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUser_id()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->user_id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBillNo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->billNo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setChannel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->channel:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPagerNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->pagerNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public setStatus(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUser_id(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->user_id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->mjson:Lorg/json/JSONObject;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method
