.class public final Lׅ/fc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokio/Source;


# instance fields
.field public A:Z

.field public final B:J

.field public final synthetic H:Lׅ/hc0;

.field public K:Z

.field public final X:Lokio/Buffer;

.field public final x:Lokio/Buffer;

.field public y:Lokhttp3/Headers;


# direct methods
.method public constructor <init>(Lׅ/hc0;JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/fc0;->H:Lׅ/hc0;

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/fc0;->B:J

    .line 7
    .line 8
    iput-boolean p4, p0, Lׅ/fc0;->A:Z

    .line 9
    .line 10
    new-instance p1, Lokio/Buffer;

    .line 11
    .line 12
    invoke-direct {p1}, Lokio/Buffer;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/fc0;->X:Lokio/Buffer;

    .line 16
    .line 17
    new-instance p1, Lokio/Buffer;

    .line 18
    .line 19
    invoke-direct {p1}, Lokio/Buffer;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/fc0;->x:Lokio/Buffer;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/fc0;->H:Lׅ/hc0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lׅ/fc0;->K:Z

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/fc0;->x:Lokio/Buffer;

    .line 8
    .line 9
    invoke-virtual {v1}, Lokio/Buffer;->size()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iget-object v3, p0, Lׅ/fc0;->x:Lokio/Buffer;

    .line 14
    .line 15
    invoke-virtual {v3}, Lokio/Buffer;->clear()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit v0

    .line 22
    const-wide/16 v3, 0x0

    .line 23
    .line 24
    cmp-long v0, v1, v3

    .line 25
    .line 26
    if-lez v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lׅ/fc0;->H:Lׅ/hc0;

    .line 29
    .line 30
    sget-object v3, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 31
    .line 32
    iget-object v0, v0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lׅ/ac0;->Х(J)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v0, p0, Lׅ/fc0;->H:Lׅ/hc0;

    .line 38
    .line 39
    invoke-virtual {v0}, Lׅ/hc0;->В()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    monitor-exit v0

    .line 45
    throw v1
.end method

.method public final read(Lokio/Buffer;J)J
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-wide/from16 v2, p2

    .line 6
    .line 7
    const-string v4, "sink"

    .line 8
    .line 9
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v4, 0x0

    .line 13
    .line 14
    cmp-long v6, v2, v4

    .line 15
    .line 16
    if-ltz v6, :cond_e

    .line 17
    .line 18
    :goto_0
    iget-object v6, v1, Lׅ/fc0;->H:Lׅ/hc0;

    .line 19
    .line 20
    monitor-enter v6

    .line 21
    :try_start_0
    iget-object v7, v6, Lׅ/hc0;->A:Lׅ/ac0;

    .line 22
    .line 23
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v7, v6, Lׅ/hc0;->P:Lׅ/ec0;

    .line 27
    .line 28
    iget-boolean v8, v7, Lׅ/ec0;->X:Z

    .line 29
    .line 30
    const/4 v9, 0x1

    .line 31
    const/4 v10, 0x0

    .line 32
    if-nez v8, :cond_1

    .line 33
    .line 34
    iget-boolean v7, v7, Lׅ/ec0;->B:Z

    .line 35
    .line 36
    if-eqz v7, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const/4 v7, 0x0

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    :goto_1
    const/4 v7, 0x1

    .line 42
    :goto_2
    if-eqz v7, :cond_2

    .line 43
    .line 44
    iget-object v8, v6, Lׅ/hc0;->р:Lׅ/gc0;

    .line 45
    .line 46
    invoke-virtual {v8}, Lokio/AsyncTimeout;->enter()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto/16 :goto_8

    .line 52
    .line 53
    :cond_2
    :goto_3
    :try_start_1
    invoke-virtual {v6}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    if-eqz v8, :cond_3

    .line 58
    .line 59
    iget-boolean v8, v1, Lׅ/fc0;->A:Z

    .line 60
    .line 61
    if-nez v8, :cond_3

    .line 62
    .line 63
    iget-object v8, v6, Lׅ/hc0;->O:Ljava/io/IOException;

    .line 64
    .line 65
    if-nez v8, :cond_4

    .line 66
    .line 67
    new-instance v8, Lׅ/ux1;

    .line 68
    .line 69
    invoke-virtual {v6}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 70
    .line 71
    .line 72
    move-result-object v11

    .line 73
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-direct {v8, v11}, Lׅ/ux1;-><init>(Lׅ/i00;)V

    .line 77
    .line 78
    .line 79
    goto :goto_4

    .line 80
    :catchall_1
    move-exception v0

    .line 81
    goto/16 :goto_7

    .line 82
    .line 83
    :cond_3
    const/4 v8, 0x0

    .line 84
    :cond_4
    :goto_4
    iget-boolean v11, v1, Lׅ/fc0;->K:Z

    .line 85
    .line 86
    if-nez v11, :cond_c

    .line 87
    .line 88
    iget-object v11, v1, Lׅ/fc0;->x:Lokio/Buffer;

    .line 89
    .line 90
    invoke-virtual {v11}, Lokio/Buffer;->size()J

    .line 91
    .line 92
    .line 93
    move-result-wide v11

    .line 94
    const-wide/16 v13, -0x1

    .line 95
    .line 96
    cmp-long v15, v11, v4

    .line 97
    .line 98
    if-lez v15, :cond_6

    .line 99
    .line 100
    iget-object v9, v1, Lׅ/fc0;->x:Lokio/Buffer;

    .line 101
    .line 102
    invoke-virtual {v9}, Lokio/Buffer;->size()J

    .line 103
    .line 104
    .line 105
    move-result-wide v11

    .line 106
    invoke-static {v2, v3, v11, v12}, Ljava/lang/Math;->min(JJ)J

    .line 107
    .line 108
    .line 109
    move-result-wide v11

    .line 110
    invoke-virtual {v9, v0, v11, v12}, Lokio/Buffer;->read(Lokio/Buffer;J)J

    .line 111
    .line 112
    .line 113
    move-result-wide v16

    .line 114
    iget-object v15, v6, Lׅ/hc0;->X:Lׅ/x32;

    .line 115
    .line 116
    const-wide/16 v18, 0x0

    .line 117
    .line 118
    const/16 v20, 0x2

    .line 119
    .line 120
    invoke-static/range {v15 .. v20}, Lׅ/x32;->А(Lׅ/x32;JJI)V

    .line 121
    .line 122
    .line 123
    iget-object v9, v6, Lׅ/hc0;->X:Lׅ/x32;

    .line 124
    .line 125
    invoke-virtual {v9}, Lׅ/x32;->B()J

    .line 126
    .line 127
    .line 128
    move-result-wide v11

    .line 129
    if-nez v8, :cond_5

    .line 130
    .line 131
    iget-object v9, v6, Lׅ/hc0;->A:Lׅ/ac0;

    .line 132
    .line 133
    iget-object v9, v9, Lׅ/ac0;->c:Lׅ/do1;

    .line 134
    .line 135
    invoke-virtual {v9}, Lׅ/do1;->В()I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    div-int/lit8 v9, v9, 0x2

    .line 140
    .line 141
    int-to-long v4, v9

    .line 142
    cmp-long v9, v11, v4

    .line 143
    .line 144
    if-ltz v9, :cond_5

    .line 145
    .line 146
    iget-object v4, v6, Lׅ/hc0;->A:Lׅ/ac0;

    .line 147
    .line 148
    iget v5, v6, Lׅ/hc0;->B:I

    .line 149
    .line 150
    invoke-virtual {v4, v5, v11, v12}, Lׅ/ac0;->y(IJ)V

    .line 151
    .line 152
    .line 153
    iget-object v4, v6, Lׅ/hc0;->X:Lׅ/x32;

    .line 154
    .line 155
    const-wide/16 v19, 0x0

    .line 156
    .line 157
    const/16 v23, 0x1

    .line 158
    .line 159
    move-object/from16 v18, v4

    .line 160
    .line 161
    move-wide/from16 v21, v11

    .line 162
    .line 163
    invoke-static/range {v18 .. v23}, Lׅ/x32;->А(Lׅ/x32;JJI)V

    .line 164
    .line 165
    .line 166
    :cond_5
    :goto_5
    const/4 v9, 0x0

    .line 167
    goto :goto_6

    .line 168
    :cond_6
    iget-boolean v4, v1, Lׅ/fc0;->A:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 169
    .line 170
    if-nez v4, :cond_7

    .line 171
    .line 172
    if-nez v8, :cond_7

    .line 173
    .line 174
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/Object;->wait()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 175
    .line 176
    .line 177
    move-wide/from16 v16, v13

    .line 178
    .line 179
    goto :goto_6

    .line 180
    :catch_0
    :try_start_3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 185
    .line 186
    .line 187
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 188
    .line 189
    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 190
    .line 191
    .line 192
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 193
    :cond_7
    move-wide/from16 v16, v13

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :goto_6
    if-eqz v7, :cond_8

    .line 197
    .line 198
    :try_start_4
    iget-object v4, v6, Lׅ/hc0;->р:Lׅ/gc0;

    .line 199
    .line 200
    invoke-virtual {v4}, Lׅ/gc0;->А()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 201
    .line 202
    .line 203
    :cond_8
    monitor-exit v6

    .line 204
    iget-object v4, v1, Lׅ/fc0;->H:Lׅ/hc0;

    .line 205
    .line 206
    iget-object v4, v4, Lׅ/hc0;->A:Lׅ/ac0;

    .line 207
    .line 208
    iget-object v4, v4, Lׅ/ac0;->С:Lׅ/j40;

    .line 209
    .line 210
    iget-object v5, v1, Lׅ/fc0;->x:Lokio/Buffer;

    .line 211
    .line 212
    invoke-virtual {v5}, Lokio/Buffer;->size()J

    .line 213
    .line 214
    .line 215
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    if-eqz v9, :cond_9

    .line 219
    .line 220
    const-wide/16 v4, 0x0

    .line 221
    .line 222
    goto/16 :goto_0

    .line 223
    .line 224
    :cond_9
    cmp-long v0, v16, v13

    .line 225
    .line 226
    if-eqz v0, :cond_a

    .line 227
    .line 228
    return-wide v16

    .line 229
    :cond_a
    if-nez v8, :cond_b

    .line 230
    .line 231
    return-wide v13

    .line 232
    :cond_b
    throw v8

    .line 233
    :cond_c
    :try_start_5
    new-instance v0, Ljava/io/IOException;

    .line 234
    .line 235
    const-string v2, "stream closed"

    .line 236
    .line 237
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 241
    :goto_7
    if-eqz v7, :cond_d

    .line 242
    .line 243
    :try_start_6
    iget-object v2, v6, Lׅ/hc0;->р:Lׅ/gc0;

    .line 244
    .line 245
    invoke-virtual {v2}, Lׅ/gc0;->А()V

    .line 246
    .line 247
    .line 248
    :cond_d
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 249
    :goto_8
    monitor-exit v6

    .line 250
    throw v0

    .line 251
    :cond_e
    const-string v0, "byteCount < 0: "

    .line 252
    .line 253
    invoke-static {v0, v2, v3}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 258
    .line 259
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    throw v2
.end method

.method public final timeout()Lokio/Timeout;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fc0;->H:Lׅ/hc0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/hc0;->р:Lׅ/gc0;

    .line 4
    .line 5
    return-object v0
.end method
