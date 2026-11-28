.class public Lh5/g$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh5/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh5/g;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/os/Message;

.field public final synthetic b:Lh5/g;


# direct methods
.method public constructor <init>(Lh5/g;Landroid/os/Message;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lh5/g$b;->b:Lh5/g;

    .line 2
    .line 3
    iput-object p2, p0, Lh5/g$b;->a:Landroid/os/Message;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(II)V
    .locals 6

    .line 1
    iget-object v0, p0, Lh5/g$b;->a:Landroid/os/Message;

    .line 2
    .line 3
    iput p1, v0, Landroid/os/Message;->arg1:I

    .line 4
    .line 5
    iget-object v1, p0, Lh5/g$b;->b:Lh5/g;

    .line 6
    .line 7
    iget-object v2, v1, Lh5/g;->c:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v0, v1, Lh5/g;->d:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v1, v2, p1, p2, v0}, Lh5/g;->f(Lh5/g;Ljava/lang/String;IILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    int-to-float p1, p1

    .line 17
    iget-object p2, p0, Lh5/g$b;->b:Lh5/g;

    .line 18
    .line 19
    iget-object p2, p2, Lh5/g;->f:Lh5/e;

    .line 20
    .line 21
    iget p2, p2, Lh5/e;->a:I

    .line 22
    .line 23
    int-to-float p2, p2

    .line 24
    div-float/2addr p1, p2

    .line 25
    const/high16 p2, 0x42c80000    # 100.0f

    .line 26
    .line 27
    mul-float p1, p1, p2

    .line 28
    .line 29
    float-to-int p1, p1

    .line 30
    const/16 p2, 0x64

    .line 31
    .line 32
    if-ne p1, p2, :cond_3

    .line 33
    .line 34
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget p2, p1, Lh5/i;->c:I

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    sub-int/2addr p2, v0

    .line 42
    iput p2, p1, Lh5/i;->c:I

    .line 43
    .line 44
    iget-object p1, p0, Lh5/g$b;->b:Lh5/g;

    .line 45
    .line 46
    iget-object p1, p1, Lh5/g;->m:Landroid/os/Handler;

    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lh5/g$b;->b:Lh5/g;

    .line 56
    .line 57
    invoke-static {p1}, Lh5/g;->g(Lh5/g;)Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Lh5/i;->g()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v2, p0, Lh5/g$b;->b:Lh5/g;

    .line 74
    .line 75
    iget-object v2, v2, Lh5/g;->d:Ljava/lang/String;

    .line 76
    .line 77
    new-instance v2, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v3, p0, Lh5/g$b;->b:Lh5/g;

    .line 83
    .line 84
    iget-object v3, v3, Lh5/g;->d:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string v3, "HIBY_EXTENSION"

    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    new-instance v3, Ljava/io/File;

    .line 99
    .line 100
    invoke-direct {v3, p1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 108
    .line 109
    .line 110
    iget-object v5, p0, Lh5/g$b;->b:Lh5/g;

    .line 111
    .line 112
    invoke-static {v5}, Lh5/g;->g(Lh5/g;)Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-static {v5}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v4, v5}, Lh5/i;->b(Ljava/lang/String;)Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-nez v4, :cond_0

    .line 125
    .line 126
    new-instance v3, Ljava/io/File;

    .line 127
    .line 128
    invoke-direct {v3, v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    :cond_0
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 132
    .line 133
    new-instance v4, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v5, "cacheFile name:"

    .line 139
    .line 140
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v2, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    :try_start_0
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_2

    .line 162
    .line 163
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 168
    .line 169
    .line 170
    iget-object v4, p0, Lh5/g$b;->b:Lh5/g;

    .line 171
    .line 172
    invoke-static {v4}, Lh5/g;->g(Lh5/g;)Landroid/content/Context;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-static {v4}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    invoke-virtual {v2, v4}, Lh5/i;->b(Ljava/lang/String;)Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-nez v2, :cond_1

    .line 185
    .line 186
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 191
    .line 192
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-direct {v4, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-object v3, p0, Lh5/g$b;->b:Lh5/g;

    .line 200
    .line 201
    iget-object v3, v3, Lh5/g;->d:Ljava/lang/String;

    .line 202
    .line 203
    invoke-virtual {v2, v4, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->renameFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)Z

    .line 204
    .line 205
    .line 206
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 211
    .line 212
    new-instance v4, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    iget-object v1, p0, Lh5/g$b;->b:Lh5/g;

    .line 226
    .line 227
    iget-object v1, v1, Lh5/g;->d:Ljava/lang/String;

    .line 228
    .line 229
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-direct {v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 240
    .line 241
    new-instance v4, Ljava/io/File;

    .line 242
    .line 243
    invoke-direct {v4, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2, v3, v1, v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->CopyOrMoveFileForSAF(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)Z

    .line 254
    .line 255
    .line 256
    goto :goto_0

    .line 257
    :catch_0
    move-exception p1

    .line 258
    goto :goto_1

    .line 259
    :cond_1
    new-instance p1, Ljava/io/File;

    .line 260
    .line 261
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 262
    .line 263
    .line 264
    iget-object p2, p0, Lh5/g$b;->b:Lh5/g;

    .line 265
    .line 266
    invoke-static {p2}, Lh5/g;->g(Lh5/g;)Landroid/content/Context;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-static {p2}, Lh5/i;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    iget-object v0, p0, Lh5/g$b;->b:Lh5/g;

    .line 275
    .line 276
    iget-object v0, v0, Lh5/g;->d:Ljava/lang/String;

    .line 277
    .line 278
    invoke-direct {p1, p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3, p1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 282
    .line 283
    .line 284
    :cond_2
    :goto_0
    iget-object p1, p0, Lh5/g$b;->b:Lh5/g;

    .line 285
    .line 286
    iget-object p1, p1, Lh5/g;->c:Ljava/lang/String;

    .line 287
    .line 288
    invoke-static {p1}, Lh5/d;->deleteDownloadSong(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    iget-object p1, p0, Lh5/g$b;->b:Lh5/g;

    .line 292
    .line 293
    invoke-static {p1}, Lh5/g;->h(Lh5/g;)V

    .line 294
    .line 295
    .line 296
    iget-object p1, p0, Lh5/g$b;->b:Lh5/g;

    .line 297
    .line 298
    iget-object p2, p1, Lh5/g;->d:Ljava/lang/String;

    .line 299
    .line 300
    invoke-static {p1, p2}, Lh5/g;->i(Lh5/g;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 301
    .line 302
    .line 303
    goto :goto_2

    .line 304
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 305
    .line 306
    .line 307
    :cond_3
    :goto_2
    return-void
.end method
