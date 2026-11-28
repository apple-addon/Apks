.class public Lcom/auraudio/music/ui/fragment/q1;
.super Lcom/auraudio/music/ui/fragment/M0;
.source "SourceFile"

# interfaces
.implements Lt5/f0$a;


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

.field public d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

.field public e:Landroid/app/Activity;

.field public f:Lcom/auraudio/music/sortlistview/SideBar;

.field public g:Lt5/f0;

.field public h:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public i:I

.field public j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/M0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/fragment/q1;->i:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/q1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/q1;->P1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/subsonicapi/entity/Artist;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/ui/fragment/q1;->Q1(Lcom/auraudio/subsonicapi/entity/Artist;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/q1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/q1;->S1()V

    return-void
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/q1;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/fragment/q1;->O1(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z

    move-result p0

    return p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/q1;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/q1;->j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method private G1()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->a:Landroid/view/View;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/q1;->a:Landroid/view/View;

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

.method private M1(Landroid/view/View;)V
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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->b:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a0564

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 23
    .line 24
    const v0, 0x7f0a07bb

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 34
    .line 35
    const v0, 0x7f0a0254

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/TextView;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/q1;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 47
    .line 48
    .line 49
    const v0, 0x7f0a045a

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->h:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 59
    .line 60
    const/16 v1, 0x8

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 66
    .line 67
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/q1;->e:Landroid/app/Activity;

    .line 68
    .line 69
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/q1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 70
    .line 71
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 75
    .line 76
    new-instance v2, Lcom/auraudio/music/ui/fragment/l1;

    .line 77
    .line 78
    invoke-direct {v2}, Lcom/auraudio/music/ui/fragment/l1;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->setCoverFetchImpl(Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter$ICoverFetch;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 85
    .line 86
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 87
    .line 88
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 92
    .line 93
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/q1;->H1(Landroid/widget/ListView;)V

    .line 94
    .line 95
    .line 96
    const v0, 0x7f0a0826

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 104
    .line 105
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 106
    .line 107
    new-instance v2, Lcom/auraudio/music/ui/fragment/m1;

    .line 108
    .line 109
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/m1;-><init>(Lcom/auraudio/music/ui/fragment/q1;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 116
    .line 117
    new-instance v2, Lcom/auraudio/music/ui/fragment/q1$a;

    .line 118
    .line 119
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/q1$a;-><init>(Lcom/auraudio/music/ui/fragment/q1;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v2}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 123
    .line 124
    .line 125
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/q1;->G1()V

    .line 126
    .line 127
    .line 128
    const v0, 0x7f0a046b

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const/4 v2, 0x0

    .line 136
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    const v0, 0x7f0a09e3

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    if-eqz p1, :cond_1

    .line 147
    .line 148
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 149
    .line 150
    .line 151
    :cond_1
    return-void
.end method

.method public static synthetic Q1(Lcom/auraudio/subsonicapi/entity/Artist;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/auraudio/subsonicapi/entity/Artist;->coverArt:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private synthetic S1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/q1;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/fragment/q1;->N1(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method


# virtual methods
.method public F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I
    .locals 0

    .line 1
    const/4 p1, 0x0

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

.method public final H1(Landroid/widget/ListView;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Lcom/auraudio/music/ui/fragment/n1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/n1;-><init>(Lcom/auraudio/music/ui/fragment/q1;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/ui/fragment/o1;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/o1;-><init>(Lcom/auraudio/music/ui/fragment/q1;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/ui/fragment/p1;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/p1;-><init>(Lcom/auraudio/music/ui/fragment/q1;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->setOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;

    .line 31
    .line 32
    invoke-direct {v0}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->limit(Landroid/widget/AbsListView;Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->setLimitLoaderImageListener(Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->h:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/LimitListViewLoadImageTool;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final synthetic N1(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move v3, p3

    .line 8
    move-wide v4, p4

    .line 9
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final synthetic O1(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

    .line 13
    .line 14
    move-object v2, p1

    .line 15
    move-object v3, p2

    .line 16
    move v4, p3

    .line 17
    move-wide v5, p4

    .line 18
    invoke-interface/range {v1 .. v6}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public final synthetic P1(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, p1, v1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public X(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->setDatas(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->a:Landroid/view/View;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->getArtrist()Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public e1(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "position:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->setSelection(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;->setDatas(Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->f:Lcom/auraudio/music/sortlistview/SideBar;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->e:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/q1;->i:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/q1;->i:I

    .line 8
    .line 9
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 10
    .line 11
    .line 12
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
    const p3, 0x7f0d013e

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/q1;->M1(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;

    .line 15
    .line 16
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p1, p0, p2}, Lt5/f0;->getView(Lt5/f0$a;Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/q1;->a:Landroid/view/View;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/q1;->onHiddenChanged(Z)V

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->d:Lcom/auraudio/music/ui/adapters/StreamArtistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public y1()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/M0;->y1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/q1;->g:Lt5/f0;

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
