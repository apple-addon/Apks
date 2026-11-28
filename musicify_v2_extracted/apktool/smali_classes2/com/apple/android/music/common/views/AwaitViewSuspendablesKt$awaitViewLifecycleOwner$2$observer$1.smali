.class public final Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Landroidx/lifecycle/C;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1",
        "Landroidx/lifecycle/K;",
        "Landroidx/lifecycle/C;",
        "value",
        "",
        "onChanged",
        "(Landroidx/lifecycle/C;)V",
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
.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Landroidx/lifecycle/C;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $this_awaitViewLifecycleOwner:Landroidx/fragment/app/o;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/o;",
            "LNj/j<",
            "-",
            "Landroidx/lifecycle/C;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;->$this_awaitViewLifecycleOwner:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;->$continuation:LNj/j;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Landroidx/lifecycle/C;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;->$this_awaitViewLifecycleOwner:Landroidx/fragment/app/o;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;->$continuation:LNj/j;

    invoke-interface {v0}, LNj/j;->isActive()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;->$continuation:LNj/j;

    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/lifecycle/C;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;->onChanged(Landroidx/lifecycle/C;)V

    return-void
.end method
