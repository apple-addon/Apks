.class public final Lcom/airbnb/epoxy/s;
.super Lcom/airbnb/epoxy/f;
.source "MusicApp"


# static fields
.field public static final n:Lcom/airbnb/epoxy/s$a;


# instance fields
.field public final i:Lcom/airbnb/epoxy/a0;

.field public final j:Lcom/airbnb/epoxy/e;

.field public final k:Lcom/airbnb/epoxy/r;

.field public l:I

.field public final m:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/airbnb/epoxy/s$a;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/recyclerview/widget/m$e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/airbnb/epoxy/s;->n:Lcom/airbnb/epoxy/s$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/airbnb/epoxy/r;Landroid/os/Handler;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/airbnb/epoxy/a0;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/airbnb/epoxy/s;->i:Lcom/airbnb/epoxy/a0;

    .line 10
    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/airbnb/epoxy/s;->m:Ljava/util/ArrayList;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 19
    .line 20
    new-instance p1, Lcom/airbnb/epoxy/e;

    .line 21
    .line 22
    sget-object v1, Lcom/airbnb/epoxy/s;->n:Lcom/airbnb/epoxy/s$a;

    .line 23
    .line 24
    invoke-direct {p1, p2, p0, v1}, Lcom/airbnb/epoxy/e;-><init>(Landroid/os/Handler;Lcom/airbnb/epoxy/s;Lcom/airbnb/epoxy/s$a;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/RuntimeException;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onExceptionSwallowed(Ljava/lang/RuntimeException;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final C(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/r;->onModelUnbound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final D(Lcom/airbnb/epoxy/J;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/f;->D(Lcom/airbnb/epoxy/J;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/r;->onViewAttachedToWindow(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final E(Lcom/airbnb/epoxy/J;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/f;->E(Lcom/airbnb/epoxy/J;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/r;->onViewDetachedFromWindow(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final F(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->setupStickyHeaderView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final G(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->teardownStickyHeaderView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final H()Lcom/airbnb/epoxy/w;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 11
    .line 12
    return-object p0
.end method

.method public final I(Lcom/airbnb/epoxy/w;)I
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 13
    .line 14
    iget-object v2, v2, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/airbnb/epoxy/w;

    .line 21
    .line 22
    iget-wide v2, v2, Lcom/airbnb/epoxy/w;->a:J

    .line 23
    .line 24
    iget-wide v4, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 25
    .line 26
    cmp-long v2, v2, v4

    .line 27
    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    return v1

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p0, -0x1

    .line 35
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/airbnb/epoxy/s;->l:I

    .line 2
    .line 3
    return p0
.end method

.method public final k(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onAttachedToRecyclerViewInternal(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/f;->o(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onDetachedFromRecyclerViewInternal(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final bridge synthetic q(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/s;->D(Lcom/airbnb/epoxy/J;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic r(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/s;->E(Lcom/airbnb/epoxy/J;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final w()Lcom/airbnb/epoxy/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 4
    .line 5
    return-object p0
.end method

.method public final z(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->isStickyHeader(I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
