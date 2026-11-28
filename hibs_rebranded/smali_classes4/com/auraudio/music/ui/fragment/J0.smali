.class public Lcom/auraudio/music/ui/fragment/J0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Lt5/k$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/J0$r;,
        Lcom/auraudio/music/ui/fragment/J0$q;,
        Lcom/auraudio/music/ui/fragment/J0$p;,
        Lcom/auraudio/music/ui/fragment/J0$o;
    }
.end annotation


# static fields
.field public static final C1:Lorg/apache/log4j/Logger;

.field public static final C2:I = 0x8

.field public static final I1:Ljava/lang/String; = " kHz"

.field public static final I2:I = 0x9

.field public static final T1:Ljava/lang/String; = " bit"

.field public static final V1:Ljava/lang/String; = " bits"

.field public static V2:Z = false

.field public static final b2:Ljava/lang/String; = " kbps"

.field public static final g2:Ljava/lang/String; = " | "

.field public static final h2:I = 0x1

.field public static final p2:I = 0x2

.field public static final q2:I = 0x3

.field public static final x2:I = 0x4

.field public static final y1:Ljava/lang/String; = "J0"

.field public static final y2:I = 0x5


# instance fields
.field public C:J

.field public D:I

.field public E:Z

.field public H:Lcom/auraudio/music/ui/fragment/J0$r;

.field public I:LS7/c;

.field public K:Ljava/lang/String;

.field public L:Ljava/lang/String;

.field public M:LE6/b;

.field public O:Landroid/widget/RelativeLayout;

.field public Q:Z

.field public T:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

.field public X:Z

.field public final Y:I

.field public Z:Landroid/app/Activity;

.field public a:Landroid/view/View;

.field public b:Landroid/widget/TextView;

.field public b1:Z

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/LinearLayout;

.field public g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

.field public g1:Z

.field public h:Landroid/widget/ImageView;

.field public h1:J

.field public i:Landroid/widget/ImageView;

.field public j:Landroid/widget/ImageView;

.field public k:Landroid/graphics/Bitmap;

.field public k0:Lcom/auraudio/music/ui/lyric/b;

.field public k1:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

.field public m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

.field public n:Landroid/widget/ImageView;

.field public o:Landroid/widget/ImageView;

.field public p:Landroid/widget/ImageView;

.field public p1:Lt5/k;

.field public q:Landroid/widget/ImageButton;

.field public final q1:Landroid/os/Handler;

.field public r:Landroid/content/res/Resources;

.field public final s:I

.field public final t:I

.field public u:Z

.field public v:J

.field public w:J

.field public x:J

.field public final x1:Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;

