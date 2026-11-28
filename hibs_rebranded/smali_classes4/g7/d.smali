.class public abstract Lg7/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg7/d$a;
    }
.end annotation


# instance fields
.field public a:Lf7/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf7/k<",
            "*>;"
        }
    .end annotation
.end field

.field public b:Landroid/view/View;

.field public final c:Landroid/graphics/Rect;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:Lg7/d$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lg7/d;->c:Landroid/graphics/Rect;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lg7/d;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lg7/d;->l(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lg7/d;FIF)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lg7/d;->k(FIF)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lg7/d;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()F
    .locals 3

    .line 1
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const/high16 v2, 0x3f800000    # 1.0f

    .line 11
    .line 12
    invoke-static {v1, v2, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public e()Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lf7/k<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg7/d;->a:Lf7/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lg7/d;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .line 1
    iget v0, p0, Lg7/d;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lg7/d;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lg7/d;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public j(FFFF)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lg7/d;->d()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-float/2addr p1, p2

    .line 6
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    cmpl-float p1, p1, v0

    .line 11
    .line 12
    if-gez p1, :cond_1

    .line 13
    .line 14
    sub-float/2addr p3, p4

    .line 15
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    cmpl-float p1, p1, v0

    .line 20
    .line 21
    if-ltz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 27
    :goto_1
    return p1
.end method

.method public final synthetic k(FIF)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lg7/d;->c()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lg7/d;->c:Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lg7/d;->c:Landroid/graphics/Rect;

    .line 11
    .line 12
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 13
    .line 14
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iget v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 18
    .line 19
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 20
    .line 21
    sub-int/2addr v2, v0

    .line 22
    int-to-float v0, v1

    .line 23
    mul-float v0, v0, p1

    .line 24
    .line 25
    int-to-float p1, p2

    .line 26
    const/high16 p2, 0x40000000    # 2.0f

    .line 27
    .line 28
    div-float/2addr p1, p2

    .line 29
    sub-float/2addr v0, p1

    .line 30
    float-to-int p2, v0

    .line 31
    int-to-float v0, v2

    .line 32
    mul-float v0, v0, p3

    .line 33
    .line 34
    sub-float/2addr v0, p1

    .line 35
    float-to-int p1, v0

    .line 36
    invoke-virtual {p0, p2, p1}, Lg7/d;->q(II)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lg7/d;->e()Lf7/k;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance p2, Lg7/b;

    .line 44
    .line 45
    invoke-direct {p2, p0}, Lg7/b;-><init>(Lg7/d;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2}, Lf7/k;->x(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final synthetic l(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg7/d;->n()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, p1, p2}, Landroid/view/View$OnTouchListener;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public m()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lg7/d;->c()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Lg7/d;->c()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v2, p0, Lg7/d;->f:I

    .line 18
    .line 19
    iget v3, p0, Lg7/d;->h:I

    .line 20
    .line 21
    sub-int/2addr v2, v3

    .line 22
    iget v3, p0, Lg7/d;->g:I

    .line 23
    .line 24
    iget v4, p0, Lg7/d;->i:I

    .line 25
    .line 26
    sub-int/2addr v3, v4

    .line 27
    int-to-float v4, v2

    .line 28
    const/high16 v5, 0x40000000    # 2.0f

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    const/high16 v7, 0x3f800000    # 1.0f

    .line 32
    .line 33
    cmpg-float v8, v4, v7

    .line 34
    .line 35
    if-gez v8, :cond_0

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget v8, p0, Lg7/d;->d:I

    .line 40
    .line 41
    add-int/2addr v2, v0

    .line 42
    sub-int/2addr v8, v2

    .line 43
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    int-to-float v2, v2

    .line 48
    cmpg-float v2, v2, v7

    .line 49
    .line 50
    if-gez v2, :cond_1

    .line 51
    .line 52
    const/high16 v4, 0x3f800000    # 1.0f

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    int-to-float v2, v0

    .line 56
    div-float/2addr v2, v5

    .line 57
    add-float/2addr v4, v2

    .line 58
    iget v2, p0, Lg7/d;->d:I

    .line 59
    .line 60
    int-to-float v2, v2

    .line 61
    div-float/2addr v4, v2

    .line 62
    :goto_0
    int-to-float v2, v3

    .line 63
    cmpg-float v8, v2, v7

    .line 64
    .line 65
    if-gez v8, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    iget v6, p0, Lg7/d;->e:I

    .line 69
    .line 70
    add-int/2addr v3, v1

    .line 71
    sub-int/2addr v6, v3

    .line 72
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    int-to-float v3, v3

    .line 77
    cmpg-float v3, v3, v7

    .line 78
    .line 79
    if-gez v3, :cond_3

    .line 80
    .line 81
    const/high16 v6, 0x3f800000    # 1.0f

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    int-to-float v1, v1

    .line 85
    div-float/2addr v1, v5

    .line 86
    add-float/2addr v2, v1

    .line 87
    iget v1, p0, Lg7/d;->e:I

    .line 88
    .line 89
    int-to-float v1, v1

    .line 90
    div-float v6, v2, v1

    .line 91
    .line 92
    :goto_1
    invoke-virtual {p0}, Lg7/d;->e()Lf7/k;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    new-instance v2, Lg7/c;

    .line 97
    .line 98
    invoke-direct {v2, p0, v4, v0, v6}, Lg7/c;-><init>(Lg7/d;FIF)V

    .line 99
    .line 100
    .line 101
    const-wide/16 v3, 0x64

    .line 102
    .line 103
    invoke-virtual {v1, v2, v3, v4}, Lf7/k;->z(Ljava/lang/Runnable;J)Z

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public n()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lg7/d;->c()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p0, Lg7/d;->c:Landroid/graphics/Rect;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lg7/d;->c:Landroid/graphics/Rect;

    .line 14
    .line 15
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 16
    .line 17
    iget v3, v1, Landroid/graphics/Rect;->left:I

    .line 18
    .line 19
    sub-int/2addr v2, v3

    .line 20
    iput v2, p0, Lg7/d;->d:I

    .line 21
    .line 22
    iget v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 23
    .line 24
    iget v1, v1, Landroid/graphics/Rect;->top:I

    .line 25
    .line 26
    sub-int/2addr v2, v1

    .line 27
    iput v2, p0, Lg7/d;->e:I

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    new-array v1, v1, [I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    aget v0, v1, v0

    .line 37
    .line 38
    iput v0, p0, Lg7/d;->f:I

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    aget v0, v1, v0

    .line 42
    .line 43
    iput v0, p0, Lg7/d;->g:I

    .line 44
    .line 45
    iget-object v0, p0, Lg7/d;->c:Landroid/graphics/Rect;

    .line 46
    .line 47
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 48
    .line 49
    iput v1, p0, Lg7/d;->h:I

    .line 50
    .line 51
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 52
    .line 53
    iput v0, p0, Lg7/d;->i:I

    .line 54
    .line 55
    return-void
.end method

.method public o(Lf7/k;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf7/k<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg7/d;->a:Lf7/k;

    .line 2
    .line 3
    invoke-virtual {p1}, Lf7/k;->m()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lg7/d;->b:Landroid/view/View;

    .line 8
    .line 9
    new-instance v0, Lg7/a;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lg7/a;-><init>(Lg7/d;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lg7/d;->b:Landroid/view/View;

    .line 18
    .line 19
    new-instance v0, Lg7/b;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lg7/b;-><init>(Lg7/d;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public p(FF)V
    .locals 0

    .line 1
    float-to-int p1, p1

    .line 2
    float-to-int p2, p2

    .line 3
    invoke-virtual {p0, p1, p2}, Lg7/d;->q(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lg7/d;->a:Lf7/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf7/k;->r()Landroid/view/WindowManager$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 11
    .line 12
    const v2, 0x800033

    .line 13
    .line 14
    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 18
    .line 19
    if-ne v1, p1, :cond_1

    .line 20
    .line 21
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 22
    .line 23
    if-ne v1, p2, :cond_1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 27
    .line 28
    if-ne v1, p1, :cond_2

    .line 29
    .line 30
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 31
    .line 32
    if-eq v1, p2, :cond_3

    .line 33
    .line 34
    :cond_2
    iget-object v1, p0, Lg7/d;->j:Lg7/d$a;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-interface {v1, p1, p2}, Lg7/d$a;->a(II)V

    .line 39
    .line 40
    .line 41
    :cond_3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 42
    .line 43
    iput p2, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 44
    .line 45
    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 46
    .line 47
    iget-object p1, p0, Lg7/d;->a:Lf7/k;

    .line 48
    .line 49
    invoke-virtual {p1}, Lf7/k;->X0()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public setOnLocationListener(Lg7/d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg7/d;->j:Lg7/d$a;

    .line 2
    .line 3
    return-void
.end method
