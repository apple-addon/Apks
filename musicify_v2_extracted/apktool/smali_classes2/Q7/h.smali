.class public final LQ7/h;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public c:Li9/c;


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
    iget-object p0, p0, LQ7/h;->c:Li9/c;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Li9/c;->b(I)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public final c(Lcom/apple/android/music/common/w0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 2
    .line 3
    iget-object p0, p0, LQ7/h;->c:Li9/c;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 6
    .line 7
    return-void
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/x;->d(ILcom/apple/android/music/model/CollectionItemView;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x458

    .line 6
    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/16 v1, 0x459

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p0, p0, LQ7/h;->c:Li9/c;

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2}, Li9/c;->d(ILcom/apple/android/music/model/CollectionItemView;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    return v0
.end method
