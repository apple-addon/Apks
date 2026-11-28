.class public final Lcom/apple/android/music/common/views/DancingProgressBar$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/views/DancingProgressBar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:Z

.field public c:Z

.field public final d:Landroid/animation/ValueAnimator;

.field public final synthetic e:Lcom/apple/android/music/common/views/DancingProgressBar;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/DancingProgressBar;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/DancingProgressBar$a;->e:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 5
    .line 6
    new-instance p1, Landroid/animation/ValueAnimator;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/animation/ValueAnimator;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/common/views/DancingProgressBar$a;->d:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    const-wide/16 v0, 0x10e

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 16
    .line 17
    .line 18
    new-instance v0, Landroid/view/animation/LinearInterpolator;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 28
    .line 29
    .line 30
    const/4 v0, -0x1

    .line 31
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 32
    .line 33
    .line 34
    new-instance v0, Lcom/apple/android/music/common/views/DancingProgressBar$a$a;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/views/DancingProgressBar$a$a;-><init>(Lcom/apple/android/music/common/views/DancingProgressBar$a;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/common/views/O;

    .line 43
    .line 44
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/views/O;-><init>(Lcom/apple/android/music/common/views/DancingProgressBar$a;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
