.class public final Llc/g;
.super Llc/h;
.source "MusicApp"


# virtual methods
.method public final b(I)I
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    const/16 v0, 0xc

    .line 5
    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    invoke-super {p0, p1}, Llc/h;->b(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    const p0, 0x7f0d0398

    .line 14
    .line 15
    .line 16
    return p0
.end method
