.class public Lcom/apple/android/music/data/subscription/SubscriptionDetail;
.super Lcom/apple/android/music/data/subscription/Subscription2;
.source "MusicApp"


# instance fields
.field private channelInfo:Lcom/apple/android/music/data/subscription/ChannelInfo;

.field private nextPlan:Lcom/apple/android/music/data/subscription/Plan;

.field private renewalOptions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/RenewalOptions;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/data/subscription/Subscription2;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getChannelInfo()Lcom/apple/android/music/data/subscription/ChannelInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/data/subscription/ChannelInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCurrentRenewalOptions()Lcom/apple/android/music/data/subscription/RenewalOptions;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/data/subscription/RenewalOptions;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/data/subscription/RenewalOptions;->isSalableSelected()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method public getExpirationDate()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/data/subscription/Subscription2;->getExpirationDate()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Lcom/apple/android/music/data/subscription/Subscription2;->getExpirationDate()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/data/subscription/Subscription2;->getLatestPlan()Lcom/apple/android/music/data/subscription/Plan;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/data/subscription/Plan;->getExpirationDateFormattedInShortMonthDayYear()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public getNextPlan()Lcom/apple/android/music/data/subscription/Plan;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/data/subscription/Plan;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRenewalOptions()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/RenewalOptions;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->isServiceTypeBundle()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/apple/android/music/data/subscription/RenewalOptions;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/data/subscription/RenewalOptions;->isSalableSelected()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    filled-new-array {v0}, [Lcom/apple/android/music/data/subscription/RenewalOptions;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_1
    const/4 p0, 0x0

    .line 51
    return-object p0

    .line 52
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 53
    .line 54
    return-object p0
.end method

.method public isServiceTypeBundle()Z
    .locals 2

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/data/subscription/Subscription2;->getServiceType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/apple/android/music/data/subscription/SubscriptionTypes;->APPLEONE:Lcom/apple/android/music/data/subscription/SubscriptionTypes;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/data/subscription/SubscriptionTypes;->getTypeString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/data/subscription/Subscription2;->getServiceType()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 33
    return p0
.end method

.method public isServiceTypeMusic()Z
    .locals 2

    .line 1
    const-string v0, "music"

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/data/subscription/Subscription2;->getServiceType()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    const-string v0, "AppleMusic"

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/data/subscription/Subscription2;->getServiceType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public setRenewalOptions(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/RenewalOptions;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
