.class public final Lcom/apple/android/music/utils/n0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1"
    f = "LyricsCoroutines.kt"
    l = {
        0x11e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LJ4/x;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(LJ4/x;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/x;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/utils/n0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/n0;->c:LJ4/x;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/n0;->d:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/n0;->e:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lcom/apple/android/music/utils/n0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/utils/n0;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/utils/n0;->e:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/utils/n0;->c:LJ4/x;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/utils/n0;-><init>(LJ4/x;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/utils/n0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/n0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/n0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/n0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/utils/n0;->a:I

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
    iget-object p0, p0, Lcom/apple/android/music/utils/n0;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LNj/G;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/utils/n0;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    :try_start_1
    new-instance v1, Lcom/apple/android/music/utils/n0$a;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/apple/android/music/utils/n0;->c:LJ4/x;

    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/utils/n0;->d:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v5, p0, Lcom/apple/android/music/utils/n0;->e:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-direct {v1, v3, v4, v5, v6}, Lcom/apple/android/music/utils/n0$a;-><init>(LJ4/x;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/utils/n0;->b:Ljava/lang/Object;

    .line 48
    .line 49
    iput v2, p0, Lcom/apple/android/music/utils/n0;->a:I

    .line 50
    .line 51
    const-wide/16 v2, 0x1388

    .line 52
    .line 53
    invoke-static {v2, v3, v1, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1

    .line 57
    if-ne p0, v0, :cond_2

    .line 58
    .line 59
    return-object v0

    .line 60
    :catch_1
    move-exception p0

    .line 61
    move-object v7, p1

    .line 62
    move-object p1, p0

    .line 63
    move-object p0, v7

    .line 64
    :goto_0
    const-string v0, "awaitPlaybackQueuedAndSkipTo(): Awaiting for the next playback item to be queued did not complete within the timeout (5000 ms)"

    .line 65
    .line 66
    invoke-static {p0, v0, p1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
