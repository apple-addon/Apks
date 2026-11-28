.class public Lm6/I$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/I;->X1(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm6/I;


# direct methods
.method public constructor <init>(Lm6/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "PLAYLISTS"

    .line 4
    .line 5
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v3, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 15
    .line 16
    invoke-static {p1}, Lm6/I;->y1(Lm6/I;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v4, "TRACKS"

    .line 21
    .line 22
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 29
    .line 30
    const-string v4, "tracks"

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-class v4, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean;

    .line 37
    .line 38
    invoke-static {v3, v4}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/auraudio/music/online/onlinesource/b;

    .line 43
    .line 44
    invoke-static {p1, v3}, Lm6/I;->B1(Lm6/I;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catch_0
    move-exception p1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 51
    .line 52
    invoke-static {p1}, Lm6/I;->y1(Lm6/I;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const-string v4, "ALBUMS"

    .line 57
    .line 58
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 65
    .line 66
    const-string v4, "albums"

    .line 67
    .line 68
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    const-class v4, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    .line 73
    .line 74
    invoke-static {v3, v4}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Lcom/auraudio/music/online/onlinesource/b;

    .line 79
    .line 80
    invoke-static {p1, v3}, Lm6/I;->B1(Lm6/I;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 85
    .line 86
    invoke-static {p1}, Lm6/I;->y1(Lm6/I;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v4, "ARTISTS"

    .line 91
    .line 92
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_2

    .line 97
    .line 98
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 99
    .line 100
    const-string v4, "artists"

    .line 101
    .line 102
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const-class v4, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalArtistListBean;

    .line 107
    .line 108
    invoke-static {v3, v4}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Lcom/auraudio/music/online/onlinesource/b;

    .line 113
    .line 114
    invoke-static {p1, v3}, Lm6/I;->B1(Lm6/I;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_2
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 119
    .line 120
    invoke-static {p1}, Lm6/I;->y1(Lm6/I;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-eqz p1, :cond_3

    .line 129
    .line 130
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 131
    .line 132
    const-string v4, "playlists"

    .line 133
    .line 134
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    const-class v4, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

    .line 139
    .line 140
    invoke-static {v3, v4}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    check-cast v3, Lcom/auraudio/music/online/onlinesource/b;

    .line 145
    .line 146
    invoke-static {p1, v3}, Lm6/I;->B1(Lm6/I;Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/online/onlinesource/b;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 154
    :goto_2
    iget-object v3, p0, Lm6/I$a;->a:Lm6/I;

    .line 155
    .line 156
    invoke-static {v3}, Lm6/I;->z1(Lm6/I;)Lcom/auraudio/music/online/onlinesource/b;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-interface {v3}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    if-ge p1, v3, :cond_5

    .line 165
    .line 166
    iget-object v3, p0, Lm6/I$a;->a:Lm6/I;

    .line 167
    .line 168
    invoke-static {v3}, Lm6/I;->z1(Lm6/I;)Lcom/auraudio/music/online/onlinesource/b;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-interface {v3, p1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    iget-object v4, p0, Lm6/I$a;->a:Lm6/I;

    .line 177
    .line 178
    invoke-static {v4}, Lm6/I;->y1(Lm6/I;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-eqz v4, :cond_4

    .line 187
    .line 188
    iget-object v4, p0, Lm6/I$a;->a:Lm6/I;

    .line 189
    .line 190
    invoke-static {v4}, Lm6/I;->z1(Lm6/I;)Lcom/auraudio/music/online/onlinesource/b;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    invoke-interface {v4, p1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-interface {v4}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    const-string v5, "Video"

    .line 203
    .line 204
    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    if-eqz v4, :cond_4

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_4
    iget-object v4, p0, Lm6/I$a;->a:Lm6/I;

    .line 212
    .line 213
    invoke-static {v4}, Lm6/I;->N1(Lm6/I;)Ljava/util/List;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    :goto_3
    add-int/2addr p1, v0

    .line 221
    goto :goto_2

    .line 222
    :cond_5
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 223
    .line 224
    invoke-static {p1}, Lm6/I;->O1(Lm6/I;)Lo6/h;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    iget-object v2, p0, Lm6/I$a;->a:Lm6/I;

    .line 229
    .line 230
    invoke-static {v2}, Lm6/I;->N1(Lm6/I;)Ljava/util/List;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {p1, v2}, Lo6/h;->setData(Ljava/util/List;)V

    .line 235
    .line 236
    .line 237
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 238
    .line 239
    const/4 v2, 0x0

    .line 240
    invoke-static {p1, v2}, Lm6/I;->P1(Lm6/I;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 241
    .line 242
    .line 243
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 244
    .line 245
    invoke-static {p1, v1}, Lm6/I;->S1(Lm6/I;Z)Z

    .line 246
    .line 247
    .line 248
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 249
    .line 250
    invoke-static {p1}, Lm6/I;->T1(Lm6/I;)Landroid/widget/ProgressBar;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    const/16 v2, 0x8

    .line 255
    .line 256
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 257
    .line 258
    .line 259
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 260
    .line 261
    invoke-static {p1}, Lm6/I;->U1(Lm6/I;)Landroid/widget/TextView;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    iget-object v2, p0, Lm6/I$a;->a:Lm6/I;

    .line 266
    .line 267
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    iget-object v3, p0, Lm6/I$a;->a:Lm6/I;

    .line 272
    .line 273
    invoke-static {v3}, Lm6/I;->z1(Lm6/I;)Lcom/auraudio/music/online/onlinesource/b;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-interface {v3}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    new-array v0, v0, [Ljava/lang/Object;

    .line 286
    .line 287
    aput-object v3, v0, v1

    .line 288
    .line 289
    const v1, 0x7f1306d3

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 297
    .line 298
    .line 299
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lm6/I;->S1(Lm6/I;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 8
    .line 9
    invoke-static {p1}, Lm6/I;->T1(Lm6/I;)Landroid/widget/ProgressBar;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lm6/I$a;->a:Lm6/I;

    .line 19
    .line 20
    invoke-static {p1}, Lm6/I;->U1(Lm6/I;)Landroid/widget/TextView;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v1, p0, Lm6/I$a;->a:Lm6/I;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x1

    .line 35
    new-array v3, v3, [Ljava/lang/Object;

    .line 36
    .line 37
    aput-object v2, v3, v0

    .line 38
    .line 39
    const v0, 0x7f1306d3

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/I$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
