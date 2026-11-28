.class public final Lcom/apple/android/music/player/fragment/F0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/F0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/F0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 15
    .line 16
    iget-object v0, v0, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/player/fragment/m;->F1(Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const-string p0, "songViewBinding"

    .line 23
    .line 24
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    throw p0
.end method
