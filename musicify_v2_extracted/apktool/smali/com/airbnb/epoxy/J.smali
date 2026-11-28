.class public final Lcom/airbnb/epoxy/J;
.super Landroidx/recyclerview/widget/RecyclerView$D;
.source "MusicApp"


# instance fields
.field public u:Lcom/airbnb/epoxy/w;

.field public v:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public w:Lcom/airbnb/epoxy/u;

.field public final x:Lcom/airbnb/epoxy/m0$b;

.field public y:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;Landroid/view/View;Z)V
    .locals 1

    .line 1
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$D;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/J;->y:Landroid/view/ViewGroup;

    .line 5
    .line 6
    if-eqz p3, :cond_1

    .line 7
    .line 8
    new-instance p1, Lcom/airbnb/epoxy/m0$b;

    .line 9
    .line 10
    invoke-direct {p1}, Lcom/airbnb/epoxy/m0$b;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/airbnb/epoxy/J;->x:Lcom/airbnb/epoxy/m0$b;

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    const/4 v0, -0x1

    .line 24
    if-ne p3, v0, :cond_0

    .line 25
    .line 26
    const p3, 0x7f0a0b58

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p3}, Landroid/view/View;->setId(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p2, p1}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p0}, Landroid/view/View;->setId(I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method


# virtual methods
.method public final s()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "This holder is not currently bound."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final t(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Lcom/airbnb/epoxy/w<",
            "*>;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p3, p0, Lcom/airbnb/epoxy/J;->v:Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    instance-of v0, p1, Lcom/airbnb/epoxy/D;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lcom/airbnb/epoxy/D;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/airbnb/epoxy/J;->y:Landroid/view/ViewGroup;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/D;->D(Landroid/view/ViewGroup;)Lcom/airbnb/epoxy/u;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 21
    .line 22
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/u;->a(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lcom/airbnb/epoxy/J;->y:Landroid/view/ViewGroup;

    .line 29
    .line 30
    instance-of v0, p1, Lcom/airbnb/epoxy/N;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    move-object v0, p1

    .line 35
    check-cast v0, Lcom/airbnb/epoxy/N;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v0, p4, v1}, Lcom/airbnb/epoxy/N;->c(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-virtual {p1, p2, p3}, Lcom/airbnb/epoxy/w;->h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-eqz p2, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/w;->i(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p1, p3, p2}, Lcom/airbnb/epoxy/w;->j(Ljava/util/List;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    instance-of p2, p1, Lcom/airbnb/epoxy/N;

    .line 79
    .line 80
    if-eqz p2, :cond_4

    .line 81
    .line 82
    move-object p2, p1

    .line 83
    check-cast p2, Lcom/airbnb/epoxy/N;

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-interface {p2, p4, p3}, Lcom/airbnb/epoxy/N;->b(ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    iput-object p1, p0, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 93
    .line 94
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "EpoxyViewHolder{epoxyModel="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", view="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", super="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-super {p0}, Landroidx/recyclerview/widget/RecyclerView$D;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const/16 v1, 0x7d

    .line 33
    .line 34
    invoke-static {v0, p0, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public final u()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 7
    .line 8
    return-object p0
.end method

.method public final v(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->s()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p1, p0}, Lcom/airbnb/epoxy/w;->x(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
