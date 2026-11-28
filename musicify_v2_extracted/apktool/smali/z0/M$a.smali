.class public final Lz0/M$a;
.super LM0/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz0/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LM0/y;"
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/Object;


# instance fields
.field public c:J

.field public d:I

.field public e:LF/G;

.field public f:Ljava/lang/Object;

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lz0/M$a;->h:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM0/y;-><init>(J)V

    .line 2
    .line 3
    .line 4
    sget-object p1, LF/O;->a:LF/G;

    .line 5
    .line 6
    const-string p2, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lz0/M$a;->e:LF/G;

    .line 12
    .line 13
    sget-object p1, Lz0/M$a;->h:Ljava/lang/Object;

    .line 14
    .line 15
    iput-object p1, p0, Lz0/M$a;->f:Ljava/lang/Object;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LM0/y;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/M$a;

    .line 7
    .line 8
    iget-object v0, p1, Lz0/M$a;->e:LF/G;

    .line 9
    .line 10
    iput-object v0, p0, Lz0/M$a;->e:LF/G;

    .line 11
    .line 12
    iget-object v0, p1, Lz0/M$a;->f:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object v0, p0, Lz0/M$a;->f:Ljava/lang/Object;

    .line 15
    .line 16
    iget p1, p1, Lz0/M$a;->g:I

    .line 17
    .line 18
    iput p1, p0, Lz0/M$a;->g:I

    .line 19
    .line 20
    return-void
.end method

