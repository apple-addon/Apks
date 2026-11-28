.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CommonCursor"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getColumnCount()I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->COLUMN_NAMES:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public getColumnIndex(Ljava/lang/String;)I
    .locals 3

    .line 1
    const-string v0, "_id"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const-string v0, "Name"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    return p1

    .line 21
    :cond_1
    const-string v0, "Length"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 p1, 0x3

    .line 30
    return p1

    .line 31
    :cond_2
    const-string v0, "StartLocation"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const/4 p1, 0x4

    .line 40
    return p1

    .line 41
    :cond_3
    const-string v0, "Size"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    const/4 p1, 0x5

    .line 50
    return p1

    .line 51
    :cond_4
    const-string v0, "Comment"

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    const/4 p1, 0x6

    .line 60
    return p1

    .line 61
    :cond_5
    const-string v0, "Album"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    const/4 p1, 0x7

    .line 70
    return p1

    .line 71
    :cond_6
    const-string v0, "Artist"

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_7

    .line 78
    .line 79
    const/16 p1, 0x8

    .line 80
    .line 81
    return p1

    .line 82
    :cond_7
    const-string v0, "Style"

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_8

    .line 89
    .line 90
    const/16 p1, 0x9

    .line 91
    .line 92
    return p1

    .line 93
    :cond_8
    const-string v0, "Year"

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_9

    .line 100
    .line 101
    const/16 p1, 0xa

    .line 102
    .line 103
    return p1

    .line 104
    :cond_9
    const-string v0, "BitRate"

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_a

    .line 111
    .line 112
    const/16 p1, 0xb

    .line 113
    .line 114
    return p1

    .line 115
    :cond_a
    const-string v0, "SampleRate"

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_b

    .line 122
    .line 123
    const/16 p1, 0xc

    .line 124
    .line 125
    return p1

    .line 126
    :cond_b
    const-string v0, "SampleSize"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_c

    .line 133
    .line 134
    const/16 p1, 0xd

    .line 135
    .line 136
    return p1

    .line 137
    :cond_c
    const-string v0, "Channel"

    .line 138
    .line 139
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_d

    .line 144
    .line 145
    const/16 p1, 0xe

    .line 146
    .line 147
    return p1

    .line 148
    :cond_d
    const-string v0, "Path"

    .line 149
    .line 150
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_e

    .line 155
    .line 156
    const/16 p1, 0xf

    .line 157
    .line 158
    return p1

    .line 159
    :cond_e
    const-string v0, "Source"

    .line 160
    .line 161
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_f

    .line 166
    .line 167
    const/16 p1, 0x10

    .line 168
    .line 169
    return p1

    .line 170
    :cond_f
    const-string v0, "PlayCount"

    .line 171
    .line 172
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_10

    .line 177
    .line 178
    const/16 p1, 0x11

    .line 179
    .line 180
    return p1

    .line 181
    :cond_10
    const-string v0, "FirstPlayTime"

    .line 182
    .line 183
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_11

    .line 188
    .line 189
    const/16 p1, 0x12

    .line 190
    .line 191
    return p1

    .line 192
    :cond_11
    const-string v0, "LastPlayTime"

    .line 193
    .line 194
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-eqz v0, :cond_12

    .line 199
    .line 200
    const/16 p1, 0x13

    .line 201
    .line 202
    return p1

    .line 203
    :cond_12
    const-string v0, "Quality"

    .line 204
    .line 205
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_13

    .line 210
    .line 211
    const/16 p1, 0x14

    .line 212
    .line 213
    return p1

    .line 214
    :cond_13
    const-string v0, "UserScore"

    .line 215
    .line 216
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_14

    .line 221
    .line 222
    const/16 p1, 0x15

    .line 223
    .line 224
    return p1

    .line 225
    :cond_14
    const-string v0, "audio_index"

    .line 226
    .line 227
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_15

    .line 232
    .line 233
    const/16 p1, 0x16

    .line 234
    .line 235
    return p1

    .line 236
    :cond_15
    const-string v0, "track_no"

    .line 237
    .line 238
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_16

    .line 243
    .line 244
    const/16 p1, 0x17

    .line 245
    .line 246
    return p1

    .line 247
    :cond_16
    const-string v0, "disk_no"

    .line 248
    .line 249
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_17

    .line 254
    .line 255
    const/16 p1, 0x18

    .line 256
    .line 257
    return p1

    .line 258
    :cond_17
    const-string v0, "audio_type"

    .line 259
    .line 260
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_18

    .line 265
    .line 266
    const/16 p1, 0x19

    .line 267
    .line 268
    return p1

    .line 269
    :cond_18
    const-string v0, "cue_name"

    .line 270
    .line 271
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_19

    .line 276
    .line 277
    const/16 p1, 0x1a

    .line 278
    .line 279
    return p1

    .line 280
    :cond_19
    const-string v0, "Ascii_Name"

    .line 281
    .line 282
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-eqz v0, :cond_1a

    .line 287
    .line 288
    const/16 p1, 0x1b

    .line 289
    .line 290
    return p1

    .line 291
    :cond_1a
    const-string v0, "Ascii_FileName"

    .line 292
    .line 293
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    if-eqz v0, :cond_1b

    .line 298
    .line 299
    const/16 p1, 0x1c

    .line 300
    .line 301
    return p1

    .line 302
    :cond_1b
    const-string v0, "Last_Modified"

    .line 303
    .line 304
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_1c

    .line 309
    .line 310
    const/16 p1, 0x1d

    .line 311
    .line 312
    return p1

    .line 313
    :cond_1c
    const-string v0, "Codec"

    .line 314
    .line 315
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-eqz v0, :cond_1d

    .line 320
    .line 321
    const/16 p1, 0x1e

    .line 322
    .line 323
    return p1

    .line 324
    :cond_1d
    const-string v0, "Count"

    .line 325
    .line 326
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_1e

    .line 331
    .line 332
    const/16 p1, 0x1f

    .line 333
    .line 334
    return p1

    .line 335
    :cond_1e
    const-string v0, "currentAudiopaths"

    .line 336
    .line 337
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    if-eqz v0, :cond_1f

    .line 342
    .line 343
    const/16 p1, 0x20

    .line 344
    .line 345
    return p1

    .line 346
    :cond_1f
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->logger:Lorg/apache/log4j/Logger;

    .line 347
    .line 348
    new-instance v1, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 351
    .line 352
    .line 353
    const-string v2, "unknown column name : "

    .line 354
    .line 355
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    const/4 p1, -0x1

    .line 369
    return p1
