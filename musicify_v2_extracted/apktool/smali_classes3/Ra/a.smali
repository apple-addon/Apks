.class public final LRa/a;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# virtual methods
.method public final b(I)I
    .locals 0

    .line 1
    const/16 p0, 0x11

    .line 2
    .line 3
    if-ne p1, p0, :cond_0

    .line 4
    .line 5
    const p0, 0x7f0d0718

    .line 6
    .line 7
    .line 8
    return p0

    .line 9
    :cond_0
    const/16 p0, 0x2711

    .line 10
    .line 11
    if-ne p1, p0, :cond_1

    .line 12
    .line 13
    const p0, 0x7f0d074d

    .line 14
    .line 15
    .line 16
    return p0

    .line 17
    :cond_1
    const p0, 0x7f0d0748

    .line 18
    .line 19
    .line 20
    return p0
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
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0x2711

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method
