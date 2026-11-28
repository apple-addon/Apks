.class public abstract Li4/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li4/h$b;,
        Li4/h$a;,
        Li4/h$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "Li4/a;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public c:Li4/h$c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Li4/h$a;

    .line 5
    .line 6
    invoke-direct {v0}, Li4/h$a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li4/h;->c:Li4/h$c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public c(Li4/a;Ln4/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;",
            "Ln4/f;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 2
    .line 3
    invoke-interface {p2}, Ln4/f;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p2}, Li4/h;->r(Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    new-instance v0, Li4/h$b;

    .line 2
    .line 3
    invoke-direct {v0}, Li4/h$b;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Li4/h;->c:Li4/h$c;

    .line 7
    .line 8
    return-void
.end method

.method public abstract e()I
    .annotation build Lf/J;
    .end annotation
.end method

.method public f(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Li4/h;->c:Li4/h$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Li4/h;->e()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, p1, v1}, Li4/h$c;->a(Landroid/view/ViewGroup;I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final g(Landroidx/recyclerview/widget/RecyclerView$E;)I
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$E;->getAdapterPosition()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public h(I)I
    .locals 1

    .line 1
    iget v0, p0, Li4/h;->b:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    move p1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0}, Li4/h;->l()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 p1, 0x1

    .line 15
    :goto_0
    return p1
.end method

.method public i(Landroid/view/View;I)Landroid/view/View;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Landroid/view/View;",
            "I)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(Landroidx/recyclerview/widget/RecyclerView$E;I)Landroid/view/View;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(",
            "Landroidx/recyclerview/widget/RecyclerView$E;",
            "I)TT;"
        }
    .end annotation

    .line 1
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Li4/h;->i(Landroid/view/View;I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public k()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Li4/h;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public abstract m(Li4/a;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TT;)V"
        }
    .end annotation
.end method

.method public n(Li4/a;Ljava/lang/Object;Li4/j;)V
    .locals 2
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Li4/j;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TT;",
            "Li4/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Li4/h;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p3}, Li4/j;->a()Lo4/b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p3}, Li4/j;->d()Lo4/d;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {v0, p3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    instance-of p3, p2, Ln4/f;

    .line 26
    .line 27
    if-eqz p3, :cond_1

    .line 28
    .line 29
    move-object p3, p2

    .line 30
    check-cast p3, Ln4/f;

    .line 31
    .line 32
    invoke-virtual {p0, p1, p3}, Li4/h;->c(Li4/a;Ln4/f;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0, p1, p2}, Li4/h;->m(Li4/a;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public abstract o(Landroid/view/ViewGroup;)Li4/a;
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            ")TV;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation
.end method

.method public p(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Li4/h;->a:Z

    .line 2
    .line 3
    return-void
.end method

.method public q(I)V
    .locals 0

    .line 1
    iput p1, p0, Li4/h;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public r(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