.end method

.method public getColumnName(I)Ljava/lang/String;
    .locals 3

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->logger:Lorg/apache/log4j/Logger;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "unknow columnIndex : "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :pswitch_0
    const-string p1, "currentAudiopaths"

    .line 29
    .line 30
    return-object p1

    .line 31
    :pswitch_1
    const-string p1, "Count"

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_2
    const-string p1, "Codec"

    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_3
    const-string p1, "Last_Modified"

    .line 38
    .line 39
    return-object p1

    .line 40
    :pswitch_4
    const-string p1, "Ascii_FileName"

    .line 41
    .line 42
    return-object p1

    .line 43
    :pswitch_5
    const-string p1, "Ascii_Name"

    .line 44
    .line 45
    return-object p1

    .line 46
    :pswitch_6
    const-string p1, "cue_name"

    .line 47
    .line 48
    return-object p1

    .line 49
    :pswitch_7
    const-string p1, "audio_type"

    .line 50
    .line 51
    return-object p1

    .line 52
    :pswitch_8
    const-string p1, "disk_no"

    .line 53
    .line 54
    return-object p1

    .line 55
    :pswitch_9
    const-string p1, "track_no"

    .line 56
    .line 57
    return-object p1

    .line 58
    :pswitch_a
    const-string p1, "audio_index"

    .line 59
    .line 60
    return-object p1

    .line 61
    :pswitch_b
    const-string p1, "UserScore"

    .line 62
    .line 63
    return-object p1

    .line 64
    :pswitch_c
    const-string p1, "Quality"

    .line 65
    .line 66
    return-object p1

    .line 67
    :pswitch_d
    const-string p1, "LastPlayTime"

    .line 68
    .line 69
    return-object p1

    .line 70
    :pswitch_e
    const-string p1, "FirstPlayTime"

    .line 71
    .line 72
    return-object p1

    .line 73
    :pswitch_f
    const-string p1, "PlayCount"

    .line 74
    .line 75
    return-object p1

    .line 76
    :pswitch_10
    const-string p1, "Source"

    .line 77
    .line 78
    return-object p1

    .line 79
    :pswitch_11
    const-string p1, "Path"

    .line 80
    .line 81
    return-object p1

    .line 82
    :pswitch_12
    const-string p1, "Channel"

    .line 83
    .line 84
    return-object p1

    .line 85
    :pswitch_13
    const-string p1, "SampleSize"

    .line 86
    .line 87
    return-object p1

    .line 88
    :pswitch_14
    const-string p1, "SampleRate"

    .line 89
    .line 90
    return-object p1

    .line 91
    :pswitch_15
    const-string p1, "BitRate"

    .line 92
    .line 93
    return-object p1

    .line 94
    :pswitch_16
    const-string p1, "Year"

    .line 95
    .line 96
    return-object p1

    .line 97
    :pswitch_17
    const-string p1, "Style"

    .line 98
    .line 99
    return-object p1

    .line 100
    :pswitch_18
    const-string p1, "Artist"

    .line 101
    .line 102
    return-object p1

    .line 103
    :pswitch_19
    const-string p1, "Album"

    .line 104
    .line 105
    return-object p1

    .line 106
    :pswitch_1a
    const-string p1, "Comment"

    .line 107
    .line 108
    return-object p1

    .line 109
    :pswitch_1b
    const-string p1, "Size"

    .line 110
    .line 111
    return-object p1

    .line 112
    :pswitch_1c
    const-string p1, "StartLocation"

    .line 113
    .line 114
    return-object p1

    .line 115
    :pswitch_1d
    const-string p1, "Length"

    .line 116
    .line 117
    return-object p1

    .line 118
    :pswitch_1e
    const-string p1, "Name"

    .line 119
    .line 120
    return-object p1

    .line 121
    :pswitch_1f
    const-string p1, "_id"

    .line 122
    .line 123
    return-object p1

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getColumnNames()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->COLUMN_NAMES:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDouble(I)D
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getFloat(I)F
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getInt(I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->checkPosition()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 13
    .line 14
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x3

    .line 19
    if-eq p1, v1, :cond_3

    .line 20
    .line 21
    const/16 v1, 0x14

    .line 22
    .line 23
    if-eq p1, v1, :cond_2

    .line 24
    .line 25
    const/16 v1, 0xd

    .line 26
    .line 27
    if-eq p1, v1, :cond_1

    .line 28
    .line 29
    const/16 v1, 0xe

    .line 30
    .line 31
    if-eq p1, v1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 35
    .line 36
    if-eqz p1, :cond_4

    .line 37
    .line 38
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->channel()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    return p1

    .line 55
    :cond_3
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 56
    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->duration()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    return p1

    .line 66
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 67
    return p1
.end method

.method public getLong(I)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->checkPosition()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 13
    .line 14
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/16 v1, 0xb

    .line 19
    .line 20
    if-eq p1, v1, :cond_1

    .line 21
    .line 22
    const/16 v1, 0xc

    .line 23
    .line 24
    if-eq p1, v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    return-wide v0

    .line 38
    :cond_1
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->bitRate()J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    return-wide v0

    .line 49
    :cond_2
    :goto_0
    const-wide/16 v0, 0x0

    .line 50
    .line 51
    return-wide v0
.end method

.method public getShort(I)S
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getString(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->checkPosition()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->mPos:I

    .line 13
    .line 14
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x7

    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x8

    .line 25
    .line 26
    if-eq p1, v1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    return-object p1

    .line 30
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method
