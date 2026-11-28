.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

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
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of p2, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

    .line 18
    .line 19
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$e;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$e;->getItemCount()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    const/4 v0, 0x1

    .line 28
    sub-int/2addr p2, v0

    .line 29
    if-ne p1, p2, :cond_0

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

    .line 50
    .line 51
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-le p1, p2, :cond_0

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;)Landroid/widget/ProgressBar;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/4 p2, 0x0

    .line 68
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

    .line 72
    .line 73
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;Z)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;

    .line 77
    .line 78
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListSubListActivity;Z)Z

    .line 79
    .line 80
    .line 81
    :cond_0
    return-void
.end method

.method public onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
