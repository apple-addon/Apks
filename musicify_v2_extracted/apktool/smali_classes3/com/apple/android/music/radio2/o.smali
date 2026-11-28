.class public final synthetic Lcom/apple/android/music/radio2/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/radio2/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/radio2/o;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/radio2/o;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput p3, p0, Lcom/apple/android/music/radio2/o;->b:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/radio2/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/radio2/o;->b:I

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/radio2/o;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/radio2/o;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->i(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :pswitch_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/radio2/o;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    iget-object v2, p0, Lcom/apple/android/music/radio2/o;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v2, Lcom/apple/android/music/common/S0;

    .line 30
    .line 31
    iget p0, p0, Lcom/apple/android/music/radio2/o;->b:I

    .line 32
    .line 33
    invoke-interface {v2, v0, p1, p0, v1}, Lcom/apple/android/music/common/S0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
