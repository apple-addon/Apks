.class public Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private deviceId:Ljava/lang/String;

.field private deviceKey:Ljava/lang/String;

.field private fromchannel:Ljava/lang/String;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;",
            ">;"
        }
    .end annotation
.end field

.field private mjson:Lorg/json/JSONObject;

.field private totalFee:D

.field private user_id:Ljava/lang/String;

.field private user_name:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->totalFee:D

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->list:Ljava/util/List;

    .line 14
    .line 15
    new-instance v0, Lorg/json/JSONObject;

    .line 16
    .line 17
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public addCommodity(Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->totalFee:D

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->getMoney()D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    add-double/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->totalFee:D

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->list:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public getDeviceId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->deviceId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDeviceKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->deviceKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFromchannel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->fromchannel:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalFee()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->totalFee:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUser_id()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->user_id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUser_name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->user_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setDeviceId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->deviceId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDeviceKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->deviceKey:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFromchannel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->fromchannel:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalFee(F)V
    .locals 2

    .line 1
    float-to-double v0, p1

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->totalFee:D

    .line 3
    .line 4
    return-void
.end method

.method public setUser_id(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->user_id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUser_name(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->user_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v1, "totalFee"

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->totalFee:D

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 11
    .line 12
    const-string v1, "user_id"

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->user_id:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 20
    .line 21
    const-string v1, "user_name"

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->user_name:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 29
    .line 30
    const-string v1, "deviceKey"

    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->deviceKey:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 38
    .line 39
    const-string v1, "deviceId"

    .line 40
    .line 41
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->deviceId:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 44
    .line 45
    .line 46
    new-instance v0, Lorg/json/JSONArray;

    .line 47
    .line 48
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->list:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;

    .line 68
    .line 69
    new-instance v3, Lorg/json/JSONObject;

    .line 70
    .line 71
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v4, "jsonObj"

    .line 75
    .line 76
    new-instance v5, Lorg/json/JSONObject;

    .line 77
    .line 78
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-direct {v5, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :catch_0
    move-exception v0

    .line 94
    goto :goto_1

    .line 95
    :catch_1
    move-exception v0

    .line 96
    goto :goto_2

    .line 97
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 98
    .line 99
    const-string v2, "list"

    .line 100
    .line 101
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 105
    .line 106
    const-string v1, "fromchannel"

    .line 107
    .line 108
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->fromchannel:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->mjson:Lorg/json/JSONObject;

    .line 114
    .line 115
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    return-object v0

    .line 120
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 121
    .line 122
    .line 123
    goto :goto_3

    .line 124
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    :goto_3
    const/4 v0, 0x0

    .line 128
    return-object v0
.end method
