.class public Lf9/b;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# instance fields
.field public H:J

.field public L:Ljava/lang/String;

.field public M:Z

.field public Q:Z

.field public T:I

.field public U:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public V:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public W:I

.field public X:Z

.field public final Y:Ljava/util/HashSet;

.field public final Z:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final a0:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lcom/apple/android/medialibrary/results/l;

.field public d:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public f:[Lcom/apple/android/music/model/CollectionItemView;

.field public g:LZ6/f$a;

.field public h:Landroid/content/Context;

.field public j:I

.field public k:Lcom/apple/android/music/model/CollectionItemView;

.field public final l:I

.field public final x:Ljava/lang/String;

.field public y:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 46
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    const/4 v0, 0x0

    .line 47
    iput-object v0, p0, Lf9/b;->f:[Lcom/apple/android/music/model/CollectionItemView;

    const/4 v0, 0x0

    .line 48
    iput v0, p0, Lf9/b;->j:I

    const-wide/16 v1, 0x0

    .line 49
    iput-wide v1, p0, Lf9/b;->H:J

    .line 50
    iput-boolean v0, p0, Lf9/b;->M:Z

    .line 51
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lf9/b;->U:Ljava/util/List;

    const/4 v0, 0x1

    .line 52
    iput-boolean v0, p0, Lf9/b;->X:Z

    .line 53
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lf9/b;->Y:Ljava/util/HashSet;

    .line 54
    new-instance v0, LF/a;

    const/16 v1, 0x1f4

    .line 55
    invoke-direct {v0, v1}, LF/b0;-><init>(I)V

    .line 56
    iput-object v0, p0, Lf9/b;->Z:LF/a;

    .line 57
    new-instance v0, LF/a;

    .line 58
    invoke-direct {v0, v1}, LF/b0;-><init>(I)V

    .line 59
    iput-object v0, p0, Lf9/b;->a0:LF/a;

    return-void
.end method

.method public constructor <init>(ILandroid/content/Context;Ljava/lang/String;Ljava/util/List;)V
    .locals 3

    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lf9/b;->f:[Lcom/apple/android/music/model/CollectionItemView;

    const/4 v0, 0x0

    .line 25
    iput v0, p0, Lf9/b;->j:I

    const-wide/16 v1, 0x0

    .line 26
    iput-wide v1, p0, Lf9/b;->H:J

    .line 27
    iput-boolean v0, p0, Lf9/b;->M:Z

    .line 28
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lf9/b;->U:Ljava/util/List;

    const/4 v1, 0x1

    .line 29
    iput-boolean v1, p0, Lf9/b;->X:Z

    .line 30
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, Lf9/b;->Y:Ljava/util/HashSet;

    .line 31
    new-instance v1, LF/a;

    const/16 v2, 0x1f4

    .line 32
    invoke-direct {v1, v2}, LF/b0;-><init>(I)V

    .line 33
    iput-object v1, p0, Lf9/b;->Z:LF/a;

    .line 34
    new-instance v1, LF/a;

    .line 35
    invoke-direct {v1, v2}, LF/b0;-><init>(I)V

    .line 36
    iput-object v1, p0, Lf9/b;->a0:LF/a;

    .line 37
    iput-object p4, p0, Lf9/b;->e:Ljava/util/List;

    .line 38
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lf9/b;->h:Landroid/content/Context;

    .line 39
    iget-object p2, p0, Lf9/b;->e:Ljava/util/List;

    if-eqz p2, :cond_0

    .line 40
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    iput p2, p0, Lf9/b;->j:I

    .line 41
    new-array p4, p2, [Lcom/apple/android/music/model/CollectionItemView;

    iput-object p4, p0, Lf9/b;->f:[Lcom/apple/android/music/model/CollectionItemView;

    if-nez p2, :cond_1

    .line 42
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    goto :goto_0

    .line 43
    :cond_0
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 44
    :cond_1
    :goto_0
    iput-object p3, p0, Lf9/b;->x:Ljava/lang/String;

    .line 45
    iput p1, p0, Lf9/b;->l:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lf9/b;->f:[Lcom/apple/android/music/model/CollectionItemView;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lf9/b;->j:I

    const-wide/16 v1, 0x0

    .line 4
    iput-wide v1, p0, Lf9/b;->H:J

    .line 5
    iput-boolean v0, p0, Lf9/b;->M:Z

    .line 6
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lf9/b;->U:Ljava/util/List;

    const/4 v1, 0x1

    .line 7
    iput-boolean v1, p0, Lf9/b;->X:Z

    .line 8
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, Lf9/b;->Y:Ljava/util/HashSet;

    .line 9
    new-instance v1, LF/a;

    const/16 v2, 0x1f4

    .line 10
    invoke-direct {v1, v2}, LF/b0;-><init>(I)V

    .line 11
    iput-object v1, p0, Lf9/b;->Z:LF/a;

    .line 12
    new-instance v1, LF/a;

    .line 13
    invoke-direct {v1, v2}, LF/b0;-><init>(I)V

    .line 14
    iput-object v1, p0, Lf9/b;->a0:LF/a;

    .line 15
    iput-object p2, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lf9/b;->h:Landroid/content/Context;

    .line 17
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result p1

    iput p1, p0, Lf9/b;->j:I

    if-nez p1, :cond_1

    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    goto :goto_0

    .line 20
    :cond_0
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 21
    :cond_1
    :goto_0
    iput-object p3, p0, Lf9/b;->x:Ljava/lang/String;

    .line 22
    iput p4, p0, Lf9/b;->l:I

    return-void
.end method


# virtual methods
.method public final addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf9/b;->g:LZ6/f$a;

    .line 2
    .line 3
    return-void
.end method

.method public final f(I)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lf9/b;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lf9/b;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 6

    .line 1
    iget-object v0, p0, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget v1, p0, Lf9/b;->j:I

    .line 6
    .line 7
    if-lez v1, :cond_3

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Lf9/b$a;

    .line 12
    .line 13
    iget-object p0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 14
    .line 15
    const v0, 0x7f140863

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {p1, p0}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    const/4 v1, 0x1

    .line 27
    if-ne p1, v1, :cond_1

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    const/4 v0, 0x2

    .line 31
    if-ne p1, v0, :cond_2

    .line 32
    .line 33
    new-instance p1, Lf9/b$b;

    .line 34
    .line 35
    iget-object p0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 36
    .line 37
    const v0, 0x7f14018f

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-direct {p1, p0}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object p1

    .line 48
    :cond_2
    add-int/lit8 p1, p1, -0x3

    .line 49
    .line 50
    :cond_3
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    goto :goto_1

    .line 60
    :cond_4
    iget-object v0, p0, Lf9/b;->e:Ljava/util/List;

    .line 61
    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-lez v0, :cond_6

    .line 69
    .line 70
    if-ltz p1, :cond_6

    .line 71
    .line 72
    iget-object v0, p0, Lf9/b;->e:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-ge p1, v0, :cond_6

    .line 79
    .line 80
    :try_start_0
    iget-object v0, p0, Lf9/b;->f:[Lcom/apple/android/music/model/CollectionItemView;

    .line 81
    .line 82
    aget-object v0, v0, p1

    .line 83
    .line 84
    if-eqz v0, :cond_5

    .line 85
    .line 86
    :catch_0
    :goto_0
    move-object p1, v0

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    iget-object v0, p0, Lf9/b;->e:Ljava/util/List;

    .line 89
    .line 90
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 97
    .line 98
    .line 99
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 100
    :try_start_1
    iget-object v2, p0, Lf9/b;->f:[Lcom/apple/android/music/model/CollectionItemView;

    .line 101
    .line 102
    aput-object v0, v2, p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :catch_1
    :cond_6
    move-object p1, v1

    .line 106
    :goto_1
    if-eqz p1, :cond_12

    .line 107
    .line 108
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    const/16 v1, 0x21

    .line 113
    .line 114
    if-eq v0, v1, :cond_d

    .line 115
    .line 116
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    const/16 v2, 0x1a

    .line 121
    .line 122
    if-ne v0, v2, :cond_7

    .line 123
    .line 124
    goto/16 :goto_3

    .line 125
    .line 126
    :cond_7
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    const/16 v1, 0x1b

    .line 131
    .line 132
    if-ne v0, v1, :cond_9

    .line 133
    .line 134
    move-object v0, p1

    .line 135
    check-cast v0, Lcom/apple/android/music/model/BaseShow;

    .line 136
    .line 137
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseShow;->getTrackNumber()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    move-object v2, p1

    .line 142
    check-cast v2, Lcom/apple/android/music/model/TvEpisode;

    .line 143
    .line 144
    invoke-virtual {v2}, Lcom/apple/android/music/model/TvEpisode;->getEpisodeTypeDisplayName()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    if-eqz v2, :cond_8

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_8
    iget-object v2, p0, Lf9/b;->h:Landroid/content/Context;

    .line 152
    .line 153
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    const v3, 0x7f1404ab

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    :goto_2
    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-interface {p1, v1}, Lcom/apple/android/music/model/CollectionItemView;->setSubTitle(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v0}, Lf9/b;->o(Lcom/apple/android/music/model/BaseShow;)I

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseShow;->setBookMarkPercentage(I)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_5

    .line 183
    .line 184
    :cond_9
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    const/16 v1, 0x1e

    .line 189
    .line 190
    if-ne v0, v1, :cond_f

    .line 191
    .line 192
    move-object v0, p1

    .line 193
    check-cast v0, Lcom/apple/android/music/model/BaseShow;

    .line 194
    .line 195
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 196
    .line 197
    .line 198
    move-result-wide v1

    .line 199
    const-wide/16 v3, 0x0

    .line 200
    .line 201
    cmp-long v3, v1, v3

    .line 202
    .line 203
    if-lez v3, :cond_c

    .line 204
    .line 205
    const-wide/32 v3, 0xea60

    .line 206
    .line 207
    .line 208
    div-long/2addr v1, v3

    .line 209
    long-to-int v1, v1

    .line 210
    div-int/lit8 v2, v1, 0x3c

    .line 211
    .line 212
    rem-int/lit8 v1, v1, 0x3c

    .line 213
    .line 214
    new-instance v3, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 217
    .line 218
    .line 219
    if-lez v2, :cond_a

    .line 220
    .line 221
    iget-object v4, p0, Lf9/b;->h:Landroid/content/Context;

    .line 222
    .line 223
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    const v5, 0x7f1409e7

    .line 236
    .line 237
    .line 238
    invoke-virtual {v4, v5, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v2, " "

    .line 246
    .line 247
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    :cond_a
    if-lez v1, :cond_b

    .line 251
    .line 252
    iget-object v2, p0, Lf9/b;->h:Landroid/content/Context;

    .line 253
    .line 254
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    const v4, 0x7f1409e8

    .line 267
    .line 268
    .line 269
    invoke-virtual {v2, v4, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    :cond_b
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-interface {p1, v1}, Lcom/apple/android/music/model/CollectionItemView;->setSubTitle(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    :cond_c
    invoke-virtual {p0, v0}, Lf9/b;->o(Lcom/apple/android/music/model/BaseShow;)I

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseShow;->setBookMarkPercentage(I)V

    .line 288
    .line 289
    .line 290
    goto :goto_5

    .line 291
    :cond_d
    :goto_3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-ne v0, v1, :cond_e

    .line 296
    .line 297
    move-object v0, p1

    .line 298
    check-cast v0, Lcom/apple/android/music/model/Show;

    .line 299
    .line 300
    invoke-virtual {v0}, Lcom/apple/android/music/model/Show;->getEpisodeCount()I

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    goto :goto_4

    .line 305
    :cond_e
    move-object v0, p1

    .line 306
    check-cast v0, Lcom/apple/android/music/model/BaseShow;

    .line 307
    .line 308
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    :goto_4
    iget-object v1, p0, Lf9/b;->h:Landroid/content/Context;

    .line 313
    .line 314
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    const v3, 0x7f12002c

    .line 327
    .line 328
    .line 329
    invoke-virtual {v1, v3, v0, v2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    invoke-interface {p1, v0}, Lcom/apple/android/music/model/CollectionItemView;->setSubTitle(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    :cond_f
    :goto_5
    instance-of v0, p1, Lcom/apple/android/music/model/Song;

    .line 337
    .line 338
    if-eqz v0, :cond_11

    .line 339
    .line 340
    invoke-virtual {p0, p1}, Lf9/b;->r(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_10

    .line 345
    .line 346
    iget-boolean p0, p0, Lf9/b;->M:Z

    .line 347
    .line 348
    invoke-interface {p1, p0}, Lcom/apple/android/music/model/CollectionItemView;->setPlaying(Z)V

    .line 349
    .line 350
    .line 351
    goto :goto_6

    .line 352
    :cond_10
    const/4 p0, 0x0

    .line 353
    invoke-interface {p1, p0}, Lcom/apple/android/music/model/CollectionItemView;->setPlaying(Z)V

    .line 354
    .line 355
    .line 356
    :cond_11
    :goto_6
    return-object p1

    .line 357
    :cond_12
    return-object v1
.end method

.method public getItemCount()I
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lf9/b;->e:Ljava/util/List;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    :cond_1
    iget v0, p0, Lf9/b;->j:I

    .line 17
    .line 18
    iget-object p0, p0, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    :cond_2
    add-int/2addr v0, v1

    .line 24
    return v0

    .line 25
    :cond_3
    return v1
.end method

.method public final isEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget p0, p0, Lf9/b;->j:I

    .line 16
    .line 17
    if-lez p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final n(Ljava/util/Vector;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lf9/b;->V:Ljava/util/HashMap;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lf9/b;->V:Ljava/util/HashMap;

    .line 20
    .line 21
    :cond_0
    iget v1, p0, Lf9/b;->W:I

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/util/Vector;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, LN6/k;

    .line 38
    .line 39
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget-object v3, p0, Lf9/b;->V:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    iget-object v5, v2, LN6/k;->a:Ljava/lang/String;

    .line 53
    .line 54
    new-instance v6, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 55
    .line 56
    invoke-direct {v6, v5}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    int-to-long v3, v1

    .line 63
    iget-wide v1, v2, LN6/k;->c:J

    .line 64
    .line 65
    add-long/2addr v3, v1

    .line 66
    const-wide/16 v1, 0x1

    .line 67
    .line 68
    add-long/2addr v3, v1

    .line 69
    long-to-int v1, v3

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    return-object v0
.end method

.method public final o(Lcom/apple/android/music/model/BaseShow;)I
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getBookMarkPercentage()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lf9/b;->Y:Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance v1, LU9/d;

    .line 21
    .line 22
    iget-object p0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 23
    .line 24
    invoke-direct {v1, p0}, LU9/d;-><init>(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    new-instance p0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p0}, LU9/d;->a(Ljava/util/ArrayList;)LF/a;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    iget v0, p0, LF/b0;->c:I

    .line 51
    .line 52
    if-nez v0, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, v0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, LU9/b;

    .line 64
    .line 65
    if-eqz p0, :cond_2

    .line 66
    .line 67
    iget-wide v0, p0, LU9/b;->b:J

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 70
    .line 71
    .line 72
    move-result-wide v2

    .line 73
    const-wide/16 v4, 0x0

    .line 74
    .line 75
    cmp-long p0, v2, v4

    .line 76
    .line 77
    if-lez p0, :cond_2

    .line 78
    .line 79
    const-wide/32 v2, 0x186a0

    .line 80
    .line 81
    .line 82
    mul-long/2addr v0, v2

    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 84
    .line 85
    .line 86
    move-result-wide p0

    .line 87
    div-long/2addr v0, p0

    .line 88
    long-to-int p0, v0

    .line 89
    return p0

    .line 90
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 91
    return p0

    .line 92
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseShow;->getBookMarkPercentage()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    return p0
.end method

.method public final p(JLjava/lang/String;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/b;->Z:LF/a;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_0
    iget-object p0, p0, Lf9/b;->a0:LF/a;

    .line 29
    .line 30
    invoke-virtual {p0, p3}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, p3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_1
    const/4 p0, -0x1

    .line 48
    return p0
.end method

.method public final r(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 4

    .line 1
    iget-wide v0, p0, Lf9/b;->H:J

    .line 2
    .line 3
    iget-object p0, p0, Lf9/b;->L:Ljava/lang/String;

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v2, v0, v2

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    cmp-long v0, v0, v2

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    :cond_0
    if-eqz p0, :cond_2

    .line 20
    .line 21
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    :cond_1
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lf9/b;->X:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 14
    .line 15
    iput-object v0, p0, Lf9/b;->f:[Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iput-object v0, p0, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    iput-object v0, p0, Lf9/b;->V:Ljava/util/HashMap;

    .line 20
    .line 21
    return-void
.end method

.method public removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public t(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/b;->y:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    iput-object v0, p0, Lf9/b;->y:Ljava/util/ArrayList;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lf9/b;->y:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0
.end method
