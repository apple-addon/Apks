.class public final Lcom/apple/android/music/player/A$h$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A$h;->onAnimationStart(Landroid/animation/Animator;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/A$h$a;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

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
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/A$h$a;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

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
    iget-object p0, p0, Lcom/apple/android/music/player/A$h$a;->a:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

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
