.class public Llc/h;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# virtual methods
.method public a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1}, Llc/h;->b(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public b(I)I
    .locals 0

    .line 1
    const/4 p0, 0x6

    .line 2
    if-eq p1, p0, :cond_3

    .line 3
    .line 4
    const/16 p0, 0x1b

    .line 5
    .line 6
    if-eq p1, p0, :cond_2

    .line 7
    .line 8
    const/16 p0, 0x1f

    .line 9
    .line 10
    if-eq p1, p0, :cond_1

    .line 11
    .line 12
    const/16 p0, 0x25

    .line 13
    .line 14
    if-eq p1, p0, :cond_3

    .line 15
    .line 16
    const/16 p0, 0x26

    .line 17
    .line 18
    if-eq p1, p0, :cond_0

    .line 19
    .line 20
    packed-switch p1, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    const p0, 0x7f0d0396

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :cond_0
    const p0, 0x7f0d0752

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :cond_1
    const p0, 0x7f0d0775

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :cond_2
    const p0, 0x7f0d075a

    .line 36
    .line 37
    .line 38
    return p0

    .line 39
    :cond_3
    :pswitch_0
    const p0, 0x7f0d0397

    .line 40
    .line 41
    .line 42
    return p0

    .line 43
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, -0x1

    .line 9
    return p0
.end method
