.class public final Lcom/apple/android/music/player/fragment/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/player/PlayerTransitionImageView$b;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/i0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 14
    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    :cond_0
    return-void

    .line 40
    :cond_1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/i0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 45
    .line 46
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->submitBitmap(Landroid/graphics/Bitmap;LJ4/x;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method
