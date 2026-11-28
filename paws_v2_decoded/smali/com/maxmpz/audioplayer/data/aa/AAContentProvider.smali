.class public final Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;
.super Landroid/content/ContentProvider;
.source "_"


# static fields
.field public static final synthetic y:I


# instance fields
.field public A:Lׅ/bf1;

.field public B:Lׅ/i;

.field public final X:Lׅ/c0;

.field public final x:Ljava/lang/ThreadLocal;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    .line 2
    new-instance v0, Lׅ/c0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object v0, p0, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->X:Lׅ/c0;

    .line 5
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->x:Ljava/lang/ThreadLocal;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    .line 7
    new-instance v0, Lׅ/c0;

    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->X:Lׅ/c0;

    .line 10
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->x:Ljava/lang/ThreadLocal;

    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, p1, v0}, Landroid/content/ContentProvider;->attachInfo(Landroid/content/Context;Landroid/content/pm/ProviderInfo;)V

    return-void
.end method

.method public static B()[B
    .locals 1

    .line 1
    const/16 v0, 0x4c

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 1
        -0x77t
        0x50t
        0x4et
        0x47t
        0xdt
        0xat
        0x1at
        0xat
        0x0t
        0x0t
        0x0t
        0xdt
        0x49t
        0x48t
        0x44t
        0x52t
        0x0t
        0x0t
        0x0t
        0x10t
        0x0t
        0x0t
        0x0t
        0x10t
        0x8t
        0x4t
        0x0t
        0x0t
        0x0t
        -0x4bt
        -0x6t
        0x37t
        -0x16t
        0x0t
        0x0t
        0x0t
        0x13t
        0x49t
        0x44t
        0x41t
        0x54t
        0x78t
        -0x26t
        0x63t
        -0x14t
        0x60t
        0x64t
        -0x40t
        0xbt
        0x18t
        0x47t
        0x15t
        -0x74t
        0x24t
        0x5t
        0x0t
        0x6dt
        0x47t
        0x8t
        -0x5ft
        -0x42t
        -0x13t
        -0x24t
        -0x2t
        0x0t
        0x0t
        0x0t
        0x0t
        0x49t
        0x45t
        0x4et
        0x44t
        -0x52t
        0x42t
        0x60t
        -0x7et
    .end array-data
.end method


# virtual methods
.method public final delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getType(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final onCreate()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/app/Application;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    const-string v1, "RestLibrary"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/bf1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iput-object v0, p0, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->A:Lׅ/bf1;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public final openFile(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;
    .locals 2

    .line 1
    const/4 p2, 0x0

    .line 2
    :try_start_0
    sget-object v0, Lׅ/p20;->z:Lׅ/mt1;

    .line 3
    .line 4
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 5
    .line 6
    xor-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->А(Landroid/net/Uri;[IZ)Landroid/os/ParcelFileDescriptor;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-object p1

    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v1, "uri="

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "AAContentProvider"

    .line 30
    .line 31
    invoke-static {v0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 32
    .line 33
    .line 34
    return-object p2

    .line 35
    :goto_0
    throw p1
.end method

.method public final query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final А(Landroid/net/Uri;[IZ)Landroid/os/ParcelFileDescriptor;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    if-eqz v0, :cond_1d

    .line 10
    .line 11
    iget-object v4, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const-string v5, "__AAProvider"

    .line 24
    .line 25
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Lׅ/i;

    .line 30
    .line 31
    iput-object v4, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 32
    .line 33
    :cond_0
    const/4 v5, 0x0

    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    const-string v0, "AAContentProvider"

    .line 37
    .line 38
    const-string v2, "not yet started"

    .line 39
    .line 40
    invoke-static {v0, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object v5

    .line 44
    :cond_1
    const-string v6, "hd"

    .line 45
    .line 46
    const/4 v7, 0x1

    .line 47
    invoke-virtual {v0, v6, v7}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const/4 v9, 0x0

    .line 56
    invoke-static {v9, v8}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    if-eqz v8, :cond_1c

    .line 61
    .line 62
    const-string v10, "res"

    .line 63
    .line 64
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_7

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v7, v2}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const-string v2, "fallbackPx"

    .line 79
    .line 80
    invoke-static {v0, v2}, Lׅ/yy1;->A(Landroid/net/Uri;Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    const-string v2, "drawable/"

    .line 85
    .line 86
    move-object v10, v5

    .line 87
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 88
    .line 89
    .line 90
    move-result-wide v4

    .line 91
    :try_start_0
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    const-class v7, Lcom/maxmpz/app/base/BaseApplication;

    .line 96
    .line 97
    invoke-static {v6, v7}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    check-cast v6, Lcom/maxmpz/app/base/BaseApplication;

    .line 102
    .line 103
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-eqz v8, :cond_2

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    const-string v8, "drawable"

    .line 119
    .line 120
    invoke-virtual {v6, v3, v8, v7}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    :goto_0
    if-nez v9, :cond_4

    .line 125
    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_3
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 130
    .line 131
    new-instance v4, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-direct {v0, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    :catchall_0
    move-exception v0

    .line 148
    goto :goto_4

    .line 149
    :cond_4
    :goto_1
    if-eqz v9, :cond_6

    .line 150
    .line 151
    :try_start_1
    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 152
    .line 153
    .line 154
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 155
    goto :goto_2

    .line 156
    :catchall_1
    if-eqz v0, :cond_5

    .line 157
    .line 158
    move-object v2, v10

    .line 159
    goto :goto_3

    .line 160
    :cond_5
    :try_start_2
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 161
    .line 162
    new-instance v4, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-direct {v0, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v0

    .line 178
    :cond_6
    move-object v0, v10

    .line 179
    :goto_2
    move-object v2, v0

    .line 180
    :goto_3
    new-instance v0, Lׅ/X;

    .line 181
    .line 182
    invoke-direct/range {v0 .. v5}, Lׅ/X;-><init>(Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;Ljava/io/InputStream;Ljava/lang/String;J)V

    .line 183
    .line 184
    .line 185
    invoke-static {v3, v0}, Lׅ/s;->c(Ljava/lang/Object;Lׅ/r;)Landroid/os/ParcelFileDescriptor;

    .line 186
    .line 187
    .line 188
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 189
    return-object v0

    .line 190
    :goto_4
    const-string v2, "AAContentProvider"

    .line 191
    .line 192
    const-string v4, ""

    .line 193
    .line 194
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 195
    .line 196
    .line 197
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 198
    .line 199
    invoke-direct {v0, v3}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v0

    .line 203
    :cond_7
    move-object v10, v5

    .line 204
    invoke-static {v7, v0}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 205
    .line 206
    .line 207
    move-result-wide v11

    .line 208
    const-wide/16 v13, 0x0

    .line 209
    .line 210
    cmp-long v5, v11, v13

    .line 211
    .line 212
    if-eqz v5, :cond_1b

    .line 213
    .line 214
    iget-object v5, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->x:Ljava/lang/ThreadLocal;

    .line 215
    .line 216
    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    check-cast v13, Lׅ/y;

    .line 221
    .line 222
    if-nez v13, :cond_b

    .line 223
    .line 224
    iget-object v13, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 225
    .line 226
    if-nez v13, :cond_8

    .line 227
    .line 228
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    invoke-virtual {v13}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 233
    .line 234
    .line 235
    move-result-object v13

    .line 236
    const-string v14, "__AAProvider"

    .line 237
    .line 238
    invoke-virtual {v13, v14}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v13

    .line 242
    check-cast v13, Lׅ/i;

    .line 243
    .line 244
    iput-object v13, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->B:Lׅ/i;

    .line 245
    .line 246
    :cond_8
    if-nez v13, :cond_9

    .line 247
    .line 248
    :goto_5
    move-object v7, v10

    .line 249
    goto :goto_6

    .line 250
    :cond_9
    iget-object v14, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->A:Lׅ/bf1;

    .line 251
    .line 252
    if-nez v14, :cond_a

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_a
    check-cast v13, Lׅ/z5;

    .line 256
    .line 257
    new-instance v14, Lׅ/vg;

    .line 258
    .line 259
    iget-object v15, v13, Lׅ/i;->H:Lׅ/vg;

    .line 260
    .line 261
    invoke-direct {v14, v15}, Lׅ/vg;-><init>(Lׅ/vg;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v13, v14, v9}, Lׅ/i;->P(Lׅ/vg;Z)V

    .line 265
    .line 266
    .line 267
    iput-object v10, v14, Lׅ/vg;->y:Lׅ/z5;

    .line 268
    .line 269
    new-instance v13, Lׅ/s;

    .line 270
    .line 271
    invoke-virtual {v1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 272
    .line 273
    .line 274
    move-result-object v15

    .line 275
    iget-object v7, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->A:Lׅ/bf1;

    .line 276
    .line 277
    new-instance v10, Lׅ/za0;

    .line 278
    .line 279
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-direct {v13, v15, v7, v10}, Lׅ/s;-><init>(Landroid/content/Context;Lׅ/bf1;Lׅ/n;)V

    .line 283
    .line 284
    .line 285
    new-instance v7, Lׅ/y;

    .line 286
    .line 287
    invoke-direct {v7, v13, v14}, Lׅ/y;-><init>(Lׅ/s;Lׅ/vg;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5, v7}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_b
    move-object v7, v13

    .line 295
    :goto_6
    if-eqz v7, :cond_1a

    .line 296
    .line 297
    iget-object v5, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->A:Lׅ/bf1;

    .line 298
    .line 299
    if-eqz v5, :cond_19

    .line 300
    .line 301
    invoke-virtual {v5, v8}, Lׅ/bf1;->F0(Ljava/lang/String;)Lׅ/ph1;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    instance-of v8, v5, Lׅ/rg1;

    .line 306
    .line 307
    if-eqz v8, :cond_c

    .line 308
    .line 309
    check-cast v5, Lׅ/rg1;

    .line 310
    .line 311
    invoke-interface {v5}, Lׅ/rg1;->Р()I

    .line 312
    .line 313
    .line 314
    move-result v5

    .line 315
    goto :goto_7

    .line 316
    :cond_c
    const/4 v5, 0x0

    .line 317
    :goto_7
    if-lez v5, :cond_18

    .line 318
    .line 319
    move-object v8, v4

    .line 320
    check-cast v8, Lׅ/z5;

    .line 321
    .line 322
    iget-object v10, v7, Lׅ/y;->B:Lׅ/vg;

    .line 323
    .line 324
    invoke-virtual {v8, v10, v6}, Lׅ/i;->P(Lׅ/vg;Z)V

    .line 325
    .line 326
    .line 327
    iget-object v8, v4, Lׅ/i;->K:Ljava/lang/Object;

    .line 328
    .line 329
    monitor-enter v8

    .line 330
    :try_start_3
    iget-object v4, v4, Lׅ/i;->a:[Lׅ/en0;

    .line 331
    .line 332
    aget-object v4, v4, v5

    .line 333
    .line 334
    if-eqz v4, :cond_f

    .line 335
    .line 336
    invoke-virtual {v4, v11, v12}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    check-cast v4, Lׅ/lu0;

    .line 341
    .line 342
    if-eqz v4, :cond_f

    .line 343
    .line 344
    iget-object v10, v4, Lׅ/lu0;->A:Lׅ/ah;

    .line 345
    .line 346
    instance-of v13, v10, Lׅ/xg;

    .line 347
    .line 348
    if-eqz v13, :cond_d

    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_d
    iget-object v4, v4, Lׅ/lu0;->х:Lׅ/ah;

    .line 352
    .line 353
    if-eqz v4, :cond_10

    .line 354
    .line 355
    if-nez v6, :cond_e

    .line 356
    .line 357
    if-nez v10, :cond_10

    .line 358
    .line 359
    :cond_e
    move-object v10, v4

    .line 360
    goto :goto_8

    .line 361
    :catchall_2
    move-exception v0

    .line 362
    goto/16 :goto_a

    .line 363
    .line 364
    :cond_f
    const/4 v10, 0x0

    .line 365
    :cond_10
    :goto_8
    monitor-exit v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 366
    if-eqz v10, :cond_11

    .line 367
    .line 368
    instance-of v4, v10, Lׅ/xg;

    .line 369
    .line 370
    if-nez v4, :cond_11

    .line 371
    .line 372
    iget-object v4, v10, Lׅ/ah;->B:Ljava/lang/String;

    .line 373
    .line 374
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 375
    .line 376
    .line 377
    move-result v8

    .line 378
    if-nez v8, :cond_11

    .line 379
    .line 380
    iget-object v8, v7, Lׅ/y;->В:Lׅ/s;

    .line 381
    .line 382
    invoke-virtual {v8, v4, v2, v3}, Lׅ/s;->p(Ljava/lang/String;[IZ)Landroid/os/ParcelFileDescriptor;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    if-eqz v4, :cond_11

    .line 387
    .line 388
    invoke-virtual {v1, v7, v4}, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->В(Lׅ/y;Landroid/os/ParcelFileDescriptor;)V

    .line 389
    .line 390
    .line 391
    return-object v4

    .line 392
    :cond_11
    if-eqz v6, :cond_12

    .line 393
    .line 394
    const/16 v4, 0x69

    .line 395
    .line 396
    goto :goto_9

    .line 397
    :cond_12
    const/16 v4, 0x68

    .line 398
    .line 399
    :goto_9
    const-string v6, "dl"

    .line 400
    .line 401
    invoke-virtual {v0, v6, v9}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    if-nez v0, :cond_13

    .line 406
    .line 407
    or-int/lit8 v4, v4, 0x4

    .line 408
    .line 409
    :cond_13
    new-instance v0, Lׅ/q;

    .line 410
    .line 411
    const/4 v10, 0x0

    .line 412
    invoke-direct {v0, v10}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    iput v4, v0, Lׅ/q;->В:I

    .line 416
    .line 417
    iput-wide v11, v0, Lׅ/q;->B:J

    .line 418
    .line 419
    iput v5, v0, Lׅ/q;->А:I

    .line 420
    .line 421
    iget-object v8, v7, Lׅ/y;->В:Lׅ/s;

    .line 422
    .line 423
    iget-object v13, v7, Lׅ/y;->B:Lׅ/vg;

    .line 424
    .line 425
    move v9, v5

    .line 426
    move-wide v10, v11

    .line 427
    move-object v12, v0

    .line 428
    invoke-virtual/range {v8 .. v13}, Lׅ/s;->g(IJLׅ/q;Lׅ/vg;)I

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-eqz v0, :cond_17

    .line 433
    .line 434
    const/4 v4, 0x1

    .line 435
    if-eq v0, v4, :cond_16

    .line 436
    .line 437
    const/4 v4, 0x2

    .line 438
    if-eq v0, v4, :cond_17

    .line 439
    .line 440
    const/4 v4, 0x3

    .line 441
    if-eq v0, v4, :cond_17

    .line 442
    .line 443
    const/4 v4, 0x4

    .line 444
    if-ne v0, v4, :cond_15

    .line 445
    .line 446
    iget-object v0, v12, Lׅ/q;->о:Ljava/lang/String;

    .line 447
    .line 448
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 449
    .line 450
    .line 451
    move-result v4

    .line 452
    if-nez v4, :cond_14

    .line 453
    .line 454
    iget-object v4, v7, Lׅ/y;->В:Lׅ/s;

    .line 455
    .line 456
    invoke-virtual {v4, v0, v2, v3}, Lׅ/s;->p(Ljava/lang/String;[IZ)Landroid/os/ParcelFileDescriptor;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    if-eqz v0, :cond_14

    .line 461
    .line 462
    invoke-virtual {v1, v7, v0}, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->В(Lׅ/y;Landroid/os/ParcelFileDescriptor;)V

    .line 463
    .line 464
    .line 465
    return-object v0

    .line 466
    :cond_14
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 467
    .line 468
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 469
    .line 470
    .line 471
    throw v0

    .line 472
    :cond_15
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 473
    .line 474
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 475
    .line 476
    .line 477
    throw v0

    .line 478
    :cond_16
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 479
    .line 480
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 481
    .line 482
    .line 483
    throw v0

    .line 484
    :cond_17
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 485
    .line 486
    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    .line 487
    .line 488
    .line 489
    throw v0

    .line 490
    :goto_a
    :try_start_4
    monitor-exit v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 491
    throw v0

    .line 492
    :cond_18
    move v9, v5

    .line 493
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 494
    .line 495
    new-instance v3, Ljava/lang/StringBuilder;

    .line 496
    .line 497
    const-string v4, "!aaType="

    .line 498
    .line 499
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    const-string v4, " uri="

    .line 506
    .line 507
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 508
    .line 509
    .line 510
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 511
    .line 512
    .line 513
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 518
    .line 519
    .line 520
    throw v2

    .line 521
    :cond_19
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 522
    .line 523
    const-string v2, "not yet started"

    .line 524
    .line 525
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    throw v0

    .line 529
    :cond_1a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 530
    .line 531
    const-string v2, "not yet started"

    .line 532
    .line 533
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    throw v0

    .line 537
    :cond_1b
    new-instance v2, Ljava/io/FileNotFoundException;

    .line 538
    .line 539
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    invoke-direct {v2, v0}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    throw v2

    .line 547
    :cond_1c
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 548
    .line 549
    new-instance v3, Ljava/lang/StringBuilder;

    .line 550
    .line 551
    const-string v4, "!subPath uri="

    .line 552
    .line 553
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    throw v2

    .line 567
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 568
    .line 569
    const-string v2, "!uri"

    .line 570
    .line 571
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    throw v0
.end method

.method public final В(Lׅ/y;Landroid/os/ParcelFileDescriptor;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->X:Lׅ/c0;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-boolean v2, Lׅ/c0;->В:Z

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x1

    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v6, 0x1c

    .line 20
    .line 21
    if-ge v2, v6, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    sget v2, Lׅ/c0;->A:I

    .line 25
    .line 26
    if-nez v2, :cond_2

    .line 27
    .line 28
    sget-object v2, Lׅ/c0;->B:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, [B

    .line 35
    .line 36
    array-length v6, v2

    .line 37
    invoke-static {v2, v6}, Lׅ/c0;->B([BI)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v2, 0x2

    .line 46
    :goto_0
    sput v2, Lׅ/c0;->A:I

    .line 47
    .line 48
    :cond_2
    if-ne v2, v5, :cond_3

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    :goto_1
    const/4 v2, 0x0

    .line 53
    :goto_2
    if-eqz v2, :cond_12

    .line 54
    .line 55
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-ne v2, v6, :cond_4

    .line 64
    .line 65
    goto/16 :goto_d

    .line 66
    .line 67
    :cond_4
    iget-object v2, v0, Lׅ/y;->А:[B

    .line 68
    .line 69
    const/high16 v6, 0x20000

    .line 70
    .line 71
    if-nez v2, :cond_5

    .line 72
    .line 73
    new-array v2, v6, [B

    .line 74
    .line 75
    iput-object v2, v0, Lׅ/y;->А:[B

    .line 76
    .line 77
    :cond_5
    iget-object v0, v1, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->X:Lׅ/c0;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    :try_start_0
    invoke-virtual/range {p2 .. p2}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 83
    .line 84
    .line 85
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    const-wide/16 v7, 0x0

    .line 87
    .line 88
    :try_start_1
    sget v9, Landroid/system/OsConstants;->SEEK_CUR:I

    .line 89
    .line 90
    invoke-static {v0, v7, v8, v9}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J

    .line 91
    .line 92
    .line 93
    move-result-wide v9
    :try_end_1
    .catch Landroid/system/ErrnoException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    goto :goto_3

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    goto/16 :goto_b

    .line 97
    .line 98
    :catch_0
    const-wide/16 v9, -0x1

    .line 99
    .line 100
    :goto_3
    cmp-long v11, v9, v7

    .line 101
    .line 102
    if-ltz v11, :cond_10

    .line 103
    .line 104
    const/4 v7, 0x0

    .line 105
    :goto_4
    if-ge v7, v6, :cond_6

    .line 106
    .line 107
    sub-int v8, v6, v7

    .line 108
    .line 109
    :try_start_2
    invoke-static {v0, v2, v7, v8}, Landroid/system/Os;->read(Ljava/io/FileDescriptor;[BII)I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-lez v8, :cond_6

    .line 114
    .line 115
    add-int/2addr v7, v8

    .line 116
    goto :goto_4

    .line 117
    :cond_6
    invoke-static {v2, v7}, Lׅ/c0;->А([BI)I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-lez v6, :cond_d

    .line 122
    .line 123
    const/4 v7, 0x4

    .line 124
    aget-byte v7, v2, v7

    .line 125
    .line 126
    and-int/lit16 v7, v7, 0xff

    .line 127
    .line 128
    shl-int/lit8 v7, v7, 0x8

    .line 129
    .line 130
    const/4 v8, 0x5

    .line 131
    aget-byte v8, v2, v8

    .line 132
    .line 133
    and-int/lit16 v8, v8, 0xff

    .line 134
    .line 135
    or-int/2addr v7, v8

    .line 136
    const/16 v8, 0xc5a

    .line 137
    .line 138
    if-ne v6, v8, :cond_a

    .line 139
    .line 140
    const/16 v8, 0xc58

    .line 141
    .line 142
    if-ne v7, v8, :cond_a

    .line 143
    .line 144
    const/16 v7, 0x12

    .line 145
    .line 146
    aget-byte v7, v2, v7

    .line 147
    .line 148
    if-ne v7, v5, :cond_a

    .line 149
    .line 150
    const/16 v7, 0x13

    .line 151
    .line 152
    aget-byte v7, v2, v7

    .line 153
    .line 154
    if-eq v7, v5, :cond_7

    .line 155
    .line 156
    goto :goto_7

    .line 157
    :cond_7
    const-string v7, "SHA-256"

    .line 158
    .line 159
    invoke-static {v7}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    const/16 v8, 0x14

    .line 164
    .line 165
    const/16 v11, 0xc48

    .line 166
    .line 167
    invoke-virtual {v7, v2, v8, v11}, Ljava/security/MessageDigest;->update([BII)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v7}, Ljava/security/MessageDigest;->digest()[B

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    sget-object v8, Lׅ/c0;->А:Lkotlin/Lazy;

    .line 175
    .line 176
    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    check-cast v8, [B

    .line 181
    .line 182
    const/4 v11, 0x0

    .line 183
    :goto_5
    array-length v12, v8

    .line 184
    if-ge v11, v12, :cond_a

    .line 185
    .line 186
    const/4 v12, 0x0

    .line 187
    :goto_6
    const/16 v13, 0x20

    .line 188
    .line 189
    if-ge v12, v13, :cond_8

    .line 190
    .line 191
    aget-byte v14, v7, v12

    .line 192
    .line 193
    add-int v15, v11, v12

    .line 194
    .line 195
    aget-byte v15, v8, v15

    .line 196
    .line 197
    if-ne v14, v15, :cond_8

    .line 198
    .line 199
    add-int/lit8 v12, v12, 0x1

    .line 200
    .line 201
    goto :goto_6

    .line 202
    :cond_8
    if-ne v12, v13, :cond_9

    .line 203
    .line 204
    const/4 v7, 0x1

    .line 205
    goto :goto_8

    .line 206
    :cond_9
    add-int/lit8 v11, v11, 0x20

    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_a
    :goto_7
    const/4 v7, 0x0

    .line 210
    :goto_8
    if-nez v7, :cond_e

    .line 211
    .line 212
    sget-object v7, Lׅ/c0;->B:Lkotlin/Lazy;

    .line 213
    .line 214
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    check-cast v7, [B

    .line 219
    .line 220
    array-length v8, v7

    .line 221
    const/16 v11, 0x1a0

    .line 222
    .line 223
    sub-int/2addr v8, v11

    .line 224
    add-int/2addr v6, v3

    .line 225
    add-int v3, v6, v8

    .line 226
    .line 227
    array-length v12, v2

    .line 228
    if-le v3, v12, :cond_b

    .line 229
    .line 230
    const/4 v2, 0x0

    .line 231
    goto :goto_9

    .line 232
    :cond_b
    invoke-static {v7, v11, v2, v6, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 233
    .line 234
    .line 235
    invoke-static {v2, v3}, Lׅ/c0;->B([BI)Z

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    xor-int/2addr v2, v5

    .line 240
    :goto_9
    if-eqz v2, :cond_c

    .line 241
    .line 242
    goto :goto_a

    .line 243
    :cond_c
    const/4 v5, 0x0

    .line 244
    goto :goto_a

    .line 245
    :cond_d
    if-nez v6, :cond_c

    .line 246
    .line 247
    :cond_e
    :goto_a
    if-eqz v5, :cond_f

    .line 248
    .line 249
    sget v2, Landroid/system/OsConstants;->SEEK_SET:I

    .line 250
    .line 251
    invoke-static {v0, v9, v10, v2}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 252
    .line 253
    .line 254
    :cond_f
    move v4, v5

    .line 255
    goto :goto_c

    .line 256
    :goto_b
    const-string v2, "AASourceColorCheck"

    .line 257
    .line 258
    const-string v3, "filter"

    .line 259
    .line 260
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 261
    .line 262
    .line 263
    :cond_10
    :goto_c
    if-eqz v4, :cond_11

    .line 264
    .line 265
    goto :goto_d

    .line 266
    :cond_11
    invoke-static/range {p2 .. p2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 267
    .line 268
    .line 269
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 270
    .line 271
    const-string v2, "refused by color check"

    .line 272
    .line 273
    invoke-direct {v0, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw v0

    .line 277
    :cond_12
    :goto_d
    return-void
.end method
