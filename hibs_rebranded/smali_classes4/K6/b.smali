.class public LK6/b;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK6/b$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "LL6/c;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end field

.field public c:LL6/b;

.field public d:LK6/b$c;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK6/b;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, LK6/b;->b:Ljava/util/List;

    .line 7
    .line 8
    new-instance p1, LL6/b;

    .line 9
    .line 10
    invoke-direct {p1}, LL6/b;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LK6/b;->c:LL6/b;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public addData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LK6/b;->b:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public c(ILL6/a;)LK6/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LL6/a<",
            "TT;>;)",
            "LK6/b;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK6/b;->c:LL6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LL6/b;->a(ILL6/a;)LL6/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public clearData()V
    .locals 1

    .line 1
    iget-object v0, p0, LK6/b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public d(LL6/a;)LK6/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/a<",
            "TT;>;)",
            "LK6/b;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK6/b;->c:LL6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LL6/b;->b(LL6/a;)LL6/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public e(LL6/c;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/c;",
            "TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK6/b;->c:LL6/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$E;->getAdapterPosition()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, p1, p2, v1}, LL6/b;->c(LL6/c;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public g(LL6/c;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LK6/b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, LK6/b;->e(LL6/c;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getDatas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK6/b;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, LK6/b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemViewType(I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, LK6/b;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->getItemViewType(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p0, LK6/b;->c:LL6/b;

    .line 13
    .line 14
    iget-object v1, p0, LK6/b;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1, p1}, LL6/b;->h(Ljava/lang/Object;I)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public h(Landroid/view/ViewGroup;I)LL6/c;
    .locals 2

    .line 1
    iget-object v0, p0, LK6/b;->c:LL6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, LL6/b;->d(I)LL6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LL6/a;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, LK6/b;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v1, p1, v0}, LL6/c;->c(Landroid/content/Context;Landroid/view/ViewGroup;I)LL6/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LL6/c;->d()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v0, v1}, LK6/b;->i(LL6/c;Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1, v0, p2}, LK6/b;->j(Landroid/view/ViewGroup;LL6/c;I)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public i(LL6/c;Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public j(Landroid/view/ViewGroup;LL6/c;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p3}, LK6/b;->f(I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p2}, LL6/c;->d()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance p3, LK6/b$a;

    .line 13
    .line 14
    invoke-direct {p3, p0, p2}, LK6/b$a;-><init>(LK6/b;LL6/c;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, LL6/c;->d()Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance p3, LK6/b$b;

    .line 25
    .line 26
    invoke-direct {p3, p0, p2}, LK6/b$b;-><init>(LK6/b;LL6/c;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK6/b;->c:LL6/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LL6/b;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    .line 1
    check-cast p1, LL6/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LK6/b;->g(LL6/c;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LK6/b;->h(Landroid/view/ViewGroup;I)LL6/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public setOnItemClickListener(LK6/b$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK6/b;->d:LK6/b$c;

    .line 2
    .line 3
    return-void
.end method
