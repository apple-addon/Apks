.class public Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = -0x7a23ad667bd73576L


# instance fields
.field private CANBUY:Ljava/lang/String;

.field private DBTHIRDPARTYID:Ljava/lang/String;

.field private IMGURL:Ljava/lang/String;

.field private MONTH:Ljava/lang/String;

.field private NAME:Ljava/lang/String;

.field private PRICE:Ljava/lang/String;

.field private PRODUCTID:Ljava/lang/String;

.field private canBuy:Ljava/lang/String;

.field private dbthirdpartyId:I

.field private imgUrl:Ljava/lang/String;

.field private jsonData:Lorg/json/JSONObject;

.field private month:I

.field private name:Ljava/lang/String;

.field private price:F

.field private productid:I


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->dbthirdpartyId:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->month:I

    .line 8
    .line 9
    const/high16 v1, -0x40800000    # -1.0f

    .line 10
    .line 11
    iput v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->price:F

    .line 12
    .line 13
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->productid:I

    .line 14
    .line 15
    const-string v0, "canBuy"

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->CANBUY:Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "dbthirdpartyId"

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->DBTHIRDPARTYID:Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "imgUrl"

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->IMGURL:Ljava/lang/String;

    .line 26
    .line 27
    const-string v0, "month"

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->MONTH:Ljava/lang/String;

    .line 30
    .line 31
    const-string v0, "name"

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->NAME:Ljava/lang/String;

    .line 34
    .line 35
    const-string v0, "price"

    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->PRICE:Ljava/lang/String;

    .line 38
    .line 39
    const-string v0, "productid"

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->PRODUCTID:Ljava/lang/String;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public getCanBuy()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->canBuy:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->CANBUY:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->canBuy:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->canBuy:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getDbthirdpartyId()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->dbthirdpartyId:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->DBTHIRDPARTYID:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->dbthirdpartyId:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->dbthirdpartyId:I

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    :cond_1
    return v0
.end method

.method public getImgUrl()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->imgUrl:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->IMGURL:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->imgUrl:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->imgUrl:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getMonth()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->month:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->MONTH:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->month:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->month:I

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    :cond_1
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->name:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->NAME:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->name:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getPrice()F
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->price:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    cmpl-float v0, v0, v1

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->PRICE:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getFloatOfJson(Lorg/json/JSONObject;Ljava/lang/String;)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->price:F

    .line 18
    .line 19
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->price:F

    .line 20
    .line 21
    cmpl-float v1, v0, v1

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :cond_1
    return v0
.end method

.method public getProductid()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->productid:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->PRODUCTID:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v2}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->productid:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->productid:I

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    :cond_1
    return v0
.end method

.method public setJsonData(Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->CANBUY:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->canBuy:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->DBTHIRDPARTYID:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->dbthirdpartyId:I

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->IMGURL:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->imgUrl:Ljava/lang/String;

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->MONTH:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->month:I

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->NAME:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->name:Ljava/lang/String;

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->PRICE:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getFloatOfJson(Lorg/json/JSONObject;Ljava/lang/String;)F

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->price:F

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->PRODUCTID:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->productid:I

    .line 70
    .line 71
    return-void
.end method

.method public toJsonStream()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->jsonData:Lorg/json/JSONObject;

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
    const-string v0, ""

    .line 11
    .line 12
    return-object v0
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
    const-string v1, "StreamOrderPlan [canBuy="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->canBuy:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", dbthirdpartyId="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->dbthirdpartyId:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", imgUrl="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->imgUrl:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", month="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->month:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ", name="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->name:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ", price="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->price:F

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ", productid="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;->productid:I

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v1, "]"

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    return-object v0
.end method
