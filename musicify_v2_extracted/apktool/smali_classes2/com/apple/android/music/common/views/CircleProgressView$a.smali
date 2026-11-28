.class public final Lcom/apple/android/music/common/views/CircleProgressView$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/CircleProgressView;->setProgress(F)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lcom/apple/android/music/common/views/CircleProgressView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/CircleProgressView;F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/CircleProgressView$a;->b:Lcom/apple/android/music/common/views/CircleProgressView;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/common/views/CircleProgressView$a;->a:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/views/CircleProgressView$a;->b:Lcom/apple/android/music/common/views/CircleProgressView;

    .line 6
    .line 7
    iget v1, v0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/common/views/CircleProgressView$a;->a:F

    .line 10
    .line 11
    invoke-static {p0, v1, p1, v1}, LI6/P;->a(FFFF)F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    iput p0, v0, Lcom/apple/android/music/common/views/CircleProgressView;->c:F

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
