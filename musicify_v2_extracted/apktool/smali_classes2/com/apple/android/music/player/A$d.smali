.class public final Lcom/apple/android/music/player/A$d;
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
.field public a:Z

.field public final synthetic b:LN7/b;

.field public final synthetic c:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;


# direct methods
.method public constructor <init>(LN7/b;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/A$d;->b:LN7/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/A$d;->c:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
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
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/player/A$d;->a:Z

    .line 8
    .line 9
    return-void
.end method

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
    iget-boolean p1, p0, Lcom/apple/android/music/player/A$d;->a:Z

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Lcom/apple/android/music/player/A$d$a;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/player/A$d;->c:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 13
    .line 14
    invoke-direct {p1, v0, v0}, Lcom/apple/android/music/player/A$d$a;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/A$d;->b:LN7/b;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LN7/b;->start()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
