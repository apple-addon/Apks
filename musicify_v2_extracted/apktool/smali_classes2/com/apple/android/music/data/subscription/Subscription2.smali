.class public Lcom/apple/android/music/data/subscription/Subscription2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final SERVICETYPE_BUNDLE:Ljava/lang/String; = "bundle"

.field public static final SERVICETYPE_MUSIC:Ljava/lang/String; = "music"

.field public static final SERVICETYPE_MUSIC_V3:Ljava/lang/String; = "AppleMusic"


# instance fields
.field private childSubscriptions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation
.end field

.field private dayBefore:Ljava/lang/String;

.field private expirationDate:Ljava/lang/String;

.field private expirationTimestamp:J

.field private familyName:Ljava/lang/String;

.field private isAutoRenewEnabled:Z

.field private isEligibleForTrialCancellation:Z

.field private isInFreeTrialPeriod:Z

.field private latestPlan:Lcom/apple/android/music/data/subscription/Plan;

.field private publicationName:Ljava/lang/String;

.field private serviceType:Ljava/lang/String;

.field private showFamilyName:Z

.field private status:Ljava/lang/String;

.field private subscriptionId:Ljava/lang/String;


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
.method public getChildSubscriptions()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->childSubscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDayBefore()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->dayBefore:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpirationDate()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->expirationDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpirationTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->expirationTimestamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFamilyName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->familyName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLatestPlan()Lcom/apple/android/music/data/subscription/Plan;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->latestPlan:Lcom/apple/android/music/data/subscription/Plan;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPublicationName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->publicationName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getServiceType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStatus()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubscriptionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->subscriptionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isAutoRenewEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->isAutoRenewEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isEligibleForTrialCancellation()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->isEligibleForTrialCancellation:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInFreeTrialPeriod()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->isInFreeTrialPeriod:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShowFamilyName()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/Subscription2;->showFamilyName:Z

    .line 2
    .line 3
    return p0
.end method

.method public setAutoRenewEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/Subscription2;->isAutoRenewEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setChildSubscriptions(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/subscription/SubscriptionDetail;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/Subscription2;->childSubscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setEligibleForTrialCancellation(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/Subscription2;->isEligibleForTrialCancellation:Z

    .line 2
    .line 3
    return-void
.end method

.method public setInFreeTrialPeriod(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/Subscription2;->isInFreeTrialPeriod:Z

    .line 2
    .line 3
    return-void
.end method

.method public setServiceType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/Subscription2;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSubscriptionId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/Subscription2;->subscriptionId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
