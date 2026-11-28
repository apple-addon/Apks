.class public final Lcom/apple/android/music/player/V0$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/V0;->U(Lq8/m9;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/V0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/V0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/V0$a;->a:Lcom/apple/android/music/player/V0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/V0$a;->a:Lcom/apple/android/music/player/V0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/player/i1;->B()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/16 p1, -0x1f4

    .line 16
    .line 17
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/V0$a;->a:Lcom/apple/android/music/player/V0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/V0;->p:Lcom/apple/android/music/player/fragment/K;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 6
    .line 7
    const/16 p1, -0x514

    .line 8
    .line 9
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
