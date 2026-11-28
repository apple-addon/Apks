.class public final Lׅ/wx0;
.super Lcom/maxmpz/widget/base/FastTextView;
.source "_"


# instance fields
.field public A0:I

.field public B0:Z

.field public C0:Landroid/view/ViewTreeObserver;

.field public D0:Ljava/lang/Integer;

.field public E0:I

.field public F0:J

.field public final G0:Landroid/graphics/Rect;

.field public final H0:Lׅ/sx0;

.field public final I0:Lׅ/tx0;

.field public w0:Lׅ/vx0;

.field public x0:Ljava/lang/Runnable;

.field public y0:Ljava/lang/String;

.field public z0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, p2, v1}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/wx0;->G0:Landroid/graphics/Rect;

    .line 12
    .line 13
    new-instance p1, Lׅ/sx0;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lׅ/sx0;-><init>(Lׅ/wx0;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/wx0;->H0:Lׅ/sx0;

    .line 19
    .line 20
    new-instance p1, Lׅ/tx0;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lׅ/tx0;-><init>(Lׅ/wx0;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lׅ/wx0;->I0:Lׅ/tx0;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final V()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/wx0;->G0:Landroid/graphics/Rect;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-lez v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-lez v0, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    return v0

    .line 43
    :cond_1
    :goto_0
    return v1
.end method

.method public final W()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/wx0;->B0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/wx0;->H0:Lׅ/sx0;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lׅ/wx0;->I0:Lׅ/tx0;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lׅ/wx0;->C0:Landroid/view/ViewTreeObserver;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Lׅ/wx0;->B0:Z

    .line 37
    .line 38
    :cond_2
    :goto_0
    return-void
.end method

.method public final Y(Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/wx0;->E0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lׅ/wx0;->E0:I

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0, v1, p1}, Lcom/maxmpz/widget/base/FastTextView;->J(ILjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    iget p1, p0, Lׅ/wx0;->E0:I

    .line 11
    .line 12
    add-int/lit8 p1, p1, -0x1

    .line 13
    .line 14
    iput p1, p0, Lׅ/wx0;->E0:I

    .line 15
    .line 16
    iput-object p2, p0, Lׅ/wx0;->D0:Ljava/lang/Integer;

    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    iget p2, p0, Lׅ/wx0;->E0:I

    .line 21
    .line 22
    add-int/lit8 p2, p2, -0x1

    .line 23
    .line 24
    iput p2, p0, Lׅ/wx0;->E0:I

    .line 25
    .line 26
    throw p1
.end method

.method public final Z(Ljava/lang/String;II)V
    .locals 11

    .line 1
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lׅ/wx0;->Y(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 10
    .line 11
    .line 12
    iget-wide v0, p0, Lׅ/wx0;->F0:J

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    cmp-long v4, v0, v2

    .line 17
    .line 18
    if-lez v4, :cond_1

    .line 19
    .line 20
    new-instance v7, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 21
    .line 22
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v5, Lׅ/ux0;

    .line 26
    .line 27
    move-object v6, p0

    .line 28
    move-object v10, p1

    .line 29
    move v8, p2

    .line 30
    move v9, p3

    .line 31
    invoke-direct/range {v5 .. v10}, Lׅ/ux0;-><init>(Lׅ/wx0;Lkotlin/jvm/internal/Ref$ObjectRef;IILjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iput-object v5, v7, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 35
    .line 36
    iput-object v5, v6, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 37
    .line 38
    invoke-virtual {p0, v5, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    iput-object p1, v6, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 46
    .line 47
    invoke-virtual {p0, v10, v8, v9}, Lׅ/wx0;->a0(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void

    .line 51
    :cond_1
    move-object v6, p0

    .line 52
    move-object v10, p1

    .line 53
    move v8, p2

    .line 54
    move v9, p3

    .line 55
    invoke-virtual {p0, v10, v8, v9}, Lׅ/wx0;->a0(Ljava/lang/String;II)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final a0(Ljava/lang/String;II)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/wx0;->b0()V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lׅ/vx0;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lׅ/vx0;-><init>(Lׅ/wx0;)V

    .line 10
    .line 11
    .line 12
    iput p2, v0, Lׅ/vx0;->P:I

    .line 13
    .line 14
    iput p3, v0, Lׅ/vx0;->р:I

    .line 15
    .line 16
    iput-object p1, v0, Lׅ/vx0;->p:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v0, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 19
    .line 20
    const-wide/16 p1, 0x2ee

    .line 21
    .line 22
    const/4 p3, 0x1

    .line 23
    invoke-virtual {v0, p1, p2, p3}, Lׅ/e5;->x(JZ)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final b0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/wx0;->B0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/wx0;->C0:Landroid/view/ViewTreeObserver;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/wx0;->H0:Lׅ/sx0;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lׅ/wx0;->I0:Lׅ/tx0;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Lׅ/wx0;->C0:Landroid/view/ViewTreeObserver;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    iput-boolean v0, p0, Lׅ/wx0;->B0:Z

    .line 31
    .line 32
    return-void
.end method

.method public final c0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 7
    .line 8
    if-nez v1, :cond_3

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p0}, Lׅ/wx0;->V()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget v1, p0, Lׅ/wx0;->z0:I

    .line 23
    .line 24
    iget v2, p0, Lׅ/wx0;->A0:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/wx0;->b0()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, v1, v2}, Lׅ/wx0;->Z(Ljava/lang/String;II)V

    .line 30
    .line 31
    .line 32
    :cond_3
    :goto_0
    return-void
.end method

.method public final k(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/wx0;->E0:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/vx0;->p:Ljava/lang/String;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    move-object v0, v1

    .line 19
    :goto_0
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_2
    instance-of v2, p1, Ljava/lang/CharSequence;

    .line 23
    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    :goto_1
    return-void

    .line 37
    :cond_3
    :goto_2
    iget-object v0, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    iput-object v1, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 44
    .line 45
    .line 46
    :cond_4
    iput-object v1, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v0, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 49
    .line 50
    if-eqz v0, :cond_5

    .line 51
    .line 52
    iput-object v1, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 55
    .line 56
    .line 57
    :cond_5
    invoke-virtual {p0}, Lׅ/wx0;->b0()V

    .line 58
    .line 59
    .line 60
    instance-of v0, p1, Ljava/lang/CharSequence;

    .line 61
    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    check-cast p1, Ljava/lang/CharSequence;

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    move-object p1, v1

    .line 68
    :goto_3
    if-eqz p1, :cond_7

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_7

    .line 75
    .line 76
    invoke-static {p1}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :cond_7
    iput-object v1, p0, Lׅ/wx0;->D0:Ljava/lang/Integer;

    .line 81
    .line 82
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/wx0;->V()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget v1, p0, Lׅ/wx0;->A0:I

    .line 15
    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget v2, p0, Lׅ/wx0;->E0:I

    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    iput v2, p0, Lׅ/wx0;->E0:I

    .line 25
    .line 26
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    iget v0, p0, Lׅ/wx0;->E0:I

    .line 30
    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    iput v0, p0, Lׅ/wx0;->E0:I

    .line 34
    .line 35
    iput-object v1, p0, Lׅ/wx0;->D0:Ljava/lang/Integer;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    iget v1, p0, Lׅ/wx0;->E0:I

    .line 40
    .line 41
    add-int/lit8 v1, v1, -0x1

    .line 42
    .line 43
    iput v1, p0, Lׅ/wx0;->E0:I

    .line 44
    .line 45
    throw v0

    .line 46
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lׅ/wx0;->W()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lׅ/wx0;->c0()V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-object v1, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iput-object v1, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0}, Lׅ/wx0;->b0()V

    .line 21
    .line 22
    .line 23
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onVisibilityAggregated(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onVisibilityAggregated(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/wx0;->c0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/wx0;->c0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/wx0;->c0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
