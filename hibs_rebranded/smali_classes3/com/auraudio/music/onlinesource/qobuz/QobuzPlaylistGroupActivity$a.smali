.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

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
    .locals 0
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
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 18
    .line 19
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->v3(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;)Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$e;->getItemCount()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    add-int/lit8 p2, p2, -0x5

    .line 28
    .line 29
    if-lt p1, p2, :cond_0

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->w3(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->y3(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 50
    .line 51
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->z3(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-ge p1, p2, :cond_0

    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->B3(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;)Landroid/widget/ProgressBar;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const/4 p2, 0x0

    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$a;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 68
    .line 69
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->C3(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;Z)V

    .line 70
    .line 71
    .line 72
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
