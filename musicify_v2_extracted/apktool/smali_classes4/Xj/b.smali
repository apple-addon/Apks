.class public final LXj/b;
.super LNj/i0;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Executor;


# static fields
.field public static final b:LXj/b;

.field public static final c:LNj/C;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LXj/b;

    .line 2
    .line 3
    invoke-direct {v0}, LNj/i0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LXj/b;->b:LXj/b;

    .line 7
    .line 8
    sget-object v0, LXj/j;->b:LXj/j;

    .line 9
    .line 10
    sget v1, LUj/z;->a:I

    .line 11
    .line 12
    const/16 v2, 0x40

    .line 13
    .line 14
    if-ge v2, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v1, v2

    .line 18
    :goto_0
    const/16 v2, 0xc

    .line 19
    .line 20
    const-string v3, "kotlinx.coroutines.io.parallelism"

    .line 21
    .line 22
    invoke-static {v1, v2, v3}, LBh/b;->i(IILjava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v1, v2}, LXj/j;->v0(ILjava/lang/String;)LNj/C;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LXj/b;->c:LNj/C;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final c0(Lei/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    sget-object p0, LXj/b;->c:LNj/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LNj/C;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final close()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "Cannot be invoked on Dispatchers.IO"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object v0, Lei/f;->a:Lei/f;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LXj/b;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final l0(Lei/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    sget-object p0, LXj/b;->c:LNj/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LNj/C;->l0(Lei/e;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Dispatchers.IO"

    .line 2
    .line 3
    return-object p0
.end method

.method public final v0(ILjava/lang/String;)LNj/C;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    sget-object p2, LXj/j;->b:LXj/j;

    .line 3
    .line 4
    invoke-virtual {p2, p1, p0}, LXj/j;->v0(ILjava/lang/String;)LNj/C;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final z0()Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    return-object p0
.end method
