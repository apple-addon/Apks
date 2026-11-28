.class public final Lcom/apple/android/music/player/V0$d;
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
    iput-object p1, p0, Lcom/apple/android/music/player/V0$d;->a:Lcom/apple/android/music/player/V0$j;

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
    iget-object p0, p0, Lcom/apple/android/music/player/V0$d;->a:Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/V0$j;->B:Lcom/apple/android/music/player/X0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/player/X0;->run()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/player/V0$j;->B:Lcom/apple/android/music/player/X0;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/V0$d;->a:Lcom/apple/android/music/player/V0$j;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/V0$j;->z:Landroid/animation/Animator;

    .line 4
    .line 5
    return-void
.end method
