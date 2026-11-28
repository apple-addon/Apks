.class public final Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/player/viewmodel/a<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1",
        "Landroidx/lifecycle/K;",
        "Lcom/apple/android/music/player/viewmodel/a;",
        "event",
        "",
        "onChanged",
        "(Lcom/apple/android/music/player/viewmodel/a;)V",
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
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $this_awaitUnhandledEvent:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Ljava/lang/Object;",
            ">;>;",
            "LNj/j<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;->$this_awaitUnhandledEvent:Landroidx/lifecycle/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;->$continuation:LNj/j;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/player/viewmodel/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/viewmodel/a<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_1

    .line 1
    iget-boolean v0, p1, Lcom/apple/android/music/player/viewmodel/a;->b:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p1, Lcom/apple/android/music/player/viewmodel/a;->b:Z

    .line 3
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/a;->a:Ljava/lang/Object;

    :goto_0
    if-eqz p1, :cond_1

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;->$this_awaitUnhandledEvent:Landroidx/lifecycle/H;

    iget-object v1, p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;->$continuation:LNj/j;

    .line 5
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 6
    invoke-interface {v1, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 7
    check-cast p1, Lcom/apple/android/music/player/viewmodel/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;->onChanged(Lcom/apple/android/music/player/viewmodel/a;)V

    return-void
.end method
