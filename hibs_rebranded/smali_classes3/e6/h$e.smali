.class public Le6/h$e;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/h;->initRecyclerView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Le6/h;


# direct methods
.method public constructor <init>(Le6/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/h$e;->a:Le6/h;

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
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    if-nez p2, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of p2, p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 8
    .line 9
    if-eqz p2, :cond_2

    .line 10
    .line 11
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 18
    .line 19
    invoke-static {p2}, Le6/h;->P1(Le6/h;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    const/4 v0, 0x0

    .line 24
    if-nez p2, :cond_1

    .line 25
    .line 26
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 27
    .line 28
    invoke-static {p2}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 35
    .line 36
    invoke-static {p2}, Le6/h;->y1(Le6/h;)Lcom/auraudio/music/online/onlinesource/b;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p2}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iget-object v1, p0, Le6/h$e;->a:Le6/h;

    .line 45
    .line 46
    invoke-static {v1}, Le6/h;->N1(Le6/h;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-le p2, v1, :cond_1

    .line 55
    .line 56
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 57
    .line 58
    invoke-static {p2}, Le6/h;->O1(Le6/h;)Lf6/c;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2}, Lf6/c;->getItemCount()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    add-int/lit8 p2, p2, -0x14

    .line 67
    .line 68
    if-gt p1, p2, :cond_0

    .line 69
    .line 70
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 71
    .line 72
    invoke-static {p2}, Le6/h;->O1(Le6/h;)Lf6/c;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p2}, Lf6/c;->getItemCount()I

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    mul-int/lit8 p2, p2, 0x2

    .line 81
    .line 82
    div-int/lit8 p2, p2, 0x3

    .line 83
    .line 84
    if-lt p1, p2, :cond_1

    .line 85
    .line 86
    :cond_0
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    invoke-static {p2, v1, v0}, Le6/h;->B1(Le6/h;ZZ)V

    .line 90
    .line 91
    .line 92
    :cond_1
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 93
    .line 94
    invoke-static {p2}, Le6/h;->P1(Le6/h;)Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-eqz p2, :cond_2

    .line 99
    .line 100
    iget-object p2, p0, Le6/h$e;->a:Le6/h;

    .line 101
    .line 102
    invoke-static {p2}, Le6/h;->O1(Le6/h;)Lf6/c;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p2}, Lf6/c;->getItemCount()I

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    add-int/lit8 p2, p2, -0x3

    .line 111
    .line 112
    if-lt p1, p2, :cond_2

    .line 113
    .line 114
    iget-object p1, p0, Le6/h$e;->a:Le6/h;

    .line 115
    .line 116
    invoke-static {p1}, Le6/h;->S1(Le6/h;)Landroid/widget/ProgressBar;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 121
    .line 122
    .line 123
    :cond_2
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
