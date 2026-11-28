.class public final Lnk/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnk/e$a;,
        Lnk/e$b;
    }
.end annotation


# instance fields
.field public volatile H:Z

.field public volatile L:Lnk/c;

.field public volatile M:Lnk/g;

.field public final a:Ljk/y;

.field public final b:Ljk/A;

.field public final c:Lnk/k;

.field public final d:Ljk/p;

.field public final e:Lnk/f;

.field public final f:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public g:Ljava/lang/Throwable;

.field public h:Lnk/d;

.field public j:Lnk/g;

.field public k:Lnk/c;

.field public l:Z

.field public x:Z

.field public y:Z


# direct methods
.method public constructor <init>(Ljk/y;Ljk/A;)V
    .locals 2

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "originalRequest"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lnk/e;->a:Ljk/y;

    .line 15
    .line 16
    iput-object p2, p0, Lnk/e;->b:Ljk/A;

    .line 17
    .line 18
    iget-object p2, p1, Ljk/y;->b:LI/k1;

    .line 19
    .line 20
    iget-object p2, p2, LI/k1;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p2, Lnk/k;

    .line 23
    .line 24
    iput-object p2, p0, Lnk/e;->c:Lnk/k;

    .line 25
    .line 26
    iget-object p2, p1, Ljk/y;->e:LJ4/R2;

    .line 27
    .line 28
    iget-object p2, p2, LJ4/R2;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p2, Ljk/p;

    .line 31
    .line 32
    const-string v0, "$this_asFactory"

    .line 33
    .line 34
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lnk/e;->d:Ljk/p;

    .line 38
    .line 39
    new-instance p2, Lnk/f;

    .line 40
    .line 41
    invoke-direct {p2, p0}, Lnk/f;-><init>(Lnk/e;)V

    .line 42
    .line 43
    .line 44
    iget p1, p1, Ljk/y;->Z:I

    .line 45
    .line 46
    int-to-long v0, p1

    .line 47
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 48
    .line 49
    invoke-virtual {p2, v0, v1}, Lwk/J;->g(J)Lwk/J;

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, Lnk/e;->e:Lnk/f;

    .line 53
    .line 54
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lnk/e;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    iput-boolean p1, p0, Lnk/e;->y:Z

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final a(Lnk/g;)V
    .locals 2

    .line 1
    sget-object v0, Lkk/b;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Lnk/e;->j:Lnk/g;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lnk/e;->j:Lnk/g;

    .line 8
    .line 9
    iget-object p1, p1, Lnk/g;->p:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Lnk/e$b;

    .line 12
    .line 13
    iget-object v1, p0, Lnk/e;->g:Ljava/lang/Throwable;

    .line 14
    .line 15
    invoke-direct {v0, p0, v1}, Lnk/e$b;-><init>(Lnk/e;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "Check failed."

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0
.end method

.method public final b(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(TE;)TE;"
        }
    .end annotation

    .line 1
    sget-object v0, Lkk/b;->a:[B

    .line 2
    .line 3
    iget-object v0, p0, Lnk/e;->j:Lnk/g;

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Lnk/e;->i()Ljava/net/Socket;

    .line 9
    .line 10
    .line 11
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit v0

    .line 13
    iget-object v2, p0, Lnk/e;->j:Lnk/g;

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v1}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v1, p0, Lnk/e;->d:Ljk/p;

    .line 23
    .line 24
    invoke-virtual {v1, p0, v0}, Ljk/p;->connectionReleased(Ljk/e;Ljk/j;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    if-nez v1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const-string p0, "Check failed."

    .line 32
    .line 33
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    monitor-exit v0

    .line 41
    throw p0

    .line 42
    :cond_3
    :goto_0
    iget-object v0, p0, Lnk/e;->e:Lnk/f;

    .line 43
    .line 44
    invoke-virtual {v0}, Lwk/b;->i()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_4

    .line 49
    .line 50
    move-object v0, p1

    .line 51
    goto :goto_1

    .line 52
    :cond_4
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 53
    .line 54
    const-string v1, "timeout"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 62
    .line 63
    .line 64
    :cond_5
    :goto_1
    if-eqz p1, :cond_6

    .line 65
    .line 66
    iget-object p1, p0, Lnk/e;->d:Ljk/p;

    .line 67
    .line 68
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p0, v0}, Ljk/p;->callFailed(Ljk/e;Ljava/io/IOException;)V

    .line 72
    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_6
    iget-object p1, p0, Lnk/e;->d:Ljk/p;

    .line 76
    .line 77
    invoke-virtual {p1, p0}, Ljk/p;->callEnd(Ljk/e;)V

    .line 78
    .line 79
    .line 80
    return-object v0
.end method

.method public final c()V
    .locals 2

    .line 1
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 2
    .line 3
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v0, Lsk/h;->b:Ljava/util/logging/Logger;

    .line 9
    .line 10
    sget-object v1, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Ljava/lang/Throwable;

    .line 19
    .line 20
    const-string v1, "response.body().close()"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    iput-object v0, p0, Lnk/e;->g:Ljava/lang/Throwable;

    .line 28
    .line 29
    iget-object v0, p0, Lnk/e;->d:Ljk/p;

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljk/p;->callStart(Ljk/e;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lnk/e;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lnk/e;->H:Z

    .line 8
    .line 9
    iget-object v0, p0, Lnk/e;->L:Lnk/c;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, v0, Lnk/c;->d:Lok/d;

    .line 14
    .line 15
    invoke-interface {v0}, Lok/d;->cancel()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lnk/e;->M:Lnk/g;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, v0, Lnk/g;->c:Ljava/net/Socket;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-static {v0}, Lkk/b;->e(Ljava/net/Socket;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    iget-object v0, p0, Lnk/e;->d:Ljk/p;

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljk/p;->canceled(Ljk/e;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final clone()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lnk/e;

    .line 2
    .line 3
    iget-object v1, p0, Lnk/e;->a:Ljk/y;

    .line 4
    .line 5
    iget-object p0, p0, Lnk/e;->b:Ljk/A;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Lnk/e;-><init>(Ljk/y;Ljk/A;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final d()Ljk/D;
    .locals 3

    .line 1
    iget-object v0, p0, Lnk/e;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lnk/e;->e:Lnk/f;

    .line 12
    .line 13
    invoke-virtual {v0}, Lwk/b;->h()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lnk/e;->c()V

    .line 17
    .line 18
    .line 19
    :try_start_0
    iget-object v0, p0, Lnk/e;->a:Ljk/y;

    .line 20
    .line 21
    iget-object v0, v0, Ljk/y;->a:Ljk/n;

    .line 22
    .line 23
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    :try_start_1
    iget-object v1, v0, Ljk/n;->d:Ljava/util/ArrayDeque;

    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 27
    .line 28
    .line 29
    :try_start_2
    monitor-exit v0

    .line 30
    invoke-virtual {p0}, Lnk/e;->f()Ljk/D;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    iget-object v1, p0, Lnk/e;->a:Ljk/y;

    .line 35
    .line 36
    iget-object v1, v1, Ljk/y;->a:Ljk/n;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    iget-object v2, v1, Ljk/n;->d:Ljava/util/ArrayDeque;

    .line 42
    .line 43
    invoke-virtual {v1, v2, p0}, Ljk/n;->b(Ljava/util/ArrayDeque;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_0

    .line 49
    :catchall_1
    move-exception v1

    .line 50
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 51
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 52
    :goto_0
    iget-object v1, p0, Lnk/e;->a:Ljk/y;

    .line 53
    .line 54
    iget-object v1, v1, Ljk/y;->a:Ljk/n;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    iget-object v2, v1, Ljk/n;->d:Ljava/util/ArrayDeque;

    .line 60
    .line 61
    invoke-virtual {v1, v2, p0}, Ljk/n;->b(Ljava/util/ArrayDeque;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_0
    const-string p0, "Already Executed"

    .line 66
    .line 67
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0
.end method

.method public final e(Z)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnk/e;->y:Z

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lnk/e;->L:Lnk/c;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object v1, p1, Lnk/c;->d:Lok/d;

    .line 17
    .line 18
    invoke-interface {v1}, Lok/d;->cancel()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    iget-object v2, p1, Lnk/c;->a:Lnk/e;

    .line 23
    .line 24
    invoke-virtual {v2, p1, v1, v1, v0}, Lnk/e;->g(Lnk/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 25
    .line 26
    .line 27
    :cond_0
    iput-object v0, p0, Lnk/e;->k:Lnk/c;

    .line 28
    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :try_start_1
    const-string p1, "released"

    .line 33
    .line 34
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    :goto_0
    monitor-exit p0

    .line 41
    throw p1
.end method

.method public final f()Ljk/D;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v2, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnk/e;->a:Ljk/y;

    .line 7
    .line 8
    iget-object v0, v0, Ljk/y;->c:Ljava/util/List;

    .line 9
    .line 10
    check-cast v0, Ljava/lang/Iterable;

    .line 11
    .line 12
    invoke-static {v0, v2}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lok/h;

    .line 16
    .line 17
    iget-object v1, p0, Lnk/e;->a:Ljk/y;

    .line 18
    .line 19
    invoke-direct {v0, v1}, Lok/h;-><init>(Ljk/y;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    new-instance v0, Lok/a;

    .line 26
    .line 27
    iget-object v1, p0, Lnk/e;->a:Ljk/y;

    .line 28
    .line 29
    iget-object v1, v1, Ljk/y;->k:Ljk/m;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lok/a;-><init>(Ljk/m;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    new-instance v0, Llk/a;

    .line 38
    .line 39
    iget-object v1, p0, Lnk/e;->a:Ljk/y;

    .line 40
    .line 41
    iget-object v1, v1, Ljk/y;->l:Ljk/c;

    .line 42
    .line 43
    invoke-direct {v0, v1}, Llk/a;-><init>(Ljk/c;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    sget-object v0, Lnk/a;->a:Lnk/a;

    .line 50
    .line 51
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lnk/e;->a:Ljk/y;

    .line 55
    .line 56
    iget-object v0, v0, Ljk/y;->d:Ljava/util/List;

    .line 57
    .line 58
    check-cast v0, Ljava/lang/Iterable;

    .line 59
    .line 60
    invoke-static {v0, v2}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 61
    .line 62
    .line 63
    new-instance v0, Lok/b;

    .line 64
    .line 65
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    new-instance v0, Lok/f;

    .line 72
    .line 73
    iget-object v5, p0, Lnk/e;->b:Ljk/A;

    .line 74
    .line 75
    iget-object v1, p0, Lnk/e;->a:Ljk/y;

    .line 76
    .line 77
    iget v6, v1, Ljk/y;->a0:I

    .line 78
    .line 79
    iget v7, v1, Ljk/y;->b0:I

    .line 80
    .line 81
    iget v8, v1, Ljk/y;->c0:I

    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    const/4 v4, 0x0

    .line 85
    move-object v1, p0

    .line 86
    invoke-direct/range {v0 .. v8}, Lok/f;-><init>(Lnk/e;Ljava/util/ArrayList;ILnk/c;Ljk/A;III)V

    .line 87
    .line 88
    .line 89
    const/4 p0, 0x0

    .line 90
    const/4 v2, 0x0

    .line 91
    :try_start_0
    iget-object v3, v1, Lnk/e;->b:Ljk/A;

    .line 92
    .line 93
    invoke-virtual {v0, v3}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iget-boolean v3, v1, Lnk/e;->H:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    .line 99
    if-nez v3, :cond_0

    .line 100
    .line 101
    invoke-virtual {v1, p0}, Lnk/e;->h(Ljava/io/IOException;)Ljava/io/IOException;

    .line 102
    .line 103
    .line 104
    return-object v0

    .line 105
    :cond_0
    :try_start_1
    invoke-static {v0}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 106
    .line 107
    .line 108
    new-instance v0, Ljava/io/IOException;

    .line 109
    .line 110
    const-string v3, "Canceled"

    .line 111
    .line 112
    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    :catchall_0
    move-exception v0

    .line 117
    goto :goto_0

    .line 118
    :catch_0
    move-exception v0

    .line 119
    const/4 v2, 0x1

    .line 120
    :try_start_2
    invoke-virtual {v1, v0}, Lnk/e;->h(Ljava/io/IOException;)Ljava/io/IOException;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const-string v3, "null cannot be cast to non-null type kotlin.Throwable"

    .line 125
    .line 126
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 130
    :goto_0
    if-nez v2, :cond_1

    .line 131
    .line 132
    invoke-virtual {v1, p0}, Lnk/e;->h(Ljava/io/IOException;)Ljava/io/IOException;

    .line 133
    .line 134
    .line 135
    :cond_1
    throw v0
.end method

.method public final g(Lnk/c;ZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(",
            "Lnk/c;",
            "ZZTE;)TE;"
        }
    .end annotation

    .line 1
    const-string v0, "exchange"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnk/e;->L:Lnk/c;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto :goto_4

    .line 15
    :cond_0
    monitor-enter p0

    .line 16
    const/4 p1, 0x1

    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    :try_start_0
    iget-boolean v1, p0, Lnk/e;->l:Z

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_5

    .line 27
    :cond_1
    :goto_0
    if-eqz p3, :cond_7

    .line 28
    .line 29
    iget-boolean v1, p0, Lnk/e;->x:Z

    .line 30
    .line 31
    if-eqz v1, :cond_7

    .line 32
    .line 33
    :cond_2
    if-eqz p2, :cond_3

    .line 34
    .line 35
    iput-boolean v0, p0, Lnk/e;->l:Z

    .line 36
    .line 37
    :cond_3
    if-eqz p3, :cond_4

    .line 38
    .line 39
    iput-boolean v0, p0, Lnk/e;->x:Z

    .line 40
    .line 41
    :cond_4
    iget-boolean p2, p0, Lnk/e;->l:Z

    .line 42
    .line 43
    if-nez p2, :cond_5

    .line 44
    .line 45
    iget-boolean p3, p0, Lnk/e;->x:Z

    .line 46
    .line 47
    if-nez p3, :cond_5

    .line 48
    .line 49
    move p3, p1

    .line 50
    goto :goto_1

    .line 51
    :cond_5
    move p3, v0

    .line 52
    :goto_1
    if-nez p2, :cond_6

    .line 53
    .line 54
    iget-boolean p2, p0, Lnk/e;->x:Z

    .line 55
    .line 56
    if-nez p2, :cond_6

    .line 57
    .line 58
    iget-boolean p2, p0, Lnk/e;->y:Z

    .line 59
    .line 60
    if-nez p2, :cond_6

    .line 61
    .line 62
    move v0, p1

    .line 63
    :cond_6
    move p2, v0

    .line 64
    move v0, p3

    .line 65
    goto :goto_2

    .line 66
    :cond_7
    move p2, v0

    .line 67
    :goto_2
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    monitor-exit p0

    .line 70
    if-eqz v0, :cond_8

    .line 71
    .line 72
    const/4 p3, 0x0

    .line 73
    iput-object p3, p0, Lnk/e;->L:Lnk/c;

    .line 74
    .line 75
    iget-object p3, p0, Lnk/e;->j:Lnk/g;

    .line 76
    .line 77
    if-eqz p3, :cond_8

    .line 78
    .line 79
    monitor-enter p3

    .line 80
    :try_start_1
    iget v0, p3, Lnk/g;->m:I

    .line 81
    .line 82
    add-int/2addr v0, p1

    .line 83
    iput v0, p3, Lnk/g;->m:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 84
    .line 85
    monitor-exit p3

    .line 86
    goto :goto_3

    .line 87
    :catchall_1
    move-exception p0

    .line 88
    :try_start_2
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 89
    throw p0

    .line 90
    :cond_8
    :goto_3
    if-eqz p2, :cond_9

    .line 91
    .line 92
    invoke-virtual {p0, p4}, Lnk/e;->b(Ljava/io/IOException;)Ljava/io/IOException;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_9
    :goto_4
    return-object p4

    .line 98
    :goto_5
    monitor-exit p0

    .line 99
    throw p1
.end method

.method public final h(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lnk/e;->y:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-boolean v1, p0, Lnk/e;->y:Z

    .line 8
    .line 9
    iget-boolean v0, p0, Lnk/e;->l:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lnk/e;->x:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lnk/e;->b(Ljava/io/IOException;)Ljava/io/IOException;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    return-object p1

    .line 32
    :goto_1
    monitor-exit p0

    .line 33
    throw p1
.end method

.method public final i()Ljava/net/Socket;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lnk/e;->j:Lnk/g;

    .line 3
    .line 4
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    sget-object v2, Lkk/b;->a:[B

    .line 8
    .line 9
    iget-object v2, v1, Lnk/g;->p:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v4, 0x0

    .line 16
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const/4 v6, -0x1

    .line 21
    if-eqz v5, :cond_1

    .line 22
    .line 23
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    check-cast v5, Ljava/lang/ref/Reference;

    .line 28
    .line 29
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-static {v5, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    add-int/2addr v4, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move v4, v6

    .line 43
    :goto_1
    if-eq v4, v6, :cond_6

    .line 44
    .line 45
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    iput-object v3, p0, Lnk/e;->j:Lnk/g;

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_5

    .line 56
    .line 57
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 58
    .line 59
    .line 60
    move-result-wide v4

    .line 61
    iput-wide v4, v1, Lnk/g;->q:J

    .line 62
    .line 63
    iget-object p0, p0, Lnk/e;->c:Lnk/k;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v2, Lkk/b;->a:[B

    .line 69
    .line 70
    iget-boolean v2, v1, Lnk/g;->j:Z

    .line 71
    .line 72
    iget-object v4, p0, Lnk/k;->c:Lmk/c;

    .line 73
    .line 74
    if-nez v2, :cond_3

    .line 75
    .line 76
    iget v2, p0, Lnk/k;->a:I

    .line 77
    .line 78
    if-nez v2, :cond_2

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    iget-object p0, p0, Lnk/k;->d:Lnk/j;

    .line 82
    .line 83
    invoke-static {v4, p0}, Lmk/c;->d(Lmk/c;Lmk/a;)V

    .line 84
    .line 85
    .line 86
    return-object v3

    .line 87
    :cond_3
    :goto_2
    iput-boolean v0, v1, Lnk/g;->j:Z

    .line 88
    .line 89
    iget-object p0, p0, Lnk/k;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 90
    .line 91
    invoke-virtual {p0, v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->remove(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_4

    .line 99
    .line 100
    invoke-virtual {v4}, Lmk/c;->a()V

    .line 101
    .line 102
    .line 103
    :cond_4
    iget-object p0, v1, Lnk/g;->d:Ljava/net/Socket;

    .line 104
    .line 105
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    return-object p0

    .line 109
    :cond_5
    return-object v3

    .line 110
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 111
    .line 112
    const-string v0, "Check failed."

    .line 113
    .line 114
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p0
.end method

.method public final isCanceled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lnk/e;->H:Z

    .line 2
    .line 3
    return p0
.end method

.method public final u()Ljk/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lnk/e;->b:Ljk/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z0(Ljk/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lnk/e;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-virtual {p0}, Lnk/e;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lnk/e;->a:Ljk/y;

    .line 15
    .line 16
    iget-object v0, v0, Ljk/y;->a:Ljk/n;

    .line 17
    .line 18
    new-instance v1, Lnk/e$a;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1}, Lnk/e$a;-><init>(Lnk/e;Ljk/f;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    monitor-enter v0

    .line 27
    :try_start_0
    iget-object p1, v0, Ljk/n;->b:Ljava/util/ArrayDeque;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lnk/e;->b:Ljk/A;

    .line 33
    .line 34
    iget-object p0, p0, Ljk/A;->a:Ljk/u;

    .line 35
    .line 36
    iget-object p0, p0, Ljk/u;->d:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p1, v0, Ljk/n;->c:Ljava/util/ArrayDeque;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Lnk/e$a;

    .line 55
    .line 56
    iget-object v3, v2, Lnk/e$a;->c:Lnk/e;

    .line 57
    .line 58
    iget-object v3, v3, Lnk/e;->b:Ljk/A;

    .line 59
    .line 60
    iget-object v3, v3, Ljk/A;->a:Ljk/u;

    .line 61
    .line 62
    iget-object v3, v3, Ljk/u;->d:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-object p1, v0, Ljk/n;->b:Ljava/util/ArrayDeque;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Lnk/e$a;

    .line 88
    .line 89
    iget-object v3, v2, Lnk/e$a;->c:Lnk/e;

    .line 90
    .line 91
    iget-object v3, v3, Lnk/e;->b:Ljk/A;

    .line 92
    .line 93
    iget-object v3, v3, Ljk/A;->a:Ljk/u;

    .line 94
    .line 95
    iget-object v3, v3, Ljk/u;->d:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_2

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    const/4 v2, 0x0

    .line 105
    :goto_0
    if-eqz v2, :cond_4

    .line 106
    .line 107
    iget-object p0, v2, Lnk/e$a;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 108
    .line 109
    iput-object p0, v1, Lnk/e$a;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 110
    .line 111
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    .line 113
    monitor-exit v0

    .line 114
    invoke-virtual {v0}, Ljk/n;->d()V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :catchall_0
    move-exception p0

    .line 119
    monitor-exit v0

    .line 120
    throw p0

    .line 121
    :cond_5
    const-string p0, "Already Executed"

    .line 122
    .line 123
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 124
    .line 125
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p1
.end method
