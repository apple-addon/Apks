.class public Lh5/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public a:I

.field public b:Ljava/io/RandomAccessFile;

.field public c:Ljava/lang/String;

.field public d:I

.field public e:Z

.field public final f:Lh5/e;

.field public g:I

.field public h:I

.field public i:Landroid/content/Context;


# direct methods
.method public constructor <init>(ILjava/io/File;ILjava/lang/String;Ljava/lang/Integer;Lh5/e;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lh5/j;->d:I

    .line 6
    .line 7
    iput-object p7, p0, Lh5/j;->i:Landroid/content/Context;

    .line 8
    .line 9
    iput p1, p0, Lh5/j;->a:I

    .line 10
    .line 11
    iput-object p4, p0, Lh5/j;->c:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz p5, :cond_0

    .line 14
    .line 15
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    iput p4, p0, Lh5/j;->d:I

    .line 20
    .line 21
    :cond_0
    :try_start_0
    new-instance p4, Ljava/io/RandomAccessFile;

    .line 22
    .line 23
    const-string p5, "rwd"

    .line 24
    .line 25
    invoke-direct {p4, p2, p5}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object p4, p0, Lh5/j;->b:Ljava/io/RandomAccessFile;
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p2

    .line 32
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iput-object p6, p0, Lh5/j;->f:Lh5/e;

    .line 36
    .line 37
    mul-int p2, p1, p3

    .line 38
    .line 39
    iget p4, p0, Lh5/j;->d:I

    .line 40
    .line 41
    add-int/2addr p2, p4

    .line 42
    iput p2, p0, Lh5/j;->g:I

    .line 43
    .line 44
    add-int/lit8 p1, p1, 0x1

    .line 45
    .line 46
    mul-int p1, p1, p3

    .line 47
    .line 48
    iput p1, p0, Lh5/j;->h:I

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lh5/j;->c:Ljava/lang/String;

    .line 3
    .line 4
    const-string v2, "https://api-content.dropbox.com"

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lh5/j;->c:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, "?locale=en"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lh5/j;->c:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v1

    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :cond_0
    :goto_0
    new-instance v1, Ljava/net/URL;

    .line 38
    .line 39
    iget-object v2, p0, Lh5/j;->c:Ljava/lang/String;

    .line 40
    .line 41
    invoke-direct {v1, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/net/HttpURLConnection;

    .line 49
    .line 50
    const/16 v2, 0x1388

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 53
    .line 54
    .line 55
    const-string v2, "GET"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v2, "Range"

    .line 61
    .line 62
    new-instance v3, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v4, "bytes="

    .line 68
    .line 69
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget v4, p0, Lh5/j;->g:I

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v4, "-"

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget v4, p0, Lh5/j;->h:I

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v1, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v2, "Accept-Encoding"

    .line 95
    .line 96
    const-string v3, "zh-CN"

    .line 97
    .line 98
    invoke-virtual {v1, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v2, "Charset"

    .line 102
    .line 103
    const-string v3, "utf-8"

    .line 104
    .line 105
    invoke-virtual {v1, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    const/16 v3, 0xce

    .line 113
    .line 114
    if-eq v2, v3, :cond_1

    .line 115
    .line 116
    return-void

    .line 117
    :cond_1
    invoke-virtual {v1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    const/16 v3, 0x400

    .line 122
    .line 123
    new-array v3, v3, [B

    .line 124
    .line 125
    iget-object v4, p0, Lh5/j;->b:Ljava/io/RandomAccessFile;

    .line 126
    .line 127
    iget v5, p0, Lh5/j;->g:I

    .line 128
    .line 129
    int-to-long v5, v5

    .line 130
    invoke-virtual {v4, v5, v6}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 131
    .line 132
    .line 133
    :goto_1
    iget-object v4, p0, Lh5/j;->f:Lh5/e;

    .line 134
    .line 135
    iget-boolean v4, v4, Lh5/e;->e:Z

    .line 136
    .line 137
    if-nez v4, :cond_2

    .line 138
    .line 139
    invoke-virtual {v2, v3}, Ljava/io/InputStream;->read([B)I

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    const/4 v5, -0x1

    .line 144
    if-eq v4, v5, :cond_2

    .line 145
    .line 146
    iget-object v5, p0, Lh5/j;->f:Lh5/e;

    .line 147
    .line 148
    iget-boolean v5, v5, Lh5/e;->h:Z

    .line 149
    .line 150
    if-nez v5, :cond_2

    .line 151
    .line 152
    iget-object v5, p0, Lh5/j;->b:Ljava/io/RandomAccessFile;

    .line 153
    .line 154
    const/4 v6, 0x0

    .line 155
    invoke-virtual {v5, v3, v6, v4}, Ljava/io/RandomAccessFile;->write([BII)V

    .line 156
    .line 157
    .line 158
    iget v5, p0, Lh5/j;->d:I

    .line 159
    .line 160
    add-int/2addr v5, v4

    .line 161
    iput v5, p0, Lh5/j;->d:I

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_2
    iget-object v3, p0, Lh5/j;->b:Ljava/io/RandomAccessFile;

    .line 165
    .line 166
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 173
    .line 174
    .line 175
    iget-object v1, p0, Lh5/j;->f:Lh5/e;

    .line 176
    .line 177
    iget-boolean v1, v1, Lh5/e;->e:Z

    .line 178
    .line 179
    if-nez v1, :cond_4

    .line 180
    .line 181
    iput-boolean v0, p0, Lh5/j;->e:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :goto_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 185
    .line 186
    .line 187
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 188
    .line 189
    new-instance v3, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    .line 193
    .line 194
    const-string v4, "threadDownload error:"

    .line 195
    .line 196
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    iget-object v1, v1, Lh5/i;->a:Ljava/util/HashMap;

    .line 218
    .line 219
    if-eqz v1, :cond_3

    .line 220
    .line 221
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    iget-object v1, v1, Lh5/i;->a:Ljava/util/HashMap;

    .line 226
    .line 227
    iget-object v2, p0, Lh5/j;->c:Ljava/lang/String;

    .line 228
    .line 229
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_3

    .line 234
    .line 235
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    iget-object v1, v1, Lh5/i;->a:Ljava/util/HashMap;

    .line 240
    .line 241
    iget-object v2, p0, Lh5/j;->c:Ljava/lang/String;

    .line 242
    .line 243
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    check-cast v1, Lh5/g;

    .line 248
    .line 249
    iget-object v1, v1, Lh5/g;->f:Lh5/e;

    .line 250
    .line 251
    iput-boolean v0, v1, Lh5/e;->e:Z

    .line 252
    .line 253
    :cond_3
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    iget-object v0, v0, Lh5/i;->a:Ljava/util/HashMap;

    .line 258
    .line 259
    iget-object v1, p0, Lh5/j;->c:Ljava/lang/String;

    .line 260
    .line 261
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    check-cast v0, Lh5/g;

    .line 266
    .line 267
    iget-object v1, p0, Lh5/j;->c:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v0, v1}, Lh5/g;->b(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    :cond_4
    :goto_3
    return-void
.end method
