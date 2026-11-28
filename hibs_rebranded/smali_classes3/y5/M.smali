.class public Ly5/M;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lz5/b1$a;


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public d:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Ly4/d;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroid/app/Activity;

.field public f:Lcom/auraudio/music/sortlistview/SideBar;

.field public g:Lz5/b1;

.field public h:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public i:I

.field public j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public k:Landroidx/recyclerview/widget/RecyclerView$n;

.field public l:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Ly5/M;->i:I

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    iput v0, p0, Ly5/M;->l:I

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic A1(Ly5/M;)Lz5/b1;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/M;->g:Lz5/b1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Ly5/M;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method private C1()V
    .locals 8

    .line 1
    iget-object v0, p0, Ly5/M;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a05d1

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/ImageView;

    .line 11
    .line 12
    iget-object v1, p0, Ly5/M;->a:Landroid/view/View;

    .line 13
    .line 14
    const v2, 0x7f0a05d3

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const v3, 0x7f130091

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const v5, 0x7f130065

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const v3, 0x7f0803a1

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const v2, 0x7f13006b

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_0

    .line 76
    .line 77
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    const v5, 0x7f130093

    .line 90
    .line 91
    .line 92
    const v6, 0x7f0803a2

    .line 93
    .line 94
    .line 95
    if-eqz v4, :cond_1

    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v2, v0, v6}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    const v7, 0x7f130692

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    const v7, 0x7f0803a4

    .line 132
    .line 133
    .line 134
    if-eqz v4, :cond_2

    .line 135
    .line 136
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v2, v0, v7}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    const v2, 0x7f1302df

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_3

    .line 171
    .line 172
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-virtual {v2, v0, v6}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v2, v0, v7}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    const v2, 0x7f130636

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 210
    .line 211
    .line 212
    :goto_0
    return-void
.end method

.method private E1(Landroid/view/View;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a01f8

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Ly5/M;->b:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a06ee

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 21
    .line 22
    iput-object v0, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0a07bb

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 36
    .line 37
    iput-object v0, p0, Ly5/M;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 38
    .line 39
    const v0, 0x7f0a0254

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroid/widget/TextView;

    .line 47
    .line 48
    iget-object v1, p0, Ly5/M;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 51
    .line 52
    .line 53
    const v0, 0x7f0a045a

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 61
    .line 62
    iput-object v0, p0, Ly5/M;->h:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 63
    .line 64
    const/16 v1, 0x8

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 67
    .line 68
    .line 69
    new-instance v0, Ly5/M$a;

    .line 70
    .line 71
    iget-object v1, p0, Ly5/M;->e:Landroid/app/Activity;

    .line 72
    .line 73
    new-instance v2, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    const v3, 0x7f0d01a8

    .line 79
    .line 80
    .line 81
    invoke-direct {v0, p0, v1, v3, v2}, Ly5/M$a;-><init>(Ly5/M;Landroid/content/Context;ILjava/util/List;)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, Ly5/M;->d:LK6/a;

    .line 85
    .line 86
    iget-object v1, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 87
    .line 88
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 89
    .line 90
    .line 91
    invoke-direct {p0}, Ly5/M;->initRecyclerView()V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 95
    .line 96
    new-instance v1, Ly5/M$b;

    .line 97
    .line 98
    invoke-direct {v1, p0}, Ly5/M$b;-><init>(Ly5/M;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, LK6/b;->setOnItemClickListener(LK6/b$c;)V

    .line 102
    .line 103
    .line 104
    const v0, 0x7f0a0826

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 112
    .line 113
    iput-object v0, p0, Ly5/M;->j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 114
    .line 115
    new-instance v1, Ly5/L;

    .line 116
    .line 117
    invoke-direct {v1, p0}, Ly5/L;-><init>(Ly5/M;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {p0}, Ly5/M;->C1()V

    .line 124
    .line 125
    .line 126
    const v0, 0x7f0a046b

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const/4 v0, 0x0

    .line 134
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 138
    .line 139
    new-instance v0, Ly5/M$c;

    .line 140
    .line 141
    invoke-direct {v0, p0}, Ly5/M$c;-><init>(Ly5/M;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method private synthetic F1()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->g:Lz5/b1;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/b1;->refreshData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private initRecyclerView()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly5/M;->e:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    iput v0, p0, Ly5/M;->l:I

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x3

    .line 14
    iput v0, p0, Ly5/M;->l:I

    .line 15
    .line 16
    :goto_0
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 17
    .line 18
    iget-object v1, p0, Ly5/M;->e:Landroid/app/Activity;

    .line 19
    .line 20
    iget v2, p0, Ly5/M;->l:I

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Ly5/M;->k:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    new-instance v0, Ly5/M$d;

    .line 35
    .line 36
    const/16 v1, 0x14

    .line 37
    .line 38
    invoke-direct {v0, p0, v1}, Ly5/M$d;-><init>(Ly5/M;I)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Ly5/M;->k:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 44
    .line 45
    iget-object v1, p0, Ly5/M;->k:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->removeItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 51
    .line 52
    iget-object v1, p0, Ly5/M;->k:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public static synthetic y1(Ly5/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/M;->F1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Ly5/M;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/M;->e:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public C()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public H0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ly5/M;->a:Landroid/view/View;

    .line 7
    .line 8
    const v0, 0x7f0a046b

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 16
    .line 17
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/16 v0, 0x8

    .line 30
    .line 31
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public d()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public e1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->g:Lz5/b1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public k()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l(ILjava/util/List;Z)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)I"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILjava/util/List;Z)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/M;->g:Lz5/b1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public o0()Lcom/auraudio/music/sortlistview/SideBar;
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 2
    .line 3
    return-object v0
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/M;->e:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Ly5/M;->i:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Ly5/M;->i:I

    .line 8
    .line 9
    :cond_0
    invoke-direct {p0}, Ly5/M;->initRecyclerView()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ly5/M;->updateUI()V

    .line 13
    .line 14
    .line 15
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d016c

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
    iput-object p1, p0, Ly5/M;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Ly5/M;->E1(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lz5/k0;

    .line 15
    .line 16
    invoke-direct {p1}, Lz5/k0;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ly5/M;->g:Lz5/b1;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p1, p0, p2}, Lz5/b1;->s(Lz5/b1$a;Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Ly5/M;->a:Landroid/view/View;

    .line 29
    .line 30
    return-object p1
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/M;->g:Lz5/b1;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/M;->g:Lz5/b1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/p;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ly5/M;->onHiddenChanged(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public y()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly5/M;->d:LK6/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
