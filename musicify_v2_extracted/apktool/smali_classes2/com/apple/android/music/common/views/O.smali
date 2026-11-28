.class public final synthetic Lcom/apple/android/music/common/views/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/DancingProgressBar$a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/views/DancingProgressBar$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/O;->a:Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/O;->a:Lcom/apple/android/music/common/views/DancingProgressBar$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/apple/android/music/common/views/DancingProgressBar$a;->a:I

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/common/views/DancingProgressBar$a;->e:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
