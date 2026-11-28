.class public Lcom/auraudio/music/ui/lyric/a$d;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/lyric/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/String;",
        "Ljava/lang/Void;",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/lyric/a;Lcom/auraudio/music/ui/lyric/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/lyric/a$d;-><init>(Lcom/auraudio/music/ui/lyric/a;)V

    return-void
.end method


# virtual methods
.method public varargs a([Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v1, p1, v0

    .line 3
    .line 4
    const-string v2, "Error"

    .line 5
    .line 6
    if-eqz v1, :cond_8

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_8

    .line 13
    .line 14
    aget-object v1, p1, v0

    .line 15
    .line 16
    const-string v3, "/"

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    aget-object v0, p1, v0

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    aget-object v1, p1, v1

    .line 30
    .line 31
    const-string v3, "sonyselect.com.cn"

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    return-object v2

    .line 40
    :cond_1
    array-length v2, p1

    .line 41
    const-string v3, "#"

    .line 42
    .line 43
    const/4 v4, 0x2

    .line 44
    if-lt v2, v4, :cond_3

    .line 45
    .line 46
    const-string v2, "smb://"

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const-string v5, ""

    .line 53
    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    :try_start_0
    const-string v2, "UTF-8"

    .line 57
    .line 58
    invoke-static {v0, v2}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v2, "[Domain="

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception v2

    .line 74
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getFileNameNoEx(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v6, ".lrc"

    .line 96
    .line 97
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    iget-object v5, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 108
    .line 109
    invoke-static {v5}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {v5, v2}, LN6/a;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    goto :goto_1

    .line 118
    :cond_3
    const-string v2, "error"

    .line 119
    .line 120
    :goto_1
    const-string v5, "OK"

    .line 121
    .line 122
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    const-string v7, "[onedrive_audio]"

    .line 127
    .line 128
    if-nez v6, :cond_4

    .line 129
    .line 130
    invoke-virtual {v0, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-nez v6, :cond_4

    .line 135
    .line 136
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 137
    .line 138
    invoke-static {v2}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v2, v0}, LN6/a;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    :cond_4
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    if-nez v6, :cond_5

    .line 151
    .line 152
    array-length p1, p1

    .line 153
    if-lt p1, v4, :cond_5

    .line 154
    .line 155
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/b;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getFileNameNoEx(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    new-instance v4, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string p1, "."

    .line 182
    .line 183
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 194
    .line 195
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v1, p1}, LN6/a;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    :cond_5
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    if-nez p1, :cond_6

    .line 208
    .line 209
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/b;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 214
    .line 215
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-virtual {v1, p1}, LN6/a;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    :cond_6
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    if-nez p1, :cond_8

    .line 228
    .line 229
    invoke-virtual {v0, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-eqz p1, :cond_7

    .line 234
    .line 235
    const/16 p1, 0x10

    .line 236
    .line 237
    invoke-virtual {v0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    new-instance v0, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 244
    .line 245
    .line 246
    const-string v1, "[common]"

    .line 247
    .line 248
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    :cond_7
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedLyric(Ljava/lang/String;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-nez v0, :cond_8

    .line 271
    .line 272
    new-instance v0, Ljava/lang/StringBuilder;

    .line 273
    .line 274
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 275
    .line 276
    .line 277
    const-string v1, "\u8be5\u6b4c\u8bcd\u4e0d\u652f\u6301\u81ea\u52a8\u6eda\u52a8\r\n\u8be5\u6b4c\u8bcd\u4e0d\u652f\u6301\u81ea\u52a8\u6eda\u52a8\n"

    .line 278
    .line 279
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 290
    .line 291
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-virtual {v0, p1}, LN6/a;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    :cond_8
    :goto_2
    return-object v2
.end method

.method public b(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "OK"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 11
    .line 12
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, LN6/a;->i()Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iput-object v3, v1, Lcom/auraudio/music/ui/lyric/a;->h:Ljava/util/ArrayList;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/ui/lyric/a;->h:Ljava/util/ArrayList;

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-lez v1, :cond_2

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 35
    .line 36
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->h(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/a$b;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 43
    .line 44
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->h(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/a$b;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 49
    .line 50
    invoke-static {v3}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3}, LN6/a;->h()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {v1, v3}, Lcom/auraudio/music/ui/lyric/a$b;->a(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 62
    .line 63
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 68
    .line 69
    iget-object v3, v3, Lcom/auraudio/music/ui/lyric/a;->h:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {v1, v3}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E(Ljava/util/List;)V

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 75
    .line 76
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 85
    .line 86
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setBlLrc(Z)V

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 94
    .line 95
    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/a;->h(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/a$b;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_3

    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 108
    .line 109
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1}, LN6/a;->i()Ljava/util/ArrayList;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-eqz p1, :cond_3

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, LN6/a;->i()Ljava/util/ArrayList;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-lez p1, :cond_3

    .line 134
    .line 135
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 136
    .line 137
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->h(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/a$b;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    const/4 v0, 0x1

    .line 142
    invoke-interface {p1, v0}, Lcom/auraudio/music/ui/lyric/a$b;->onLoadFinish(Z)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 147
    .line 148
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->h(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/a$b;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-interface {p1, v2}, Lcom/auraudio/music/ui/lyric/a$b;->onLoadFinish(Z)V

    .line 153
    .line 154
    .line 155
    :cond_4
    :goto_1
    return-void
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/a$d;->a([Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/a$d;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPreExecute()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a$d;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setBlLrc(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
