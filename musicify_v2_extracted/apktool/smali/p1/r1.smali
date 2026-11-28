.class public interface abstract Lp1/r1;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public a()J
    .locals 6

    .line 1
    const/high16 p0, -0x80000000

    .line 2
    .line 3
    int-to-long v0, p0

    .line 4
    const/16 p0, 0x20

    .line 5
    .line 6
    shl-long v2, v0, p0

    .line 7
    .line 8
    const-wide v4, 0xffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    and-long/2addr v0, v4

    .line 14
    or-long/2addr v0, v2

    .line 15
    return-wide v0
.end method

.method public abstract b()Z
.end method
