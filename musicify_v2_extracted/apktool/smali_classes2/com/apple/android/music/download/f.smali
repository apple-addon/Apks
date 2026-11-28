.class public final Lcom/apple/android/music/download/f;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public c:Lcom/apple/android/music/common/w0;


# virtual methods
.method public final b(I)I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    if-eq p1, p0, :cond_1

    .line 3
    .line 4
    const/4 p0, 0x2

    .line 5
    if-eq p1, p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const p0, 0x7f0d0163

    .line 10
    .line 11
    .line 12
    return p0

    .line 13
    :cond_1
    const p0, 0x7f0d073f

    .line 14
    .line 15
    .line 16
    return p0
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/f;->c:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/L1;->f(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
