.class public final Ld9/d;
.super LZ6/d;
.source "MusicApp"

# interfaces
.implements Ld9/g;


# instance fields
.field public s:Lf9/i;

.field public t:Ld9/h;

.field public u:Ljava/util/BitSet;

.field public v:Landroidx/recyclerview/widget/RecyclerView;

.field public w:Landroid/os/Handler;

.field public x:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/common/x;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Ld9/d;->s:Lf9/i;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A(LZ6/f;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, LZ6/d;->A(LZ6/f;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lf9/i;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, Lf9/i;

    .line 9
    .line 10
    iput-object p1, p0, Ld9/d;->s:Lf9/i;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final B(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LZ6/d;->B(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ld9/d;->x:Z

    .line 5
    .line 6
    return-void
.end method

.method public final k(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LZ6/d;->k(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld9/d;->v:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    check-cast p1, LZ6/d$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Ld9/d;->y(LZ6/d$b;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y(LZ6/d$b;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, LZ6/d;->y(LZ6/d$b;I)V

    .line 2
    .line 3
    .line 4
    iget-boolean p2, p0, Ld9/d;->x:Z

    .line 5
    .line 6
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object v0, p1, LZ6/d$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    const/16 v1, 0x78

    .line 13
    .line 14
    invoke-virtual {v0, v1, p2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    const p2, 0x7f0a0706

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {v0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    iget-boolean v0, p0, LZ6/d;->g:Z

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    new-instance v0, Ld9/c;

    .line 33
    .line 34
    invoke-direct {v0, p0, p1}, Ld9/c;-><init>(Ld9/d;LZ6/d$b;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
