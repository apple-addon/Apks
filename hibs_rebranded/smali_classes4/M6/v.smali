.class public LM6/v;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/v$c;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/LinearLayout;

.field public c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

.field public d:LM6/v$c;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH4/s;",
            ">;"
        }
    .end annotation
.end field

.field public f:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LM6/v;->e:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LM6/v;->f:Z

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic A1(LM6/v;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/v;->c(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private c(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/v;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM6/v;->e:Ljava/util/List;

    .line 7
    .line 8
    new-instance v1, LH4/s;

    .line 9
    .line 10
    iget-object v2, p0, LM6/v;->a:Landroid/content/Context;

    .line 11
    .line 12
    const v3, 0x7f130044

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const v3, 0x7f080256

    .line 20
    .line 21
    .line 22
    const-string v4, "plugin_add"

    .line 23
    .line 24
    invoke-direct {v1, v2, v3, v4}, LH4/s;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-ge v0, v1, :cond_0

    .line 36
    .line 37
    new-instance v1, LH4/s;

    .line 38
    .line 39
    iget-object v2, p0, LM6/v;->a:Landroid/content/Context;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/String;

    .line 46
    .line 47
    invoke-direct {v1, v2, v3}, LH4/s;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, LM6/v;->e:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object p1, p0, LM6/v;->d:LM6/v$c;

    .line 59
    .line 60
    iget-object v0, p0, LM6/v;->e:Ljava/util/List;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, LM6/v$c;->o(Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LM6/v;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LH4/s;

    .line 8
    .line 9
    invoke-virtual {p1}, LH4/s;->c()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "plugin_add"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    new-instance p1, Landroid/content/Intent;

    .line 22
    .line 23
    iget-object p2, p0, LM6/v;->a:Landroid/content/Context;

    .line 24
    .line 25
    const-class p3, Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 26
    .line 27
    invoke-direct {p1, p2, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, LM6/v;->a:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public static synthetic s1(LM6/v;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LM6/v;->G1(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic t1(LM6/v;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/v;->H1(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/v;->M1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/v;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/PluginHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/PluginHelper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LM6/v$b;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/v$b;-><init>(LM6/v;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/PluginHelper;->getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic w1(LM6/v;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/v;->E1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/v;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LM6/v;->F1(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/v;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/v;->N1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/v;)LM6/v$c;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/v;->d:LM6/v$c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final B1(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a01c6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    iput-object v0, p0, LM6/v;->b:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const v0, 0x7f0a0391

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 20
    .line 21
    iput-object p1, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 22
    .line 23
    iget-object p1, p0, LM6/v;->b:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f06040c

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final C1()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/v;->b:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    new-instance v1, LM6/p;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LM6/p;-><init>(LM6/v;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 12
    .line 13
    new-instance v1, LM6/q;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LM6/q;-><init>(LM6/v;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 22
    .line 23
    new-instance v1, LM6/r;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LM6/r;-><init>(LM6/v;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 32
    .line 33
    new-instance v1, LM6/s;

    .line 34
    .line 35
    invoke-direct {v1, p0}, LM6/s;-><init>(LM6/v;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->setOnEditModeChangeListener(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$m;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 42
    .line 43
    new-instance v1, LM6/t;

    .line 44
    .line 45
    invoke-direct {v1, p0}, LM6/t;-><init>(LM6/v;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->setOnDropListener(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$l;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 52
    .line 53
    new-instance v1, LM6/v$a;

    .line 54
    .line 55
    invoke-direct {v1, p0}, LM6/v$a;-><init>(LM6/v;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->setOnDragListener(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, LM6/v$c;

    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const/4 v2, 0x3

    .line 68
    invoke-direct {v0, p0, v1, v2}, LM6/v$c;-><init>(LM6/v;Landroid/content/Context;I)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, LM6/v;->d:LM6/v$c;

    .line 72
    .line 73
    new-instance v1, LM6/u;

    .line 74
    .line 75
    invoke-direct {v1, p0}, LM6/u;-><init>(LM6/v;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, LM6/v$c;->setOnRemoveClickLIstener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 82
    .line 83
    iget-object v1, p0, LM6/v;->d:LM6/v$c;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final synthetic E1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic F1(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LM6/v;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic G1(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    iget-object p1, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-virtual {p1, p3}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->j0(I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public final synthetic H1(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/v;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/helpers/PluginHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/PluginHelper;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, LM6/v;->e:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/PluginHelper;->savePluginMenuListForPluginList(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final synthetic M1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic N1(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "\u529f\u80fd\u672a\u88c5\u8f7d"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public O1()Z
    .locals 1

    .line 1
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->W()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/v;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->l0()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iput-object p2, p0, LM6/v;->a:Landroid/content/Context;

    .line 6
    .line 7
    const p2, 0x7f0d0169

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LM6/v;->B1(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LM6/v;->C1()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, LM6/v;->updateDatas()V

    .line 22
    .line 23
    .line 24
    return-object p1
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
