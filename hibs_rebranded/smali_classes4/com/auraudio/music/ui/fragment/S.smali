.class public Lcom/auraudio/music/ui/fragment/S;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/d$a;


# static fields
.field public static final q:Ljava/lang/String; = "AlbumPlaylistFragment"


# instance fields
.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field public f:Landroid/app/Activity;

.field public g:Lt5/d;

.field public h:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation
.end field

.field public i:I

.field public j:Z

.field public k:Lcom/auraudio/music/tools/HandlerThreadTool;

.field public l:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public m:I

.field public n:I

.field public o:I

.field public p:Landroidx/recyclerview/widget/GridLayoutManager;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/fragment/S;->i:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S;->j:Z

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    iput v0, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Lcom/auraudio/music/ui/fragment/S;->n:I

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/music/ui/fragment/S;->o:I

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/S;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/S;->V1(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/S;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/S;->W1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/S;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/S;->i:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/S;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S;->i:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/S;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/S;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/S;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/S;->Q1()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/S;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/S;)Landroidx/recyclerview/widget/GridLayoutManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/S;->p:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 2
    .line 3
    return-object p0
.end method

.method private S1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/N;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N;-><init>(Lcom/auraudio/music/ui/fragment/S;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerItemClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/O;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/O;-><init>(Lcom/auraudio/music/ui/fragment/S;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S;->l:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->getRecyclerScrollListener()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private T1(Landroid/view/View;)V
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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->c:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a0496

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->d:Landroid/view/View;

    .line 21
    .line 22
    const v0, 0x7f0a0092

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 32
    .line 33
    new-instance v0, Lcom/auraudio/music/widget/CommonGridLayoutManager;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 36
    .line 37
    const/4 v2, 0x3

    .line 38
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/widget/CommonGridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->p:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getDeviceWidth(Landroid/content/Context;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput v0, p0, Lcom/auraudio/music/ui/fragment/S;->i:I

    .line 55
    .line 56
    const v0, 0x7f0a001b

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/ProgressBar;

    .line 64
    .line 65
    sput-object v0, Lcom/auraudio/music/ui/fragment/L0;->mBar:Landroid/widget/ProgressBar;

    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 68
    .line 69
    const/4 v1, 0x1

    .line 70
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 71
    .line 72
    .line 73
    const v0, 0x7f0a045a

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 81
    .line 82
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->l:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 83
    .line 84
    new-instance v0, Lcom/auraudio/music/ui/fragment/P;

    .line 85
    .line 86
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/P;-><init>(Lcom/auraudio/music/ui/fragment/S;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 90
    .line 91
    .line 92
    new-instance p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 95
    .line 96
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 97
    .line 98
    invoke-direct {p1, v0, v3}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;)V

    .line 99
    .line 100
    .line 101
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView$g;->setHasStableIds(Z)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const/4 v3, 0x0

    .line 117
    invoke-virtual {p1, v0, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/S;->j:Z

    .line 122
    .line 123
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 124
    .line 125
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-nez p1, :cond_3

    .line 130
    .line 131
    iget p1, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 132
    .line 133
    if-ge p1, v2, :cond_2

    .line 134
    .line 135
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/S;->j:Z

    .line 136
    .line 137
    if-eqz p1, :cond_1

    .line 138
    .line 139
    const/4 p1, 0x4

    .line 140
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_1
    iput v2, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 144
    .line 145
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->p:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 146
    .line 147
    iget v0, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/GridLayoutManager;->b0(I)V

    .line 150
    .line 151
    .line 152
    iget p1, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 153
    .line 154
    iput p1, p0, Lcom/auraudio/music/ui/fragment/S;->n:I

    .line 155
    .line 156
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/S;->S1()V

    .line 157
    .line 158
    .line 159
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 160
    .line 161
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    new-instance v0, Lcom/auraudio/music/ui/fragment/S$b;

    .line 166
    .line 167
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/S$b;-><init>(Lcom/auraudio/music/ui/fragment/S;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 171
    .line 172
    .line 173
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 174
    .line 175
    if-eqz p1, :cond_4

    .line 176
    .line 177
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 178
    .line 179
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 180
    .line 181
    .line 182
    :cond_4
    return-void
.end method

.method private synthetic W1(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S;->p:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S;->p:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;->GridView:Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;

    .line 18
    .line 19
    invoke-interface {p1, v0, v1, v2, v3}, Lt5/d;->moveToPlaySelection(IIILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v0, -0x1

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private synthetic X1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->notifyDataSetChanged(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private b2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/S;->j:Z

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/S;->j:Z

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/S;->Q1()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S;->p:Landroidx/recyclerview/widget/GridLayoutManager;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/GridLayoutManager;->b0(I)V

    .line 31
    .line 32
    .line 33
    iget v0, p0, Lcom/auraudio/music/ui/fragment/S;->n:I

    .line 34
    .line 35
    iget v1, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 36
    .line 37
    if-eq v0, v1, :cond_0

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->notifyDataSetChanged(Z)V

    .line 43
    .line 44
    .line 45
    iget v0, p0, Lcom/auraudio/music/ui/fragment/S;->m:I

    .line 46
    .line 47
    iput v0, p0, Lcom/auraudio/music/ui/fragment/S;->n:I

    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/S;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/S;->U1(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/S;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/S;->X1()V

    return-void
.end method


# virtual methods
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

.method public final Q1()I
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/16 v1, 0x6e

    .line 14
    .line 15
    int-to-float v1, v1

    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-static {v2, v1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v3, 0x5

    .line 22
    int-to-float v3, v3

    .line 23
    invoke-static {v2, v3, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    iget v4, p0, Lcom/auraudio/music/ui/fragment/S;->i:I

    .line 40
    .line 41
    sub-int/2addr v4, v2

    .line 42
    sub-int/2addr v4, v3

    .line 43
    int-to-float v2, v4

    .line 44
    add-float/2addr v2, v0

    .line 45
    add-float/2addr v1, v0

    .line 46
    div-float/2addr v2, v1

    .line 47
    float-to-int v0, v2

    .line 48
    const/4 v1, 0x3

    .line 49
    if-ge v0, v1, :cond_0

    .line 50
    .line 51
    const/4 v0, 0x3

    .line 52
    :cond_0
    return v0
.end method

.method public final synthetic U1(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->addClickPosition(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final synthetic V1(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-wide/16 v4, 0x0

    .line 5
    .line 6
    move-object v2, p1

    .line 7
    move v3, p2

    .line 8
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->addClickPosition(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Z1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public a2()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/S;->b2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->c:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->setData(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public m0(Landroid/graphics/Bitmap;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/S;->o:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/S;->o:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/S;->Z1()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 5
    .line 6
    const-string v0, "albumThread"

    .line 7
    .line 8
    invoke-direct {p1, v0}, Lcom/auraudio/music/tools/HandlerThreadTool;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->k:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 12
    .line 13
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p3}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    const p3, 0x7f0d0135

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->a:Landroid/view/View;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const p3, 0x7f0d0133

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->a:Landroid/view/View;

    .line 28
    .line 29
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->a:Landroid/view/View;

    .line 30
    .line 31
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/S;->T1(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 35
    .line 36
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-interface {p1, p0, p2}, Lt5/d;->getView(Lt5/d$a;Landroid/app/Activity;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->a:Landroid/view/View;

    .line 49
    .line 50
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->k:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HandlerThreadTool;->removeRunnable()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S;->l:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->getRecyclerScrollListener()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->removeOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->g:Lt5/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/p;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/S;->z(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    const-class v0, Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 25
    .line 26
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, " exception: "

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_2
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/S;->Z1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->getAdapterTaskItemManager()Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->pauseAllTasks()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->l:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->addProxyRecyclerScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 19
    .line 20
    .line 21
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/S;->a2()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->f:Landroid/app/Activity;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Q;-><init>(Lcom/auraudio/music/ui/fragment/S;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/S;->onHiddenChanged(Z)V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->l:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/ui/fragment/S$a;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/S$a;-><init>(Lcom/auraudio/music/ui/fragment/S;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->addProxyRecyclerScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->setData(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateUI()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->d:Landroid/view/View;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->d:Landroid/view/View;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x8

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->notifyDataSetChanged(Z)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method public z(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->d:Landroid/view/View;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->d:Landroid/view/View;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x8

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S;->e:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->notifyDataSetChanged(Z)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method
