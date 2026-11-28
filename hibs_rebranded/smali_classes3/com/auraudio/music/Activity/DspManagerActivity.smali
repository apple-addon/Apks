.class public Lcom/auraudio/music/Activity/DspManagerActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/DspManagerActivity$h;,
        Lcom/auraudio/music/Activity/DspManagerActivity$g;,
        Lcom/auraudio/music/Activity/DspManagerActivity$f;,
        Lcom/auraudio/music/Activity/DspManagerActivity$e;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/ImageButton;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public e:Lcom/auraudio/music/ui/adapters/DspsAdapter;

.field public f:Landroid/widget/RelativeLayout;

.field public g:LR6/a;

.field public h:I

.field public i:Z

.field public j:I

.field public k:Z

.field public l:Z

.field public m:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

.field public n:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

.field public o:Z

.field public p:Z

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field public r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field public s:Landroid/widget/ImageButton;

.field public t:Ljava/lang/String;

.field public u:Z

.field public v:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->c:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    iput v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->h:I

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->i:Z

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->j:I

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->k:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->l:Z

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->o:Z

    .line 25
    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->p:Z

    .line 27
    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->q:Ljava/util/List;

    .line 34
    .line 35
    new-instance v1, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->r:Ljava/util/List;

    .line 41
    .line 42
    const-string v1, "DspManagerActivity"

    .line 43
    .line 44
    iput-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->t:Ljava/lang/String;

    .line 45
    .line 46
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->u:Z

    .line 47
    .line 48
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/DspManagerActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->Q3(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->M3()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/adapters/DspsAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->e:Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/DspManagerActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->v:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/DspManagerActivity;Landroid/os/Handler;)Landroid/os/Handler;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->v:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->p:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/DspManagerActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->R3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/DspManagerActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->o:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->o:Z

    .line 2
    .line 3
    return p1
.end method

