.class public Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private data:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;",
            ">;"
        }
    .end annotation
.end field

.field private data_key:Ljava/lang/String;

.field private mjson:Lorg/json/JSONObject;

.field private msg:Ljava/lang/String;

.field private msg_key:Ljava/lang/String;

.field private pagerCount:I

.field private pagerCount_key:Ljava/lang/String;

.field private pagerNumber:I

.field private pagerNumber_key:Ljava/lang/String;

.field private pagerSize:I

.field private pagerSize_key:Ljava/lang/String;

.field private pagerSum:I

.field private pagerSum_key:Ljava/lang/String;

.field private result:I

.field private result_key:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "result"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->result_key:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "msg"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->msg_key:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "pagerNumber"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerNumber_key:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "pagerCount"

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerCount_key:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "pagerSize"

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSize_key:Ljava/lang/String;

    .line 23
    .line 24
    const-string v0, "pagerSum"

    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSum_key:Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "data"

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->data_key:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v0, -0x1

    .line 33
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->result:I

    .line 34
    .line 35
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerNumber:I

    .line 36
    .line 37
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerCount:I

    .line 38
    .line 39
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSize:I

    .line 40
    .line 41
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSum:I

    .line 42
    .line 43
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 44
    .line 45
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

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
.method public getData()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->data:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->data_key:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getJSONArrayList(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->data:Ljava/util/List;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ge v1, v2, :cond_2

    .line 32
    .line 33
    :try_start_0
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->data:Ljava/util/List;

    .line 40
    .line 41
    new-instance v4, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 42
    .line 43
    invoke-direct {v4, v2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;-><init>(Lorg/json/JSONObject;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception v2

    .line 51
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->data:Ljava/util/List;

    .line 58
    .line 59
    return-object v0
.end method

.method public getMsg()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->msg:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->msg_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->msg:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->msg:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getPagerCount()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerCount:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerCount_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerCount:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerCount:I

    .line 17
    .line 18
    return v0
.end method

.method public getPagerNumber()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerNumber:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerNumber_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerNumber:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerNumber:I

    .line 17
    .line 18
    return v0
.end method

.method public getPagerSize()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSize:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSize_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSize:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSize:I

    .line 17
    .line 18
    return v0
.end method

.method public getPagerSum()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSum:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSum_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSum:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->pagerSum:I

    .line 17
    .line 18
    return v0
.end method

.method public getResult()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->result:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->result_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->result:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->result:I

    .line 17
    .line 18
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->mjson:Lorg/json/JSONObject;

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
