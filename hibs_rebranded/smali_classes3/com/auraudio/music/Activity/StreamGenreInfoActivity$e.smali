.class public Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->G3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->b:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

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
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$t;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of p2, p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$o;->getItemCount()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    add-int/lit8 p2, p2, -0x1

    .line 21
    .line 22
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastCompletelyVisibleItemPosition()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-ne p2, p1, :cond_1

    .line 27
    .line 28
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->a:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->b:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->B3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Lt5/h0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->b:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->B3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Lt5/h0;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1}, Lt5/h0;->onListViewScrolledBottom()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    instance-of p2, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 51
    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    move-object p2, p1

    .line 55
    check-cast p2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 56
    .line 57
    invoke-virtual {p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$o;->getItemCount()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    add-int/lit8 p1, p1, -0x1

    .line 66
    .line 67
    if-lt p2, p1, :cond_1

    .line 68
    .line 69
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->a:Z

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->b:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->B3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Lt5/h0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->b:Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->B3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Lt5/h0;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-interface {p1}, Lt5/h0;->onListViewScrolledBottom()V

    .line 88
    .line 89
    .line 90
    :cond_1
    :goto_0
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
    if-lez p3, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;->a:Z

    .line 10
    .line 11
    return-void
.end method
