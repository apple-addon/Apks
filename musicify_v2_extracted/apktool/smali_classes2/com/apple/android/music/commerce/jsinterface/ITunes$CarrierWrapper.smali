.class public Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;
.super Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/jsinterface/ITunes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CarrierWrapper"
.end annotation


# instance fields
.field private carrierBundlingStatus:Ljava/lang/String;

.field private carrierError:Ljava/lang/String;

.field private carrierSubscriptionUrl:Ljava/lang/String;

.field private isCarrierFamily:Z

.field private isFinal:Z

.field private sessionIdentifier:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->isFinal:Z

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->getRawResponseData()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->rawResponseData:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v0, p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isSubscribed:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isSubscribed:Z

    .line 16
    .line 17
    iget-boolean v0, p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->familySubscription:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->familySubscription:Z

    .line 20
    .line 21
    iget-boolean v0, p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isPurchaser:Z

    .line 22
    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isPurchaser:Z

    .line 24
    .line 25
    iget-boolean p1, p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isUnlinked:Z

    .line 26
    .line 27
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isUnlinked:Z

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public setCarrierBundlingStatus(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->carrierBundlingStatus:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCarrierResponseError(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->carrierError:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCarrierSubscriptionUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->carrierSubscriptionUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFinal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->isFinal:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsCarrierFamily(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->isCarrierFamily:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSessionIdentifier(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->sessionIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
