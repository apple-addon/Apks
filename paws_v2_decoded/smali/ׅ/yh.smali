.class public final Lׅ/yh;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Lcom/maxmpz/audioplayer/data/external/BrowserService;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/data/external/BrowserService;ILׅ/fq0;Landroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/yh;->B:I

    .line 1
    iput-object p1, p0, Lׅ/yh;->X:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    iput p2, p0, Lׅ/yh;->A:I

    iput-object p3, p0, Lׅ/yh;->x:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/yh;->y:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/data/external/BrowserService;Lׅ/ye1;ILׅ/yp0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/yh;->B:I

    .line 2
    iput-object p1, p0, Lׅ/yh;->X:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    iput-object p2, p0, Lׅ/yh;->x:Ljava/lang/Object;

    iput p3, p0, Lׅ/yh;->A:I

    iput-object p4, p0, Lׅ/yh;->y:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/yh;->B:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v2, v1, Lׅ/yh;->X:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 9
    .line 10
    iget-object v0, v1, Lׅ/yh;->x:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v6, v0

    .line 13
    check-cast v6, Lׅ/ye1;

    .line 14
    .line 15
    new-instance v5, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object v0, v2, Lcom/maxmpz/audioplayer/data/external/BrowserService;->O:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v0, v6, Lׅ/ye1;->В:Lׅ/hf1;

    .line 28
    .line 29
    iget-object v8, v6, Lׅ/ye1;->А:Ljava/lang/String;

    .line 30
    .line 31
    iget-boolean v9, v6, Lׅ/ye1;->B:Z

    .line 32
    .line 33
    if-nez v8, :cond_0

    .line 34
    .line 35
    goto :goto_4

    .line 36
    :cond_0
    if-eqz v9, :cond_2

    .line 37
    .line 38
    iget-object v3, v2, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 39
    .line 40
    invoke-virtual {v3}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget-object v7, Lׅ/n20;->H:Lׅ/yf0;

    .line 45
    .line 46
    iget v7, v7, Lׅ/zf0;->А:I

    .line 47
    .line 48
    invoke-virtual {v3, v7}, Lׅ/yh1;->v1(I)[Lׅ/ai1;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    array-length v11, v10

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v12, 0x0

    .line 55
    :goto_0
    if-ge v12, v11, :cond_2

    .line 56
    .line 57
    aget-object v3, v10, v12

    .line 58
    .line 59
    instance-of v7, v3, Lׅ/hf1;

    .line 60
    .line 61
    if-eqz v7, :cond_1

    .line 62
    .line 63
    check-cast v3, Lׅ/hf1;

    .line 64
    .line 65
    invoke-virtual {v6, v8, v3}, Lׅ/ye1;->B(Ljava/lang/String;Lׅ/hf1;)V

    .line 66
    .line 67
    .line 68
    iget v7, v1, Lׅ/yh;->A:I

    .line 69
    .line 70
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->х(Lcom/maxmpz/audioplayer/data/external/BrowserService;Lׅ/hf1;Landroid/database/sqlite/SQLiteDatabase;Ljava/util/ArrayList;Lׅ/ye1;I)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catchall_0
    move-exception v0

    .line 75
    goto :goto_2

    .line 76
    :cond_1
    :goto_1
    add-int/lit8 v12, v12, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    if-eqz v9, :cond_3

    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-nez v3, :cond_3

    .line 86
    .line 87
    invoke-virtual {v6, v8, v0}, Lׅ/ye1;->B(Ljava/lang/String;Lׅ/hf1;)V

    .line 88
    .line 89
    .line 90
    iget v7, v1, Lׅ/yh;->A:I

    .line 91
    .line 92
    move-object v3, v0

    .line 93
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->х(Lcom/maxmpz/audioplayer/data/external/BrowserService;Lׅ/hf1;Landroid/database/sqlite/SQLiteDatabase;Ljava/util/ArrayList;Lׅ/ye1;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :goto_2
    const-string v3, "BrowserService"

    .line 98
    .line 99
    const-string v4, ""

    .line 100
    .line 101
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 102
    .line 103
    .line 104
    :cond_3
    :goto_3
    iget-object v0, v2, Lcom/maxmpz/audioplayer/data/external/BrowserService;->a:Landroid/os/Handler;

    .line 105
    .line 106
    iget-object v2, v1, Lׅ/yh;->y:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v2, Lׅ/yp0;

    .line 109
    .line 110
    new-instance v3, Lׅ/ka;

    .line 111
    .line 112
    const/4 v4, 0x3

    .line 113
    invoke-direct {v3, v2, v4, v5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 117
    .line 118
    .line 119
    :goto_4
    return-void

    .line 120
    :pswitch_0
    iget-object v0, v1, Lׅ/yh;->x:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Lׅ/fq0;

    .line 123
    .line 124
    iget-object v2, v1, Lׅ/yh;->y:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v2, Landroid/os/Bundle;

    .line 127
    .line 128
    new-instance v6, Landroid/graphics/Canvas;

    .line 129
    .line 130
    invoke-direct {v6}, Landroid/graphics/Canvas;-><init>()V

    .line 131
    .line 132
    .line 133
    sget-object v3, Lׅ/p20;->I0:Lׅ/ci0;

    .line 134
    .line 135
    iget v12, v3, Lׅ/zf0;->А:I

    .line 136
    .line 137
    sget-object v3, Lׅ/n91;->В:[I

    .line 138
    .line 139
    iget-object v4, v1, Lׅ/yh;->X:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 140
    .line 141
    invoke-virtual {v4, v3}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    new-instance v8, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 148
    .line 149
    .line 150
    new-instance v9, Lׅ/s12;

    .line 151
    .line 152
    const/4 v3, 0x3

    .line 153
    invoke-direct {v9, v3}, Lׅ/s12;-><init>(I)V

    .line 154
    .line 155
    .line 156
    new-instance v11, Landroid/os/Bundle;

    .line 157
    .line 158
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 159
    .line 160
    .line 161
    const-string v13, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 162
    .line 163
    const/4 v14, 0x1

    .line 164
    invoke-virtual {v11, v13, v14}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 165
    .line 166
    .line 167
    const-string v15, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 168
    .line 169
    invoke-virtual {v11, v15, v14}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 170
    .line 171
    .line 172
    move-object v3, v4

    .line 173
    iget-object v4, v3, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 174
    .line 175
    const/4 v10, 0x1

    .line 176
    iget v5, v1, Lׅ/yh;->A:I

    .line 177
    .line 178
    invoke-virtual/range {v3 .. v11}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->Х(Lׅ/ig1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/s12;ZLandroid/os/Bundle;)V

    .line 179
    .line 180
    .line 181
    sget-object v4, Lׅ/p20;->r1:Lׅ/mt1;

    .line 182
    .line 183
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 184
    .line 185
    new-instance v11, Landroid/os/Bundle;

    .line 186
    .line 187
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 188
    .line 189
    .line 190
    if-eqz v4, :cond_4

    .line 191
    .line 192
    const/4 v10, 0x2

    .line 193
    goto :goto_5

    .line 194
    :cond_4
    const/4 v10, 0x1

    .line 195
    :goto_5
    invoke-virtual {v11, v13, v10}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 196
    .line 197
    .line 198
    if-eqz v4, :cond_5

    .line 199
    .line 200
    const/4 v14, 0x2

    .line 201
    :cond_5
    invoke-virtual {v11, v15, v14}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 202
    .line 203
    .line 204
    const/4 v4, -0x1

    .line 205
    if-eqz v2, :cond_6

    .line 206
    .line 207
    const-string v10, "androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_LIMIT"

    .line 208
    .line 209
    invoke-virtual {v2, v10, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    move v2, v4

    .line 214
    goto :goto_6

    .line 215
    :cond_6
    const/4 v2, -0x1

    .line 216
    :goto_6
    add-int/lit8 v13, v2, -0x1

    .line 217
    .line 218
    if-lez v2, :cond_7

    .line 219
    .line 220
    and-int/lit16 v4, v12, 0x200

    .line 221
    .line 222
    if-eqz v4, :cond_7

    .line 223
    .line 224
    iget-object v4, v3, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 225
    .line 226
    invoke-virtual {v4}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    const/4 v10, 0x1

    .line 231
    invoke-virtual/range {v3 .. v11}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->Х(Lׅ/ig1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/s12;ZLandroid/os/Bundle;)V

    .line 232
    .line 233
    .line 234
    :cond_7
    add-int/lit8 v2, v2, -0x2

    .line 235
    .line 236
    if-lez v13, :cond_8

    .line 237
    .line 238
    and-int/lit8 v4, v12, 0x8

    .line 239
    .line 240
    if-eqz v4, :cond_8

    .line 241
    .line 242
    iget-object v4, v3, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 243
    .line 244
    invoke-virtual {v4}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    const/4 v10, 0x1

    .line 249
    invoke-virtual/range {v3 .. v11}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->Х(Lׅ/ig1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/s12;ZLandroid/os/Bundle;)V

    .line 250
    .line 251
    .line 252
    :cond_8
    if-lez v2, :cond_9

    .line 253
    .line 254
    and-int/lit8 v2, v12, 0x4

    .line 255
    .line 256
    if-eqz v2, :cond_9

    .line 257
    .line 258
    iget-object v2, v3, Lcom/maxmpz/audioplayer/data/external/BrowserService;->О:Lׅ/bf1;

    .line 259
    .line 260
    invoke-virtual {v2}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    const/4 v10, 0x1

    .line 265
    invoke-virtual/range {v3 .. v11}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->Х(Lׅ/ig1;ILandroid/graphics/Canvas;Landroid/content/res/TypedArray;Ljava/util/ArrayList;Lׅ/s12;ZLandroid/os/Bundle;)V

    .line 266
    .line 267
    .line 268
    :cond_9
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V

    .line 269
    .line 270
    .line 271
    iget-object v2, v3, Lcom/maxmpz/audioplayer/data/external/BrowserService;->a:Landroid/os/Handler;

    .line 272
    .line 273
    new-instance v3, Lׅ/wh;

    .line 274
    .line 275
    const/4 v4, 0x2

    .line 276
    invoke-direct {v3, v0, v8, v4}, Lׅ/wh;-><init>(Lׅ/fq0;Ljava/util/ArrayList;I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
