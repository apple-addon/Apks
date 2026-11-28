.class public Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;->a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;->a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->B(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;->a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->w(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;->a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->x(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;->a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;

    .line 15
    .line 16
    invoke-static {p2}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->y(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    iget-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;->a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;

    .line 23
    .line 24
    invoke-static {p2}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->z(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2$a;->a:Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;

    .line 28
    .line 29
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;->A(Lcom/auraudio/music/ui/view/SwipeRefreshWithLoadMoreView2;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
