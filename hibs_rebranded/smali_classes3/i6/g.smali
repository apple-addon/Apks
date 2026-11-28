.class public Li6/g;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li6/g$b;,
        Li6/g$d;,
        Li6/g$c;
    }
.end annotation


# static fields
.field public static final i:I = 0x0

.field public static final j:I = 0x1

.field public static final k:Ljava/lang/String; = "SonyPlaylistInfoItemAda"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public c:I

.field public d:I

.field public e:Z

.field public f:Z

.field public g:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

.field public h:Li6/g$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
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
    iput-object v0, p0, Li6/g;->b:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Li6/g;->c:I

    .line 13
    .line 14
    iput v0, p0, Li6/g;->d:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Li6/g;->e:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Li6/g;->f:Z

    .line 20
    .line 21
    iput-object p1, p0, Li6/g;->a:Landroid/content/Context;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic a(Li6/g;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Li6/g;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Li6/g;)Li6/g$b;
    .locals 0

    .line 1
    iget-object p0, p0, Li6/g;->h:Li6/g$b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    iget-object v1, p0, Li6/g;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Li6/g;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object v1, LO2/c;->f:LO2/c;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const v1, 0x7f08048f

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, LI2/b;->y0(I)LI2/b;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Li6/g$a;

    .line 36
    .line 37
    invoke-direct {v1, p0, v0}, Li6/g$a;-><init>(Li6/g;Landroid/widget/ImageView;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public d(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Li6/g;->g:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Li6/g;->c:I

    .line 18
    .line 19
    return-void
.end method

.method public e(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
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
    iget-object v0, p0, Li6/g;->b:Ljava/util/List;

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
    iget-object v1, p0, Li6/g;->b:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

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

.method public f(I)V
    .locals 0

    .line 1
    iput p1, p0, Li6/g;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Li6/g;->b:Ljava/util/List;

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
    iget-object v0, p0, Li6/g;->b:Ljava/util/List;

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
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    new-instance p2, Li6/g$d;

    .line 5
    .line 6
    invoke-direct {p2}, Li6/g$d;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Li6/g;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0d02bf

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
    iput-object v1, p2, Li6/g$d;->a:Landroid/widget/TextView;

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
    iput-object v1, p2, Li6/g$d;->b:Landroid/widget/TextView;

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
    iput-object v1, p2, Li6/g$d;->c:Landroid/widget/ImageView;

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
    iput-object v1, p2, Li6/g$d;->d:Landroid/widget/ImageView;

    .line 65
    .line 66
    const v1, 0x7f0a04b4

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
    iput-object v1, p2, Li6/g$d;->e:Landroid/widget/ImageView;

    .line 76
    .line 77
    const v1, 0x7f0a04a8

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Landroid/widget/LinearLayout;

    .line 85
    .line 86
    iput-object v1, p2, Li6/g$d;->f:Landroid/widget/LinearLayout;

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
    check-cast v0, Li6/g$d;

    .line 97
    .line 98
    move-object v4, v0

    .line 99
    move-object v0, p2

    .line 100
    move-object p2, v4

    .line 101
    :goto_0
    iget-object v1, p2, Li6/g$d;->d:Landroid/widget/ImageView;

    .line 102
    .line 103
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Li6/g;->b:Ljava/util/List;

    .line 111
    .line 112
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 117
    .line 118
    iget-object v2, p2, Li6/g$d;->a:Landroid/widget/TextView;

    .line 119
    .line 120
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, p2, Li6/g$d;->b:Landroid/widget/TextView;

    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 134
    .line 135
    .line 136
    iget-object v2, p2, Li6/g$d;->d:Landroid/widget/ImageView;

    .line 137
    .line 138
    new-instance v3, Li6/g$c;

    .line 139
    .line 140
    invoke-direct {v3, p0}, Li6/g$c;-><init>(Li6/g;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 144
    .line 145
    .line 146
    iget-object v2, p0, Li6/g;->a:Landroid/content/Context;

    .line 147
    .line 148
    invoke-static {v2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {v2, v3}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v2}, LI2/g;->K0()LI2/c;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    sget-object v3, LO2/c;->f:LO2/c;

    .line 165
    .line 166
    invoke-virtual {v2, v3}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    iget-object v3, p2, Li6/g$d;->e:Landroid/widget/ImageView;

    .line 171
    .line 172
    invoke-virtual {v2, v3}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 173
    .line 174
    .line 175
    iget v2, p0, Li6/g;->d:I

    .line 176
    .line 177
    if-ne v2, p1, :cond_1

    .line 178
    .line 179
    iget-object v2, p0, Li6/g;->a:Landroid/content/Context;

    .line 180
    .line 181
    iget-object v3, p2, Li6/g$d;->a:Landroid/widget/TextView;

    .line 182
    .line 183
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 184
    .line 185
    .line 186
    :cond_1
    iget v2, p0, Li6/g;->c:I

    .line 187
    .line 188
    if-eq v2, p1, :cond_2

    .line 189
    .line 190
    iget-object v2, p0, Li6/g;->g:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 191
    .line 192
    if-eqz v2, :cond_3

    .line 193
    .line 194
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-eqz v2, :cond_3

    .line 205
    .line 206
    :cond_2
    iget-object v2, p0, Li6/g;->a:Landroid/content/Context;

    .line 207
    .line 208
    iget-object v3, p2, Li6/g$d;->a:Landroid/widget/TextView;

    .line 209
    .line 210
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 211
    .line 212
    .line 213
    :cond_3
    iget v2, p0, Li6/g;->c:I

    .line 214
    .line 215
    if-ne v2, p1, :cond_4

    .line 216
    .line 217
    iget-object v2, p0, Li6/g;->g:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 218
    .line 219
    if-eqz v2, :cond_4

    .line 220
    .line 221
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    if-nez v2, :cond_5

    .line 232
    .line 233
    :cond_4
    iget v2, p0, Li6/g;->d:I

    .line 234
    .line 235
    if-eq v2, p1, :cond_5

    .line 236
    .line 237
    iget-object p1, p2, Li6/g$d;->a:Landroid/widget/TextView;

    .line 238
    .line 239
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 240
    .line 241
    .line 242
    :cond_5
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLabelList()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    iget-object p3, p2, Li6/g$d;->f:Landroid/widget/LinearLayout;

    .line 247
    .line 248
    invoke-virtual {p3}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object p3

    .line 252
    check-cast p3, Ljava/lang/String;

    .line 253
    .line 254
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-nez v1, :cond_7

    .line 259
    .line 260
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result p3

    .line 264
    if-nez p3, :cond_8

    .line 265
    .line 266
    iget-object p3, p2, Li6/g$d;->f:Landroid/widget/LinearLayout;

    .line 267
    .line 268
    invoke-virtual {p3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 269
    .line 270
    .line 271
    const-class p3, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 272
    .line 273
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 274
    .line 275
    .line 276
    move-result-object p3

    .line 277
    if-eqz p3, :cond_8

    .line 278
    .line 279
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-lez v1, :cond_8

    .line 284
    .line 285
    const/4 v1, 0x0

    .line 286
    :goto_1
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    if-ge v1, v2, :cond_6

    .line 291
    .line 292
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 297
    .line 298
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    invoke-virtual {p0, v2}, Li6/g;->c(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    iget-object v3, p2, Li6/g$d;->f:Landroid/widget/LinearLayout;

    .line 307
    .line 308
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 309
    .line 310
    .line 311
    add-int/lit8 v1, v1, 0x1

    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_6
    iget-object p2, p2, Li6/g$d;->f:Landroid/widget/LinearLayout;

    .line 315
    .line 316
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    goto :goto_2

    .line 320
    :cond_7
    iget-object p1, p2, Li6/g$d;->f:Landroid/widget/LinearLayout;

    .line 321
    .line 322
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 323
    .line 324
    .line 325
    :cond_8
    :goto_2
    return-object v0
.end method

.method public getViewTypeCount()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public setOnOptionClickListener(Li6/g$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li6/g;->h:Li6/g$b;

    .line 2
    .line 3
    return-void
.end method