.method public final b()LM0/y;
    .locals 2

    .line 1
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LM0/g;->g()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    new-instance p0, Lz0/M$a;

    .line 10
    .line 11
    invoke-direct {p0, v0, v1}, Lz0/M$a;-><init>(J)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final c(J)LM0/y;
    .locals 0

    .line 1
    new-instance p0, Lz0/M$a;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lz0/M$a;-><init>(J)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final d(Lz0/M;LM0/g;)Z
    .locals 6

    .line 1
    sget-object v0, LM0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lz0/M$a;->c:J

    .line 5
    .line 6
    invoke-virtual {p2}, LM0/g;->g()J

    .line 7
    .line 8
    .line 9
    move-result-wide v3

    .line 10
    cmp-long v1, v1, v3

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    iget v1, p0, Lz0/M$a;->d:I

    .line 17
    .line 18
    invoke-virtual {p2}, LM0/g;->h()I

    .line 19
    .line 20
    .line 21
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    if-eq v1, v4, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v1, v3

    .line 26
    goto :goto_1

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto :goto_3

    .line 29
    :cond_1
    :goto_0
    move v1, v2

    .line 30
    :goto_1
    monitor-exit v0

    .line 31
    iget-object v4, p0, Lz0/M$a;->f:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v5, Lz0/M$a;->h:Ljava/lang/Object;

    .line 34
    .line 35
    if-eq v4, v5, :cond_2

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    iget v4, p0, Lz0/M$a;->g:I

    .line 40
    .line 41
    invoke-virtual {p0, p1, p2}, Lz0/M$a;->e(Lz0/M;LM0/g;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-ne v4, p1, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v2, v3

    .line 49
    :cond_3
    :goto_2
    if-eqz v2, :cond_4

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    monitor-enter v0

    .line 54
    :try_start_1
    invoke-virtual {p2}, LM0/g;->g()J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    iput-wide v3, p0, Lz0/M$a;->c:J

    .line 59
    .line 60
    invoke-virtual {p2}, LM0/g;->h()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iput p1, p0, Lz0/M$a;->d:I

    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 67
    .line 68
    monitor-exit v0

    .line 69
    return v2

    .line 70
    :catchall_1
    move-exception p0

    .line 71
    monitor-exit v0

    .line 72
    throw p0

    .line 73
    :cond_4
    return v2

    .line 74
    :goto_3
    monitor-exit v0

    .line 75
    throw p0
.end method

.method public final e(Lz0/M;LM0/g;)I
    .locals 20

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v2

    .line 7
    move-object/from16 v3, p0

    .line 8
    .line 9
    :try_start_0
    iget-object v3, v3, Lz0/M$a;->e:LF/G;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 10
    .line 11
    monitor-exit v2

    .line 12
    iget v2, v3, LF/N;->e:I

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    move v2, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v4

    .line 20
    :goto_0
    const/4 v5, 0x7

    .line 21
    if-eqz v2, :cond_c

    .line 22
    .line 23
    invoke-static {}, LC4/f;->e()LB0/c;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v6, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 28
    .line 29
    iget v7, v2, LB0/c;->c:I

    .line 30
    .line 31
    move v8, v4

    .line 32
    :goto_1
    if-ge v8, v7, :cond_1

    .line 33
    .line 34
    aget-object v9, v6, v8

    .line 35
    .line 36
    check-cast v9, Lz0/O;

    .line 37
    .line 38
    invoke-interface {v9}, Lz0/O;->start()V

    .line 39
    .line 40
    .line 41
    add-int/2addr v8, v1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :try_start_1
    iget-object v6, v3, LF/N;->b:[Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v7, v3, LF/N;->c:[I

    .line 46
    .line 47
    iget-object v3, v3, LF/N;->a:[J

    .line 48
    .line 49
    array-length v8, v3

    .line 50
    add-int/lit8 v8, v8, -0x2

    .line 51
    .line 52
    if-ltz v8, :cond_8

    .line 53
    .line 54
    move v9, v4

    .line 55
    move v10, v5

    .line 56
    :goto_2
    aget-wide v11, v3, v9

    .line 57
    .line 58
    not-long v13, v11

    .line 59
    shl-long/2addr v13, v5

    .line 60
    and-long/2addr v13, v11

    .line 61
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    and-long/2addr v13, v15

    .line 67
    cmp-long v13, v13, v15

    .line 68
    .line 69
    if-eqz v13, :cond_6

    .line 70
    .line 71
    sub-int v13, v9, v8

    .line 72
    .line 73
    not-int v13, v13

    .line 74
    ushr-int/lit8 v13, v13, 0x1f

    .line 75
    .line 76
    const/16 v14, 0x8

    .line 77
    .line 78
    rsub-int/lit8 v13, v13, 0x8

    .line 79
    .line 80
    move v15, v4

    .line 81
    :goto_3
    if-ge v15, v13, :cond_5

    .line 82
    .line 83
    const-wide/16 v16, 0xff

    .line 84
    .line 85
    and-long v16, v11, v16

    .line 86
    .line 87
    const-wide/16 v18, 0x80

    .line 88
    .line 89
    cmp-long v16, v16, v18

    .line 90
    .line 91
    if-gez v16, :cond_4

    .line 92
    .line 93
    shl-int/lit8 v16, v9, 0x3

    .line 94
    .line 95
    add-int v16, v16, v15

    .line 96
    .line 97
    aget-object v17, v6, v16

    .line 98
    .line 99
    move/from16 p0, v5

    .line 100
    .line 101
    aget v5, v7, v16

    .line 102
    .line 103
    move/from16 p1, v14

    .line 104
    .line 105
    move-object/from16 v14, v17

    .line 106
    .line 107
    check-cast v14, LM0/w;

    .line 108
    .line 109
    if-eq v5, v1, :cond_2

    .line 110
    .line 111
    move/from16 v16, v1

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_2
    instance-of v5, v14, Lz0/M;

    .line 115
    .line 116
    if-eqz v5, :cond_3

    .line 117
    .line 118
    check-cast v14, Lz0/M;

    .line 119
    .line 120
    iget-object v5, v14, Lz0/M;->d:Lz0/M$a;

    .line 121
    .line 122
    invoke-static {v5, v0}, LM0/n;->i(LM0/y;LM0/g;)LM0/y;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    check-cast v5, Lz0/M$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 127
    .line 128
    move/from16 v16, v1

    .line 129
    .line 130
    :try_start_2
    iget-object v1, v14, Lz0/M;->b:Loi/a;

    .line 131
    .line 132
    invoke-virtual {v14, v5, v0, v4, v1}, Lz0/M;->n(Lz0/M$a;LM0/g;ZLoi/a;)Lz0/M$a;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    goto :goto_4

    .line 137
    :catchall_0
    move-exception v0

    .line 138
    move/from16 v16, v1

    .line 139
    .line 140
    goto/16 :goto_9

    .line 141
    .line 142
    :cond_3
    move/from16 v16, v1

    .line 143
    .line 144
    invoke-interface {v14}, LM0/w;->L()LM0/y;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v1, v0}, LM0/n;->i(LM0/y;LM0/g;)LM0/y;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    :goto_4
    mul-int/lit8 v10, v10, 0x1f

    .line 153
    .line 154
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    add-int/2addr v10, v5

    .line 159
    mul-int/lit8 v10, v10, 0x1f

    .line 160
    .line 161
    iget-wide v4, v1, LM0/y;->a:J

    .line 162
    .line 163
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    add-int/2addr v10, v1

    .line 168
    goto :goto_5

    .line 169
    :catchall_1
    move-exception v0

    .line 170
    goto :goto_9

    .line 171
    :cond_4
    move/from16 v16, v1

    .line 172
    .line 173
    move/from16 p0, v5

    .line 174
    .line 175
    move/from16 p1, v14

    .line 176
    .line 177
    :goto_5
    shr-long v11, v11, p1

    .line 178
    .line 179
    add-int/lit8 v15, v15, 0x1

    .line 180
    .line 181
    move/from16 v5, p0

    .line 182
    .line 183
    move/from16 v14, p1

    .line 184
    .line 185
    move/from16 v1, v16

    .line 186
    .line 187
    const/4 v4, 0x0

    .line 188
    goto :goto_3

    .line 189
    :cond_5
    move/from16 v16, v1

    .line 190
    .line 191
    move/from16 p0, v5

    .line 192
    .line 193
    move v1, v14

    .line 194
    if-ne v13, v1, :cond_9

    .line 195
    .line 196
    goto :goto_6

    .line 197
    :cond_6
    move/from16 v16, v1

    .line 198
    .line 199
    move/from16 p0, v5

    .line 200
    .line 201
    :goto_6
    if-eq v9, v8, :cond_7

    .line 202
    .line 203
    add-int/lit8 v9, v9, 0x1

    .line 204
    .line 205
    move/from16 v5, p0

    .line 206
    .line 207
    move/from16 v1, v16

    .line 208
    .line 209
    const/4 v4, 0x0

    .line 210
    goto/16 :goto_2

    .line 211
    .line 212
    :cond_7
    move v5, v10

    .line 213
    goto :goto_7

    .line 214
    :cond_8
    move/from16 v16, v1

    .line 215
    .line 216
    move/from16 p0, v5

    .line 217
    .line 218
    :goto_7
    move v10, v5

    .line 219
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 220
    .line 221
    iget-object v0, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 222
    .line 223
    iget v1, v2, LB0/c;->c:I

    .line 224
    .line 225
    const/4 v4, 0x0

    .line 226
    :goto_8
    if-ge v4, v1, :cond_a

    .line 227
    .line 228
    aget-object v2, v0, v4

    .line 229
    .line 230
    check-cast v2, Lz0/O;

    .line 231
    .line 232
    invoke-interface {v2}, Lz0/O;->a()V

    .line 233
    .line 234
    .line 235
    add-int/lit8 v4, v4, 0x1

    .line 236
    .line 237
    goto :goto_8

    .line 238
    :cond_a
    return v10

    .line 239
    :goto_9
    iget-object v1, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 240
    .line 241
    iget v2, v2, LB0/c;->c:I

    .line 242
    .line 243
    const/4 v4, 0x0

    .line 244
    :goto_a
    if-ge v4, v2, :cond_b

    .line 245
    .line 246
    aget-object v3, v1, v4

    .line 247
    .line 248
    check-cast v3, Lz0/O;

    .line 249
    .line 250
    invoke-interface {v3}, Lz0/O;->a()V

    .line 251
    .line 252
    .line 253
    add-int/lit8 v4, v4, 0x1

    .line 254
    .line 255
    goto :goto_a

    .line 256
    :cond_b
    throw v0

    .line 257
    :cond_c
    move/from16 p0, v5

    .line 258
    .line 259
    return p0

    .line 260
    :catchall_2
    move-exception v0

    .line 261
    monitor-exit v2

    .line 262
    throw v0
.end method
