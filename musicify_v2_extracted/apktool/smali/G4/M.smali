.class public final synthetic LG4/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LD3/j$b;
.implements LC3/w$a;
.implements Lcom/apple/android/music/player/PlayerTransitionImageView$b;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG4/M;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG4/M;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LG4/M;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 4
    .line 5
    check-cast p1, Lv6/c;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->d(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Lv6/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public b(JLC3/K;)V
    .locals 0

    .line 1
    iget-object p0, p0, LG4/M;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LG4/N;

    .line 4
    .line 5
    iget-object p0, p0, LG4/N;->b:[LZ3/M;

    .line 6
    .line 7
    invoke-static {p1, p2, p3, p0}, LZ3/f;->b(JLC3/K;[LZ3/M;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    div-int/lit8 v0, v0, 0x2

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    div-int/lit8 v1, v1, 0x2

    .line 24
    .line 25
    invoke-static {p1, v0, v1}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p0, p0, LG4/M;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 34
    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    iget-object p0, p0, Lq8/w5;->a0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    const-string p0, "mBinding"

    .line 44
    .line 45
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    throw p0

    .line 50
    :cond_1
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LG4/M;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LG4/M;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lz3/D;

    .line 11
    .line 12
    invoke-interface {p1, p0}, Lz3/F$c;->onPlayerError(Lz3/D;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object p0, p0, LG4/M;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LB3/c;

    .line 19
    .line 20
    invoke-interface {p1, p0}, Lz3/F$c;->onCues(LB3/c;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
