.class public final synthetic LJ4/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:LZf/q;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LJ4/e1;LZf/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/O;->a:LJ4/e1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/O;->b:LZf/q;

    .line 7
    .line 8
    iput p3, p0, LJ4/O;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/O;->b:LZf/q;

    .line 2
    .line 3
    iget v1, p0, LJ4/O;->c:I

    .line 4
    .line 5
    iget-object p0, p0, LJ4/O;->a:LJ4/e1;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LJ4/v4;

    .line 15
    .line 16
    const-string v2, "SessionResult must not be null"

    .line 17
    .line 18
    invoke-static {v0, v2}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :catch_0
    move-exception v0

    .line 23
    goto :goto_0

    .line 24
    :catch_1
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :goto_0
    const-string v2, "Session operation failed"

    .line 27
    .line 28
    invoke-static {v2, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, LJ4/v4;

    .line 32
    .line 33
    const/4 v2, -0x1

    .line 34
    invoke-direct {v0, v2}, LJ4/v4;-><init>(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :goto_1
    const-string v2, "Session operation cancelled"

    .line 39
    .line 40
    invoke-static {v2, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, LJ4/v4;

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    invoke-direct {v0, v2}, LJ4/v4;-><init>(I)V

    .line 47
    .line 48
    .line 49
    :goto_2
    iget-object v2, p0, LJ4/e1;->D:LJ4/r;

    .line 50
    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_0
    :try_start_1
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 55
    .line 56
    invoke-virtual {v0}, LJ4/v4;->b()Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v2, p0, v1, v0}, LJ4/r;->z2(LJ4/q;ILandroid/os/Bundle;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :catch_2
    const-string p0, "Error in sending"

    .line 65
    .line 66
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :goto_3
    return-void
.end method
