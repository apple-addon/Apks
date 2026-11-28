.class public Lcom/apple/android/music/data/subscription/ChildSubscription;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private isAutoRenewEnabled:Z

.field private isEligibleForTrialCancellation:Z

.field private isInFreeTrialPeriod:Z

.field private serviceType:Ljava/lang/String;

.field private subscriptionId:I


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
.method public isEligibleForTrialCancellation()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/ChildSubscription;->isEligibleForTrialCancellation:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInFreeTrialPeriod()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/ChildSubscription;->isInFreeTrialPeriod:Z

    .line 2
    .line 3
    return p0
.end method
