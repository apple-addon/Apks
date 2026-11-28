.class public Lcom/apple/android/music/data/subscription/SubscriptionInfoState;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public hasSubscriptionRenewalOptions:Z

.field public isActive:Z

.field public isActiveOrRenewJobStillAround:Z

.field public isAutoRenewEnabled:Z

.field public isDiscontinued:Z

.field public isRenewJobStillAround:Z

.field public isSubscriptionActive:Z

.field public isSubscriptionInFreeTrialPeriod:Z

.field public isSubscriptionInactiveDueToExpiry:Z

.field public isSubscriptionInactiveDueToRefund:Z

.field public isSubscriptionPriceIncreased:Z

.field public shouldHideSubscription:Z

.field public showAutoRenewForInactiveSubscription:Z

.field public subscriptionActiveAndAutorenew:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/data/subscription/SubscriptionInfoState;->isAutoRenewEnabled:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public isActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionInfoState;->isActive:Z

    .line 2
    .line 3
    return p0
.end method

.method public isAutoRenewEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionInfoState;->isAutoRenewEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSubscriptionActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionInfoState;->isSubscriptionActive:Z

    .line 2
    .line 3
    return p0
.end method

.method public setActive(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/SubscriptionInfoState;->isActive:Z

    .line 2
    .line 3
    return-void
.end method

.method public setAutoRenewEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/SubscriptionInfoState;->isAutoRenewEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSubscriptionActive(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/SubscriptionInfoState;->isSubscriptionActive:Z

    .line 2
    .line 3
    return-void
.end method
