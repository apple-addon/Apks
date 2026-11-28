.class public final LF3/d;
.super LF3/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF3/d$a;
    }
.end annotation


# instance fields
.field public final e:Landroid/content/ContentResolver;

.field public f:Landroid/net/Uri;

.field public g:Landroid/content/res/AssetFileDescriptor;

.field public h:Ljava/io/FileInputStream;

.field public i:J

.field public j:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LF3/b;-><init>(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LF3/d;->e:Landroid/content/ContentResolver;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(LF3/n;)J
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LF3/d$a;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "Could not open file descriptor for: "

    .line 6
    .line 7
    :try_start_0
    iget-object v4, v1, LF3/n;->a:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-virtual {v4}, Landroid/net/Uri;->normalizeScheme()Landroid/net/Uri;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iput-object v4, v0, LF3/d;->f:Landroid/net/Uri;

    .line 14
    .line 15
    invoke-virtual/range {p0 .. p1}, LF3/b;->e(LF3/n;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v4}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    const-string v6, "content"

    .line 23
    .line 24
    invoke-static {v5, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5
    :try_end_0
    .catch LF3/d$a; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    iget-object v6, v0, LF3/d;->e:Landroid/content/ContentResolver;

    .line 29
    .line 30
    const/4 v7, 0x1

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    :try_start_1
    new-instance v5, Landroid/os/Bundle;

    .line 34
    .line 35
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v8, "android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT"

    .line 39
    .line 40
    invoke-virtual {v5, v8, v7}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v8, "*/*"

    .line 44
    .line 45
    invoke-virtual {v6, v4, v8, v5}, Landroid/content/ContentResolver;->openTypedAssetFileDescriptor(Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/res/AssetFileDescriptor;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception v0

    .line 51
    const/16 v2, 0x7d0

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_0
    const-string v5, "r"

    .line 56
    .line 57
    invoke-virtual {v6, v4, v5}, Landroid/content/ContentResolver;->openAssetFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    :goto_0
    iput-object v5, v0, LF3/d;->g:Landroid/content/res/AssetFileDescriptor;

    .line 62
    .line 63
    if-eqz v5, :cond_b

    .line 64
    .line 65
    invoke-virtual {v5}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    .line 66
    .line 67
    .line 68
    move-result-wide v8

    .line 69
    new-instance v2, Ljava/io/FileInputStream;

    .line 70
    .line 71
    invoke-virtual {v5}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-direct {v2, v4}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 76
    .line 77
    .line 78
    iput-object v2, v0, LF3/d;->h:Ljava/io/FileInputStream;
    :try_end_1
    .catch LF3/d$a; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 79
    .line 80
    const-wide/16 v10, -0x1

    .line 81
    .line 82
    cmp-long v4, v8, v10

    .line 83
    .line 84
    const/16 v6, 0x7d8

    .line 85
    .line 86
    const/4 v12, 0x0

    .line 87
    iget-wide v13, v1, LF3/n;->f:J

    .line 88
    .line 89
    if-eqz v4, :cond_2

    .line 90
    .line 91
    cmp-long v15, v13, v8

    .line 92
    .line 93
    if-gtz v15, :cond_1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    :try_start_2
    new-instance v0, LF3/d$a;

    .line 97
    .line 98
    invoke-direct {v0, v6, v12}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 99
    .line 100
    .line 101
    throw v0

    .line 102
    :cond_2
    :goto_1
    invoke-virtual {v5}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 103
    .line 104
    .line 105
    move-result-wide v15

    .line 106
    move v5, v4

    .line 107
    add-long v3, v15, v13

    .line 108
    .line 109
    invoke-virtual {v2, v3, v4}, Ljava/io/FileInputStream;->skip(J)J

    .line 110
    .line 111
    .line 112
    move-result-wide v3

    .line 113
    sub-long/2addr v3, v15

    .line 114
    cmp-long v13, v3, v13

    .line 115
    .line 116
    if-nez v13, :cond_a

    .line 117
    .line 118
    const-wide/16 v13, 0x0

    .line 119
    .line 120
    if-nez v5, :cond_5

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 127
    .line 128
    .line 129
    move-result-wide v3

    .line 130
    cmp-long v5, v3, v13

    .line 131
    .line 132
    if-nez v5, :cond_3

    .line 133
    .line 134
    iput-wide v10, v0, LF3/d;->i:J

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_3
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->position()J

    .line 138
    .line 139
    .line 140
    move-result-wide v8

    .line 141
    sub-long/2addr v3, v8

    .line 142
    iput-wide v3, v0, LF3/d;->i:J

    .line 143
    .line 144
    cmp-long v2, v3, v13

    .line 145
    .line 146
    if-ltz v2, :cond_4

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_4
    new-instance v0, LF3/d$a;

    .line 150
    .line 151
    invoke-direct {v0, v6, v12}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 152
    .line 153
    .line 154
    throw v0

    .line 155
    :cond_5
    sub-long/2addr v8, v3

    .line 156
    iput-wide v8, v0, LF3/d;->i:J
    :try_end_2
    .catch LF3/d$a; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 157
    .line 158
    cmp-long v2, v8, v13

    .line 159
    .line 160
    if-ltz v2, :cond_9

    .line 161
    .line 162
    :goto_2
    iget-wide v2, v1, LF3/n;->g:J

    .line 163
    .line 164
    cmp-long v4, v2, v10

    .line 165
    .line 166
    if-eqz v4, :cond_7

    .line 167
    .line 168
    iget-wide v5, v0, LF3/d;->i:J

    .line 169
    .line 170
    cmp-long v8, v5, v10

    .line 171
    .line 172
    if-nez v8, :cond_6

    .line 173
    .line 174
    move-wide v5, v2

    .line 175
    goto :goto_3

    .line 176
    :cond_6
    invoke-static {v5, v6, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 177
    .line 178
    .line 179
    move-result-wide v5

    .line 180
    :goto_3
    iput-wide v5, v0, LF3/d;->i:J

    .line 181
    .line 182
    :cond_7
    iput-boolean v7, v0, LF3/d;->j:Z

    .line 183
    .line 184
    invoke-virtual/range {p0 .. p1}, LF3/b;->f(LF3/n;)V

    .line 185
    .line 186
    .line 187
    if-eqz v4, :cond_8

    .line 188
    .line 189
    return-wide v2

    .line 190
    :cond_8
    iget-wide v0, v0, LF3/d;->i:J

    .line 191
    .line 192
    return-wide v0

    .line 193
    :cond_9
    :try_start_3
    new-instance v0, LF3/d$a;

    .line 194
    .line 195
    invoke-direct {v0, v6, v12}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 196
    .line 197
    .line 198
    throw v0

    .line 199
    :cond_a
    new-instance v0, LF3/d$a;

    .line 200
    .line 201
    invoke-direct {v0, v6, v12}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 202
    .line 203
    .line 204
    throw v0

    .line 205
    :cond_b
    new-instance v0, LF3/d$a;

    .line 206
    .line 207
    new-instance v1, Ljava/io/IOException;

    .line 208
    .line 209
    new-instance v3, Ljava/lang/StringBuilder;

    .line 210
    .line 211
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch LF3/d$a; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 222
    .line 223
    .line 224
    const/16 v2, 0x7d0

    .line 225
    .line 226
    :try_start_4
    invoke-direct {v0, v2, v1}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 227
    .line 228
    .line 229
    throw v0
    :try_end_4
    .catch LF3/d$a; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 230
    :catch_1
    move-exception v0

    .line 231
    :goto_4
    new-instance v1, LF3/d$a;

    .line 232
    .line 233
    instance-of v3, v0, Ljava/io/FileNotFoundException;

    .line 234
    .line 235
    if-eqz v3, :cond_c

    .line 236
    .line 237
    const/16 v3, 0x7d5

    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_c
    move v3, v2

    .line 241
    :goto_5
    invoke-direct {v1, v3, v0}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 242
    .line 243
    .line 244
    throw v1

    .line 245
    :catch_2
    move-exception v0

    .line 246
    throw v0
.end method

.method public final close()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LF3/d$a;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LF3/d;->f:Landroid/net/Uri;

    .line 3
    .line 4
    const/16 v1, 0x7d0

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    :try_start_0
    iget-object v3, p0, LF3/d;->h:Ljava/io/FileInputStream;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v3

    .line 16
    goto :goto_5

    .line 17
    :catch_0
    move-exception v3

    .line 18
    goto :goto_4

    .line 19
    :cond_0
    :goto_0
    iput-object v0, p0, LF3/d;->h:Ljava/io/FileInputStream;

    .line 20
    .line 21
    :try_start_1
    iget-object v3, p0, LF3/d;->g:Landroid/content/res/AssetFileDescriptor;

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :catchall_1
    move-exception v1

    .line 30
    goto :goto_3

    .line 31
    :catch_1
    move-exception v3

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_1
    iput-object v0, p0, LF3/d;->g:Landroid/content/res/AssetFileDescriptor;

    .line 34
    .line 35
    iget-boolean v0, p0, LF3/d;->j:Z

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iput-boolean v2, p0, LF3/d;->j:Z

    .line 40
    .line 41
    invoke-virtual {p0}, LF3/b;->d()V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void

    .line 45
    :goto_2
    :try_start_2
    new-instance v4, LF3/d$a;

    .line 46
    .line 47
    invoke-direct {v4, v1, v3}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 48
    .line 49
    .line 50
    throw v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 51
    :goto_3
    iput-object v0, p0, LF3/d;->g:Landroid/content/res/AssetFileDescriptor;

    .line 52
    .line 53
    iget-boolean v0, p0, LF3/d;->j:Z

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    iput-boolean v2, p0, LF3/d;->j:Z

    .line 58
    .line 59
    invoke-virtual {p0}, LF3/b;->d()V

    .line 60
    .line 61
    .line 62
    :cond_3
    throw v1

    .line 63
    :goto_4
    :try_start_3
    new-instance v4, LF3/d$a;

    .line 64
    .line 65
    invoke-direct {v4, v1, v3}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 66
    .line 67
    .line 68
    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 69
    :goto_5
    iput-object v0, p0, LF3/d;->h:Ljava/io/FileInputStream;

    .line 70
    .line 71
    :try_start_4
    iget-object v4, p0, LF3/d;->g:Landroid/content/res/AssetFileDescriptor;

    .line 72
    .line 73
    if-eqz v4, :cond_4

    .line 74
    .line 75
    invoke-virtual {v4}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 76
    .line 77
    .line 78
    goto :goto_6

    .line 79
    :catchall_2
    move-exception v1

    .line 80
    goto :goto_8

    .line 81
    :catch_2
    move-exception v3

    .line 82
    goto :goto_7

    .line 83
    :cond_4
    :goto_6
    iput-object v0, p0, LF3/d;->g:Landroid/content/res/AssetFileDescriptor;

    .line 84
    .line 85
    iget-boolean v0, p0, LF3/d;->j:Z

    .line 86
    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    iput-boolean v2, p0, LF3/d;->j:Z

    .line 90
    .line 91
    invoke-virtual {p0}, LF3/b;->d()V

    .line 92
    .line 93
    .line 94
    :cond_5
    throw v3

    .line 95
    :goto_7
    :try_start_5
    new-instance v4, LF3/d$a;

    .line 96
    .line 97
    invoke-direct {v4, v1, v3}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 98
    .line 99
    .line 100
    throw v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 101
    :goto_8
    iput-object v0, p0, LF3/d;->g:Landroid/content/res/AssetFileDescriptor;

    .line 102
    .line 103
    iget-boolean v0, p0, LF3/d;->j:Z

    .line 104
    .line 105
    if-eqz v0, :cond_6

    .line 106
    .line 107
    iput-boolean v2, p0, LF3/d;->j:Z

    .line 108
    .line 109
    invoke-virtual {p0}, LF3/b;->d()V

    .line 110
    .line 111
    .line 112
    :cond_6
    throw v1
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, LF3/d;->f:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final read([BII)I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LF3/d$a;
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    iget-wide v0, p0, LF3/d;->i:J

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v2, v0, v2

    .line 10
    .line 11
    const/4 v3, -0x1

    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    const-wide/16 v4, -0x1

    .line 16
    .line 17
    cmp-long v2, v0, v4

    .line 18
    .line 19
    if-nez v2, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    int-to-long v6, p3

    .line 23
    :try_start_0
    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    long-to-int p3, v0

    .line 28
    :goto_0
    iget-object v0, p0, LF3/d;->h:Ljava/io/FileInputStream;

    .line 29
    .line 30
    sget v1, LC3/d0;->a:I

    .line 31
    .line 32
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/FileInputStream;->read([BII)I

    .line 33
    .line 34
    .line 35
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-ne p1, v3, :cond_3

    .line 37
    .line 38
    :goto_1
    return v3

    .line 39
    :cond_3
    iget-wide p2, p0, LF3/d;->i:J

    .line 40
    .line 41
    cmp-long v0, p2, v4

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    int-to-long v0, p1

    .line 46
    sub-long/2addr p2, v0

    .line 47
    iput-wide p2, p0, LF3/d;->i:J

    .line 48
    .line 49
    :cond_4
    invoke-virtual {p0, p1}, LF3/b;->c(I)V

    .line 50
    .line 51
    .line 52
    return p1

    .line 53
    :catch_0
    move-exception p0

    .line 54
    new-instance p1, LF3/d$a;

    .line 55
    .line 56
    const/16 p2, 0x7d0

    .line 57
    .line 58
    invoke-direct {p1, p2, p0}, LF3/k;-><init>(ILjava/lang/Exception;)V

    .line 59
    .line 60
    .line 61
    throw p1
.end method
