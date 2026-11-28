.class public abstract Lzh/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzk/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzk/a<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "rx3.buffer-size"

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Integer;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sput v0, Lzh/c;->a:I

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c(Lzh/e;Lzh/a;)LIh/e;
    .locals 1

    .line 1
    const-string v0, "mode is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LIh/e;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LIh/e;-><init>(Lzh/e;Lzh/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public final a(Lzh/f;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lzh/c;->g(Lzh/f;)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const-string v0, "subscriber is null"

    .line 8
    .line 9
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    new-instance v0, LPh/e;

    .line 13
    .line 14
    invoke-direct {v0, p1}, LPh/e;-><init>(Lzh/f;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lzh/c;->g(Lzh/f;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final b(J)LIh/c;
    .locals 9

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    sget-object v7, LWh/a;->b:LOh/b;

    .line 4
    .line 5
    sget-object v8, LRh/b;->INSTANCE:LRh/b;

    .line 6
    .line 7
    const-string v1, "unit is null"

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    const-string v0, "scheduler is null"

    .line 13
    .line 14
    invoke-static {v7, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    const-string v0, "bufferSupplier is null"

    .line 18
    .line 19
    invoke-static {v8, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const-string v0, "count"

    .line 23
    .line 24
    const v1, 0x7fffffff

    .line 25
    .line 26
    .line 27
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, LIh/c;

    .line 31
    .line 32
    move-wide v5, p1

    .line 33
    move-object v2, p0

    .line 34
    move-wide v3, p1

    .line 35
    invoke-direct/range {v1 .. v8}, LIh/c;-><init>(Lzh/c;JJLOh/b;LRh/b;)V

    .line 36
    .line 37
    .line 38
    return-object v1
.end method

.method public final d(LDh/g;II)Lzh/c;
    .locals 1

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "maxConcurrency"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    instance-of v0, p0, LTh/e;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p0, LTh/e;

    .line 21
    .line 22
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    sget-object p0, LIh/f;->b:LIh/f;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    new-instance p2, LIh/u;

    .line 32
    .line 33
    invoke-direct {p2, p0, p1}, LIh/u;-><init>(Ljava/lang/Object;LDh/g;)V

    .line 34
    .line 35
    .line 36
    return-object p2

    .line 37
    :cond_1
    new-instance v0, LIh/h;

    .line 38
    .line 39
    invoke-direct {v0, p0, p1, p2, p3}, LIh/h;-><init>(Lzh/c;LDh/g;II)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public final e(Lzh/l;)LIh/n;
    .locals 2

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    sget v0, Lzh/c;->a:I

    .line 7
    .line 8
    const-string v1, "bufferSize"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LIh/n;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1, v0}, LIh/n;-><init>(Lzh/c;Lzh/l;I)V

    .line 16
    .line 17
    .line 18
    return-object v1
.end method

.method public final f()LIh/r;
    .locals 2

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
    new-instance v1, LIh/r;

    .line 9
    .line 10
    invoke-direct {v1, p0, v0}, LIh/r;-><init>(Lzh/c;I)V

    .line 11
    .line 12
    .line 13
    return-object v1
.end method

.method public final g(Lzh/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/f<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "subscriber is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0, p1}, Lzh/c;->h(Lzh/f;)V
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

.method public abstract h(Lzh/f;)V
.end method
