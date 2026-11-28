.class public abstract Lcom/airbnb/epoxy/l;
.super Lcom/airbnb/epoxy/D;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/D<",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/D;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final C(Lcom/airbnb/epoxy/u;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/l;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final D(Landroid/view/ViewGroup;)Lcom/airbnb/epoxy/u;
    .locals 0

    .line 1
    new-instance p0, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/airbnb/epoxy/l$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/l$a;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-virtual {p0, p2, v0}, Lcom/airbnb/epoxy/l;->L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract K(Landroidx/databinding/ViewDataBinding;)V
.end method

.method public L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/l;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public M(Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->k0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic f(Lcom/airbnb/epoxy/u;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/l;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Lcom/airbnb/epoxy/u;Ljava/util/List;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object p2, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/l;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p1}, Lcom/airbnb/epoxy/l;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/l;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final j(Ljava/util/List;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/l;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final k(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Lcom/airbnb/epoxy/w;->b:I

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->l()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    :cond_0
    sget-object p0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v0, v1, p1, v2, p0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget-object p1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method
