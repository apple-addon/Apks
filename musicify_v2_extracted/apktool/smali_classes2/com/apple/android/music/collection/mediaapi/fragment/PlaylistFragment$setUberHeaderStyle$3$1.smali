.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1",
        "Landroidx/lifecycle/K;",
        "",
        "value",
        "",
        "onChanged",
        "(I)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $bannerHeight:I

.field final synthetic $this_run:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->$this_run:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->$bannerHeight:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(I)V
    .locals 4

    if-lez p1, :cond_2

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->$this_run:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->$this_run:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 6
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    const/4 v2, 0x0

    .line 7
    const-string v3, "mBinding"

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    move-result v0

    add-int/2addr v0, p1

    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->$bannerHeight:I

    add-int/2addr v0, p1

    invoke-virtual {v1, v0}, Lq8/tb;->p0(I)V

    .line 8
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->$this_run:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->$this_run:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    if-eqz p0, :cond_0

    return-void

    .line 11
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    throw v2

    .line 12
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    throw v2

    .line 13
    :cond_2
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;->onChanged(I)V

    return-void
.end method
