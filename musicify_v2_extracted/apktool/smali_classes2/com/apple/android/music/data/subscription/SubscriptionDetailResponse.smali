.class public Lcom/apple/android/music/data/subscription/SubscriptionDetailResponse;
.super Lcom/apple/android/music/model/BaseResponse;
.source "MusicApp"


# instance fields
.field private subscriptionDetail:Lcom/apple/android/music/data/subscription/SubscriptionDetail;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getSubscription()Lcom/apple/android/music/data/subscription/SubscriptionDetail;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/SubscriptionDetailResponse;->subscriptionDetail:Lcom/apple/android/music/data/subscription/SubscriptionDetail;

    .line 2
    .line 3
    return-object p0
.end method
