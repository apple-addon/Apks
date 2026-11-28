.class public final Lcom/apple/android/music/utils/P0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lzh/m<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "toSuspendable() received a null Single; nothing to await"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p1, Lcom/apple/android/music/utils/P0$b;

    .line 32
    .line 33
    invoke-direct {p1, v0}, Lcom/apple/android/music/utils/P0$b;-><init>(LNj/l;)V

    .line 34
    .line 35
    .line 36
    new-instance v1, Lcom/apple/android/music/utils/P0$a;

    .line 37
    .line 38
    invoke-direct {v1, p1}, Lcom/apple/android/music/utils/P0$a;-><init>(Lcom/apple/android/music/utils/P0$b;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, LNj/l;->u(Loi/l;)V

    .line 42
    .line 43
    .line 44
    sget-object v1, LWh/a;->c:LOh/f;

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0, p1}, Lzh/m;->b(Lzh/o;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 58
    .line 59
    return-object p0
.end method
