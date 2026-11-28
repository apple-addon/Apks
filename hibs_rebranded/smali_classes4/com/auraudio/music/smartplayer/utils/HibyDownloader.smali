.class public Lcom/auraudio/music/smartplayer/utils/HibyDownloader;
.super Lcom/nostra13/universalimageloader/core/download/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private imageType:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 18

    .line 3
    invoke-direct/range {p0 .. p1}, Lcom/nostra13/universalimageloader/core/download/a;-><init>(Landroid/content/Context;)V

    .line 4
    const-string v16, "ai"

    const-string v17, "raw"

    const-string v0, "bmp"

    const-string v1, "jpg"

    const-string v2, "png"

    const-string v3, "tiff"

    const-string v4, "gif"

    const-string v5, "pcx"

    const-string v6, "tga"

    const-string v7, "exif"

    const-string v8, "fpx"

    const-string v9, "svg"

    const-string v10, "psd"

    const-string v11, "cdr"

    const-string v12, "pcd"

    const-string v13, "dxf"

    const-string v14, "ufo"

    const-string v15, "eps"

    filled-new-array/range {v0 .. v17}, [Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p0

    iput-object v0, v1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;II)V
    .locals 18

    .line 1
    invoke-direct/range {p0 .. p3}, Lcom/nostra13/universalimageloader/core/download/a;-><init>(Landroid/content/Context;II)V

    .line 2
    const-string v16, "ai"

    const-string v17, "raw"

    const-string v0, "bmp"

    const-string v1, "jpg"

    const-string v2, "png"

    const-string v3, "tiff"

    const-string v4, "gif"

    const-string v5, "pcx"

    const-string v6, "tga"

    const-string v7, "exif"

    const-string v8, "fpx"

    const-string v9, "svg"

    const-string v10, "psd"

    const-string v11, "cdr"

    const-string v12, "pcd"

    const-string v13, "dxf"

    const-string v14, "ufo"

    const-string v15, "eps"

    filled-new-array/range {v0 .. v17}, [Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p0

    iput-object v0, v1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljavax/net/ssl/SSLSocketFactory;Lcom/nostra13/universalimageloader/core/download/c;)V
    .locals 18

    .line 5
    invoke-direct/range {p0 .. p3}, Lcom/nostra13/universalimageloader/core/download/a;-><init>(Landroid/content/Context;Ljavax/net/ssl/SSLSocketFactory;Lcom/nostra13/universalimageloader/core/download/c;)V

    .line 6
    const-string v16, "ai"

    const-string v17, "raw"

    const-string v0, "bmp"

    const-string v1, "jpg"

    const-string v2, "png"

    const-string v3, "tiff"

    const-string v4, "gif"

    const-string v5, "pcx"

    const-string v6, "tga"

    const-string v7, "exif"

    const-string v8, "fpx"

    const-string v9, "svg"

    const-string v10, "psd"

    const-string v11, "cdr"

    const-string v12, "pcd"

    const-string v13, "dxf"

    const-string v14, "ufo"

    const-string v15, "eps"

    filled-new-array/range {v0 .. v17}, [Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p0

    iput-object v0, v1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    return-void
.end method

.method private selectfile(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/InputStream;
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DefaultLocale"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$1;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$1;-><init>(Lcom/auraudio/music/smartplayer/utils/HibyDownloader;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    array-length v1, p1

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-ge v3, v1, :cond_3

    .line 22
    .line 23
    aget-object v4, p1, v3

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v5}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {p2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v5}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {p3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_2

    .line 60
    .line 61
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    .line 62
    .line 63
    array-length v6, v5

    .line 64
    const/4 v7, 0x0

    .line 65
    :goto_1
    if-ge v7, v6, :cond_2

    .line 66
    .line 67
    aget-object v8, v5, v7

    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    invoke-virtual {v9, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_1

    .line 82
    .line 83
    :try_start_0
    new-instance v8, Ljava/io/FileInputStream;

    .line 84
    .line 85
    invoke-direct {v8, v4}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    .line 87
    .line 88
    return-object v8

    .line 89
    :catch_0
    move-exception v8

    .line 90
    invoke-static {v8}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_3
    array-length p2, p1

    .line 100
    const/4 p3, 0x0

    .line 101
    :goto_2
    if-ge p3, p2, :cond_6

    .line 102
    .line 103
    aget-object v1, p1, p3

    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    const-string v4, "front"

    .line 114
    .line 115
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_5

    .line 120
    .line 121
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    .line 122
    .line 123
    array-length v4, v3

    .line 124
    const/4 v5, 0x0

    .line 125
    :goto_3
    if-ge v5, v4, :cond_5

    .line 126
    .line 127
    aget-object v6, v3, v5

    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_4

    .line 142
    .line 143
    :try_start_1
    new-instance v6, Ljava/io/FileInputStream;

    .line 144
    .line 145
    invoke-direct {v6, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 146
    .line 147
    .line 148
    return-object v6

    .line 149
    :catch_1
    move-exception v6

    .line 150
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_5
    add-int/lit8 p3, p3, 0x1

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_6
    array-length p2, p1

    .line 160
    const/4 p3, 0x0

    .line 161
    :goto_4
    if-ge p3, p2, :cond_9

    .line 162
    .line 163
    aget-object v1, p1, p3

    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    const-string v4, "cover"

    .line 174
    .line 175
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-eqz v3, :cond_8

    .line 180
    .line 181
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    .line 182
    .line 183
    array-length v4, v3

    .line 184
    const/4 v5, 0x0

    .line 185
    :goto_5
    if-ge v5, v4, :cond_8

    .line 186
    .line 187
    aget-object v6, v3, v5

    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-eqz v6, :cond_7

    .line 202
    .line 203
    :try_start_2
    new-instance v6, Ljava/io/FileInputStream;

    .line 204
    .line 205
    invoke-direct {v6, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    .line 206
    .line 207
    .line 208
    return-object v6

    .line 209
    :catch_2
    move-exception v6

    .line 210
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 211
    .line 212
    .line 213
    :cond_7
    add-int/lit8 v5, v5, 0x1

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_8
    add-int/lit8 p3, p3, 0x1

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_9
    array-length p2, p1

    .line 220
    const/4 p3, 0x0

    .line 221
    :goto_6
    if-ge p3, p2, :cond_c

    .line 222
    .line 223
    aget-object v1, p1, p3

    .line 224
    .line 225
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    const-string v4, "folder"

    .line 234
    .line 235
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    if-eqz v3, :cond_b

    .line 240
    .line 241
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    .line 242
    .line 243
    array-length v4, v3

    .line 244
    const/4 v5, 0x0

    .line 245
    :goto_7
    if-ge v5, v4, :cond_b

    .line 246
    .line 247
    aget-object v6, v3, v5

    .line 248
    .line 249
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v7

    .line 257
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    if-eqz v6, :cond_a

    .line 262
    .line 263
    :try_start_3
    new-instance v6, Ljava/io/FileInputStream;

    .line 264
    .line 265
    invoke-direct {v6, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_3

    .line 266
    .line 267
    .line 268
    return-object v6

    .line 269
    :catch_3
    move-exception v6

    .line 270
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 271
    .line 272
    .line 273
    :cond_a
    add-int/lit8 v5, v5, 0x1

    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_b
    add-int/lit8 p3, p3, 0x1

    .line 277
    .line 278
    goto :goto_6

    .line 279
    :cond_c
    array-length p2, p1

    .line 280
    const/4 p3, 0x0

    .line 281
    :goto_8
    if-ge p3, p2, :cond_f

    .line 282
    .line 283
    aget-object v1, p1, p3

    .line 284
    .line 285
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    const-string v4, "back"

    .line 294
    .line 295
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    move-result v3

    .line 299
    if-eqz v3, :cond_e

    .line 300
    .line 301
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->imageType:[Ljava/lang/String;

    .line 302
    .line 303
    array-length v4, v3

    .line 304
    const/4 v5, 0x0

    .line 305
    :goto_9
    if-ge v5, v4, :cond_e

    .line 306
    .line 307
    aget-object v6, v3, v5

    .line 308
    .line 309
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    invoke-virtual {v7, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 318
    .line 319
    .line 320
    move-result v6

    .line 321
    if-eqz v6, :cond_d

    .line 322
    .line 323
    :try_start_4
    new-instance v6, Ljava/io/FileInputStream;

    .line 324
    .line 325
    invoke-direct {v6, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_4
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_4

    .line 326
    .line 327
    .line 328
    return-object v6

    .line 329
    :catch_4
    move-exception v6

    .line 330
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 331
    .line 332
    .line 333
    :cond_d
    add-int/lit8 v5, v5, 0x1

    .line 334
    .line 335
    goto :goto_9

    .line 336
    :cond_e
    add-int/lit8 p3, p3, 0x1

    .line 337
    .line 338
    goto :goto_8

    .line 339
    :cond_f
    return-object v0
.end method


# virtual methods
.method public getStream(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$2;->$SwitchMap$com$hiby$music$smartplayer$utils$HibyDownloader$HibyScheme:[I

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->ofUri(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    invoke-super {p0, p1, p2}, Lcom/nostra13/universalimageloader/core/download/a;->getStream(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->getStreamFromHibyURI(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->getStreamFromSmartAudio1(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public getStreamFromHibyURI(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    filled-new-array {p1}, [Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->create([Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->getProject()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "alpha"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_6

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->getSource()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_5

    .line 35
    .line 36
    const-string v1, "local"

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x0

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->getArg(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->getStreamFromSmartAudio2(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_0
    const-string v1, "http"

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    const-string v3, "[common]"

    .line 61
    .line 62
    if-eqz v1, :cond_1

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->getArg(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-instance v0, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->getStreamFromSmartAudio2(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_1
    const-string v1, "smb"

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_2

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->getArg(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    new-instance v0, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->getStreamFromSmartAudio2(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    return-object p1

    .line 120
    :cond_2
    const-string p2, "df"

    .line 121
    .line 122
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    if-eqz p2, :cond_3

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_3
    const-string p2, "hibylink"

    .line 130
    .line 131
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    if-eqz p2, :cond_4

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->logger:Lorg/apache/log4j/Logger;

    .line 139
    .line 140
    new-instance v0, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    const-string v1, "error source : "

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_5
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->logger:Lorg/apache/log4j/Logger;

    .line 162
    .line 163
    const-string p2, "no source found."

    .line 164
    .line 165
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_6
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->logger:Lorg/apache/log4j/Logger;

    .line 170
    .line 171
    new-instance p2, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    const-string v1, "unknown project : "

    .line 177
    .line 178
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :goto_0
    const/4 p1, 0x0

    .line 192
    return-object p1
.end method

.method public getStreamFromSmartAudio1(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;
    .locals 1

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->getStreamFromSmartAudio2(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getStreamFromSmartAudio2(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;
    .locals 5

    .line 1
    const-string v0, "[common]"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/io/File;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "/"

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    array-length v3, v2

    .line 32
    const/4 v4, 0x1

    .line 33
    sub-int/2addr v3, v4

    .line 34
    aget-object v2, v2, v3

    .line 35
    .line 36
    const-string v3, "\\."

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    array-length v3, v2

    .line 43
    if-le v3, v4, :cond_0

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    aget-object v3, v2, v3

    .line 47
    .line 48
    aget-object v2, v2, v4

    .line 49
    .line 50
    invoke-direct {p0, v0, v3, v2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;->selectfile(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/InputStream;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object v0, v1

    .line 56
    :goto_0
    if-eqz v0, :cond_1

    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getArtwork(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaArtworkData;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    iget v2, v0, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    .line 70
    .line 71
    if-lez v2, :cond_4

    .line 72
    .line 73
    :try_start_0
    new-instance v2, Lcom/auraudio/music/smartplayer/SaImageInputStream;

    .line 74
    .line 75
    invoke-direct {v2, p1, v0}, Lcom/auraudio/music/smartplayer/SaImageInputStream;-><init>(Ljava/lang/String;Lcom/hiby/music/sdk/MediaArtworkData;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catch_0
    nop

    .line 80
    move-object p1, p2

    .line 81
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 82
    .line 83
    if-nez p2, :cond_2

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->getIsFromAlbum()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_3

    .line 91
    .line 92
    return-object v1

    .line 93
    :cond_3
    iget-object p2, p0, Lcom/nostra13/universalimageloader/core/download/a;->context:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->getDefaultImageRes()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    goto :goto_1

    .line 108
    :cond_4
    move-object p1, p2

    .line 109
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 110
    .line 111
    if-nez p2, :cond_5

    .line 112
    .line 113
    return-object v1

    .line 114
    :cond_5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->getIsFromAlbum()Z

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    if-eqz p2, :cond_6

    .line 119
    .line 120
    return-object v1

    .line 121
    :cond_6
    iget-object p2, p0, Lcom/nostra13/universalimageloader/core/download/a;->context:Landroid/content/Context;

    .line 122
    .line 123
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->getDefaultImageRes()I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    :goto_1
    return-object v2
.end method
