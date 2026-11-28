.class public LE5/c;
.super Li4/b;
.source "SourceFile"


# annotations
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

.field public h:Z

.field public i:Landroid/content/Context;

.field public j:Lh4/a;

.field public k:Landroidx/recyclerview/widget/RecyclerView;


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
    iput-object v0, p0, LE5/c;->e:Ljava/util/List;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, p0, LE5/c;->h:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    iput p2, p0, LE5/c;->d:I

    .line 20
    .line 21
    iput-object p4, p0, LE5/c;->f:Lm4/d;

    .line 22
    .line 23
    iput-object p3, p0, LE5/c;->g:Lm4/b;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic t(LE5/c;ILandroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE5/c;->x(ILandroid/content/DialogInterface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(LE5/c;)Lm4/b;
    .locals 0

    .line 1
    iget-object p0, p0, LE5/c;->g:Lm4/b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lh4/a;->q()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ge p1, v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lh4/a;->z(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public B(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public C(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->cloneInfo()Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    const v1, 0x7f0a0422

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Boolean;

    .line 17
    .line 18
    iget-object v1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    const v2, 0x7f0a0421

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/Boolean;

    .line 28
    .line 29
    iget-object v2, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    const v3, 0x7f0a0420

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/Boolean;

    .line 39
    .line 40
    iget-object v3, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 41
    .line 42
    const v4, 0x7f0a0423

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-virtual {p1, v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 77
    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 84
    .line 85
    if-eqz v0, :cond_0

    .line 86
    .line 87
    invoke-virtual {v0}, Lh4/a;->q()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v1, p0, LE5/c;->j:Lh4/a;

    .line 92
    .line 93
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {v1, v0, p1}, Lh4/a;->d(ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_0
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
    invoke-virtual {p0, p1, p2}, LE5/c;->y(Li4/a;Ln4/m;)V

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
    iget-object v0, p0, LE5/c;->f:Lm4/d;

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
    iput-object v0, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    iget v1, p0, LE5/c;->d:I

    .line 30
    .line 31
    int-to-double v1, v1

    .line 32
    const-wide v3, 0x3fd5c28f5c28f5c3L    # 0.34

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    mul-double v1, v1, v3

    .line 38
    .line 39
    double-to-int v1, v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setMinimumHeight(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 44
    .line 45
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {v1, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lh4/a;

    .line 58
    .line 59
    invoke-direct {p1}, Lh4/a;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, LE5/c;->j:Lh4/a;

    .line 63
    .line 64
    new-instance p1, LE5/a;

    .line 65
    .line 66
    invoke-direct {p1}, LE5/a;-><init>()V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 70
    .line 71
    const-class v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 72
    .line 73
    invoke-virtual {v0, v1, p1}, Lh4/a;->x(Ljava/lang/Class;Li4/h;)V

    .line 74
    .line 75
    .line 76
    new-instance p1, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, LE5/c;->e:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 87
    .line 88
    invoke-virtual {v0, p1}, Lh4/a;->C(Ljava/util/List;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 92
    .line 93
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, LE5/c;->j:Lh4/a;

    .line 99
    .line 100
    new-instance v0, LE5/c$a;

    .line 101
    .line 102
    invoke-direct {v0, p0}, LE5/c$a;-><init>(LE5/c;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Lh4/a;->setOnItemLongClickListener(Lo4/d;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, LE5/c;->j:Lh4/a;

    .line 109
    .line 110
    new-instance v0, LE5/c$b;

    .line 111
    .line 112
    invoke-direct {v0, p0}, LE5/c$b;-><init>(LE5/c;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, v0}, Lh4/a;->setOnItemClickListener(Lo4/b;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 119
    .line 120
    const v0, 0x7f0a0505

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 127
    .line 128
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 129
    .line 130
    const v1, 0x7f0a0421

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 137
    .line 138
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 139
    .line 140
    const v2, 0x7f0a0422

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 147
    .line 148
    const v2, 0x7f0a0423

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 155
    .line 156
    const v0, 0x7f0a0420

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 163
    .line 164
    new-instance v0, Landroidx/recyclerview/widget/j;

    .line 165
    .line 166
    iget-object v1, p0, LE5/c;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 167
    .line 168
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    const/4 v2, 0x1

    .line 173
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/j;-><init>(Landroid/content/Context;I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 177
    .line 178
    .line 179
    return-void
.end method

.method public final v(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return-object p1
.end method

.method public w(Ljava/lang/String;I)Z
    .locals 4

    .line 1
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh4/a;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-lt p2, v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 18
    .line 19
    iget-object v0, p0, LE5/c;->j:Lh4/a;

    .line 20
    .line 21
    invoke-virtual {v0}, Lh4/a;->q()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget-object v2, v2, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x1

    .line 40
    if-ne v0, v2, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    :goto_0
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    :cond_2
    return v1
.end method

.method public final synthetic x(ILandroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DSPCtrl;->getAllViewlintener()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p2}, Ljava/util/Map;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, LE5/c;->j:Lh4/a;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, LE5/c;->h:Z

    .line 19
    .line 20
    return-void
.end method

.method public y(Li4/a;Ln4/m;)V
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
    const v0, 0x7f13023b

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
    iput-object p1, p0, LE5/c;->i:Landroid/content/Context;

    .line 25
    .line 26
    return-void
.end method

.method public z(Li4/a;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Li4/a;->c()I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    iget-boolean p1, p0, LE5/c;->h:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "param_list"

    .line 15
    .line 16
    invoke-virtual {p1, v1, v0}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfo(ILjava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, LE5/c;->i:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Lcom/hiby/music/sdk/util/DspUtil;->getLangusgecode(Landroid/content/Context;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3, v1, v0, v2}, Lcom/hiby/music/sdk/util/DspUtil;->GetDsplayTableString(ILjava/lang/String;I)Ljava/util/HashMap;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2, v0}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->setmLaguageStringMap(Ljava/util/HashMap;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v2, 0x0

    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-lt v1, v3, :cond_1

    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Ljava/lang/String;

    .line 70
    .line 71
    const-string v3, "eq"

    .line 72
    .line 73
    invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_2

    .line 78
    .line 79
    new-instance v0, Landroid/content/Intent;

    .line 80
    .line 81
    iget-object v2, p0, LE5/c;->i:Landroid/content/Context;

    .line 82
    .line 83
    const-class v3, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;

    .line 84
    .line 85
    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 86
    .line 87
    .line 88
    const-string v2, "DspInfo"

    .line 89
    .line 90
    invoke-virtual {v0, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 91
    .line 92
    .line 93
    const-string p1, "DspPosition"

    .line 94
    .line 95
    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, LE5/c;->i:Landroid/content/Context;

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_2
    new-instance v6, LP6/A;

    .line 105
    .line 106
    iget-object v3, p0, LE5/c;->i:Landroid/content/Context;

    .line 107
    .line 108
    const v4, 0x7f140154

    .line 109
    .line 110
    .line 111
    invoke-direct {v6, v3, v4, v2}, LP6/A;-><init>(Landroid/content/Context;IZ)V

    .line 112
    .line 113
    .line 114
    const/4 v3, 0x1

    .line 115
    invoke-virtual {v6, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 116
    .line 117
    .line 118
    iget-object v4, v6, LP6/A;->f:Landroid/widget/TextView;

    .line 119
    .line 120
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    new-instance v0, LE5/b;

    .line 124
    .line 125
    invoke-direct {v0, p0, v1}, LE5/b;-><init>(LE5/c;I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v6, v0}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 129
    .line 130
    .line 131
    iput-boolean v3, p0, LE5/c;->h:Z

    .line 132
    .line 133
    const/4 v0, 0x0

    .line 134
    invoke-static {p1, v2, v0}, Lcom/auraudio/music/tools/DspManagerUtils;->getDspViewLaytout(Ljava/lang/String;ZLjava/lang/String;)LE4/b;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iget-object v3, p0, LE5/c;->i:Landroid/content/Context;

    .line 143
    .line 144
    const/4 v5, 0x0

    .line 145
    move-object v4, v6

    .line 146
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/tools/DSPCtrl;->creatView(ILE4/b;Landroid/content/Context;LP6/A;Z)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {v6, p1}, LP6/A;->p(Landroid/view/View;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, LP6/A;->show()V

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_3
    iput-boolean v2, p0, LE5/c;->h:Z

    .line 158
    .line 159
    :goto_0
    return-void
.end method
