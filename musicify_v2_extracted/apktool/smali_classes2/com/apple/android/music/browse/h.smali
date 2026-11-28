.class public final Lcom/apple/android/music/browse/h;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/browse/h;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/browse/h;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/x;->a(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :pswitch_0
    const p0, 0x7f0d072f

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(I)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/browse/h;->c:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const p0, 0x7f0d072f

    .line 7
    .line 8
    .line 9
    return p0

    .line 10
    :pswitch_0
    const/4 p0, 0x1

    .line 11
    if-eq p1, p0, :cond_0

    .line 12
    .line 13
    const/16 p0, 0x24

    .line 14
    .line 15
    if-eq p1, p0, :cond_0

    .line 16
    .line 17
    const/16 p0, 0x2a

    .line 18
    .line 19
    if-eq p1, p0, :cond_0

    .line 20
    .line 21
    const p0, 0x7f0d0396

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const p0, 0x7f0d0767

    .line 26
    .line 27
    .line 28
    :goto_0
    return p0

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/browse/h;->c:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :pswitch_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
