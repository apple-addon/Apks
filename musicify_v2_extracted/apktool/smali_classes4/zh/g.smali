.class public abstract Lzh/g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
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


# virtual methods
.method public final a(LDh/e;LDh/e;)LJh/b;
    .locals 1

    .line 1
    const-string v0, "onSuccess is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LJh/b;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LJh/b;-><init>(LDh/e;LDh/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lzh/g;->b(Lzh/h;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final b(Lzh/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lzh/g;->c(Lzh/h;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception p0

    .line 6
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Ljava/lang/NullPointerException;

    .line 10
    .line 11
    const-string v0, "subscribeActual failed"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :catch_0
    move-exception p0

    .line 21
    throw p0
.end method

.method public abstract c(Lzh/h;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-TT;>;)V"
        }
    .end annotation
.end method
