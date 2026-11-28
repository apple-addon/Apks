.class public final Lcom/apple/android/music/player/A$c;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->W(Lcom/apple/android/music/player/A$a;IIIZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

.field public final synthetic b:Landroid/animation/TimeAnimator;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Landroid/animation/TimeAnimator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/A$c;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/A$c;->b:Landroid/animation/TimeAnimator;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/A$c;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->p:LF/b;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LF/b;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/A$c;->b:Landroid/animation/TimeAnimator;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/animation/Animator;->cancel()V

    .line 18
    .line 19
    .line 20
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
    iget-object p0, p0, Lcom/apple/android/music/player/A$c;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->p:LF/b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LF/b;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
