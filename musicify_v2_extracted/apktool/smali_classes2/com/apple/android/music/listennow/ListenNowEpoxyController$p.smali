.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/R0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildFriendsUpsell(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$p;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    instance-of p1, p2, Lab/d;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-static {p1}, Lja/T0;->k(Z)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$p;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMViewModel$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->notifyRecommendationsUpdated()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
