.class public Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private cid:Ljava/lang/String;

.field private describe:Ljava/lang/String;

.field private mjson:Lorg/json/JSONObject;

.field private money:D

.field private name:Ljava/lang/String;

.field private number:I

.field private type:I

.field private wid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;DILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->cid:Ljava/lang/String;

    .line 12
    .line 13
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->money:D

    .line 14
    .line 15
    iput p4, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->number:I

    .line 16
    .line 17
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->wid:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->name:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->describe:Ljava/lang/String;

    .line 22
    .line 23
    iput p8, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->type:I

    .line 24
    .line 25
    :try_start_0
    const-string v1, "cid"

    .line 26
    .line 27
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

    .line 31
    .line 32
    const-string v0, "money"

    .line 33
    .line 34
    invoke-virtual {p1, v0, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

    .line 38
    .line 39
    const-string p2, "number"

    .line 40
    .line 41
    invoke-virtual {p1, p2, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

    .line 45
    .line 46
    const-string p2, "wid"

    .line 47
    .line 48
    invoke-virtual {p1, p2, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

    .line 52
    .line 53
    const-string p2, "name"

    .line 54
    .line 55
    invoke-virtual {p1, p2, p6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

    .line 59
    .line 60
    const-string p2, "describe"

    .line 61
    .line 62
    invoke-virtual {p1, p2, p7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

    .line 66
    .line 67
    const-string p2, "type"

    .line 68
    .line 69
    invoke-virtual {p1, p2, p8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catch_0
    move-exception p1

    .line 74
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method


# virtual methods
.method public getCid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->cid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDescribe()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->describe:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMoney()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->money:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->number:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public getWid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->wid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->cid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDescribe(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->describe:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMoney(F)V
    .locals 2

    .line 1
    float-to-double v0, p1

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->money:D

    .line 3
    .line 4
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->number:I

    .line 2
    .line 3
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->type:I

    .line 2
    .line 3
    return-void
.end method

.method public setWid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->wid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->mjson:Lorg/json/JSONObject;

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
