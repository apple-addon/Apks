.class final Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3"
    f = "CastControllerDialogFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "sessionState",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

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
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->invoke(Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;

    .line 13
    .line 14
    instance-of v0, p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 19
    .line 20
    check-cast p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;->getSession()Lce/e;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$setCastSession$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lce/e;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 30
    .line 31
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updateCastInfo(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    instance-of p1, p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 40
    .line 41
    invoke-static {p1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object p1, p1, LO4/w;->b:LR4/m;

    .line 46
    .line 47
    invoke-virtual {p1}, LR4/m;->f()LO4/G;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 54
    .line 55
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 68
    .line 69
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0
.end method
