.class public final Lcom/apple/android/music/player/A$l;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->Y(Lq8/m9;ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/A;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/A$l;->a:Lcom/apple/android/music/player/A;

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
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/A$l;->a:Lcom/apple/android/music/player/A;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/player/i1;->B()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    const/16 p1, -0x1f4

    .line 23
    .line 24
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/A$l;->a:Lcom/apple/android/music/player/A;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/A;->y:Lcom/apple/android/music/player/fragment/K;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 13
    .line 14
    const/16 p1, -0x514

    .line 15
    .line 16
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->d2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
