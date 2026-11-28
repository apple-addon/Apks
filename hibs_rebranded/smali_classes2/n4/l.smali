.class public abstract Ln4/l;
.super Li4/f;
.source "SourceFile"

# interfaces
.implements Ln4/j;


# instance fields
.field public e:Lh4/a;

.field public f:Lo4/e;

.field public g:Z

.field public h:Landroid/view/View;

.field public i:Landroid/view/View$OnClickListener;

.field public j:Z


# direct methods
.method public constructor <init>(Lo4/e;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Ln4/l;-><init>(Lo4/e;Z)V

    return-void
.end method

.method public constructor <init>(Lo4/e;Z)V
    .locals 1

    .line 3
    invoke-direct {p0}, Li4/f;-><init>()V

    .line 4
    new-instance v0, Ln4/k;

    invoke-direct {v0, p0}, Ln4/k;-><init>(Ln4/l;)V

    iput-object v0, p0, Ln4/l;->i:Landroid/view/View$OnClickListener;

    .line 5
    iput-object p1, p0, Ln4/l;->f:Lo4/e;

    .line 6
    iput-boolean p2, p0, Ln4/l;->g:Z

    return-void
.end method

.method public static synthetic s(Ln4/l;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ln4/l;->w(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setOnLoadMoreClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ln4/l;->h:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A(Lh4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln4/l;->e:Lh4/a;

    .line 2
    .line 3
    return-void
.end method

.method public B(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ln4/l;->g:Z

    .line 2
    .line 3
    return-void
.end method

.method public abstract C(Z)V
.end method

.method public abstract D()V
.end method

.method public abstract E()V
.end method

.method public abstract F()V
.end method

.method public a()Li4/h;
    .locals 0
    .annotation build Lf/O;
    .end annotation

    .line 1
    return-object p0
.end method

.method public b()Ljava/lang/String;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract e()I
.end method

.method public k()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public m(Li4/a;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ln4/l;->v(Li4/a;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ln4/l;->u()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Ln4/l;->z()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Ln4/l;->E()V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public o(Landroid/view/ViewGroup;)Li4/a;
    .locals 1
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Li4/f;->o(Landroid/view/ViewGroup;)Li4/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 6
    .line 7
    iput-object v0, p0, Ln4/l;->h:Landroid/view/View;

    .line 8
    .line 9
    iget-object v0, p0, Ln4/l;->i:Landroid/view/View$OnClickListener;

    .line 10
    .line 11
    invoke-direct {p0, v0}, Ln4/l;->setOnLoadMoreClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public setOnLoadMoreListener(Lo4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln4/l;->f:Lo4/e;

    .line 2
    .line 3
    return-void
.end method

.method public t()Lo4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ln4/l;->f:Lo4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ln4/l;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public v(Li4/a;)Z
    .locals 2
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Ln4/l;->e:Lh4/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh4/a;->s()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Ln4/l;->e:Lh4/a;

    .line 8
    .line 9
    invoke-virtual {v1}, Lh4/a;->r()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v0, v1

    .line 14
    invoke-virtual {p1}, Li4/a;->c()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-ge v0, p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    return p1
.end method

.method public final synthetic w(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ln4/l;->z()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public x(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Ln4/l;->i:Landroid/view/View$OnClickListener;

    .line 6
    .line 7
    :goto_0
    invoke-direct {p0, v0}, Ln4/l;->setOnLoadMoreClickListener(Landroid/view/View$OnClickListener;)V

    .line 8
    .line 9
    .line 10
    iput-boolean p1, p0, Ln4/l;->j:Z

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ln4/l;->C(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public y()V
    .locals 1

    .line 1
    iget-object v0, p0, Ln4/l;->i:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Ln4/l;->setOnLoadMoreClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ln4/l;->D()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public z()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ln4/l;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ln4/l;->t()Lo4/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lo4/e;->a()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, v0}, Ln4/l;->setOnLoadMoreClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ln4/l;->F()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
