.class public final Lcom/apple/android/music/player/fragment/m$c;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/m;->E1(ZLandroid/util/Size;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/player/PlayerTransitionImageView;

.field public final synthetic d:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;ZLcom/apple/android/music/player/PlayerTransitionImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m$c;->d:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/player/fragment/m$c;->b:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/m$c;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/m$c;->a:Z

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/m$c;->a:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/m$c;->b:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/m$c;->a:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m$c;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m$c;->d:Lcom/apple/android/music/player/fragment/m;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m;->T:Landroid/animation/AnimatorSet;

    .line 19
    .line 20
    return-void
.end method
