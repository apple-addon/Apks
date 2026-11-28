.class final Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getActiveRoutesFlow()LQj/g;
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
        "Ljava/util/List<",
        "+",
        "LN4/m$g;",
        ">;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.mediarouter.cast.CastManager$getActiveRoutesFlow$1"
    f = "CastManager.kt"
    l = {
        0xa5,
        0xa7
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LPj/t;",
        "",
        "LN4/m$g;",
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
.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static final synthetic access$invokeSuspend$getRoutes(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->invokeSuspend$getRoutes(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->invokeSuspend$lambda$2(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$getRoutes(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager;",
            ")",
            "Ljava/util/List<",
            "LN4/m$g;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getMediaRouter$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, LN4/m;->f()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getRoutes(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_3

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    move-object v3, v2

    .line 37
    check-cast v3, LN4/m$g;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {}, LN4/m;->b()V

    .line 43
    .line 44
    .line 45
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    iget-object v4, v4, LN4/a;->w:LN4/m$g;

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    if-ne v4, v3, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-boolean v4, v3, LN4/m$g;->g:Z

    .line 57
    .line 58
    if-eqz v4, :cond_0

    .line 59
    .line 60
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getMediaRouteSelector$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/l;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v3, v4}, LN4/m$g;->h(LN4/l;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_0

    .line 69
    .line 70
    iget v3, v3, LN4/m$g;->n:I

    .line 71
    .line 72
    invoke-static {p0, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$isSupported(Lcom/apple/android/music/player/mediarouter/cast/CastManager;I)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_0

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string v0, "There is no default route.  The media router has not yet been fully initialized."

    .line 85
    .line 86
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p0

    .line 90
    :cond_3
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$invokeSuspend$getRoutes$$inlined$sortedBy$1;

    .line 91
    .line 92
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$invokeSuspend$getRoutes$$inlined$sortedBy$1;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-static {v1, p0}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method

.method private static final invokeSuspend$lambda$2(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getMediaRouter$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LN4/m;->j(LN4/m$a;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Ljava/util/List<",
            "+",
            "LN4/m$g;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LPj/t;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$1:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, LPj/t;

    .line 32
    .line 33
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, LPj/t;

    .line 43
    .line 44
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;

    .line 45
    .line 46
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 47
    .line 48
    invoke-direct {v1, p1, v4}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;-><init>(LPj/t;Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V

    .line 49
    .line 50
    .line 51
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 52
    .line 53
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getMediaRouter$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/m;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-object v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 58
    .line 59
    invoke-static {v5}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getMediaRouteSelector$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/l;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v4, v5, v1, v3}, LN4/m;->a(LN4/l;LN4/m$a;I)V

    .line 64
    .line 65
    .line 66
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 67
    .line 68
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->invokeSuspend$getRoutes(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$0:Ljava/lang/Object;

    .line 73
    .line 74
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$1:Ljava/lang/Object;

    .line 75
    .line 76
    iput v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->label:I

    .line 77
    .line 78
    invoke-interface {p1, v4, p0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    if-ne v3, v0, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    move-object v3, p1

    .line 86
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 87
    .line 88
    new-instance v4, Lcom/apple/android/music/player/mediarouter/cast/b;

    .line 89
    .line 90
    invoke-direct {v4, p1, v1}, Lcom/apple/android/music/player/mediarouter/cast/b;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;)V

    .line 91
    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$0:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->L$1:Ljava/lang/Object;

    .line 97
    .line 98
    iput v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->label:I

    .line 99
    .line 100
    invoke-static {v3, v4, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-ne p0, v0, :cond_4

    .line 105
    .line 106
    :goto_1
    return-object v0

    .line 107
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0
.end method
