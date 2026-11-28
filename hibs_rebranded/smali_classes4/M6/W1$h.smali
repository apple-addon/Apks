.class public LM6/W1$h;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/W1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/W1$h$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:I

.field public d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

.field public final synthetic e:LM6/W1;


# direct methods
.method public constructor <init>(LM6/W1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/W1$h;->e:LM6/W1;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LM6/W1$h;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, LM6/W1$h;->b:I

    .line 15
    .line 16
    iput p1, p0, LM6/W1$h;->c:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(LM6/W1$h;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/W1$h;->c(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(I)V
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
    iput-object v0, p0, LM6/W1$h;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, LM6/W1$h;->b:I

    .line 18
    .line 19
    return-void
.end method

.method public final c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LM6/W1$h;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LM6/W1$h;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 26
    .line 27
    iput-object p1, p0, LM6/W1$h;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, LM6/W1$h;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, LM6/W1$h;->a:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/W1$h;->a:Ljava/util/List;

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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_1

    .line 3
    .line 4
    iget-object p2, p0, LM6/W1$h;->e:LM6/W1;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f0d028f

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, LM6/W1$h$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, LM6/W1$h$a;-><init>(LM6/W1$h;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v1, v0, LM6/W1$h$a;->c:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v1, 0x7f0a04b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v1, v0, LM6/W1$h$a;->b:Landroid/widget/TextView;

    .line 47
    .line 48
    const v1, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v1, v0, LM6/W1$h$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a06cc

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v1, v0, LM6/W1$h$a;->d:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v1, 0x7f0a01fb

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/LinearLayout;

    .line 78
    .line 79
    iput-object v1, v0, LM6/W1$h$a;->e:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    iget-object v1, p0, LM6/W1$h;->e:LM6/W1;

    .line 82
    .line 83
    invoke-static {v1}, LM6/W1;->H1(LM6/W1;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_0

    .line 88
    .line 89
    iget-object v1, v0, LM6/W1$h$a;->d:Landroid/widget/ImageView;

    .line 90
    .line 91
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    iget-object v1, v0, LM6/W1$h$a;->d:Landroid/widget/ImageView;

    .line 96
    .line 97
    const/4 v2, 0x4

    .line 98
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 99
    .line 100
    .line 101
    :goto_0
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, LM6/W1$h$a;

    .line 110
    .line 111
    :goto_1
    iget-object v1, p0, LM6/W1$h;->a:Ljava/util/List;

    .line 112
    .line 113
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;

    .line 118
    .line 119
    iget-object v2, p0, LM6/W1$h;->e:LM6/W1;

    .line 120
    .line 121
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iget-object v4, v0, LM6/W1$h$a;->c:Landroid/widget/ImageView;

    .line 126
    .line 127
    invoke-static {v2, v3, v4}, LM6/W1;->M1(LM6/W1;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 128
    .line 129
    .line 130
    iget-object v2, v0, LM6/W1$h$a;->d:Landroid/widget/ImageView;

    .line 131
    .line 132
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    iget-object v2, v0, LM6/W1$h$a;->b:Landroid/widget/TextView;

    .line 140
    .line 141
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    iget-object v2, v0, LM6/W1$h$a;->a:Landroid/widget/TextView;

    .line 149
    .line 150
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v0, LM6/W1$h$a;->e:Landroid/widget/LinearLayout;

    .line 158
    .line 159
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 160
    .line 161
    .line 162
    iget-object v2, p0, LM6/W1$h;->e:LM6/W1;

    .line 163
    .line 164
    invoke-static {v2}, LM6/W1;->H1(LM6/W1;)Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    const/4 v3, 0x0

    .line 169
    if-eqz v2, :cond_2

    .line 170
    .line 171
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getLabelList()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    if-nez v4, :cond_3

    .line 180
    .line 181
    const-class v4, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 182
    .line 183
    invoke-static {v2, v4}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    if-eqz v2, :cond_3

    .line 188
    .line 189
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-lez v4, :cond_3

    .line 194
    .line 195
    :goto_2
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-ge v3, v4, :cond_3

    .line 200
    .line 201
    iget-object v4, p0, LM6/W1$h;->e:LM6/W1;

    .line 202
    .line 203
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    check-cast v5, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;

    .line 208
    .line 209
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/online/sony/bean/AlbumLabel;->getUrl()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    invoke-static {v4, v5}, LM6/W1;->N1(LM6/W1;Ljava/lang/String;)Landroid/widget/ImageView;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    iget-object v5, v0, LM6/W1$h$a;->e:Landroid/widget/LinearLayout;

    .line 218
    .line 219
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 220
    .line 221
    .line 222
    add-int/lit8 v3, v3, 0x1

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_2
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getLabelList4Download()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-nez v4, :cond_3

    .line 234
    .line 235
    const-class v4, Lcom/auraudio/music/smartplayer/online/sony/bean/DownloadAlbumLabel;

    .line 236
    .line 237
    invoke-static {v2, v4}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayList(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    if-eqz v2, :cond_3

    .line 242
    .line 243
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 244
    .line 245
    .line 246
    move-result v4

    .line 247
    if-lez v4, :cond_3

    .line 248
    .line 249
    :goto_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    if-ge v3, v4, :cond_3

    .line 254
    .line 255
    iget-object v4, p0, LM6/W1$h;->e:LM6/W1;

    .line 256
    .line 257
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    check-cast v5, Lcom/auraudio/music/smartplayer/online/sony/bean/DownloadAlbumLabel;

    .line 262
    .line 263
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/online/sony/bean/DownloadAlbumLabel;->getIconUrl()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    invoke-static {v4, v5}, LM6/W1;->N1(LM6/W1;Ljava/lang/String;)Landroid/widget/ImageView;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    iget-object v5, v0, LM6/W1$h$a;->e:Landroid/widget/LinearLayout;

    .line 272
    .line 273
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 274
    .line 275
    .line 276
    add-int/lit8 v3, v3, 0x1

    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_3
    iget v2, p0, LM6/W1$h;->c:I

    .line 280
    .line 281
    if-ne v2, p1, :cond_4

    .line 282
    .line 283
    iget-object v2, p0, LM6/W1$h;->e:LM6/W1;

    .line 284
    .line 285
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    iget-object v3, v0, LM6/W1$h$a;->b:Landroid/widget/TextView;

    .line 290
    .line 291
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 292
    .line 293
    .line 294
    :cond_4
    iget v2, p0, LM6/W1$h;->b:I

    .line 295
    .line 296
    if-eq v2, p1, :cond_5

    .line 297
    .line 298
    iget-object v2, p0, LM6/W1$h;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 299
    .line 300
    if-eqz v2, :cond_6

    .line 301
    .line 302
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 303
    .line 304
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-eqz v2, :cond_6

    .line 313
    .line 314
    :cond_5
    iget-object v2, p0, LM6/W1$h;->e:LM6/W1;

    .line 315
    .line 316
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    iget-object v3, v0, LM6/W1$h$a;->b:Landroid/widget/TextView;

    .line 321
    .line 322
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 323
    .line 324
    .line 325
    :cond_6
    iget-object v2, p0, LM6/W1$h;->d:Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 326
    .line 327
    if-eqz v2, :cond_7

    .line 328
    .line 329
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 330
    .line 331
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SearchSonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    if-nez v1, :cond_8

    .line 340
    .line 341
    iget v1, p0, LM6/W1$h;->c:I

    .line 342
    .line 343
    if-eq v1, p1, :cond_8

    .line 344
    .line 345
    :cond_7
    iget-object p1, v0, LM6/W1$h$a;->b:Landroid/widget/TextView;

    .line 346
    .line 347
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 348
    .line 349
    .line 350
    :cond_8
    return-object p2
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, LM6/W1$h;->e:LM6/W1;

    .line 12
    .line 13
    invoke-static {v0, p1}, LM6/W1;->O1(LM6/W1;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
