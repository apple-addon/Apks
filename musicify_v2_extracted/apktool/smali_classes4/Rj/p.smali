.class public final LRj/p;
.super LUj/u;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LUj/u<",
        "TT;>;"
    }
.end annotation


# virtual methods
.method public final U(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LRj/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, LNj/x0;->P(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
