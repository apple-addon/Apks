.class public final LPb/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Llb/b$a;

.field public b:Lw2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw2/a<",
            "Lcom/apple/android/music/storeapi/model/Bag;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lw2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw2/a<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LPb/a;->c:Lw2/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lw2/a;->accept(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Llb/a;->a()LCk/b0;

    .line 14
    .line 15
    .line 16
    const-string p0, "throwable"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    :catch_0
    return-void
.end method

.method public final b()V
    .locals 6

    .line 1
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LPb/a;->a:Llb/b$a;

    .line 6
    .line 7
    const-string v2, "cacheOptions"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v2, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    new-instance v4, Llb/c;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-direct {v4, v0, v1, v5}, Llb/c;-><init>(Llb/b;Llb/b$a;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    invoke-static {v2, v3, v5, v4, v0}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, LNj/x0;->z()Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, LNj/x0;->e0()Z

    .line 42
    .line 43
    .line 44
    new-instance v1, LI/T;

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    invoke-direct {v1, p0, v2, v0}, LI/T;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :catch_0
    move-exception v0

    .line 55
    invoke-virtual {p0, v0}, LPb/a;->a(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method
