.class public Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;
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

.field mjson:Lorg/json/JSONObject;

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
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee:D

    const-wide/16 v0, -0x1

    .line 3
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time:J

    const/4 v2, -0x1

    .line 4
    iput v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status:I

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time:J

    .line 6
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->id_key:Ljava/lang/String;

    .line 7
    const-string v0, "user_name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_name_key:Ljava/lang/String;

    .line 8
    const-string v0, "title"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->title_key:Ljava/lang/String;

    .line 9
    const-string v0, "totalFee"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee_key:Ljava/lang/String;

    .line 10
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time_key:Ljava/lang/String;

    .line 11
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status_key:Ljava/lang/String;

    .line 12
    const-string v0, "objectId"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->objectId_key:Ljava/lang/String;

    .line 13
    const-string v0, "billNo"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->billNo_key:Ljava/lang/String;

    .line 14
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time_key:Ljava/lang/String;

    .line 15
    const-string v0, "user_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_id_key:Ljava/lang/String;

    .line 16
    const-string v0, "channel"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->channel_key:Ljava/lang/String;

    .line 17
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 18
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 3

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 20
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee:D

    const-wide/16 v0, -0x1

    .line 21
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time:J

    const/4 v2, -0x1

    .line 22
    iput v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status:I

    .line 23
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time:J

    .line 24
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->id_key:Ljava/lang/String;

    .line 25
    const-string v0, "user_name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_name_key:Ljava/lang/String;

    .line 26
    const-string v0, "title"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->title_key:Ljava/lang/String;

    .line 27
    const-string v0, "totalFee"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee_key:Ljava/lang/String;

    .line 28
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time_key:Ljava/lang/String;

    .line 29
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status_key:Ljava/lang/String;

    .line 30
    const-string v0, "objectId"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->objectId_key:Ljava/lang/String;

    .line 31
    const-string v0, "billNo"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->billNo_key:Ljava/lang/String;

    .line 32
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time_key:Ljava/lang/String;

    .line 33
    const-string v0, "user_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_id_key:Ljava/lang/String;

    .line 34
    const-string v0, "channel"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->channel_key:Ljava/lang/String;

    .line 35
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 36
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public getBillNo()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->billNo:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->billNo_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->billNo:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->billNo:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getChannel()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->channel:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->channel_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->channel:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->channel:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getCreate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->create_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getObjectId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->objectId:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->objectId_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->objectId:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->objectId:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getStatus()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->status:I

    .line 17
    .line 18
    return v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->title:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->title_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->title:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->title:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getTotalFee()D
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee:D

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getDoubleOfJson(Lorg/json/JSONObject;Ljava/lang/String;)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee:D

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->totalFee:D

    .line 20
    .line 21
    return-wide v0
.end method

.method public getUpdate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->update_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getUser_id()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getUser_name()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_name:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_name_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->user_name:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillStatus;->mjson:Lorg/json/JSONObject;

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
