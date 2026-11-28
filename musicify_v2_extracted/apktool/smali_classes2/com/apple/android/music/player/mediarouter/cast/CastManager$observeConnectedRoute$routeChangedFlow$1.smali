.class final Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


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
        "Lgi/i;",
        "Loi/p<",
        "LPj/t<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1"
    f = "CastManager.kt"
    l = {
        0x110
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LPj/t;",
        "",
        "<anonymous>",
        "(LPj/t;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $mediaRouter:LN4/m;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method public constructor <init>(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/m;",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->$mediaRouter:LN4/m;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic c(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->invokeSuspend$lambda$0(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$0(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN4/m;->j(LN4/m$a;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->$mediaRouter:LN4/m;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;-><init>(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LPj/t;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->L$0:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LPj/t;

    .line 28
    .line 29
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;

    .line 30
    .line 31
    invoke-direct {v1, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;-><init>(LPj/t;)V

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->$mediaRouter:LN4/m;

    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 37
    .line 38
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getMediaRouteSelector$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/l;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const/4 v5, 0x4

    .line 43
    invoke-virtual {v3, v4, v1, v5}, LN4/m;->a(LN4/l;LN4/m$a;I)V

    .line 44
    .line 45
    .line 46
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->$mediaRouter:LN4/m;

    .line 47
    .line 48
    new-instance v4, Lcom/apple/android/music/player/mediarouter/cast/c;

    .line 49
    .line 50
    invoke-direct {v4, v3, v1}, Lcom/apple/android/music/player/mediarouter/cast/c;-><init>(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;)V

    .line 51
    .line 52
    .line 53
    iput v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->label:I

    .line 54
    .line 55
    invoke-static {p1, v4, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, v0, :cond_2

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
