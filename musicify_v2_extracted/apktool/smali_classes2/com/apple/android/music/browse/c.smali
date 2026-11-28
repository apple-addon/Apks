.class public final Lcom/apple/android/music/browse/c;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public c:Llc/c;


# virtual methods
.method public final b(I)I
    .locals 1

    .line 1
    const/16 v0, 0x458

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    const p0, 0x7f0d0760

    .line 6
    .line 7
    .line 8
    return p0

    .line 9
    :cond_0
    const/16 v0, 0x459

    .line 10
    .line 11
    if-ne v0, p1, :cond_1

    .line 12
    .line 13
    const p0, 0x7f0d03c8

    .line 14
    .line 15
    .line 16
    return p0

    .line 17
    :cond_1
    const/16 v0, 0x457

    .line 18
    .line 19
    if-ne v0, p1, :cond_2

    .line 20
    .line 21
    const p0, 0x7f0d03ad

    .line 22
    .line 23
    .line 24
    return p0

    .line 25
    :cond_2
    const/16 v0, 0xc

    .line 26
    .line 27
    if-ne v0, p1, :cond_3

    .line 28
    .line 29
    const p0, 0x7f0d0396

    .line 30
    .line 31
    .line 32
    return p0

    .line 33
    :cond_3
    const/16 v0, 0x1e

    .line 34
    .line 35
    if-eq v0, p1, :cond_5

    .line 36
    .line 37
    const/16 v0, 0x21

    .line 38
    .line 39
    if-eq v0, p1, :cond_5

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    if-ne v0, p1, :cond_4

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/browse/c;->c:Llc/c;

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Llc/c;->b(I)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    return p0

    .line 52
    :cond_5
    :goto_0
    const p0, 0x7f0d072f

    .line 53
    .line 54
    .line 55
    return p0
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/browse/c;->c:Llc/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Llc/c;->d(ILcom/apple/android/music/model/CollectionItemView;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-interface {p0, p1}, Lcom/apple/android/music/L1;->f(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return p0
.end method
