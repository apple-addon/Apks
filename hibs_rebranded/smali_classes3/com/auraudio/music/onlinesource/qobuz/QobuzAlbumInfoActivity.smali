.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;,
        Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;,
        Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;
    }
.end annotation


# static fields
.field public static final M:Lorg/apache/log4j/Logger;


# instance fields
.field public C:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public D:Z

.field public E:Landroid/widget/RelativeLayout;

.field public final H:I

.field public final I:I

.field public final K:I

.field public L:Lcom/auraudio/music/online/onlinesource/b;

.field public a:Ljava/lang/String;

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/ImageView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/ImageButton;

.field public i:Landroid/widget/ImageButton;

.field public j:Landroid/widget/ImageButton;

.field public k:Landroid/widget/ListView;

.field public l:Lcom/auraudio/music/dingfang/MoreTextView;

.field public m:Lf6/f;

.field public n:Lcom/google/android/material/appbar/AppBarLayout;

.field public o:Landroid/widget/ProgressBar;

.field public p:Lcom/auraudio/music/widget/m;

.field public q:Landroidx/appcompat/widget/Toolbar;

.field public r:Lp6/d;

.field public s:LS7/c;

.field public t:LS7/c;

.field public u:Landroid/os/Handler;

.field public v:Landroid/os/Handler;

.field public w:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;

.field public x:I

.field public y:I

