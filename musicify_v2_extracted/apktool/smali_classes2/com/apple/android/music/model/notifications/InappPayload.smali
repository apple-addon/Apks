.class public Lcom/apple/android/music/model/notifications/InappPayload;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# instance fields
.field private bannerId:Ljava/lang/String;

.field private bannerSetId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "bannerSetId"
    .end annotation
.end field

.field private bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/InAppPushBannerLocationAdapter;
    .end annotation
.end field

.field private bundleId:Ljava/lang/String;

.field private commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/InAppPushTemplateTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "commandPayload"
        }
        value = "payload"
    .end annotation
.end field

.field private commandType:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/InAppPushContentTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "commandType"
    .end annotation
.end field

.field private metricsActionDetails:Ljava/lang/String;

.field private serialNumber:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "0"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerSetId:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method private getMetricsActionDetails()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->metricsActionDetails:Ljava/lang/String;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/TemplateParameters;->getText()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "regularText"

    .line 32
    .line 33
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/TemplateParameters;->getCompactText()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "compactText"

    .line 47
    .line 48
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    new-instance v1, Lcom/google/gson/Gson;

    .line 52
    .line 53
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->metricsActionDetails:Ljava/lang/String;

    .line 65
    .line 66
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->metricsActionDetails:Ljava/lang/String;

    .line 67
    .line 68
    return-object p0

    .line 69
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 70
    return-object p0
.end method


# virtual methods
.method public getBannerId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBannerSetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBannerTarget()Lcom/apple/android/music/model/notifications/BannerTargetLocation;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBundleId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bundleId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCommandType()Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandType:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x28

    .line 2
    .line 3
    return p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getMetricsActionDetails()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getLocation()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getMetricsDetails()Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getReason()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->WARNING:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const-string v1, "errorBanner"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v1, "upsellBanner"

    .line 22
    .line 23
    :goto_0
    const-string v2, "banner"

    .line 24
    .line 25
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const-string v1, "bannerId"

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    const-string p0, "service"

    .line 38
    .line 39
    const-string v1, "mercury"

    .line 40
    .line 41
    invoke-virtual {v0, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public getPieceId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getReason()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->getDisplayStyle()Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->getDisplayStyle()Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->getDisplayStyle()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->DEFAULT:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->getDisplayStyle()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public getSerialNumber()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->serialNumber:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->getCompactText()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->getText()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/TemplateParameters;->getActionUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getViewCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getCurrentUsage()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public incrementViewCount()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->incrementViewCount()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setBannerId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBannerSetId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBannerTarget(Lcom/apple/android/music/model/notifications/BannerTargetLocation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    return-void
.end method

.method public setBundleId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bundleId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCommandPayload(Lcom/apple/android/music/model/notifications/CommandPayload;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    return-void
.end method

.method public setCommandType(Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandType:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 6
    .line 7
    return-void
.end method

.method public setPieceId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReason(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->getEnum(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setDisplayStyle(Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setSerialNumber(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->serialNumber:J

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setText(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setText(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/notifications/TemplateParameters;->setActionUrl(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "InappPayload{serialNumber="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->serialNumber:J

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", commandType="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandType:Lcom/apple/android/music/model/notifications/InappNotifcationCommandType;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", bundleId=\'"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bundleId:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "\', bannerId=\'"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerId:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, "\', bannerSetId=\'"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerSetId:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, "\', bannerTarget="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/InappPayload;->bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", commandPayload="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappPayload;->commandPayload:Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 69
    .line 70
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const/16 p0, 0x7d

    .line 74
    .line 75
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method
