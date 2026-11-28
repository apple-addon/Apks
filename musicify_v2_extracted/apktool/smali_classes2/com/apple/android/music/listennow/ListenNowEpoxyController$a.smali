.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/B;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/lifecycle/C;

.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->a:Landroidx/lifecycle/C;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final executePendingRecommendationsRefresh()V
    .locals 2
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMRecommendationsToRefresh(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/listennow/RecommendationHelper$b;->a()Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1, v0}, Lcom/apple/android/music/listennow/RecommendationHelper;->c(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method public final pauseAllMotion()V
    .locals 0
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->pauseMotion()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final removeSelf()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->a:Landroidx/lifecycle/C;

    .line 5
    .line 6
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p0, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$setMViewLifecycleOwner$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final requeryExpiredInflectionPoints()V
    .locals 0
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$refreshInflectionPoints(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final restartMotionOnVisibleCards()V
    .locals 0
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->restartMotion()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