.field public z:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->M:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "QobuzAlbumInfoActivity"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->a:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;

    .line 12
    .line 13
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->w:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;

    .line 17
    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->x:I

    .line 20
    .line 21
    iput v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->y:I

    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z:Ljava/util/List;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->D:Z

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iput v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->H:I

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    iput v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->I:I

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    iput v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->K:I

    .line 41
    .line 42
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->y:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->h:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lp6/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lf6/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initBottomBar()V
    .locals 2

    .line 1
    const v0, 0x7f0a0679

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, Le6/a;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Le6/a;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a0489

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->g:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a047e

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->n:Lcom/google/android/material/appbar/AppBarLayout;

    .line 39
    .line 40
    const v0, 0x7f0a06ba

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/ProgressBar;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->o:Landroid/widget/ProgressBar;

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->o:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 58
    .line 59
    .line 60
    const v0, 0x7f0a0488

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 68
    .line 69
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->q:Landroidx/appcompat/widget/Toolbar;

    .line 70
    .line 71
    const v1, 0x7f0a05f2

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroid/widget/ImageView;

    .line 79
    .line 80
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 81
    .line 82
    const v1, 0x7f0a05ef

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Landroid/widget/ImageView;

    .line 90
    .line 91
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->c:Landroid/widget/ImageView;

    .line 92
    .line 93
    const v1, 0x7f0a05f9

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Landroid/widget/TextView;

    .line 101
    .line 102
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->e:Landroid/widget/TextView;

    .line 103
    .line 104
    const v1, 0x7f0a05f3

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Landroid/widget/TextView;

    .line 112
    .line 113
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->f:Landroid/widget/TextView;

    .line 114
    .line 115
    const v1, 0x7f0a0122

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Landroid/widget/ImageButton;

    .line 123
    .line 124
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->h:Landroid/widget/ImageButton;

    .line 125
    .line 126
    const v1, 0x7f0a05ff

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Landroid/widget/ImageButton;

    .line 134
    .line 135
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->i:Landroid/widget/ImageButton;

    .line 136
    .line 137
    const v1, 0x7f0a05fa

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    check-cast v1, Landroid/widget/ImageButton;

    .line 145
    .line 146
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->j:Landroid/widget/ImageButton;

    .line 147
    .line 148
    const v1, 0x7f0a05f8

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Landroid/widget/ListView;

    .line 156
    .line 157
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->k:Landroid/widget/ListView;

    .line 158
    .line 159
    new-instance v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;

    .line 160
    .line 161
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 165
    .line 166
    .line 167
    const v1, 0x7f0a05f7

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Lcom/auraudio/music/dingfang/MoreTextView;

    .line 175
    .line 176
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->l:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 177
    .line 178
    const v1, 0x7f0a05f6

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Landroid/widget/ImageView;

    .line 186
    .line 187
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->d:Landroid/widget/ImageView;

    .line 188
    .line 189
    new-instance v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;

    .line 190
    .line 191
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$h;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 192
    .line 193
    .line 194
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->h:Landroid/widget/ImageButton;

    .line 195
    .line 196
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 197
    .line 198
    .line 199
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->i:Landroid/widget/ImageButton;

    .line 200
    .line 201
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->j:Landroid/widget/ImageButton;

    .line 205
    .line 206
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 207
    .line 208
    .line 209
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->n:Lcom/google/android/material/appbar/AppBarLayout;

    .line 210
    .line 211
    new-instance v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$a;

    .line 212
    .line 213
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$a;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1, v2}, Lcom/google/android/material/appbar/AppBarLayout;->addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 224
    .line 225
    .line 226
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updateInfo()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 4
    .line 5
    invoke-virtual {v1}, Lp6/d;->n()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->g:Landroid/widget/TextView;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 15
    .line 16
    invoke-virtual {v1}, Lp6/d;->n()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 24
    .line 25
    invoke-virtual {v0}, Lp6/d;->o()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "ALBUMS"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 38
    .line 39
    check-cast v0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->f:Landroid/widget/TextView;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;->getName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const-string v0, "unknow"

    .line 59
    .line 60
    :goto_0
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->f:Landroid/widget/TextView;

    .line 65
    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 72
    .line 73
    invoke-virtual {v2}, Lp6/d;->l()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, " "

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    const v3, 0x7f1306ee

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->d:Landroid/widget/ImageView;

    .line 107
    .line 108
    const/4 v1, 0x0

    .line 109
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->d:Landroid/widget/ImageView;

    .line 113
    .line 114
    const v1, 0x7f080412

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->b:Landroid/widget/ImageView;

    .line 121
    .line 122
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    new-instance v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$b;

    .line 127
    .line 128
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$b;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 132
    .line 133
    .line 134
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 139
    .line 140
    invoke-virtual {v1}, Lp6/d;->d()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->c:Landroid/widget/ImageView;

    .line 145
    .line 146
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->t:LS7/c;

    .line 147
    .line 148
    invoke-virtual {v0, v1, v2, v3}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 152
    .line 153
    if-nez v0, :cond_2

    .line 154
    .line 155
    new-instance v0, Lf6/f;

    .line 156
    .line 157
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->k:Landroid/widget/ListView;

    .line 158
    .line 159
    invoke-direct {v0, p0, v1}, Lf6/f;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 160
    .line 161
    .line 162
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 163
    .line 164
    new-instance v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;

    .line 165
    .line 166
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v1}, Lf6/f;->setOnOptionClickListener(Lf6/f$b;)V

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->k:Landroid/widget/ListView;

    .line 173
    .line 174
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 177
    .line 178
    .line 179
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 180
    .line 181
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 182
    .line 183
    invoke-virtual {v1}, Lp6/d;->i()Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v0, v1}, Lf6/f;->d(Ljava/util/List;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->checkPlayPosition()V

    .line 191
    .line 192
    .line 193
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 194
    .line 195
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 196
    .line 197
    .line 198
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->g:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Landroidx/appcompat/widget/Toolbar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->q:Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->D:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->updateInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->O3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final M3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 6
    .line 7
    invoke-virtual {v1}, Lp6/d;->p()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;

    .line 12
    .line 13
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getPlaylist(Ljava/lang/String;Lc6/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final N3(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$g;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$g;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getTracksAlbum(Ljava/lang/String;Lc6/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final O3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->o:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final P3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->o:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x3

    .line 23
    invoke-virtual {p0, v2, v1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final checkPlayPosition()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lf6/f;->e(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lf6/f;->c(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-virtual {p0, v1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->x:I

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    if-eq v1, v2, :cond_2

    .line 49
    .line 50
    if-eq v1, v0, :cond_2

    .line 51
    .line 52
    const/4 v2, 0x3

    .line 53
    invoke-virtual {p0, v2, v1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->x:I

    .line 57
    .line 58
    return-void
.end method

.method public final getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->C:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 20
    .line 21
    invoke-interface {v1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->createMediaList(Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->C:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->C:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    return-object v0
.end method

.method public final initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->v:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$e;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->v:Landroid/os/Handler;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final initImageLoader()V
    .locals 6

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->u:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v0, LS7/c$b;

    .line 9
    .line 10
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v2, 0x7f0800a4

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v2}, LS7/c$b;->S(I)LS7/c$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v3, LT7/d;->e:LT7/d;

    .line 30
    .line 31
    invoke-virtual {v0, v3}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 36
    .line 37
    invoke-virtual {v0, v4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v5, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 42
    .line 43
    invoke-direct {v5, v2}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v5}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$d;

    .line 51
    .line 52
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$d;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v2, Landroid/os/Handler;

    .line 60
    .line 61
    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->s:LS7/c;

    .line 73
    .line 74
    new-instance v0, LS7/c$b;

    .line 75
    .line 76
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 77
    .line 78
    .line 79
    const v2, 0x7f08048f

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v2}, LS7/c$b;->U(I)LS7/c$b;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0, v2}, LS7/c$b;->S(I)LS7/c$b;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0, v1}, LS7/c$b;->K(Z)LS7/c$b;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0, v1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/4 v1, 0x2

    .line 103
    invoke-virtual {v0, v1}, LS7/c$b;->L(I)LS7/c$b;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, v3}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0, v4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 116
    .line 117
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    new-instance v1, LW7/e;

    .line 125
    .line 126
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    new-instance v1, Landroid/os/Handler;

    .line 134
    .line 135
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->t:LS7/c;

    .line 147
    .line 148
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/16 v3, 0x8

    .line 16
    .line 17
    const/4 v4, 0x2

    .line 18
    if-ne v1, v4, :cond_0

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 34
    .line 35
    if-ne p1, v4, :cond_1

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    const p1, 0x7f0d0263

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->initUI()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->initBottomBar()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->initImageLoader()V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->registerEventBus()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->p:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->unregisterEventBus()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    move-result v0

    const/16 v1, 0x2d

    if-ne v0, v1, :cond_2

    .line 2
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp6/d;

    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->P3()V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    invoke-virtual {p1}, Lp6/d;->o()Ljava/lang/String;

    move-result-object p1

    const-string v0, "ALBUMS"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    invoke-virtual {p1}, Lp6/d;->o()Ljava/lang/String;

    move-result-object p1

    const-string v0, "albums"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->l:Lcom/auraudio/music/dingfang/MoreTextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->M3()V

    goto :goto_1

    .line 7
    :cond_1
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->r:Lp6/d;

    invoke-virtual {v0}, Lp6/d;->p()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ""

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->N3(Ljava/lang/String;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public onEvent(Lg6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    invoke-virtual {p1}, Lg6/a;->a()Ljava/lang/String;

    move-result-object p1

    const-string v0, "tracks"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->M3()V

    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->checkPlayPosition()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->w:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 20
    .line 21
    .line 22
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->w:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->w:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$j;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final playSong(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setLoadPosition(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->k:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->k:Landroid/widget/ListView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-lt p2, v0, :cond_0

    .line 15
    .line 16
    if-gt p2, v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->k:Landroid/widget/ListView;

    .line 19
    .line 20
    sub-int v0, p2, v0

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lf6/f$e;

    .line 31
    .line 32
    iget-object v0, v0, Lf6/f$e;->a:Landroid/widget/TextView;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v0, v2

    .line 36
    :goto_0
    if-nez v0, :cond_1

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    const/4 v1, 0x1

    .line 40
    if-eq p1, v1, :cond_4

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    if-eq p1, v1, :cond_3

    .line 44
    .line 45
    const/4 p2, 0x3

    .line 46
    if-eq p1, p2, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lf6/f;->e(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->m:Lf6/f;

    .line 63
    .line 64
    iget p1, p1, Lf6/f;->c:I

    .line 65
    .line 66
    const/4 p2, -0x1

    .line 67
    if-ne p1, p2, :cond_5

    .line 68
    .line 69
    return-void

    .line 70
    :cond_5
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 71
    .line 72
    .line 73
    :goto_1
    return-void
.end method

.method public final setLoadPosition(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->y:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->v:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->v:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final setPlayOrPausePlayAnimation(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->x:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
