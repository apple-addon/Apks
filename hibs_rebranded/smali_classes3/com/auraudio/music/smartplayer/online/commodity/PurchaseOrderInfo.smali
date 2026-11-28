.class public Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private billNo:Ljava/lang/String;

.field private billNo_key:Ljava/lang/String;

.field private channel:Ljava/lang/String;

.field private channel_key:Ljava/lang/String;

.field private create_time:J

.field private create_time_key:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private id_key:Ljava/lang/String;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;",
            ">;"
        }
    .end annotation
.end field

.field private list_key:Ljava/lang/String;

.field private mjson:Lorg/json/JSONObject;

.field private objectId:Ljava/lang/String;

.field private objectId_key:Ljava/lang/String;

.field private status:I

.field private status_key:Ljava/lang/String;

.field private title:Ljava/lang/String;

.field private title_key:Ljava/lang/String;

.field private totalFee:D

.field private totalFee_key:Ljava/lang/String;

.field private update_time:J

.field private update_time_key:Ljava/lang/String;

.field private user_id:Ljava/lang/String;

.field private user_id_key:Ljava/lang/String;

.field private user_name:Ljava/lang/String;

.field private user_name_key:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee:D

    const-wide/16 v0, -0x1

    .line 3
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time:J

    const/4 v2, -0x1

    .line 4
    iput v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status:I

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time:J

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list:Ljava/util/List;

    .line 7
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->id_key:Ljava/lang/String;

    .line 8
    const-string v0, "user_name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_name_key:Ljava/lang/String;

    .line 9
    const-string v0, "title"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->title_key:Ljava/lang/String;

    .line 10
    const-string v0, "totalFee"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee_key:Ljava/lang/String;

    .line 11
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time_key:Ljava/lang/String;

    .line 12
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status_key:Ljava/lang/String;

    .line 13
    const-string v0, "objectId"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->objectId_key:Ljava/lang/String;

    .line 14
    const-string v0, "billNo"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->billNo_key:Ljava/lang/String;

    .line 15
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time_key:Ljava/lang/String;

    .line 16
    const-string v0, "user_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_id_key:Ljava/lang/String;

    .line 17
    const-string v0, "channel"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->channel_key:Ljava/lang/String;

    .line 18
    const-string v0, "list"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list_key:Ljava/lang/String;

    .line 19
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 20
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 3

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 22
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee:D

    const-wide/16 v0, -0x1

    .line 23
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time:J

    const/4 v2, -0x1

    .line 24
    iput v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status:I

    .line 25
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time:J

    .line 26
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list:Ljava/util/List;

    .line 27
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->id_key:Ljava/lang/String;

    .line 28
    const-string v0, "user_name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_name_key:Ljava/lang/String;

    .line 29
    const-string v0, "title"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->title_key:Ljava/lang/String;

    .line 30
    const-string v0, "totalFee"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee_key:Ljava/lang/String;

    .line 31
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time_key:Ljava/lang/String;

    .line 32
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status_key:Ljava/lang/String;

    .line 33
    const-string v0, "objectId"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->objectId_key:Ljava/lang/String;

    .line 34
    const-string v0, "billNo"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->billNo_key:Ljava/lang/String;

    .line 35
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time_key:Ljava/lang/String;

    .line 36
    const-string v0, "user_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_id_key:Ljava/lang/String;

    .line 37
    const-string v0, "channel"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->channel_key:Ljava/lang/String;

    .line 38
    const-string v0, "list"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list_key:Ljava/lang/String;

    .line 39
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 40
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public getBillNo()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->billNo:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->billNo_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->billNo:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->billNo:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getChannel()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->channel:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->channel_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->channel:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->channel:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getCreate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->create_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getList()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getJSONArrayList(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v1, v2, :cond_1

    .line 23
    .line 24
    :try_start_0
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_0

    .line 37
    .line 38
    new-instance v3, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;

    .line 39
    .line 40
    invoke-direct {v3, v2}, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catch_0
    move-exception v2

    .line 50
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->list:Ljava/util/List;

    .line 57
    .line 58
    return-object v0
.end method

.method public getObjectId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->objectId:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->objectId_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->objectId:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->objectId:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getStatus()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->status:I

    .line 17
    .line 18
    return v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->title:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->title_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->title:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->title:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getTotalFee()D
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee:D

    .line 2
    .line 3
    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    .line 4
    .line 5
    cmpl-double v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getDoubleOfJson(Lorg/json/JSONObject;Ljava/lang/String;)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee:D

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->totalFee:D

    .line 20
    .line 21
    return-wide v0
.end method

.method public getUpdate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->update_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getUser_id()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getUser_name()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_name:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_name_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->user_name:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->mjson:Lorg/json/JSONObject;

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
