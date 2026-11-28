.class public Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private ANSWER_CODE:Ljava/lang/String;

.field private ANSWER_PIC:Ljava/lang/String;

.field private ENDDATE:Ljava/lang/String;

.field private PIC_ID:Ljava/lang/String;

.field private PIC_INFO:Ljava/lang/String;

.field private PIC_LINK:Ljava/lang/String;

.field private STATDATE:Ljava/lang/String;

.field private answer_code:I

.field private answer_pic:Ljava/lang/String;

.field private enddate:J

.field private jsonData:Lorg/json/JSONObject;

.field private pic_id:Ljava/lang/String;

.field private pic_info:Ljava/lang/String;

.field private pic_link:Ljava/lang/String;

.field private statdate:J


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
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_code:I

    .line 6
    .line 7
    const-wide/16 v0, -0x1

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->statdate:J

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->enddate:J

    .line 12
    .line 13
    const-string v0, "statdate"

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->STATDATE:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "enddate"

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ENDDATE:Ljava/lang/String;

    .line 20
    .line 21
    const-string v0, "pic_id"

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_ID:Ljava/lang/String;

    .line 24
    .line 25
    const-string v0, "pic_link"

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_LINK:Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "pic_info"

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_INFO:Ljava/lang/String;

    .line 32
    .line 33
    const-string v0, "answer_code"

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ANSWER_CODE:Ljava/lang/String;

    .line 36
    .line 37
    const-string v0, "answer_pic"

    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ANSWER_PIC:Ljava/lang/String;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public getAnswer_code()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_code:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ANSWER_CODE:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_code:I

    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_code:I

    .line 17
    .line 18
    return v0
.end method

.method public getAnswer_pic()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_pic:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ANSWER_PIC:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_pic:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_pic:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getEnddate()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->enddate:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ENDDATE:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->enddate:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->enddate:J

    .line 20
    .line 21
    cmp-long v4, v0, v2

    .line 22
    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    :cond_1
    return-wide v0
.end method

.method public getPic_id()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_id:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_ID:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_id:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_id:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getPic_info()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_info:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_INFO:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_info:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_info:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getPic_link()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_link:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_LINK:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_link:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_link:Ljava/lang/String;

    .line 20
    .line 21
    return-object v0
.end method

.method public getStatdate()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->statdate:J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->STATDATE:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->statdate:J

    .line 18
    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->statdate:J

    .line 20
    .line 21
    cmp-long v4, v0, v2

    .line 22
    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    :cond_1
    return-wide v0
.end method

.method public setJsonData(Lorg/json/JSONObject;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->STATDATE:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->statdate:J

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ENDDATE:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->enddate:J

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ANSWER_CODE:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_code:I

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->ANSWER_PIC:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_pic:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_ID:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_id:Ljava/lang/String;

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_LINK:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_link:Ljava/lang/String;

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->jsonData:Lorg/json/JSONObject;

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->PIC_INFO:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_info:Ljava/lang/String;

    .line 70
    .line 71
    return-void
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
    const-string v1, "AdvertisementBean [answer_code="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_code:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", answer_pic="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->answer_pic:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", pic_id="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_id:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", pic_link="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AdvertisementBean;->pic_link:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, "]"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
