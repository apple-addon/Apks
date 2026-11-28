.class public Ly5/T;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lz5/b1$a;
.implements Lcom/auraudio/music/jellyfin/activity/StreamFragmentActivity$a;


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

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ly4/d;",
            ">;"
        }
    .end annotation
.end field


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
    iput v0, p0, Ly5/T;->i:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A1(Ly5/T;Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/T;->W1(Landroid/view/MenuItem;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic B1(Ly5/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/T;->S1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(Landroid/widget/EditText;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly5/T;->U1(Landroid/widget/EditText;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(Ly5/T;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/T;->e:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(Ly5/T;)Lz5/b1;
    .locals 0

    .line 1
    iget-object p0, p0, Ly5/T;->g:Lz5/b1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(Ly5/T;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/T;->O1(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1(Ly5/T;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M1(Ly5/T;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N1(Ly5/T;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/L0;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private O1(Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ly5/T;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LK6/a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Ly5/T;->k:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Ly5/T;->k:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ly4/d;

    .line 53
    .line 54
    invoke-virtual {v3}, Ly4/d;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v4, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_2

    .line 67
    .line 68
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, LK6/b;->addData(Ljava/util/List;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    return-void
.end method

.method private P1()V
    .locals 8

    .line 1
    iget-object v0, p0, Ly5/T;->a:Landroid/view/View;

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
    iget-object v1, p0, Ly5/T;->a:Landroid/view/View;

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

.method private Q1(Landroid/view/View;)V
    .locals 5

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
    iput-object v0, p0, Ly5/T;->b:Landroid/view/View;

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
    iput-object v0, p0, Ly5/T;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iput-object v0, p0, Ly5/T;->f:Lcom/auraudio/music/sortlistview/SideBar;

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
    iget-object v1, p0, Ly5/T;->f:Lcom/auraudio/music/sortlistview/SideBar;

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
    iput-object v0, p0, Ly5/T;->h:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 59
    .line 60
    const/16 v1, 0x8

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Ly5/T$a;

    .line 66
    .line 67
    iget-object v2, p0, Ly5/T;->e:Landroid/app/Activity;

    .line 68
    .line 69
    new-instance v3, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    const v4, 0x7f0d01ab

    .line 75
    .line 76
    .line 77
    invoke-direct {v0, p0, v2, v4, v3}, Ly5/T$a;-><init>(Ly5/T;Landroid/content/Context;ILjava/util/List;)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Ly5/T;->d:LK6/a;

    .line 81
    .line 82
    iget-object v2, p0, Ly5/T;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 83
    .line 84
    invoke-virtual {v2, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 85
    .line 86
    .line 87
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 88
    .line 89
    iget-object v2, p0, Ly5/T;->e:Landroid/app/Activity;

    .line 90
    .line 91
    const/4 v3, 0x1

    .line 92
    const/4 v4, 0x0

    .line 93
    invoke-direct {v0, v2, v3, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 94
    .line 95
    .line 96
    iget-object v2, p0, Ly5/T;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 97
    .line 98
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Ly5/T;->d:LK6/a;

    .line 102
    .line 103
    new-instance v2, Ly5/T$b;

    .line 104
    .line 105
    invoke-direct {v2, p0}, Ly5/T$b;-><init>(Ly5/T;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v2}, LK6/b;->setOnItemClickListener(LK6/b$c;)V

    .line 109
    .line 110
    .line 111
    const v0, 0x7f0a0826

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 119
    .line 120
    iput-object v0, p0, Ly5/T;->j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 121
    .line 122
    new-instance v2, Ly5/O;

    .line 123
    .line 124
    invoke-direct {v2, p0}, Ly5/O;-><init>(Ly5/T;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 128
    .line 129
    .line 130
    invoke-direct {p0}, Ly5/T;->P1()V

    .line 131
    .line 132
    .line 133
    const v0, 0x7f0a046b

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Ly5/T;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 144
    .line 145
    new-instance v2, Ly5/T$c;

    .line 146
    .line 147
    invoke-direct {v2, p0}, Ly5/T$c;-><init>(Ly5/T;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 151
    .line 152
    .line 153
    const v0, 0x7f0a02ce

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Landroid/widget/EditText;

    .line 161
    .line 162
    const v2, 0x7f0a03eb

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    new-instance v2, Ly5/T$d;

    .line 170
    .line 171
    invoke-direct {v2, p0, p1, v0}, Ly5/T$d;-><init>(Ly5/T;Landroid/view/View;Landroid/widget/EditText;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 175
    .line 176
    .line 177
    new-instance v2, Ly5/P;

    .line 178
    .line 179
    invoke-direct {v2, v0}, Ly5/P;-><init>(Landroid/widget/EditText;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-static {v2}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    if-nez v2, :cond_1

    .line 198
    .line 199
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-static {v2}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    const-string v3, "miku"

    .line 208
    .line 209
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    if-eqz v2, :cond_1

    .line 214
    .line 215
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    const v3, 0x7f060031

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 246
    .line 247
    .line 248
    :cond_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 249
    .line 250
    .line 251
    new-instance v1, Ly5/Q;

    .line 252
    .line 253
    invoke-direct {v1, v0}, Ly5/Q;-><init>(Landroid/widget/EditText;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 257
    .line 258
    .line 259
    return-void
.end method

.method private synthetic S1()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T;->g:Lz5/b1;

    .line 2
    .line 3
    invoke-interface {v0}, Lz5/b1;->refreshData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic T1(Landroid/widget/EditText;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "input_method"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-virtual {p1, p0, p2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 19
    .line 20
    .line 21
    return p2
.end method

.method private static synthetic U1(Landroid/widget/EditText;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, ""

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic V1()V
    .locals 2

    .line 1
    invoke-static {}, Lw5/b;->f()Lw5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ly5/T$e;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Ly5/T$e;-><init>(Ly5/T;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lw5/b;->o(Lu4/a;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private synthetic W1(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lx5/a;->g()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Ly5/N;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Ly5/N;-><init>(Ly5/T;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1
.end method

.method private X1(Landroid/view/View;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/widget/PopupMenu;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Landroid/widget/PopupMenu;-><init>(Landroid/content/Context;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/PopupMenu;->getMenuInflater()Landroid/view/MenuInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const v1, 0x7f0f0001

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/PopupMenu;->getMenu()Landroid/view/Menu;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1, v1, v2}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Ly5/S;

    .line 25
    .line 26
    invoke-direct {p1, p0}, Ly5/S;-><init>(Ly5/T;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Landroid/widget/PopupMenu;->setOnMenuItemClickListener(Landroid/widget/PopupMenu$OnMenuItemClickListener;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/widget/PopupMenu;->show()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static synthetic y1(Ly5/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/T;->V1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Landroid/widget/EditText;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ly5/T;->T1(Landroid/widget/EditText;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public C()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T;->d:LK6/a;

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
    iget-object v0, p0, Ly5/T;->d:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Z(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/T;->X1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T;->j:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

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
    iget-object v0, p0, Ly5/T;->k:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ly5/T;->k:Ljava/util/List;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Ly5/T;->k:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v0, p0, Ly5/T;->d:LK6/a;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Ly5/T;->a:Landroid/view/View;

    .line 27
    .line 28
    const v0, 0x7f0a046b

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Ly5/T;->d:LK6/a;

    .line 36
    .line 37
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/16 v0, 0x8

    .line 50
    .line 51
    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Ly5/T;->a:Landroid/view/View;

    .line 55
    .line 56
    const v0, 0x7f0a02ce

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Landroid/widget/EditText;

    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {p0, p1}, Ly5/T;->O1(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    return-void
.end method

.method public d()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public e1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v0, p0, Ly5/T;->g:Lz5/b1;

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
    iget-object v0, p0, Ly5/T;->d:LK6/a;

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
    iget-object v0, p0, Ly5/T;->g:Lz5/b1;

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
    iget-object v0, p0, Ly5/T;->f:Lcom/auraudio/music/sortlistview/SideBar;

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
    iput-object p1, p0, Ly5/T;->e:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Ly5/T;->i:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Ly5/T;->i:I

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
    const p3, 0x7f0d0143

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
    iput-object p1, p0, Ly5/T;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Ly5/T;->Q1(Landroid/view/View;)V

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
    iput-object p1, p0, Ly5/T;->g:Lz5/b1;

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
    iget-object p1, p0, Ly5/T;->a:Landroid/view/View;

    .line 29
    .line 30
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Lx5/a;->n(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/T;->g:Lz5/b1;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Lx5/a;->n(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly5/T;->g:Lz5/b1;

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
    invoke-virtual {p0, v0}, Ly5/T;->onHiddenChanged(Z)V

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
    iget-object v0, p0, Ly5/T;->d:LK6/a;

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
    iget-object v0, p0, Ly5/T;->d:LK6/a;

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
