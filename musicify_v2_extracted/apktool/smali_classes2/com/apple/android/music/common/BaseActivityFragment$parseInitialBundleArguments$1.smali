.class public final Lcom/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/BaseActivityFragment;->parseInitialBundleArguments()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Runnable;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1",
        "Landroidx/lifecycle/K;",
        "Ljava/lang/Runnable;",
        "playAction",
        "",
        "onChanged",
        "(Ljava/lang/Runnable;)V",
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
.field final synthetic $playerViewModel$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lai/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1;->$playerViewModel$delegate:Lai/k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Runnable;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1;->onChanged(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onChanged(Ljava/lang/Runnable;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1;->$playerViewModel$delegate:Lai/k;

    invoke-static {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->access$parseInitialBundleArguments$lambda$0(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getLivePlayAction()Landroidx/lifecycle/H;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 3
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment$parseInitialBundleArguments$1;->$playerViewModel$delegate:Lai/k;

    invoke-static {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->access$parseInitialBundleArguments$lambda$0(Lai/k;)Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    move-result-object p0

    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->clearPlayAction()V

    :cond_0
    return-void
.end method
