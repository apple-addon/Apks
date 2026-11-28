.class public Lm6/n$e;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/n;->initRecyclerView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/n;


# direct methods
.method public constructor <init>(Lm6/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/n$e;->a:Lm6/n;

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
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 18
    .line 19
    invoke-static {p2}, Lm6/n;->M1(Lm6/n;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 26
    .line 27
    invoke-static {p2}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 34
    .line 35
    invoke-static {p2}, Lm6/n;->y1(Lm6/n;)Lcom/auraudio/music/online/onlinesource/b;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-interface {p2}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    iget-object v0, p0, Lm6/n$e;->a:Lm6/n;

    .line 44
    .line 45
    invoke-static {v0}, Lm6/n;->A1(Lm6/n;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-le p2, v0, :cond_1

    .line 54
    .line 55
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 56
    .line 57
    invoke-static {p2}, Lm6/n;->H1(Lm6/n;)Lo6/e;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2}, Lo6/e;->getItemCount()I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    add-int/lit8 p2, p2, -0x14

    .line 66
    .line 67
    if-gt p1, p2, :cond_0

    .line 68
    .line 69
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 70
    .line 71
    invoke-static {p2}, Lm6/n;->H1(Lm6/n;)Lo6/e;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p2}, Lo6/e;->getItemCount()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    mul-int/lit8 p2, p2, 0x2

    .line 80
    .line 81
    div-int/lit8 p2, p2, 0x3

    .line 82
    .line 83
    if-lt p1, p2, :cond_1

    .line 84
    .line 85
    :cond_0
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 86
    .line 87
    const/4 v0, 0x1

    .line 88
    invoke-static {p2, v0}, Lm6/n;->T1(Lm6/n;Z)V

    .line 89
    .line 90
    .line 91
    :cond_1
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 92
    .line 93
    invoke-static {p2}, Lm6/n;->M1(Lm6/n;)Z

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    if-eqz p2, :cond_2

    .line 98
    .line 99
    iget-object p2, p0, Lm6/n$e;->a:Lm6/n;

    .line 100
    .line 101
    invoke-static {p2}, Lm6/n;->H1(Lm6/n;)Lo6/e;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p2}, Lo6/e;->getItemCount()I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    add-int/lit8 p2, p2, -0x3

    .line 110
    .line 111
    if-lt p1, p2, :cond_2

    .line 112
    .line 113
    iget-object p1, p0, Lm6/n$e;->a:Lm6/n;

    .line 114
    .line 115
    invoke-static {p1}, Lm6/n;->O1(Lm6/n;)Landroid/widget/ProgressBar;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    const/4 p2, 0x0

    .line 120
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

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
