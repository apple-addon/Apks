.class public Lf6/f;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf6/f$b;,
        Lf6/f$e;,
        Lf6/f$d;,
        Lf6/f$c;,
        Lf6/f$a;
    }
.end annotation


# static fields
.field public static final j:I = 0x0

.field public static final k:I = 0x1

.field public static final l:Ljava/lang/String; = "TidalPlaylistInfoItemAd"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp6/c;",
            ">;"
        }
    .end annotation
.end field

.field public c:I

.field public d:I

.field public e:Z

.field public f:Z

.field public g:Landroid/widget/ListView;

.field public h:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

.field public i:Lf6/f$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/ListView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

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
    iput-object v0, p0, Lf6/f;->b:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lf6/f;->c:I

    .line 13
    .line 14
    iput v0, p0, Lf6/f;->d:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lf6/f;->e:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lf6/f;->f:Z

    .line 20
    .line 21
    iput-object p1, p0, Lf6/f;->a:Landroid/content/Context;

    .line 22
    .line 23
    iput-object p2, p0, Lf6/f;->g:Landroid/widget/ListView;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic a(Lf6/f;)Lf6/f$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lf6/f;->i:Lf6/f$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lf6/f;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lf6/f;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public c(I)V
    .locals 2

    .line 1
    iput p1, p0, Lf6/f;->c:I

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 16
    .line 17
    iput-object v0, p0, Lf6/f;->h:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 18
    .line 19
    :cond_0
    iput p1, p0, Lf6/f;->c:I

    .line 20
    .line 21
    return-void
.end method

.method public d(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp6/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lf6/f;->b:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lf6/f;->b:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lp6/c;

    .line 23
    .line 24
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public e(I)V
    .locals 0

    .line 1
    iput p1, p0, Lf6/f;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lf6/f;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lf6/f;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    new-instance p2, Lf6/f$e;

    .line 5
    .line 6
    invoke-direct {p2}, Lf6/f$e;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lf6/f;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0d02d6

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f0a04b5

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroid/widget/TextView;

    .line 30
    .line 31
    iput-object v1, p2, Lf6/f$e;->a:Landroid/widget/TextView;

    .line 32
    .line 33
    const v1, 0x7f0a04b7

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroid/widget/TextView;

    .line 41
    .line 42
    iput-object v1, p2, Lf6/f$e;->b:Landroid/widget/TextView;

    .line 43
    .line 44
    const v1, 0x7f0a07dd

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroid/widget/ImageView;

    .line 52
    .line 53
    iput-object v1, p2, Lf6/f$e;->c:Landroid/widget/ImageView;

    .line 54
    .line 55
    const v1, 0x7f0a06cc

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/widget/ImageView;

    .line 63
    .line 64
    iput-object v1, p2, Lf6/f$e;->d:Landroid/widget/ImageView;

    .line 65
    .line 66
    const v1, 0x7f0a056d

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Landroid/widget/ImageView;

    .line 74
    .line 75
    iput-object v1, p2, Lf6/f$e;->e:Landroid/widget/ImageView;

    .line 76
    .line 77
    const v1, 0x7f0a05e3

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Landroid/widget/TextView;

    .line 85
    .line 86
    iput-object v1, p2, Lf6/f$e;->f:Landroid/widget/TextView;

    .line 87
    .line 88
    invoke-virtual {v0, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Lf6/f$e;

    .line 97
    .line 98
    move-object v5, v0

    .line 99
    move-object v0, p2

    .line 100
    move-object p2, v5

    .line 101
    :goto_0
    iget-object v1, p0, Lf6/f;->b:Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Lp6/c;

    .line 108
    .line 109
    iget-object v2, p2, Lf6/f$e;->d:Landroid/widget/ImageView;

    .line 110
    .line 111
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object v2, p2, Lf6/f$e;->a:Landroid/widget/TextView;

    .line 119
    .line 120
    invoke-virtual {v1}, Lp6/c;->b()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, p2, Lf6/f$e;->b:Landroid/widget/TextView;

    .line 128
    .line 129
    invoke-virtual {v1}, Lp6/c;->d()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 134
    .line 135
    .line 136
    iget-object v2, p2, Lf6/f$e;->d:Landroid/widget/ImageView;

    .line 137
    .line 138
    new-instance v3, Lf6/f$d;

    .line 139
    .line 140
    invoke-direct {v3, p0}, Lf6/f$d;-><init>(Lf6/f;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 144
    .line 145
    .line 146
    iget-object v2, p2, Lf6/f$e;->f:Landroid/widget/TextView;

    .line 147
    .line 148
    add-int/lit8 v3, p1, 0x1

    .line 149
    .line 150
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, p0, Lf6/f;->b:Ljava/util/List;

    .line 158
    .line 159
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    check-cast v2, Lp6/c;

    .line 164
    .line 165
    invoke-virtual {v2}, Lp6/c;->c()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    iget-object v3, p2, Lf6/f$e;->e:Landroid/widget/ImageView;

    .line 170
    .line 171
    const-string v4, "HI_RES"

    .line 172
    .line 173
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-eqz v2, :cond_1

    .line 178
    .line 179
    const/4 v2, 0x0

    .line 180
    goto :goto_1

    .line 181
    :cond_1
    const/16 v2, 0x8

    .line 182
    .line 183
    :goto_1
    invoke-virtual {v3, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    iget v2, p0, Lf6/f;->d:I

    .line 187
    .line 188
    if-ne v2, p1, :cond_2

    .line 189
    .line 190
    iget-object v2, p0, Lf6/f;->a:Landroid/content/Context;

    .line 191
    .line 192
    iget-object v3, p2, Lf6/f$e;->a:Landroid/widget/TextView;

    .line 193
    .line 194
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 195
    .line 196
    .line 197
    :cond_2
    iget v2, p0, Lf6/f;->c:I

    .line 198
    .line 199
    if-eq v2, p1, :cond_3

    .line 200
    .line 201
    iget-object v2, p0, Lf6/f;->h:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 202
    .line 203
    if-eqz v2, :cond_4

    .line 204
    .line 205
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {v1}, Lp6/c;->a()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_4

    .line 216
    .line 217
    :cond_3
    iget-object v2, p0, Lf6/f;->a:Landroid/content/Context;

    .line 218
    .line 219
    iget-object v3, p2, Lf6/f$e;->a:Landroid/widget/TextView;

    .line 220
    .line 221
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 222
    .line 223
    .line 224
    :cond_4
    iget v2, p0, Lf6/f;->c:I

    .line 225
    .line 226
    if-ne v2, p1, :cond_5

    .line 227
    .line 228
    iget-object v2, p0, Lf6/f;->h:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 229
    .line 230
    if-eqz v2, :cond_5

    .line 231
    .line 232
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {v1}, Lp6/c;->a()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    if-nez v1, :cond_6

    .line 243
    .line 244
    :cond_5
    iget v1, p0, Lf6/f;->d:I

    .line 245
    .line 246
    if-eq v1, p1, :cond_6

    .line 247
    .line 248
    iget-object p1, p2, Lf6/f$e;->a:Landroid/widget/TextView;

    .line 249
    .line 250
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 251
    .line 252
    .line 253
    :cond_6
    return-object v0
.end method

.method public getViewTypeCount()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public setOnOptionClickListener(Lf6/f$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf6/f;->i:Lf6/f$b;

    .line 2
    .line 3
    return-void
.end method
