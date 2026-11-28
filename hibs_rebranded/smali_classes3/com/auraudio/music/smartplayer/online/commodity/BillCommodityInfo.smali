.class public Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private bid:Ljava/lang/String;

.field private bid_key:Ljava/lang/String;

.field private cid:Ljava/lang/String;

.field private cid_key:Ljava/lang/String;

.field private coupon_id:Ljava/lang/String;

.field private coupon_id_key:Ljava/lang/String;

.field private create_time:J

.field private create_time_key:Ljava/lang/String;

.field private describes:Ljava/lang/String;

.field private describes_key:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private id_key:Ljava/lang/String;

.field private mjson:Lorg/json/JSONObject;

.field private money:D

.field private money_key:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private name_key:Ljava/lang/String;

.field private number:I

.field private number_key:Ljava/lang/String;

.field private status:I

.field private status_key:Ljava/lang/String;

.field private type:I

.field private type_key:Ljava/lang/String;

.field private update_time:J

.field private update_time_key:Ljava/lang/String;

.field private wid:Ljava/lang/String;

.field private wid_key:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time:J

    .line 3
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time:J

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 4
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money:D

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number:I

    .line 6
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type:I

    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status:I

    .line 8
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->id_key:Ljava/lang/String;

    .line 9
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time_key:Ljava/lang/String;

    .line 10
    const-string v0, "name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->name_key:Ljava/lang/String;

    .line 11
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time_key:Ljava/lang/String;

    .line 12
    const-string v0, "money"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money_key:Ljava/lang/String;

    .line 13
    const-string v0, "number"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number_key:Ljava/lang/String;

    .line 14
    const-string v0, "type"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type_key:Ljava/lang/String;

    .line 15
    const-string v0, "bid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->bid_key:Ljava/lang/String;

    .line 16
    const-string v0, "cid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->cid_key:Ljava/lang/String;

    .line 17
    const-string v0, "wid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->wid_key:Ljava/lang/String;

    .line 18
    const-string v0, "describes"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->describes_key:Ljava/lang/String;

    .line 19
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status_key:Ljava/lang/String;

    .line 20
    const-string v0, "coupon_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->coupon_id_key:Ljava/lang/String;

    .line 21
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 22
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 2

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 24
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time:J

    .line 25
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time:J

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 26
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money:D

    const/4 v0, -0x1

    .line 27
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number:I

    .line 28
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type:I

    .line 29
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status:I

    .line 30
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->id_key:Ljava/lang/String;

    .line 31
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time_key:Ljava/lang/String;

    .line 32
    const-string v0, "name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->name_key:Ljava/lang/String;

    .line 33
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time_key:Ljava/lang/String;

    .line 34
    const-string v0, "money"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money_key:Ljava/lang/String;

    .line 35
    const-string v0, "number"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number_key:Ljava/lang/String;

    .line 36
    const-string v0, "type"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type_key:Ljava/lang/String;

    .line 37
    const-string v0, "bid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->bid_key:Ljava/lang/String;

    .line 38
    const-string v0, "cid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->cid_key:Ljava/lang/String;

    .line 39
    const-string v0, "wid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->wid_key:Ljava/lang/String;

    .line 40
    const-string v0, "describes"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->describes_key:Ljava/lang/String;

    .line 41
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status_key:Ljava/lang/String;

    .line 42
    const-string v0, "coupon_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->coupon_id_key:Ljava/lang/String;

    .line 43
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 44
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public getBid()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->bid:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->bid_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->bid:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->bid:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getCid()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->cid:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->cid_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->cid:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->cid:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getCoupon()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->coupon_id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->coupon_id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->describes:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->coupon_id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getCreate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->create_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getDescribes()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->describes:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->describes_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->describes:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->describes:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getMoney()D
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money:D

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getDoubleOfJson(Lorg/json/JSONObject;Ljava/lang/String;)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money:D

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->money:D

    .line 20
    .line 21
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->name:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->name_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->name:Ljava/lang/String;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-string v0, ""

    .line 24
    .line 25
    :cond_1
    return-object v0
.end method

.method public getNumber()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->number:I

    .line 17
    .line 18
    return v0
.end method

.method public getStatus()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->status:I

    .line 17
    .line 18
    return v0
.end method

.method public getType()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->type:I

    .line 17
    .line 18
    return v0
.end method

.method public getUpdate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->update_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getWid()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->wid:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->wid_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->wid:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/BillCommodityInfo;->wid:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method
