.class public final synthetic Lcom/apple/android/music/player/fragment/v0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/v0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/v0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, "songViewBinding"

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, v0, Lq8/la;->X:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    const-string v3, "artworkContainer"

    .line 13
    .line 14
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-lez v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-lez v3, :cond_0

    .line 28
    .line 29
    new-instance v1, Landroid/util/Size;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-direct {v1, v2, v0}, Landroid/util/Size;-><init>(II)V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->f0:Landroid/util/Size;

    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-object v0, v0, Lq8/la;->X:Landroid/widget/FrameLayout;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Lcom/apple/android/music/player/fragment/J0;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/J0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v1

    .line 68
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw v1
.end method
