.class public final Lcom/apple/android/music/utils/H;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;LNj/C;Loi/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LNj/C;",
            "Loi/p<",
            "-",
            "LNj/G;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "tag"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "dispatcher"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Ljava/lang/Throwable;

    .line 12
    .line 13
    const-string v0, "fireAndForget launched here"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, Lcom/apple/android/music/utils/H$a;

    .line 19
    .line 20
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 21
    .line 22
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const/4 p1, 0x3

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {p0, v0, v0, p2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    const-string v0, "tag"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 7
    .line 8
    sget-object v0, LXj/b;->b:LXj/b;

    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/utils/H$b;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/utils/H$b;-><init>(Ljava/lang/Runnable;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/utils/H;->a(Ljava/lang/String;LNj/C;Loi/p;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
