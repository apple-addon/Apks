.class public final Lcom/apple/android/music/player/A$d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A$d;->onAnimationEnd(Landroid/animation/Animator;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

.field public final synthetic b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/A$d$a;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/A$d$a;->b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/A$d$a;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 2
    .line 3
    const-string v0, "anim"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->p:LF/b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LF/b;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/A$d$a;->b:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 2
    .line 3
    const-string v0, "anim"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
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
