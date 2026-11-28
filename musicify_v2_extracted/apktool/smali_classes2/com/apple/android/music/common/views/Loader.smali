.class public Lcom/apple/android/music/common/views/Loader;
.super Landroid/widget/RelativeLayout;
.source "MusicApp"


# static fields
.field public static final synthetic y:I


# instance fields
.field public a:Landroid/widget/ProgressBar;

.field public b:I

.field public c:I

.field public d:Z

.field public final e:Ljava/lang/String;

.field public final f:I

.field public final g:Lcom/apple/android/music/common/views/CustomTextView;

.field public h:Landroid/widget/ProgressBar;

.field public final j:Z

.field public k:Landroid/animation/AnimatorSet;

.field public final l:Landroid/os/Handler;

.field public x:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/Loader;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/Loader;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 4

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x1

    .line 4
    iput-boolean p3, p0, Lcom/apple/android/music/common/views/Loader;->d:Z

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x106000d

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f06010f

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    const v2, 0x7f0d07a7

    if-eqz p2, :cond_0

    .line 7
    sget-object v3, Lcom/apple/android/music/P0;->i:[I

    invoke-virtual {p1, p2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 v3, 0x0

    .line 8
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/Loader;->b:I

    const/4 v0, 0x2

    .line 9
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/Loader;->c:I

    const/4 v0, 0x4

    .line 10
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/common/views/Loader;->e:Ljava/lang/String;

    const/4 v0, 0x5

    .line 11
    invoke-virtual {p2, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/Loader;->f:I

    .line 12
    invoke-virtual {p2, p3, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/common/views/Loader;->j:Z

    .line 13
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_0

    .line 14
    :cond_0
    iput v0, p0, Lcom/apple/android/music/common/views/Loader;->b:I

    .line 15
    iput v2, p0, Lcom/apple/android/music/common/views/Loader;->f:I

    .line 16
    :goto_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iget p2, p0, Lcom/apple/android/music/common/views/Loader;->f:I

    invoke-virtual {p1, p2, p0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    const p1, 0x7f0a0723

    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    .line 18
    iget p2, p0, Lcom/apple/android/music/common/views/Loader;->b:I

    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->d()V

    const p1, 0x7f0a0726

    .line 20
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    iput-object p1, p0, Lcom/apple/android/music/common/views/Loader;->g:Lcom/apple/android/music/common/views/CustomTextView;

    .line 21
    iget-object p2, p0, Lcom/apple/android/music/common/views/Loader;->e:Ljava/lang/String;

    if-eqz p2, :cond_1

    .line 22
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    const/16 p2, 0x8

    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    :goto_1
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lcom/apple/android/music/common/views/Loader;->l:Landroid/os/Handler;

    return-void
.end method

.method private getAnimationListener()Landroid/animation/Animator$AnimatorListener;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/views/Loader$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/views/Loader$c;-><init>(Lcom/apple/android/music/common/views/Loader;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/16 v0, 0x8

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->l:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/Loader;->x:Z

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->l:Landroid/os/Handler;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/common/views/Loader$b;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/Loader$b;-><init>(Lcom/apple/android/music/common/views/Loader;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->end()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 10
    .line 11
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/Loader;->d:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 21
    .line 22
    new-instance v0, Ljava/util/HashSet;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 25
    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    new-array v1, v1, [F

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    aput v2, v1, v3

    .line 33
    .line 34
    const-string v2, "alpha"

    .line 35
    .line 36
    invoke-static {p0, v2, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 49
    .line 50
    const-wide/16 v1, 0x190

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 56
    .line 57
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 58
    .line 59
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 66
    .line 67
    invoke-direct {p0}, Lcom/apple/android/music/common/views/Loader;->getAnimationListener()Landroid/animation/Animator$AnimatorListener;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 72
    .line 73
    .line 74
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/animation/AnimatorSet;->start()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->a()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    const v0, 0x7f0a0722

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ProgressBar;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/views/Loader;->a:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    iget-boolean v1, p0, Lcom/apple/android/music/common/views/Loader;->j:Z

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/16 v1, 0x8

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    const v0, 0x7f0a066e

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/ProgressBar;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/common/views/Loader;->h:Landroid/widget/ProgressBar;

    .line 31
    .line 32
    const/4 p0, 0x0

    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    const v1, -0x10100a7

    .line 38
    .line 39
    .line 40
    filled-new-array {v1}, [I

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    filled-new-array {v1}, [[I

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget p0, p0, Lcom/apple/android/music/common/views/Loader;->c:I

    .line 49
    .line 50
    filled-new-array {p0}, [I

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    new-instance v2, Landroid/content/res/ColorStateList;

    .line 55
    .line 56
    invoke-direct {v2, v1, p0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setIndeterminateTintList(Landroid/content/res/ColorStateList;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final e(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/Loader;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const/16 p1, 0x5dc

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    const/4 p1, 0x0

    .line 12
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->l:Landroid/os/Handler;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->l:Landroid/os/Handler;

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/common/views/Loader$a;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/Loader$a;-><init>(Lcom/apple/android/music/common/views/Loader;)V

    .line 23
    .line 24
    .line 25
    int-to-long v2, p1

    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/Loader;->x:Z

    .line 31
    .line 32
    return-void
.end method

.method public final isShown()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/Loader;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/View;->isShown()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/16 v0, 0x8

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->l:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/views/Loader;->b:I

    .line 2
    .line 3
    const p1, 0x7f0a0723

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroid/widget/LinearLayout;

    .line 11
    .line 12
    iget p0, p0, Lcom/apple/android/music/common/views/Loader;->b:I

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setEnableFadeOutAnimation(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/Loader;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsIndeterminate(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->h:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setLoaderSize(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->h:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->h:Landroid/widget/ProgressBar;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setLoaderText(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->g:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->g:Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->g:Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->g:Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/16 p1, 0x8

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public setLoaderTextColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->g:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPrimaryColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/views/Loader;->c:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setProgress(I)V
    .locals 2

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/views/Loader;->h:Landroid/widget/ProgressBar;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->h:Landroid/widget/ProgressBar;

    .line 14
    .line 15
    check-cast p0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 16
    .line 17
    if-lez v0, :cond_0

    .line 18
    .line 19
    if-gt v0, p1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->a(IZ)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader;->h:Landroid/widget/ProgressBar;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
