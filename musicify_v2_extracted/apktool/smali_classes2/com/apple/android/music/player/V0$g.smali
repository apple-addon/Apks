.class public final Lcom/apple/android/music/player/V0$g;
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
    iput-object p1, p0, Lcom/apple/android/music/player/V0$g;->a:Lcom/apple/android/music/player/V0;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/V0$g;->a:Lcom/apple/android/music/player/V0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/V0;->B:Landroid/animation/ValueAnimator;

    .line 5
    .line 6
    return-void
.end method
