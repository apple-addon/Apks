.class public final synthetic LJ4/e4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:LJ4/G2;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LJ4/G2;LJ4/q2$e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/e4;->a:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/e4;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput p3, p0, LJ4/e4;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LZf/q;

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LJ4/v4;

    .line 8
    .line 9
    const-string v0, "SessionResult must not be null"

    .line 10
    .line 11
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_3

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :catch_1
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :goto_0
    const-string v0, "Session operation failed"

    .line 20
    .line 21
    invoke-static {v0, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, LJ4/v4;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    instance-of p1, p1, Ljava/lang/UnsupportedOperationException;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const/4 p1, -0x6

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    const/4 p1, -0x1

    .line 37
    :goto_1
    invoke-direct {v0, p1}, LJ4/v4;-><init>(I)V

    .line 38
    .line 39
    .line 40
    move-object p1, v0

    .line 41
    goto :goto_3

    .line 42
    :goto_2
    const-string v0, "Session operation cancelled"

    .line 43
    .line 44
    invoke-static {v0, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, LJ4/v4;

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    invoke-direct {p1, v0}, LJ4/v4;-><init>(I)V

    .line 51
    .line 52
    .line 53
    :goto_3
    iget-object v0, p0, LJ4/e4;->b:LJ4/q2$e;

    .line 54
    .line 55
    iget v1, p0, LJ4/e4;->c:I

    .line 56
    .line 57
    iget-object p0, p0, LJ4/e4;->a:LJ4/G2;

    .line 58
    .line 59
    invoke-static {p0, v0, v1, p1}, LJ4/i4;->Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method
