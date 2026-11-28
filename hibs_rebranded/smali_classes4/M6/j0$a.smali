.class public LM6/j0$a;
.super Landroidx/recyclerview/widget/m$i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/j0;->initRecyclerView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic k:LM6/j0;


# direct methods
.method public constructor <init>(LM6/j0;II)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/j0$a;->k:LM6/j0;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Landroidx/recyclerview/widget/m$i;-><init>(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$E;Landroidx/recyclerview/widget/RecyclerView$E;)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$E;->getAdapterPosition()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$E;->getAdapterPosition()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget-object p3, p0, LM6/j0$a;->k:LM6/j0;

    .line 10
    .line 11
    invoke-static {p3}, LM6/j0;->t1(LM6/j0;)Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3}, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;->getDatas()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    check-cast p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;

    .line 24
    .line 25
    iget-object v0, p0, LM6/j0$a;->k:LM6/j0;

    .line 26
    .line 27
    invoke-static {v0}, LM6/j0;->t1(LM6/j0;)Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;->getDatas()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LM6/j0$a;->k:LM6/j0;

    .line 39
    .line 40
    invoke-static {v0}, LM6/j0;->t1(LM6/j0;)Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;->getDatas()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0, p2, p3}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p3, p0, LM6/j0$a;->k:LM6/j0;

    .line 52
    .line 53
    invoke-static {p3}, LM6/j0;->t1(LM6/j0;)Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p3, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemMoved(II)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-object p2, p0, LM6/j0$a;->k:LM6/j0;

    .line 65
    .line 66
    invoke-static {p2}, LM6/j0;->t1(LM6/j0;)Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p2}, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter;->getDatas()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference;->saveLrcDataSources(Landroid/content/Context;Ljava/util/List;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, LM6/j0$a;->k:LM6/j0;

    .line 78
    .line 79
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    instance-of p1, p1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;

    .line 84
    .line 85
    if-eqz p1, :cond_0

    .line 86
    .line 87
    iget-object p1, p0, LM6/j0$a;->k:LM6/j0;

    .line 88
    .line 89
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;

    .line 94
    .line 95
    const/4 p2, 0x1

    .line 96
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->I3(I)V

    .line 97
    .line 98
    .line 99
    :cond_0
    const/4 p1, 0x0

    .line 100
    return p1
.end method

.method public D(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    return-void
.end method
