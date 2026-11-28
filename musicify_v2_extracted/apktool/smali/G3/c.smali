.class public final LG3/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LF3/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG3/c$a;
    }
.end annotation


# instance fields
.field public final a:LG3/a;

.field public final b:LF3/f;

.field public final c:LF3/B;

.field public final d:LF3/f;

.field public final e:Z

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public i:Landroid/net/Uri;

.field public j:LF3/n;

.field public k:LF3/n;

.field public l:LF3/f;

.field public m:J

.field public n:J

.field public o:J

.field public p:LG3/h;

.field public q:Z

.field public r:Z

.field public s:J


# direct methods
.method public constructor <init>(LG3/a;LF3/f;LF3/f;LG3/b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG3/c;->a:LG3/a;

    .line 5
    .line 6
    iput-object p3, p0, LG3/c;->b:LF3/f;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, LG3/c;->e:Z

    .line 10
    .line 11
    and-int/lit8 p3, p5, 0x2

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    const/4 p3, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p3, p1

    .line 18
    :goto_0
    iput-boolean p3, p0, LG3/c;->f:Z

    .line 19
    .line 20
    iput-boolean p1, p0, LG3/c;->g:Z

    .line 21
    .line 22
    iput-boolean p1, p0, LG3/c;->h:Z

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    iput-object p2, p0, LG3/c;->d:LF3/f;

    .line 28
    .line 29
    if-eqz p4, :cond_1

    .line 30
    .line 31
    new-instance p1, LF3/B;

    .line 32
    .line 33
    invoke-direct {p1, p2, p4}, LF3/B;-><init>(LF3/f;LG3/b;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iput-object p1, p0, LG3/c;->c:LF3/B;

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    sget-object p2, LF3/y;->a:LF3/y;

    .line 40
    .line 41
    iput-object p2, p0, LG3/c;->d:LF3/f;

    .line 42
    .line 43
    iput-object p1, p0, LG3/c;->c:LF3/B;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a(LF3/C;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LG3/c;->b:LF3/f;

    .line 5
    .line 6
    invoke-interface {v0, p1}, LF3/f;->a(LF3/C;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LG3/c;->d:LF3/f;

    .line 10
    .line 11
    invoke-interface {p0, p1}, LF3/f;->a(LF3/C;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final b(LF3/n;)J
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, LG3/c;->a:LG3/a;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    :try_start_0
    iget-object v4, v0, LF3/n;->h:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    iget-wide v5, v0, LF3/n;->f:J

    .line 11
    .line 12
    iget-object v7, v0, LF3/n;->a:Landroid/net/Uri;

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    :try_start_1
    invoke-virtual {v7}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    :goto_0
    invoke-virtual {v0}, LF3/n;->a()LF3/n$a;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    iput-object v4, v8, LF3/n$a;->h:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v8}, LF3/n$a;->a()LF3/n;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    iput-object v8, v1, LG3/c;->j:LF3/n;

    .line 32
    .line 33
    iget-object v9, v8, LF3/n;->a:Landroid/net/Uri;

    .line 34
    .line 35
    invoke-interface {v2, v4}, LG3/a;->getContentMetadata(Ljava/lang/String;)LG3/m;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    iget-object v10, v10, LG3/m;->b:Ljava/util/Map;

    .line 40
    .line 41
    const-string v11, "exo_redir"

    .line 42
    .line 43
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v10

    .line 47
    check-cast v10, [B

    .line 48
    .line 49
    const/4 v11, 0x0

    .line 50
    if-eqz v10, :cond_1

    .line 51
    .line 52
    new-instance v12, Ljava/lang/String;

    .line 53
    .line 54
    sget-object v13, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 55
    .line 56
    invoke-direct {v12, v10, v13}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move-object v12, v11

    .line 61
    :goto_1
    if-nez v12, :cond_2

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-static {v12}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object v11

    .line 68
    :goto_2
    if-eqz v11, :cond_3

    .line 69
    .line 70
    move-object v9, v11

    .line 71
    :cond_3
    iput-object v9, v1, LG3/c;->i:Landroid/net/Uri;

    .line 72
    .line 73
    iput-wide v5, v1, LG3/c;->n:J

    .line 74
    .line 75
    iget-boolean v9, v1, LG3/c;->f:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    const/4 v10, 0x0

    .line 78
    const-wide/16 v11, -0x1

    .line 79
    .line 80
    iget-wide v13, v0, LF3/n;->g:J

    .line 81
    .line 82
    if-eqz v9, :cond_4

    .line 83
    .line 84
    :try_start_2
    iget-boolean v0, v1, LG3/c;->q:Z

    .line 85
    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_4
    iget-boolean v0, v1, LG3/c;->g:Z

    .line 90
    .line 91
    if-eqz v0, :cond_5

    .line 92
    .line 93
    cmp-long v0, v13, v11

    .line 94
    .line 95
    if-nez v0, :cond_5

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_5
    iget-boolean v0, v1, LG3/c;->h:Z

    .line 99
    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-virtual {v7}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-string v7, ".m3u8"

    .line 107
    .line 108
    invoke-virtual {v0, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    :goto_3
    move v0, v3

    .line 115
    goto :goto_4

    .line 116
    :cond_6
    move v0, v10

    .line 117
    :goto_4
    iput-boolean v0, v1, LG3/c;->r:Z

    .line 118
    .line 119
    const-wide/16 v15, 0x0

    .line 120
    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    iput-wide v11, v1, LG3/c;->o:J

    .line 124
    .line 125
    move-wide/from16 v17, v11

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    goto :goto_7

    .line 130
    :cond_7
    invoke-interface {v2, v4}, LG3/a;->getContentMetadata(Ljava/lang/String;)LG3/m;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    move-wide/from16 v17, v11

    .line 135
    .line 136
    invoke-static {v0}, LG3/k;->a(LG3/k;)J

    .line 137
    .line 138
    .line 139
    move-result-wide v11

    .line 140
    iput-wide v11, v1, LG3/c;->o:J

    .line 141
    .line 142
    cmp-long v0, v11, v17

    .line 143
    .line 144
    if-eqz v0, :cond_9

    .line 145
    .line 146
    sub-long/2addr v11, v5

    .line 147
    iput-wide v11, v1, LG3/c;->o:J

    .line 148
    .line 149
    cmp-long v0, v11, v15

    .line 150
    .line 151
    if-ltz v0, :cond_8

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_8
    new-instance v0, LF3/k;

    .line 155
    .line 156
    const/16 v2, 0x7d8

    .line 157
    .line 158
    invoke-direct {v0, v2}, LF3/k;-><init>(I)V

    .line 159
    .line 160
    .line 161
    throw v0

    .line 162
    :cond_9
    :goto_5
    cmp-long v0, v13, v17

    .line 163
    .line 164
    if-eqz v0, :cond_b

    .line 165
    .line 166
    iget-wide v4, v1, LG3/c;->o:J

    .line 167
    .line 168
    cmp-long v2, v4, v17

    .line 169
    .line 170
    if-nez v2, :cond_a

    .line 171
    .line 172
    move-wide v4, v13

    .line 173
    goto :goto_6

    .line 174
    :cond_a
    invoke-static {v4, v5, v13, v14}, Ljava/lang/Math;->min(JJ)J

    .line 175
    .line 176
    .line 177
    move-result-wide v4

    .line 178
    :goto_6
    iput-wide v4, v1, LG3/c;->o:J

    .line 179
    .line 180
    :cond_b
    iget-wide v4, v1, LG3/c;->o:J

    .line 181
    .line 182
    cmp-long v2, v4, v15

    .line 183
    .line 184
    if-gtz v2, :cond_c

    .line 185
    .line 186
    cmp-long v2, v4, v17

    .line 187
    .line 188
    if-nez v2, :cond_d

    .line 189
    .line 190
    :cond_c
    invoke-virtual {v1, v8, v10}, LG3/c;->d(LF3/n;Z)V

    .line 191
    .line 192
    .line 193
    :cond_d
    if-eqz v0, :cond_e

    .line 194
    .line 195
    return-wide v13

    .line 196
    :cond_e
    iget-wide v0, v1, LG3/c;->o:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 197
    .line 198
    return-wide v0

    .line 199
    :goto_7
    iget-object v2, v1, LG3/c;->l:LF3/f;

    .line 200
    .line 201
    iget-object v4, v1, LG3/c;->b:LF3/f;

    .line 202
    .line 203
    if-eq v2, v4, :cond_f

    .line 204
    .line 205
    instance-of v2, v0, LG3/a$a;

    .line 206
    .line 207
    if-eqz v2, :cond_10

    .line 208
    .line 209
    :cond_f
    iput-boolean v3, v1, LG3/c;->q:Z

    .line 210
    .line 211
    :cond_10
    throw v0
.end method

.method public final c()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/c;->a:LG3/a;

    .line 2
    .line 3
    iget-object v1, p0, LG3/c;->l:LF3/f;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    :try_start_0
    invoke-interface {v1}, LF3/f;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    iput-object v2, p0, LG3/c;->k:LF3/n;

    .line 13
    .line 14
    iput-object v2, p0, LG3/c;->l:LF3/f;

    .line 15
    .line 16
    iget-object v1, p0, LG3/c;->p:LG3/h;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v0, v1}, LG3/a;->c(LG3/h;)V

    .line 21
    .line 22
    .line 23
    iput-object v2, p0, LG3/c;->p:LG3/h;

    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    iput-object v2, p0, LG3/c;->k:LF3/n;

    .line 28
    .line 29
    iput-object v2, p0, LG3/c;->l:LF3/f;

    .line 30
    .line 31
    iget-object v3, p0, LG3/c;->p:LG3/h;

    .line 32
    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    invoke-interface {v0, v3}, LG3/a;->c(LG3/h;)V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, LG3/c;->p:LG3/h;

    .line 39
    .line 40
    :cond_2
    throw v1
.end method

.method public final close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LG3/c;->j:LF3/n;

    .line 3
    .line 4
    iput-object v0, p0, LG3/c;->i:Landroid/net/Uri;

    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, LG3/c;->n:J

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p0}, LG3/c;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    iget-object v1, p0, LG3/c;->l:LF3/f;

    .line 16
    .line 17
    iget-object v2, p0, LG3/c;->b:LF3/f;

    .line 18
    .line 19
    if-eq v1, v2, :cond_0

    .line 20
    .line 21
    instance-of v1, v0, LG3/a$a;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    :cond_0
    const/4 v1, 0x1

    .line 26
    iput-boolean v1, p0, LG3/c;->q:Z

    .line 27
    .line 28
    :cond_1
    throw v0
.end method

.method public final d(LF3/n;Z)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v5, v1, LF3/n;->h:Ljava/lang/String;

    .line 6
    .line 7
    sget v2, LC3/d0;->a:I

    .line 8
    .line 9
    iget-boolean v2, v0, LG3/c;->r:Z

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-boolean v2, v0, LG3/c;->e:Z

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    :try_start_0
    iget-object v2, v0, LG3/c;->a:LG3/a;

    .line 20
    .line 21
    iget-wide v3, v0, LG3/c;->n:J

    .line 22
    .line 23
    iget-wide v6, v0, LG3/c;->o:J

    .line 24
    .line 25
    invoke-interface/range {v2 .. v7}, LG3/a;->d(JLjava/lang/String;J)LG3/s;

    .line 26
    .line 27
    .line 28
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 35
    .line 36
    .line 37
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_1
    iget-wide v3, v0, LG3/c;->n:J

    .line 44
    .line 45
    iget-wide v6, v0, LG3/c;->o:J

    .line 46
    .line 47
    iget-object v2, v0, LG3/c;->a:LG3/a;

    .line 48
    .line 49
    invoke-interface/range {v2 .. v7}, LG3/a;->a(JLjava/lang/String;J)LG3/s;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :goto_0
    iget-object v3, v0, LG3/c;->c:LF3/B;

    .line 54
    .line 55
    iget-object v4, v0, LG3/c;->b:LF3/f;

    .line 56
    .line 57
    iget-object v6, v0, LG3/c;->a:LG3/a;

    .line 58
    .line 59
    iget-object v7, v0, LG3/c;->d:LF3/f;

    .line 60
    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    invoke-virtual {v1}, LF3/n;->a()LF3/n$a;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    iget-wide v12, v0, LG3/c;->n:J

    .line 68
    .line 69
    iput-wide v12, v11, LF3/n$a;->f:J

    .line 70
    .line 71
    iget-wide v12, v0, LG3/c;->o:J

    .line 72
    .line 73
    iput-wide v12, v11, LF3/n$a;->g:J

    .line 74
    .line 75
    invoke-virtual {v11}, LF3/n$a;->a()LF3/n;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    move-object v10, v3

    .line 80
    move-object/from16 v18, v4

    .line 81
    .line 82
    move-object v3, v7

    .line 83
    const-wide/16 v16, -0x1

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_2
    iget-boolean v11, v2, LG3/h;->d:Z

    .line 87
    .line 88
    iget-wide v12, v2, LG3/h;->c:J

    .line 89
    .line 90
    if-eqz v11, :cond_4

    .line 91
    .line 92
    iget-object v11, v2, LG3/h;->e:Ljava/io/File;

    .line 93
    .line 94
    invoke-static {v11}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    iget-wide v14, v0, LG3/c;->n:J

    .line 99
    .line 100
    const-wide/16 v16, -0x1

    .line 101
    .line 102
    iget-wide v8, v2, LG3/h;->b:J

    .line 103
    .line 104
    sub-long/2addr v14, v8

    .line 105
    sub-long/2addr v12, v14

    .line 106
    move-object v10, v3

    .line 107
    move-object/from16 v18, v4

    .line 108
    .line 109
    iget-wide v3, v0, LG3/c;->o:J

    .line 110
    .line 111
    cmp-long v19, v3, v16

    .line 112
    .line 113
    if-eqz v19, :cond_3

    .line 114
    .line 115
    invoke-static {v12, v13, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 116
    .line 117
    .line 118
    move-result-wide v12

    .line 119
    :cond_3
    invoke-virtual {v1}, LF3/n;->a()LF3/n$a;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    iput-object v11, v3, LF3/n$a;->a:Landroid/net/Uri;

    .line 124
    .line 125
    iput-wide v8, v3, LF3/n$a;->b:J

    .line 126
    .line 127
    iput-wide v14, v3, LF3/n$a;->f:J

    .line 128
    .line 129
    iput-wide v12, v3, LF3/n$a;->g:J

    .line 130
    .line 131
    invoke-virtual {v3}, LF3/n$a;->a()LF3/n;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    move-object/from16 v3, v18

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_4
    move-object v10, v3

    .line 139
    move-object/from16 v18, v4

    .line 140
    .line 141
    const-wide/16 v16, -0x1

    .line 142
    .line 143
    cmp-long v3, v12, v16

    .line 144
    .line 145
    if-nez v3, :cond_5

    .line 146
    .line 147
    iget-wide v12, v0, LG3/c;->o:J

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_5
    iget-wide v3, v0, LG3/c;->o:J

    .line 151
    .line 152
    cmp-long v8, v3, v16

    .line 153
    .line 154
    if-eqz v8, :cond_6

    .line 155
    .line 156
    invoke-static {v12, v13, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 157
    .line 158
    .line 159
    move-result-wide v12

    .line 160
    :cond_6
    :goto_1
    invoke-virtual {v1}, LF3/n;->a()LF3/n$a;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    iget-wide v8, v0, LG3/c;->n:J

    .line 165
    .line 166
    iput-wide v8, v3, LF3/n$a;->f:J

    .line 167
    .line 168
    iput-wide v12, v3, LF3/n$a;->g:J

    .line 169
    .line 170
    invoke-virtual {v3}, LF3/n$a;->a()LF3/n;

    .line 171
    .line 172
    .line 173
    move-result-object v11

    .line 174
    if-eqz v10, :cond_7

    .line 175
    .line 176
    move-object v3, v10

    .line 177
    goto :goto_2

    .line 178
    :cond_7
    invoke-interface {v6, v2}, LG3/a;->c(LG3/h;)V

    .line 179
    .line 180
    .line 181
    move-object v3, v7

    .line 182
    const/4 v2, 0x0

    .line 183
    :goto_2
    iget-boolean v4, v0, LG3/c;->r:Z

    .line 184
    .line 185
    if-nez v4, :cond_8

    .line 186
    .line 187
    if-ne v3, v7, :cond_8

    .line 188
    .line 189
    iget-wide v8, v0, LG3/c;->n:J

    .line 190
    .line 191
    const-wide/32 v12, 0x19000

    .line 192
    .line 193
    .line 194
    add-long/2addr v8, v12

    .line 195
    goto :goto_3

    .line 196
    :cond_8
    const-wide v8, 0x7fffffffffffffffL

    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    :goto_3
    iput-wide v8, v0, LG3/c;->s:J

    .line 202
    .line 203
    const/4 v4, 0x0

    .line 204
    const/4 v8, 0x1

    .line 205
    if-eqz p2, :cond_c

    .line 206
    .line 207
    iget-object v9, v0, LG3/c;->l:LF3/f;

    .line 208
    .line 209
    if-ne v9, v7, :cond_9

    .line 210
    .line 211
    move v9, v8

    .line 212
    goto :goto_4

    .line 213
    :cond_9
    move v9, v4

    .line 214
    :goto_4
    invoke-static {v9}, LF3/m;->y(Z)V

    .line 215
    .line 216
    .line 217
    if-ne v3, v7, :cond_a

    .line 218
    .line 219
    return-void

    .line 220
    :cond_a
    :try_start_1
    invoke-virtual {v0}, LG3/c;->c()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 221
    .line 222
    .line 223
    goto :goto_5

    .line 224
    :catchall_0
    move-exception v0

    .line 225
    iget-boolean v1, v2, LG3/h;->d:Z

    .line 226
    .line 227
    if-nez v1, :cond_b

    .line 228
    .line 229
    invoke-interface {v6, v2}, LG3/a;->c(LG3/h;)V

    .line 230
    .line 231
    .line 232
    :cond_b
    throw v0

    .line 233
    :cond_c
    :goto_5
    if-eqz v2, :cond_d

    .line 234
    .line 235
    iget-boolean v7, v2, LG3/h;->d:Z

    .line 236
    .line 237
    if-nez v7, :cond_d

    .line 238
    .line 239
    iput-object v2, v0, LG3/c;->p:LG3/h;

    .line 240
    .line 241
    :cond_d
    iput-object v3, v0, LG3/c;->l:LF3/f;

    .line 242
    .line 243
    iput-object v11, v0, LG3/c;->k:LF3/n;

    .line 244
    .line 245
    const-wide/16 v12, 0x0

    .line 246
    .line 247
    iput-wide v12, v0, LG3/c;->m:J

    .line 248
    .line 249
    invoke-interface {v3, v11}, LF3/f;->b(LF3/n;)J

    .line 250
    .line 251
    .line 252
    move-result-wide v12

    .line 253
    new-instance v2, LG3/l;

    .line 254
    .line 255
    invoke-direct {v2}, LG3/l;-><init>()V

    .line 256
    .line 257
    .line 258
    iget-wide v14, v11, LF3/n;->g:J

    .line 259
    .line 260
    cmp-long v7, v14, v16

    .line 261
    .line 262
    if-nez v7, :cond_e

    .line 263
    .line 264
    cmp-long v7, v12, v16

    .line 265
    .line 266
    if-eqz v7, :cond_e

    .line 267
    .line 268
    iput-wide v12, v0, LG3/c;->o:J

    .line 269
    .line 270
    iget-wide v14, v0, LG3/c;->n:J

    .line 271
    .line 272
    add-long/2addr v14, v12

    .line 273
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 274
    .line 275
    .line 276
    move-result-object v7

    .line 277
    const-string v9, "exo_len"

    .line 278
    .line 279
    invoke-virtual {v2, v7, v9}, LG3/l;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    iget-object v7, v0, LG3/c;->l:LF3/f;

    .line 283
    .line 284
    move-object/from16 v9, v18

    .line 285
    .line 286
    if-ne v7, v9, :cond_f

    .line 287
    .line 288
    move v4, v8

    .line 289
    :cond_f
    if-nez v4, :cond_12

    .line 290
    .line 291
    invoke-interface {v3}, LF3/f;->getUri()Landroid/net/Uri;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    iput-object v3, v0, LG3/c;->i:Landroid/net/Uri;

    .line 296
    .line 297
    iget-object v1, v1, LF3/n;->a:Landroid/net/Uri;

    .line 298
    .line 299
    invoke-virtual {v1, v3}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    if-nez v1, :cond_10

    .line 304
    .line 305
    iget-object v8, v0, LG3/c;->i:Landroid/net/Uri;

    .line 306
    .line 307
    goto :goto_6

    .line 308
    :cond_10
    const/4 v8, 0x0

    .line 309
    :goto_6
    const-string v1, "exo_redir"

    .line 310
    .line 311
    if-nez v8, :cond_11

    .line 312
    .line 313
    iget-object v3, v2, LG3/l;->b:Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    iget-object v3, v2, LG3/l;->a:Ljava/util/HashMap;

    .line 319
    .line 320
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    goto :goto_7

    .line 324
    :cond_11
    invoke-virtual {v8}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    invoke-virtual {v2, v3, v1}, LG3/l;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    :cond_12
    :goto_7
    iget-object v0, v0, LG3/c;->l:LF3/f;

    .line 332
    .line 333
    if-ne v0, v10, :cond_13

    .line 334
    .line 335
    invoke-interface {v6, v5, v2}, LG3/a;->b(Ljava/lang/String;LG3/l;)V

    .line 336
    .line 337
    .line 338
    :cond_13
    return-void
.end method

.method public final getResponseHeaders()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/c;->l:LF3/f;

    .line 2
    .line 3
    iget-object v1, p0, LG3/c;->b:LF3/f;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, LG3/c;->d:LF3/f;

    .line 13
    .line 14
    invoke-interface {p0}, LF3/f;->getResponseHeaders()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 20
    .line 21
    return-object p0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, LG3/c;->i:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final read([BII)I
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p3

    .line 4
    .line 5
    iget-object v2, v1, LG3/c;->b:LF3/f;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v3

    .line 11
    :cond_0
    iget-wide v4, v1, LG3/c;->o:J

    .line 12
    .line 13
    const-wide/16 v6, 0x0

    .line 14
    .line 15
    cmp-long v4, v4, v6

    .line 16
    .line 17
    const/4 v5, -0x1

    .line 18
    if-nez v4, :cond_1

    .line 19
    .line 20
    return v5

    .line 21
    :cond_1
    iget-object v4, v1, LG3/c;->j:LF3/n;

    .line 22
    .line 23
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v8, v1, LG3/c;->k:LF3/n;

    .line 27
    .line 28
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const/4 v9, 0x1

    .line 32
    :try_start_0
    iget-wide v10, v1, LG3/c;->n:J

    .line 33
    .line 34
    iget-wide v12, v1, LG3/c;->s:J

    .line 35
    .line 36
    cmp-long v10, v10, v12

    .line 37
    .line 38
    if-ltz v10, :cond_2

    .line 39
    .line 40
    invoke-virtual {v1, v4, v9}, LG3/c;->d(LF3/n;Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    goto/16 :goto_5

    .line 46
    .line 47
    :cond_2
    :goto_0
    iget-object v10, v1, LG3/c;->l:LF3/f;

    .line 48
    .line 49
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-object/from16 v11, p1

    .line 53
    .line 54
    move/from16 v12, p2

    .line 55
    .line 56
    invoke-interface {v10, v11, v12, v0}, Lz3/m;->read([BII)I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    const-wide/16 v13, -0x1

    .line 61
    .line 62
    if-eq v10, v5, :cond_4

    .line 63
    .line 64
    iget-wide v3, v1, LG3/c;->n:J

    .line 65
    .line 66
    int-to-long v5, v10

    .line 67
    add-long/2addr v3, v5

    .line 68
    iput-wide v3, v1, LG3/c;->n:J

    .line 69
    .line 70
    iget-wide v3, v1, LG3/c;->m:J

    .line 71
    .line 72
    add-long/2addr v3, v5

    .line 73
    iput-wide v3, v1, LG3/c;->m:J

    .line 74
    .line 75
    iget-wide v3, v1, LG3/c;->o:J

    .line 76
    .line 77
    cmp-long v0, v3, v13

    .line 78
    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    sub-long/2addr v3, v5

    .line 82
    iput-wide v3, v1, LG3/c;->o:J

    .line 83
    .line 84
    return v10

    .line 85
    :cond_3
    move/from16 v17, v10

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_4
    iget-object v5, v1, LG3/c;->l:LF3/f;

    .line 89
    .line 90
    if-ne v5, v2, :cond_5

    .line 91
    .line 92
    move v15, v9

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    move v15, v3

    .line 95
    :goto_1
    if-nez v15, :cond_8

    .line 96
    .line 97
    move-wide v15, v13

    .line 98
    iget-wide v13, v8, LF3/n;->g:J

    .line 99
    .line 100
    cmp-long v8, v13, v15

    .line 101
    .line 102
    if-eqz v8, :cond_6

    .line 103
    .line 104
    move/from16 v17, v10

    .line 105
    .line 106
    iget-wide v9, v1, LG3/c;->m:J

    .line 107
    .line 108
    cmp-long v9, v9, v13

    .line 109
    .line 110
    if-gez v9, :cond_9

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_6
    move/from16 v17, v10

    .line 114
    .line 115
    :goto_2
    iget-object v0, v4, LF3/n;->h:Ljava/lang/String;

    .line 116
    .line 117
    sget v4, LC3/d0;->a:I

    .line 118
    .line 119
    iput-wide v6, v1, LG3/c;->o:J

    .line 120
    .line 121
    iget-object v4, v1, LG3/c;->c:LF3/B;

    .line 122
    .line 123
    if-ne v5, v4, :cond_7

    .line 124
    .line 125
    const/4 v3, 0x1

    .line 126
    :cond_7
    if-eqz v3, :cond_a

    .line 127
    .line 128
    new-instance v3, LG3/l;

    .line 129
    .line 130
    invoke-direct {v3}, LG3/l;-><init>()V

    .line 131
    .line 132
    .line 133
    iget-wide v4, v1, LG3/c;->n:J

    .line 134
    .line 135
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    const-string v5, "exo_len"

    .line 140
    .line 141
    invoke-virtual {v3, v4, v5}, LG3/l;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget-object v4, v1, LG3/c;->a:LG3/a;

    .line 145
    .line 146
    invoke-interface {v4, v0, v3}, LG3/a;->b(Ljava/lang/String;LG3/l;)V

    .line 147
    .line 148
    .line 149
    return v17

    .line 150
    :cond_8
    move/from16 v17, v10

    .line 151
    .line 152
    move-wide v15, v13

    .line 153
    :cond_9
    iget-wide v9, v1, LG3/c;->o:J

    .line 154
    .line 155
    cmp-long v5, v9, v6

    .line 156
    .line 157
    if-gtz v5, :cond_b

    .line 158
    .line 159
    cmp-long v5, v9, v15

    .line 160
    .line 161
    if-nez v5, :cond_a

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_a
    :goto_3
    return v17

    .line 165
    :cond_b
    :goto_4
    invoke-virtual {v1}, LG3/c;->c()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1, v4, v3}, LG3/c;->d(LF3/n;Z)V

    .line 169
    .line 170
    .line 171
    invoke-virtual/range {p0 .. p3}, LG3/c;->read([BII)I

    .line 172
    .line 173
    .line 174
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    return v0

    .line 176
    :goto_5
    iget-object v3, v1, LG3/c;->l:LF3/f;

    .line 177
    .line 178
    if-eq v3, v2, :cond_c

    .line 179
    .line 180
    instance-of v2, v0, LG3/a$a;

    .line 181
    .line 182
    if-eqz v2, :cond_d

    .line 183
    .line 184
    :cond_c
    const/4 v8, 0x1

    .line 185
    iput-boolean v8, v1, LG3/c;->q:Z

    .line 186
    .line 187
    :cond_d
    throw v0
.end method
