.class public Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mJson:Lorg/json/JSONObject;

.field private name:Ljava/lang/String;

.field private pagerNumber:I

.field private type:I


# direct methods
.method public constructor <init>(Ljava/lang/String;II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->name:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->type:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->pagerNumber:I

    .line 12
    .line 13
    new-instance v0, Lorg/json/JSONObject;

    .line 14
    .line 15
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->mJson:Lorg/json/JSONObject;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->name:Ljava/lang/String;

    .line 21
    .line 22
    iput p2, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->type:I

    .line 23
    .line 24
    iput p3, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->pagerNumber:I

    .line 25
    .line 26
    :try_start_0
    const-string v1, "name"

    .line 27
    .line 28
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->mJson:Lorg/json/JSONObject;

    .line 32
    .line 33
    const-string v0, "type"

    .line 34
    .line 35
    invoke-virtual {p1, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->mJson:Lorg/json/JSONObject;

    .line 39
    .line 40
    const-string p2, "pagerNumber"

    .line 41
    .line 42
    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPagerNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->pagerNumber:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPagerNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->pagerNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->type:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;->mJson:Lorg/json/JSONObject;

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
