.class public final Lcom/apple/android/music/player/V0$c;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/V0;->V(Lcom/apple/android/music/player/V0$j;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/V0$j;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/V0$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/V0$c;->a:Lcom/apple/android/music/player/V0$j;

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
    iget-object p0, p0, Lcom/apple/android/music/player/V0$c;->a:Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/player/V0$j;->A:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/V0$j;->B:Lcom/apple/android/music/player/X0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/player/X0;->run()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/player/V0$j;->B:Lcom/apple/android/music/player/X0;

    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/V0$c;->a:Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/player/V0$j;->A:Z

    .line 7
    .line 8
    return-void
.end method
