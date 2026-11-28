.class public final Lhc/d;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# virtual methods
.method public final a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final b(I)I
    .locals 0

    .line 1
    const/16 p0, 0x3d4

    .line 2
    .line 3
    if-eq p1, p0, :cond_1

    .line 4
    .line 5
    const p0, 0x7f0d03ae

    .line 6
    .line 7
    .line 8
    if-eq p1, p0, :cond_0

    .line 9
    .line 10
    const p0, 0x7f0d076a

    .line 11
    .line 12
    .line 13
    return p0

    .line 14
    :cond_0
    return p1

    .line 15
    :cond_1
    const p0, 0x7f0d03a8

    .line 16
    .line 17
    .line 18
    return p0
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const p0, 0x7f0d03ae

    .line 4
    .line 5
    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x1

    .line 8
    if-ne p1, p0, :cond_1

    .line 9
    .line 10
    const/16 p0, 0x3d4

    .line 11
    .line 12
    return p0

    .line 13
    :cond_1
    const/16 p0, 0x3d5

    .line 14
    .line 15
    return p0
.end method
