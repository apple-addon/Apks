.class public Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;
.super Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;,
        Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$c;,
        Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$b;
    }
.end annotation


# instance fields
.field public I4:I

.field public R4:I

.field public R8:Landroid/widget/AbsListView$OnScrollListener;

.field public V2:I

.field public V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$b;

.field public b4:Landroid/view/View;

.field public ba:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/AbsListView$OnScrollListener;",
            ">;"
        }
    .end annotation
.end field

.field public h3:Landroid/widget/ListView;

.field public h4:Landroid/view/View;

.field public h5:Z

.field public h6:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;

.field public q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$c;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h5:Z

    .line 4
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->ba:Ljava/util/List;

    .line 5
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p2

    iput p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->V2:I

    .line 6
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0d01e3

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h4:Landroid/view/View;

    .line 7
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->b4:Landroid/view/View;

    return-void
.end method

.method private A()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->I4:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R4:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->V2:I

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

.method private B()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h3:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h3:Landroid/widget/ListView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    :cond_0
    return v1
.end method

.method private C()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->setFooterView(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$b;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$b;->a()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private D()V
    .locals 1

    .line 1
    const-string v0, "###loadPrev"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->setHeaderView(Z)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$c;

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$c;->a()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private getListView()V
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
    instance-of v1, v0, Landroid/widget/ListView;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast v0, Landroid/widget/ListView;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h3:Landroid/widget/ListView;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private w()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h5:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->A()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h6:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    return v0
.end method

.method private x()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h5:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->z()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h6:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;->a()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    return v0
.end method

.method private y()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h3:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h3:Landroid/widget/ListView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h3:Landroid/widget/ListView;

    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Landroid/widget/Adapter;->getCount()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x1

    .line 29
    sub-int/2addr v2, v3

    .line 30
    if-ne v0, v2, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    :cond_0
    return v1
.end method

.method private z()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R4:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->I4:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->V2:I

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


# virtual methods
.method public final E(Landroid/widget/AbsListView;III)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->ba:Ljava/util/List;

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
    check-cast v1, Landroid/widget/AbsListView$OnScrollListener;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1, p1, p2, p3, p4}, Landroid/widget/AbsListView$OnScrollListener;->onScroll(Landroid/widget/AbsListView;III)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R8:Landroid/widget/AbsListView$OnScrollListener;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-interface {v0, p1, p2, p3, p4}, Landroid/widget/AbsListView$OnScrollListener;->onScroll(Landroid/widget/AbsListView;III)V

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
.end method

.method public final F(Landroid/widget/AbsListView;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->ba:Ljava/util/List;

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
    check-cast v1, Landroid/widget/AbsListView$OnScrollListener;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1, p1, p2}, Landroid/widget/AbsListView$OnScrollListener;->onScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R8:Landroid/widget/AbsListView$OnScrollListener;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-interface {v0, p1, p2}, Landroid/widget/AbsListView$OnScrollListener;->onScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
.end method

.method public addOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->ba:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->ba:Ljava/util/List;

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
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R4:I

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->w()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->C()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->x()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->D()V

    .line 39
    .line 40
    .line 41
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->I4:I

    .line 43
    .line 44
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R4:I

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
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->I4:I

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
    iput v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R4:I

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
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h3:Landroid/widget/ListView;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->getListView()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->w()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->C()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->x()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->D()V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->E(Landroid/widget/AbsListView;III)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->F(Landroid/widget/AbsListView;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public removeOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->ba:Ljava/util/List;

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
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h5:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHasMore(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h6:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$a;

    .line 2
    .line 3
    return-void
.end method

.method public setHeaderView(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->h5:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLoadingMoreTips(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->b4:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const v1, 0x7f0a08e7

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/widget/TextView;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public setOnLoadMoreListener(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->V3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnLoadPrevListener(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->q3:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView$c;

    .line 2
    .line 3
    return-void
.end method

.method public setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->R8:Landroid/widget/AbsListView$OnScrollListener;

    .line 2
    .line 3
    return-void
.end method
