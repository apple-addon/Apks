.class public Lcom/auraudio/music/ui/fragment/R0$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/R0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/R0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/ui/fragment/R0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/R0$i;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    const-string p1, "null"

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->w1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/ImageView;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/4 p4, 0x0

    .line 10
    invoke-virtual {p2, p4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    sput-boolean p4, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 14
    .line 15
    sput-boolean p4, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 16
    .line 17
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 18
    .line 19
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 20
    .line 21
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Ljava/io/File;

    .line 28
    .line 29
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 30
    .line 31
    iget-object p5, p5, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 32
    .line 33
    iget-boolean v0, p5, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object p1, p5, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->size()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-le p1, p3, :cond_0

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 52
    .line 53
    invoke-virtual {p1, p3}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 58
    .line 59
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 60
    .line 61
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkboxOnclick(IZ)V

    .line 62
    .line 63
    .line 64
    :cond_0
    return-void

    .line 65
    :cond_1
    invoke-virtual {p2}, Ljava/io/File;->isDirectory()Z

    .line 66
    .line 67
    .line 68
    move-result p5

    .line 69
    const/4 v0, 0x0

    .line 70
    const/4 v1, 0x1

    .line 71
    if-eqz p5, :cond_4

    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_2

    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->x1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/TextView;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 95
    .line 96
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 97
    .line 98
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    sput p1, Lcom/auraudio/music/ui/fragment/R0;->M:I

    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 105
    .line 106
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->y1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/HashMap;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    new-instance p5, LH4/p;

    .line 115
    .line 116
    sget v0, Lcom/auraudio/music/ui/fragment/R0;->M:I

    .line 117
    .line 118
    sget v1, Lcom/auraudio/music/ui/fragment/R0;->O:I

    .line 119
    .line 120
    invoke-direct {p5, v0, v1}, LH4/p;-><init>(II)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p3, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 127
    .line 128
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->j2(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileExplorer;->gotoDir(Ljava/io/File;)Z

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 136
    .line 137
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->g2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/ProgressBar;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1, p4}, Landroid/view/View;->setVisibility(I)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 145
    .line 146
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->j2(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    new-instance p2, Lcom/auraudio/music/ui/fragment/R0$i$a;

    .line 151
    .line 152
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/R0$i$a;-><init>(Lcom/auraudio/music/ui/fragment/R0$i;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_c

    .line 159
    .line 160
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 161
    .line 162
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 163
    .line 164
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    check-cast p1, Ljava/io/File;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 177
    .line 178
    .line 179
    move-result-object p3

    .line 180
    invoke-virtual {p3}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    .line 181
    .line 182
    .line 183
    move-result-object p3

    .line 184
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_3

    .line 189
    .line 190
    sput-boolean v1, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :cond_3
    sput-boolean p4, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 194
    .line 195
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 196
    .line 197
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 198
    .line 199
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 204
    .line 205
    .line 206
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 207
    .line 208
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->z1(Lcom/auraudio/music/ui/fragment/R0;)V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_c

    .line 212
    .line 213
    :cond_4
    :try_start_0
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 214
    .line 215
    iget-object p5, p5, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 216
    .line 217
    iget-object v2, p5, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 218
    .line 219
    invoke-virtual {p5, v2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getFileList(Ljava/util/List;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 223
    .line 224
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-static {p5, v2}, Lcom/auraudio/music/ui/fragment/R0;->B1(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 233
    .line 234
    .line 235
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 236
    .line 237
    invoke-static {p5}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 238
    .line 239
    .line 240
    move-result p5

    .line 241
    if-nez p5, :cond_5

    .line 242
    .line 243
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 244
    .line 245
    iget-object v2, p5, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 246
    .line 247
    invoke-static {p5, v2}, Lcom/auraudio/music/ui/fragment/R0;->C1(Lcom/auraudio/music/ui/fragment/R0;Ljava/util/List;)Ljava/io/File;

    .line 248
    .line 249
    .line 250
    move-result-object p5

    .line 251
    goto :goto_1

    .line 252
    :cond_5
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 253
    .line 254
    iget-object v2, p5, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 255
    .line 256
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 257
    .line 258
    invoke-static {p5, v2}, Lcom/auraudio/music/ui/fragment/R0;->C1(Lcom/auraudio/music/ui/fragment/R0;Ljava/util/List;)Ljava/io/File;

    .line 259
    .line 260
    .line 261
    move-result-object p5

    .line 262
    :goto_1
    if-eqz p5, :cond_1c

    .line 263
    .line 264
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    if-nez v2, :cond_6

    .line 269
    .line 270
    goto/16 :goto_b

    .line 271
    .line 272
    :cond_6
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 273
    .line 274
    iput-boolean p4, v2, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 275
    .line 276
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    if-eqz v2, :cond_d

    .line 281
    .line 282
    sget-boolean v2, Lcom/auraudio/music/tools/Recorder;->Playlist_update:Z

    .line 283
    .line 284
    if-eqz v2, :cond_7

    .line 285
    .line 286
    goto/16 :goto_3

    .line 287
    .line 288
    :cond_7
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 289
    .line 290
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    invoke-virtual {v2, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    new-instance v3, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 301
    .line 302
    .line 303
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 304
    .line 305
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    if-nez v2, :cond_8

    .line 316
    .line 317
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 318
    .line 319
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v2, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    if-eqz v2, :cond_9

    .line 328
    .line 329
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 330
    .line 331
    invoke-interface {v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    check-cast p1, Ljava/lang/String;

    .line 336
    .line 337
    goto :goto_2

    .line 338
    :cond_8
    iget-object p1, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 339
    .line 340
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 341
    .line 342
    if-eqz v2, :cond_9

    .line 343
    .line 344
    move-object v3, v2

    .line 345
    :cond_9
    :goto_2
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 350
    .line 351
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    if-nez v4, :cond_b

    .line 356
    .line 357
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    invoke-virtual {v4}, Lcom/auraudio/music/tools/FileExplorer;->getFileList()Ljava/util/List;

    .line 362
    .line 363
    .line 364
    move-result-object v4

    .line 365
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 366
    .line 367
    invoke-static {v5}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 368
    .line 369
    .line 370
    move-result-object v5

    .line 371
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v5

    .line 375
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    invoke-static {v6}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v6

    .line 383
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v5

    .line 387
    if-eqz v5, :cond_a

    .line 388
    .line 389
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 390
    .line 391
    invoke-static {v5}, Lcom/auraudio/music/ui/fragment/R0;->E1(Lcom/auraudio/music/ui/fragment/R0;)I

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 396
    .line 397
    .line 398
    move-result v6

    .line 399
    if-ne v5, v6, :cond_a

    .line 400
    .line 401
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result p1

    .line 405
    if-nez p1, :cond_f

    .line 406
    .line 407
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    move-result p1

    .line 411
    if-nez p1, :cond_f

    .line 412
    .line 413
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 414
    .line 415
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object p5

    .line 419
    invoke-static {p5}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object p5

    .line 423
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 424
    .line 425
    .line 426
    move-result-object v2

    .line 427
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    invoke-static {p5, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 432
    .line 433
    .line 434
    move-result-object p5

    .line 435
    invoke-static {p1, p5}, Lcom/auraudio/music/ui/fragment/R0;->B1(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 436
    .line 437
    .line 438
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 439
    .line 440
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 441
    .line 442
    .line 443
    move-result p5

    .line 444
    invoke-static {p1, p5}, Lcom/auraudio/music/ui/fragment/R0;->F1(Lcom/auraudio/music/ui/fragment/R0;I)I

    .line 445
    .line 446
    .line 447
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 448
    .line 449
    iput-boolean v1, p1, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 450
    .line 451
    goto/16 :goto_4

    .line 452
    .line 453
    :cond_b
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 454
    .line 455
    iget-object v4, v4, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 456
    .line 457
    iget-object v5, v4, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 458
    .line 459
    invoke-virtual {v4, v5}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getFileList(Ljava/util/List;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v4

    .line 463
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 464
    .line 465
    invoke-static {v5}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 466
    .line 467
    .line 468
    move-result-object v5

    .line 469
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v6

    .line 477
    invoke-static {v6}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v6

    .line 481
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    if-eqz v5, :cond_c

    .line 486
    .line 487
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 488
    .line 489
    invoke-static {v5}, Lcom/auraudio/music/ui/fragment/R0;->E1(Lcom/auraudio/music/ui/fragment/R0;)I

    .line 490
    .line 491
    .line 492
    move-result v5

    .line 493
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 494
    .line 495
    .line 496
    move-result v6

    .line 497
    if-ne v5, v6, :cond_c

    .line 498
    .line 499
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-result p1

    .line 503
    if-nez p1, :cond_f

    .line 504
    .line 505
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 506
    .line 507
    .line 508
    move-result p1

    .line 509
    if-nez p1, :cond_f

    .line 510
    .line 511
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 512
    .line 513
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object p5

    .line 517
    invoke-static {p5}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object p5

    .line 521
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 522
    .line 523
    iget-object v2, v2, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 524
    .line 525
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 526
    .line 527
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 528
    .line 529
    invoke-static {p5, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 530
    .line 531
    .line 532
    move-result-object p5

    .line 533
    invoke-static {p1, p5}, Lcom/auraudio/music/ui/fragment/R0;->B1(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 534
    .line 535
    .line 536
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 537
    .line 538
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 539
    .line 540
    .line 541
    move-result p5

    .line 542
    invoke-static {p1, p5}, Lcom/auraudio/music/ui/fragment/R0;->F1(Lcom/auraudio/music/ui/fragment/R0;I)I

    .line 543
    .line 544
    .line 545
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 546
    .line 547
    iput-boolean v1, p1, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 548
    .line 549
    goto :goto_4

    .line 550
    :cond_d
    :goto_3
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->setPlaylistNotUpdate()V

    .line 551
    .line 552
    .line 553
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 554
    .line 555
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 556
    .line 557
    .line 558
    move-result p1

    .line 559
    if-nez p1, :cond_e

    .line 560
    .line 561
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 562
    .line 563
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object p5

    .line 567
    invoke-static {p5}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object p5

    .line 571
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 572
    .line 573
    .line 574
    move-result-object v2

    .line 575
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v2

    .line 579
    invoke-static {p5, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 580
    .line 581
    .line 582
    move-result-object p5

    .line 583
    invoke-static {p1, p5}, Lcom/auraudio/music/ui/fragment/R0;->B1(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 584
    .line 585
    .line 586
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 587
    .line 588
    iput-boolean v1, p1, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 589
    .line 590
    goto :goto_4

    .line 591
    :cond_e
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 592
    .line 593
    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object p5

    .line 597
    invoke-static {p5}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object p5

    .line 601
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 602
    .line 603
    iget-object v2, v2, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 604
    .line 605
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 606
    .line 607
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 608
    .line 609
    invoke-static {p5, v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 610
    .line 611
    .line 612
    move-result-object p5

    .line 613
    invoke-static {p1, p5}, Lcom/auraudio/music/ui/fragment/R0;->B1(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 614
    .line 615
    .line 616
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 617
    .line 618
    iput-boolean v1, p1, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 619
    .line 620
    :cond_f
    :goto_4
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object p1

    .line 624
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object p1

    .line 628
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object p1

    .line 632
    if-eqz p1, :cond_18

    .line 633
    .line 634
    const-string p5, "cue"

    .line 635
    .line 636
    invoke-virtual {p1, p5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 637
    .line 638
    .line 639
    move-result p5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 640
    const-string v0, "m3u8"

    .line 641
    .line 642
    const-string v2, "m3u"

    .line 643
    .line 644
    if-nez p5, :cond_10

    .line 645
    .line 646
    :try_start_1
    const-string p5, "iso"

    .line 647
    .line 648
    invoke-virtual {p1, p5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 649
    .line 650
    .line 651
    move-result p5

    .line 652
    if-nez p5, :cond_10

    .line 653
    .line 654
    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 655
    .line 656
    .line 657
    move-result p5

    .line 658
    if-nez p5, :cond_10

    .line 659
    .line 660
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 661
    .line 662
    .line 663
    move-result p5

    .line 664
    if-eqz p5, :cond_18

    .line 665
    .line 666
    :cond_10
    new-instance p4, LP6/A;

    .line 667
    .line 668
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 669
    .line 670
    invoke-static {p5}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 671
    .line 672
    .line 673
    move-result-object p5

    .line 674
    const v3, 0x7f140154

    .line 675
    .line 676
    .line 677
    invoke-direct {p4, p5, v3, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {p4, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 681
    .line 682
    .line 683
    const/4 p5, 0x6

    .line 684
    invoke-virtual {p4, p5}, LP6/A;->O(I)V

    .line 685
    .line 686
    .line 687
    const p5, 0x7f0d00e4

    .line 688
    .line 689
    .line 690
    invoke-virtual {p4, p5}, LP6/A;->o(I)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {p4}, LP6/A;->s()Landroid/view/View;

    .line 694
    .line 695
    .line 696
    move-result-object p5

    .line 697
    const v1, 0x7f0a0258

    .line 698
    .line 699
    .line 700
    invoke-virtual {p5, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 701
    .line 702
    .line 703
    move-result-object p5

    .line 704
    check-cast p5, Landroid/widget/ListView;

    .line 705
    .line 706
    iget-object v1, p4, LP6/A;->c:Landroid/widget/TextView;

    .line 707
    .line 708
    iget-object v3, p4, LP6/A;->f:Landroid/widget/TextView;

    .line 709
    .line 710
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    move-result-object v4

    .line 714
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 715
    .line 716
    .line 717
    new-instance v3, Lcom/auraudio/music/ui/fragment/R0$i$b;

    .line 718
    .line 719
    invoke-direct {v3, p0, p4}, Lcom/auraudio/music/ui/fragment/R0$i$b;-><init>(Lcom/auraudio/music/ui/fragment/R0$i;LP6/A;)V

    .line 720
    .line 721
    .line 722
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 726
    .line 727
    .line 728
    move-result v1

    .line 729
    if-nez v1, :cond_15

    .line 730
    .line 731
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 732
    .line 733
    .line 734
    move-result p1

    .line 735
    if-eqz p1, :cond_11

    .line 736
    .line 737
    goto/16 :goto_7

    .line 738
    .line 739
    :cond_11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 740
    .line 741
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 742
    .line 743
    .line 744
    move-result p1

    .line 745
    if-nez p1, :cond_12

    .line 746
    .line 747
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 748
    .line 749
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 750
    .line 751
    .line 752
    move-result-object p1

    .line 753
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 754
    .line 755
    .line 756
    move-result-object p2

    .line 757
    invoke-virtual {p2}, Lcom/auraudio/music/tools/FileExplorer;->getDirList()Ljava/util/List;

    .line 758
    .line 759
    .line 760
    move-result-object p2

    .line 761
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 762
    .line 763
    .line 764
    move-result p2

    .line 765
    sub-int p2, p3, p2

    .line 766
    .line 767
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 768
    .line 769
    .line 770
    move-result-object p1

    .line 771
    goto :goto_5

    .line 772
    :cond_12
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 773
    .line 774
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 775
    .line 776
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 777
    .line 778
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 779
    .line 780
    if-eqz p2, :cond_13

    .line 781
    .line 782
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 783
    .line 784
    .line 785
    move-result-object p1

    .line 786
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 787
    .line 788
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 789
    .line 790
    invoke-virtual {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getDirPathList()Ljava/util/List;

    .line 791
    .line 792
    .line 793
    move-result-object p2

    .line 794
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 795
    .line 796
    .line 797
    move-result p2

    .line 798
    sub-int p2, p3, p2

    .line 799
    .line 800
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 801
    .line 802
    .line 803
    move-result-object p1

    .line 804
    goto :goto_5

    .line 805
    :cond_13
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 806
    .line 807
    .line 808
    move-result-object p1

    .line 809
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 810
    .line 811
    .line 812
    move-result-object p1

    .line 813
    :goto_5
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 814
    .line 815
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->H1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;

    .line 816
    .line 817
    .line 818
    move-result-object p2

    .line 819
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 820
    .line 821
    .line 822
    if-eqz p1, :cond_17

    .line 823
    .line 824
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 825
    .line 826
    .line 827
    move-result-object p1

    .line 828
    :cond_14
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 829
    .line 830
    .line 831
    move-result p2

    .line 832
    if-eqz p2, :cond_17

    .line 833
    .line 834
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 835
    .line 836
    .line 837
    move-result-object p2

    .line 838
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 839
    .line 840
    if-eqz p2, :cond_14

    .line 841
    .line 842
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 843
    .line 844
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/R0;->H1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 849
    .line 850
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 851
    .line 852
    .line 853
    goto :goto_6

    .line 854
    :cond_15
    :goto_7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 855
    .line 856
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->H1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;

    .line 857
    .line 858
    .line 859
    move-result-object p1

    .line 860
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 861
    .line 862
    .line 863
    new-instance p1, Ljava/io/FileInputStream;

    .line 864
    .line 865
    invoke-direct {p1, p2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 866
    .line 867
    .line 868
    new-instance v0, Ljava/io/BufferedReader;

    .line 869
    .line 870
    new-instance v1, Ljava/io/InputStreamReader;

    .line 871
    .line 872
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v2

    .line 876
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->converfile(Ljava/lang/String;)Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    move-result-object v2

    .line 880
    invoke-direct {v1, p1, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 881
    .line 882
    .line 883
    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 884
    .line 885
    .line 886
    :cond_16
    :goto_8
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object p1

    .line 890
    if-eqz p1, :cond_17

    .line 891
    .line 892
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v1

    .line 896
    const-string v2, "#"

    .line 897
    .line 898
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 899
    .line 900
    .line 901
    move-result v1

    .line 902
    if-nez v1, :cond_16

    .line 903
    .line 904
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 905
    .line 906
    invoke-static {v1, p2, p1}, Lcom/auraudio/music/ui/fragment/R0;->M1(Lcom/auraudio/music/ui/fragment/R0;Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 907
    .line 908
    .line 909
    move-result-object p1

    .line 910
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 911
    .line 912
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/R0;->H1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;

    .line 913
    .line 914
    .line 915
    move-result-object v1

    .line 916
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 917
    .line 918
    .line 919
    goto :goto_8

    .line 920
    :cond_17
    new-instance p1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 921
    .line 922
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 923
    .line 924
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 925
    .line 926
    .line 927
    move-result-object p2

    .line 928
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 929
    .line 930
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/R0;->H1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/List;

    .line 931
    .line 932
    .line 933
    move-result-object v0

    .line 934
    invoke-direct {p1, p2, v0}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 935
    .line 936
    .line 937
    invoke-virtual {p5, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 938
    .line 939
    .line 940
    new-instance p1, Lcom/auraudio/music/ui/fragment/R0$i$c;

    .line 941
    .line 942
    invoke-direct {p1, p0, p3, p4}, Lcom/auraudio/music/ui/fragment/R0$i$c;-><init>(Lcom/auraudio/music/ui/fragment/R0$i;ILP6/A;)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {p5, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 946
    .line 947
    .line 948
    invoke-virtual {p4}, LP6/A;->show()V

    .line 949
    .line 950
    .line 951
    goto :goto_c

    .line 952
    :cond_18
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 953
    .line 954
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 955
    .line 956
    .line 957
    move-result p1

    .line 958
    if-nez p1, :cond_19

    .line 959
    .line 960
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 961
    .line 962
    .line 963
    move-result-object p1

    .line 964
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileExplorer;->getDirList()Ljava/util/List;

    .line 965
    .line 966
    .line 967
    move-result-object p1

    .line 968
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 969
    .line 970
    .line 971
    move-result p1

    .line 972
    :goto_9
    sub-int/2addr p3, p1

    .line 973
    goto :goto_a

    .line 974
    :cond_19
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 975
    .line 976
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 977
    .line 978
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 979
    .line 980
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 981
    .line 982
    if-eqz p2, :cond_1a

    .line 983
    .line 984
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getDirPathList()Ljava/util/List;

    .line 985
    .line 986
    .line 987
    move-result-object p1

    .line 988
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 989
    .line 990
    .line 991
    move-result p1

    .line 992
    goto :goto_9

    .line 993
    :cond_1a
    :goto_a
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 994
    .line 995
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 996
    .line 997
    .line 998
    move-result-object p1

    .line 999
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 1000
    .line 1001
    .line 1002
    move-result p1

    .line 1003
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 1004
    .line 1005
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 1006
    .line 1007
    .line 1008
    move-result-object p2

    .line 1009
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 1010
    .line 1011
    iget-boolean p5, p3, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 1012
    .line 1013
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 1014
    .line 1015
    .line 1016
    move-result-object p3

    .line 1017
    invoke-static {p2, p5, p4, p3, p1}, Lcom/auraudio/music/tools/Util;->checkInfo_Player_Playlist(Landroid/content/Context;ZZLcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 1018
    .line 1019
    .line 1020
    move-result p2

    .line 1021
    if-nez p2, :cond_1b

    .line 1022
    .line 1023
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 1024
    .line 1025
    .line 1026
    move-result-object p2

    .line 1027
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 1028
    .line 1029
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 1030
    .line 1031
    .line 1032
    move-result-object p3

    .line 1033
    invoke-virtual {p2, p3, p1, p4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playRealIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z

    .line 1034
    .line 1035
    .line 1036
    :cond_1b
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 1037
    .line 1038
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 1039
    .line 1040
    .line 1041
    move-result-object p1

    .line 1042
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->moveToPlayView(Landroid/content/Context;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 1043
    .line 1044
    .line 1045
    goto :goto_c

    .line 1046
    :cond_1c
    :goto_b
    return-void

    .line 1047
    :catch_0
    :goto_c
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 1048
    .line 1049
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 1050
    .line 1051
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/R0;->i2(Lcom/auraudio/music/ui/fragment/R0;Ljava/util/List;)Ljava/util/List;

    .line 1052
    .line 1053
    .line 1054
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 1055
    .line 1056
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->j2(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 1057
    .line 1058
    .line 1059
    move-result-object p2

    .line 1060
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/R0;->m2(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;

    .line 1061
    .line 1062
    .line 1063
    return-void
.end method
