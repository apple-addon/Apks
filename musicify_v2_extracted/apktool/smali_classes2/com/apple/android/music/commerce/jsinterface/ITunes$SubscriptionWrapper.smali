.class public Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/jsinterface/ITunes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SubscriptionWrapper"
.end annotation


# instance fields
.field private accountStatus:Ljava/lang/String;

.field protected familySubscription:Z

.field protected isPurchaser:Z

.field protected isSubscribed:Z

.field protected isUnlinked:Z

.field protected rawResponseData:Ljava/lang/String;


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
.method public getAccountStatus()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->accountStatus:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRawResponseData()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->rawResponseData:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setAccountStatus(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->accountStatus:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFamilySubscription(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->familySubscription:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsPurchaser(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isPurchaser:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsSubscribed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isSubscribed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsUnlinked(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->isUnlinked:Z

    .line 2
    .line 3
    return-void
.end method

.method public setRawResponseData(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->rawResponseData:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
