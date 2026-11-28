.class public LM6/w1;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Lt5/P$a;


# static fields
.field public static final h:Z = true


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/app/Activity;

.field public c:Landroidx/recyclerview/widget/RecyclerView;

.field public d:Lcom/auraudio/music/ui/adapters3/p;

.field public e:Landroidx/recyclerview/widget/GridLayoutManager;

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH4/t;",
            ">;"
        }
    .end annotation
.end field

.field public g:Lt5/P;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initRecyclerView()V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/w1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/ui/adapters3/p;

    .line 8
    .line 9
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/adapters3/p;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LM6/w1;->d:Lcom/auraudio/music/ui/adapters3/p;

    .line 15
    .line 16
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 17
    .line 18
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LM6/w1;->e:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 25
    .line 26
    iget-object v0, p0, LM6/w1;->d:Lcom/auraudio/music/ui/adapters3/p;

    .line 27
    .line 28
    new-instance v1, LM6/u1;

    .line 29
    .line 30
    invoke-direct {v1, p0}, LM6/u1;-><init>(LM6/w1;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/p;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/p$b;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LM6/w1;->d:Lcom/auraudio/music/ui/adapters3/p;

    .line 37
    .line 38
    new-instance v1, LM6/v1;

    .line 39
    .line 40
    invoke-direct {v1, p0}, LM6/v1;-><init>(LM6/w1;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/p;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/p$c;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LM6/w1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    iget-object v1, p0, LM6/w1;->e:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, LM6/w1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 54
    .line 55
    iget-object v1, p0, LM6/w1;->d:Lcom/auraudio/music/ui/adapters3/p;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, LP6/o0;

    .line 61
    .line 62
    const/16 v1, 0xa

    .line 63
    .line 64
    const/4 v3, 0x0

    .line 65
    invoke-direct {v0, v2, v1, v3}, LP6/o0;-><init>(IIZ)V

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, LM6/w1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public static synthetic s1(LM6/w1;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/w1;->y1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t1(LM6/w1;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/w1;->z1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private w1()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LM6/w1;->g:Lt5/P;

    .line 7
    .line 8
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-interface {v0, p0, v1}, Lt5/P;->getView(Lt5/P$a;Landroid/app/Activity;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private x1(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a06f2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    iput-object p1, p0, LM6/w1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-direct {p0}, LM6/w1;->initRecyclerView()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private synthetic y1(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w1;->g:Lt5/P;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/P;->onItemClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic z1(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w1;->g:Lt5/P;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/P;->onItemLongClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J0()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/emby/activity/ServerListActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public M0()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/DropBoxActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public Q0(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public T0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/LanActivity;->K3(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public U0()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public W0()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/AliyunpanActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public a1(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/StreamListActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "streamFrom"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public f(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/t;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/w1;->f:Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, LM6/w1;->d:Lcom/auraudio/music/ui/adapters3/p;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/p;->setData(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g1()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/WebdavListActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public h1()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public i0()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public j0()V
    .locals 0

    .line 1
    return-void
.end method

.method public j1()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d016a

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LM6/w1;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 16
    .line 17
    iget-object p1, p0, LM6/w1;->a:Landroid/view/View;

    .line 18
    .line 19
    invoke-direct {p0, p1}, LM6/w1;->x1(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, LM6/w1;->w1()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, LM6/w1;->a:Landroid/view/View;

    .line 26
    .line 27
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/w1;->g:Lt5/P;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/P;->onDestroyView()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/w1;->g:Lt5/P;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/P;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/w1;->d:Lcom/auraudio/music/ui/adapters3/p;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public u1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w1;->g:Lt5/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/P;->dismissDialog()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w1;->d:Lcom/auraudio/music/ui/adapters3/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w0()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/Cloud189Activity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/w1;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
