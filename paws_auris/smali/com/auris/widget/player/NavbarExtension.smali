.class public Lcom/auris/widget/player/NavbarExtension;
.super Lcom/auris/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/gm;
.implements Lׅ/o22;
.implements Lׅ/sn1;
.implements Lׅ/tn1;
.implements Lׅ/ev1;
.implements Lׅ/sm;


# instance fields
.field public D:Landroid/view/View;

.field public final E:I

.field public final F:Lׅ/um;

.field public G:Lׅ/gx0;

.field public final I:F

.field public final J:F

.field public final t:Lׅ/wm;

.field public final u:Lׅ/vm;

.field public v:Lׅ/yn1;

.field public final w:I

.field public z:Lcom/auris/widget/base/Shim;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    sget-object v1, Lׅ/wa1;->a0:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, -0x1

    .line 12
    invoke-virtual {v1, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    iput v3, p0, Lcom/auris/widget/player/NavbarExtension;->w:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iput v2, p0, Lcom/auris/widget/player/NavbarExtension;->E:I

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    const/16 v3, 0xfa

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    int-to-float v2, v2

    .line 33
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 34
    .line 35
    div-float/2addr v2, v4

    .line 36
    iput v2, p0, Lcom/auris/widget/player/NavbarExtension;->I:F

    .line 37
    .line 38
    const/4 v2, 0x3

    .line 39
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    int-to-float v2, v2

    .line 44
    div-float/2addr v2, v4

    .line 45
    iput v2, p0, Lcom/auris/widget/player/NavbarExtension;->J:F

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lׅ/um;

    .line 51
    .line 52
    invoke-direct {v1, p1, p2, v0, v0}, Lׅ/um;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lcom/auris/widget/player/NavbarExtension;->F:Lׅ/um;

    .line 56
    .line 57
    new-instance p1, Lׅ/vm;

    .line 58
    .line 59
    invoke-direct {p1, p0, p0, p0, v1}, Lׅ/vm;-><init>(Lׅ/sm;Landroid/view/View;Lׅ/sn1;Lׅ/um;)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/auris/widget/player/NavbarExtension;->u:Lׅ/vm;

    .line 63
    .line 64
    new-instance p2, Lׅ/wm;

    .line 65
    .line 66
    invoke-direct {p2, p0, p0, p1}, Lׅ/wm;-><init>(Lׅ/o22;Landroid/view/View;Lׅ/vm;)V

    .line 67
    .line 68
    .line 69
    iput-object p2, p0, Lcom/auris/widget/player/NavbarExtension;->t:Lׅ/wm;

    .line 70
    .line 71
    return-void
.end method


# virtual methods
.method public final F(IZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final H0(Lׅ/zn1;IZ)V
    .locals 0

    .line 1
    const p1, 0x7f0d014f

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_0

    .line 5
    .line 6
    const p1, 0x7f0d0150

    .line 7
    .line 8
    .line 9
    if-eq p2, p1, :cond_0

    .line 10
    .line 11
    const p1, 0x7f0d06db

    .line 12
    .line 13
    .line 14
    if-ne p2, p1, :cond_1

    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auris/widget/player/NavbarExtension;->z:Lcom/auris/widget/base/Shim;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iput-object p0, p1, Lcom/auris/widget/base/Shim;->B:Lׅ/ev1;

    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final I0(Landroid/view/View;)I
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/auris/widget/player/NavbarExtension;->d(ZZ)V

    .line 4
    .line 5
    .line 6
    return v0
.end method

.method public final M0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final N(Lׅ/zn1;ZII)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/NavbarExtension;->v:Lׅ/yn1;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz p2, :cond_3

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    const p1, 0x7f0d0133

    .line 11
    .line 12
    .line 13
    if-eq p3, p1, :cond_1

    .line 14
    .line 15
    const p1, 0x7f0d014e

    .line 16
    .line 17
    .line 18
    if-eq p3, p1, :cond_1

    .line 19
    .line 20
    const p1, 0x7f0d06da

    .line 21
    .line 22
    .line 23
    if-ne p3, p1, :cond_3

    .line 24
    .line 25
    :cond_1
    iget-object p1, p0, Lcom/auris/widget/player/NavbarExtension;->z:Lcom/auris/widget/base/Shim;

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    iget-object p2, p1, Lcom/auris/widget/base/Shim;->B:Lׅ/ev1;

    .line 30
    .line 31
    if-ne p2, p0, :cond_2

    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    iput-object p2, p1, Lcom/auris/widget/base/Shim;->B:Lׅ/ev1;

    .line 35
    .line 36
    :cond_2
    iget-object p1, p0, Lcom/auris/widget/player/NavbarExtension;->G:Lׅ/gx0;

    .line 37
    .line 38
    if-eqz p1, :cond_4

    .line 39
    .line 40
    invoke-virtual {p1}, Lׅ/gx0;->t1()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    if-eqz p2, :cond_4

    .line 45
    .line 46
    const p1, 0x7f0d0546

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/FastLayout;->i1(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_4

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 56
    .line 57
    .line 58
    :cond_4
    :goto_0
    return-void
.end method

.method public final Q0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/NavbarExtension;->t:Lׅ/wm;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/wm;->Н()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final V0(Lׅ/zn1;F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Z0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/NavbarExtension;->D:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final a0(I)I
    .locals 1

    .line 1
    const v0, 0x7f0d014f

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1

    .line 8
    :cond_0
    const v0, 0x7f0d0150

    .line 9
    .line 10
    .line 11
    if-ne p1, v0, :cond_1

    .line 12
    .line 13
    const p1, 0x7f0d014e

    .line 14
    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const v0, 0x7f0d06db

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    const p1, 0x7f0d06da

    .line 23
    .line 24
    .line 25
    return p1

    .line 26
    :cond_2
    const/high16 p1, -0x80000000

    .line 27
    .line 28
    return p1
.end method

.method public final b0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(ZZ)V
    .locals 5

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/NavbarExtension;->v:Lׅ/yn1;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    check-cast p1, Lׅ/do1;

    .line 7
    .line 8
    iget v0, p1, Lׅ/do1;->X:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const v2, 0x7f0d06da

    .line 12
    .line 13
    .line 14
    const/high16 v3, -0x80000000

    .line 15
    .line 16
    if-eq v0, v2, :cond_5

    .line 17
    .line 18
    const v4, 0x7f0d06db

    .line 19
    .line 20
    .line 21
    if-ne v0, v4, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const v2, 0x7f0d014e

    .line 25
    .line 26
    .line 27
    if-eq v0, v2, :cond_5

    .line 28
    .line 29
    const v4, 0x7f0d0150

    .line 30
    .line 31
    .line 32
    if-ne v0, v4, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const v2, 0x7f0d014f

    .line 36
    .line 37
    .line 38
    if-eq v0, v2, :cond_4

    .line 39
    .line 40
    iget v0, p1, Lׅ/do1;->B:I

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/high16 v2, -0x80000000

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_4
    :goto_0
    const/4 v2, 0x0

    .line 49
    :cond_5
    :goto_1
    if-eq v2, v3, :cond_7

    .line 50
    .line 51
    invoke-virtual {p1, v2, v1}, Lׅ/do1;->р(IZ)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_7

    .line 56
    .line 57
    if-eqz p2, :cond_6

    .line 58
    .line 59
    iget-object p2, p0, Lcom/auris/widget/player/NavbarExtension;->F:Lׅ/um;

    .line 60
    .line 61
    iget p2, p2, Lׅ/um;->Х:F

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_6
    const/4 p2, 0x0

    .line 65
    :goto_2
    const/4 v0, 0x1

    .line 66
    invoke-virtual {p1, v0, p2, p0}, Lׅ/do1;->Х(ZFLׅ/sn1;)V

    .line 67
    .line 68
    .line 69
    :cond_7
    :goto_3
    return-void
.end method

.method public final dispatchUnhandledMove(Landroid/view/View;I)Z
    .locals 1

    .line 1
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1, p2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->А(Lcom/auris/widget/base/FastLayout;Landroid/view/View;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public final focusSearch(I)Landroid/view/View;
    .locals 2

    .line 1
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    .line 2
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->А(Lcom/auris/widget/base/FastLayout;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final focusSearch(Landroid/view/View;I)Landroid/view/View;
    .locals 1

    .line 3
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v0

    invoke-virtual {v0, p0, p1, p2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    .line 4
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->А(Lcom/auris/widget/base/FastLayout;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final i(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final l(Landroid/view/View;)I
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/auris/widget/player/NavbarExtension;->d(ZZ)V

    .line 4
    .line 5
    .line 6
    return v0
.end method

.method public final l0(Z)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lׅ/yu0;->P(Landroid/view/ViewGroup;)Lׅ/yn1;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auris/widget/player/NavbarExtension;->v:Lׅ/yn1;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    const/4 v1, -0x1

    .line 13
    iget v2, p0, Lcom/auris/widget/player/NavbarExtension;->w:I

    .line 14
    .line 15
    if-eq v2, v1, :cond_0

    .line 16
    .line 17
    move-object v3, v0

    .line 18
    check-cast v3, Lׅ/do1;

    .line 19
    .line 20
    iget-object v3, v3, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 21
    .line 22
    invoke-virtual {v3, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    instance-of v3, v2, Lcom/auris/widget/base/Shim;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    check-cast v2, Lcom/auris/widget/base/Shim;

    .line 31
    .line 32
    iput-object v2, p0, Lcom/auris/widget/player/NavbarExtension;->z:Lcom/auris/widget/base/Shim;

    .line 33
    .line 34
    :cond_0
    iget v2, p0, Lcom/auris/widget/player/NavbarExtension;->E:I

    .line 35
    .line 36
    if-eq v2, v1, :cond_1

    .line 37
    .line 38
    move-object v1, v0

    .line 39
    check-cast v1, Lׅ/do1;

    .line 40
    .line 41
    iget-object v1, v1, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iput-object v1, p0, Lcom/auris/widget/player/NavbarExtension;->D:Landroid/view/View;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iput-object p0, p0, Lcom/auris/widget/player/NavbarExtension;->D:Landroid/view/View;

    .line 51
    .line 52
    :goto_0
    iget-object v1, p0, Lcom/auris/widget/player/NavbarExtension;->u:Lׅ/vm;

    .line 53
    .line 54
    iput-object v0, v1, Lׅ/vm;->A:Lׅ/yn1;

    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 60
    .line 61
    .line 62
    throw v0
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/NavbarExtension;->t:Lׅ/wm;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/j0;->х(Landroid/view/MotionEvent;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    invoke-super {p0, p1}, Lcom/auris/widget/base/FastLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    return v1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auris/widget/player/NavbarExtension;->t:Lׅ/wm;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lׅ/j0;->х(Landroid/view/MotionEvent;)I

    .line 11
    .line 12
    .line 13
    :cond_0
    return v1
.end method

.method public final t1(ZZZZ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    const p1, 0x7f0d06db

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const p1, 0x7f0d0150

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const p1, 0x7f0d014f

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object p2, p0, Lcom/auris/widget/player/NavbarExtension;->F:Lׅ/um;

    .line 20
    .line 21
    iget p2, p2, Lׅ/um;->х:F

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_2
    if-eqz p2, :cond_4

    .line 25
    .line 26
    if-eqz p3, :cond_3

    .line 27
    .line 28
    const p1, 0x7f0d06da

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_3
    const p1, 0x7f0d014e

    .line 33
    .line 34
    .line 35
    :goto_1
    iget p2, p0, Lcom/auris/widget/player/NavbarExtension;->I:F

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_4
    iget p2, p0, Lcom/auris/widget/player/NavbarExtension;->J:F

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    :goto_2
    invoke-static {p2, v0}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(FZ)F

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iget-object p3, p0, Lcom/auris/widget/player/NavbarExtension;->v:Lׅ/yn1;

    .line 46
    .line 47
    if-eqz p3, :cond_6

    .line 48
    .line 49
    if-nez p4, :cond_5

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 52
    .line 53
    .line 54
    move-result p4

    .line 55
    if-eqz p4, :cond_5

    .line 56
    .line 57
    check-cast p3, Lׅ/do1;

    .line 58
    .line 59
    invoke-virtual {p3, p1, v0}, Lׅ/do1;->р(IZ)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_6

    .line 64
    .line 65
    const/4 p1, 0x1

    .line 66
    const/4 p4, 0x0

    .line 67
    invoke-virtual {p3, p1, p2, p4}, Lׅ/do1;->Х(ZFLׅ/sn1;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    check-cast p3, Lׅ/do1;

    .line 72
    .line 73
    invoke-virtual {p3, p1}, Lׅ/do1;->f(I)Z

    .line 74
    .line 75
    .line 76
    :cond_6
    return-void
.end method

.method public final u()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/NavbarExtension;->v:Lׅ/yn1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast v0, Lׅ/do1;

    .line 6
    .line 7
    iget v1, v0, Lׅ/do1;->X:I

    .line 8
    .line 9
    iget v0, v0, Lׅ/do1;->B:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v0, v2, :cond_0

    .line 13
    .line 14
    const v0, 0x7f0d0150

    .line 15
    .line 16
    .line 17
    if-eq v1, v0, :cond_0

    .line 18
    .line 19
    const v0, 0x7f0d014f

    .line 20
    .line 21
    .line 22
    if-eq v1, v0, :cond_0

    .line 23
    .line 24
    const v0, 0x7f0d06db

    .line 25
    .line 26
    .line 27
    if-ne v1, v0, :cond_1

    .line 28
    .line 29
    :cond_0
    return v2

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    return v0
.end method

.method public final y(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/NavbarExtension;->t:Lׅ/wm;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/wm;->H(Landroid/view/MotionEvent;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
