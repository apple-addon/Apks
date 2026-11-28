.class public abstract Lzh/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/q<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static e(Ljava/lang/Throwable;)LMh/h;
    .locals 1

    .line 1
    new-instance v0, LFh/a$i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LFh/a$i;-><init>(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LMh/h;

    .line 7
    .line 8
    invoke-direct {p0, v0}, LMh/h;-><init>(LFh/a$i;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public static g(Ljava/lang/Object;)LMh/k;
    .locals 1

    .line 1
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LMh/k;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LMh/k;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;
    .locals 2

    .line 1
    const-string v0, "source2 is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LFh/a$a;

    .line 7
    .line 8
    invoke-direct {v0, p2}, LFh/a$a;-><init>(LDh/c;)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x2

    .line 12
    new-array p2, p2, [Lzh/q;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, p2, v1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, p2, p0

    .line 19
    .line 20
    new-instance p0, LMh/r;

    .line 21
    .line 22
    invoke-direct {p0, p2, v0}, LMh/r;-><init>([Lzh/q;LDh/g;)V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public static n(Lzh/m;Lzh/m;Lzh/m;Lzh/m;LDh/f;)Lzh/m;
    .locals 2

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, LFh/a$c;

    .line 22
    .line 23
    invoke-direct {v0, p4}, LFh/a$c;-><init>(LDh/f;)V

    .line 24
    .line 25
    .line 26
    const/4 p4, 0x4

    .line 27
    new-array p4, p4, [Lzh/q;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    aput-object p0, p4, v1

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    aput-object p1, p4, p0

    .line 34
    .line 35
    const/4 p0, 0x2

    .line 36
    aput-object p2, p4, p0

    .line 37
    .line 38
    const/4 p0, 0x3

    .line 39
    aput-object p3, p4, p0

    .line 40
    .line 41
    new-instance p0, LMh/r;

    .line 42
    .line 43
    invoke-direct {p0, p4, v0}, LMh/r;-><init>([Lzh/q;LDh/g;)V

    .line 44
    .line 45
    .line 46
    return-object p0
.end method


# virtual methods
.method public final b(Lzh/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "observer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0, p1}, Lzh/m;->k(Lzh/o;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p0

    .line 11
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/lang/NullPointerException;

    .line 15
    .line 16
    const-string v0, "subscribeActual failed"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :catch_0
    move-exception p0

    .line 26
    throw p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    new-instance v0, LHh/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lzh/m;->b(Lzh/o;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->getCount()J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    const-wide/16 v4, 0x0

    .line 15
    .line 16
    cmp-long p0, v2, v4

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    iput-boolean v1, v0, LHh/e;->d:Z

    .line 26
    .line 27
    iget-object v0, v0, LHh/e;->c:LAh/b;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-static {p0}, LRh/f;->c(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    throw p0

    .line 39
    :cond_1
    :goto_0
    iget-object p0, v0, LHh/e;->b:Ljava/lang/Throwable;

    .line 40
    .line 41
    if-nez p0, :cond_2

    .line 42
    .line 43
    iget-object p0, v0, LHh/e;->a:Ljava/lang/Object;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    invoke-static {p0}, LRh/f;->c(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    throw p0
.end method

.method public final f(LDh/g;)LMh/i;
    .locals 1

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LMh/i;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LMh/i;-><init>(Lzh/m;LDh/g;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final h(LDh/g;)LMh/l;
    .locals 1

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LMh/l;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LMh/l;-><init>(Lzh/m;LDh/g;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final i(Lzh/l;)LMh/m;
    .locals 1

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LMh/m;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LMh/m;-><init>(Lzh/m;Lzh/l;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final j(LDh/e;LDh/e;)LHh/f;
    .locals 1

    .line 1
    const-string v0, "onSuccess is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "onError is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LHh/f;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2}, LHh/f;-><init>(LDh/e;LDh/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lzh/m;->b(Lzh/o;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public abstract k(Lzh/o;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final l(Lzh/l;)LMh/o;
    .locals 1

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LMh/o;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LMh/o;-><init>(Lzh/m;Lzh/l;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
