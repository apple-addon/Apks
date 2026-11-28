.class public Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;
.super Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;
.source "_"


# static fields
.field public static final o:Lׅ/ka1;

.field public static volatile о:Z


# instance fields
.field public final H:Z

.field public final K:Z

.field public final O:Lׅ/X;

.field public final P:Lׅ/gk1;

.field public final p:I

.field public final x:Landroid/content/Context;

.field public final y:Z

.field public final О:Lׅ/ab2;

.field public final Р:Z

.field public final р:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/ka1;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lׅ/ka1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->o:Lׅ/ka1;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z[Ljava/lang/String;ZZZLׅ/gk1;II)V
    .locals 1

    .line 1
    and-int/lit8 v0, p9, 0x40

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance p7, Lׅ/gk1;

    .line 6
    .line 7
    invoke-direct {p7}, Lׅ/gk1;-><init>()V

    .line 8
    .line 9
    .line 10
    :cond_0
    and-int/lit16 p9, p9, 0x80

    .line 11
    .line 12
    if-eqz p9, :cond_1

    .line 13
    .line 14
    sget p8, Lׅ/r40;->В:I

    .line 15
    .line 16
    :cond_1
    invoke-direct {p0, p4, p5, p6, p3}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;-><init>(ZZZ[Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->x:Landroid/content/Context;

    .line 20
    .line 21
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->y:Z

    .line 22
    .line 23
    iput-boolean p4, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->K:Z

    .line 24
    .line 25
    iput-boolean p5, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->H:Z

    .line 26
    .line 27
    iput-boolean p6, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->Р:Z

    .line 28
    .line 29
    iput-object p7, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 30
    .line 31
    iput p8, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->р:I

    .line 32
    .line 33
    const/16 p1, 0x3e8

    .line 34
    .line 35
    iput p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->p:I

    .line 36
    .line 37
    new-instance p1, Lׅ/ab2;

    .line 38
    .line 39
    invoke-direct {p1}, Lׅ/ab2;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 43
    .line 44
    new-instance p1, Lׅ/X;

    .line 45
    .line 46
    const/4 p2, 0x3

    .line 47
    invoke-direct {p1, p2, p0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->O:Lׅ/X;

    .line 51
    .line 52
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 6
    .line 7
    sget-object v1, Lׅ/kl1;->B:Lׅ/kl1;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lׅ/ab2;->B(Lׅ/kl1;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/gk1;->close()V

    .line 15
    .line 16
    .line 17
    invoke-super {p0}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->close()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final А(Lׅ/ll1;)Lׅ/tl1;
    .locals 15

    .line 1
    move-object/from16 v4, p1

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x3e8

    .line 8
    .line 9
    div-long v11, v0, v2

    .line 10
    .line 11
    new-instance v13, Ljava/util/ArrayList;

    .line 12
    .line 13
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->р:I

    .line 14
    .line 15
    invoke-direct {v13, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 19
    .line 20
    sget-object v1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->o:Lׅ/ka1;

    .line 21
    .line 22
    iget-object v2, v1, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter v2

    .line 25
    :try_start_0
    sget-boolean v3, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->о:Z

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    sget-object v1, Lׅ/kl1;->A:Lׅ/kl1;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lׅ/ab2;->B(Lׅ/kl1;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_0
    iget-object v1, v1, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Ljava/util/HashSet;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    :goto_0
    monitor-exit v2

    .line 46
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 47
    .line 48
    invoke-virtual {v0, v4}, Lׅ/ab2;->В(Lׅ/ll1;)V

    .line 49
    .line 50
    .line 51
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->о:Z

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 56
    .line 57
    sget-object v1, Lׅ/kl1;->A:Lׅ/kl1;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lׅ/ab2;->B(Lׅ/kl1;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    :try_start_1
    invoke-virtual {v4}, Lׅ/ll1;->А()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    const/4 v14, 0x0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->р:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    :goto_1
    if-ge v3, v0, :cond_3

    .line 73
    .line 74
    :try_start_2
    new-instance v1, Lׅ/am1;

    .line 75
    .line 76
    iget-object v2, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->x:Landroid/content/Context;

    .line 77
    .line 78
    iget-object v5, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->B:[Ljava/lang/String;

    .line 79
    .line 80
    iget-boolean v6, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->K:Z

    .line 81
    .line 82
    iget-boolean v7, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->H:Z

    .line 83
    .line 84
    iget-boolean v8, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->Р:Z

    .line 85
    .line 86
    iget-object v10, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->O:Lׅ/X;

    .line 87
    .line 88
    move-object v9, p0

    .line 89
    invoke-direct/range {v1 .. v12}, Lׅ/am1;-><init>(Landroid/content/Context;ILׅ/ll1;[Ljava/lang/String;ZZZLcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;Lׅ/X;J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 90
    .line 91
    .line 92
    :try_start_3
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 93
    .line 94
    .line 95
    :try_start_4
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 96
    .line 97
    .line 98
    add-int/lit8 v3, v3, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    :try_start_5
    invoke-virtual {v1}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    sget-object v5, Ljava/lang/Thread$State;->NEW:Ljava/lang/Thread$State;

    .line 107
    .line 108
    if-ne v2, v5, :cond_2

    .line 109
    .line 110
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1}, Lׅ/am1;->х()V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :catchall_2
    move-exception v0

    .line 118
    goto/16 :goto_5

    .line 119
    .line 120
    :cond_2
    :goto_2
    const-string v1, "DirAndSAFScanner"

    .line 121
    .line 122
    new-instance v2, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    const-string v5, "Failed to start ScanWorker"

    .line 128
    .line 129
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 140
    .line 141
    .line 142
    sget-object v0, Lׅ/kl1;->y:Lׅ/kl1;

    .line 143
    .line 144
    invoke-virtual {v4, v0}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 145
    .line 146
    .line 147
    goto :goto_3

    .line 148
    :catchall_3
    move-exception v0

    .line 149
    const-string v1, "DirAndSAFScanner"

    .line 150
    .line 151
    new-instance v2, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    const-string v5, "Failed to construct ScanWorker"

    .line 157
    .line 158
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 169
    .line 170
    .line 171
    sget-object v0, Lׅ/kl1;->y:Lׅ/kl1;

    .line 172
    .line 173
    invoke-virtual {v4, v0}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 174
    .line 175
    .line 176
    :cond_3
    :goto_3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_4

    .line 181
    .line 182
    const-string v1, "DirAndSAFScanner"

    .line 183
    .line 184
    const-string v2, "Interrupted while joining SAF workers"

    .line 185
    .line 186
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 187
    .line 188
    .line 189
    sget-object v1, Lׅ/kl1;->x:Lׅ/kl1;

    .line 190
    .line 191
    invoke-virtual {v4, v1}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 192
    .line 193
    .line 194
    :cond_4
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    :cond_5
    if-ge v14, v1, :cond_7

    .line 199
    .line 200
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    add-int/lit8 v14, v14, 0x1

    .line 205
    .line 206
    check-cast v2, Ljava/lang/Thread;

    .line 207
    .line 208
    :goto_4
    invoke-virtual {v2}, Ljava/lang/Thread;->isAlive()Z

    .line 209
    .line 210
    .line 211
    move-result v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 212
    if-eqz v3, :cond_5

    .line 213
    .line 214
    :try_start_6
    invoke-virtual {v2}, Ljava/lang/Thread;->join()V
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 215
    .line 216
    .line 217
    goto :goto_4

    .line 218
    :catch_0
    if-nez v0, :cond_6

    .line 219
    .line 220
    :try_start_7
    const-string v0, "DirAndSAFScanner"

    .line 221
    .line 222
    const-string v3, "Interrupted while joining SAF workers"

    .line 223
    .line 224
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 225
    .line 226
    .line 227
    sget-object v0, Lׅ/kl1;->x:Lׅ/kl1;

    .line 228
    .line 229
    invoke-virtual {v4, v0}, Lׅ/ll1;->В(Lׅ/kl1;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 230
    .line 231
    .line 232
    :cond_6
    const/4 v0, 0x1

    .line 233
    goto :goto_4

    .line 234
    :cond_7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 235
    .line 236
    invoke-virtual {v1, v4}, Lׅ/ab2;->А(Lׅ/ll1;)V

    .line 237
    .line 238
    .line 239
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 240
    .line 241
    invoke-static {v1}, Lׅ/qa0;->А(Lׅ/ab2;)V

    .line 242
    .line 243
    .line 244
    if-eqz v0, :cond_8

    .line 245
    .line 246
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 251
    .line 252
    .line 253
    :cond_8
    invoke-virtual {v4}, Lׅ/ll1;->X()Lׅ/ul1;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    iget-object v0, v0, Lׅ/ul1;->В:Lׅ/tl1;

    .line 258
    .line 259
    return-object v0

    .line 260
    :goto_5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 261
    .line 262
    invoke-virtual {v1, v4}, Lׅ/ab2;->А(Lׅ/ll1;)V

    .line 263
    .line 264
    .line 265
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->О:Lׅ/ab2;

    .line 266
    .line 267
    invoke-static {v1}, Lׅ/qa0;->А(Lׅ/ab2;)V

    .line 268
    .line 269
    .line 270
    throw v0

    .line 271
    :goto_6
    monitor-exit v2

    .line 272
    throw v0
.end method

.method public В(Ljava/lang/String;)V
    .locals 19

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->В(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const-string v12, "DirAndSAFScanner"

    .line 14
    .line 15
    const-string v13, "scanSAF FAIL path="

    .line 16
    .line 17
    const-string v14, "scanSAF outcome="

    .line 18
    .line 19
    invoke-static/range {p1 .. p1}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v0, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->P:Lׅ/gk1;

    .line 24
    .line 25
    iget-object v1, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->x:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Lׅ/gk1;->x(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v2}, Lׅ/fk1;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    new-instance v1, Lׅ/ok1;

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-direct {v1, v2, v5, v0}, Lׅ/ok1;-><init>(Ljava/lang/String;Ljava/lang/Object;Landroid/net/Uri;)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    iget-boolean v0, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->y:Z

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    new-instance v6, Lׅ/ll1;

    .line 46
    .line 47
    iget v0, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->p:I

    .line 48
    .line 49
    iget v4, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->р:I

    .line 50
    .line 51
    invoke-direct {v6, v0, v4}, Lׅ/ll1;-><init>(II)V

    .line 52
    .line 53
    .line 54
    new-instance v0, Lׅ/ol1;

    .line 55
    .line 56
    const/16 v4, 0x20

    .line 57
    .line 58
    invoke-direct/range {v0 .. v5}, Lׅ/ol1;-><init>(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v6, v0}, Lׅ/ll1;->Х(Lׅ/ql1;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v6}, Lׅ/ll1;->х()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v8, v6}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->А(Lׅ/ll1;)Lׅ/tl1;

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :catch_0
    move-exception v0

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move-object/from16 v17, v1

    .line 74
    .line 75
    move-object v15, v2

    .line 76
    move-object/from16 v16, v3

    .line 77
    .line 78
    move-object/from16 v18, v5

    .line 79
    .line 80
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 81
    .line 82
    .line 83
    move-result-wide v0

    .line 84
    const-wide/16 v2, 0x3e8

    .line 85
    .line 86
    div-long v10, v0, v2

    .line 87
    .line 88
    new-instance v0, Lׅ/am1;

    .line 89
    .line 90
    iget-object v1, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->x:Landroid/content/Context;

    .line 91
    .line 92
    iget-object v4, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->B:[Ljava/lang/String;

    .line 93
    .line 94
    iget-boolean v5, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->K:Z

    .line 95
    .line 96
    iget-boolean v6, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->H:Z

    .line 97
    .line 98
    iget-boolean v7, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->Р:Z

    .line 99
    .line 100
    iget-object v9, v8, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->O:Lׅ/X;

    .line 101
    .line 102
    const/4 v2, 0x0

    .line 103
    const/4 v3, 0x0

    .line 104
    invoke-direct/range {v0 .. v11}, Lׅ/am1;-><init>(Landroid/content/Context;ILׅ/ll1;[Ljava/lang/String;ZZZLcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;Lׅ/X;J)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    .line 107
    const/16 v4, 0x20

    .line 108
    .line 109
    move-object v2, v15

    .line 110
    move-object/from16 v3, v16

    .line 111
    .line 112
    move-object/from16 v1, v17

    .line 113
    .line 114
    move-object/from16 v5, v18

    .line 115
    .line 116
    :try_start_1
    invoke-virtual/range {v0 .. v5}, Lׅ/am1;->X(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lׅ/bu;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sget-object v1, Lׅ/bu;->B:Lׅ/bu;

    .line 121
    .line 122
    if-eq v0, v1, :cond_2

    .line 123
    .line 124
    sget-object v1, Lׅ/bu;->A:Lׅ/bu;

    .line 125
    .line 126
    if-eq v0, v1, :cond_2

    .line 127
    .line 128
    new-instance v1, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v1, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v0, " path="

    .line 137
    .line 138
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :catch_1
    move-exception v0

    .line 153
    :try_start_2
    invoke-virtual {v13, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v12, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    :cond_2
    :goto_1
    return-void
.end method
