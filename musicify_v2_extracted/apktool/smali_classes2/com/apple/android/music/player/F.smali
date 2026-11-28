.class public final Lcom/apple/android/music/player/F;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/A$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/A$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/F;->a:Lcom/apple/android/music/player/A$a;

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
    iget-object p0, p0, Lcom/apple/android/music/player/F;->a:Lcom/apple/android/music/player/A$a;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/A$a;->C:Landroid/animation/Animator;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/apple/android/music/player/A$a;->E:Z

    .line 13
    .line 14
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
    iget-object p0, p0, Lcom/apple/android/music/player/F;->a:Lcom/apple/android/music/player/A$a;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/player/A$a;->C:Landroid/animation/Animator;

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/player/A$a;->E:Z

    .line 12
    .line 13
    return-void
.end method
