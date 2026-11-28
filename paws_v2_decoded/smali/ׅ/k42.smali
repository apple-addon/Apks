.class public final Lׅ/k42;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# instance fields
.field public final synthetic B:Landroid/view/View;

.field public final synthetic А:Landroid/view/animation/DecelerateInterpolator;

.field public final synthetic В:Lcom/maxmpz/audioplayer/preference/UberLevelPref;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/UberLevelPref;Landroid/view/View;Landroid/view/animation/DecelerateInterpolator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/k42;->В:Lcom/maxmpz/audioplayer/preference/UberLevelPref;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/k42;->B:Landroid/view/View;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/k42;->А:Landroid/view/animation/DecelerateInterpolator;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/k42;->B:Landroid/view/View;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/k42;->А:Landroid/view/animation/DecelerateInterpolator;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/k42;->В:Lcom/maxmpz/audioplayer/preference/UberLevelPref;

    .line 6
    .line 7
    invoke-static {v1, p1, v0}, Lcom/maxmpz/audioplayer/preference/UberLevelPref;->access$anim2(Lcom/maxmpz/audioplayer/preference/UberLevelPref;Landroid/view/View;Landroid/view/animation/Interpolator;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method