.method private O3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->b:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->s:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/DspManagerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->lambda$onCreate$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->r:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/DspManagerActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->u:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->u:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public K3(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;
    .locals 1

    .line 1
    new-instance v0, LR6/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0298

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, LR6/a;->r(I)V

    .line 10
    .line 11
    .line 12
    const p1, 0x7f0a02aa

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, LR6/a;->q(I)V

    .line 16
    .line 17
    .line 18
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->i:Z

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LR6/a;->v(Z)V

    .line 21
    .line 22
    .line 23
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->k:Z

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LR6/a;->x(Z)V

    .line 26
    .line 27
    .line 28
    iget p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->h:I

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LR6/a;->s(I)V

    .line 31
    .line 32
    .line 33
    iget p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->j:I

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LR6/a;->w(I)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public final L3(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setShowName(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setPlugin_name(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "1.0"

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVersionNumber(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, ""

    .line 26
    .line 27
    invoke-virtual {p1, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eq p1, v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setDescribes(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-object v0
.end method

.method public final M3()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/hiby/music/sdk/util/DspUtil;->getLangusgecode(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->q:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->c:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget-object v4, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->c:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v4, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const-string v5, "param_list"

    .line 43
    .line 44
    invoke-virtual {v3, v4, v5, v0}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspDislayName(ILjava/lang/String;I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Activity/DspManagerActivity;->N3(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    iget-object v2, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->q:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->q:Ljava/util/List;

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Activity/DspManagerActivity;->L3(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->q:Ljava/util/List;

    .line 77
    .line 78
    invoke-virtual {p0, v3}, Lcom/auraudio/music/Activity/DspManagerActivity;->L3(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->q:Ljava/util/List;

    .line 87
    .line 88
    return-object v0
.end method

.method public final N3(Ljava/lang/String;)Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->r:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    move-object v1, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-object v1
.end method

.method public final P3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->K3(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->g:LR6/a;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setFloatViewManager(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->g:LR6/a;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->l:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragEnabled(Z)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/Activity/DspManagerActivity$b;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$b;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->n:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/Activity/DspManagerActivity$c;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$c;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->m:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->n:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->m:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/Activity/DspManagerActivity$g;

    .line 59
    .line 60
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$g;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 67
    .line 68
    new-instance v1, Lcom/auraudio/music/Activity/DspManagerActivity$d;

    .line 69
    .line 70
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$d;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final Q3(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/DspPluginInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/DspPluginInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/DspPluginInfo;->setData(Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/google/gson/Gson;

    .line 10
    .line 11
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "download_plugin_before"

    .line 23
    .line 24
    invoke-virtual {v0, v1, p1, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final R3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/16 v2, 0x8

    .line 13
    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->f:Landroid/widget/RelativeLayout;

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->f:Landroid/widget/RelativeLayout;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0032

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/Activity/e1;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/e1;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0a03e9

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/ImageButton;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->s:Landroid/widget/ImageButton;

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->s:Landroid/widget/ImageButton;

    .line 43
    .line 44
    const v1, 0x7f1300fa

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p1, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->s:Landroid/widget/ImageButton;

    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/Activity/f1;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/f1;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    const p1, 0x7f0a094a

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Landroid/widget/TextView;

    .line 72
    .line 73
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->a:Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    const v2, 0x7f13023c

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    const p1, 0x7f0a05df

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 97
    .line 98
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->f:Landroid/widget/RelativeLayout;

    .line 99
    .line 100
    const/16 v1, 0x8

    .line 101
    .line 102
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    const p1, 0x7f0a03ed

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Landroid/widget/ImageButton;

    .line 113
    .line 114
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->b:Landroid/widget/ImageButton;

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->b:Landroid/widget/ImageButton;

    .line 121
    .line 122
    new-instance v2, Lcom/auraudio/music/Activity/DspManagerActivity$h;

    .line 123
    .line 124
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$h;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->b:Landroid/widget/ImageButton;

    .line 131
    .line 132
    const v2, 0x7f130133

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {p1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->b:Landroid/widget/ImageButton;

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 145
    .line 146
    .line 147
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    iget-object p1, p1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 152
    .line 153
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->c:Ljava/util/List;

    .line 154
    .line 155
    new-instance p1, Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 156
    .line 157
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/DspsAdapter;-><init>(Landroid/content/Context;)V

    .line 158
    .line 159
    .line 160
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->e:Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 161
    .line 162
    const p1, 0x7f0a024d

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    check-cast p1, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 170
    .line 171
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 172
    .line 173
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 174
    .line 175
    .line 176
    const p1, 0x7f0a0877

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Landroid/widget/TextView;

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    const v1, 0x7f13004a

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 197
    .line 198
    .line 199
    invoke-static {p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    new-instance v0, Lcom/auraudio/music/Activity/DspManagerActivity$a;

    .line 204
    .line 205
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$a;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->getOnlineDspDatas(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$Respond;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->P3()V

    .line 212
    .line 213
    .line 214
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->e:Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->M3()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/DspsAdapter;->setData(Ljava/util/List;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->R3()V

    .line 224
    .line 225
    .line 226
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->d:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 227
    .line 228
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->e:Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 229
    .line 230
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 231
    .line 232
    .line 233
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    if-eqz p1, :cond_0

    .line 242
    .line 243
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->notifyRoonNotSupport(Landroid/app/Activity;)V

    .line 244
    .line 245
    .line 246
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    if-eqz p1, :cond_1

    .line 251
    .line 252
    invoke-direct {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->O3()V

    .line 253
    .line 254
    .line 255
    :cond_1
    const p1, 0x7f0a0252

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 263
    .line 264
    .line 265
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->clearHelper()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->p:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->R3()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->e:Lcom/auraudio/music/ui/adapters/DspsAdapter;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/DspManagerActivity;->M3()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/DspsAdapter;->setData(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->p:Z

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity;->u:Z

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/DspManagerUtils;->saveCurrentDspData(Landroid/content/Context;Z)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
