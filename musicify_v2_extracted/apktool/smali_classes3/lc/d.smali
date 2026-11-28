.class public final Llc/d;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public c:Llc/e;


# virtual methods
.method public final a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x2

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    const p0, 0x7f0d0231

    .line 9
    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, Llc/d;->c:Llc/e;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const p0, 0x7f0d022f

    .line 18
    .line 19
    .line 20
    return p0
.end method

.method public final b(I)I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const p0, 0x7f0d0231

    .line 5
    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    iget-object p0, p0, Llc/d;->c:Llc/e;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const p0, 0x7f0d022f

    .line 14
    .line 15
    .line 16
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
    const/4 p1, 0x2

    .line 6
    if-ne p0, p1, :cond_0

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
