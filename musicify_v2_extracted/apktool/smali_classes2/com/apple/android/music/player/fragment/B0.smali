.class public final synthetic Lcom/apple/android/music/player/fragment/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

.field public final synthetic b:Landroid/view/TextureView;

.field public final synthetic c:Lq8/Xf;

.field public final synthetic d:Lkotlin/jvm/internal/F;

.field public final synthetic e:Lcom/apple/android/music/player/fragment/N0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;Landroid/view/TextureView;Lq8/Xf;Lkotlin/jvm/internal/F;Lcom/apple/android/music/player/fragment/N0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/B0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/B0;->b:Landroid/view/TextureView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/B0;->c:Lq8/Xf;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/B0;->d:Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/fragment/B0;->e:Lcom/apple/android/music/player/fragment/N0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/B0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->enablePlayerBackgroundAnimation(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/B0;->c:Lq8/Xf;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object v2, v1, Lq8/Xf;->X:Landroid/view/View;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v2, v0

    .line 28
    :goto_0
    if-eqz v1, :cond_2

    .line 29
    .line 30
    iget-object v3, v1, Lq8/Xf;->Y:Landroid/view/View;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move-object v3, v0

    .line 34
    :goto_1
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/B0;->b:Landroid/view/TextureView;

    .line 35
    .line 36
    invoke-static {v4, v2, v3, v0}, Lcom/apple/android/music/player/g1;->a(Landroid/view/TextureView;Landroid/view/View;Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 37
    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    iget-object v0, v1, Lq8/Xf;->a0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    const/16 v1, 0x8

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/B0;->d:Lkotlin/jvm/internal/F;

    .line 51
    .line 52
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Loi/a;

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/B0;->e:Lcom/apple/android/music/player/fragment/N0;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/N0;->a()V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0
.end method
