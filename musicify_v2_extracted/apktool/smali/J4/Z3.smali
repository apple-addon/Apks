.class public final synthetic LJ4/Z3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:LJ4/q2$e;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LJ4/q2$e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/Z3;->a:LJ4/q2$e;

    .line 5
    .line 6
    iput p2, p0, LJ4/Z3;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/Z3;->a:LJ4/q2$e;

    .line 2
    .line 3
    iget p0, p0, LJ4/Z3;->b:I

    .line 4
    .line 5
    check-cast p1, LZf/q;

    .line 6
    .line 7
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, LJ4/u;

    .line 12
    .line 13
    const-string v1, "LibraryResult must not be null"

    .line 14
    .line 15
    invoke-static {p1, v1}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :goto_0
    const-string v1, "Library operation failed"

    .line 24
    .line 25
    invoke-static {v1, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, -0x1

    .line 29
    invoke-static {p1}, LJ4/u;->b(I)LJ4/u;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_2

    .line 34
    :goto_1
    const-string v1, "Library operation cancelled"

    .line 35
    .line 36
    invoke-static {v1, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    invoke-static {p1}, LJ4/u;->b(I)LJ4/u;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :goto_2
    :try_start_1
    iget-object v1, v0, LJ4/q2$e;->d:LJ4/q2$d;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-interface {v1, p0, p1}, LJ4/q2$d;->k(ILJ4/u;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    .line 50
    .line 51
    .line 52
    goto :goto_3

    .line 53
    :catch_2
    move-exception p0

    .line 54
    new-instance p1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    const-string v1, "Failed to send result to browser "

    .line 57
    .line 58
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :goto_3
    return-void
.end method
