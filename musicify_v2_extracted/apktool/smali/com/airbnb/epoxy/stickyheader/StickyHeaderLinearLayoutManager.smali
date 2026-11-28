.class public final Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;
.super Landroidx/recyclerview/widget/LinearLayoutManager;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$a;,
        Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;",
        "Landroidx/recyclerview/widget/LinearLayoutManager;",
        "a",
        "b",
        "epoxy-adapter_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public h0:Lcom/airbnb/epoxy/f;

.field public i0:F

.field public final j0:Ljava/util/ArrayList;

.field public final k0:Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$a;

.field public l0:Landroid/view/View;

.field public m0:I

.field public n0:I

.field public o0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->j0:Ljava/util/ArrayList;

    .line 11
    .line 12
    new-instance p1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$a;

    .line 13
    .line 14
    invoke-direct {p1, p0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$a;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->k0:Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$a;

    .line 18
    .line 19
    const/4 p1, -0x1

    .line 20
    iput p1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->m0:I

    .line 21
    .line 22
    iput p1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->n0:I

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic A1(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;I)Landroid/graphics/PointF;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->a(I)Landroid/graphics/PointF;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final B1(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;I)I
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->j0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-gt v1, v0, :cond_2

    .line 11
    .line 12
    add-int v2, v1, v0

    .line 13
    .line 14
    div-int/lit8 v2, v2, 0x2

    .line 15
    .line 16
    if-lez v2, :cond_0

    .line 17
    .line 18
    add-int/lit8 v3, v2, -0x1

    .line 19
    .line 20
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-lt v4, p1, :cond_0

    .line 31
    .line 32
    move v0, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-ge v1, p1, :cond_1

    .line 45
    .line 46
    add-int/lit8 v1, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return v2

    .line 50
    :cond_2
    const/4 p0, -0x1

    .line 51
    return p0
.end method

.method public static final synthetic C1(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/LinearLayoutManager;->i0(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D1(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->t0(Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E1(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->G0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic F1(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->I0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final A(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$g;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$g;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final B(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$h;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$h;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final C(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$i;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$i;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final G0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "recycler"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$l;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$l;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p3, 0x0

    .line 29
    invoke-virtual {p0, p2, p3}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->M1(Landroidx/recyclerview/widget/RecyclerView$u;Z)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return p1
.end method

.method public final G1(I)I
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->j0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-gt v1, v0, :cond_2

    .line 11
    .line 12
    add-int v2, v1, v0

    .line 13
    .line 14
    div-int/lit8 v2, v2, 0x2

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-le v3, p1, :cond_0

    .line 27
    .line 28
    add-int/lit8 v0, v2, -0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Number;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-ge v1, p1, :cond_1

    .line 42
    .line 43
    add-int/lit8 v1, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return v2

    .line 47
    :cond_2
    const/4 p0, -0x1

    .line 48
    return p0
.end method

.method public final H0(I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->u1(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final H1(I)I
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->j0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-gt v1, v0, :cond_2

    .line 11
    .line 12
    add-int v2, v1, v0

    .line 13
    .line 14
    div-int/lit8 v2, v2, 0x2

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-le v3, p1, :cond_0

    .line 27
    .line 28
    add-int/lit8 v0, v2, -0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/lit8 v1, v1, -0x1

    .line 36
    .line 37
    if-ge v2, v1, :cond_1

    .line 38
    .line 39
    add-int/lit8 v1, v2, 0x1

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/Number;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-gt v3, p1, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    return v2

    .line 55
    :cond_2
    const/4 p0, -0x1

    .line 56
    return p0
.end method

.method public final I0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "recycler"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$m;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$m;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p3, 0x0

    .line 29
    invoke-virtual {p0, p2, p3}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->M1(Landroidx/recyclerview/widget/RecyclerView$u;Z)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return p1
.end method

.method public final I1(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->c0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->M:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v1, p0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingRight()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    sub-int/2addr v1, p0

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {p1, v0, v2, v1, p0}, Landroid/view/View;->layout(IIII)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingTop()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iget v3, p0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingBottom()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    sub-int/2addr v3, p0

    .line 44
    invoke-virtual {p1, v2, v0, v1, v3}, Landroid/view/View;->layout(IIII)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final J1(Loi/a;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/a<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$n;->a:Landroidx/recyclerview/widget/f;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/f;->j(Landroid/view/View;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$n;->a:Landroidx/recyclerview/widget/f;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/f;->c(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    invoke-virtual {p0, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->p(Landroid/view/View;I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-object p1
.end method

.method public final K1(Landroidx/recyclerview/widget/RecyclerView$u;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->m0:I

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->h0:Lcom/airbnb/epoxy/f;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lcom/airbnb/epoxy/f;->G(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-static {v0}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget v2, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 31
    .line 32
    and-int/lit16 v2, v2, -0x81

    .line 33
    .line 34
    iput v2, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 35
    .line 36
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->o()V

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x4

    .line 40
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->D0(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$u;->j(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void
.end method

.method public final L1(Landroidx/recyclerview/widget/RecyclerView$f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$f<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->h0:Lcom/airbnb/epoxy/f;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->k0:Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    instance-of v0, p1, Lcom/airbnb/epoxy/f;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    check-cast p1, Lcom/airbnb/epoxy/f;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->h0:Lcom/airbnb/epoxy/f;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {v1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$a;->a()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    const/4 p1, 0x0

    .line 28
    iput-object p1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->h0:Lcom/airbnb/epoxy/f;

    .line 29
    .line 30
    iget-object p0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->j0:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final M1(Landroidx/recyclerview/widget/RecyclerView$u;Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->j0:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-lez v3, :cond_2a

    .line 16
    .line 17
    if-lez v4, :cond_2a

    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    move v5, v7

    .line 21
    :goto_0
    const/4 v8, 0x1

    .line 22
    const/4 v9, 0x0

    .line 23
    const/4 v10, 0x0

    .line 24
    const/4 v11, -0x1

    .line 25
    if-ge v5, v4, :cond_4

    .line 26
    .line 27
    invoke-virtual {v0, v5}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 35
    .line 36
    .line 37
    move-result-object v12

    .line 38
    const-string v13, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams"

    .line 39
    .line 40
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast v12, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 44
    .line 45
    iget-object v13, v12, Landroidx/recyclerview/widget/RecyclerView$o;->a:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 46
    .line 47
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$D;->j()Z

    .line 48
    .line 49
    .line 50
    move-result v13

    .line 51
    if-nez v13, :cond_3

    .line 52
    .line 53
    iget-object v13, v12, Landroidx/recyclerview/widget/RecyclerView$o;->a:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 54
    .line 55
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$D;->h()Z

    .line 56
    .line 57
    .line 58
    move-result v13

    .line 59
    if-nez v13, :cond_3

    .line 60
    .line 61
    iget v13, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->M:I

    .line 62
    .line 63
    if-ne v13, v8, :cond_1

    .line 64
    .line 65
    iget-boolean v13, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 66
    .line 67
    if-eqz v13, :cond_0

    .line 68
    .line 69
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 70
    .line 71
    .line 72
    move-result v13

    .line 73
    int-to-float v13, v13

    .line 74
    invoke-virtual {v6}, Landroid/view/View;->getTranslationY()F

    .line 75
    .line 76
    .line 77
    move-result v14

    .line 78
    add-float/2addr v14, v13

    .line 79
    iget v13, v0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 80
    .line 81
    int-to-float v13, v13

    .line 82
    iget v15, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->i0:F

    .line 83
    .line 84
    add-float/2addr v13, v15

    .line 85
    cmpg-float v13, v14, v13

    .line 86
    .line 87
    if-gtz v13, :cond_3

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_0
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 91
    .line 92
    .line 93
    move-result v13

    .line 94
    int-to-float v13, v13

    .line 95
    invoke-virtual {v6}, Landroid/view/View;->getTranslationY()F

    .line 96
    .line 97
    .line 98
    move-result v14

    .line 99
    sub-float/2addr v13, v14

    .line 100
    iget v14, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->i0:F

    .line 101
    .line 102
    cmpl-float v13, v13, v14

    .line 103
    .line 104
    if-ltz v13, :cond_3

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    iget-boolean v13, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 108
    .line 109
    if-eqz v13, :cond_2

    .line 110
    .line 111
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    int-to-float v13, v13

    .line 116
    invoke-virtual {v6}, Landroid/view/View;->getTranslationX()F

    .line 117
    .line 118
    .line 119
    move-result v14

    .line 120
    add-float/2addr v14, v13

    .line 121
    iget v13, v0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 122
    .line 123
    int-to-float v13, v13

    .line 124
    add-float/2addr v13, v9

    .line 125
    cmpg-float v13, v14, v13

    .line 126
    .line 127
    if-gtz v13, :cond_3

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_2
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    int-to-float v13, v13

    .line 135
    invoke-virtual {v6}, Landroid/view/View;->getTranslationX()F

    .line 136
    .line 137
    .line 138
    move-result v14

    .line 139
    sub-float/2addr v13, v14

    .line 140
    cmpl-float v13, v13, v9

    .line 141
    .line 142
    if-ltz v13, :cond_3

    .line 143
    .line 144
    :goto_1
    iget-object v4, v12, Landroidx/recyclerview/widget/RecyclerView$o;->a:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 145
    .line 146
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    move v12, v4

    .line 151
    move v13, v5

    .line 152
    goto :goto_2

    .line 153
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 154
    .line 155
    goto/16 :goto_0

    .line 156
    .line 157
    :cond_4
    move-object v6, v10

    .line 158
    move v12, v11

    .line 159
    move v13, v12

    .line 160
    :goto_2
    if-eqz v6, :cond_2a

    .line 161
    .line 162
    if-eq v12, v11, :cond_2a

    .line 163
    .line 164
    invoke-virtual {v0, v12}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->H1(I)I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-eq v4, v11, :cond_5

    .line 169
    .line 170
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    check-cast v5, Ljava/lang/Number;

    .line 175
    .line 176
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    goto :goto_3

    .line 181
    :cond_5
    move v5, v11

    .line 182
    :goto_3
    add-int/2addr v4, v8

    .line 183
    if-le v3, v4, :cond_6

    .line 184
    .line 185
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    check-cast v2, Ljava/lang/Number;

    .line 190
    .line 191
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    move v14, v2

    .line 196
    goto :goto_4

    .line 197
    :cond_6
    move v14, v11

    .line 198
    :goto_4
    if-eq v5, v11, :cond_2a

    .line 199
    .line 200
    if-ne v5, v12, :cond_a

    .line 201
    .line 202
    iget v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->M:I

    .line 203
    .line 204
    if-ne v2, v8, :cond_8

    .line 205
    .line 206
    iget-boolean v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 207
    .line 208
    if-eqz v2, :cond_7

    .line 209
    .line 210
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    int-to-float v2, v2

    .line 215
    invoke-virtual {v6}, Landroid/view/View;->getTranslationY()F

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    sub-float/2addr v2, v3

    .line 220
    iget v3, v0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 221
    .line 222
    int-to-float v3, v3

    .line 223
    iget v4, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->i0:F

    .line 224
    .line 225
    add-float/2addr v3, v4

    .line 226
    cmpl-float v2, v2, v3

    .line 227
    .line 228
    if-lez v2, :cond_2a

    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_7
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    int-to-float v2, v2

    .line 236
    invoke-virtual {v6}, Landroid/view/View;->getTranslationY()F

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    add-float/2addr v3, v2

    .line 241
    iget v2, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->i0:F

    .line 242
    .line 243
    cmpg-float v2, v3, v2

    .line 244
    .line 245
    if-gez v2, :cond_2a

    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_8
    iget-boolean v2, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 249
    .line 250
    if-eqz v2, :cond_9

    .line 251
    .line 252
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    int-to-float v2, v2

    .line 257
    invoke-virtual {v6}, Landroid/view/View;->getTranslationX()F

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    sub-float/2addr v2, v3

    .line 262
    iget v3, v0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 263
    .line 264
    int-to-float v3, v3

    .line 265
    add-float/2addr v3, v9

    .line 266
    cmpl-float v2, v2, v3

    .line 267
    .line 268
    if-lez v2, :cond_2a

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_9
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    int-to-float v2, v2

    .line 276
    invoke-virtual {v6}, Landroid/view/View;->getTranslationX()F

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    add-float/2addr v3, v2

    .line 281
    cmpg-float v2, v3, v9

    .line 282
    .line 283
    if-gez v2, :cond_2a

    .line 284
    .line 285
    :cond_a
    :goto_5
    add-int/lit8 v2, v5, 0x1

    .line 286
    .line 287
    if-eq v14, v2, :cond_2a

    .line 288
    .line 289
    iget-object v2, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 290
    .line 291
    if-eqz v2, :cond_c

    .line 292
    .line 293
    iget-object v3, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->h0:Lcom/airbnb/epoxy/f;

    .line 294
    .line 295
    if-eqz v3, :cond_b

    .line 296
    .line 297
    invoke-static {v2}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    iget v2, v2, Landroidx/recyclerview/widget/RecyclerView$D;->f:I

    .line 302
    .line 303
    invoke-virtual {v3, v5}, Lcom/airbnb/epoxy/f;->f(I)I

    .line 304
    .line 305
    .line 306
    move-result v3

    .line 307
    if-ne v2, v3, :cond_b

    .line 308
    .line 309
    goto :goto_6

    .line 310
    :cond_b
    invoke-virtual/range {p0 .. p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->K1(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 311
    .line 312
    .line 313
    :cond_c
    :goto_6
    iget-object v2, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 314
    .line 315
    if-nez v2, :cond_f

    .line 316
    .line 317
    invoke-virtual {v1, v5}, Landroidx/recyclerview/widget/RecyclerView$u;->e(I)Landroid/view/View;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    const-string v3, "recycler.getViewForPosition(position)"

    .line 322
    .line 323
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    iget-object v3, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->h0:Lcom/airbnb/epoxy/f;

    .line 327
    .line 328
    if-eqz v3, :cond_d

    .line 329
    .line 330
    invoke-virtual {v3, v2}, Lcom/airbnb/epoxy/f;->F(Landroid/view/View;)V

    .line 331
    .line 332
    .line 333
    :cond_d
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$n;->m(Landroid/view/View;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->I1(Landroid/view/View;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$n;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 344
    .line 345
    if-ne v3, v4, :cond_e

    .line 346
    .line 347
    invoke-virtual {v4, v2}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    if-eq v3, v11, :cond_e

    .line 352
    .line 353
    invoke-static {v2}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    const/16 v4, 0x80

    .line 358
    .line 359
    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 360
    .line 361
    .line 362
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$n;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 363
    .line 364
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView;->g:Landroidx/recyclerview/widget/J;

    .line 365
    .line 366
    invoke-virtual {v4, v3}, Landroidx/recyclerview/widget/J;->d(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 367
    .line 368
    .line 369
    iput-object v2, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 370
    .line 371
    iput v5, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->m0:I

    .line 372
    .line 373
    goto :goto_7

    .line 374
    :cond_e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 375
    .line 376
    new-instance v2, Ljava/lang/StringBuilder;

    .line 377
    .line 378
    const-string v3, "View should be fully attached to be ignored"

    .line 379
    .line 380
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$n;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 384
    .line 385
    invoke-static {v0, v2}, LH/a;->c(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    throw v1

    .line 393
    :cond_f
    :goto_7
    if-nez p2, :cond_10

    .line 394
    .line 395
    iget-object v2, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 396
    .line 397
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    invoke-static {v2}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-eq v2, v5, :cond_14

    .line 405
    .line 406
    :cond_10
    iget-object v15, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 407
    .line 408
    invoke-static {v15}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 412
    .line 413
    .line 414
    invoke-static {v15}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    iget-object v3, v1, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 419
    .line 420
    if-eqz v2, :cond_29

    .line 421
    .line 422
    iget-object v4, v3, Landroidx/recyclerview/widget/RecyclerView;->e:Landroidx/recyclerview/widget/a;

    .line 423
    .line 424
    invoke-virtual {v4, v5, v7}, Landroidx/recyclerview/widget/a;->f(II)I

    .line 425
    .line 426
    .line 427
    move-result v4

    .line 428
    if-ltz v4, :cond_28

    .line 429
    .line 430
    iget-object v6, v3, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 431
    .line 432
    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 433
    .line 434
    .line 435
    move-result v6

    .line 436
    if-ge v4, v6, :cond_28

    .line 437
    .line 438
    move-object/from16 v16, v3

    .line 439
    .line 440
    move v3, v4

    .line 441
    move v4, v5

    .line 442
    const-wide v5, 0x7fffffffffffffffL

    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    move-object/from16 p2, v16

    .line 448
    .line 449
    invoke-virtual/range {v1 .. v6}, Landroidx/recyclerview/widget/RecyclerView$u;->m(Landroidx/recyclerview/widget/RecyclerView$D;IIJ)Z

    .line 450
    .line 451
    .line 452
    iget-object v1, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 453
    .line 454
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 455
    .line 456
    .line 457
    move-result-object v3

    .line 458
    if-nez v3, :cond_11

    .line 459
    .line 460
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 465
    .line 466
    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 467
    .line 468
    .line 469
    goto :goto_8

    .line 470
    :cond_11
    move-object/from16 v5, p2

    .line 471
    .line 472
    invoke-virtual {v5, v3}, Landroidx/recyclerview/widget/RecyclerView;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 473
    .line 474
    .line 475
    move-result v6

    .line 476
    if-nez v6, :cond_12

    .line 477
    .line 478
    invoke-virtual {v5, v3}, Landroidx/recyclerview/widget/RecyclerView;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 483
    .line 484
    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 485
    .line 486
    .line 487
    goto :goto_8

    .line 488
    :cond_12
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 489
    .line 490
    :goto_8
    iput-boolean v8, v3, Landroidx/recyclerview/widget/RecyclerView$o;->c:Z

    .line 491
    .line 492
    iput-object v2, v3, Landroidx/recyclerview/widget/RecyclerView$o;->a:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 493
    .line 494
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    if-nez v1, :cond_13

    .line 499
    .line 500
    move v1, v8

    .line 501
    goto :goto_9

    .line 502
    :cond_13
    move v1, v7

    .line 503
    :goto_9
    iput-boolean v1, v3, Landroidx/recyclerview/widget/RecyclerView$o;->d:Z

    .line 504
    .line 505
    iput v4, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->m0:I

    .line 506
    .line 507
    invoke-virtual {v0, v15}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->I1(Landroid/view/View;)V

    .line 508
    .line 509
    .line 510
    iget v1, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->n0:I

    .line 511
    .line 512
    if-eq v1, v11, :cond_14

    .line 513
    .line 514
    invoke-virtual {v15}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    new-instance v2, Lq6/a;

    .line 519
    .line 520
    invoke-direct {v2, v15, v0}, Lq6/a;-><init>(Landroid/view/View;Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 524
    .line 525
    .line 526
    :cond_14
    iget-object v1, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 527
    .line 528
    if-eqz v1, :cond_2b

    .line 529
    .line 530
    if-eq v14, v11, :cond_15

    .line 531
    .line 532
    sub-int/2addr v14, v12

    .line 533
    add-int/2addr v14, v13

    .line 534
    invoke-virtual {v0, v14}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    iget-object v3, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 539
    .line 540
    if-ne v2, v3, :cond_16

    .line 541
    .line 542
    :cond_15
    move-object v2, v10

    .line 543
    :cond_16
    iget v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->M:I

    .line 544
    .line 545
    if-nez v3, :cond_1e

    .line 546
    .line 547
    iget-boolean v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 548
    .line 549
    if-eqz v3, :cond_17

    .line 550
    .line 551
    iget v3, v0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 552
    .line 553
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 554
    .line 555
    .line 556
    move-result v4

    .line 557
    sub-int/2addr v3, v4

    .line 558
    int-to-float v3, v3

    .line 559
    add-float/2addr v9, v3

    .line 560
    :cond_17
    if-eqz v2, :cond_1e

    .line 561
    .line 562
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    instance-of v4, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 567
    .line 568
    if-eqz v4, :cond_18

    .line 569
    .line 570
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 571
    .line 572
    goto :goto_a

    .line 573
    :cond_18
    move-object v3, v10

    .line 574
    :goto_a
    if-eqz v3, :cond_19

    .line 575
    .line 576
    iget v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 577
    .line 578
    goto :goto_b

    .line 579
    :cond_19
    move v3, v7

    .line 580
    :goto_b
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 581
    .line 582
    .line 583
    move-result-object v4

    .line 584
    instance-of v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 585
    .line 586
    if-eqz v5, :cond_1a

    .line 587
    .line 588
    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 589
    .line 590
    goto :goto_c

    .line 591
    :cond_1a
    move-object v4, v10

    .line 592
    :goto_c
    if-eqz v4, :cond_1b

    .line 593
    .line 594
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 595
    .line 596
    goto :goto_d

    .line 597
    :cond_1b
    move v4, v7

    .line 598
    :goto_d
    iget-boolean v5, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 599
    .line 600
    if-eqz v5, :cond_1d

    .line 601
    .line 602
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 603
    .line 604
    .line 605
    move-result v3

    .line 606
    add-int/2addr v3, v4

    .line 607
    int-to-float v3, v3

    .line 608
    cmpg-float v4, v3, v9

    .line 609
    .line 610
    if-gez v4, :cond_1c

    .line 611
    .line 612
    goto :goto_e

    .line 613
    :cond_1c
    move v9, v3

    .line 614
    goto :goto_e

    .line 615
    :cond_1d
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 616
    .line 617
    .line 618
    move-result v4

    .line 619
    sub-int/2addr v4, v3

    .line 620
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 621
    .line 622
    .line 623
    move-result v3

    .line 624
    sub-int/2addr v4, v3

    .line 625
    int-to-float v3, v4

    .line 626
    cmpl-float v4, v3, v9

    .line 627
    .line 628
    if-lez v4, :cond_1c

    .line 629
    .line 630
    :cond_1e
    :goto_e
    invoke-virtual {v1, v9}, Landroid/view/View;->setTranslationX(F)V

    .line 631
    .line 632
    .line 633
    iget v3, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->M:I

    .line 634
    .line 635
    if-ne v3, v8, :cond_26

    .line 636
    .line 637
    iget v3, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->i0:F

    .line 638
    .line 639
    iget-boolean v4, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 640
    .line 641
    if-eqz v4, :cond_1f

    .line 642
    .line 643
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView$n;->L:I

    .line 644
    .line 645
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 646
    .line 647
    .line 648
    move-result v5

    .line 649
    sub-int/2addr v4, v5

    .line 650
    int-to-float v4, v4

    .line 651
    add-float/2addr v3, v4

    .line 652
    :cond_1f
    if-eqz v2, :cond_27

    .line 653
    .line 654
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    instance-of v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 659
    .line 660
    if-eqz v5, :cond_20

    .line 661
    .line 662
    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 663
    .line 664
    goto :goto_f

    .line 665
    :cond_20
    move-object v4, v10

    .line 666
    :goto_f
    if-eqz v4, :cond_21

    .line 667
    .line 668
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 669
    .line 670
    goto :goto_10

    .line 671
    :cond_21
    move v4, v7

    .line 672
    :goto_10
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 673
    .line 674
    .line 675
    move-result-object v5

    .line 676
    instance-of v6, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 677
    .line 678
    if-eqz v6, :cond_22

    .line 679
    .line 680
    move-object v10, v5

    .line 681
    check-cast v10, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 682
    .line 683
    :cond_22
    if-eqz v10, :cond_23

    .line 684
    .line 685
    iget v7, v10, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 686
    .line 687
    :cond_23
    iget-boolean v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 688
    .line 689
    if-eqz v0, :cond_25

    .line 690
    .line 691
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 692
    .line 693
    .line 694
    move-result v0

    .line 695
    add-int/2addr v0, v4

    .line 696
    int-to-float v0, v0

    .line 697
    cmpg-float v2, v0, v3

    .line 698
    .line 699
    if-gez v2, :cond_24

    .line 700
    .line 701
    goto :goto_11

    .line 702
    :cond_24
    move v3, v0

    .line 703
    goto :goto_11

    .line 704
    :cond_25
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 705
    .line 706
    .line 707
    move-result v0

    .line 708
    sub-int/2addr v0, v7

    .line 709
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 710
    .line 711
    .line 712
    move-result v2

    .line 713
    sub-int/2addr v0, v2

    .line 714
    int-to-float v0, v0

    .line 715
    cmpl-float v2, v0, v3

    .line 716
    .line 717
    if-lez v2, :cond_24

    .line 718
    .line 719
    goto :goto_11

    .line 720
    :cond_26
    iget v3, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->i0:F

    .line 721
    .line 722
    :cond_27
    :goto_11
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 723
    .line 724
    .line 725
    return-void

    .line 726
    :cond_28
    move/from16 v17, v5

    .line 727
    .line 728
    move-object v5, v3

    .line 729
    move v3, v4

    .line 730
    move/from16 v4, v17

    .line 731
    .line 732
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 733
    .line 734
    const-string v1, "Inconsistency detected. Invalid item position "

    .line 735
    .line 736
    const-string v2, "(offset:"

    .line 737
    .line 738
    const-string v6, ").state:"

    .line 739
    .line 740
    invoke-static {v1, v4, v2, v3, v6}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 741
    .line 742
    .line 743
    move-result-object v1

    .line 744
    iget-object v2, v5, Landroidx/recyclerview/widget/RecyclerView;->K0:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 745
    .line 746
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 747
    .line 748
    .line 749
    move-result v2

    .line 750
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 751
    .line 752
    .line 753
    invoke-virtual {v5}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v2

    .line 757
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 758
    .line 759
    .line 760
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v1

    .line 764
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 765
    .line 766
    .line 767
    throw v0

    .line 768
    :cond_29
    move-object v5, v3

    .line 769
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 770
    .line 771
    new-instance v1, Ljava/lang/StringBuilder;

    .line 772
    .line 773
    const-string v2, "The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter"

    .line 774
    .line 775
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 776
    .line 777
    .line 778
    invoke-static {v5, v1}, LH/a;->c(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 779
    .line 780
    .line 781
    move-result-object v1

    .line 782
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 783
    .line 784
    .line 785
    throw v0

    .line 786
    :cond_2a
    iget-object v1, v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 787
    .line 788
    if-eqz v1, :cond_2b

    .line 789
    .line 790
    invoke-virtual/range {p0 .. p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->K1(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 791
    .line 792
    .line 793
    :cond_2b
    return-void
.end method

.method public final a(I)Landroid/graphics/PointF;
    .locals 1

    .line 1
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$f;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroid/graphics/PointF;

    .line 11
    .line 12
    return-object p0
.end method

.method public final f0(Landroidx/recyclerview/widget/RecyclerView$f;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->L1(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g0(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->L1(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final i0(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)Landroid/view/View;
    .locals 7

    .line 1
    const-string v0, "recycler"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$j;

    .line 12
    .line 13
    move-object v2, p0

    .line 14
    move-object v3, p1

    .line 15
    move v4, p2

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    invoke-direct/range {v1 .. v6}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$j;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Landroid/view/View;

    .line 26
    .line 27
    return-object p0
.end method

.method public final t0(Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 1

    .line 1
    const-string v0, "recycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$k;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$k;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    iget-boolean p2, p2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 20
    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->M1(Landroidx/recyclerview/widget/RecyclerView$u;Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final u1(II)V
    .locals 5

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->n0:I

    .line 3
    .line 4
    const/high16 v1, -0x80000000

    .line 5
    .line 6
    iput v1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->o0:I

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->H1(I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eq v2, v0, :cond_4

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->G1(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eq v3, v0, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    add-int/lit8 v3, p1, -0x1

    .line 22
    .line 23
    invoke-virtual {p0, v3}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->G1(I)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eq v4, v0, :cond_1

    .line 28
    .line 29
    invoke-super {p0, v3, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iget v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->m0:I

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->G1(I)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ne v2, v0, :cond_3

    .line 44
    .line 45
    if-eq p2, v1, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 p2, 0x0

    .line 49
    :goto_0
    iget-object v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->l0:Landroid/view/View;

    .line 50
    .line 51
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    add-int/2addr v0, p2

    .line 59
    invoke-super {p0, p1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_3
    iput p1, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->n0:I

    .line 64
    .line 65
    iput p2, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->o0:I

    .line 66
    .line 67
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_4
    :goto_1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final v0(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$b;

    .line 7
    .line 8
    iget v0, p1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$b;->b:I

    .line 9
    .line 10
    iput v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->n0:I

    .line 11
    .line 12
    iget v0, p1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$b;->c:I

    .line 13
    .line 14
    iput v0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->o0:I

    .line 15
    .line 16
    iget-object p1, p1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$b;->a:Landroid/os/Parcelable;

    .line 17
    .line 18
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->v0(Landroid/os/Parcelable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final w0()Landroid/os/Parcelable;
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->w0()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$b;

    .line 6
    .line 7
    iget v2, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->n0:I

    .line 8
    .line 9
    iget p0, p0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->o0:I

    .line 10
    .line 11
    invoke-direct {v1, v0, v2, p0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$b;-><init>(Landroid/os/Parcelable;II)V

    .line 12
    .line 13
    .line 14
    return-object v1
.end method

.method public final x(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$c;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$c;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final y(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$d;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$d;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final z(Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$e;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager$e;-><init>(Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->J1(Loi/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method
