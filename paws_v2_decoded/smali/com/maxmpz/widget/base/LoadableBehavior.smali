.class public Lcom/maxmpz/widget/base/LoadableBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Lׅ/em1;
.implements Lׅ/nd;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public A:I

.field public final B:I

.field public final H:Ljava/lang/ref/WeakReference;

.field public final K:Landroid/view/ViewGroup;

.field public O:Lׅ/bx;

.field public final P:I

.field public final X:[I

.field public final p:I

.field public final x:I

.field public y:I

.field public final О:Z

.field public Р:Lׅ/mm1;

.field public final р:Lׅ/cm0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    const/4 v1, 0x0

    .line 3
    iput v1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 4
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->H:Ljava/lang/ref/WeakReference;

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->P:I

    .line 6
    iput v1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->p:I

    .line 7
    sget-object v2, Lׅ/m91;->Y:[I

    invoke-virtual {p1, p2, v2, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    .line 9
    iget-object p3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->X:[I

    const/4 p4, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge p4, p2, :cond_8

    .line 10
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v4

    const/4 v5, 0x1

    if-ne v4, v5, :cond_0

    .line 11
    invoke-virtual {p1, v5, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    goto :goto_2

    :cond_0
    if-nez v4, :cond_1

    .line 12
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->x:I

    goto :goto_2

    :cond_1
    const/4 v6, 0x7

    if-ne v4, v6, :cond_2

    .line 13
    invoke-virtual {p1, v6, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->P:I

    goto :goto_2

    :cond_2
    const/16 v6, 0x8

    if-ne v4, v6, :cond_3

    .line 14
    invoke-virtual {p1, v6, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v4

    iput v4, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->p:I

    goto :goto_2

    :cond_3
    const/4 v7, 0x2

    if-lt v4, v7, :cond_7

    const/16 v7, 0xc

    if-gt v4, v7, :cond_7

    if-nez p3, :cond_5

    const/16 p3, 0x9

    .line 15
    new-array p3, p3, [I

    :goto_1
    if-ltz v6, :cond_4

    .line 16
    aput v0, p3, v6

    add-int/lit8 v6, v6, -0x1

    goto :goto_1

    .line 17
    :cond_4
    iput-object p3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->X:[I

    :cond_5
    add-int/lit8 v6, v2, 0x1

    .line 18
    invoke-virtual {p1, v4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    aput v4, p3, v2

    const v2, 0x7f0d0133

    if-ne v4, v2, :cond_6

    .line 19
    iput-boolean v5, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->О:Z

    :cond_6
    move v2, v6

    :cond_7
    :goto_2
    add-int/lit8 p4, p4, 0x1

    goto :goto_0

    :cond_8
    if-eqz p3, :cond_9

    .line 20
    array-length p2, p3

    if-ge v2, p2, :cond_9

    .line 21
    aput v0, p3, v2

    .line 22
    :cond_9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz v3, :cond_f

    .line 23
    iput v3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->B:I

    .line 24
    instance-of p1, p5, Landroid/view/ViewGroup;

    if-eqz p1, :cond_e

    .line 25
    move-object p1, p5

    check-cast p1, Landroid/view/ViewGroup;

    iput-object p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 26
    instance-of p2, p5, Lׅ/cm0;

    if-eqz p2, :cond_a

    .line 27
    move-object p2, p5

    check-cast p2, Lׅ/cm0;

    iput-object p2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->р:Lׅ/cm0;

    .line 28
    :cond_a
    iget p2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->P:I

    const/4 p4, -0x2

    if-ne p2, p4, :cond_b

    .line 29
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    iput p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->P:I

    .line 30
    :cond_b
    iget p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->x:I

    if-ne p1, v0, :cond_c

    goto :goto_3

    .line 31
    :cond_c
    invoke-virtual {p5, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :goto_3
    if-eqz p3, :cond_d

    .line 32
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_d
    return-void

    .line 33
    :cond_e
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "parent is not a view group"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 34
    :cond_f
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "loadForScene is required"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;II)V
    .locals 1

    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, -0x1

    .line 36
    iput p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    const/4 p1, 0x0

    .line 37
    iput p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 38
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->H:Ljava/lang/ref/WeakReference;

    .line 39
    iput p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->p:I

    .line 40
    iput-object p2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 41
    iput p4, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->P:I

    .line 42
    iput p3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->B:I

    return-void
.end method


# virtual methods
.method public final A(Landroid/content/Context;Lׅ/mm1;IZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget v2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->P:I

    .line 8
    .line 9
    if-lt v2, v1, :cond_0

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    :cond_0
    iget-object v3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->O:Lׅ/bx;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    new-instance v3, Lׅ/bx;

    .line 18
    .line 19
    const/16 v5, 0x10

    .line 20
    .line 21
    const-class v6, Landroid/view/View;

    .line 22
    .line 23
    invoke-direct {v3, v4, v5, v6}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    iput-object v3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->O:Lׅ/bx;

    .line 27
    .line 28
    :cond_1
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v5}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    check-cast v5, Lׅ/od;

    .line 37
    .line 38
    :try_start_0
    iget v6, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->B:I

    .line 39
    .line 40
    invoke-virtual {v5, v6, v0, v2, p0}, Lׅ/od;->х(ILandroid/view/ViewGroup;ILׅ/nd;)V
    :try_end_0
    .catch Landroid/view/InflateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception v5

    .line 45
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    const-string v7, "__ThemeManager"

    .line 50
    .line 51
    invoke-virtual {v6, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    check-cast v6, Lׅ/v02;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v6, v5, p1}, Lׅ/v02;->A(Ljava/lang/Throwable;Landroid/app/Activity;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    if-eqz p2, :cond_2

    .line 65
    .line 66
    check-cast p2, Lׅ/rm1;

    .line 67
    .line 68
    iget p1, p2, Lׅ/rm1;->X:I

    .line 69
    .line 70
    invoke-virtual {p2, v0, p1, v4, v3}, Lׅ/rm1;->g(Landroid/view/ViewGroup;IZLׅ/bx;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_2

    .line 75
    .line 76
    if-eqz p4, :cond_2

    .line 77
    .line 78
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    invoke-virtual {v3}, Lׅ/bx;->clear()V

    .line 82
    .line 83
    .line 84
    const/4 p1, 0x1

    .line 85
    iput p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 86
    .line 87
    iget-object p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->р:Lׅ/cm0;

    .line 88
    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    if-gez v2, :cond_3

    .line 92
    .line 93
    move v2, v1

    .line 94
    :cond_3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    sub-int/2addr p2, v1

    .line 99
    invoke-interface {p1, p0, v2, p2, p3}, Lׅ/cm0;->t(Lcom/maxmpz/widget/base/LoadableBehavior;III)V

    .line 100
    .line 101
    .line 102
    :cond_4
    return-void
.end method

.method public final B(Lׅ/rm1;I)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->X:[I

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_2

    .line 12
    .line 13
    aget v3, v0, v2

    .line 14
    .line 15
    const/4 v4, -0x1

    .line 16
    if-ne v3, v4, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    if-ne v3, p2, :cond_1

    .line 20
    .line 21
    iget-object v0, p1, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {p0, v0, p1, p2, v1}, Lcom/maxmpz/widget/base/LoadableBehavior;->A(Landroid/content/Context;Lׅ/mm1;IZ)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    :goto_1
    return-void
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->X:[I

    .line 2
    .line 3
    if-eqz v0, :cond_a

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->Р:Lׅ/mm1;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_0
    invoke-static {p1}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_9

    .line 15
    .line 16
    iput-object v1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->Р:Lׅ/mm1;

    .line 17
    .line 18
    move-object v2, v1

    .line 19
    check-cast v2, Lׅ/rm1;

    .line 20
    .line 21
    invoke-virtual {v2, p0}, Lׅ/rm1;->В(Lׅ/em1;)V

    .line 22
    .line 23
    .line 24
    iget v2, v2, Lׅ/rm1;->X:I

    .line 25
    .line 26
    if-nez v2, :cond_2

    .line 27
    .line 28
    iget-boolean v2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->О:Z

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_1
    const v2, 0x7f0d0133

    .line 34
    .line 35
    .line 36
    :cond_2
    iget v3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 37
    .line 38
    const/4 v4, -0x1

    .line 39
    const/4 v5, 0x0

    .line 40
    if-nez v3, :cond_5

    .line 41
    .line 42
    array-length v3, v0

    .line 43
    const/4 v6, 0x0

    .line 44
    :goto_0
    if-ge v6, v3, :cond_a

    .line 45
    .line 46
    aget v7, v0, v6

    .line 47
    .line 48
    if-ne v7, v4, :cond_3

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    if-ne v7, v2, :cond_4

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1, v1, v2, v5}, Lcom/maxmpz/widget/base/LoadableBehavior;->A(Landroid/content/Context;Lׅ/mm1;IZ)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_5
    const/4 p1, 0x1

    .line 65
    if-ne v3, p1, :cond_a

    .line 66
    .line 67
    array-length p1, v0

    .line 68
    :goto_1
    if-ge v5, p1, :cond_8

    .line 69
    .line 70
    aget v1, v0, v5

    .line 71
    .line 72
    if-ne v1, v4, :cond_6

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_6
    if-ne v1, v2, :cond_7

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_7
    add-int/lit8 v5, v5, 0x1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_8
    :goto_2
    iget-object p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/LoadableBehavior;->Х()V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_9
    new-instance p1, Ljava/lang/AssertionError;

    .line 91
    .line 92
    const-string v0, "parent scene is required"

    .line 93
    .line 94
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_a
    :goto_3
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->Р:Lׅ/mm1;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    check-cast p1, Lׅ/rm1;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lׅ/rm1;->l(Lׅ/em1;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->Р:Lׅ/mm1;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final p0(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const p2, 0x7f0d0136

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->H:Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-virtual {p1, p2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->O:Lׅ/bx;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->р:Lׅ/cm0;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-interface {p2, p1}, Lׅ/cm0;->f0(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->B:I

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->x:I

    .line 4
    .line 5
    const-string v2, "0x"

    .line 6
    .line 7
    iget-object v3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 8
    .line 9
    if-eqz v3, :cond_1

    .line 10
    .line 11
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    if-eqz v4, :cond_1

    .line 16
    .line 17
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {v3, v1}, Lcom/maxmpz/utils/AUtils;->i(Landroid/view/View;I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v4, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    .line 34
    .line 35
    const/4 v5, -0x1

    .line 36
    if-eq v4, v5, :cond_0

    .line 37
    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-static {v3, v4}, Lcom/maxmpz/utils/AUtils;->i(Landroid/view/View;I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget v2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    .line 51
    .line 52
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v4, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v4, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget v2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    .line 102
    .line 103
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    :goto_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v5, " vg="

    .line 127
    .line 128
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v3, " mState="

    .line 135
    .line 136
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    iget v3, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 140
    .line 141
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v3, " mDirectLoadForScene="

    .line 145
    .line 146
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v2, " layoutId="

    .line 153
    .line 154
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v2, " id="

    .line 158
    .line 159
    invoke-static {v4, v0, v2, v1}, Lׅ/hw1;->О(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    return-object v0
.end method

.method public final А(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    .line 2
    .line 3
    iget v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 8
    .line 9
    instance-of v1, v0, Lׅ/dm1;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, Lׅ/dm1;

    .line 15
    .line 16
    check-cast v1, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {p0, v0, v1, p1, v2}, Lcom/maxmpz/widget/base/LoadableBehavior;->A(Landroid/content/Context;Lׅ/mm1;IZ)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final В(Lׅ/rm1;ZII)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_5

    .line 5
    .line 6
    iget v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->p:I

    .line 7
    .line 8
    if-nez v0, :cond_5

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p3, p4

    .line 14
    :goto_0
    iget p2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    .line 15
    .line 16
    const/4 p4, -0x1

    .line 17
    if-eq p2, p4, :cond_1

    .line 18
    .line 19
    if-eq p3, p2, :cond_5

    .line 20
    .line 21
    iput p4, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->A:I

    .line 22
    .line 23
    :cond_1
    iget-object p2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->X:[I

    .line 24
    .line 25
    if-eqz p2, :cond_4

    .line 26
    .line 27
    array-length v0, p2

    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_1
    if-ge v1, v0, :cond_4

    .line 30
    .line 31
    aget v2, p2, v1

    .line 32
    .line 33
    if-ne v2, p4, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    if-eqz v2, :cond_5

    .line 37
    .line 38
    if-ne v2, p3, :cond_3

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_4
    :goto_2
    iget-object p1, p1, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/LoadableBehavior;->Х()V

    .line 50
    .line 51
    .line 52
    :cond_5
    :goto_3
    return-void
.end method

.method public final Х()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    :goto_0
    iget-object v2, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->р:Lׅ/cm0;

    .line 10
    .line 11
    if-ltz v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const v4, 0x7f0d0136

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    iget-object v5, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->H:Ljava/lang/ref/WeakReference;

    .line 25
    .line 26
    if-ne v4, v5, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-interface {v2, v3}, Lׅ/cm0;->B0(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    iput v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-interface {v2}, Lׅ/cm0;->c()V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method public final х()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->y:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/widget/base/LoadableBehavior;->K:Landroid/view/ViewGroup;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/LoadableBehavior;->Х()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