.field public y:J

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/ui/fragment/J0;->C1:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    sput-boolean v0, Lcom/auraudio/music/ui/fragment/J0;->V2:Z

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/fragment/J0;->s:I

    .line 9
    .line 10
    const/4 v0, 0x7

    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/fragment/J0;->t:I

    .line 12
    .line 13
    const-wide/16 v0, -0x1

    .line 14
    .line 15
    iput-wide v0, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    iput-wide v0, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iput-boolean v2, p0, Lcom/auraudio/music/ui/fragment/J0;->E:Z

    .line 23
    .line 24
    new-instance v3, Lcom/auraudio/music/ui/fragment/J0$r;

    .line 25
    .line 26
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/J0$r;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 27
    .line 28
    .line 29
    iput-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->H:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 30
    .line 31
    const-string v3, "00:00"

    .line 32
    .line 33
    iput-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->K:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    iput-boolean v3, p0, Lcom/auraudio/music/ui/fragment/J0;->Q:Z

    .line 37
    .line 38
    new-instance v4, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v4, p0, Lcom/auraudio/music/ui/fragment/J0;->T:Ljava/util/List;

    .line 44
    .line 45
    iput-boolean v3, p0, Lcom/auraudio/music/ui/fragment/J0;->X:Z

    .line 46
    .line 47
    const/16 v3, 0x1f4

    .line 48
    .line 49
    iput v3, p0, Lcom/auraudio/music/ui/fragment/J0;->Y:I

    .line 50
    .line 51
    iput-boolean v2, p0, Lcom/auraudio/music/ui/fragment/J0;->b1:Z

    .line 52
    .line 53
    iput-boolean v2, p0, Lcom/auraudio/music/ui/fragment/J0;->g1:Z

    .line 54
    .line 55
    iput-wide v0, p0, Lcom/auraudio/music/ui/fragment/J0;->h1:J

    .line 56
    .line 57
    new-instance v0, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k1:Ljava/util/ArrayList;

    .line 63
    .line 64
    new-instance v0, Lcom/auraudio/music/ui/fragment/J0$b;

    .line 65
    .line 66
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/J0$b;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 70
    .line 71
    new-instance v0, Lcom/auraudio/music/ui/fragment/J0$d;

    .line 72
    .line 73
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/J0$d;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->x1:Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;

    .line 77
    .line 78
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/J0;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/J0;->u2(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/J0;->F2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->D2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->C2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private F2()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->D2()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_0
    const-string v3, ""

    .line 32
    .line 33
    if-eqz v0, :cond_a

    .line 34
    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    goto/16 :goto_3

    .line 38
    .line 39
    :cond_2
    iget v0, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 40
    .line 41
    iput v0, p0, Lcom/auraudio/music/ui/fragment/J0;->D:I

    .line 42
    .line 43
    iget v0, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 44
    .line 45
    int-to-long v4, v0

    .line 46
    iput-wide v4, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 47
    .line 48
    invoke-static {v4, v5}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->L:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 55
    .line 56
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/J0;->K:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v4, v5, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v4, "audio-meta-file://"

    .line 67
    .line 68
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/J0;->s2(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v2, :cond_3

    .line 86
    .line 87
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->ALIA_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 88
    .line 89
    invoke-interface {v2, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Ljava/lang/String;

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    move-object v2, v3

    .line 97
    :goto_1
    if-eqz v2, :cond_4

    .line 98
    .line 99
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-nez v4, :cond_4

    .line 104
    .line 105
    move-object v0, v2

    .line 106
    :cond_4
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 107
    .line 108
    const v4, 0x7f130737

    .line 109
    .line 110
    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_6

    .line 118
    .line 119
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 120
    .line 121
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    :cond_6
    if-eqz v2, :cond_7

    .line 126
    .line 127
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-nez v3, :cond_7

    .line 132
    .line 133
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 134
    .line 135
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 136
    .line 137
    invoke-static {v3, v5}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_8

    .line 146
    .line 147
    :cond_7
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 148
    .line 149
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    :cond_8
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->c:Landroid/widget/TextView;

    .line 154
    .line 155
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->b:Landroid/widget/TextView;

    .line 159
    .line 160
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 161
    .line 162
    .line 163
    new-instance v0, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    iget-wide v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 169
    .line 170
    const-wide/16 v4, 0x3e8

    .line 171
    .line 172
    div-long/2addr v2, v4

    .line 173
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v2, " kHz"

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v2, " | "

    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    iget v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 187
    .line 188
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    iget v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 192
    .line 193
    const/4 v6, 0x1

    .line 194
    if-le v3, v6, :cond_9

    .line 195
    .line 196
    const-string v3, " bits"

    .line 197
    .line 198
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_9
    const-string v3, " bit"

    .line 203
    .line 204
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    :goto_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    iget-wide v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 211
    .line 212
    div-long/2addr v1, v4

    .line 213
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    const-string v1, " kbps"

    .line 217
    .line 218
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->d:Landroid/widget/TextView;

    .line 222
    .line 223
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :cond_a
    :goto_3
    const-string v1, "currentPlayingList or audio is null"

    .line 232
    .line 233
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    if-eqz v0, :cond_b

    .line 237
    .line 238
    if-eqz v2, :cond_b

    .line 239
    .line 240
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/fragment/J0;->G2(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;)V

    .line 241
    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_b
    const/4 v0, 0x0

    .line 245
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/J0;->X0(Z)V

    .line 246
    .line 247
    .line 248
    :goto_4
    return-void
.end method

.method public static synthetic G1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/lyric/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(Lcom/auraudio/music/ui/fragment/J0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/J0;->X:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic M1(Lcom/auraudio/music/ui/fragment/J0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic N1(Lcom/auraudio/music/ui/fragment/J0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic O1(Lcom/auraudio/music/ui/fragment/J0;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->L:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P1(Lcom/auraudio/music/ui/fragment/J0;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->L:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic Q1(Lcom/auraudio/music/ui/fragment/J0;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->K:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic S1(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->n2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic U1(Lcom/auraudio/music/ui/fragment/J0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/J0;->g1:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic V1(Lcom/auraudio/music/ui/fragment/J0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/J0;->g1:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic W1(Lcom/auraudio/music/ui/fragment/J0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/fragment/J0;->D:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic X1(Lcom/auraudio/music/ui/fragment/J0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/fragment/J0;->u:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic Z1(Lcom/auraudio/music/ui/fragment/J0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/J0;->u:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic a2(Lcom/auraudio/music/ui/fragment/J0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->w:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic b2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->O:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c2(Lcom/auraudio/music/ui/fragment/J0;IJ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/J0;->y2(IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e2(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->H2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f2(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->E2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g2(Lcom/auraudio/music/ui/fragment/J0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/J0;->E:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic h2(Lcom/auraudio/music/ui/fragment/J0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic i2(Lcom/auraudio/music/ui/fragment/J0;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 2
    .line 3
    return-wide p1
.end method

.method private initUI(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a06ce

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->O:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    const v0, 0x7f0a0013

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->b:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a0014

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->c:Landroid/widget/TextView;

    .line 33
    .line 34
    const v0, 0x7f0a0219

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/ImageView;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 44
    .line 45
    const v0, 0x7f0a021a

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/ImageView;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->j:Landroid/widget/ImageView;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$q;

    .line 59
    .line 60
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$q;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    const v0, 0x7f0a0181

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 76
    .line 77
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$p;

    .line 78
    .line 79
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$p;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 86
    .line 87
    const/16 v1, 0x3e8

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setMax(I)V

    .line 90
    .line 91
    .line 92
    const v0, 0x7f0a0076

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroid/widget/TextView;

    .line 100
    .line 101
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->d:Landroid/widget/TextView;

    .line 102
    .line 103
    const v0, 0x7f0a0648

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Landroid/widget/LinearLayout;

    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->f:Landroid/widget/LinearLayout;

    .line 113
    .line 114
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$h;

    .line 115
    .line 116
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$h;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 120
    .line 121
    .line 122
    const v0, 0x7f0a00c2

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 130
    .line 131
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 132
    .line 133
    const v0, 0x7f0a00c1

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 143
    .line 144
    const v0, 0x7f0a001a

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Landroid/widget/ImageView;

    .line 152
    .line 153
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 154
    .line 155
    const v0, 0x7f0a0018

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Landroid/widget/ImageButton;

    .line 163
    .line 164
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->n2()V

    .line 167
    .line 168
    .line 169
    const v0, 0x7f0a001c

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Landroid/widget/ImageView;

    .line 177
    .line 178
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->h:Landroid/widget/ImageView;

    .line 179
    .line 180
    const v0, 0x7f0a09a9

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Landroid/widget/TextView;

    .line 188
    .line 189
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->e:Landroid/widget/TextView;

    .line 190
    .line 191
    const v0, 0x7f0a07b4

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Landroid/widget/ImageView;

    .line 199
    .line 200
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->p:Landroid/widget/ImageView;

    .line 201
    .line 202
    const v0, 0x7f0a07dc

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Landroid/widget/ImageView;

    .line 210
    .line 211
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->o:Landroid/widget/ImageView;

    .line 212
    .line 213
    const v0, 0x7f0a07e8

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 221
    .line 222
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 223
    .line 224
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    const/4 v1, 0x0

    .line 240
    invoke-virtual {p1, v1, v0, v1, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    const/high16 v3, 0x42b40000    # 90.0f

    .line 252
    .line 253
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    add-int/2addr v2, v0

    .line 258
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 259
    .line 260
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 261
    .line 262
    .line 263
    return-void
.end method

.method public static synthetic j2(Lcom/auraudio/music/ui/fragment/J0;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->w2()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static synthetic k2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic l2(Lcom/auraudio/music/ui/fragment/J0;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->k:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/J0;)Lt5/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->p1:Lt5/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->A2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->O:Landroid/widget/RelativeLayout;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/b;->K(Landroid/view/ViewGroup;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final B2()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/fragment/J0$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/J0$g;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final C2()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/ui/fragment/J0$e;->a:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_3

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq v0, v1, :cond_2

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    if-eq v0, v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 31
    .line 32
    const v1, 0x7f080422

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 40
    .line 41
    const v1, 0x7f080423

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 49
    .line 50
    const v1, 0x7f080424

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 58
    .line 59
    const v1, 0x7f080421

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void
.end method

.method public D1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/fragment/J0;->z:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final D2()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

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
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 31
    .line 32
    const v1, 0x7f0804f6

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setPlayBitmap(Landroid/graphics/Bitmap;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 62
    .line 63
    const v1, 0x7f0803ca

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 71
    .line 72
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setPlayBitmap(Landroid/graphics/Bitmap;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    return-void
.end method

.method public final E2()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->O:Landroid/widget/RelativeLayout;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/b;->K(Landroid/view/ViewGroup;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const-wide/16 v2, 0xc8

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    const/high16 v5, 0x3f800000    # 1.0f

    .line 14
    .line 15
    const/4 v6, 0x4

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-ne v0, v6, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 28
    .line 29
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->j:Landroid/widget/ImageView;

    .line 33
    .line 34
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 38
    .line 39
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 43
    .line 44
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Landroid/view/animation/AlphaAnimation;

    .line 48
    .line 49
    invoke-direct {v0, v5, v4}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->j:Landroid/widget/ImageView;

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_2

    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 79
    .line 80
    const/4 v7, 0x0

    .line 81
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->j:Landroid/widget/ImageView;

    .line 85
    .line 86
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 87
    .line 88
    .line 89
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g1:Z

    .line 90
    .line 91
    if-nez v0, :cond_3

    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 94
    .line 95
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 100
    .line 101
    invoke-virtual {v0, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 102
    .line 103
    .line 104
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 105
    .line 106
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    new-instance v0, Landroid/view/animation/AlphaAnimation;

    .line 110
    .line 111
    invoke-direct {v0, v4, v5}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v1}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 118
    .line 119
    .line 120
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->j:Landroid/widget/ImageView;

    .line 121
    .line 122
    invoke-virtual {v1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 123
    .line 124
    .line 125
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 126
    .line 127
    invoke-virtual {v1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 128
    .line 129
    .line 130
    :goto_1
    return-void
.end method

.method public final G2(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->ALIA_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 10
    .line 11
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    const-string v2, ""

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :cond_0
    const v1, 0x7f130737

    .line 29
    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :cond_2
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->c:Landroid/widget/TextView;

    .line 46
    .line 47
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ARTIST:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 51
    .line 52
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_3

    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 67
    .line 68
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 69
    .line 70
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->b:Landroid/widget/TextView;

    .line 87
    .line 88
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->d:Landroid/widget/TextView;

    .line 92
    .line 93
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 94
    .line 95
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 103
    .line 104
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Ljava/lang/Integer;

    .line 109
    .line 110
    const/4 v1, 0x0

    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iput v0, p0, Lcom/auraudio/music/ui/fragment/J0;->D:I

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_5
    iput v1, p0, Lcom/auraudio/music/ui/fragment/J0;->D:I

    .line 121
    .line 122
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 123
    .line 124
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Ljava/lang/Integer;

    .line 129
    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    int-to-long v2, v0

    .line 137
    iput-wide v2, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_6
    const-wide/16 v2, 0x0

    .line 141
    .line 142
    iput-wide v2, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 143
    .line 144
    :goto_1
    iget-wide v2, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 145
    .line 146
    invoke-static {v2, v3}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->L:Ljava/lang/String;

    .line 151
    .line 152
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 153
    .line 154
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->K:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v2, v3, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setProgress(I)V

    .line 162
    .line 163
    .line 164
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 165
    .line 166
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    check-cast p1, Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/J0;->s2(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public final H2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/16 v3, 0xe3

    .line 17
    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->h:Landroid/widget/ImageView;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->d:Landroid/widget/TextView;

    .line 25
    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    const v2, 0x7f080543

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->e:Landroid/widget/TextView;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/16 v2, 0xe6

    .line 47
    .line 48
    if-ne v0, v2, :cond_1

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->h:Landroid/widget/ImageView;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->d:Landroid/widget/TextView;

    .line 55
    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    const v2, 0x7f080544

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->e:Landroid/widget/TextView;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->h:Landroid/widget/ImageView;

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->e:Landroid/widget/TextView;

    .line 79
    .line 80
    const/16 v1, 0x8

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    :cond_2
    :goto_0
    return-void
.end method

.method public V0()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public X0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f13019f

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->c:Landroid/widget/TextView;

    .line 24
    .line 25
    const/4 v1, -0x1

    .line 26
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->b:Landroid/widget/TextView;

    .line 30
    .line 31
    const-string v1, ""

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->K:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v2, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setProgress(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 55
    .line 56
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 57
    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->Z3()V

    .line 61
    .line 62
    .line 63
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->O:Landroid/widget/RelativeLayout;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/b;->K(Landroid/view/ViewGroup;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->O:Landroid/widget/RelativeLayout;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 76
    .line 77
    iget-object v1, v1, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/auraudio/music/ui/lyric/a;->n()Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->E2()V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 90
    .line 91
    const v1, 0x7f08048d

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 95
    .line 96
    .line 97
    if-eqz p1, :cond_2

    .line 98
    .line 99
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 104
    .line 105
    .line 106
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/b;->I()V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public b1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->D2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setStart(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$m;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$m;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final n2()V
    .locals 5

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
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/J0;->b1:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 33
    .line 34
    const/high16 v4, 0x43820000    # 260.0f

    .line 35
    .line 36
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    sub-int/2addr v1, v2

    .line 41
    div-int/lit8 v1, v1, 0x2

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    div-int/lit8 v0, v0, 0x5

    .line 48
    .line 49
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    .line 54
    .line 55
    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 59
    .line 60
    const v4, 0x7f08015d

    .line 61
    .line 62
    .line 63
    invoke-static {v2, v4, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 64
    .line 65
    .line 66
    iget v1, v1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 67
    .line 68
    iget-boolean v2, p0, Lcom/auraudio/music/ui/fragment/J0;->b1:Z

    .line 69
    .line 70
    if-eqz v2, :cond_0

    .line 71
    .line 72
    mul-int/lit8 v1, v1, 0x3

    .line 73
    .line 74
    if-le v0, v1, :cond_0

    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 83
    .line 84
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 85
    .line 86
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 87
    .line 88
    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 92
    .line 93
    sget-object v2, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 99
    .line 100
    div-int/lit8 v3, v0, 0x3

    .line 101
    .line 102
    invoke-virtual {v1, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 106
    .line 107
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 112
    .line 113
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 114
    .line 115
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 116
    .line 117
    invoke-virtual {v4, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 118
    .line 119
    .line 120
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 123
    .line 124
    .line 125
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 126
    .line 127
    invoke-virtual {v1, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 128
    .line 129
    .line 130
    mul-int/lit8 v0, v0, 0x3

    .line 131
    .line 132
    div-int/lit8 v0, v0, 0x4

    .line 133
    .line 134
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 135
    .line 136
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 141
    .line 142
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 143
    .line 144
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 145
    .line 146
    invoke-virtual {v3, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 147
    .line 148
    .line 149
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 150
    .line 151
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 152
    .line 153
    .line 154
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 155
    .line 156
    div-int/lit8 v3, v0, 0x3

    .line 157
    .line 158
    invoke-virtual {v1, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 159
    .line 160
    .line 161
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 162
    .line 163
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 168
    .line 169
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 170
    .line 171
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 182
    .line 183
    invoke-virtual {v0, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 184
    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 188
    .line 189
    const/high16 v1, 0x42200000    # 40.0f

    .line 190
    .line 191
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 196
    .line 197
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 202
    .line 203
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 204
    .line 205
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 206
    .line 207
    invoke-virtual {v2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 208
    .line 209
    .line 210
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 211
    .line 212
    sget-object v2, Landroid/widget/ImageView$ScaleType;->CENTER_INSIDE:Landroid/widget/ImageView$ScaleType;

    .line 213
    .line 214
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 215
    .line 216
    .line 217
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 218
    .line 219
    invoke-virtual {v1, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 220
    .line 221
    .line 222
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 223
    .line 224
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 229
    .line 230
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 231
    .line 232
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 233
    .line 234
    invoke-virtual {v4, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 235
    .line 236
    .line 237
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 238
    .line 239
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 240
    .line 241
    .line 242
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 243
    .line 244
    invoke-virtual {v1, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 245
    .line 246
    .line 247
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 248
    .line 249
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 254
    .line 255
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 256
    .line 257
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 258
    .line 259
    invoke-virtual {v4, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 260
    .line 261
    .line 262
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 263
    .line 264
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 265
    .line 266
    .line 267
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 268
    .line 269
    invoke-virtual {v1, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 270
    .line 271
    .line 272
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 273
    .line 274
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 279
    .line 280
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 281
    .line 282
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 283
    .line 284
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 285
    .line 286
    .line 287
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 288
    .line 289
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 290
    .line 291
    .line 292
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 293
    .line 294
    invoke-virtual {v0, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 295
    .line 296
    .line 297
    :goto_0
    return-void
.end method

.method public final o2()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/J0;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->isPlayLastSong:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->B2()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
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
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/J0;->r:Landroid/content/res/Resources;

    .line 8
    .line 9
    new-instance p3, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 10
    .line 11
    invoke-direct {p3}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/J0;->p1:Lt5/k;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 17
    .line 18
    invoke-interface {p3, p0, v0}, Lt5/k;->setView(Lt5/k$a;Landroid/app/Activity;)V

    .line 19
    .line 20
    .line 21
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/J0;->p1:Lt5/k;

    .line 22
    .line 23
    invoke-interface {p3}, Lt5/k;->onFragmentCreateView()V

    .line 24
    .line 25
    .line 26
    const p3, 0x7f0d0082

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->a:Landroid/view/View;

    .line 35
    .line 36
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/J0;->initUI(Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/J0;->q2(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->t2()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->m2()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->z2()V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->a:Landroid/view/View;

    .line 54
    .line 55
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->p1:Lt5/k;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/k;->onFragmentDestroy()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->H:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->H:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 14
    .line 15
    const-wide/16 v2, 0x1f4

    .line 16
    .line 17
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->drive_mode:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/J0;->b1:Z

    .line 34
    .line 35
    if-eq v0, v1, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 38
    .line 39
    const/16 v1, 0x8

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 46
    .line 47
    .line 48
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 49
    .line 50
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$f;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$f;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/Util;->IsDeferentLanuage(Landroid/content/Context;Lcom/auraudio/music/tools/Util$OnCallbackByLanguage;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public onStart()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->H2()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/J0;->F2()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v2, Lcom/auraudio/music/Activity/StartSecondActivity;->f:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 25
    .line 26
    const-string v4, ""

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const/4 v2, 0x1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 42
    .line 43
    move-object v3, v0

    .line 44
    check-cast v3, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 45
    .line 46
    iget-object v3, v3, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 47
    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 51
    .line 52
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity;->c:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 55
    .line 56
    .line 57
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/fragment/J0;->p2(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lcom/auraudio/music/Activity/StartSecondActivity;->f:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 67
    .line 68
    invoke-virtual {v0, v1, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/J0;->Q:Z

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/J0;->X:Z

    .line 80
    .line 81
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 82
    .line 83
    invoke-virtual {v3, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setStart(Z)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v2}, LS7/e;->f()V

    .line 91
    .line 92
    .line 93
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    new-instance v3, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v4, "audio-meta-file://"

    .line 103
    .line 104
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 117
    .line 118
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/J0;->I:LS7/c;

    .line 119
    .line 120
    invoke-virtual {v2, v0, v3, v4}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->o2()V

    .line 125
    .line 126
    .line 127
    :goto_0
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/J0;->Q:Z

    .line 128
    .line 129
    :cond_3
    :goto_1
    return-void
.end method

.method public p0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/fragment/J0;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public final p2(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const-string p1, "TAG"

    .line 10
    .line 11
    const-string v0, "externalPlay"

    .line 12
    .line 13
    invoke-static {p1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final q2(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->r2()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->D2()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->H:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Lcom/auraudio/music/ui/fragment/J0$r;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/J0$r;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0;->H:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 17
    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->H:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 25
    .line 26
    .line 27
    new-instance p1, Lcom/auraudio/music/ui/fragment/J0$o;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/fragment/J0$o;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->n:Landroid/widget/ImageView;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->l:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 43
    .line 44
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$n;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$n;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setOnPlayClickListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar$b;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->m:Lcom/auraudio/music/ui/widgets/RepeatingImageButton;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->C2()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q:Landroid/widget/ImageButton;

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->o:Landroid/widget/ImageView;

    .line 66
    .line 67
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$a;

    .line 68
    .line 69
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$a;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->p:Landroid/widget/ImageView;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final r2()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->a:Landroid/view/View;

    .line 6
    .line 7
    const v3, 0x7f0a0715

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/lyric/b;-><init>(Landroid/app/Activity;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->O:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    new-instance v2, Lcom/auraudio/music/ui/fragment/J0$i;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/J0$i;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 24
    .line 25
    .line 26
    new-instance v3, Lcom/auraudio/music/ui/fragment/J0$j;

    .line 27
    .line 28
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/J0$j;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/ui/lyric/b;->b0(Landroid/view/ViewGroup;Landroid/view/View$OnClickListener;Lcom/auraudio/music/ui/lyric/b$n;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final s2(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->a4()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 12
    .line 13
    const-string v1, "mainMusicActivity ==null"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->i:Landroid/widget/ImageView;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->I:LS7/c;

    .line 25
    .line 26
    new-instance v3, Lcom/auraudio/music/ui/fragment/J0$c;

    .line 27
    .line 28
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/J0$c;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1, v1, v2, v3}, LS7/e;->t(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final t2()V
    .locals 2

    .line 1
    new-instance v0, LS7/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f08048d

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, LT7/d;->e:LT7/d;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$k;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$k;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Landroid/os/Handler;

    .line 40
    .line 41
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->I:LS7/c;

    .line 53
    .line 54
    return-void
.end method

.method public final u2(J)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0;->q1:Landroid/os/Handler;

    .line 14
    .line 15
    invoke-virtual {v1, v0, p1, p2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final v2()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k1:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k1:Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Long;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k1:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-lez v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->v2()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw v0
.end method

.method public final w2()J
    .locals 12

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    const-wide/16 v4, 0x3e8

    .line 15
    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    return-wide v4

    .line 19
    :cond_1
    iget-boolean v3, p0, Lcom/auraudio/music/ui/fragment/J0;->X:Z

    .line 20
    .line 21
    const-wide/16 v6, 0x1f4

    .line 22
    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    return-wide v6

    .line 26
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    iget-boolean v3, p0, Lcom/auraudio/music/ui/fragment/J0;->E:Z

    .line 37
    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    iget-wide v8, p0, Lcom/auraudio/music/ui/fragment/J0;->z:J

    .line 41
    .line 42
    const-wide/16 v10, -0x1

    .line 43
    .line 44
    cmp-long v3, v8, v10

    .line 45
    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    iput-wide v8, p0, Lcom/auraudio/music/ui/fragment/J0;->C:J

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    iget-wide v8, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 52
    .line 53
    cmp-long v3, v8, v1

    .line 54
    .line 55
    if-gez v3, :cond_4

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    int-to-long v8, v0

    .line 62
    :cond_4
    iput-wide v8, p0, Lcom/auraudio/music/ui/fragment/J0;->C:J

    .line 63
    .line 64
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v3, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->STOP:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 73
    .line 74
    if-ne v0, v3, :cond_5

    .line 75
    .line 76
    iput-wide v1, p0, Lcom/auraudio/music/ui/fragment/J0;->C:J

    .line 77
    .line 78
    :cond_5
    iget-wide v8, p0, Lcom/auraudio/music/ui/fragment/J0;->C:J

    .line 79
    .line 80
    cmp-long v0, v8, v1

    .line 81
    .line 82
    if-ltz v0, :cond_7

    .line 83
    .line 84
    iget-wide v10, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 85
    .line 86
    cmp-long v0, v10, v1

    .line 87
    .line 88
    if-lez v0, :cond_7

    .line 89
    .line 90
    iget v0, p0, Lcom/auraudio/music/ui/fragment/J0;->D:I

    .line 91
    .line 92
    int-to-long v1, v0

    .line 93
    cmp-long v3, v8, v1

    .line 94
    .line 95
    if-gtz v3, :cond_6

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_6
    int-to-long v0, v0

    .line 99
    sub-long/2addr v8, v0

    .line 100
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 101
    .line 102
    invoke-static {v8, v9}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->L:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 112
    .line 113
    mul-long v4, v4, v8

    .line 114
    .line 115
    iget-wide v1, p0, Lcom/auraudio/music/ui/fragment/J0;->v:J

    .line 116
    .line 117
    div-long/2addr v4, v1

    .line 118
    long-to-int v1, v4

    .line 119
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setProgress(I)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->k0:Lcom/auraudio/music/ui/lyric/b;

    .line 123
    .line 124
    long-to-int v1, v8

    .line 125
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/b;->w0(I)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 129
    .line 130
    .line 131
    move-result-wide v0

    .line 132
    iput-wide v0, p0, Lcom/auraudio/music/ui/fragment/J0;->h1:J

    .line 133
    .line 134
    iget-boolean v2, p0, Lcom/auraudio/music/ui/fragment/J0;->b1:Z

    .line 135
    .line 136
    if-eqz v2, :cond_8

    .line 137
    .line 138
    iget-boolean v2, p0, Lcom/auraudio/music/ui/fragment/J0;->g1:Z

    .line 139
    .line 140
    if-nez v2, :cond_8

    .line 141
    .line 142
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->k1:Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->v2()V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->isPlayLastSong:Ljava/lang/String;

    .line 160
    .line 161
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 162
    .line 163
    const/4 v3, 0x1

    .line 164
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_8

    .line 169
    .line 170
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->g:Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 171
    .line 172
    const/16 v1, 0x3e8

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setProgress(I)V

    .line 175
    .line 176
    .line 177
    :cond_8
    :goto_2
    return-wide v6
.end method

.method public final x2(IJ)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_6

    .line 10
    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    int-to-long p1, p1

    .line 20
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 21
    .line 22
    iput-wide v2, p0, Lcom/auraudio/music/ui/fragment/J0;->w:J

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    const-wide/16 v4, 0x1388

    .line 26
    .line 27
    cmp-long v6, p2, v4

    .line 28
    .line 29
    if-gez v6, :cond_1

    .line 30
    .line 31
    const-wide/16 v4, 0xa

    .line 32
    .line 33
    mul-long p2, p2, v4

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sub-long/2addr p2, v4

    .line 37
    const-wide/16 v4, 0x28

    .line 38
    .line 39
    mul-long p2, p2, v4

    .line 40
    .line 41
    const-wide/32 v4, 0xc350

    .line 42
    .line 43
    .line 44
    add-long/2addr p2, v4

    .line 45
    :goto_0
    iget-wide v4, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 46
    .line 47
    sub-long/2addr v4, p2

    .line 48
    cmp-long v6, v4, v2

    .line 49
    .line 50
    if-gez v6, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->previous()Z

    .line 53
    .line 54
    .line 55
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 56
    .line 57
    int-to-long v1, v1

    .line 58
    iget-wide v6, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 59
    .line 60
    add-long/2addr v6, v1

    .line 61
    iput-wide v6, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 62
    .line 63
    add-long/2addr v4, v1

    .line 64
    :cond_2
    iget-wide v1, p0, Lcom/auraudio/music/ui/fragment/J0;->w:J

    .line 65
    .line 66
    sub-long v1, p2, v1

    .line 67
    .line 68
    const-wide/16 v6, 0xfa

    .line 69
    .line 70
    cmp-long v3, v1, v6

    .line 71
    .line 72
    if-gtz v3, :cond_3

    .line 73
    .line 74
    if-gez p1, :cond_4

    .line 75
    .line 76
    :cond_3
    long-to-int v1, v4

    .line 77
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 78
    .line 79
    .line 80
    iput-wide p2, p0, Lcom/auraudio/music/ui/fragment/J0;->w:J

    .line 81
    .line 82
    :cond_4
    if-ltz p1, :cond_5

    .line 83
    .line 84
    iput-wide v4, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_5
    const-wide/16 p1, -0x1

    .line 88
    .line 89
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 90
    .line 91
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->w2()J

    .line 92
    .line 93
    .line 94
    :cond_6
    :goto_2
    return-void
.end method

.method public final y2(IJ)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    int-to-long p1, p1

    .line 19
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 20
    .line 21
    const-wide/16 p1, 0x0

    .line 22
    .line 23
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->w:J

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    const-wide/16 v2, 0x1388

    .line 27
    .line 28
    cmp-long v4, p2, v2

    .line 29
    .line 30
    if-gez v4, :cond_2

    .line 31
    .line 32
    const-wide/16 v2, 0xa

    .line 33
    .line 34
    mul-long p2, p2, v2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    sub-long/2addr p2, v2

    .line 38
    const-wide/16 v2, 0x28

    .line 39
    .line 40
    mul-long p2, p2, v2

    .line 41
    .line 42
    const-wide/32 v2, 0xc350

    .line 43
    .line 44
    .line 45
    add-long/2addr p2, v2

    .line 46
    :goto_0
    iget-wide v2, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 47
    .line 48
    add-long/2addr v2, p2

    .line 49
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 50
    .line 51
    int-to-long v4, v1

    .line 52
    cmp-long v1, v2, v4

    .line 53
    .line 54
    if-ltz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->next()Z

    .line 57
    .line 58
    .line 59
    iget-wide v6, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 60
    .line 61
    sub-long/2addr v6, v4

    .line 62
    iput-wide v6, p0, Lcom/auraudio/music/ui/fragment/J0;->y:J

    .line 63
    .line 64
    sub-long/2addr v2, v4

    .line 65
    :cond_3
    iget-wide v4, p0, Lcom/auraudio/music/ui/fragment/J0;->w:J

    .line 66
    .line 67
    sub-long v4, p2, v4

    .line 68
    .line 69
    const-wide/16 v6, 0xfa

    .line 70
    .line 71
    cmp-long v1, v4, v6

    .line 72
    .line 73
    if-gtz v1, :cond_4

    .line 74
    .line 75
    if-gez p1, :cond_5

    .line 76
    .line 77
    :cond_4
    long-to-int v1, v2

    .line 78
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 79
    .line 80
    .line 81
    iput-wide p2, p0, Lcom/auraudio/music/ui/fragment/J0;->w:J

    .line 82
    .line 83
    :cond_5
    if-ltz p1, :cond_6

    .line 84
    .line 85
    iput-wide v2, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_6
    const-wide/16 p1, -0x1

    .line 89
    .line 90
    iput-wide p1, p0, Lcom/auraudio/music/ui/fragment/J0;->x:J

    .line 91
    .line 92
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/J0;->w2()J

    .line 93
    .line 94
    .line 95
    :goto_2
    return-void
.end method

.method public final z2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0;->Z:Landroid/app/Activity;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/ui/fragment/J0$l;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/J0$l;-><init>(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->b4(Lcom/auraudio/music/Activity/MainMusicActivity$h;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
