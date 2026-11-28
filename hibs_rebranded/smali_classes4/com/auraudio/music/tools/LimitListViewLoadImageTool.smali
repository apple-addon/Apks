.class public Lcom/auraudio/music/tools/LimitListViewLoadImageTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;
    }
.end annotation


# instance fields
.field firstVisiblePosition:I

.field mFirstItemTop:I

.field mListener:Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;

.field mScrollListener:Landroid/widget/AbsListView$OnScrollListener;

.field private onScrollListenerList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/AbsListView$OnScrollListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->onScrollListenerList:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/LimitListViewLoadImageTool;Landroid/widget/AbsListView;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->notifyOnScrollStateChanged(Landroid/widget/AbsListView;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/LimitListViewLoadImageTool;Landroid/widget/AbsListView;III)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->notifyOnScroll(Landroid/widget/AbsListView;III)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private notifyOnScroll(Landroid/widget/AbsListView;III)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->onScrollListenerList:Ljava/util/List;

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
    return-void
.end method

.method private notifyOnScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->onScrollListenerList:Ljava/util/List;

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
    return-void
.end method


# virtual methods
.method public addOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->onScrollListenerList:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->onScrollListenerList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public limit(Landroid/widget/AbsListView;Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;

    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$1;-><init>(Lcom/auraudio/music/tools/LimitListViewLoadImageTool;Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    return-void
.end method

.method public limit(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;Landroid/content/Context;)V
    .locals 1

    .line 2
    new-instance v0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$2;

    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$2;-><init>(Lcom/auraudio/music/tools/LimitListViewLoadImageTool;Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    return-void
.end method

.method public removeOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->onScrollListenerList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setLimitLoaderImageListener(Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->mListener:Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->mScrollListener:Landroid/widget/AbsListView$OnScrollListener;

    .line 2
    .line 3
    return-void
.end method

.method public showListviewItemCoverWhenScollIdle(Landroid/widget/AbsListView;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->firstVisiblePosition:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->firstVisiblePosition:I

    .line 12
    .line 13
    sub-int/2addr v0, v1

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iput v2, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->mFirstItemTop:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput v1, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->mFirstItemTop:I

    .line 33
    .line 34
    :goto_0
    add-int/lit8 v2, v0, 0x1

    .line 35
    .line 36
    if-ge v1, v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v3, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->mListener:Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    iget v4, p0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->firstVisiblePosition:I

    .line 47
    .line 48
    add-int/2addr v4, v1

    .line 49
    invoke-interface {v3, v4, v2}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;->updateItemCover(ILandroid/view/View;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return-void
.end method
