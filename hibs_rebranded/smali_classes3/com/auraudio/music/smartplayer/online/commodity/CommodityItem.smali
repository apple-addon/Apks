.class public Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private buy_number:I

.field private buy_number_key:Ljava/lang/String;

.field private create_time:J

.field private create_time_key:Ljava/lang/String;

.field private end_time:J

.field private end_time_key:Ljava/lang/String;

.field private explains:Ljava/lang/String;

.field private explains_key:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private id_key:Ljava/lang/String;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;",
            ">;"
        }
    .end annotation
.end field

.field private list_key:Ljava/lang/String;

.field private mjson:Lorg/json/JSONObject;

.field private money:D

.field private money_key:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private name_key:Ljava/lang/String;

.field private number:I

.field private number_key:Ljava/lang/String;

.field private sort:I

.field private sort_key:Ljava/lang/String;

.field private start_time:J

.field private start_time_key:Ljava/lang/String;

.field private status:I

.field private status_key:Ljava/lang/String;

.field private type:I

.field private type_key:Ljava/lang/String;

.field private update_time:J

.field private update_time_key:Ljava/lang/String;

.field private warehouse_commodity_id:Ljava/lang/String;

.field private warehouse_commodity_id_key:Ljava/lang/String;

.field private warehouse_key:Ljava/lang/String;

.field private wid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 31
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type:I

    .line 32
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number:I

    .line 33
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number:I

    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    .line 34
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money:D

    const-wide/16 v1, -0x1

    .line 35
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time:J

    .line 36
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time:J

    .line 37
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time:J

    .line 38
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time:J

    .line 39
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status:I

    .line 40
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort:I

    .line 41
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->id_key:Ljava/lang/String;

    .line 42
    const-string v0, "name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->name_key:Ljava/lang/String;

    .line 43
    const-string v0, "type"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type_key:Ljava/lang/String;

    .line 44
    const-string v0, "wid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_key:Ljava/lang/String;

    .line 45
    const-string v0, "warehouse_commodity_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_commodity_id_key:Ljava/lang/String;

    .line 46
    const-string v0, "number"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number_key:Ljava/lang/String;

    .line 47
    const-string v0, "buy_number"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number_key:Ljava/lang/String;

    .line 48
    const-string v0, "money"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money_key:Ljava/lang/String;

    .line 49
    const-string v0, "start_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time_key:Ljava/lang/String;

    .line 50
    const-string v0, "end_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time_key:Ljava/lang/String;

    .line 51
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time_key:Ljava/lang/String;

    .line 52
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time_key:Ljava/lang/String;

    .line 53
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status_key:Ljava/lang/String;

    .line 54
    const-string v0, "explains"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->explains_key:Ljava/lang/String;

    .line 55
    const-string v0, "list"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list_key:Ljava/lang/String;

    .line 56
    const-string v0, "sort"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort_key:Ljava/lang/String;

    .line 57
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 58
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type:I

    .line 3
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number:I

    .line 4
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number:I

    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    .line 5
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money:D

    const-wide/16 v1, -0x1

    .line 6
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time:J

    .line 7
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time:J

    .line 8
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time:J

    .line 9
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time:J

    .line 10
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status:I

    .line 11
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort:I

    .line 12
    const-string v0, "id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->id_key:Ljava/lang/String;

    .line 13
    const-string v0, "name"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->name_key:Ljava/lang/String;

    .line 14
    const-string v0, "type"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type_key:Ljava/lang/String;

    .line 15
    const-string v0, "wid"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_key:Ljava/lang/String;

    .line 16
    const-string v0, "warehouse_commodity_id"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_commodity_id_key:Ljava/lang/String;

    .line 17
    const-string v0, "number"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number_key:Ljava/lang/String;

    .line 18
    const-string v0, "buy_number"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number_key:Ljava/lang/String;

    .line 19
    const-string v0, "money"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money_key:Ljava/lang/String;

    .line 20
    const-string v0, "start_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time_key:Ljava/lang/String;

    .line 21
    const-string v0, "end_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time_key:Ljava/lang/String;

    .line 22
    const-string v0, "create_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time_key:Ljava/lang/String;

    .line 23
    const-string v0, "update_time"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time_key:Ljava/lang/String;

    .line 24
    const-string v0, "status"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status_key:Ljava/lang/String;

    .line 25
    const-string v0, "explains"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->explains_key:Ljava/lang/String;

    .line 26
    const-string v0, "list"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list_key:Ljava/lang/String;

    .line 27
    const-string v0, "sort"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort_key:Ljava/lang/String;

    .line 28
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 29
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public getBuy_number()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->buy_number:I

    .line 17
    .line 18
    return v0
.end method

.method public getCreate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->create_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getEnd_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->end_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getExplains()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->explains:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->explains_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->explains:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->explains:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->id:Ljava/lang/String;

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
            "Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list:Ljava/util/List;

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
    if-nez v0, :cond_3

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list:Ljava/util/List;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list:Ljava/util/List;

    .line 21
    .line 22
    :cond_1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list_key:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getJSONArrayList(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    new-instance v3, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;

    .line 44
    .line 45
    invoke-direct {v3, v2}, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;-><init>(Lorg/json/JSONObject;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catch_0
    move-exception v0

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->list:Ljava/util/List;

    .line 63
    .line 64
    return-object v0
.end method

.method public getMoney()D
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money:D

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getDoubleOfJson(Lorg/json/JSONObject;Ljava/lang/String;)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money:D

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->money:D

    .line 20
    .line 21
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->name:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->name_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->name:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getNumber()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->number:I

    .line 17
    .line 18
    return v0
.end method

.method public getSort()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->sort:I

    .line 17
    .line 18
    return v0
.end method

.method public getStart_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->start_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getStatus()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->status:I

    .line 17
    .line 18
    return v0
.end method

.method public getType()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type_key:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->type:I

    .line 17
    .line 18
    return v0
.end method

.method public getUpdate_time()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->update_time:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public getWarehouse_commodity_id()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_commodity_id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_commodity_id_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_commodity_id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_commodity_id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getWid()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->wid:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->warehouse_key:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->wid:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->wid:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->mjson:Lorg/json/JSONObject;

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
