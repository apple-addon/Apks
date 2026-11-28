.class public abstract Lzh/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/j<",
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

.method public static h(Ljava/lang/Object;)LKh/n;
    .locals 1

    .line 1
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LKh/n;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LKh/n;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public final d(Lzh/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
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
    invoke-virtual {p0, p1}, Lzh/i;->k(Lzh/k;)V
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
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Ljava/lang/NullPointerException;

    .line 18
    .line 19
    const-string v0, "Actually not, but can\'t throw other exceptions due to RS"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :catch_0
    move-exception p0

    .line 29
    throw p0
.end method

.method public final e(JLjava/util/concurrent/TimeUnit;)LKh/c;
    .locals 6

    .line 1
    sget-object v5, LWh/a;->b:LOh/b;

    .line 2
    .line 3
    const-string v0, "unit is null"

    .line 4
    .line 5
    invoke-static {p3, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v0, "scheduler is null"

    .line 9
    .line 10
    invoke-static {v5, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    new-instance v0, LKh/c;

    .line 14
    .line 15
    move-object v1, p0

    .line 16
    move-wide v2, p1

    .line 17
    move-object v4, p3

    .line 18
    invoke-direct/range {v0 .. v5}, LKh/c;-><init>(Lzh/i;JLjava/util/concurrent/TimeUnit;LOh/b;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final f(LDh/h;)LKh/j;
    .locals 1

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LKh/j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LKh/j;-><init>(Lzh/i;LDh/h;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final g(LDh/g;I)Lzh/i;
    .locals 2

    .line 1
    sget v0, Lzh/c;->a:I

    .line 2
    .line 3
    const-string v1, "maxConcurrency"

    .line 4
    .line 5
    invoke-static {p2, v1}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "bufferSize"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    instance-of v1, p0, LTh/e;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    check-cast p0, LTh/e;

    .line 18
    .line 19
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    sget-object p0, LKh/i;->a:LKh/i;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    new-instance p2, LKh/s$b;

    .line 29
    .line 30
    invoke-direct {p2, p0, p1}, LKh/s$b;-><init>(Ljava/lang/Object;LDh/g;)V

    .line 31
    .line 32
    .line 33
    return-object p2

    .line 34
    :cond_1
    new-instance v1, LKh/k;

    .line 35
    .line 36
    invoke-direct {v1, p0, p1, p2, v0}, LKh/k;-><init>(Lzh/i;LDh/g;II)V

    .line 37
    .line 38
    .line 39
    return-object v1
.end method

.method public final i(Lzh/l;)LKh/p;
    .locals 2

    .line 1
    sget v0, Lzh/c;->a:I

    .line 2
    .line 3
    const-string v1, "scheduler is null"

    .line 4
    .line 5
    invoke-static {p1, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v1, "bufferSize"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LKh/p;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1, v0}, LKh/p;-><init>(Lzh/i;Lzh/l;I)V

    .line 16
    .line 17
    .line 18
    return-object v1
.end method

.method public final j(LDh/e;LDh/e;)LHh/i;
    .locals 1

    .line 1
    const-string v0, "onNext is null"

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
    new-instance v0, LHh/i;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2}, LHh/i;-><init>(LDh/e;LDh/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lzh/i;->d(Lzh/k;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public abstract k(Lzh/k;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final l(LOh/f;)LKh/u;
    .locals 1

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LKh/u;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LKh/u;-><init>(Lzh/i;LOh/f;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final m(LDh/g;)Lzh/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "LDh/g<",
            "-TT;+",
            "Lzh/j<",
            "+TR;>;>;)",
            "Lzh/i<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget v0, Lzh/c;->a:I

    .line 2
    .line 3
    const-string v1, "bufferSize"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v1, p0, LTh/e;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    check-cast p0, LTh/e;

    .line 13
    .line 14
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    sget-object p0, LKh/i;->a:LKh/i;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    new-instance v0, LKh/s$b;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, LKh/s$b;-><init>(Ljava/lang/Object;LDh/g;)V

    .line 26
    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    new-instance v1, LKh/v;

    .line 30
    .line 31
    invoke-direct {v1, p0, p1, v0}, LKh/v;-><init>(Lzh/i;LDh/g;I)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method

.method public final n()LKh/r;
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    sget-object v1, LWh/a;->b:LOh/b;

    .line 4
    .line 5
    const-string v2, "unit is null"

    .line 6
    .line 7
    invoke-static {v0, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    const-string v0, "scheduler is null"

    .line 11
    .line 12
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    new-instance v0, LKh/r;

    .line 16
    .line 17
    invoke-direct {v0, p0, v1}, LKh/r;-><init>(Lzh/i;LOh/b;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final o(J)LKh/y;
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    sget-object v1, LWh/a;->b:LOh/b;

    .line 4
    .line 5
    const-string v2, "unit is null"

    .line 6
    .line 7
    invoke-static {v0, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    const-string v0, "scheduler is null"

    .line 11
    .line 12
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    new-instance v0, LKh/y;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1, p2, v1}, LKh/y;-><init>(Lzh/i;JLOh/b;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method
