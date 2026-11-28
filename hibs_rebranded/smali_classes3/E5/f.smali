.class public LE5/f;
.super Li4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE5/f$g;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li4/b<",
        "Ln4/m;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:I

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lm4/d;

.field public g:Lm4/b;

.field public h:Landroid/content/Context;

.field public i:Landroid/os/Handler;

.field public j:LE5/f$g;

.field public k:Lh4/a;


# direct methods
.method public constructor <init>(Ljava/util/List;ILm4/b;Lm4/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;I",
            "Lm4/b;",
            "Lm4/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Li4/b;-><init>()V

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
    iput-object v0, p0, LE5/f;->e:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, LE5/f$a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LE5/f$a;-><init>(LE5/f;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LE5/f;->i:Landroid/os/Handler;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, LE5/f;->e:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    iput p2, p0, LE5/f;->d:I

    .line 31
    .line 32
    iput-object p4, p0, LE5/f;->f:Lm4/d;

    .line 33
    .line 34
    iput-object p3, p0, LE5/f;->g:Lm4/b;

    .line 35
    .line 36
    return-void
.end method

.method public static synthetic A(LE5/f;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE5/f;->t(Lcom/auraudio/music/tools/DspPluginItemInfo;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(LE5/f;)Lh4/a;
    .locals 0

    .line 1
    iget-object p0, p0, LE5/f;->k:Lh4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic v(LE5/f;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LE5/f;->h:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(LE5/f;)Lm4/b;
    .locals 0

    .line 1
    iget-object p0, p0, LE5/f;->g:Lm4/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x(LE5/f;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LE5/f;->i:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y(LE5/f;Li4/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE5/f;->B(Li4/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(LE5/f;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE5/f;->E(Lcom/auraudio/music/tools/DspPluginItemInfo;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B(Li4/a;)V
    .locals 2

    .line 1
    iget-object v0, p1, Li4/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, v0}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspAdd(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/DspManagerUtils;->saveCurrentDspData(Landroid/content/Context;Z)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LE5/f;->j:LE5/f$g;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1}, Li4/a;->b()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {v0, p1}, LE5/f$g;->updataLocalPluginLIst(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object p1, p0, LE5/f;->h:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v0, p0, LE5/f;->h:Landroid/content/Context;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const v1, 0x7f13035f

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_0
    return-void
.end method

.method public C(Li4/a;Ln4/m;)V
    .locals 1
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ln4/m;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p2, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 2
    .line 3
    const v0, 0x7f0a0428

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2, v0}, Li4/h;->i(Landroid/view/View;I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f130248

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LE5/f;->h:Landroid/content/Context;

    .line 25
    .line 26
    return-void
.end method

.method public D(LE5/f$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE5/f;->j:LE5/f$g;

    .line 2
    .line 3
    return-void
.end method

.method public final E(Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
    .locals 5

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LE5/f;->h:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    const v3, 0x7f130543

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object v3, p0, LE5/f;->h:Landroid/content/Context;

    .line 28
    .line 29
    invoke-direct {v2, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v3, 0x7f13053e

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, LE5/f;->h:Landroid/content/Context;

    .line 39
    .line 40
    const/high16 v4, 0x41200000    # 10.0f

    .line 41
    .line 42
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 50
    .line 51
    .line 52
    const/high16 v1, 0x41700000    # 15.0f

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const v3, 0x7f0603e2

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 71
    .line 72
    new-instance v2, LE5/f$d;

    .line 73
    .line 74
    invoke-direct {v2, p0, v0, p1, p2}, LE5/f$d;-><init>(LE5/f;LP6/A;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 81
    .line 82
    new-instance p2, LE5/f$e;

    .line 83
    .line 84
    invoke-direct {p2, p0, v0}, LE5/f$e;-><init>(LE5/f;LP6/A;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, LP6/A;->show()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public F(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, LE5/f;->e:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LE5/f;->e:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, LE5/f;->k:Lh4/a;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lh4/a;->C(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public e()I
    .locals 1

    .line 1
    const v0, 0x7f0d025c

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public bridge synthetic m(Li4/a;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    check-cast p2, Ln4/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LE5/f;->C(Li4/a;Ln4/m;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s(Li4/a;)V
    .locals 5
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Li4/b;->s(Li4/a;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, -0x1

    .line 11
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 12
    .line 13
    iget-object v0, p0, LE5/f;->f:Lm4/d;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lm4/d;->a(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a0429

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1, v0}, Li4/h;->i(Landroid/view/View;I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    iget v1, p0, LE5/f;->d:I

    .line 28
    .line 29
    int-to-double v1, v1

    .line 30
    const-wide v3, 0x3fd5c28f5c28f5c3L    # 0.34

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    mul-double v1, v1, v3

    .line 36
    .line 37
    double-to-int v1, v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setMinimumHeight(I)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {v1, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 51
    .line 52
    .line 53
    new-instance p1, Lh4/a;

    .line 54
    .line 55
    invoke-direct {p1}, Lh4/a;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, LE5/f;->k:Lh4/a;

    .line 59
    .line 60
    new-instance p1, LE5/e;

    .line 61
    .line 62
    invoke-direct {p1}, LE5/e;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, LE5/f;->k:Lh4/a;

    .line 66
    .line 67
    const-class v2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 68
    .line 69
    invoke-virtual {v1, v2, p1}, Lh4/a;->x(Ljava/lang/Class;Li4/h;)V

    .line 70
    .line 71
    .line 72
    new-instance p1, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, LE5/f;->e:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {p1, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, LE5/f;->k:Lh4/a;

    .line 83
    .line 84
    invoke-virtual {v1, p1}, Lh4/a;->C(Ljava/util/List;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, LE5/f;->k:Lh4/a;

    .line 88
    .line 89
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, LE5/f;->k:Lh4/a;

    .line 93
    .line 94
    new-instance v1, LE5/f$b;

    .line 95
    .line 96
    invoke-direct {v1, p0}, LE5/f$b;-><init>(LE5/f;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v1}, Lh4/a;->setOnItemLongClickListener(Lo4/d;)V

    .line 100
    .line 101
    .line 102
    const p1, 0x7f0a062f

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 109
    .line 110
    const v1, 0x7f0a0421

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 117
    .line 118
    const v2, 0x7f0a0422

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    const v2, 0x7f0a0420

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    const v1, 0x7f0a0423

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    new-instance p1, Landroidx/recyclerview/widget/j;

    .line 137
    .line 138
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const/4 v2, 0x1

    .line 143
    invoke-direct {p1, v1, v2}, Landroidx/recyclerview/widget/j;-><init>(Landroid/content/Context;I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, LE5/f;->k:Lh4/a;

    .line 150
    .line 151
    new-instance v0, LE5/f$c;

    .line 152
    .line 153
    invoke-direct {v0, p0}, LE5/f$c;-><init>(LE5/f;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v0}, Lh4/a;->setOnItemClickListener(Lo4/b;)V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method public final t(Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->getInstance()Lcom/auraudio/music/helpers/DspUpgradeNewHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LE5/f$f;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, LE5/f$f;-><init>(LE5/f;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/helpers/DspUpgradeNewHelper;->startSaveOldPluginDataAndDeleteOldSoFile(Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DspUpgradeHelperListener;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
