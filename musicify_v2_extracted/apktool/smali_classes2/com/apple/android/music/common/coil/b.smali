.class public final Lcom/apple/android/music/common/coil/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/coil/b$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/common/coil/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/coil/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/coil/b;->a:Lcom/apple/android/music/common/coil/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;IILcom/apple/android/music/common/coil/a;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object/from16 v0, p7

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/android/music/common/coil/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/common/coil/c;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/android/music/common/coil/c;->g:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/apple/android/music/common/coil/c;->g:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lcom/apple/android/music/common/coil/c;

    .line 23
    .line 24
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/common/coil/c;-><init>(Lcom/apple/android/music/common/coil/b;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, Lcom/apple/android/music/common/coil/c;->e:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lcom/apple/android/music/common/coil/c;->g:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v1, Lcom/apple/android/music/common/coil/c;->d:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p1, v1, Lcom/apple/android/music/common/coil/c;->c:Lcom/apple/android/music/common/coil/a;

    .line 41
    .line 42
    iget-object p2, v1, Lcom/apple/android/music/common/coil/c;->b:Landroid/content/Context;

    .line 43
    .line 44
    iget-object v1, v1, Lcom/apple/android/music/common/coil/c;->a:Lcom/apple/android/music/common/coil/b;

    .line 45
    .line 46
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object v10, p1

    .line 50
    move-object p1, p2

    .line 51
    move-object p2, p0

    .line 52
    move-object p0, v1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 66
    .line 67
    .line 68
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 69
    .line 70
    sget-object v0, LXj/b;->b:LXj/b;

    .line 71
    .line 72
    new-instance v5, Lcom/apple/android/music/common/coil/d;

    .line 73
    .line 74
    const/4 v11, 0x0

    .line 75
    move-object v6, p1

    .line 76
    move-object v7, p2

    .line 77
    move v8, p3

    .line 78
    move/from16 v9, p4

    .line 79
    .line 80
    move-object/from16 v10, p5

    .line 81
    .line 82
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/common/coil/d;-><init>(Landroid/content/Context;Ljava/lang/String;IILcom/apple/android/music/common/coil/a;Lkotlin/coroutines/Continuation;)V

    .line 83
    .line 84
    .line 85
    iput-object p0, v1, Lcom/apple/android/music/common/coil/c;->a:Lcom/apple/android/music/common/coil/b;

    .line 86
    .line 87
    iput-object p1, v1, Lcom/apple/android/music/common/coil/c;->b:Landroid/content/Context;

    .line 88
    .line 89
    iput-object v10, v1, Lcom/apple/android/music/common/coil/c;->c:Lcom/apple/android/music/common/coil/a;

    .line 90
    .line 91
    move-object/from16 p2, p6

    .line 92
    .line 93
    iput-object p2, v1, Lcom/apple/android/music/common/coil/c;->d:Ljava/lang/String;

    .line 94
    .line 95
    iput v4, v1, Lcom/apple/android/music/common/coil/c;->g:I

    .line 96
    .line 97
    invoke-static {v0, v5, v1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    if-ne v0, v2, :cond_3

    .line 102
    .line 103
    return-object v2

    .line 104
    :cond_3
    :goto_1
    check-cast v0, Li6/h;

    .line 105
    .line 106
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 107
    .line 108
    .line 109
    instance-of v1, v0, Li6/o;

    .line 110
    .line 111
    const/4 v2, 0x0

    .line 112
    if-eqz v1, :cond_9

    .line 113
    .line 114
    check-cast v0, Li6/o;

    .line 115
    .line 116
    iget-object v0, v0, Li6/o;->a:Landroid/graphics/drawable/Drawable;

    .line 117
    .line 118
    const/4 v1, 0x7

    .line 119
    const/4 v3, 0x0

    .line 120
    invoke-static {v0, v3, v3, v1}, Lo2/b;->b(Landroid/graphics/drawable/Drawable;III)Landroid/graphics/Bitmap;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    if-nez p0, :cond_4

    .line 132
    .line 133
    return-object v2

    .line 134
    :cond_4
    new-instance p1, Ljava/io/File;

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    const-string v1, "/"

    .line 141
    .line 142
    invoke-static {p0, v1, p2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-direct {p1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :try_start_0
    new-instance p0, Ljava/io/FileOutputStream;

    .line 150
    .line 151
    invoke-direct {p0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 152
    .line 153
    .line 154
    :try_start_1
    sget-object p2, Lcom/apple/android/music/common/coil/b$a;->a:[I

    .line 155
    .line 156
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    aget p2, p2, v1

    .line 161
    .line 162
    if-eq p2, v4, :cond_6

    .line 163
    .line 164
    const/4 v1, 0x2

    .line 165
    if-ne p2, v1, :cond_5

    .line 166
    .line 167
    sget-object p2, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :catchall_0
    move-exception v0

    .line 171
    move-object p1, v0

    .line 172
    move-object v2, p0

    .line 173
    goto :goto_5

    .line 174
    :catch_0
    move-exception v0

    .line 175
    move-object p1, v0

    .line 176
    goto :goto_3

    .line 177
    :cond_5
    new-instance p1, Lai/n;

    .line 178
    .line 179
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 180
    .line 181
    .line 182
    throw p1

    .line 183
    :cond_6
    sget-object p2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 184
    .line 185
    :goto_2
    const/16 v1, 0x64

    .line 186
    .line 187
    invoke-virtual {v0, p2, v1, p0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 194
    .line 195
    .line 196
    :try_start_2
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 197
    .line 198
    .line 199
    return-object p1

    .line 200
    :catch_1
    move-exception v0

    .line 201
    move-object p0, v0

    .line 202
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-object v2, p1

    .line 206
    goto :goto_4

    .line 207
    :catchall_1
    move-exception v0

    .line 208
    move-object p1, v0

    .line 209
    goto :goto_5

    .line 210
    :catch_2
    move-exception v0

    .line 211
    move-object p1, v0

    .line 212
    move-object p0, v2

    .line 213
    :goto_3
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 214
    .line 215
    .line 216
    if-eqz p0, :cond_7

    .line 217
    .line 218
    :try_start_4
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :catch_3
    move-exception v0

    .line 223
    move-object p0, v0

    .line 224
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    :cond_7
    :goto_4
    return-object v2

    .line 228
    :goto_5
    if-eqz v2, :cond_8

    .line 229
    .line 230
    :try_start_5
    invoke-virtual {v2}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 231
    .line 232
    .line 233
    goto :goto_6

    .line 234
    :catch_4
    move-exception v0

    .line 235
    move-object p0, v0

    .line 236
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    :cond_8
    :goto_6
    throw p1

    .line 240
    :cond_9
    instance-of p0, v0, Li6/e;

    .line 241
    .line 242
    if-eqz p0, :cond_a

    .line 243
    .line 244
    check-cast v0, Li6/e;

    .line 245
    .line 246
    iget-object p0, v0, Li6/e;->c:Ljava/lang/Throwable;

    .line 247
    .line 248
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    iget-object p1, v0, Li6/e;->c:Ljava/lang/Throwable;

    .line 253
    .line 254
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 261
    .line 262
    .line 263
    return-object v2

    .line 264
    :cond_a
    new-instance p0, Lai/n;

    .line 265
    .line 266
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 267
    .line 268
    .line 269
    throw p0
.end method
