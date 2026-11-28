.class public Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;
.super Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;,
        Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$d;,
        Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$c;
    }
.end annotation


# instance fields
.field public I4:Z

.field public R4:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;

.field public R8:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/RecyclerView$t;",
            ">;"
        }
    .end annotation
.end field

.field public V2:I

.field public V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$c;

.field public b4:I

.field public h3:Landroidx/recyclerview/widget/RecyclerView;

.field public h4:I

.field public final h5:Landroidx/recyclerview/widget/RecyclerView$t;

.field public h6:Landroidx/recyclerview/widget/RecyclerView$t;

.field public q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$d;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->I4:Z

    .line 4
    new-instance p2, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;-><init>(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h5:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 5
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R8:Ljava/util/List;

    .line 6
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->V2:I

    return-void
.end method

.method public static synthetic A(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->K(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->L(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private I()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->setFooterView(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$c;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$c;->a()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private getRecyclerView()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h5:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public static synthetic w(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->C()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic x(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->I()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->D()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic z(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->J()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final C()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->E()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->I4:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->G()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R4:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    return v0
.end method

.method public final D()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->H()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->I4:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->F()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R4:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;->a()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    return v0
.end method

.method public final E()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 35
    .line 36
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$g;->getItemCount()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x1

    .line 45
    sub-int/2addr v2, v3

    .line 46
    if-ne v0, v2, :cond_0

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    :cond_0
    return v1
.end method

.method public final F()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h4:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->b4:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->V2:I

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public final G()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->b4:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h4:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->V2:I

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public final H()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    :cond_0
    return v1
.end method

.method public final J()V
    .locals 1

    .line 1
    const-string v0, "###loadPrev"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->setHeaderView(Z)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$d;

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$d;->a()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final K(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R8:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$t;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, p1, v2, v2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h6:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2, v2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public final L(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R8:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$t;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h6:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
.end method

.method public addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R8:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R8:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    float-to-int v0, v0

    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h4:I

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->C()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->I()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->D()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->J()V

    .line 39
    .line 40
    .line 41
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->b4:I

    .line 43
    .line 44
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h4:I

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    float-to-int v0, v0

    .line 52
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->b4:I

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    float-to-int v0, v0

    .line 59
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h4:I

    .line 60
    .line 61
    :goto_1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h3:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->getRecyclerView()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public removeOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R8:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFooterView(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->I4:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHasMore(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->R4:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$b;

    .line 2
    .line 3
    return-void
.end method

.method public setHeaderView(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->I4:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLoadingMoreTips(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public setOnLoadMoreListener(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$c;

    .line 2
    .line 3
    return-void
.end method

.method public setOnLoadPrevListener(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$d;

    .line 2
    .line 3
    return-void
.end method

.method public setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->h6:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 2
    .line 3
    return-void
.end method
