.class public LM6/w0;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/s$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/w0$b;
    }
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/ImageView;

.field public e:Landroidx/recyclerview/widget/RecyclerView;

.field public f:Lcom/auraudio/music/ui/adapters3/j;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Lt5/s;

.field public j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public k:I

.field public l:Landroid/view/View;

.field public m:I

.field public n:Landroid/widget/TextView;

.field public o:LM6/w0$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LM6/w0;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, LM6/w0;->k:I

    .line 9
    .line 10
    return-void
.end method

.method private A1()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->clearCache()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private C1()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, p0, v1}, Lt5/s;->setView(Lt5/s$a;Landroid/app/Activity;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private synthetic E1(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/s;->onItemClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic F1(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/s;->onItemLongClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic G1(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/s;->onClickOptionButton(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic H1(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, LP6/r1;->y(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, LM6/w0;->i:Lt5/s;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lt5/s;->onBackPressed()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LM6/w0;->i:Lt5/s;

    .line 13
    .line 14
    invoke-interface {p1}, Lt5/s;->showTracksDialog()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private initRecyclerView()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/w0;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/ui/adapters3/j;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v0, v2}, Lcom/auraudio/music/ui/adapters3/j;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$g;->setHasStableIds(Z)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 31
    .line 32
    new-instance v2, LM6/q0;

    .line 33
    .line 34
    invoke-direct {v2, p0}, LM6/q0;-><init>(LM6/w0;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/adapters3/j;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/j$e;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 41
    .line 42
    new-instance v2, LM6/r0;

    .line 43
    .line 44
    invoke-direct {v2, p0}, LM6/r0;-><init>(LM6/w0;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/adapters3/j;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/j$f;)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 51
    .line 52
    new-instance v2, LM6/s0;

    .line 53
    .line 54
    invoke-direct {v2, p0}, LM6/s0;-><init>(LM6/w0;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/adapters3/j;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, LM6/w0;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 61
    .line 62
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, LM6/w0;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    iget-object v1, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, LM6/w0;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 73
    .line 74
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$l;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroidx/recyclerview/widget/B;

    .line 79
    .line 80
    if-eqz v0, :cond_0

    .line 81
    .line 82
    const/4 v1, 0x0

    .line 83
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/B;->Y(Z)V

    .line 84
    .line 85
    .line 86
    :cond_0
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a01f8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LM6/w0;->a:Landroid/view/View;

    .line 9
    .line 10
    const v0, 0x7f0a01f7

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LM6/w0;->b:Landroid/view/View;

    .line 18
    .line 19
    const v0, 0x7f0a0a1e

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroid/widget/ImageView;

    .line 27
    .line 28
    iput-object v0, p0, LM6/w0;->c:Landroid/widget/ImageView;

    .line 29
    .line 30
    const v0, 0x7f0a0a21

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/TextView;

    .line 38
    .line 39
    iput-object v0, p0, LM6/w0;->g:Landroid/widget/TextView;

    .line 40
    .line 41
    const v0, 0x7f0a0a1f

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroid/widget/ImageView;

    .line 49
    .line 50
    const/16 v1, 0x8

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a0a20

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/ImageView;

    .line 63
    .line 64
    iput-object v0, p0, LM6/w0;->d:Landroid/widget/ImageView;

    .line 65
    .line 66
    const v0, 0x7f0a06f2

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 74
    .line 75
    iput-object v0, p0, LM6/w0;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 76
    .line 77
    const v0, 0x7f0a0a23

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/widget/TextView;

    .line 85
    .line 86
    iput-object v0, p0, LM6/w0;->h:Landroid/widget/TextView;

    .line 87
    .line 88
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0}, LM6/w0;->initRecyclerView()V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, LM6/w0;->c:Landroid/widget/ImageView;

    .line 99
    .line 100
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, LM6/w0;->d:Landroid/widget/ImageView;

    .line 104
    .line 105
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, LM6/w0;->h:Landroid/widget/TextView;

    .line 109
    .line 110
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 111
    .line 112
    .line 113
    const v0, 0x7f0a048d

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iput-object v0, p0, LM6/w0;->l:Landroid/view/View;

    .line 121
    .line 122
    if-eqz v0, :cond_0

    .line 123
    .line 124
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    iput v0, p0, LM6/w0;->m:I

    .line 129
    .line 130
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    iget-object v2, p0, LM6/w0;->d:Landroid/widget/ImageView;

    .line 135
    .line 136
    const/4 v3, 0x0

    .line 137
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 138
    .line 139
    .line 140
    const v0, 0x7f0a091b

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Landroid/widget/TextView;

    .line 148
    .line 149
    iput-object p1, p0, LM6/w0;->n:Landroid/widget/TextView;

    .line 150
    .line 151
    if-eqz p1, :cond_1

    .line 152
    .line 153
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setFlags(I)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, LM6/w0;->n:Landroid/widget/TextView;

    .line 161
    .line 162
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    const/4 v0, 0x1

    .line 167
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, LM6/w0;->n:Landroid/widget/TextView;

    .line 171
    .line 172
    new-instance v0, LM6/u0;

    .line 173
    .line 174
    invoke-direct {v0, p0}, LM6/u0;-><init>(LM6/w0;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    :cond_1
    return-void
.end method

.method public static synthetic t1(LM6/w0;Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/w0;->N1(Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/w0;Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/w0;->M1(Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/w0;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/w0;->E1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/w0;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/w0;->F1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/w0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/w0;->H1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/w0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/w0;->G1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LM6/w0;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/j;->j()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public B1()I
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/j;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public F()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->o:LM6/w0$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LM6/w0$b;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final synthetic M1(Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/j;->h(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LM6/w0;->n:Landroid/widget/TextView;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    aget p1, p2, p1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LM6/w0;->x(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final synthetic N1(Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/j;->i(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LM6/w0;->n:Landroid/widget/TextView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    aget p1, p2, v0

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LM6/w0;->x(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final O1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->o:LM6/w0$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LM6/w0$b;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public P1(LM6/w0$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/w0;->o:LM6/w0$b;

    .line 2
    .line 3
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->o:LM6/w0$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LM6/w0$b;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->l:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, LM6/w0;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3

    .line 1
    iput-object p1, p0, LM6/w0;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    aput v2, v1, v0

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v2, LM6/t0;

    .line 27
    .line 28
    invoke-direct {v2, p0, p1, v1}, LM6/t0;-><init>(LM6/w0;Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0a1e

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const v0, 0x7f0a0a20

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const v0, 0x7f0a0a23

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, LM6/w0;->i:Lt5/s;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/s;->onClickPlayRandomButton()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object p1, p0, LM6/w0;->i:Lt5/s;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/s;->onClickPlayAllButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v0, LH4/D;

    .line 38
    .line 39
    sget-object v1, LH4/D;->l:Ljava/lang/String;

    .line 40
    .line 41
    sget v2, Lcom/auraudio/music/tools/Recorder;->REMOVE_BOTTOM:I

    .line 42
    .line 43
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LM6/w0;->i:Lt5/s;

    .line 50
    .line 51
    invoke-interface {p1}, Lt5/s;->onClickBatchModeButton()V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, LM6/w0;->k:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, LM6/w0;->k:I

    .line 8
    .line 9
    iget-object v0, p0, LM6/w0;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 21
    .line 22
    .line 23
    return-void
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
    const p2, 0x7f0d0148

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, LM6/w0;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, LM6/w0;->C1()V

    .line 13
    .line 14
    .line 15
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/s;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-direct {p0}, LM6/w0;->A1()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/s;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/s;->onStart()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/w0;->i:Lt5/s;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/s;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/w0;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    aput v2, v1, v0

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v2, LM6/v0;

    .line 27
    .line 28
    invoke-direct {v2, p0, p1, v1}, LM6/v0;-><init>(LM6/w0;Lcom/auraudio/music/smartplayer/medialist/MediaList;[I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public s()V
    .locals 7

    .line 1
    invoke-virtual {p0}, LM6/w0;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM6/w0;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    invoke-virtual {p0}, LM6/w0;->e()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p0}, LM6/w0;->g()Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    new-instance v5, LM6/w0$a;

    .line 20
    .line 21
    invoke-direct {v5, p0}, LM6/w0$a;-><init>(LM6/w0;)V

    .line 22
    .line 23
    .line 24
    sget-object v6, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Downloaded:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 25
    .line 26
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, LM6/w0;->updateUI()V

    .line 30
    .line 31
    .line 32
    const/16 v0, 0x8

    .line 33
    .line 34
    invoke-virtual {p0, v0}, LM6/w0;->i(I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/w0;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/w0;->f:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/j;->j()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LM6/w0;->O1()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public x(I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LM6/w0;->g:Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x7f1306e6

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x1

    .line 26
    new-array v3, v3, [Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    aput-object v2, v3, v4

    .line 30
    .line 31
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->m4(I)V

    .line 45
    .line 46
    .line 47
    return-void
.end method
