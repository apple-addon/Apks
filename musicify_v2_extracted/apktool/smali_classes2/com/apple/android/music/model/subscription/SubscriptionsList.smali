.class public Lcom/apple/android/music/model/subscription/SubscriptionsList;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private bundleSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

.field private cipSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

.field private fuseSubscriptions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation
.end field

.field private musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getActiveBundleSubscription()Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->bundleSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getStatus()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/apple/android/music/utils/O0$b;->ACTIVE:Lcom/apple/android/music/utils/O0$b;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/utils/O0$b;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->bundleSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public getCipSubscription()Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->cipSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpiredOrCancelledSubscription()Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getInGracePeriod()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    sget-object v1, Lcom/apple/android/music/utils/O0$b;->EXPIRED:Lcom/apple/android/music/utils/O0$b;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/apple/android/music/utils/O0$b;->a()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getStatus()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getStatus()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget-object v1, Lcom/apple/android/music/utils/O0$b;->CANCELLED:Lcom/apple/android/music/utils/O0$b;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/apple/android/music/utils/O0$b;->a()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_2

    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_2
    const/4 p0, 0x0

    .line 73
    return-object p0
.end method

.method public getFuseSubscriptions()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->fuseSubscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getactiveAMSubscription()Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getStatus()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/apple/android/music/utils/O0$b;->ACTIVE:Lcom/apple/android/music/utils/O0$b;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/utils/O0$b;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public setBundleSubscription(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->bundleSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    return-void
.end method

.method public setCipSubscription(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->cipSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    return-void
.end method

.method public setFuseSubscriptions(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->fuseSubscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setMusicSubscription(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/subscription/SubscriptionsList;->musicSubscription:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    return-void
.end method
