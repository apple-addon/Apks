.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;->observeConnectedRoute(LN4/m;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "Lca/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1",
        "LQj/g;",
        "LQj/h;",
        "collector",
        "",
        "collect",
        "(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "kotlinx-coroutines-core"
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
.field final synthetic $mediaRouter$inlined:LN4/m;

.field final synthetic $this_unsafeTransform$inlined:LQj/g;

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method public constructor <init>(LQj/g;Lcom/apple/android/music/player/mediarouter/cast/CastManager;LN4/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;->$this_unsafeTransform$inlined:LQj/g;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;->$mediaRouter$inlined:LN4/m;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;->$this_unsafeTransform$inlined:LQj/g;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1$2;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;->$mediaRouter$inlined:LN4/m;

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1$2;-><init>(LQj/h;Lcom/apple/android/music/player/mediarouter/cast/CastManager;LN4/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 17
    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method
