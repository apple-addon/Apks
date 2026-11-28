.class public LM6/Y1$b;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/Y1;->initUI(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/Y1;


# direct methods
.method public constructor <init>(LM6/Y1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/Y1$b;->a:LM6/Y1;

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
    instance-of p2, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 8
    .line 9
    if-eqz p2, :cond_2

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
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 18
    .line 19
    invoke-static {p2}, LM6/Y1;->z1(LM6/Y1;)Z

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
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 27
    .line 28
    invoke-static {p2}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 35
    .line 36
    invoke-static {p2}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iget-object v1, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 45
    .line 46
    invoke-static {v1}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-ge p2, v1, :cond_1

    .line 55
    .line 56
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 57
    .line 58
    invoke-static {p2}, LM6/Y1;->H1(LM6/Y1;)LM6/Y1$f;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2}, LM6/Y1$f;->getItemCount()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    iget-object v1, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 67
    .line 68
    invoke-static {v1}, LM6/Y1;->M1(LM6/Y1;)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    sub-int/2addr p2, v1

    .line 73
    if-ge p1, p2, :cond_0

    .line 74
    .line 75
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 76
    .line 77
    invoke-static {p2}, LM6/Y1;->H1(LM6/Y1;)LM6/Y1$f;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p2}, LM6/Y1$f;->getItemCount()I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    mul-int/lit8 p2, p2, 0x2

    .line 86
    .line 87
    div-int/lit8 p2, p2, 0x3

    .line 88
    .line 89
    if-lt p1, p2, :cond_1

    .line 90
    .line 91
    :cond_0
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 92
    .line 93
    invoke-static {p2}, LM6/Y1;->B1(LM6/Y1;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    add-int/lit8 v1, v1, 0x1

    .line 102
    .line 103
    invoke-static {p2, v1}, LM6/Y1;->N1(LM6/Y1;I)I

    .line 104
    .line 105
    .line 106
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 107
    .line 108
    invoke-static {p2, v0}, LM6/Y1;->O1(LM6/Y1;Z)V

    .line 109
    .line 110
    .line 111
    :cond_1
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 112
    .line 113
    invoke-static {p2}, LM6/Y1;->z1(LM6/Y1;)Z

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    if-eqz p2, :cond_2

    .line 118
    .line 119
    iget-object p2, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 120
    .line 121
    invoke-static {p2}, LM6/Y1;->H1(LM6/Y1;)LM6/Y1$f;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p2}, LM6/Y1$f;->getItemCount()I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    add-int/lit8 p2, p2, -0x2

    .line 130
    .line 131
    if-lt p1, p2, :cond_2

    .line 132
    .line 133
    iget-object p1, p0, LM6/Y1$b;->a:LM6/Y1;

    .line 134
    .line 135
    invoke-static {p1}, LM6/Y1;->P1(LM6/Y1;)Landroid/widget/ProgressBar;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 140
    .line 141
    .line 142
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
