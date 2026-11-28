.class public final Lf8/e;
.super Lf8/a;
.source "MusicApp"


# instance fields
.field public e:Lf9/g;


# direct methods
.method public constructor <init>(LZ6/d;Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;Lcom/apple/android/music/common/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lf8/a;-><init>(LZ6/d;Landroidx/recyclerview/widget/RecyclerView$n;Lcom/apple/android/music/common/R0;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lf8/e;->e:Lf9/g;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(II)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->e(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b(II)V
    .locals 0

    .line 1
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->i(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(LZ6/f;Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lf8/a;->g(LZ6/f;Z)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lf9/g;

    .line 5
    .line 6
    iput-object p1, p0, Lf8/e;->e:Lf9/g;

    .line 7
    .line 8
    return-void
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    const/4 p2, -0x1

    .line 2
    if-eq p1, p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lf8/e;->e:Lf9/g;

    .line 5
    .line 6
    invoke-virtual {p2, p1}, Lcom/apple/android/music/common/g;->removeItemAt(I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lf8/e;->e:Lf9/g;

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p0, p1, p2}, Lf8/e;->g(LZ6/f;Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lf8/e;->e:Lf9/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/common/g;->k(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lf8/a;->c:LZ6/d;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
