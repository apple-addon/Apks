.class public Lm4/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Ln4/c;

.field public c:Landroidx/recyclerview/widget/RecyclerView$g;

.field public d:Lh4/a;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;Ln4/c;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ln4/c;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm4/c;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lm4/c;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iput-object p2, p0, Lm4/c;->b:Ln4/c;

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string p2, "\u8bf7\u5728\u8bbe\u7f6e\u5b8cadapter\u540e\u5728\u521d\u59cb\u5316\u672c\u5b9e\u4f8b\uff01"

    .line 20
    .line 21
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm4/c;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lm4/c;->d:Lh4/a;

    .line 8
    .line 9
    iget-object v1, p0, Lm4/c;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm4/c;->d:Lh4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lh4/a;

    .line 7
    .line 8
    invoke-direct {v0}, Lh4/a;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lm4/c;->d:Lh4/a;

    .line 12
    .line 13
    iget-object v1, p0, Lm4/c;->b:Ln4/c;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lh4/a;->e(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lm4/c;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    iget-object v1, p0, Lm4/c;->d:Lh4/a;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
