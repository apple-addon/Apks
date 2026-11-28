.class public Lcom/google/android/material/carousel/CarouselLayoutManager;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$y$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/carousel/CarouselLayoutManager$b;,
        Lcom/google/android/material/carousel/CarouselLayoutManager$c;,
        Lcom/google/android/material/carousel/CarouselLayoutManager$a;
    }
.end annotation


# instance fields
.field public M:I

.field public Q:I

.field public T:I

.field public final U:Lcom/google/android/material/carousel/CarouselLayoutManager$b;

.field public final V:Lgf/i;

.field public W:Lcom/google/android/material/carousel/c;

.field public X:Lcom/google/android/material/carousel/b;

.field public Y:I

.field public Z:Ljava/util/HashMap;

.field public a0:Lgf/f;

.field public final b0:Landroid/view/View$OnLayoutChangeListener;

.field public c0:I

.field public d0:I

.field public final e0:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Lgf/i;

    invoke-direct {v0}, Lgf/i;-><init>()V

    .line 2
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$n;-><init>()V

    .line 3
    new-instance v1, Lcom/google/android/material/carousel/CarouselLayoutManager$b;

    invoke-direct {v1}, Lcom/google/android/material/carousel/CarouselLayoutManager$b;-><init>()V

    iput-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->U:Lcom/google/android/material/carousel/CarouselLayoutManager$b;

    const/4 v1, 0x0

    .line 4
    iput v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 5
    new-instance v2, Lgf/b;

    invoke-direct {v2, p0}, Lgf/b;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;)V

    iput-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->b0:Landroid/view/View$OnLayoutChangeListener;

    const/4 v2, -0x1

    .line 6
    iput v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->d0:I

    .line 7
    iput v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->e0:I

    .line 8
    iput-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->n1()V

    .line 10
    invoke-virtual {p0, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->p1(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 11
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$n;-><init>()V

    .line 12
    new-instance p3, Lcom/google/android/material/carousel/CarouselLayoutManager$b;

    invoke-direct {p3}, Lcom/google/android/material/carousel/CarouselLayoutManager$b;-><init>()V

    iput-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->U:Lcom/google/android/material/carousel/CarouselLayoutManager$b;

    const/4 p3, 0x0

    .line 13
    iput p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 14
    new-instance p4, Lgf/b;

    invoke-direct {p4, p0}, Lgf/b;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;)V

    iput-object p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->b0:Landroid/view/View$OnLayoutChangeListener;

    const/4 p4, -0x1

    .line 15
    iput p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->d0:I

    .line 16
    iput p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->e0:I

    .line 17
    new-instance p4, Lgf/i;

    invoke-direct {p4}, Lgf/i;-><init>()V

    .line 18
    iput-object p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 19
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->n1()V

    if-eqz p2, :cond_0

    .line 20
    sget-object p4, LWe/a;->i:[I

    invoke-virtual {p1, p2, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 21
    invoke-virtual {p1, p3, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    .line 22
    iput p2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->e0:I

    .line 23
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->n1()V

    .line 24
    invoke-virtual {p1, p3, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->p1(I)V

    .line 25
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_0
    return-void
.end method

.method public static g1(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$c;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/b$b;",
            ">;FZ)",
            "Lcom/google/android/material/carousel/CarouselLayoutManager$c;"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    .line 4
    .line 5
    const v2, -0x800001

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move v6, v0

    .line 10
    move v7, v6

    .line 11
    move v8, v7

    .line 12
    move v9, v8

    .line 13
    move v4, v2

    .line 14
    move v5, v3

    .line 15
    move v2, v1

    .line 16
    move v3, v2

    .line 17
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v10

    .line 21
    if-ge v5, v10, :cond_5

    .line 22
    .line 23
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v10

    .line 27
    check-cast v10, Lcom/google/android/material/carousel/b$b;

    .line 28
    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    iget v10, v10, Lcom/google/android/material/carousel/b$b;->b:F

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    iget v10, v10, Lcom/google/android/material/carousel/b$b;->a:F

    .line 35
    .line 36
    :goto_1
    sub-float v11, v10, p1

    .line 37
    .line 38
    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    .line 39
    .line 40
    .line 41
    move-result v11

    .line 42
    cmpg-float v12, v10, p1

    .line 43
    .line 44
    if-gtz v12, :cond_1

    .line 45
    .line 46
    cmpg-float v12, v11, v1

    .line 47
    .line 48
    if-gtz v12, :cond_1

    .line 49
    .line 50
    move v6, v5

    .line 51
    move v1, v11

    .line 52
    :cond_1
    cmpl-float v12, v10, p1

    .line 53
    .line 54
    if-lez v12, :cond_2

    .line 55
    .line 56
    cmpg-float v12, v11, v2

    .line 57
    .line 58
    if-gtz v12, :cond_2

    .line 59
    .line 60
    move v8, v5

    .line 61
    move v2, v11

    .line 62
    :cond_2
    cmpg-float v11, v10, v3

    .line 63
    .line 64
    if-gtz v11, :cond_3

    .line 65
    .line 66
    move v7, v5

    .line 67
    move v3, v10

    .line 68
    :cond_3
    cmpl-float v11, v10, v4

    .line 69
    .line 70
    if-lez v11, :cond_4

    .line 71
    .line 72
    move v9, v5

    .line 73
    move v4, v10

    .line 74
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_5
    if-ne v6, v0, :cond_6

    .line 78
    .line 79
    move v6, v7

    .line 80
    :cond_6
    if-ne v8, v0, :cond_7

    .line 81
    .line 82
    move v8, v9

    .line 83
    :cond_7
    new-instance p1, Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 84
    .line 85
    invoke-interface {p0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Lcom/google/android/material/carousel/b$b;

    .line 90
    .line 91
    invoke-interface {p0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Lcom/google/android/material/carousel/b$b;

    .line 96
    .line 97
    invoke-direct {p1, p2, p0}, Lcom/google/android/material/carousel/CarouselLayoutManager$c;-><init>(Lcom/google/android/material/carousel/b$b;Lcom/google/android/material/carousel/b$b;)V

    .line 98
    .line 99
    .line 100
    return-object p1
.end method


# virtual methods
.method public final A(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-gt v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/google/android/material/carousel/c;->a:Lcom/google/android/material/carousel/b;

    .line 22
    .line 23
    iget v0, v0, Lcom/google/android/material/carousel/b;->a:F

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->C(Landroidx/recyclerview/widget/RecyclerView$z;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    int-to-float p1, p1

    .line 30
    div-float/2addr v0, p1

    .line 31
    iget p0, p0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 32
    .line 33
    int-to-float p0, p0

    .line 34
    mul-float/2addr p0, v0

    .line 35
    float-to-int p0, p0

    .line 36
    return p0

    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method public final B(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 2
    .line 3
    return p0
.end method

.method public final C(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 0

    .line 1
    iget p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 4
    .line 5
    sub-int/2addr p1, p0

    .line 6
    return p1
.end method

.method public final E0(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z
    .locals 3

    .line 1
    iget-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    if-nez p3, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 12
    .line 13
    .line 14
    move-result p5

    .line 15
    invoke-virtual {p0, p5}, Lcom/google/android/material/carousel/CarouselLayoutManager;->d1(I)Lcom/google/android/material/carousel/b;

    .line 16
    .line 17
    .line 18
    move-result-object p5

    .line 19
    invoke-virtual {p0, p3, p5}, Lcom/google/android/material/carousel/CarouselLayoutManager;->f1(ILcom/google/android/material/carousel/b;)I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-nez p3, :cond_1

    .line 24
    .line 25
    :goto_0
    return p4

    .line 26
    :cond_1
    iget p5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 27
    .line 28
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 29
    .line 30
    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 31
    .line 32
    add-int v2, p5, p3

    .line 33
    .line 34
    if-ge v2, v0, :cond_2

    .line 35
    .line 36
    sub-int p3, v0, p5

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    if-le v2, v1, :cond_3

    .line 40
    .line 41
    sub-int p3, v1, p5

    .line 42
    .line 43
    :cond_3
    :goto_1
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 44
    .line 45
    add-int/2addr p5, p3

    .line 46
    int-to-float p3, p5

    .line 47
    int-to-float p5, v0

    .line 48
    int-to-float v0, v1

    .line 49
    invoke-virtual {v2, p3, p5, v0}, Lcom/google/android/material/carousel/c;->b(FFF)Lcom/google/android/material/carousel/b;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->f1(ILcom/google/android/material/carousel/b;)I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1, p2, p4}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    invoke-virtual {p1, p4, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 72
    .line 73
    .line 74
    :goto_2
    const/4 p0, 0x1

    .line 75
    return p0
.end method

.method public final F()Landroidx/recyclerview/widget/RecyclerView$o;
    .locals 1

    .line 1
    new-instance p0, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 2
    .line 3
    const/4 v0, -0x2

    .line 4
    invoke-direct {p0, v0, v0}, Landroidx/recyclerview/widget/RecyclerView$o;-><init>(II)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public final G0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o1(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final H0(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->d0:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->d1(I)Lcom/google/android/material/carousel/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->e1(ILcom/google/android/material/carousel/b;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    add-int/lit8 v0, v0, -0x1

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {p1, v1, v0}, LBd/c;->f(III)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 34
    .line 35
    iget-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->r1(Lcom/google/android/material/carousel/c;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->F0()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final I0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->s()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->o1(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final N(Landroid/graphics/Rect;Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$n;->N(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/graphics/Rect;->centerY()I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    int-to-float p2, p2

    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Rect;->centerX()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    int-to-float p2, p2

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-static {v0, p2, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->g1(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Lcom/google/android/material/carousel/b$b;

    .line 30
    .line 31
    iget v2, v1, Lcom/google/android/material/carousel/b$b;->d:F

    .line 32
    .line 33
    iget-object v0, v0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Lcom/google/android/material/carousel/b$b;

    .line 34
    .line 35
    iget v3, v0, Lcom/google/android/material/carousel/b$b;->d:F

    .line 36
    .line 37
    iget v1, v1, Lcom/google/android/material/carousel/b$b;->b:F

    .line 38
    .line 39
    iget v0, v0, Lcom/google/android/material/carousel/b$b;->b:F

    .line 40
    .line 41
    invoke-static {v2, v3, v1, v0, p2}, LXe/b;->b(FFFFF)F

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v1, 0x0

    .line 50
    const/high16 v2, 0x40000000    # 2.0f

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    int-to-float v0, v0

    .line 59
    sub-float/2addr v0, p2

    .line 60
    div-float/2addr v0, v2

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    move v0, v1

    .line 63
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_2

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    int-to-float p0, p0

    .line 75
    sub-float/2addr p0, p2

    .line 76
    div-float v1, p0, v2

    .line 77
    .line 78
    :goto_1
    iget p0, p1, Landroid/graphics/Rect;->left:I

    .line 79
    .line 80
    int-to-float p0, p0

    .line 81
    add-float/2addr p0, v0

    .line 82
    float-to-int p0, p0

    .line 83
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 84
    .line 85
    int-to-float p2, p2

    .line 86
    add-float/2addr p2, v1

    .line 87
    float-to-int p2, p2

    .line 88
    iget v2, p1, Landroid/graphics/Rect;->right:I

    .line 89
    .line 90
    int-to-float v2, v2

    .line 91
    sub-float/2addr v2, v0

    .line 92
    float-to-int v0, v2

    .line 93
    iget v2, p1, Landroid/graphics/Rect;->bottom:I

    .line 94
    .line 95
    int-to-float v2, v2

    .line 96
    sub-float/2addr v2, v1

    .line 97
    float-to-int v1, v2

    .line 98
    invoke-virtual {p1, p0, p2, v0, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final R0(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    new-instance v0, Lgf/c;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p0, p1}, Lgf/c;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput p2, v0, Landroidx/recyclerview/widget/RecyclerView$y;->a:I

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->S0(Landroidx/recyclerview/widget/RecyclerView$y;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final U0(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 2
    .line 3
    iget v0, v0, Lcom/google/android/material/carousel/b;->a:F

    .line 4
    .line 5
    const/high16 v1, 0x40000000    # 2.0f

    .line 6
    .line 7
    div-float/2addr v0, v1

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, p1, p2, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->n(Landroid/view/View;IZ)V

    .line 10
    .line 11
    .line 12
    iget p2, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->c:F

    .line 13
    .line 14
    sub-float v1, p2, v0

    .line 15
    .line 16
    float-to-int v1, v1

    .line 17
    add-float/2addr p2, v0

    .line 18
    float-to-int p2, p2

    .line 19
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 20
    .line 21
    invoke-virtual {v0, p1, v1, p2}, Lgf/f;->j(Landroid/view/View;II)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->d:Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 25
    .line 26
    iget p3, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->b:F

    .line 27
    .line 28
    invoke-virtual {p0, p1, p3, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->q1(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$c;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final V0(FF)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sub-float/2addr p1, p2

    .line 8
    return p1

    .line 9
    :cond_0
    add-float/2addr p1, p2

    .line 10
    return p1
.end method

.method public final W0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Z0(I)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge p1, v1, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0, p2, v0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->l1(Landroidx/recyclerview/widget/RecyclerView$u;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->c:F

    .line 16
    .line 17
    iget-object v3, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->d:Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 18
    .line 19
    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->j1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 27
    .line 28
    iget v4, v4, Lcom/google/android/material/carousel/b;->a:F

    .line 29
    .line 30
    invoke-virtual {p0, v0, v4}, Lcom/google/android/material/carousel/CarouselLayoutManager;->V0(FF)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0, v2, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->k1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->a:Landroid/view/View;

    .line 42
    .line 43
    const/4 v3, -0x1

    .line 44
    invoke-virtual {p0, v2, v3, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->U0(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$a;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    :goto_2
    return-void
.end method

.method public final X0(ILandroidx/recyclerview/widget/RecyclerView$u;)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Z0(I)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    if-ltz p1, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0, p2, v0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->l1(Landroidx/recyclerview/widget/RecyclerView$u;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->d:Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 12
    .line 13
    iget v3, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->c:F

    .line 14
    .line 15
    invoke-virtual {p0, v3, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->k1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    goto :goto_3

    .line 22
    :cond_0
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 23
    .line 24
    iget v4, v4, Lcom/google/android/material/carousel/b;->a:F

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_1

    .line 31
    .line 32
    add-float/2addr v0, v4

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    sub-float/2addr v0, v4

    .line 35
    :goto_1
    invoke-virtual {p0, v3, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->j1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    iget-object v2, v1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->a:Landroid/view/View;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-virtual {p0, v2, v3, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->U0(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$a;)V

    .line 46
    .line 47
    .line 48
    :goto_2
    add-int/lit8 p1, p1, -0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    :goto_3
    return-void
.end method

.method public final Y0(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$c;)F
    .locals 5

    .line 1
    iget-object v0, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Lcom/google/android/material/carousel/b$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/material/carousel/b$b;->b:F

    .line 4
    .line 5
    iget-object p3, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Lcom/google/android/material/carousel/b$b;

    .line 6
    .line 7
    iget v2, p3, Lcom/google/android/material/carousel/b$b;->b:F

    .line 8
    .line 9
    iget v3, v0, Lcom/google/android/material/carousel/b$b;->a:F

    .line 10
    .line 11
    iget v4, p3, Lcom/google/android/material/carousel/b$b;->a:F

    .line 12
    .line 13
    invoke-static {v1, v2, v3, v4, p2}, LXe/b;->b(FFFFF)F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/google/android/material/carousel/b;->b()Lcom/google/android/material/carousel/b$b;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eq p3, v2, :cond_1

    .line 24
    .line 25
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/google/android/material/carousel/b;->d()Lcom/google/android/material/carousel/b$b;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-ne v0, v2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v1

    .line 35
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Lgf/f;->b(Landroidx/recyclerview/widget/RecyclerView$o;)F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 48
    .line 49
    iget p0, p0, Lcom/google/android/material/carousel/b;->a:F

    .line 50
    .line 51
    div-float/2addr p1, p0

    .line 52
    sub-float/2addr p2, v4

    .line 53
    const/high16 p0, 0x3f800000    # 1.0f

    .line 54
    .line 55
    iget p3, p3, Lcom/google/android/material/carousel/b$b;->c:F

    .line 56
    .line 57
    sub-float/2addr p0, p3

    .line 58
    add-float/2addr p0, p1

    .line 59
    mul-float/2addr p0, p2

    .line 60
    add-float/2addr p0, v1

    .line 61
    return p0
.end method

.method public final Z()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final Z0(I)F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lgf/f;->h()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    int-to-float v0, v0

    .line 11
    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 12
    .line 13
    iget v1, v1, Lcom/google/android/material/carousel/b;->a:F

    .line 14
    .line 15
    int-to-float p1, p1

    .line 16
    mul-float/2addr v1, p1

    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->V0(FF)F

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final a(I)Landroid/graphics/PointF;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->d1(I)Lcom/google/android/material/carousel/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->e1(ILcom/google/android/material/carousel/b;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 16
    .line 17
    sub-int/2addr p1, v0

    .line 18
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    new-instance p0, Landroid/graphics/PointF;

    .line 26
    .line 27
    int-to-float p1, p1

    .line 28
    invoke-direct {p0, p1, v0}, Landroid/graphics/PointF;-><init>(FF)V

    .line 29
    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    new-instance p0, Landroid/graphics/PointF;

    .line 33
    .line 34
    int-to-float p1, p1

    .line 35
    invoke-direct {p0, v0, p1}, Landroid/graphics/PointF;-><init>(FF)V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method

.method public final a1(Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 5

    .line 1
    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->c1(Landroid/view/View;)F

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 18
    .line 19
    iget-object v4, v4, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 20
    .line 21
    invoke-static {v4, v3, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->g1(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {p0, v3, v4}, Lcom/google/android/material/carousel/CarouselLayoutManager;->k1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->D0(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$u;->j(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    :goto_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    sub-int/2addr v0, v2

    .line 43
    if-ltz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    sub-int/2addr v0, v2

    .line 50
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->c1(Landroid/view/View;)F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 59
    .line 60
    iget-object v4, v4, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 61
    .line 62
    invoke-static {v4, v3, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->g1(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {p0, v3, v4}, Lcom/google/android/material/carousel/CarouselLayoutManager;->j1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->D0(Landroid/view/View;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$u;->j(Landroid/view/View;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_2

    .line 84
    .line 85
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 86
    .line 87
    sub-int/2addr v0, v2

    .line 88
    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->X0(ILandroidx/recyclerview/widget/RecyclerView$u;)V

    .line 89
    .line 90
    .line 91
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 92
    .line 93
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->W0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_2
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    sub-int/2addr v1, v2

    .line 110
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    sub-int/2addr v0, v2

    .line 119
    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->X0(ILandroidx/recyclerview/widget/RecyclerView$u;)V

    .line 120
    .line 121
    .line 122
    add-int/2addr v1, v2

    .line 123
    invoke-virtual {p0, v1, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->W0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public final b1()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p0, p0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    iget p0, p0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 11
    .line 12
    return p0
.end method

.method public final c0(Landroid/view/View;)V
    .locals 9

    .line 1
    instance-of v0, p1, Lgf/h;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 10
    .line 11
    new-instance v1, Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->q(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    iget v2, v1, Landroid/graphics/Rect;->left:I

    .line 20
    .line 21
    iget v3, v1, Landroid/graphics/Rect;->right:I

    .line 22
    .line 23
    add-int/2addr v2, v3

    .line 24
    iget v3, v1, Landroid/graphics/Rect;->top:I

    .line 25
    .line 26
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 27
    .line 28
    add-int/2addr v3, v1

    .line 29
    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 34
    .line 35
    iget v4, v4, Lgf/f;->a:I

    .line 36
    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    iget-object v4, v1, Lcom/google/android/material/carousel/c;->a:Lcom/google/android/material/carousel/b;

    .line 40
    .line 41
    iget v4, v4, Lcom/google/android/material/carousel/b;->a:F

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 45
    .line 46
    int-to-float v4, v4

    .line 47
    :goto_0
    if-eqz v1, :cond_1

    .line 48
    .line 49
    iget-object v5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 50
    .line 51
    iget v5, v5, Lgf/f;->a:I

    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    if-ne v5, v6, :cond_1

    .line 55
    .line 56
    iget-object v1, v1, Lcom/google/android/material/carousel/c;->a:Lcom/google/android/material/carousel/b;

    .line 57
    .line 58
    iget v1, v1, Lcom/google/android/material/carousel/b;->a:F

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 62
    .line 63
    int-to-float v1, v1

    .line 64
    :goto_1
    iget v5, p0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 65
    .line 66
    iget v6, p0, Landroidx/recyclerview/widget/RecyclerView$n;->x:I

    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingRight()I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    add-int/2addr v8, v7

    .line 77
    iget v7, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 78
    .line 79
    add-int/2addr v8, v7

    .line 80
    iget v7, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 81
    .line 82
    add-int/2addr v8, v7

    .line 83
    add-int/2addr v8, v2

    .line 84
    float-to-int v2, v4

    .line 85
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    invoke-static {v4, v5, v6, v8, v2}, Landroidx/recyclerview/widget/RecyclerView$n;->K(ZIIII)I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    iget v4, p0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 94
    .line 95
    iget v5, p0, Landroidx/recyclerview/widget/RecyclerView$n;->y:I

    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingTop()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingBottom()I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    add-int/2addr v7, v6

    .line 106
    iget v6, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 107
    .line 108
    add-int/2addr v7, v6

    .line 109
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 110
    .line 111
    add-int/2addr v7, v0

    .line 112
    add-int/2addr v7, v3

    .line 113
    float-to-int v0, v1

    .line 114
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->s()Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    invoke-static {p0, v4, v5, v7, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->K(ZIIII)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    invoke-virtual {p1, v2, p0}, Landroid/view/View;->measure(II)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 127
    .line 128
    const-string p1, "All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup."

    .line 129
    .line 130
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p0
.end method

.method public final c1(Landroid/view/View;)F
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, v0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->N(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/Rect;->centerX()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    :goto_0
    int-to-float p0, p0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/Rect;->centerY()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    goto :goto_0
.end method

.method public final d1(I)Lcom/google/android/material/carousel/b;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Z:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {p1, v2, v1}, LBd/c;->f(III)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/google/android/material/carousel/b;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_0
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/google/android/material/carousel/c;->a:Lcom/google/android/material/carousel/b;

    .line 36
    .line 37
    return-object p0
.end method

.method public final e1(ILcom/google/android/material/carousel/b;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x40000000    # 2.0f

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->b1()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    int-to-float p0, p0

    .line 14
    invoke-virtual {p2}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v0, v0, Lcom/google/android/material/carousel/b$b;->a:F

    .line 19
    .line 20
    sub-float/2addr p0, v0

    .line 21
    int-to-float p1, p1

    .line 22
    iget p2, p2, Lcom/google/android/material/carousel/b;->a:F

    .line 23
    .line 24
    mul-float/2addr p1, p2

    .line 25
    sub-float/2addr p0, p1

    .line 26
    div-float/2addr p2, v1

    .line 27
    sub-float/2addr p0, p2

    .line 28
    float-to-int p0, p0

    .line 29
    return p0

    .line 30
    :cond_0
    int-to-float p0, p1

    .line 31
    iget p1, p2, Lcom/google/android/material/carousel/b;->a:F

    .line 32
    .line 33
    mul-float/2addr p0, p1

    .line 34
    invoke-virtual {p2}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget p1, p1, Lcom/google/android/material/carousel/b$b;->a:F

    .line 39
    .line 40
    sub-float/2addr p0, p1

    .line 41
    iget p1, p2, Lcom/google/android/material/carousel/b;->a:F

    .line 42
    .line 43
    div-float/2addr p1, v1

    .line 44
    add-float/2addr p1, p0

    .line 45
    float-to-int p0, p1

    .line 46
    return p0
.end method

.method public final f1(ILcom/google/android/material/carousel/b;)I
    .locals 6

    .line 1
    iget v0, p2, Lcom/google/android/material/carousel/b;->d:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget-object v1, p2, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 6
    .line 7
    iget v2, p2, Lcom/google/android/material/carousel/b;->c:I

    .line 8
    .line 9
    invoke-interface {v1, v2, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7fffffff

    .line 18
    .line 19
    .line 20
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/google/android/material/carousel/b$b;

    .line 31
    .line 32
    int-to-float v3, p1

    .line 33
    iget v4, p2, Lcom/google/android/material/carousel/b;->a:F

    .line 34
    .line 35
    mul-float/2addr v3, v4

    .line 36
    const/high16 v5, 0x40000000    # 2.0f

    .line 37
    .line 38
    div-float/2addr v4, v5

    .line 39
    add-float/2addr v4, v3

    .line 40
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->b1()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    int-to-float v3, v3

    .line 51
    iget v2, v2, Lcom/google/android/material/carousel/b$b;->a:F

    .line 52
    .line 53
    sub-float/2addr v3, v2

    .line 54
    sub-float/2addr v3, v4

    .line 55
    float-to-int v2, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    iget v2, v2, Lcom/google/android/material/carousel/b$b;->a:F

    .line 58
    .line 59
    sub-float/2addr v4, v2

    .line 60
    float-to-int v2, v4

    .line 61
    :goto_1
    iget v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 62
    .line 63
    sub-int/2addr v2, v3

    .line 64
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-le v3, v4, :cond_0

    .line 73
    .line 74
    move v1, v2

    .line 75
    goto :goto_0

    .line 76
    :cond_2
    return v1
.end method

.method public final g0(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget v2, v0, Lgf/g;->a:F

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    cmpl-float v4, v2, v3

    .line 11
    .line 12
    if-lez v4, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const v4, 0x7f070291

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    :goto_0
    iput v2, v0, Lgf/g;->a:F

    .line 27
    .line 28
    iget v2, v0, Lgf/g;->b:F

    .line 29
    .line 30
    cmpl-float v3, v2, v3

    .line 31
    .line 32
    if-lez v3, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const v2, 0x7f070290

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    :goto_1
    iput v2, v0, Lgf/g;->b:F

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->n1()V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->b0:Landroid/view/View$OnLayoutChangeListener;

    .line 52
    .line 53
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final h0(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$u;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->b0:Landroid/view/View$OnLayoutChangeListener;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h1()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 2
    .line 3
    iget p0, p0, Lgf/f;->a:I

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final i0(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    if-nez p4, :cond_0

    .line 6
    .line 7
    goto/16 :goto_4

    .line 8
    .line 9
    :cond_0
    iget-object p4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 10
    .line 11
    iget p4, p4, Lgf/f;->a:I

    .line 12
    .line 13
    const/high16 v0, -0x80000000

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq p2, v2, :cond_5

    .line 18
    .line 19
    const/4 v3, 0x2

    .line 20
    if-eq p2, v3, :cond_3

    .line 21
    .line 22
    const/16 v3, 0x11

    .line 23
    .line 24
    if-eq p2, v3, :cond_7

    .line 25
    .line 26
    const/16 v3, 0x21

    .line 27
    .line 28
    if-eq p2, v3, :cond_6

    .line 29
    .line 30
    const/16 v3, 0x42

    .line 31
    .line 32
    if-eq p2, v3, :cond_4

    .line 33
    .line 34
    const/16 v3, 0x82

    .line 35
    .line 36
    if-eq p2, v3, :cond_2

    .line 37
    .line 38
    :cond_1
    move p2, v0

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    if-ne p4, v2, :cond_1

    .line 41
    .line 42
    :cond_3
    :goto_0
    move p2, v2

    .line 43
    goto :goto_2

    .line 44
    :cond_4
    if-nez p4, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_3

    .line 51
    .line 52
    :cond_5
    :goto_1
    move p2, v1

    .line 53
    goto :goto_2

    .line 54
    :cond_6
    if-ne p4, v2, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_7
    if-nez p4, :cond_1

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_5

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :goto_2
    if-ne p2, v0, :cond_8

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_8
    const/4 p4, 0x0

    .line 70
    if-ne p2, v1, :cond_d

    .line 71
    .line 72
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_9

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_9
    invoke-virtual {p0, p4}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    sub-int/2addr p1, v2

    .line 88
    if-ltz p1, :cond_b

    .line 89
    .line 90
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    if-lt p1, p2, :cond_a

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_a
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Z0(I)F

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    invoke-virtual {p0, p3, p2, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->l1(Landroidx/recyclerview/widget/RecyclerView$u;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$a;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iget-object p2, p1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->a:Landroid/view/View;

    .line 106
    .line 107
    invoke-virtual {p0, p2, p4, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->U0(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$a;)V

    .line 108
    .line 109
    .line 110
    :cond_b
    :goto_3
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_c

    .line 115
    .line 116
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    add-int/lit8 p4, p1, -0x1

    .line 121
    .line 122
    :cond_c
    invoke-virtual {p0, p4}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 127
    :cond_d
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    sub-int/2addr p2, v2

    .line 136
    if-ne p1, p2, :cond_e

    .line 137
    .line 138
    :goto_4
    const/4 p0, 0x0

    .line 139
    return-object p0

    .line 140
    :cond_e
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    sub-int/2addr p1, v2

    .line 145
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    add-int/2addr p1, v2

    .line 154
    if-ltz p1, :cond_10

    .line 155
    .line 156
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    if-lt p1, p2, :cond_f

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_f
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Z0(I)F

    .line 164
    .line 165
    .line 166
    move-result p2

    .line 167
    invoke-virtual {p0, p3, p2, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->l1(Landroidx/recyclerview/widget/RecyclerView$u;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$a;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    iget-object p2, p1, Lcom/google/android/material/carousel/CarouselLayoutManager$a;->a:Landroid/view/View;

    .line 172
    .line 173
    invoke-virtual {p0, p2, v1, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->U0(Landroid/view/View;ILcom/google/android/material/carousel/CarouselLayoutManager$a;)V

    .line 174
    .line 175
    .line 176
    :cond_10
    :goto_5
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-eqz p1, :cond_11

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    add-int/lit8 p4, p1, -0x1

    .line 188
    .line 189
    :goto_6
    invoke-virtual {p0, p4}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    return-object p0
.end method

.method public final i1()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->U()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 v0, 0x1

    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final j0(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->j0(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final j1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z
    .locals 3

    .line 1
    iget-object v0, p2, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Lcom/google/android/material/carousel/b$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/material/carousel/b$b;->d:F

    .line 4
    .line 5
    iget-object p2, p2, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Lcom/google/android/material/carousel/b$b;

    .line 6
    .line 7
    iget v2, p2, Lcom/google/android/material/carousel/b$b;->d:F

    .line 8
    .line 9
    iget v0, v0, Lcom/google/android/material/carousel/b$b;->b:F

    .line 10
    .line 11
    iget p2, p2, Lcom/google/android/material/carousel/b$b;->b:F

    .line 12
    .line 13
    invoke-static {v1, v2, v0, p2, p1}, LXe/b;->b(FFFFF)F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/high16 v0, 0x40000000    # 2.0f

    .line 18
    .line 19
    div-float/2addr p2, v0

    .line 20
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    add-float/2addr p1, p2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sub-float/2addr p1, p2

    .line 29
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    cmpg-float p0, p1, p0

    .line 37
    .line 38
    if-gez p0, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->b1()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    int-to-float p0, p0

    .line 46
    cmpl-float p0, p1, p0

    .line 47
    .line 48
    if-lez p0, :cond_2

    .line 49
    .line 50
    :goto_1
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_2
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final k1(FLcom/google/android/material/carousel/CarouselLayoutManager$c;)Z
    .locals 3

    .line 1
    iget-object v0, p2, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Lcom/google/android/material/carousel/b$b;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/material/carousel/b$b;->d:F

    .line 4
    .line 5
    iget-object p2, p2, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Lcom/google/android/material/carousel/b$b;

    .line 6
    .line 7
    iget v2, p2, Lcom/google/android/material/carousel/b$b;->d:F

    .line 8
    .line 9
    iget v0, v0, Lcom/google/android/material/carousel/b$b;->b:F

    .line 10
    .line 11
    iget p2, p2, Lcom/google/android/material/carousel/b$b;->b:F

    .line 12
    .line 13
    invoke-static {v1, v2, v0, p2, p1}, LXe/b;->b(FFFFF)F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/high16 v0, 0x40000000    # 2.0f

    .line 18
    .line 19
    div-float/2addr p2, v0

    .line 20
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->V0(FF)F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->b1()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    int-to-float p0, p0

    .line 35
    cmpl-float p0, p1, p0

    .line 36
    .line 37
    if-lez p0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    cmpg-float p0, p1, p0

    .line 42
    .line 43
    if-gez p0, :cond_1

    .line 44
    .line 45
    :goto_0
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_1
    const/4 p0, 0x0

    .line 48
    return p0
.end method

.method public final l1(Landroidx/recyclerview/widget/RecyclerView$u;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$a;
    .locals 1

    .line 1
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/RecyclerView$u;->e(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->c0(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 9
    .line 10
    iget p3, p3, Lcom/google/android/material/carousel/b;->a:F

    .line 11
    .line 12
    const/high16 v0, 0x40000000    # 2.0f

    .line 13
    .line 14
    div-float/2addr p3, v0

    .line 15
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->V0(FF)F

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iget-object p3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 20
    .line 21
    iget-object p3, p3, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-static {p3, p2, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->g1(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y0(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$c;)F

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    new-instance v0, Lcom/google/android/material/carousel/CarouselLayoutManager$a;

    .line 33
    .line 34
    invoke-direct {v0, p1, p2, p0, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager$a;-><init>(Landroid/view/View;FFLcom/google/android/material/carousel/CarouselLayoutManager$c;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public final m1(Landroidx/recyclerview/widget/RecyclerView$u;)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView$u;->e(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v0, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->c0(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iget-object v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 19
    .line 20
    int-to-float v4, v4

    .line 21
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 28
    .line 29
    int-to-float v4, v4

    .line 30
    :cond_0
    move v5, v4

    .line 31
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 36
    .line 37
    iget v6, v4, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 38
    .line 39
    iget v7, v4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 40
    .line 41
    add-int/2addr v6, v7

    .line 42
    int-to-float v6, v6

    .line 43
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    int-to-float v7, v7

    .line 48
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-eqz v8, :cond_1

    .line 53
    .line 54
    iget v6, v4, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 55
    .line 56
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 57
    .line 58
    add-int/2addr v6, v4

    .line 59
    int-to-float v6, v6

    .line 60
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    int-to-float v7, v4

    .line 65
    :cond_1
    move v4, v6

    .line 66
    iget v6, v3, Lgf/g;->a:F

    .line 67
    .line 68
    add-float/2addr v6, v4

    .line 69
    iget v8, v3, Lgf/g;->b:F

    .line 70
    .line 71
    add-float/2addr v8, v4

    .line 72
    invoke-static {v8, v6}, Ljava/lang/Math;->max(FF)F

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    add-float v9, v7, v4

    .line 77
    .line 78
    invoke-static {v9, v5}, Ljava/lang/Math;->min(FF)F

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    const/high16 v9, 0x40400000    # 3.0f

    .line 83
    .line 84
    div-float/2addr v7, v9

    .line 85
    add-float/2addr v7, v4

    .line 86
    add-float v9, v6, v4

    .line 87
    .line 88
    add-float v10, v8, v4

    .line 89
    .line 90
    invoke-static {v7, v9, v10}, LBd/c;->e(FFF)F

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    add-float v9, v12, v7

    .line 95
    .line 96
    const/high16 v14, 0x40000000    # 2.0f

    .line 97
    .line 98
    div-float v10, v9, v14

    .line 99
    .line 100
    sget-object v9, Lgf/i;->d:[I

    .line 101
    .line 102
    mul-float v11, v6, v14

    .line 103
    .line 104
    cmpg-float v11, v5, v11

    .line 105
    .line 106
    const/4 v15, 0x1

    .line 107
    if-gez v11, :cond_2

    .line 108
    .line 109
    new-array v9, v15, [I

    .line 110
    .line 111
    aput v1, v9, v1

    .line 112
    .line 113
    :cond_2
    sget-object v11, Lgf/i;->e:[I

    .line 114
    .line 115
    iget v13, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->e0:I

    .line 116
    .line 117
    if-ne v13, v15, :cond_5

    .line 118
    .line 119
    array-length v13, v9

    .line 120
    move/from16 p1, v14

    .line 121
    .line 122
    new-array v14, v13, [I

    .line 123
    .line 124
    move/from16 v16, v15

    .line 125
    .line 126
    :goto_0
    const/4 v15, 0x2

    .line 127
    if-ge v1, v13, :cond_3

    .line 128
    .line 129
    aget v17, v9, v1

    .line 130
    .line 131
    mul-int/lit8 v17, v17, 0x2

    .line 132
    .line 133
    aput v17, v14, v1

    .line 134
    .line 135
    add-int/lit8 v1, v1, 0x1

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_3
    new-array v1, v15, [I

    .line 139
    .line 140
    const/4 v9, 0x0

    .line 141
    :goto_1
    if-ge v9, v15, :cond_4

    .line 142
    .line 143
    aget v13, v11, v9

    .line 144
    .line 145
    mul-int/2addr v13, v15

    .line 146
    aput v13, v1, v9

    .line 147
    .line 148
    add-int/lit8 v9, v9, 0x1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_4
    move-object v11, v1

    .line 152
    move-object v9, v14

    .line 153
    goto :goto_2

    .line 154
    :cond_5
    move/from16 p1, v14

    .line 155
    .line 156
    move/from16 v16, v15

    .line 157
    .line 158
    :goto_2
    array-length v1, v11

    .line 159
    const/4 v14, 0x0

    .line 160
    const/high16 v15, -0x80000000

    .line 161
    .line 162
    :goto_3
    if-ge v14, v1, :cond_7

    .line 163
    .line 164
    aget v13, v11, v14

    .line 165
    .line 166
    if-le v13, v15, :cond_6

    .line 167
    .line 168
    move v15, v13

    .line 169
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_7
    int-to-float v1, v15

    .line 173
    mul-float/2addr v1, v10

    .line 174
    sub-float v1, v5, v1

    .line 175
    .line 176
    array-length v13, v9

    .line 177
    const/high16 v14, -0x80000000

    .line 178
    .line 179
    const/4 v15, 0x0

    .line 180
    :goto_4
    if-ge v15, v13, :cond_9

    .line 181
    .line 182
    move/from16 v17, v1

    .line 183
    .line 184
    aget v1, v9, v15

    .line 185
    .line 186
    if-le v1, v14, :cond_8

    .line 187
    .line 188
    move v14, v1

    .line 189
    :cond_8
    add-int/lit8 v15, v15, 0x1

    .line 190
    .line 191
    move/from16 v1, v17

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_9
    move/from16 v17, v1

    .line 195
    .line 196
    int-to-float v1, v14

    .line 197
    mul-float/2addr v1, v8

    .line 198
    sub-float v1, v17, v1

    .line 199
    .line 200
    div-float/2addr v1, v12

    .line 201
    float-to-double v13, v1

    .line 202
    invoke-static {v13, v14}, Ljava/lang/Math;->floor(D)D

    .line 203
    .line 204
    .line 205
    move-result-wide v13

    .line 206
    move-object v15, v2

    .line 207
    const-wide/high16 v1, 0x3ff0000000000000L    # 1.0

    .line 208
    .line 209
    invoke-static {v1, v2, v13, v14}, Ljava/lang/Math;->max(DD)D

    .line 210
    .line 211
    .line 212
    move-result-wide v1

    .line 213
    double-to-int v1, v1

    .line 214
    div-float v2, v5, v12

    .line 215
    .line 216
    float-to-double v13, v2

    .line 217
    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    .line 218
    .line 219
    .line 220
    move-result-wide v13

    .line 221
    double-to-int v2, v13

    .line 222
    sub-int v1, v2, v1

    .line 223
    .line 224
    add-int/lit8 v1, v1, 0x1

    .line 225
    .line 226
    new-array v13, v1, [I

    .line 227
    .line 228
    const/4 v14, 0x0

    .line 229
    :goto_5
    if-ge v14, v1, :cond_a

    .line 230
    .line 231
    sub-int v17, v2, v14

    .line 232
    .line 233
    aput v17, v13, v14

    .line 234
    .line 235
    add-int/lit8 v14, v14, 0x1

    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_a
    move/from16 v29, v7

    .line 239
    .line 240
    move v7, v6

    .line 241
    move/from16 v6, v29

    .line 242
    .line 243
    invoke-static/range {v5 .. v13}, Lgf/a;->a(FFFF[IF[IF[I)Lgf/a;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    iget v2, v1, Lgf/a;->c:I

    .line 248
    .line 249
    iget v9, v1, Lgf/a;->d:I

    .line 250
    .line 251
    add-int/2addr v2, v9

    .line 252
    iget v9, v1, Lgf/a;->g:I

    .line 253
    .line 254
    add-int/2addr v2, v9

    .line 255
    iput v2, v3, Lgf/i;->c:I

    .line 256
    .line 257
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    iget v3, v1, Lgf/a;->c:I

    .line 262
    .line 263
    iget v11, v1, Lgf/a;->d:I

    .line 264
    .line 265
    add-int v13, v3, v11

    .line 266
    .line 267
    add-int/2addr v13, v9

    .line 268
    sub-int/2addr v13, v2

    .line 269
    if-lez v13, :cond_c

    .line 270
    .line 271
    if-gtz v3, :cond_b

    .line 272
    .line 273
    move/from16 v2, v16

    .line 274
    .line 275
    if-le v11, v2, :cond_c

    .line 276
    .line 277
    :cond_b
    const/4 v2, 0x1

    .line 278
    goto :goto_6

    .line 279
    :cond_c
    const/4 v2, 0x0

    .line 280
    :goto_6
    if-lez v13, :cond_f

    .line 281
    .line 282
    iget v3, v1, Lgf/a;->c:I

    .line 283
    .line 284
    if-lez v3, :cond_d

    .line 285
    .line 286
    add-int/lit8 v3, v3, -0x1

    .line 287
    .line 288
    iput v3, v1, Lgf/a;->c:I

    .line 289
    .line 290
    goto :goto_7

    .line 291
    :cond_d
    iget v3, v1, Lgf/a;->d:I

    .line 292
    .line 293
    const/4 v11, 0x1

    .line 294
    if-le v3, v11, :cond_e

    .line 295
    .line 296
    add-int/lit8 v3, v3, -0x1

    .line 297
    .line 298
    iput v3, v1, Lgf/a;->d:I

    .line 299
    .line 300
    :cond_e
    :goto_7
    add-int/lit8 v13, v13, -0x1

    .line 301
    .line 302
    goto :goto_6

    .line 303
    :cond_f
    if-eqz v2, :cond_10

    .line 304
    .line 305
    iget v2, v1, Lgf/a;->c:I

    .line 306
    .line 307
    filled-new-array {v2}, [I

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    iget v1, v1, Lgf/a;->d:I

    .line 312
    .line 313
    filled-new-array {v1}, [I

    .line 314
    .line 315
    .line 316
    move-result-object v11

    .line 317
    filled-new-array {v9}, [I

    .line 318
    .line 319
    .line 320
    move-result-object v13

    .line 321
    move-object v9, v2

    .line 322
    invoke-static/range {v5 .. v13}, Lgf/a;->a(FFFF[IF[IF[I)Lgf/a;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    :cond_10
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    iget v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->e0:I

    .line 331
    .line 332
    const v6, 0x7f07028e

    .line 333
    .line 334
    .line 335
    const/4 v7, 0x0

    .line 336
    const/4 v11, 0x1

    .line 337
    if-ne v3, v11, :cond_15

    .line 338
    .line 339
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    add-float/2addr v2, v4

    .line 348
    iget v3, v1, Lgf/a;->f:F

    .line 349
    .line 350
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 351
    .line 352
    .line 353
    move-result v11

    .line 354
    div-float v2, v11, p1

    .line 355
    .line 356
    sub-float v9, v7, v2

    .line 357
    .line 358
    iget v3, v1, Lgf/a;->b:F

    .line 359
    .line 360
    iget v6, v1, Lgf/a;->c:I

    .line 361
    .line 362
    invoke-static {v7, v3, v6}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 363
    .line 364
    .line 365
    move-result v3

    .line 366
    iget v6, v1, Lgf/a;->b:F

    .line 367
    .line 368
    iget v8, v1, Lgf/a;->c:I

    .line 369
    .line 370
    int-to-float v8, v8

    .line 371
    div-float v8, v8, p1

    .line 372
    .line 373
    float-to-double v12, v8

    .line 374
    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    .line 375
    .line 376
    .line 377
    move-result-wide v12

    .line 378
    double-to-int v8, v12

    .line 379
    invoke-static {v3, v6, v8}, Lcom/google/android/material/carousel/a;->a(FFI)F

    .line 380
    .line 381
    .line 382
    move-result v6

    .line 383
    iget v8, v1, Lgf/a;->b:F

    .line 384
    .line 385
    iget v10, v1, Lgf/a;->c:I

    .line 386
    .line 387
    invoke-static {v10, v7, v6, v8}, Lcom/google/android/material/carousel/a;->c(IFFF)F

    .line 388
    .line 389
    .line 390
    move-result v6

    .line 391
    iget v8, v1, Lgf/a;->e:F

    .line 392
    .line 393
    iget v10, v1, Lgf/a;->d:I

    .line 394
    .line 395
    invoke-static {v6, v8, v10}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 396
    .line 397
    .line 398
    move-result v14

    .line 399
    iget v8, v1, Lgf/a;->e:F

    .line 400
    .line 401
    iget v10, v1, Lgf/a;->d:I

    .line 402
    .line 403
    int-to-float v10, v10

    .line 404
    div-float v10, v10, p1

    .line 405
    .line 406
    float-to-double v12, v10

    .line 407
    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    .line 408
    .line 409
    .line 410
    move-result-wide v12

    .line 411
    double-to-int v10, v12

    .line 412
    invoke-static {v14, v8, v10}, Lcom/google/android/material/carousel/a;->a(FFI)F

    .line 413
    .line 414
    .line 415
    move-result v8

    .line 416
    iget v10, v1, Lgf/a;->e:F

    .line 417
    .line 418
    iget v12, v1, Lgf/a;->d:I

    .line 419
    .line 420
    invoke-static {v12, v6, v8, v10}, Lcom/google/android/material/carousel/a;->c(IFFF)F

    .line 421
    .line 422
    .line 423
    move-result v6

    .line 424
    iget v8, v1, Lgf/a;->f:F

    .line 425
    .line 426
    iget v10, v1, Lgf/a;->g:I

    .line 427
    .line 428
    invoke-static {v6, v8, v10}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 429
    .line 430
    .line 431
    move-result v15

    .line 432
    iget v8, v1, Lgf/a;->f:F

    .line 433
    .line 434
    invoke-static {v15, v8, v10}, Lcom/google/android/material/carousel/a;->a(FFI)F

    .line 435
    .line 436
    .line 437
    move-result v8

    .line 438
    iget v12, v1, Lgf/a;->f:F

    .line 439
    .line 440
    invoke-static {v10, v6, v8, v12}, Lcom/google/android/material/carousel/a;->c(IFFF)F

    .line 441
    .line 442
    .line 443
    move-result v6

    .line 444
    iget v8, v1, Lgf/a;->e:F

    .line 445
    .line 446
    iget v10, v1, Lgf/a;->d:I

    .line 447
    .line 448
    invoke-static {v6, v8, v10}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 449
    .line 450
    .line 451
    move-result v8

    .line 452
    iget v10, v1, Lgf/a;->e:F

    .line 453
    .line 454
    iget v12, v1, Lgf/a;->d:I

    .line 455
    .line 456
    int-to-float v12, v12

    .line 457
    div-float v12, v12, p1

    .line 458
    .line 459
    float-to-double v12, v12

    .line 460
    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    .line 461
    .line 462
    .line 463
    move-result-wide v12

    .line 464
    double-to-int v12, v12

    .line 465
    invoke-static {v8, v10, v12}, Lcom/google/android/material/carousel/a;->a(FFI)F

    .line 466
    .line 467
    .line 468
    move-result v10

    .line 469
    iget v12, v1, Lgf/a;->e:F

    .line 470
    .line 471
    iget v13, v1, Lgf/a;->d:I

    .line 472
    .line 473
    invoke-static {v13, v6, v10, v12}, Lcom/google/android/material/carousel/a;->c(IFFF)F

    .line 474
    .line 475
    .line 476
    move-result v6

    .line 477
    iget v10, v1, Lgf/a;->b:F

    .line 478
    .line 479
    iget v12, v1, Lgf/a;->c:I

    .line 480
    .line 481
    invoke-static {v6, v10, v12}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 482
    .line 483
    .line 484
    move-result v6

    .line 485
    add-float/2addr v2, v5

    .line 486
    iget v10, v1, Lgf/a;->f:F

    .line 487
    .line 488
    invoke-static {v11, v10, v4}, Lgf/g;->a(FFF)F

    .line 489
    .line 490
    .line 491
    move-result v10

    .line 492
    iget v12, v1, Lgf/a;->b:F

    .line 493
    .line 494
    iget v13, v1, Lgf/a;->f:F

    .line 495
    .line 496
    invoke-static {v12, v13, v4}, Lgf/g;->a(FFF)F

    .line 497
    .line 498
    .line 499
    move-result v19

    .line 500
    iget v12, v1, Lgf/a;->e:F

    .line 501
    .line 502
    iget v13, v1, Lgf/a;->f:F

    .line 503
    .line 504
    invoke-static {v12, v13, v4}, Lgf/g;->a(FFF)F

    .line 505
    .line 506
    .line 507
    move-result v4

    .line 508
    move/from16 v18, v8

    .line 509
    .line 510
    new-instance v8, Lcom/google/android/material/carousel/b$a;

    .line 511
    .line 512
    iget v12, v1, Lgf/a;->f:F

    .line 513
    .line 514
    invoke-direct {v8, v12, v5}, Lcom/google/android/material/carousel/b$a;-><init>(FF)V

    .line 515
    .line 516
    .line 517
    const/4 v12, 0x0

    .line 518
    const/4 v13, 0x1

    .line 519
    move/from16 v5, v18

    .line 520
    .line 521
    invoke-virtual/range {v8 .. v13}, Lcom/google/android/material/carousel/b$a;->a(FFFZZ)V

    .line 522
    .line 523
    .line 524
    move-object/from16 v17, v8

    .line 525
    .line 526
    iget v8, v1, Lgf/a;->c:I

    .line 527
    .line 528
    if-lez v8, :cond_11

    .line 529
    .line 530
    iget v9, v1, Lgf/a;->b:F

    .line 531
    .line 532
    int-to-float v8, v8

    .line 533
    div-float v8, v8, p1

    .line 534
    .line 535
    float-to-double v12, v8

    .line 536
    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    .line 537
    .line 538
    .line 539
    move-result-wide v12

    .line 540
    double-to-int v8, v12

    .line 541
    const/16 v22, 0x0

    .line 542
    .line 543
    move/from16 v18, v3

    .line 544
    .line 545
    move/from16 v21, v8

    .line 546
    .line 547
    move/from16 v20, v9

    .line 548
    .line 549
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->c(FFFIZ)V

    .line 550
    .line 551
    .line 552
    :cond_11
    move/from16 v3, v19

    .line 553
    .line 554
    iget v8, v1, Lgf/a;->d:I

    .line 555
    .line 556
    if-lez v8, :cond_12

    .line 557
    .line 558
    iget v9, v1, Lgf/a;->e:F

    .line 559
    .line 560
    int-to-float v8, v8

    .line 561
    div-float v8, v8, p1

    .line 562
    .line 563
    float-to-double v12, v8

    .line 564
    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    .line 565
    .line 566
    .line 567
    move-result-wide v12

    .line 568
    double-to-int v8, v12

    .line 569
    const/16 v22, 0x0

    .line 570
    .line 571
    move/from16 v19, v4

    .line 572
    .line 573
    move/from16 v21, v8

    .line 574
    .line 575
    move/from16 v20, v9

    .line 576
    .line 577
    move/from16 v18, v14

    .line 578
    .line 579
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->c(FFFIZ)V

    .line 580
    .line 581
    .line 582
    :cond_12
    iget v8, v1, Lgf/a;->f:F

    .line 583
    .line 584
    const/16 v22, 0x1

    .line 585
    .line 586
    const/16 v19, 0x0

    .line 587
    .line 588
    iget v9, v1, Lgf/a;->g:I

    .line 589
    .line 590
    move/from16 v20, v8

    .line 591
    .line 592
    move/from16 v21, v9

    .line 593
    .line 594
    move/from16 v18, v15

    .line 595
    .line 596
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->c(FFFIZ)V

    .line 597
    .line 598
    .line 599
    iget v8, v1, Lgf/a;->d:I

    .line 600
    .line 601
    if-lez v8, :cond_13

    .line 602
    .line 603
    iget v9, v1, Lgf/a;->e:F

    .line 604
    .line 605
    int-to-float v8, v8

    .line 606
    div-float v8, v8, p1

    .line 607
    .line 608
    float-to-double v12, v8

    .line 609
    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    .line 610
    .line 611
    .line 612
    move-result-wide v12

    .line 613
    double-to-int v8, v12

    .line 614
    const/16 v22, 0x0

    .line 615
    .line 616
    move/from16 v19, v4

    .line 617
    .line 618
    move/from16 v18, v5

    .line 619
    .line 620
    move/from16 v21, v8

    .line 621
    .line 622
    move/from16 v20, v9

    .line 623
    .line 624
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->c(FFFIZ)V

    .line 625
    .line 626
    .line 627
    :cond_13
    iget v4, v1, Lgf/a;->c:I

    .line 628
    .line 629
    if-lez v4, :cond_14

    .line 630
    .line 631
    iget v1, v1, Lgf/a;->b:F

    .line 632
    .line 633
    int-to-float v4, v4

    .line 634
    div-float v4, v4, p1

    .line 635
    .line 636
    float-to-double v4, v4

    .line 637
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 638
    .line 639
    .line 640
    move-result-wide v4

    .line 641
    double-to-int v4, v4

    .line 642
    const/16 v22, 0x0

    .line 643
    .line 644
    move/from16 v20, v1

    .line 645
    .line 646
    move/from16 v19, v3

    .line 647
    .line 648
    move/from16 v21, v4

    .line 649
    .line 650
    move/from16 v18, v6

    .line 651
    .line 652
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->c(FFFIZ)V

    .line 653
    .line 654
    .line 655
    :cond_14
    const/4 v12, 0x0

    .line 656
    const/4 v13, 0x1

    .line 657
    move v9, v2

    .line 658
    move-object/from16 v8, v17

    .line 659
    .line 660
    invoke-virtual/range {v8 .. v13}, Lcom/google/android/material/carousel/b$a;->a(FFFZZ)V

    .line 661
    .line 662
    .line 663
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/material/carousel/b$a;->d()Lcom/google/android/material/carousel/b;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    goto/16 :goto_8

    .line 668
    .line 669
    :cond_15
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 670
    .line 671
    .line 672
    move-result-object v2

    .line 673
    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 674
    .line 675
    .line 676
    move-result v2

    .line 677
    add-float/2addr v2, v4

    .line 678
    iget v3, v1, Lgf/a;->f:F

    .line 679
    .line 680
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 681
    .line 682
    .line 683
    move-result v11

    .line 684
    div-float v2, v11, p1

    .line 685
    .line 686
    sub-float v9, v7, v2

    .line 687
    .line 688
    iget v3, v1, Lgf/a;->f:F

    .line 689
    .line 690
    iget v6, v1, Lgf/a;->g:I

    .line 691
    .line 692
    invoke-static {v7, v3, v6}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 693
    .line 694
    .line 695
    move-result v3

    .line 696
    iget v8, v1, Lgf/a;->f:F

    .line 697
    .line 698
    invoke-static {v3, v8, v6}, Lcom/google/android/material/carousel/a;->a(FFI)F

    .line 699
    .line 700
    .line 701
    move-result v8

    .line 702
    iget v10, v1, Lgf/a;->f:F

    .line 703
    .line 704
    invoke-static {v6, v7, v8, v10}, Lcom/google/android/material/carousel/a;->c(IFFF)F

    .line 705
    .line 706
    .line 707
    move-result v6

    .line 708
    iget v8, v1, Lgf/a;->e:F

    .line 709
    .line 710
    iget v10, v1, Lgf/a;->d:I

    .line 711
    .line 712
    invoke-static {v6, v8, v10}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 713
    .line 714
    .line 715
    move-result v14

    .line 716
    iget v8, v1, Lgf/a;->e:F

    .line 717
    .line 718
    iget v10, v1, Lgf/a;->d:I

    .line 719
    .line 720
    invoke-static {v10, v6, v14, v8}, Lcom/google/android/material/carousel/a;->c(IFFF)F

    .line 721
    .line 722
    .line 723
    move-result v6

    .line 724
    iget v8, v1, Lgf/a;->b:F

    .line 725
    .line 726
    iget v10, v1, Lgf/a;->c:I

    .line 727
    .line 728
    invoke-static {v6, v8, v10}, Lcom/google/android/material/carousel/a;->b(FFI)F

    .line 729
    .line 730
    .line 731
    move-result v6

    .line 732
    add-float/2addr v2, v5

    .line 733
    iget v8, v1, Lgf/a;->f:F

    .line 734
    .line 735
    invoke-static {v11, v8, v4}, Lgf/g;->a(FFF)F

    .line 736
    .line 737
    .line 738
    move-result v10

    .line 739
    iget v8, v1, Lgf/a;->b:F

    .line 740
    .line 741
    iget v12, v1, Lgf/a;->f:F

    .line 742
    .line 743
    invoke-static {v8, v12, v4}, Lgf/g;->a(FFF)F

    .line 744
    .line 745
    .line 746
    move-result v15

    .line 747
    iget v8, v1, Lgf/a;->e:F

    .line 748
    .line 749
    iget v12, v1, Lgf/a;->f:F

    .line 750
    .line 751
    invoke-static {v8, v12, v4}, Lgf/g;->a(FFF)F

    .line 752
    .line 753
    .line 754
    move-result v4

    .line 755
    new-instance v8, Lcom/google/android/material/carousel/b$a;

    .line 756
    .line 757
    iget v12, v1, Lgf/a;->f:F

    .line 758
    .line 759
    invoke-direct {v8, v12, v5}, Lcom/google/android/material/carousel/b$a;-><init>(FF)V

    .line 760
    .line 761
    .line 762
    const/4 v12, 0x0

    .line 763
    const/4 v13, 0x1

    .line 764
    invoke-virtual/range {v8 .. v13}, Lcom/google/android/material/carousel/b$a;->a(FFFZZ)V

    .line 765
    .line 766
    .line 767
    move-object/from16 v17, v8

    .line 768
    .line 769
    iget v5, v1, Lgf/a;->f:F

    .line 770
    .line 771
    const/16 v22, 0x1

    .line 772
    .line 773
    const/16 v19, 0x0

    .line 774
    .line 775
    iget v8, v1, Lgf/a;->g:I

    .line 776
    .line 777
    move/from16 v18, v3

    .line 778
    .line 779
    move/from16 v20, v5

    .line 780
    .line 781
    move/from16 v21, v8

    .line 782
    .line 783
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->c(FFFIZ)V

    .line 784
    .line 785
    .line 786
    iget v3, v1, Lgf/a;->d:I

    .line 787
    .line 788
    if-lez v3, :cond_16

    .line 789
    .line 790
    iget v3, v1, Lgf/a;->e:F

    .line 791
    .line 792
    const/16 v22, 0x0

    .line 793
    .line 794
    const/16 v21, 0x0

    .line 795
    .line 796
    move/from16 v20, v3

    .line 797
    .line 798
    move/from16 v19, v4

    .line 799
    .line 800
    move/from16 v18, v14

    .line 801
    .line 802
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->a(FFFZZ)V

    .line 803
    .line 804
    .line 805
    :cond_16
    iget v3, v1, Lgf/a;->c:I

    .line 806
    .line 807
    if-lez v3, :cond_17

    .line 808
    .line 809
    iget v1, v1, Lgf/a;->b:F

    .line 810
    .line 811
    const/16 v22, 0x0

    .line 812
    .line 813
    move/from16 v20, v1

    .line 814
    .line 815
    move/from16 v21, v3

    .line 816
    .line 817
    move/from16 v18, v6

    .line 818
    .line 819
    move/from16 v19, v15

    .line 820
    .line 821
    invoke-virtual/range {v17 .. v22}, Lcom/google/android/material/carousel/b$a;->c(FFFIZ)V

    .line 822
    .line 823
    .line 824
    :cond_17
    const/4 v12, 0x0

    .line 825
    const/4 v13, 0x1

    .line 826
    move v9, v2

    .line 827
    move-object/from16 v8, v17

    .line 828
    .line 829
    invoke-virtual/range {v8 .. v13}, Lcom/google/android/material/carousel/b$a;->a(FFFZZ)V

    .line 830
    .line 831
    .line 832
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/material/carousel/b$a;->d()Lcom/google/android/material/carousel/b;

    .line 833
    .line 834
    .line 835
    move-result-object v1

    .line 836
    :goto_8
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 837
    .line 838
    .line 839
    move-result v2

    .line 840
    if-eqz v2, :cond_1a

    .line 841
    .line 842
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->b1()I

    .line 843
    .line 844
    .line 845
    move-result v2

    .line 846
    int-to-float v2, v2

    .line 847
    new-instance v8, Lcom/google/android/material/carousel/b$a;

    .line 848
    .line 849
    iget v3, v1, Lcom/google/android/material/carousel/b;->a:F

    .line 850
    .line 851
    invoke-direct {v8, v3, v2}, Lcom/google/android/material/carousel/b$a;-><init>(FF)V

    .line 852
    .line 853
    .line 854
    invoke-virtual {v1}, Lcom/google/android/material/carousel/b;->d()Lcom/google/android/material/carousel/b$b;

    .line 855
    .line 856
    .line 857
    move-result-object v3

    .line 858
    iget v3, v3, Lcom/google/android/material/carousel/b$b;->b:F

    .line 859
    .line 860
    sub-float/2addr v2, v3

    .line 861
    invoke-virtual {v1}, Lcom/google/android/material/carousel/b;->d()Lcom/google/android/material/carousel/b$b;

    .line 862
    .line 863
    .line 864
    move-result-object v3

    .line 865
    iget v3, v3, Lcom/google/android/material/carousel/b$b;->d:F

    .line 866
    .line 867
    div-float v3, v3, p1

    .line 868
    .line 869
    sub-float/2addr v2, v3

    .line 870
    iget-object v3, v1, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 871
    .line 872
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 873
    .line 874
    .line 875
    move-result v4

    .line 876
    const/16 v16, 0x1

    .line 877
    .line 878
    add-int/lit8 v4, v4, -0x1

    .line 879
    .line 880
    :goto_9
    if-ltz v4, :cond_19

    .line 881
    .line 882
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 883
    .line 884
    .line 885
    move-result-object v5

    .line 886
    check-cast v5, Lcom/google/android/material/carousel/b$b;

    .line 887
    .line 888
    iget v11, v5, Lcom/google/android/material/carousel/b$b;->d:F

    .line 889
    .line 890
    div-float v6, v11, p1

    .line 891
    .line 892
    add-float v9, v6, v2

    .line 893
    .line 894
    iget v6, v1, Lcom/google/android/material/carousel/b;->c:I

    .line 895
    .line 896
    if-lt v4, v6, :cond_18

    .line 897
    .line 898
    iget v6, v1, Lcom/google/android/material/carousel/b;->d:I

    .line 899
    .line 900
    if-gt v4, v6, :cond_18

    .line 901
    .line 902
    const/4 v12, 0x1

    .line 903
    goto :goto_a

    .line 904
    :cond_18
    const/4 v12, 0x0

    .line 905
    :goto_a
    iget v10, v5, Lcom/google/android/material/carousel/b$b;->c:F

    .line 906
    .line 907
    iget-boolean v13, v5, Lcom/google/android/material/carousel/b$b;->e:Z

    .line 908
    .line 909
    invoke-virtual/range {v8 .. v13}, Lcom/google/android/material/carousel/b$a;->a(FFFZZ)V

    .line 910
    .line 911
    .line 912
    iget v5, v5, Lcom/google/android/material/carousel/b$b;->d:F

    .line 913
    .line 914
    add-float/2addr v2, v5

    .line 915
    add-int/lit8 v4, v4, -0x1

    .line 916
    .line 917
    goto :goto_9

    .line 918
    :cond_19
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b$a;->d()Lcom/google/android/material/carousel/b;

    .line 919
    .line 920
    .line 921
    move-result-object v1

    .line 922
    :cond_1a
    move-object v8, v1

    .line 923
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 924
    .line 925
    .line 926
    move-result v1

    .line 927
    if-lez v1, :cond_1c

    .line 928
    .line 929
    const/4 v1, 0x0

    .line 930
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 931
    .line 932
    .line 933
    move-result-object v2

    .line 934
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 935
    .line 936
    .line 937
    move-result-object v1

    .line 938
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 939
    .line 940
    iget-object v2, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 941
    .line 942
    iget v2, v2, Lgf/f;->a:I

    .line 943
    .line 944
    if-nez v2, :cond_1b

    .line 945
    .line 946
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 947
    .line 948
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 949
    .line 950
    :goto_b
    add-int/2addr v1, v2

    .line 951
    goto :goto_c

    .line 952
    :cond_1b
    iget v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 953
    .line 954
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 955
    .line 956
    goto :goto_b

    .line 957
    :cond_1c
    const/4 v1, 0x0

    .line 958
    :goto_c
    int-to-float v1, v1

    .line 959
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView$n;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 960
    .line 961
    if-eqz v2, :cond_1d

    .line 962
    .line 963
    iget-boolean v2, v2, Landroidx/recyclerview/widget/RecyclerView;->h:Z

    .line 964
    .line 965
    if-eqz v2, :cond_1d

    .line 966
    .line 967
    const/4 v2, 0x0

    .line 968
    goto :goto_d

    .line 969
    :cond_1d
    iget-object v2, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 970
    .line 971
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 972
    .line 973
    .line 974
    iget-object v2, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 975
    .line 976
    iget v2, v2, Lgf/f;->a:I

    .line 977
    .line 978
    const/4 v11, 0x1

    .line 979
    if-ne v2, v11, :cond_1e

    .line 980
    .line 981
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingTop()I

    .line 982
    .line 983
    .line 984
    move-result v2

    .line 985
    goto :goto_d

    .line 986
    :cond_1e
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 987
    .line 988
    .line 989
    move-result v2

    .line 990
    :goto_d
    int-to-float v2, v2

    .line 991
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView$n;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 992
    .line 993
    if-eqz v3, :cond_1f

    .line 994
    .line 995
    iget-boolean v3, v3, Landroidx/recyclerview/widget/RecyclerView;->h:Z

    .line 996
    .line 997
    if-eqz v3, :cond_1f

    .line 998
    .line 999
    const/4 v3, 0x0

    .line 1000
    goto :goto_e

    .line 1001
    :cond_1f
    iget-object v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 1002
    .line 1003
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1004
    .line 1005
    .line 1006
    iget-object v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 1007
    .line 1008
    iget v3, v3, Lgf/f;->a:I

    .line 1009
    .line 1010
    const/4 v11, 0x1

    .line 1011
    if-ne v3, v11, :cond_20

    .line 1012
    .line 1013
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingBottom()I

    .line 1014
    .line 1015
    .line 1016
    move-result v3

    .line 1017
    goto :goto_e

    .line 1018
    :cond_20
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingRight()I

    .line 1019
    .line 1020
    .line 1021
    move-result v3

    .line 1022
    :goto_e
    int-to-float v3, v3

    .line 1023
    new-instance v4, Lcom/google/android/material/carousel/c;

    .line 1024
    .line 1025
    new-instance v5, Ljava/util/ArrayList;

    .line 1026
    .line 1027
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1028
    .line 1029
    .line 1030
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1031
    .line 1032
    .line 1033
    const/4 v6, 0x0

    .line 1034
    :goto_f
    iget-object v15, v8, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 1035
    .line 1036
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1037
    .line 1038
    .line 1039
    move-result v9

    .line 1040
    if-ge v6, v9, :cond_22

    .line 1041
    .line 1042
    invoke-interface {v15, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v9

    .line 1046
    check-cast v9, Lcom/google/android/material/carousel/b$b;

    .line 1047
    .line 1048
    iget-boolean v9, v9, Lcom/google/android/material/carousel/b$b;->e:Z

    .line 1049
    .line 1050
    if-nez v9, :cond_21

    .line 1051
    .line 1052
    goto :goto_10

    .line 1053
    :cond_21
    add-int/lit8 v6, v6, 0x1

    .line 1054
    .line 1055
    goto :goto_f

    .line 1056
    :cond_22
    const/4 v6, -0x1

    .line 1057
    :goto_10
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 1058
    .line 1059
    .line 1060
    move-result v9

    .line 1061
    if-eqz v9, :cond_23

    .line 1062
    .line 1063
    iget v9, v0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 1064
    .line 1065
    :goto_11
    int-to-float v9, v9

    .line 1066
    move v14, v9

    .line 1067
    goto :goto_12

    .line 1068
    :cond_23
    iget v9, v0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 1069
    .line 1070
    goto :goto_11

    .line 1071
    :goto_12
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v9

    .line 1075
    iget v9, v9, Lcom/google/android/material/carousel/b$b;->b:F

    .line 1076
    .line 1077
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v11

    .line 1081
    iget v11, v11, Lcom/google/android/material/carousel/b$b;->d:F

    .line 1082
    .line 1083
    div-float v11, v11, p1

    .line 1084
    .line 1085
    sub-float/2addr v9, v11

    .line 1086
    cmpl-float v9, v9, v7

    .line 1087
    .line 1088
    const/16 v24, 0x0

    .line 1089
    .line 1090
    iget v11, v8, Lcom/google/android/material/carousel/b;->d:I

    .line 1091
    .line 1092
    iget v12, v8, Lcom/google/android/material/carousel/b;->c:I

    .line 1093
    .line 1094
    if-ltz v9, :cond_27

    .line 1095
    .line 1096
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v9

    .line 1100
    move/from16 v25, v7

    .line 1101
    .line 1102
    const/4 v13, 0x0

    .line 1103
    :goto_13
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1104
    .line 1105
    .line 1106
    move-result v7

    .line 1107
    if-ge v13, v7, :cond_25

    .line 1108
    .line 1109
    invoke-interface {v15, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v7

    .line 1113
    check-cast v7, Lcom/google/android/material/carousel/b$b;

    .line 1114
    .line 1115
    iget-boolean v10, v7, Lcom/google/android/material/carousel/b$b;->e:Z

    .line 1116
    .line 1117
    if-nez v10, :cond_24

    .line 1118
    .line 1119
    goto :goto_14

    .line 1120
    :cond_24
    add-int/lit8 v13, v13, 0x1

    .line 1121
    .line 1122
    goto :goto_13

    .line 1123
    :cond_25
    move-object/from16 v7, v24

    .line 1124
    .line 1125
    :goto_14
    if-ne v9, v7, :cond_26

    .line 1126
    .line 1127
    const/4 v7, -0x1

    .line 1128
    goto :goto_17

    .line 1129
    :cond_26
    :goto_15
    const/4 v7, -0x1

    .line 1130
    goto :goto_16

    .line 1131
    :cond_27
    move/from16 v25, v7

    .line 1132
    .line 1133
    goto :goto_15

    .line 1134
    :goto_16
    if-ne v6, v7, :cond_29

    .line 1135
    .line 1136
    :goto_17
    cmpl-float v6, v2, v25

    .line 1137
    .line 1138
    if-lez v6, :cond_28

    .line 1139
    .line 1140
    const/4 v6, 0x1

    .line 1141
    invoke-static {v8, v2, v14, v6, v1}, Lcom/google/android/material/carousel/c;->f(Lcom/google/android/material/carousel/b;FFZF)Lcom/google/android/material/carousel/b;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v2

    .line 1145
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1146
    .line 1147
    .line 1148
    :cond_28
    move/from16 v26, v11

    .line 1149
    .line 1150
    move/from16 v27, v12

    .line 1151
    .line 1152
    goto/16 :goto_1c

    .line 1153
    .line 1154
    :cond_29
    sub-int v9, v12, v6

    .line 1155
    .line 1156
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->b()Lcom/google/android/material/carousel/b$b;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v10

    .line 1160
    iget v10, v10, Lcom/google/android/material/carousel/b$b;->b:F

    .line 1161
    .line 1162
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->b()Lcom/google/android/material/carousel/b$b;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v13

    .line 1166
    iget v13, v13, Lcom/google/android/material/carousel/b$b;->d:F

    .line 1167
    .line 1168
    div-float v13, v13, p1

    .line 1169
    .line 1170
    sub-float/2addr v10, v13

    .line 1171
    if-gtz v9, :cond_2a

    .line 1172
    .line 1173
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 1174
    .line 1175
    .line 1176
    move-result-object v13

    .line 1177
    iget v13, v13, Lcom/google/android/material/carousel/b$b;->f:F

    .line 1178
    .line 1179
    cmpl-float v13, v13, v25

    .line 1180
    .line 1181
    if-lez v13, :cond_2a

    .line 1182
    .line 1183
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v2

    .line 1187
    iget v2, v2, Lcom/google/android/material/carousel/b$b;->f:F

    .line 1188
    .line 1189
    add-float/2addr v10, v2

    .line 1190
    const/4 v9, 0x0

    .line 1191
    move v2, v12

    .line 1192
    iget v12, v8, Lcom/google/android/material/carousel/b;->c:I

    .line 1193
    .line 1194
    move v6, v11

    .line 1195
    move v11, v10

    .line 1196
    const/4 v10, 0x0

    .line 1197
    iget v13, v8, Lcom/google/android/material/carousel/b;->d:I

    .line 1198
    .line 1199
    move/from16 v27, v2

    .line 1200
    .line 1201
    move/from16 v26, v6

    .line 1202
    .line 1203
    invoke-static/range {v8 .. v14}, Lcom/google/android/material/carousel/c;->e(Lcom/google/android/material/carousel/b;IIFIIF)Lcom/google/android/material/carousel/b;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v2

    .line 1207
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1208
    .line 1209
    .line 1210
    goto/16 :goto_1c

    .line 1211
    .line 1212
    :cond_2a
    move/from16 v26, v11

    .line 1213
    .line 1214
    move/from16 v27, v12

    .line 1215
    .line 1216
    move/from16 v12, v25

    .line 1217
    .line 1218
    const/4 v11, 0x0

    .line 1219
    :goto_18
    if-ge v11, v9, :cond_2f

    .line 1220
    .line 1221
    const/4 v13, 0x1

    .line 1222
    invoke-static {v13, v5}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v16

    .line 1226
    move/from16 v17, v13

    .line 1227
    .line 1228
    move-object/from16 v13, v16

    .line 1229
    .line 1230
    check-cast v13, Lcom/google/android/material/carousel/b;

    .line 1231
    .line 1232
    add-int v7, v6, v11

    .line 1233
    .line 1234
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1235
    .line 1236
    .line 1237
    move-result v16

    .line 1238
    add-int/lit8 v18, v16, -0x1

    .line 1239
    .line 1240
    invoke-interface {v15, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v16

    .line 1244
    move/from16 v19, v6

    .line 1245
    .line 1246
    move-object/from16 v6, v16

    .line 1247
    .line 1248
    check-cast v6, Lcom/google/android/material/carousel/b$b;

    .line 1249
    .line 1250
    iget v6, v6, Lcom/google/android/material/carousel/b$b;->f:F

    .line 1251
    .line 1252
    add-float/2addr v12, v6

    .line 1253
    add-int/lit8 v7, v7, -0x1

    .line 1254
    .line 1255
    if-ltz v7, :cond_2d

    .line 1256
    .line 1257
    invoke-interface {v15, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v6

    .line 1261
    check-cast v6, Lcom/google/android/material/carousel/b$b;

    .line 1262
    .line 1263
    iget v6, v6, Lcom/google/android/material/carousel/b$b;->c:F

    .line 1264
    .line 1265
    iget v7, v13, Lcom/google/android/material/carousel/b;->d:I

    .line 1266
    .line 1267
    move/from16 v17, v6

    .line 1268
    .line 1269
    :goto_19
    iget-object v6, v13, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 1270
    .line 1271
    move/from16 v28, v9

    .line 1272
    .line 1273
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 1274
    .line 1275
    .line 1276
    move-result v9

    .line 1277
    if-ge v7, v9, :cond_2c

    .line 1278
    .line 1279
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v6

    .line 1283
    check-cast v6, Lcom/google/android/material/carousel/b$b;

    .line 1284
    .line 1285
    iget v6, v6, Lcom/google/android/material/carousel/b$b;->c:F

    .line 1286
    .line 1287
    cmpl-float v6, v17, v6

    .line 1288
    .line 1289
    if-nez v6, :cond_2b

    .line 1290
    .line 1291
    move v6, v7

    .line 1292
    const/4 v7, 0x1

    .line 1293
    goto :goto_1a

    .line 1294
    :cond_2b
    add-int/lit8 v7, v7, 0x1

    .line 1295
    .line 1296
    move/from16 v9, v28

    .line 1297
    .line 1298
    goto :goto_19

    .line 1299
    :cond_2c
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 1300
    .line 1301
    .line 1302
    move-result v6

    .line 1303
    const/4 v7, 0x1

    .line 1304
    sub-int/2addr v6, v7

    .line 1305
    :goto_1a
    add-int/lit8 v18, v6, -0x1

    .line 1306
    .line 1307
    goto :goto_1b

    .line 1308
    :cond_2d
    move/from16 v28, v9

    .line 1309
    .line 1310
    const/4 v7, 0x1

    .line 1311
    :goto_1b
    sub-int v6, v27, v11

    .line 1312
    .line 1313
    add-int/lit8 v21, v6, -0x1

    .line 1314
    .line 1315
    sub-int v6, v26, v11

    .line 1316
    .line 1317
    add-int/lit8 v22, v6, -0x1

    .line 1318
    .line 1319
    add-float v20, v10, v12

    .line 1320
    .line 1321
    move/from16 v17, v19

    .line 1322
    .line 1323
    move/from16 v19, v18

    .line 1324
    .line 1325
    move/from16 v18, v17

    .line 1326
    .line 1327
    move-object/from16 v17, v13

    .line 1328
    .line 1329
    move/from16 v23, v14

    .line 1330
    .line 1331
    invoke-static/range {v17 .. v23}, Lcom/google/android/material/carousel/c;->e(Lcom/google/android/material/carousel/b;IIFIIF)Lcom/google/android/material/carousel/b;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v6

    .line 1335
    add-int/lit8 v9, v28, -0x1

    .line 1336
    .line 1337
    if-ne v11, v9, :cond_2e

    .line 1338
    .line 1339
    cmpl-float v9, v2, v25

    .line 1340
    .line 1341
    if-lez v9, :cond_2e

    .line 1342
    .line 1343
    invoke-static {v6, v2, v14, v7, v1}, Lcom/google/android/material/carousel/c;->f(Lcom/google/android/material/carousel/b;FFZF)Lcom/google/android/material/carousel/b;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v6

    .line 1347
    :cond_2e
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1348
    .line 1349
    .line 1350
    add-int/lit8 v11, v11, 0x1

    .line 1351
    .line 1352
    move/from16 v6, v18

    .line 1353
    .line 1354
    move/from16 v9, v28

    .line 1355
    .line 1356
    const/4 v7, -0x1

    .line 1357
    goto/16 :goto_18

    .line 1358
    .line 1359
    :cond_2f
    :goto_1c
    new-instance v2, Ljava/util/ArrayList;

    .line 1360
    .line 1361
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1362
    .line 1363
    .line 1364
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1365
    .line 1366
    .line 1367
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1368
    .line 1369
    .line 1370
    move-result v6

    .line 1371
    const/16 v16, 0x1

    .line 1372
    .line 1373
    add-int/lit8 v6, v6, -0x1

    .line 1374
    .line 1375
    move v10, v6

    .line 1376
    :goto_1d
    if-ltz v10, :cond_31

    .line 1377
    .line 1378
    invoke-interface {v15, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v6

    .line 1382
    check-cast v6, Lcom/google/android/material/carousel/b$b;

    .line 1383
    .line 1384
    iget-boolean v6, v6, Lcom/google/android/material/carousel/b$b;->e:Z

    .line 1385
    .line 1386
    if-nez v6, :cond_30

    .line 1387
    .line 1388
    goto :goto_1e

    .line 1389
    :cond_30
    add-int/lit8 v10, v10, -0x1

    .line 1390
    .line 1391
    goto :goto_1d

    .line 1392
    :cond_31
    const/4 v10, -0x1

    .line 1393
    :goto_1e
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 1394
    .line 1395
    .line 1396
    move-result v6

    .line 1397
    if-eqz v6, :cond_32

    .line 1398
    .line 1399
    iget v6, v0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 1400
    .line 1401
    :goto_1f
    int-to-float v6, v6

    .line 1402
    move v14, v6

    .line 1403
    goto :goto_20

    .line 1404
    :cond_32
    iget v6, v0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 1405
    .line 1406
    goto :goto_1f

    .line 1407
    :goto_20
    iget v6, v0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 1408
    .line 1409
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 1410
    .line 1411
    .line 1412
    move-result v7

    .line 1413
    if-eqz v7, :cond_33

    .line 1414
    .line 1415
    iget v6, v0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 1416
    .line 1417
    :cond_33
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 1418
    .line 1419
    .line 1420
    move-result-object v7

    .line 1421
    iget v7, v7, Lcom/google/android/material/carousel/b$b;->b:F

    .line 1422
    .line 1423
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v9

    .line 1427
    iget v9, v9, Lcom/google/android/material/carousel/b$b;->d:F

    .line 1428
    .line 1429
    div-float v9, v9, p1

    .line 1430
    .line 1431
    add-float/2addr v9, v7

    .line 1432
    int-to-float v6, v6

    .line 1433
    cmpg-float v6, v9, v6

    .line 1434
    .line 1435
    if-gtz v6, :cond_36

    .line 1436
    .line 1437
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 1438
    .line 1439
    .line 1440
    move-result-object v6

    .line 1441
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1442
    .line 1443
    .line 1444
    move-result v7

    .line 1445
    const/16 v16, 0x1

    .line 1446
    .line 1447
    add-int/lit8 v7, v7, -0x1

    .line 1448
    .line 1449
    :goto_21
    if-ltz v7, :cond_35

    .line 1450
    .line 1451
    invoke-interface {v15, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v9

    .line 1455
    check-cast v9, Lcom/google/android/material/carousel/b$b;

    .line 1456
    .line 1457
    iget-boolean v11, v9, Lcom/google/android/material/carousel/b$b;->e:Z

    .line 1458
    .line 1459
    if-nez v11, :cond_34

    .line 1460
    .line 1461
    goto :goto_22

    .line 1462
    :cond_34
    add-int/lit8 v7, v7, -0x1

    .line 1463
    .line 1464
    goto :goto_21

    .line 1465
    :cond_35
    move-object/from16 v9, v24

    .line 1466
    .line 1467
    :goto_22
    if-ne v6, v9, :cond_36

    .line 1468
    .line 1469
    goto :goto_23

    .line 1470
    :cond_36
    const/4 v7, -0x1

    .line 1471
    if-ne v10, v7, :cond_37

    .line 1472
    .line 1473
    :goto_23
    cmpl-float v6, v3, v25

    .line 1474
    .line 1475
    if-lez v6, :cond_3d

    .line 1476
    .line 1477
    const/4 v6, 0x0

    .line 1478
    invoke-static {v8, v3, v14, v6, v1}, Lcom/google/android/material/carousel/c;->f(Lcom/google/android/material/carousel/b;FFZF)Lcom/google/android/material/carousel/b;

    .line 1479
    .line 1480
    .line 1481
    move-result-object v1

    .line 1482
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1483
    .line 1484
    .line 1485
    goto/16 :goto_2a

    .line 1486
    .line 1487
    :cond_37
    sub-int v6, v10, v26

    .line 1488
    .line 1489
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->b()Lcom/google/android/material/carousel/b$b;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v7

    .line 1493
    iget v7, v7, Lcom/google/android/material/carousel/b$b;->b:F

    .line 1494
    .line 1495
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->b()Lcom/google/android/material/carousel/b$b;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v9

    .line 1499
    iget v9, v9, Lcom/google/android/material/carousel/b$b;->d:F

    .line 1500
    .line 1501
    div-float v9, v9, p1

    .line 1502
    .line 1503
    sub-float/2addr v7, v9

    .line 1504
    if-gtz v6, :cond_38

    .line 1505
    .line 1506
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v9

    .line 1510
    iget v9, v9, Lcom/google/android/material/carousel/b$b;->f:F

    .line 1511
    .line 1512
    cmpl-float v9, v9, v25

    .line 1513
    .line 1514
    if-lez v9, :cond_38

    .line 1515
    .line 1516
    invoke-virtual {v8}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v1

    .line 1520
    iget v1, v1, Lcom/google/android/material/carousel/b$b;->f:F

    .line 1521
    .line 1522
    sub-float v11, v7, v1

    .line 1523
    .line 1524
    const/4 v9, 0x0

    .line 1525
    iget v12, v8, Lcom/google/android/material/carousel/b;->c:I

    .line 1526
    .line 1527
    const/4 v10, 0x0

    .line 1528
    iget v13, v8, Lcom/google/android/material/carousel/b;->d:I

    .line 1529
    .line 1530
    invoke-static/range {v8 .. v14}, Lcom/google/android/material/carousel/c;->e(Lcom/google/android/material/carousel/b;IIFIIF)Lcom/google/android/material/carousel/b;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v1

    .line 1534
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1535
    .line 1536
    .line 1537
    goto/16 :goto_2a

    .line 1538
    .line 1539
    :cond_38
    move/from16 v11, v25

    .line 1540
    .line 1541
    const/4 v9, 0x0

    .line 1542
    :goto_24
    if-ge v9, v6, :cond_3d

    .line 1543
    .line 1544
    const/4 v13, 0x1

    .line 1545
    invoke-static {v13, v2}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v12

    .line 1549
    check-cast v12, Lcom/google/android/material/carousel/b;

    .line 1550
    .line 1551
    move/from16 v16, v13

    .line 1552
    .line 1553
    sub-int v13, v10, v9

    .line 1554
    .line 1555
    invoke-interface {v15, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1556
    .line 1557
    .line 1558
    move-result-object v17

    .line 1559
    move/from16 p1, v6

    .line 1560
    .line 1561
    move-object/from16 v6, v17

    .line 1562
    .line 1563
    check-cast v6, Lcom/google/android/material/carousel/b$b;

    .line 1564
    .line 1565
    iget v6, v6, Lcom/google/android/material/carousel/b$b;->f:F

    .line 1566
    .line 1567
    add-float/2addr v11, v6

    .line 1568
    add-int/lit8 v13, v13, 0x1

    .line 1569
    .line 1570
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1571
    .line 1572
    .line 1573
    move-result v6

    .line 1574
    if-ge v13, v6, :cond_3b

    .line 1575
    .line 1576
    invoke-interface {v15, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1577
    .line 1578
    .line 1579
    move-result-object v6

    .line 1580
    check-cast v6, Lcom/google/android/material/carousel/b$b;

    .line 1581
    .line 1582
    iget v6, v6, Lcom/google/android/material/carousel/b$b;->c:F

    .line 1583
    .line 1584
    iget v13, v12, Lcom/google/android/material/carousel/b;->c:I

    .line 1585
    .line 1586
    add-int/lit8 v13, v13, -0x1

    .line 1587
    .line 1588
    :goto_25
    if-ltz v13, :cond_3a

    .line 1589
    .line 1590
    move/from16 v17, v6

    .line 1591
    .line 1592
    iget-object v6, v12, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 1593
    .line 1594
    invoke-interface {v6, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v6

    .line 1598
    check-cast v6, Lcom/google/android/material/carousel/b$b;

    .line 1599
    .line 1600
    iget v6, v6, Lcom/google/android/material/carousel/b$b;->c:F

    .line 1601
    .line 1602
    cmpl-float v6, v17, v6

    .line 1603
    .line 1604
    if-nez v6, :cond_39

    .line 1605
    .line 1606
    :goto_26
    const/16 v16, 0x1

    .line 1607
    .line 1608
    goto :goto_27

    .line 1609
    :cond_39
    add-int/lit8 v13, v13, -0x1

    .line 1610
    .line 1611
    move/from16 v6, v17

    .line 1612
    .line 1613
    goto :goto_25

    .line 1614
    :cond_3a
    const/4 v13, 0x0

    .line 1615
    goto :goto_26

    .line 1616
    :goto_27
    add-int/lit8 v6, v13, 0x1

    .line 1617
    .line 1618
    move/from16 v19, v6

    .line 1619
    .line 1620
    goto :goto_28

    .line 1621
    :cond_3b
    const/16 v19, 0x0

    .line 1622
    .line 1623
    :goto_28
    add-int v6, v27, v9

    .line 1624
    .line 1625
    add-int/lit8 v21, v6, 0x1

    .line 1626
    .line 1627
    add-int v6, v26, v9

    .line 1628
    .line 1629
    add-int/lit8 v22, v6, 0x1

    .line 1630
    .line 1631
    sub-float v20, v7, v11

    .line 1632
    .line 1633
    move/from16 v18, v10

    .line 1634
    .line 1635
    move-object/from16 v17, v12

    .line 1636
    .line 1637
    move/from16 v23, v14

    .line 1638
    .line 1639
    invoke-static/range {v17 .. v23}, Lcom/google/android/material/carousel/c;->e(Lcom/google/android/material/carousel/b;IIFIIF)Lcom/google/android/material/carousel/b;

    .line 1640
    .line 1641
    .line 1642
    move-result-object v6

    .line 1643
    add-int/lit8 v10, p1, -0x1

    .line 1644
    .line 1645
    if-ne v9, v10, :cond_3c

    .line 1646
    .line 1647
    cmpl-float v10, v3, v25

    .line 1648
    .line 1649
    if-lez v10, :cond_3c

    .line 1650
    .line 1651
    const/4 v10, 0x0

    .line 1652
    invoke-static {v6, v3, v14, v10, v1}, Lcom/google/android/material/carousel/c;->f(Lcom/google/android/material/carousel/b;FFZF)Lcom/google/android/material/carousel/b;

    .line 1653
    .line 1654
    .line 1655
    move-result-object v6

    .line 1656
    goto :goto_29

    .line 1657
    :cond_3c
    const/4 v10, 0x0

    .line 1658
    :goto_29
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1659
    .line 1660
    .line 1661
    add-int/lit8 v9, v9, 0x1

    .line 1662
    .line 1663
    move/from16 v6, p1

    .line 1664
    .line 1665
    move/from16 v10, v18

    .line 1666
    .line 1667
    goto :goto_24

    .line 1668
    :cond_3d
    :goto_2a
    invoke-direct {v4, v8, v5, v2}, Lcom/google/android/material/carousel/c;-><init>(Lcom/google/android/material/carousel/b;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 1669
    .line 1670
    .line 1671
    iput-object v4, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 1672
    .line 1673
    return-void
.end method

.method public final n0(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->s1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final n1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->F0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o1(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_7

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_3

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->m1(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 20
    .line 21
    iget v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 22
    .line 23
    iget v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 24
    .line 25
    add-int v4, v0, p1

    .line 26
    .line 27
    if-ge v4, v2, :cond_2

    .line 28
    .line 29
    sub-int p1, v2, v0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    if-le v4, v3, :cond_3

    .line 33
    .line 34
    sub-int p1, v3, v0

    .line 35
    .line 36
    :cond_3
    :goto_0
    add-int/2addr v0, p1

    .line 37
    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 38
    .line 39
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->r1(Lcom/google/android/material/carousel/c;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 45
    .line 46
    iget v0, v0, Lcom/google/android/material/carousel/b;->a:F

    .line 47
    .line 48
    const/high16 v2, 0x40000000    # 2.0f

    .line 49
    .line 50
    div-float/2addr v0, v2

    .line 51
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v2}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-virtual {p0, v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Z0(I)F

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    new-instance v3, Landroid/graphics/Rect;

    .line 64
    .line 65
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_4

    .line 73
    .line 74
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 75
    .line 76
    invoke-virtual {v4}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    iget v4, v4, Lcom/google/android/material/carousel/b$b;->b:F

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 84
    .line 85
    invoke-virtual {v4}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    iget v4, v4, Lcom/google/android/material/carousel/b$b;->b:F

    .line 90
    .line 91
    :goto_1
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 92
    .line 93
    .line 94
    move v6, v1

    .line 95
    :goto_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-ge v6, v7, :cond_6

    .line 100
    .line 101
    invoke-virtual {p0, v6}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    invoke-virtual {p0, v2, v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->V0(FF)F

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    iget-object v9, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 110
    .line 111
    iget-object v9, v9, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 112
    .line 113
    invoke-static {v9, v8, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->g1(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$c;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-virtual {p0, v7, v8, v9}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y0(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$c;)F

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    invoke-super {p0, v3, v7}, Landroidx/recyclerview/widget/RecyclerView$n;->N(Landroid/graphics/Rect;Landroid/view/View;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v7, v8, v9}, Lcom/google/android/material/carousel/CarouselLayoutManager;->q1(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$c;)V

    .line 125
    .line 126
    .line 127
    iget-object v8, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 128
    .line 129
    invoke-virtual {v8, v7, v3, v0, v10}, Lgf/f;->l(Landroid/view/View;Landroid/graphics/Rect;FF)V

    .line 130
    .line 131
    .line 132
    sub-float v8, v4, v10

    .line 133
    .line 134
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    cmpg-float v9, v8, v5

    .line 139
    .line 140
    if-gez v9, :cond_5

    .line 141
    .line 142
    invoke-static {v7}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    iput v5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->d0:I

    .line 147
    .line 148
    move v5, v8

    .line 149
    :cond_5
    iget-object v7, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 150
    .line 151
    iget v7, v7, Lcom/google/android/material/carousel/b;->a:F

    .line 152
    .line 153
    invoke-virtual {p0, v2, v7}, Lcom/google/android/material/carousel/CarouselLayoutManager;->V0(FF)F

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    add-int/lit8 v6, v6, 0x1

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_6
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->a1(Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 161
    .line 162
    .line 163
    return p1

    .line 164
    :cond_7
    :goto_3
    return v1
.end method

.method public final p1(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    const-string v0, "invalid orientation:"

    .line 10
    .line 11
    invoke-static {p1, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->o(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 24
    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    iget v1, v1, Lgf/f;->a:I

    .line 28
    .line 29
    if-eq p1, v1, :cond_2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    return-void

    .line 33
    :cond_3
    :goto_1
    if-eqz p1, :cond_5

    .line 34
    .line 35
    if-ne p1, v0, :cond_4

    .line 36
    .line 37
    new-instance p1, Lgf/d;

    .line 38
    .line 39
    invoke-direct {p1, p0}, Lgf/d;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string p1, "invalid orientation"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_5
    new-instance p1, Lgf/e;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Lgf/e;-><init>(Lcom/google/android/material/carousel/CarouselLayoutManager;)V

    .line 54
    .line 55
    .line 56
    :goto_2
    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->n1()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final q0(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->s1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final q1(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$c;)V
    .locals 8

    .line 1
    instance-of v0, p1, Lgf/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Lcom/google/android/material/carousel/b$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/google/android/material/carousel/b$b;->c:F

    .line 9
    .line 10
    iget-object v2, p3, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Lcom/google/android/material/carousel/b$b;

    .line 11
    .line 12
    iget v3, v2, Lcom/google/android/material/carousel/b$b;->c:F

    .line 13
    .line 14
    iget v0, v0, Lcom/google/android/material/carousel/b$b;->a:F

    .line 15
    .line 16
    iget v2, v2, Lcom/google/android/material/carousel/b$b;->a:F

    .line 17
    .line 18
    invoke-static {v1, v3, v0, v2, p2}, LXe/b;->b(FFFFF)F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    int-to-float v1, v1

    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    int-to-float v2, v2

    .line 32
    const/high16 v3, 0x40000000    # 2.0f

    .line 33
    .line 34
    div-float v4, v2, v3

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/high16 v6, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-static {v5, v4, v5, v6, v0}, LXe/b;->b(FFFFF)F

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    div-float v7, v1, v3

    .line 44
    .line 45
    invoke-static {v5, v7, v5, v6, v0}, LXe/b;->b(FFFFF)F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget-object v5, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 50
    .line 51
    invoke-virtual {v5, v1, v2, v0, v4}, Lgf/f;->c(FFFF)Landroid/graphics/RectF;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y0(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$c;)F

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    div-float/2addr p3, v3

    .line 64
    sub-float p3, p2, p3

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    div-float/2addr v1, v3

    .line 71
    add-float/2addr v1, p2

    .line 72
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    div-float/2addr v2, v3

    .line 77
    sub-float v2, p2, v2

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    div-float/2addr v4, v3

    .line 84
    add-float/2addr v4, p2

    .line 85
    new-instance p2, Landroid/graphics/RectF;

    .line 86
    .line 87
    invoke-direct {p2, v2, p3, v4, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 88
    .line 89
    .line 90
    new-instance p3, Landroid/graphics/RectF;

    .line 91
    .line 92
    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 93
    .line 94
    invoke-virtual {v1}, Lgf/f;->f()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    int-to-float v1, v1

    .line 99
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 100
    .line 101
    invoke-virtual {v2}, Lgf/f;->i()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    int-to-float v2, v2

    .line 106
    iget-object v3, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 107
    .line 108
    invoke-virtual {v3}, Lgf/f;->g()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    int-to-float v3, v3

    .line 113
    iget-object v4, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 114
    .line 115
    invoke-virtual {v4}, Lgf/f;->d()I

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    int-to-float v4, v4

    .line 120
    invoke-direct {p3, v1, v2, v3, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 121
    .line 122
    .line 123
    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 129
    .line 130
    invoke-virtual {v1, v0, p2, p3}, Lgf/f;->a(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/RectF;)V

    .line 131
    .line 132
    .line 133
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 134
    .line 135
    invoke-virtual {p0, v0, p2, p3}, Lgf/f;->k(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/RectF;)V

    .line 136
    .line 137
    .line 138
    check-cast p1, Lgf/h;

    .line 139
    .line 140
    invoke-interface {p1}, Lgf/h;->a()V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final r1(Lcom/google/android/material/carousel/c;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 2
    .line 3
    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 4
    .line 5
    if-gt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/google/android/material/carousel/c;->a()Lcom/google/android/material/carousel/b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Lcom/google/android/material/carousel/c;->c()Lcom/google/android/material/carousel/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 26
    .line 27
    int-to-float v2, v2

    .line 28
    int-to-float v1, v1

    .line 29
    int-to-float v0, v0

    .line 30
    invoke-virtual {p1, v2, v1, v0}, Lcom/google/android/material/carousel/c;->b(FFF)Lcom/google/android/material/carousel/b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 35
    .line 36
    :goto_1
    iget-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->X:Lcom/google/android/material/carousel/b;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/google/android/material/carousel/b;->b:Ljava/util/List;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->U:Lcom/google/android/material/carousel/CarouselLayoutManager$b;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager$b;->b:Ljava/util/List;

    .line 50
    .line 51
    return-void
.end method

.method public final s()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->h1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method public final s1()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->c0:I

    .line 6
    .line 7
    if-eq v0, v1, :cond_4

    .line 8
    .line 9
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->V:Lgf/i;

    .line 15
    .line 16
    iget v3, v2, Lgf/i;->c:I

    .line 17
    .line 18
    if-ge v1, v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    iget v4, v2, Lgf/i;->c:I

    .line 25
    .line 26
    if-ge v3, v4, :cond_2

    .line 27
    .line 28
    :cond_1
    iget v3, v2, Lgf/i;->c:I

    .line 29
    .line 30
    if-lt v1, v3, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget v2, v2, Lgf/i;->c:I

    .line 37
    .line 38
    if-ge v1, v2, :cond_3

    .line 39
    .line 40
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->n1()V

    .line 41
    .line 42
    .line 43
    :cond_3
    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->c0:I

    .line 44
    .line 45
    :cond_4
    :goto_0
    return-void
.end method

.method public final t0(Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-lez v1, :cond_1a

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->b1()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    const/4 v3, 0x0

    .line 16
    cmpg-float v1, v1, v3

    .line 17
    .line 18
    if-gtz v1, :cond_0

    .line 19
    .line 20
    goto/16 :goto_11

    .line 21
    .line 22
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget-object v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    move v3, v4

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move v3, v2

    .line 34
    :goto_0
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-virtual/range {p0 .. p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->m1(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object v5, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_3

    .line 46
    .line 47
    invoke-virtual {v5}, Lcom/google/android/material/carousel/c;->a()Lcom/google/android/material/carousel/b;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    invoke-virtual {v5}, Lcom/google/android/material/carousel/c;->c()Lcom/google/android/material/carousel/b;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    :goto_1
    if-eqz v6, :cond_4

    .line 57
    .line 58
    invoke-virtual {v5}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    invoke-virtual {v5}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    :goto_2
    iget v6, v6, Lcom/google/android/material/carousel/b$b;->a:F

    .line 68
    .line 69
    iget v5, v5, Lcom/google/android/material/carousel/b;->a:F

    .line 70
    .line 71
    const/high16 v7, 0x40000000    # 2.0f

    .line 72
    .line 73
    div-float/2addr v5, v7

    .line 74
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_5

    .line 79
    .line 80
    add-float/2addr v6, v5

    .line 81
    goto :goto_3

    .line 82
    :cond_5
    sub-float/2addr v6, v5

    .line 83
    :goto_3
    iget-object v5, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 84
    .line 85
    invoke-virtual {v5}, Lgf/f;->h()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    int-to-float v5, v5

    .line 90
    sub-float/2addr v5, v6

    .line 91
    float-to-int v5, v5

    .line 92
    iget-object v6, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-eqz v7, :cond_6

    .line 99
    .line 100
    invoke-virtual {v6}, Lcom/google/android/material/carousel/c;->c()Lcom/google/android/material/carousel/b;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    goto :goto_4

    .line 105
    :cond_6
    invoke-virtual {v6}, Lcom/google/android/material/carousel/c;->a()Lcom/google/android/material/carousel/b;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    :goto_4
    if-eqz v7, :cond_7

    .line 110
    .line 111
    invoke-virtual {v6}, Lcom/google/android/material/carousel/b;->a()Lcom/google/android/material/carousel/b$b;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    goto :goto_5

    .line 116
    :cond_7
    invoke-virtual {v6}, Lcom/google/android/material/carousel/b;->c()Lcom/google/android/material/carousel/b$b;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    :goto_5
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    sub-int/2addr v9, v4

    .line 125
    int-to-float v9, v9

    .line 126
    iget v6, v6, Lcom/google/android/material/carousel/b;->a:F

    .line 127
    .line 128
    mul-float/2addr v9, v6

    .line 129
    if-eqz v7, :cond_8

    .line 130
    .line 131
    const/high16 v6, -0x40800000    # -1.0f

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_8
    const/high16 v6, 0x3f800000    # 1.0f

    .line 135
    .line 136
    :goto_6
    mul-float/2addr v9, v6

    .line 137
    if-eqz v7, :cond_9

    .line 138
    .line 139
    iget v6, v8, Lcom/google/android/material/carousel/b$b;->g:F

    .line 140
    .line 141
    neg-float v6, v6

    .line 142
    goto :goto_7

    .line 143
    :cond_9
    iget v6, v8, Lcom/google/android/material/carousel/b$b;->h:F

    .line 144
    .line 145
    :goto_7
    iget v10, v8, Lcom/google/android/material/carousel/b$b;->a:F

    .line 146
    .line 147
    iget-object v11, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 148
    .line 149
    invoke-virtual {v11}, Lgf/f;->h()I

    .line 150
    .line 151
    .line 152
    move-result v11

    .line 153
    int-to-float v11, v11

    .line 154
    sub-float/2addr v10, v11

    .line 155
    iget-object v11, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->a0:Lgf/f;

    .line 156
    .line 157
    invoke-virtual {v11}, Lgf/f;->e()I

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    int-to-float v11, v11

    .line 162
    iget v8, v8, Lcom/google/android/material/carousel/b$b;->a:F

    .line 163
    .line 164
    sub-float/2addr v11, v8

    .line 165
    sub-float/2addr v9, v10

    .line 166
    add-float/2addr v9, v11

    .line 167
    add-float/2addr v9, v6

    .line 168
    float-to-int v6, v9

    .line 169
    if-eqz v7, :cond_a

    .line 170
    .line 171
    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    goto :goto_8

    .line 176
    :cond_a
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    :goto_8
    if-eqz v1, :cond_b

    .line 181
    .line 182
    move v7, v6

    .line 183
    goto :goto_9

    .line 184
    :cond_b
    move v7, v5

    .line 185
    :goto_9
    iput v7, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 186
    .line 187
    if-eqz v1, :cond_c

    .line 188
    .line 189
    move v6, v5

    .line 190
    :cond_c
    iput v6, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 191
    .line 192
    if-eqz v3, :cond_17

    .line 193
    .line 194
    iput v5, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 195
    .line 196
    iget-object v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 197
    .line 198
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    iget v5, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 203
    .line 204
    iget v6, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 205
    .line 206
    invoke-virtual {v0}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i1()Z

    .line 207
    .line 208
    .line 209
    move-result v7

    .line 210
    iget-object v8, v1, Lcom/google/android/material/carousel/c;->a:Lcom/google/android/material/carousel/b;

    .line 211
    .line 212
    new-instance v9, Ljava/util/HashMap;

    .line 213
    .line 214
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 215
    .line 216
    .line 217
    move v10, v2

    .line 218
    move v11, v10

    .line 219
    :goto_a
    const/4 v12, -0x1

    .line 220
    iget v13, v8, Lcom/google/android/material/carousel/b;->a:F

    .line 221
    .line 222
    if-ge v10, v3, :cond_11

    .line 223
    .line 224
    if-eqz v7, :cond_d

    .line 225
    .line 226
    sub-int v14, v3, v10

    .line 227
    .line 228
    sub-int/2addr v14, v4

    .line 229
    goto :goto_b

    .line 230
    :cond_d
    move v14, v10

    .line 231
    :goto_b
    int-to-float v15, v14

    .line 232
    mul-float/2addr v15, v13

    .line 233
    if-eqz v7, :cond_e

    .line 234
    .line 235
    goto :goto_c

    .line 236
    :cond_e
    move v12, v4

    .line 237
    :goto_c
    int-to-float v12, v12

    .line 238
    mul-float/2addr v15, v12

    .line 239
    int-to-float v12, v6

    .line 240
    iget v13, v1, Lcom/google/android/material/carousel/c;->g:F

    .line 241
    .line 242
    sub-float/2addr v12, v13

    .line 243
    cmpl-float v12, v15, v12

    .line 244
    .line 245
    iget-object v13, v1, Lcom/google/android/material/carousel/c;->c:Ljava/util/List;

    .line 246
    .line 247
    if-gtz v12, :cond_f

    .line 248
    .line 249
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 250
    .line 251
    .line 252
    move-result v12

    .line 253
    sub-int v12, v3, v12

    .line 254
    .line 255
    if-lt v10, v12, :cond_10

    .line 256
    .line 257
    :cond_f
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 262
    .line 263
    .line 264
    move-result v14

    .line 265
    sub-int/2addr v14, v4

    .line 266
    invoke-static {v11, v2, v14}, LBd/c;->f(III)I

    .line 267
    .line 268
    .line 269
    move-result v14

    .line 270
    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v13

    .line 274
    check-cast v13, Lcom/google/android/material/carousel/b;

    .line 275
    .line 276
    invoke-virtual {v9, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    add-int/lit8 v11, v11, 0x1

    .line 280
    .line 281
    :cond_10
    add-int/lit8 v10, v10, 0x1

    .line 282
    .line 283
    goto :goto_a

    .line 284
    :cond_11
    add-int/lit8 v6, v3, -0x1

    .line 285
    .line 286
    move v8, v2

    .line 287
    :goto_d
    if-ltz v6, :cond_16

    .line 288
    .line 289
    if-eqz v7, :cond_12

    .line 290
    .line 291
    sub-int v10, v3, v6

    .line 292
    .line 293
    sub-int/2addr v10, v4

    .line 294
    goto :goto_e

    .line 295
    :cond_12
    move v10, v6

    .line 296
    :goto_e
    int-to-float v11, v10

    .line 297
    mul-float/2addr v11, v13

    .line 298
    if-eqz v7, :cond_13

    .line 299
    .line 300
    move v14, v12

    .line 301
    goto :goto_f

    .line 302
    :cond_13
    move v14, v4

    .line 303
    :goto_f
    int-to-float v14, v14

    .line 304
    mul-float/2addr v11, v14

    .line 305
    int-to-float v14, v5

    .line 306
    iget v15, v1, Lcom/google/android/material/carousel/c;->f:F

    .line 307
    .line 308
    add-float/2addr v14, v15

    .line 309
    cmpg-float v11, v11, v14

    .line 310
    .line 311
    iget-object v14, v1, Lcom/google/android/material/carousel/c;->b:Ljava/util/List;

    .line 312
    .line 313
    if-ltz v11, :cond_14

    .line 314
    .line 315
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 316
    .line 317
    .line 318
    move-result v11

    .line 319
    if-ge v6, v11, :cond_15

    .line 320
    .line 321
    :cond_14
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object v10

    .line 325
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 326
    .line 327
    .line 328
    move-result v11

    .line 329
    sub-int/2addr v11, v4

    .line 330
    invoke-static {v8, v2, v11}, LBd/c;->f(III)I

    .line 331
    .line 332
    .line 333
    move-result v11

    .line 334
    invoke-interface {v14, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v11

    .line 338
    check-cast v11, Lcom/google/android/material/carousel/b;

    .line 339
    .line 340
    invoke-virtual {v9, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    add-int/lit8 v8, v8, 0x1

    .line 344
    .line 345
    :cond_15
    add-int/lit8 v6, v6, -0x1

    .line 346
    .line 347
    goto :goto_d

    .line 348
    :cond_16
    iput-object v9, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Z:Ljava/util/HashMap;

    .line 349
    .line 350
    iget v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->d0:I

    .line 351
    .line 352
    if-eq v1, v12, :cond_17

    .line 353
    .line 354
    invoke-virtual {v0, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->d1(I)Lcom/google/android/material/carousel/b;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    invoke-virtual {v0, v1, v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->e1(ILcom/google/android/material/carousel/b;)I

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    iput v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 363
    .line 364
    :cond_17
    iget v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 365
    .line 366
    iget v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 367
    .line 368
    iget v4, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 369
    .line 370
    if-ge v1, v3, :cond_18

    .line 371
    .line 372
    sub-int/2addr v3, v1

    .line 373
    goto :goto_10

    .line 374
    :cond_18
    if-le v1, v4, :cond_19

    .line 375
    .line 376
    sub-int v3, v4, v1

    .line 377
    .line 378
    goto :goto_10

    .line 379
    :cond_19
    move v3, v2

    .line 380
    :goto_10
    add-int/2addr v3, v1

    .line 381
    iput v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 382
    .line 383
    iget v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 384
    .line 385
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 386
    .line 387
    .line 388
    move-result v3

    .line 389
    invoke-static {v1, v2, v3}, LBd/c;->f(III)I

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    iput v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 394
    .line 395
    iget-object v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 396
    .line 397
    invoke-virtual {v0, v1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->r1(Lcom/google/android/material/carousel/c;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual/range {p0 .. p1}, Landroidx/recyclerview/widget/RecyclerView$n;->D(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual/range {p0 .. p2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->a1(Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 407
    .line 408
    .line 409
    move-result v1

    .line 410
    iput v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->c0:I

    .line 411
    .line 412
    return-void

    .line 413
    :cond_1a
    :goto_11
    invoke-virtual/range {p0 .. p1}, Landroidx/recyclerview/widget/RecyclerView$n;->A0(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 414
    .line 415
    .line 416
    iput v2, v0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 417
    .line 418
    return-void
.end method

.method public final u0(Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    iput v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Y:I

    .line 20
    .line 21
    return-void
.end method

.method public final x(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-gt v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->W:Lcom/google/android/material/carousel/c;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/google/android/material/carousel/c;->a:Lcom/google/android/material/carousel/b;

    .line 22
    .line 23
    iget v0, v0, Lcom/google/android/material/carousel/b;->a:F

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/google/android/material/carousel/CarouselLayoutManager;->z(Landroidx/recyclerview/widget/RecyclerView$z;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    int-to-float p1, p1

    .line 30
    div-float/2addr v0, p1

    .line 31
    iget p0, p0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 32
    .line 33
    int-to-float p0, p0

    .line 34
    mul-float/2addr p0, v0

    .line 35
    float-to-int p0, p0

    .line 36
    return p0

    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method public final y(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->M:I

    .line 2
    .line 3
    return p0
.end method

.method public final z(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 0

    .line 1
    iget p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->T:I

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager;->Q:I

    .line 4
    .line 5
    sub-int/2addr p1, p0

    .line 6
    return p1
.end method
