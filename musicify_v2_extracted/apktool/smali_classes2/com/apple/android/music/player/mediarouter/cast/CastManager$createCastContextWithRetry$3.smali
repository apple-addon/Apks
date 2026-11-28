.class final Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;->createCastContextWithRetry(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "LQj/h<",
        "-",
        "Lce/b;",
        ">;",
        "Ljava/lang/Throwable;",
        "Ljava/lang/Long;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.mediarouter.cast.CastManager$createCastContextWithRetry$3"
    f = "CastManager.kt"
    l = {
        0xd0
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0007\u001a\u00020\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "LQj/h;",
        "Lce/b;",
        "",
        "cause",
        "",
        "attempt",
        "",
        "<anonymous>",
        "(LQj/h;Ljava/lang/Throwable;J)Z"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $delayMillis:J

.field final synthetic $retryCount:I

.field synthetic J$0:J

.field synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(JILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->$delayMillis:J

    .line 2
    .line 3
    iput p3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->$retryCount:I

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(LQj/h;Ljava/lang/Throwable;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "-",
            "Lce/b;",
            ">;",
            "Ljava/lang/Throwable;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;

    iget-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->$delayMillis:J

    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->$retryCount:I

    invoke-direct {p1, v0, v1, p0, p5}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;-><init>(JILkotlin/coroutines/Continuation;)V

    iput-object p2, p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->L$0:Ljava/lang/Object;

    iput-wide p3, p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->J$0:J

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 2
    move-object v1, p1

    check-cast v1, LQj/h;

    move-object v2, p2

    check-cast v2, Ljava/lang/Throwable;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    move-object v5, p4

    check-cast v5, Lkotlin/coroutines/Continuation;

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->invoke(LQj/h;Ljava/lang/Throwable;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->label:I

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
    iget-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->J$0:J

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->L$0:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Ljava/lang/Throwable;

    .line 30
    .line 31
    iget-wide v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->J$0:J

    .line 32
    .line 33
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    iget-wide v5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->$delayMillis:J

    .line 37
    .line 38
    iput-wide v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->J$0:J

    .line 39
    .line 40
    iput v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->label:I

    .line 41
    .line 42
    invoke-static {v5, v6, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_2

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_2
    move-wide v0, v3

    .line 50
    :goto_0
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;->$retryCount:I

    .line 51
    .line 52
    int-to-long p0, p0

    .line 53
    cmp-long p0, v0, p0

    .line 54
    .line 55
    if-gez p0, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    const/4 v2, 0x0

    .line 59
    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method
