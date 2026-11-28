.class public LVb/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/util/Hashtable;

.field public static c:J

.field public static d:I

.field public static e:LYb/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "jcifs.netbios.lmhosts"

    .line 2
    .line 3
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LVb/a;->a:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v0, Ljava/util/Hashtable;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LVb/a;->b:Ljava/util/Hashtable;

    .line 15
    .line 16
    const-wide/16 v0, 0x1

    .line 17
    .line 18
    sput-wide v0, LVb/a;->c:J

    .line 19
    .line 20
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, LVb/a;->e:LYb/f;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static declared-synchronized a(LVb/b;)LVb/g;
    .locals 8

    .line 1
    const-class v0, LVb/a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    sget-object v2, LVb/a;->a:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    new-instance v3, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/io/File;->lastModified()J

    .line 15
    .line 16
    .line 17
    move-result-wide v4

    .line 18
    sget-wide v6, LVb/a;->c:J

    .line 19
    .line 20
    cmp-long v2, v4, v6

    .line 21
    .line 22
    if-lez v2, :cond_0

    .line 23
    .line 24
    sput-wide v4, LVb/a;->c:J

    .line 25
    .line 26
    sget-object v2, LVb/a;->b:Ljava/util/Hashtable;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/util/Hashtable;->clear()V

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    sput v2, LVb/a;->d:I

    .line 33
    .line 34
    new-instance v2, Ljava/io/FileReader;

    .line 35
    .line 36
    invoke-direct {v2, v3}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v2}, LVb/a;->c(Ljava/io/Reader;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_4

    .line 45
    :catch_0
    move-exception p0

    .line 46
    goto :goto_1

    .line 47
    :catch_1
    move-exception p0

    .line 48
    goto :goto_2

    .line 49
    :cond_0
    :goto_0
    sget-object v2, LVb/a;->b:Ljava/util/Hashtable;

    .line 50
    .line 51
    invoke-virtual {v2, p0}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, LVb/g;
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    move-object v1, p0

    .line 58
    goto :goto_3

    .line 59
    :goto_1
    :try_start_1
    sget v2, LYb/f;->b:I

    .line 60
    .line 61
    if-lez v2, :cond_1

    .line 62
    .line 63
    sget-object v2, LVb/a;->e:LYb/f;

    .line 64
    .line 65
    invoke-virtual {p0, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 66
    .line 67
    .line 68
    goto :goto_3

    .line 69
    :goto_2
    sget v2, LYb/f;->b:I

    .line 70
    .line 71
    const/4 v3, 0x1

    .line 72
    if-le v2, v3, :cond_1

    .line 73
    .line 74
    sget-object v2, LVb/a;->e:LYb/f;

    .line 75
    .line 76
    new-instance v3, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v4, "lmhosts file: "

    .line 82
    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    sget-object v4, LVb/a;->a:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    sget-object v2, LVb/a;->e:LYb/f;

    .line 99
    .line 100
    invoke-virtual {p0, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 101
    .line 102
    .line 103
    :cond_1
    :goto_3
    monitor-exit v0

    .line 104
    return-object v1

    .line 105
    :goto_4
    monitor-exit v0

    .line 106
    throw p0
.end method

.method public static declared-synchronized b(Ljava/lang/String;)LVb/g;
    .locals 4

    .line 1
    const-class v0, LVb/a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, LVb/b;

    .line 5
    .line 6
    const/16 v2, 0x20

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v1, p0, v2, v3}, LVb/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, LVb/a;->a(LVb/b;)LVb/g;

    .line 13
    .line 14
    .line 15
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    monitor-exit v0

    .line 17
    return-object p0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0

    .line 20
    throw p0
.end method

.method public static c(Ljava/io/Reader;)V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v1, Ljava/io/BufferedReader;

    .line 2
    .line 3
    move-object/from16 v0, p0

    .line 4
    .line 5
    invoke-direct {v1, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_c

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/16 v4, 0x23

    .line 35
    .line 36
    if-ne v3, v4, :cond_7

    .line 37
    .line 38
    const-string v2, "#INCLUDE "

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const-string v3, "#END_ALTERNATE"

    .line 45
    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    const/16 v2, 0x5c

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(I)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v4, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v5, "smb:"

    .line 64
    .line 65
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const/16 v5, 0x2f

    .line 69
    .line 70
    invoke-virtual {v0, v2, v5}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget v0, LVb/a;->d:I

    .line 82
    .line 83
    if-lez v0, :cond_3

    .line 84
    .line 85
    :try_start_0
    new-instance v0, Ljava/io/InputStreamReader;

    .line 86
    .line 87
    new-instance v4, LXb/l0;

    .line 88
    .line 89
    invoke-direct {v4, v2}, LXb/l0;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-direct {v0, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v0}, LVb/a;->c(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    .line 98
    sget v0, LVb/a;->d:I

    .line 99
    .line 100
    add-int/lit8 v0, v0, -0x1

    .line 101
    .line 102
    sput v0, LVb/a;->d:I

    .line 103
    .line 104
    :cond_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_0

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_2

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :catch_0
    move-exception v0

    .line 126
    sget-object v3, LVb/a;->e:LYb/f;

    .line 127
    .line 128
    new-instance v4, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v5, "lmhosts URL: "

    .line 134
    .line 135
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v3, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    sget-object v2, LVb/a;->e:LYb/f;

    .line 149
    .line 150
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 151
    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_3
    new-instance v0, Ljava/io/InputStreamReader;

    .line 156
    .line 157
    new-instance v3, LXb/l0;

    .line 158
    .line 159
    invoke-direct {v3, v2}, LXb/l0;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-direct {v0, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 163
    .line 164
    .line 165
    invoke-static {v0}, LVb/a;->c(Ljava/io/Reader;)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_4
    const-string v2, "#BEGIN_ALTERNATE"

    .line 171
    .line 172
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_5

    .line 177
    .line 178
    sget v0, LVb/a;->d:I

    .line 179
    .line 180
    add-int/lit8 v0, v0, 0x1

    .line 181
    .line 182
    sput v0, LVb/a;->d:I

    .line 183
    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :cond_5
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_0

    .line 191
    .line 192
    sget v0, LVb/a;->d:I

    .line 193
    .line 194
    if-gtz v0, :cond_6

    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :cond_6
    add-int/lit8 v0, v0, -0x1

    .line 199
    .line 200
    sput v0, LVb/a;->d:I

    .line 201
    .line 202
    new-instance v0, Ljava/io/IOException;

    .line 203
    .line 204
    const-string v1, "no lmhosts alternate includes loaded"

    .line 205
    .line 206
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw v0

    .line 210
    :cond_7
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    if-eqz v3, :cond_0

    .line 219
    .line 220
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    const/16 v4, 0x2e

    .line 225
    .line 226
    const/4 v5, 0x0

    .line 227
    const/16 v6, 0x2e

    .line 228
    .line 229
    const/4 v9, 0x0

    .line 230
    :goto_1
    array-length v7, v3

    .line 231
    if-ge v5, v7, :cond_9

    .line 232
    .line 233
    if-ne v6, v4, :cond_9

    .line 234
    .line 235
    const/4 v7, 0x0

    .line 236
    :goto_2
    array-length v8, v3

    .line 237
    if-ge v5, v8, :cond_8

    .line 238
    .line 239
    aget-char v6, v3, v5

    .line 240
    .line 241
    const/16 v8, 0x30

    .line 242
    .line 243
    if-lt v6, v8, :cond_8

    .line 244
    .line 245
    const/16 v10, 0x39

    .line 246
    .line 247
    if-gt v6, v10, :cond_8

    .line 248
    .line 249
    mul-int/lit8 v7, v7, 0xa

    .line 250
    .line 251
    add-int/2addr v7, v6

    .line 252
    sub-int/2addr v7, v8

    .line 253
    add-int/lit8 v5, v5, 0x1

    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_8
    shl-int/lit8 v8, v9, 0x8

    .line 257
    .line 258
    add-int v9, v8, v7

    .line 259
    .line 260
    add-int/lit8 v5, v5, 0x1

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_9
    :goto_3
    array-length v2, v3

    .line 264
    if-ge v5, v2, :cond_a

    .line 265
    .line 266
    aget-char v2, v3, v5

    .line 267
    .line 268
    invoke-static {v2}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-eqz v2, :cond_a

    .line 273
    .line 274
    add-int/lit8 v5, v5, 0x1

    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_a
    move v2, v5

    .line 278
    :goto_4
    array-length v4, v3

    .line 279
    if-ge v2, v4, :cond_b

    .line 280
    .line 281
    aget-char v4, v3, v2

    .line 282
    .line 283
    invoke-static {v4}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 284
    .line 285
    .line 286
    move-result v4

    .line 287
    if-nez v4, :cond_b

    .line 288
    .line 289
    add-int/lit8 v2, v2, 0x1

    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_b
    new-instance v3, LVb/b;

    .line 293
    .line 294
    invoke-virtual {v0, v5, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    const/16 v2, 0x20

    .line 299
    .line 300
    const/4 v4, 0x0

    .line 301
    invoke-direct {v3, v0, v2, v4}, LVb/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 302
    .line 303
    .line 304
    new-instance v0, LVb/g;

    .line 305
    .line 306
    const/4 v15, 0x1

    .line 307
    sget-object v16, LVb/g;->C:[B

    .line 308
    .line 309
    const/4 v10, 0x0

    .line 310
    const/4 v11, 0x0

    .line 311
    const/4 v12, 0x0

    .line 312
    const/4 v13, 0x0

    .line 313
    const/4 v14, 0x1

    .line 314
    move-object v7, v0

    .line 315
    move-object v8, v3

    .line 316
    invoke-direct/range {v7 .. v16}, LVb/g;-><init>(LVb/b;IZIZZZZ[B)V

    .line 317
    .line 318
    .line 319
    sget-object v2, LVb/a;->b:Ljava/util/Hashtable;

    .line 320
    .line 321
    invoke-virtual {v2, v3, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    goto/16 :goto_0

    .line 325
    .line 326
    :cond_c
    return-void
.end method
