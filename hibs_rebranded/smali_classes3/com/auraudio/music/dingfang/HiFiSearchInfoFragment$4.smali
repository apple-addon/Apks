.class Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->initRecyclerView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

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
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 18
    .line 19
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$800(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$300(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$900(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->getItemCount()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-le p2, v0, :cond_1

    .line 42
    .line 43
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 44
    .line 45
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$900(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->getItemCount()I

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    add-int/lit8 p2, p2, -0x14

    .line 54
    .line 55
    if-ge p1, p2, :cond_0

    .line 56
    .line 57
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 58
    .line 59
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$900(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->getItemCount()I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    div-int/lit8 p2, p2, 0x2

    .line 68
    .line 69
    if-lt p1, p2, :cond_1

    .line 70
    .line 71
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    invoke-static {p2, v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$1000(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;Z)V

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 78
    .line 79
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$800(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    if-eqz p2, :cond_2

    .line 84
    .line 85
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 86
    .line 87
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$900(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->getItemCount()I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    add-int/lit8 p2, p2, -0x3

    .line 96
    .line 97
    if-lt p1, p2, :cond_2

    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->access$1100(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Landroid/widget/ProgressBar;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const/4 p2, 0x0

    .line 106
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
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
