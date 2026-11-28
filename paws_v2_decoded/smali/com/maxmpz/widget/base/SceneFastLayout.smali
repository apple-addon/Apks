.class public Lcom/maxmpz/widget/base/SceneFastLayout;
.super Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;
.source "_"

# interfaces
.implements Lׅ/u81;
.implements Lׅ/dm1;


# instance fields
.field public final u:Lׅ/rm1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    new-instance p1, Lׅ/rm1;

    invoke-direct {p1, p0, p2}, Lׅ/rm1;-><init>(Landroid/view/ViewGroup;Landroid/util/AttributeSet;)V

    iput-object p1, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    return-void
.end method


# virtual methods
.method public final J(Landroid/view/View;Lׅ/t81;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/rm1;->J(Landroid/view/View;Lׅ/t81;Landroid/util/AttributeSet;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final X0(Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;)Lׅ/nm1;
    .locals 8

    .line 1
    new-instance v0, Lׅ/nm1;

    .line 2
    .line 3
    const/4 v3, -0x1

    .line 4
    const/4 v4, 0x0

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v1, p1

    .line 8
    move v5, p2

    .line 9
    move-object v2, p3

    .line 10
    invoke-direct/range {v0 .. v7}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, v1, v0, p1, v5}, Lcom/maxmpz/widget/base/SceneFastLayout;->J(Landroid/view/View;Lׅ/t81;Landroid/util/AttributeSet;I)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final Y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/rm1;->e:Z

    .line 4
    .line 5
    return v0
.end method

.method public final addFocusables(Ljava/util/ArrayList;II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->A(Landroid/view/View;Z)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addFocusables(Ljava/util/ArrayList;II)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final hasFocusable()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->hasFocusable()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->A(Landroid/view/View;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/rm1;->i:Z

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    iget v1, v0, Lׅ/rm1;->B:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v1, v2, :cond_0

    .line 11
    .line 12
    iget v0, v0, Lׅ/rm1;->f:I

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/base/FastLayout;->onLayout(ZIIII)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final requestLayout()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, v0, Lׅ/rm1;->B:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    if-eq v1, v3, :cond_0

    .line 12
    .line 13
    iget v1, v0, Lׅ/rm1;->f:I

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    :cond_0
    iput-boolean v3, v0, Lׅ/rm1;->g:Z

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->requestLayout()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
