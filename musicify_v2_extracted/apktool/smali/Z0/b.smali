.class public final LZ0/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LV0/O;I)LZ0/a;
    .locals 6

    .line 1
    invoke-interface {p0}, LV0/O;->g()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, LV0/O;->e()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-long v2, v0

    .line 10
    const/16 v0, 0x20

    .line 11
    .line 12
    shl-long/2addr v2, v0

    .line 13
    int-to-long v0, v1

    .line 14
    const-wide v4, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr v0, v4

    .line 20
    or-long/2addr v0, v2

    .line 21
    new-instance v2, LZ0/a;

    .line 22
    .line 23
    invoke-direct {v2, p0, v0, v1}, LZ0/a;-><init>(LV0/O;J)V

    .line 24
    .line 25
    .line 26
    iput p1, v2, LZ0/a;->h:I

    .line 27
    .line 28
    return-object v2
.end method
