.class public final LD8/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD8/c$a;,
        LD8/c$b;
    }
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:LUj/d;

.field public final b:LQj/o0;


# direct methods
.method public constructor <init>(LUj/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD8/c;->a:LUj/d;

    .line 5
    .line 6
    const/4 p1, 0x7

    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v0, v1, p1}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LD8/c;->b:LQj/o0;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(LD8/c;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p3, LD8/e;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p3

    .line 9
    check-cast v0, LD8/e;

    .line 10
    .line 11
    iget v1, v0, LD8/e;->g:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LD8/e;->g:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LD8/e;

    .line 24
    .line 25
    invoke-direct {v0, p0, p3}, LD8/e;-><init>(LD8/c;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p0, v0, LD8/e;->e:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v1, v0, LD8/e;->g:I

    .line 33
    .line 34
    const/4 v2, 0x3

    .line 35
    const/4 v3, 0x2

    .line 36
    const/4 v4, 0x1

    .line 37
    const/4 v5, 0x0

    .line 38
    if-eqz v1, :cond_4

    .line 39
    .line 40
    if-eq v1, v4, :cond_3

    .line 41
    .line 42
    if-eq v1, v3, :cond_2

    .line 43
    .line 44
    if-ne v1, v2, :cond_1

    .line 45
    .line 46
    iget-object p1, v0, LD8/e;->c:Landroid/content/Context;

    .line 47
    .line 48
    iget-object p2, v0, LD8/e;->b:Ljava/lang/String;

    .line 49
    .line 50
    iget-object p3, v0, LD8/e;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-object p1, v0, LD8/e;->c:Landroid/content/Context;

    .line 66
    .line 67
    iget-object p2, v0, LD8/e;->b:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v1, v0, LD8/e;->a:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    iget-object p1, v0, LD8/e;->d:Ljava/io/File;

    .line 76
    .line 77
    iget-object p2, v0, LD8/e;->c:Landroid/content/Context;

    .line 78
    .line 79
    iget-object v1, v0, LD8/e;->b:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v4, v0, LD8/e;->a:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    move-object v7, v1

    .line 87
    move-object v1, p2

    .line 88
    move-object p2, v7

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 94
    .line 95
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-static {p0}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    sget-object v6, Lja/J;->a:Lja/J;

    .line 104
    .line 105
    iput-object p1, v0, LD8/e;->a:Ljava/lang/String;

    .line 106
    .line 107
    iput-object p2, v0, LD8/e;->b:Ljava/lang/String;

    .line 108
    .line 109
    iput-object p0, v0, LD8/e;->c:Landroid/content/Context;

    .line 110
    .line 111
    iput-object v1, v0, LD8/e;->d:Ljava/io/File;

    .line 112
    .line 113
    iput v4, v0, LD8/e;->g:I

    .line 114
    .line 115
    invoke-virtual {v6, v0}, Lja/J;->b(Lgi/c;)Ljava/lang/Enum;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    if-ne v4, p3, :cond_5

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_5
    move-object v7, v1

    .line 123
    move-object v1, p0

    .line 124
    move-object p0, v4

    .line 125
    move-object v4, p1

    .line 126
    move-object p1, v7

    .line 127
    :goto_1
    check-cast p0, Lcom/apple/android/music/download/g;

    .line 128
    .line 129
    if-nez p1, :cond_8

    .line 130
    .line 131
    sget-object v6, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 132
    .line 133
    if-ne p0, v6, :cond_8

    .line 134
    .line 135
    invoke-static {}, Ls8/j;->h()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-eqz p0, :cond_8

    .line 140
    .line 141
    sget-object p0, Lja/J;->a:Lja/J;

    .line 142
    .line 143
    sget-object p1, Lcom/apple/android/music/download/g;->APPSPACE:Lcom/apple/android/music/download/g;

    .line 144
    .line 145
    iput-object v4, v0, LD8/e;->a:Ljava/lang/String;

    .line 146
    .line 147
    iput-object p2, v0, LD8/e;->b:Ljava/lang/String;

    .line 148
    .line 149
    iput-object v1, v0, LD8/e;->c:Landroid/content/Context;

    .line 150
    .line 151
    iput-object v5, v0, LD8/e;->d:Ljava/io/File;

    .line 152
    .line 153
    iput v3, v0, LD8/e;->g:I

    .line 154
    .line 155
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    invoke-static {p1, v0}, Lja/J;->j(Lcom/apple/android/music/download/g;Lgi/c;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-ne p0, p3, :cond_6

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_6
    move-object p1, v1

    .line 166
    move-object v1, v4

    .line 167
    :goto_2
    sget-object p0, Lja/J;->a:Lja/J;

    .line 168
    .line 169
    sget-object v3, LMa/b$b;->DOWNLOAD_LOCATION_INTERNAL_STORAGE:LMa/b$b;

    .line 170
    .line 171
    invoke-virtual {v3}, LMa/b$b;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    const-string v4, "toString(...)"

    .line 176
    .line 177
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    iput-object v1, v0, LD8/e;->a:Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, v0, LD8/e;->b:Ljava/lang/String;

    .line 183
    .line 184
    iput-object p1, v0, LD8/e;->c:Landroid/content/Context;

    .line 185
    .line 186
    iput v2, v0, LD8/e;->g:I

    .line 187
    .line 188
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    invoke-static {v3, v0}, Lja/J;->i(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    if-ne p0, p3, :cond_7

    .line 196
    .line 197
    :goto_3
    return-object p3

    .line 198
    :cond_7
    move-object p3, v1

    .line 199
    :goto_4
    invoke-static {p1}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    move-object v4, p3

    .line 204
    :cond_8
    if-eqz p1, :cond_a

    .line 205
    .line 206
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    if-eqz p0, :cond_a

    .line 211
    .line 212
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    if-nez p0, :cond_9

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_9
    :try_start_0
    new-instance p0, Ljava/io/File;

    .line 220
    .line 221
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    sget-object p3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 226
    .line 227
    const-string v0, "adamId"

    .line 228
    .line 229
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    const-string v0, "_lyrics.txt"

    .line 233
    .line 234
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    new-instance v0, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    invoke-direct {p0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 260
    .line 261
    new-instance p2, Ljava/io/PrintWriter;

    .line 262
    .line 263
    new-instance p3, Ljava/io/OutputStreamWriter;

    .line 264
    .line 265
    new-instance v0, Ljava/io/FileOutputStream;

    .line 266
    .line 267
    invoke-direct {v0, p0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 268
    .line 269
    .line 270
    invoke-direct {p3, v0, p1}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 271
    .line 272
    .line 273
    new-instance p1, Ljava/io/BufferedWriter;

    .line 274
    .line 275
    const/16 v0, 0x2000

    .line 276
    .line 277
    invoke-direct {p1, p3, v0}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V

    .line 278
    .line 279
    .line 280
    invoke-direct {p2, p1}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 281
    .line 282
    .line 283
    :try_start_1
    invoke-virtual {p2, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 287
    .line 288
    :try_start_2
    invoke-virtual {p2}, Ljava/io/PrintWriter;->close()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 295
    return-object p0

    .line 296
    :catchall_0
    move-exception p0

    .line 297
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 298
    :catchall_1
    move-exception p1

    .line 299
    :try_start_4
    invoke-static {p2, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 300
    .line 301
    .line 302
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 303
    :catch_0
    :cond_a
    :goto_5
    return-object v5
.end method
