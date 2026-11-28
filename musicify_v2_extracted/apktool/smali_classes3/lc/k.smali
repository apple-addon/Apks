.class public final Llc/k;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# virtual methods
.method public final a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Llc/k;->b(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final b(I)I
    .locals 1

    .line 1
    const/4 p0, 0x2

    .line 2
    const v0, 0x7f0d0396

    .line 3
    .line 4
    .line 5
    if-eq p1, p0, :cond_1

    .line 6
    .line 7
    const/4 p0, 0x4

    .line 8
    if-eq p1, p0, :cond_1

    .line 9
    .line 10
    const/4 p0, 0x6

    .line 11
    if-eq p1, p0, :cond_0

    .line 12
    .line 13
    const p0, 0x7f0d022f

    .line 14
    .line 15
    .line 16
    return p0

    .line 17
    :cond_0
    const p0, 0x7f0d03e4

    .line 18
    .line 19
    .line 20
    return p0

    .line 21
    :cond_1
    return v0
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
