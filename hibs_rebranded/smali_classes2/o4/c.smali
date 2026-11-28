.class public abstract Lo4/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ln4/f;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:F

.field public g:F

.field public h:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xf

    .line 5
    .line 6
    iput v0, p0, Lo4/c;->d:I

    .line 7
    .line 8
    const/16 v0, 0xa

    .line 9
    .line 10
    iput v0, p0, Lo4/c;->e:I

    .line 11
    .line 12
    const/high16 v0, 0x42c80000    # 100.0f

    .line 13
    .line 14
    iput v0, p0, Lo4/c;->f:F

    .line 15
    .line 16
    const/high16 v0, 0x43480000    # 200.0f

    .line 17
    .line 18
    iput v0, p0, Lo4/c;->g:F

    .line 19
    .line 20
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 21
    .line 22
    const/high16 v1, -0x10000

    .line 23
    .line 24
    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lo4/c;->h:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public A(Landroid/view/View;I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lo4/c;->a:Ln4/f;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lo4/c;->r(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lo4/c;->a:Ln4/f;

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lo4/c;->t(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iput p2, p0, Lo4/c;->c:I

    .line 16
    .line 17
    iget-object p2, p0, Lo4/c;->a:Ln4/f;

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    invoke-interface {p2, v2}, Ln4/f;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return v0
.end method

.method public B(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;IIIIZLo4/c;)Z
    .locals 2

    .line 1
    iget-object p5, p0, Lo4/c;->a:Ln4/f;

    .line 2
    .line 3
    invoke-virtual {p0, p5}, Lo4/c;->q(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p5

    .line 7
    const/4 p6, 0x0

    .line 8
    if-nez p5, :cond_0

    .line 9
    .line 10
    return p6

    .line 11
    :cond_0
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 12
    .line 13
    .line 14
    move-result-object p5

    .line 15
    check-cast p5, Lh4/a;

    .line 16
    .line 17
    invoke-virtual {p5, p4}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lo4/c;->a:Ln4/f;

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Lo4/c;->t(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lo4/c;->s(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    :cond_1
    if-nez p7, :cond_3

    .line 36
    .line 37
    :cond_2
    return p6

    .line 38
    :cond_3
    if-eqz v1, :cond_4

    .line 39
    .line 40
    iget-object p3, p0, Lo4/c;->a:Ln4/f;

    .line 41
    .line 42
    invoke-virtual {p8, p1, p2, p3}, Lo4/c;->g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Ln4/f;)Ln4/f;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p5, p4, p1}, Lh4/a;->d(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    iget-object p2, p0, Lo4/c;->a:Ln4/f;

    .line 51
    .line 52
    invoke-virtual {p5, p4, p2}, Lh4/a;->d(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lh4/a;

    .line 60
    .line 61
    invoke-virtual {p1, p3}, Lh4/a;->z(I)V

    .line 62
    .line 63
    .line 64
    :goto_0
    const/4 p1, 0x1

    .line 65
    return p1
.end method

.method public C(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;IIII)I
    .locals 0

    .line 1
    return p4
.end method

.method public D(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;IIII)I
    .locals 0

    .line 1
    return p6
.end method

.method public E(Landroidx/recyclerview/widget/RecyclerView;I)Z
    .locals 0

    .line 1
    iput p2, p0, Lo4/c;->b:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1
.end method

.method public F(Landroidx/recyclerview/widget/RecyclerView;IZ)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lh4/a;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p1, p2}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0, v1}, Lo4/c;->u(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    if-nez p3, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p1, p2}, Lh4/a;->z(I)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_2
    :goto_0
    return v0
.end method

.method public G(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public H(Li4/a;)V
    .locals 1
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Li4/a;->b()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Ln4/f;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Ln4/f;

    .line 10
    .line 11
    iput-object p1, p0, Lo4/c;->a:Ln4/f;

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string v0, "\u6570\u636e\u6e90\u5fc5\u987b\u5b9e\u73b0ItemData\u63a5\u53e3"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public a(Landroid/view/View;II)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    invoke-virtual {p0, p2, p3}, Lo4/c;->c(II)I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    if-gez p3, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lo4/c;->j()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    int-to-float p2, p2

    .line 16
    sub-float/2addr p1, p2

    .line 17
    invoke-virtual {p0}, Lo4/c;->j()F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    div-float/2addr p1, p2

    .line 22
    invoke-virtual {p0}, Lo4/c;->k()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    invoke-virtual {p0, p1, p2}, Lo4/c;->b(FI)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    neg-int p1, p1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    if-lez p3, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    sub-int/2addr p2, p1

    .line 39
    int-to-float p1, p2

    .line 40
    invoke-virtual {p0}, Lo4/c;->j()F

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    add-float/2addr p1, p2

    .line 45
    invoke-virtual {p0}, Lo4/c;->j()F

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    div-float/2addr p1, p2

    .line 50
    invoke-virtual {p0}, Lo4/c;->k()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-virtual {p0, p1, p2}, Lo4/c;->b(FI)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 p1, 0x0

    .line 60
    :goto_0
    return p1
.end method

.method public b(FI)I
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpl-float v1, p1, v0

    .line 4
    .line 5
    if-lez v1, :cond_0

    .line 6
    .line 7
    const/high16 p1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    :cond_0
    int-to-float p2, p2

    .line 10
    mul-float p1, p1, p2

    .line 11
    .line 12
    float-to-int p1, p1

    .line 13
    return p1
.end method

.method public c(II)I
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    invoke-virtual {p0}, Lo4/c;->j()F

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    cmpg-float v0, p1, v0

    .line 7
    .line 8
    if-gez v0, :cond_0

    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    return p1

    .line 12
    :cond_0
    int-to-float p2, p2

    .line 13
    invoke-virtual {p0}, Lo4/c;->j()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sub-float/2addr p2, v0

    .line 18
    cmpl-float p1, p1, p2

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public d(II)I
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    invoke-virtual {p0}, Lo4/c;->o()F

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    cmpg-float v0, p1, v0

    .line 7
    .line 8
    if-gez v0, :cond_0

    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    return p1

    .line 12
    :cond_0
    int-to-float p2, p2

    .line 13
    invoke-virtual {p0}, Lo4/c;->o()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sub-float/2addr p2, v0

    .line 18
    cmpl-float p1, p1, p2

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public e(Landroid/view/View;II)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p0, p3, p2}, Lo4/c;->d(II)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-gez p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lo4/c;->o()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    int-to-float p2, p3

    .line 16
    sub-float/2addr p1, p2

    .line 17
    invoke-virtual {p0}, Lo4/c;->o()F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    div-float/2addr p1, p2

    .line 22
    invoke-virtual {p0}, Lo4/c;->p()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    invoke-virtual {p0, p1, p2}, Lo4/c;->b(FI)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    neg-int p1, p1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    if-lez p2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    sub-int/2addr p3, p1

    .line 39
    int-to-float p1, p3

    .line 40
    invoke-virtual {p0}, Lo4/c;->o()F

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    add-float/2addr p1, p2

    .line 45
    invoke-virtual {p0}, Lo4/c;->o()F

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    div-float/2addr p1, p2

    .line 50
    invoke-virtual {p0}, Lo4/c;->p()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-virtual {p0, p1, p2}, Lo4/c;->b(FI)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 p1, 0x0

    .line 60
    :goto_0
    return p1
.end method

.method public f(Landroidx/recyclerview/widget/RecyclerView;I)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lh4/a;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-virtual {p1, p2}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lo4/c;->u(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Ln4/f;)Ln4/f;
    .locals 0

    .line 1
    return-object p3
.end method

.method public h()Ln4/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/c;->a:Ln4/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/c;->h:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()F
    .locals 2

    .line 1
    iget v0, p0, Lo4/c;->f:F

    .line 2
    .line 3
    invoke-virtual {p0}, Lo4/c;->n()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    return v0
.end method

.method public k()I
    .locals 2

    .line 1
    iget v0, p0, Lo4/c;->d:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-virtual {p0}, Lo4/c;->n()F

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    div-float/2addr v0, v1

    .line 9
    float-to-int v0, v0

    .line 10
    return v0
.end method

.method public l(Ljava/lang/Object;)Ln4/g;
    .locals 1

    .line 1
    instance-of v0, p1, Ln4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ln4/g;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method

.method public m()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    return v0
.end method

.method public n()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    return v0
.end method

.method public o()F
    .locals 2

    .line 1
    iget v0, p0, Lo4/c;->g:F

    .line 2
    .line 3
    invoke-virtual {p0}, Lo4/c;->n()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    return v0
.end method

.method public p()I
    .locals 2

    .line 1
    iget v0, p0, Lo4/c;->e:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-virtual {p0}, Lo4/c;->n()F

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    div-float/2addr v0, v1

    .line 9
    float-to-int v0, v0

    .line 10
    return v0
.end method

.method public final q(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo4/c;->l(Ljava/lang/Object;)Ln4/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ln4/g;->isCanChangeRecycler()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    :goto_1
    return p1
.end method

.method public final r(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo4/c;->l(Ljava/lang/Object;)Ln4/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ln4/g;->isCanDrag()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    :goto_1
    return p1
.end method

.method public final s(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo4/c;->l(Ljava/lang/Object;)Ln4/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ln4/g;->isCanMove()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    :goto_1
    return p1
.end method

.method public final t(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo4/c;->l(Ljava/lang/Object;)Ln4/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ln4/g;->isCanReDrag()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    :goto_1
    return p1
.end method

.method public final u(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo4/c;->l(Ljava/lang/Object;)Ln4/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Ln4/g;->isCanSlideRemove()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public v(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lo4/c;->a:Ln4/f;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-interface {p1, p3}, Ln4/f;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2, p4}, Landroidx/recyclerview/widget/RecyclerView;->findViewHolderForAdapterPosition(I)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public w()V
    .locals 0

    .line 1
    return-void
.end method

.method public x(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x3f733333    # 0.95f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleY(F)V

    .line 8
    .line 9
    .line 10
    const/high16 v0, 0x3f800000    # 1.0f

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public y(Landroidx/recyclerview/widget/RecyclerView;III)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lh4/a;

    .line 6
    .line 7
    invoke-virtual {p1, p3}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-virtual {p0, p4}, Lo4/c;->s(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p4

    .line 15
    if-eqz p4, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1, p3}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    invoke-virtual {p0, p4}, Lo4/c;->t(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p4

    .line 25
    if-eqz p4, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p1, p2, p3}, Lh4/a;->t(II)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public z(Landroidx/recyclerview/widget/RecyclerView;III)I
    .locals 0

    .line 1
    return p3
.end method
