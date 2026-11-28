.class public Lcom/auraudio/music/ui/fragment/Z;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/d$a;


# instance fields
.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Lt5/d;

.field public f:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation
.end field

.field public g:Z

.field public h:Lcom/auraudio/music/tools/HandlerThreadTool;

.field public i:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public j:I

.field public k:I

.field public l:I

.field public m:Ljava/lang/String;

.field public n:I

.field public o:I

.field public p:Landroidx/recyclerview/widget/RecyclerView$n;

.field public final q:Ljava/lang/Runnable;

.field public r:LI2/b;

.field public s:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field public t:Z

.field public u:I

.field public v:Lcom/auraudio/music/ui/fragment/R1;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z;->g:Z

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z;->k:I

    .line 12
    .line 13
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z;->l:I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    iput-object v2, p0, Lcom/auraudio/music/ui/fragment/Z;->m:Ljava/lang/String;

    .line 17
    .line 18
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z;->n:I

    .line 19
    .line 20
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z;->o:I

    .line 21
    .line 22
    new-instance v0, Lcom/auraudio/music/ui/fragment/W;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/W;-><init>(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->q:Ljava/lang/Runnable;

    .line 28
    .line 29
    new-instance v0, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->s:Ljava/util/Map;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z;->t:Z

    .line 38
    .line 39
    const/16 v0, 0xc8

    .line 40
    .line 41
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z;->u:I

    .line 42
    .line 43
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroidx/recyclerview/widget/RecyclerView$g;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/fragment/Z;->e2(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroidx/recyclerview/widget/RecyclerView$g;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/fragment/Z;->b2(Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    return-void
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/Z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->i2()V

    return-void
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Z;->f2()V

    return-void
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/Z;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/Z;->n:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/Z;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/Z;->n:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/Z;->V1(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/Z;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment/Z;->o:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/Z;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Z;->i:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/Z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->i2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/fragment/Z;->j2(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q1(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/Z;->m2(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/Z;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method private T1()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->m:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->v:Lcom/auraudio/music/ui/fragment/R1;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/auraudio/music/ui/fragment/R1;

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    new-instance v3, Lcom/auraudio/music/ui/fragment/Z$e;

    .line 21
    .line 22
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/Z$e;-><init>(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v1, v2, v0, v3}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$g;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/Z;->v:Lcom/auraudio/music/ui/fragment/R1;

    .line 29
    .line 30
    new-instance v0, Lcom/auraudio/music/ui/fragment/X;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/X;-><init>(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/fragment/R1;->setOnUpdateListener(Lcom/auraudio/music/ui/fragment/R1$a;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->b()V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method private Z1(Landroid/view/View;)V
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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->c:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->d:Landroid/view/View;

    .line 21
    .line 22
    const v0, 0x7f0a055c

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->getIndexScroller()Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z$f;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z$f;-><init>(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/a;->y(Landroid/widget/SectionIndexer;)V

    .line 49
    .line 50
    .line 51
    const v0, 0x7f0a001b

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/widget/ProgressBar;

    .line 59
    .line 60
    sput-object v0, Lcom/auraudio/music/ui/fragment/L0;->mBar:Landroid/widget/ProgressBar;

    .line 61
    .line 62
    const v0, 0x7f0a045a

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 70
    .line 71
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->i:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/music/ui/fragment/V;

    .line 74
    .line 75
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/V;-><init>(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const/4 v2, 0x0

    .line 92
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/Z;->g:Z

    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_3

    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-nez p1, :cond_2

    .line 111
    .line 112
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/Z;->g:Z

    .line 113
    .line 114
    if-eqz p1, :cond_1

    .line 115
    .line 116
    const/4 p1, 0x4

    .line 117
    iput p1, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_1
    const/4 p1, 0x3

    .line 121
    iput p1, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_2
    const/16 p1, 0x8

    .line 125
    .line 126
    iput p1, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 127
    .line 128
    :goto_0
    iget p1, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 129
    .line 130
    iput p1, p0, Lcom/auraudio/music/ui/fragment/Z;->k:I

    .line 131
    .line 132
    :cond_3
    new-instance p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 133
    .line 134
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 139
    .line 140
    invoke-direct {p1, v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 144
    .line 145
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_4

    .line 157
    .line 158
    const v0, 0x7f0d019f

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_4
    const v0, 0x7f0d019a

    .line 163
    .line 164
    .line 165
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 166
    .line 167
    new-instance v2, Lcom/auraudio/music/ui/fragment/Z$g;

    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    new-instance v4, Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 176
    .line 177
    .line 178
    invoke-direct {v2, p0, v3, v0, v4}, Lcom/auraudio/music/ui/fragment/Z$g;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/content/Context;ILjava/util/List;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->X1()V

    .line 185
    .line 186
    .line 187
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->p:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 188
    .line 189
    if-nez v0, :cond_5

    .line 190
    .line 191
    new-instance v0, Lcom/auraudio/music/ui/fragment/Z$h;

    .line 192
    .line 193
    const/16 v1, 0xa

    .line 194
    .line 195
    invoke-direct {v0, p0, p1, v1}, Lcom/auraudio/music/ui/fragment/Z$h;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/GridLayoutManager;I)V

    .line 196
    .line 197
    .line 198
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->p:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 199
    .line 200
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 201
    .line 202
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->p:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 203
    .line 204
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->removeItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 205
    .line 206
    .line 207
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 208
    .line 209
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->p:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 210
    .line 211
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 212
    .line 213
    .line 214
    return-void
.end method

.method private synthetic a2(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Z;->k2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic f2()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    add-int/lit8 v9, v3, 0x1

    .line 27
    .line 28
    move v10, v2

    .line 29
    :goto_0
    if-ge v10, v9, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0, v10}, Landroidx/recyclerview/widget/LinearLayoutManager;->findViewByPosition(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const v3, 0x7f0a0017

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    move-object v7, v3

    .line 46
    check-cast v7, Landroid/widget/ImageView;

    .line 47
    .line 48
    const v3, 0x7f0a00d1

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    move-object v8, v2

    .line 56
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Z;->f:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 59
    .line 60
    invoke-virtual {v2, v10}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    move-object v11, v2

    .line 65
    check-cast v11, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 66
    .line 67
    if-eqz v11, :cond_2

    .line 68
    .line 69
    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getMmqShowLoadAt()J

    .line 70
    .line 71
    .line 72
    move-result-wide v2

    .line 73
    const-wide/16 v4, 0x0

    .line 74
    .line 75
    cmp-long v6, v2, v4

    .line 76
    .line 77
    if-gtz v6, :cond_2

    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v2}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    new-instance v13, Lcom/auraudio/music/ui/fragment/T;

    .line 92
    .line 93
    move-object v2, v13

    .line 94
    move-object v3, p0

    .line 95
    move-object v4, v11

    .line 96
    move-object v5, v1

    .line 97
    move v6, v10

    .line 98
    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/ui/fragment/T;-><init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroidx/recyclerview/widget/RecyclerView$g;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v12, v13}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    invoke-virtual {p0, v10, v11}, Lcom/auraudio/music/ui/fragment/Z;->U1(ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    move-object v3, p0

    .line 110
    move v4, v10

    .line 111
    move-object v6, v7

    .line 112
    move-object v7, v11

    .line 113
    invoke-virtual/range {v3 .. v8}, Lcom/auraudio/music/ui/fragment/Z;->h2(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 114
    .line 115
    .line 116
    :goto_1
    add-int/lit8 v10, v10, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_3
    return-void
.end method

.method private k2()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

    .line 19
    .line 20
    iget v3, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 21
    .line 22
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    sget-object v5, Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;->RecyclerView:Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;

    .line 31
    .line 32
    invoke-interface {v2, v3, v4, v1, v5}, Lt5/d;->moveToPlaySelection(IIILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v2, -0x1

    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->getItemCount()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x1

    .line 45
    if-lt v1, v2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->getItemCount()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    add-int/lit8 v1, v0, -0x1

    .line 52
    .line 53
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v2, "find_play_music_mode"

    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const/4 v5, 0x2

    .line 64
    invoke-virtual {v0, v2, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-ne v3, v0, :cond_3

    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    if-ne v5, v0, :cond_4

    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->i2()V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method private o2()V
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
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/Z;->g:Z

    .line 17
    .line 18
    if-eq v0, v1, :cond_2

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z;->g:Z

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z;->g:Z

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x3

    .line 37
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/16 v0, 0x8

    .line 41
    .line 42
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 43
    .line 44
    :goto_0
    iget v0, p0, Lcom/auraudio/music/ui/fragment/Z;->k:I

    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 47
    .line 48
    if-eq v0, v1, :cond_2

    .line 49
    .line 50
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget v2, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 57
    .line 58
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lcom/auraudio/music/ui/fragment/Z;->j:I

    .line 67
    .line 68
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z;->k:I

    .line 69
    .line 70
    const/4 v0, 0x1

    .line 71
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/Z;->z(Z)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/Z;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/Z;->a2(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/fragment/Z;->c2(Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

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

.method public final U1(ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->s:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z;->s:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 27
    .line 28
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 29
    .line 30
    .line 31
    iget-boolean p2, p0, Lcom/auraudio/music/ui/fragment/Z;->t:Z

    .line 32
    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z;->s:Ljava/util/Map;

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Z;->u:I

    .line 42
    .line 43
    if-le p2, v1, :cond_1

    .line 44
    .line 45
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z;->s:Ljava/util/Map;

    .line 46
    .line 47
    invoke-interface {p2}, Ljava/util/Map;->clear()V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z;->s:Ljava/util/Map;

    .line 51
    .line 52
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_2
    move-object p1, v0

    .line 60
    :goto_0
    return-object p1
.end method

.method public final V1(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcom/auraudio/music/ui/fragment/Z$d;

    .line 36
    .line 37
    invoke-direct {v2, p0, p2, v0}, Lcom/auraudio/music/ui/fragment/Z$d;-><init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p2, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    new-instance v0, Lcom/auraudio/music/ui/fragment/Z$c;

    .line 53
    .line 54
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/fragment/Z$c;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/TextView;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method public final W1()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LI2/b;->g0()LI2/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, LO2/c;->c:LO2/c;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, LI2/b;->k0()LI2/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/16 v1, 0xc8

    .line 34
    .line 35
    invoke-virtual {v0, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->r:LI2/b;

    .line 40
    .line 41
    return-void
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/ui/fragment/Z;->o:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final X1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->i:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z$i;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z$i;-><init>(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z$j;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z$j;-><init>(Lcom/auraudio/music/ui/fragment/Z;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final synthetic b2(Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 6

    .line 1
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/ui/fragment/Z;->U1(ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    move-object v0, p0

    .line 9
    move v1, p2

    .line 10
    move-object v3, p4

    .line 11
    move-object v4, p3

    .line 12
    move-object v5, p5

    .line 13
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/ui/fragment/Z;->h2(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic c2(Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 8

    .line 1
    new-instance v7, Lcom/auraudio/music/ui/fragment/U;

    .line 2
    .line 3
    move-object v0, v7

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    move-object v6, p5

    .line 10
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/ui/fragment/U;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v7}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public d()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->c:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic e2(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroidx/recyclerview/widget/RecyclerView$g;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 8

    .line 1
    :try_start_0
    new-instance v7, Lcom/auraudio/music/ui/fragment/Y;

    .line 2
    .line 3
    move-object v0, v7

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p2

    .line 6
    move v3, p3

    .line 7
    move-object v4, p1

    .line 8
    move-object v5, p4

    .line 9
    move-object v6, p5

    .line 10
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/ui/fragment/Y;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroidx/recyclerview/widget/RecyclerView$g;ILcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, v7}, Lcom/auraudio/music/ui/fragment/Z;->g2(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public final g2(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/Album;->isAllMmq:Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShow(Z)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShowLoadAt(J)V

    .line 39
    .line 40
    .line 41
    if-eqz p2, :cond_1

    .line 42
    .line 43
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void

    .line 47
    :cond_2
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z$b;

    .line 48
    .line 49
    invoke-direct {v1, p0, v0, p1, p2}, Lcom/auraudio/music/ui/fragment/Z$b;-><init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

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

.method public final h2(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p4, :cond_2

    .line 9
    .line 10
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "audio-meta-file://"

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-nez p2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p2, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    new-instance v0, Lcom/auraudio/music/ui/fragment/Z$m;

    .line 46
    .line 47
    invoke-direct {v0, p0, p4}, Lcom/auraudio/music/ui/fragment/Z$m;-><init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    new-instance v0, Lcom/auraudio/music/ui/fragment/Z$l;

    .line 55
    .line 56
    invoke-direct {v0, p0, p4}, Lcom/auraudio/music/ui/fragment/Z$l;-><init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 64
    .line 65
    .line 66
    move-result-object p4

    .line 67
    invoke-virtual {p2, p4}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    new-instance p4, Lcom/auraudio/music/ui/fragment/Z$k;

    .line 72
    .line 73
    invoke-direct {p4, p0, p3, p5, p1}, Lcom/auraudio/music/ui/fragment/Z$k;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, p4}, Lja/B;->subscribe(Lja/I;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    :goto_0
    invoke-virtual {p0, p3, p5}, Lcom/auraudio/music/ui/fragment/Z;->m2(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    return-void
.end method

.method public final i2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z;->q:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z;->q:Ljava/lang/Runnable;

    .line 23
    .line 24
    const-wide/16 v2, 0x64

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final j2(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    if-nez p4, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/Z;->r:LI2/b;

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/ui/fragment/Z$a;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/ui/fragment/Z$a;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p4, v0}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    const v0, 0x7f08048f

    .line 24
    .line 25
    .line 26
    invoke-virtual {p4, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    invoke-virtual {p2, p4}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2, p3}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    new-instance p3, Lcom/auraudio/music/ui/fragment/Z$n;

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object p4

    .line 44
    invoke-direct {p3, p0, p4}, Lcom/auraudio/music/ui/fragment/Z$n;-><init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    const/4 p4, 0x1

    .line 48
    new-array p4, p4, [LX2/e;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    aput-object p3, p4, v0

    .line 52
    .line 53
    invoke-virtual {p2, p4}, LI2/b;->K0([LX2/e;)LI2/b;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2, p1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public k()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 10
    .line 11
    .line 12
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

.method public l2()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->m:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->v:Lcom/auraudio/music/ui/fragment/R1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->e()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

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

.method public final m2(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f08048f

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/high16 v2, 0x40800000    # 4.0f

    .line 24
    .line 25
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x3

    .line 30
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/BItmapRoundUtils;->roundBitMap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkEnableSetAlbumTitleBackgroungThemeColor()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheThemeColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public n2()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Z;->o2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/Z;->l:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z;->l:I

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->h:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 12
    .line 13
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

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
    const p3, 0x7f0d0136

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->a:Landroid/view/View;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const p3, 0x7f0d0134

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->a:Landroid/view/View;

    .line 28
    .line 29
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->W1()V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->a:Landroid/view/View;

    .line 33
    .line 34
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/Z;->Z1(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    new-instance p1, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 38
    .line 39
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-interface {p1, p0, p2}, Lt5/d;->getView(Lt5/d$a;Landroid/app/Activity;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->a:Landroid/view/View;

    .line 52
    .line 53
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->h:Lcom/auraudio/music/tools/HandlerThreadTool;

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
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->l2()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->l2()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

    .line 8
    .line 9
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->f:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

    .line 6
    .line 7
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Z;->T1()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->n2()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/Z;->onHiddenChanged(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->i2()V

    .line 21
    .line 22
    .line 23
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 5

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->f:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LK6/a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 32
    .line 33
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->i2()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public updateUI()V
    .locals 3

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->d:Landroid/view/View;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->d:Landroid/view/View;

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Z;->o:I

    .line 34
    .line 35
    if-ltz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->getItemCount()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    add-int/lit8 v2, v2, -0x1

    .line 42
    .line 43
    if-gt v1, v2, :cond_1

    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Z;->o:I

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->i2()V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
.end method

.method public z(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->d:Landroid/view/View;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->d:Landroid/view/View;

    .line 19
    .line 20
    const/16 v0, 0x8

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z;->i2()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
