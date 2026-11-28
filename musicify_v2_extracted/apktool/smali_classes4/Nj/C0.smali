.class public final LNj/C0;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/r0;


# static fields
.field public static final a:LNj/C0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LNj/C0;

    .line 2
    .line 3
    sget-object v1, LNj/r0$a;->a:LNj/r0$a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LNj/C0;->a:LNj/C0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final G(Loi/l;)LNj/a0;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lkotlin/Unit;",
            ">;)",
            "LNj/a0;"
        }
    .end annotation

    .line 1
    sget-object p0, LNj/D0;->a:LNj/D0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p1, "This job is always active"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final S(ZZLNj/v0;)LNj/a0;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    sget-object p0, LNj/D0;->a:LNj/D0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final a(Ljava/util/concurrent/CancellationException;)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method

.method public final e0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final i()Ljava/util/concurrent/CancellationException;
    .locals 1
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "This job is always active"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final isActive()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final p(LNj/x0;)LNj/p;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    sget-object p0, LNj/D0;->a:LNj/D0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final start()Z
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "NonCancellable"

    .line 2
    .line 3
    return-object p0
.end method

.method public final z()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
