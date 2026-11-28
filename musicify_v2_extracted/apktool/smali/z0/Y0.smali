.class public final Lz0/Y0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LNj/G;",
        "Lz0/k0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2"
    f = "Recomposer.kt"
    l = {
        0x256,
        0x261
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:Ljava/util/List;

.field public b:Ljava/util/List;

.field public c:Ljava/util/List;

.field public d:LF/L;

.field public e:LF/L;

.field public f:LF/L;

.field public g:Ljava/util/Set;

.field public h:LF/L;

.field public j:I

.field public synthetic k:Lz0/k0;

.field public final synthetic l:Lz0/U0;


# direct methods
.method public constructor <init>(Lz0/U0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/U0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lz0/Y0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lz0/Y0;->l:Lz0/U0;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static final c(Lz0/U0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LF/L;LF/L;LF/L;LF/L;)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/U0;",
            "Ljava/util/List<",
            "Lz0/L;",
            ">;",
            "Ljava/util/List<",
            "Lz0/p0;",
            ">;",
            "Ljava/util/List<",
            "Lz0/L;",
            ">;",
            "LF/L<",
            "Lz0/L;",
            ">;",
            "LF/L<",
            "Lz0/L;",
            ">;",
            "LF/L<",
            "Ljava/lang/Object;",
            ">;",
            "LF/L<",
            "Lz0/L;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p7

    .line 10
    .line 11
    iget-object v5, v0, Lz0/U0;->d:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v5

    .line 14
    :try_start_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->clear()V

    .line 15
    .line 16
    .line 17
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->clear()V

    .line 18
    .line 19
    .line 20
    move-object v6, v1

    .line 21
    check-cast v6, Ljava/util/Collection;

    .line 22
    .line 23
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    const/4 v8, 0x0

    .line 28
    :goto_0
    if-ge v8, v6, :cond_0

    .line 29
    .line 30
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v9

    .line 34
    check-cast v9, Lz0/L;

    .line 35
    .line 36
    invoke-interface {v9}, Lz0/L;->y()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v9}, Lz0/U0;->O(Lz0/L;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v8, v8, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    goto/16 :goto_7

    .line 47
    .line 48
    :cond_0
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 49
    .line 50
    .line 51
    iget-object v1, v2, LF/X;->b:[Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v6, v2, LF/X;->a:[J

    .line 54
    .line 55
    array-length v8, v6

    .line 56
    add-int/lit8 v8, v8, -0x2

    .line 57
    .line 58
    const/16 v7, 0x8

    .line 59
    .line 60
    const-wide/16 p2, 0x80

    .line 61
    .line 62
    if-ltz v8, :cond_4

    .line 63
    .line 64
    const/4 v9, 0x0

    .line 65
    const-wide/16 v16, 0xff

    .line 66
    .line 67
    :goto_1
    aget-wide v11, v6, v9

    .line 68
    .line 69
    const/4 v10, 0x7

    .line 70
    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    not-long v13, v11

    .line 76
    shl-long/2addr v13, v10

    .line 77
    and-long/2addr v13, v11

    .line 78
    and-long v13, v13, v18

    .line 79
    .line 80
    cmp-long v13, v13, v18

    .line 81
    .line 82
    if-eqz v13, :cond_3

    .line 83
    .line 84
    sub-int v13, v9, v8

    .line 85
    .line 86
    not-int v13, v13

    .line 87
    ushr-int/lit8 v13, v13, 0x1f

    .line 88
    .line 89
    rsub-int/lit8 v13, v13, 0x8

    .line 90
    .line 91
    const/4 v14, 0x0

    .line 92
    :goto_2
    if-ge v14, v13, :cond_2

    .line 93
    .line 94
    and-long v20, v11, v16

    .line 95
    .line 96
    cmp-long v15, v20, p2

    .line 97
    .line 98
    if-gez v15, :cond_1

    .line 99
    .line 100
    shl-int/lit8 v15, v9, 0x3

    .line 101
    .line 102
    add-int/2addr v15, v14

    .line 103
    aget-object v15, v1, v15

    .line 104
    .line 105
    check-cast v15, Lz0/L;

    .line 106
    .line 107
    invoke-interface {v15}, Lz0/L;->y()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v15}, Lz0/U0;->O(Lz0/L;)V

    .line 111
    .line 112
    .line 113
    :cond_1
    shr-long/2addr v11, v7

    .line 114
    add-int/lit8 v14, v14, 0x1

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_2
    if-ne v13, v7, :cond_5

    .line 118
    .line 119
    :cond_3
    if-eq v9, v8, :cond_5

    .line 120
    .line 121
    add-int/lit8 v9, v9, 0x1

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_4
    const/4 v10, 0x7

    .line 125
    const-wide/16 v16, 0xff

    .line 126
    .line 127
    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    :cond_5
    invoke-virtual {v2}, LF/L;->e()V

    .line 133
    .line 134
    .line 135
    iget-object v1, v3, LF/X;->b:[Ljava/lang/Object;

    .line 136
    .line 137
    iget-object v2, v3, LF/X;->a:[J

    .line 138
    .line 139
    array-length v6, v2

    .line 140
    add-int/lit8 v6, v6, -0x2

    .line 141
    .line 142
    if-ltz v6, :cond_9

    .line 143
    .line 144
    const/4 v8, 0x0

    .line 145
    :goto_3
    aget-wide v11, v2, v8

    .line 146
    .line 147
    not-long v13, v11

    .line 148
    shl-long/2addr v13, v10

    .line 149
    and-long/2addr v13, v11

    .line 150
    and-long v13, v13, v18

    .line 151
    .line 152
    cmp-long v9, v13, v18

    .line 153
    .line 154
    if-eqz v9, :cond_8

    .line 155
    .line 156
    sub-int v9, v8, v6

    .line 157
    .line 158
    not-int v9, v9

    .line 159
    ushr-int/lit8 v9, v9, 0x1f

    .line 160
    .line 161
    rsub-int/lit8 v9, v9, 0x8

    .line 162
    .line 163
    const/4 v13, 0x0

    .line 164
    :goto_4
    if-ge v13, v9, :cond_7

    .line 165
    .line 166
    and-long v14, v11, v16

    .line 167
    .line 168
    cmp-long v14, v14, p2

    .line 169
    .line 170
    if-gez v14, :cond_6

    .line 171
    .line 172
    shl-int/lit8 v14, v8, 0x3

    .line 173
    .line 174
    add-int/2addr v14, v13

    .line 175
    aget-object v14, v1, v14

    .line 176
    .line 177
    check-cast v14, Lz0/L;

    .line 178
    .line 179
    invoke-interface {v14}, Lz0/L;->z()V

    .line 180
    .line 181
    .line 182
    :cond_6
    shr-long/2addr v11, v7

    .line 183
    add-int/lit8 v13, v13, 0x1

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_7
    if-ne v9, v7, :cond_9

    .line 187
    .line 188
    :cond_8
    if-eq v8, v6, :cond_9

    .line 189
    .line 190
    add-int/lit8 v8, v8, 0x1

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_9
    invoke-virtual {v3}, LF/L;->e()V

    .line 194
    .line 195
    .line 196
    invoke-virtual/range {p6 .. p6}, LF/L;->e()V

    .line 197
    .line 198
    .line 199
    iget-object v1, v4, LF/X;->b:[Ljava/lang/Object;

    .line 200
    .line 201
    iget-object v2, v4, LF/X;->a:[J

    .line 202
    .line 203
    array-length v3, v2

    .line 204
    add-int/lit8 v3, v3, -0x2

    .line 205
    .line 206
    if-ltz v3, :cond_d

    .line 207
    .line 208
    const/4 v6, 0x0

    .line 209
    :goto_5
    aget-wide v8, v2, v6

    .line 210
    .line 211
    not-long v11, v8

    .line 212
    shl-long/2addr v11, v10

    .line 213
    and-long/2addr v11, v8

    .line 214
    and-long v11, v11, v18

    .line 215
    .line 216
    cmp-long v11, v11, v18

    .line 217
    .line 218
    if-eqz v11, :cond_c

    .line 219
    .line 220
    sub-int v11, v6, v3

    .line 221
    .line 222
    not-int v11, v11

    .line 223
    ushr-int/lit8 v11, v11, 0x1f

    .line 224
    .line 225
    rsub-int/lit8 v11, v11, 0x8

    .line 226
    .line 227
    const/4 v12, 0x0

    .line 228
    :goto_6
    if-ge v12, v11, :cond_b

    .line 229
    .line 230
    and-long v13, v8, v16

    .line 231
    .line 232
    cmp-long v13, v13, p2

    .line 233
    .line 234
    if-gez v13, :cond_a

    .line 235
    .line 236
    shl-int/lit8 v13, v6, 0x3

    .line 237
    .line 238
    add-int/2addr v13, v12

    .line 239
    aget-object v13, v1, v13

    .line 240
    .line 241
    check-cast v13, Lz0/L;

    .line 242
    .line 243
    invoke-interface {v13}, Lz0/L;->y()V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0, v13}, Lz0/U0;->O(Lz0/L;)V

    .line 247
    .line 248
    .line 249
    :cond_a
    shr-long/2addr v8, v7

    .line 250
    add-int/lit8 v12, v12, 0x1

    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_b
    if-ne v11, v7, :cond_d

    .line 254
    .line 255
    :cond_c
    if-eq v6, v3, :cond_d

    .line 256
    .line 257
    add-int/lit8 v6, v6, 0x1

    .line 258
    .line 259
    goto :goto_5

    .line 260
    :cond_d
    invoke-virtual {v4}, LF/L;->e()V

    .line 261
    .line 262
    .line 263
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 264
    .line 265
    monitor-exit v5

    .line 266
    return-void

    .line 267
    :goto_7
    monitor-exit v5

    .line 268
    throw v0
.end method

.method public static final i(Ljava/util/List;Lz0/U0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz0/p0;",
            ">;",
            "Lz0/U0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lz0/U0;->d:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p1, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lz0/p0;

    .line 21
    .line 22
    move-object v5, p0

    .line 23
    check-cast v5, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v5, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object p0, p1, Lz0/U0;->l:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    monitor-exit v0

    .line 41
    return-void

    .line 42
    :goto_1
    monitor-exit v0

    .line 43
    throw p0
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lz0/k0;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance p1, Lz0/Y0;

    .line 8
    .line 9
    iget-object p0, p0, Lz0/Y0;->l:Lz0/U0;

    .line 10
    .line 11
    invoke-direct {p1, p0, p3}, Lz0/Y0;-><init>(Lz0/U0;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p1, Lz0/Y0;->k:Lz0/k0;

    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lz0/Y0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v3, v0, Lz0/Y0;->j:I

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x2

    .line 10
    if-eqz v3, :cond_2

    .line 11
    .line 12
    if-eq v3, v1, :cond_1

    .line 13
    .line 14
    if-ne v3, v5, :cond_0

    .line 15
    .line 16
    iget-object v3, v0, Lz0/Y0;->h:LF/L;

    .line 17
    .line 18
    iget-object v6, v0, Lz0/Y0;->g:Ljava/util/Set;

    .line 19
    .line 20
    check-cast v6, Ljava/util/Set;

    .line 21
    .line 22
    iget-object v7, v0, Lz0/Y0;->f:LF/L;

    .line 23
    .line 24
    iget-object v8, v0, Lz0/Y0;->e:LF/L;

    .line 25
    .line 26
    iget-object v9, v0, Lz0/Y0;->d:LF/L;

    .line 27
    .line 28
    iget-object v10, v0, Lz0/Y0;->c:Ljava/util/List;

    .line 29
    .line 30
    check-cast v10, Ljava/util/List;

    .line 31
    .line 32
    iget-object v11, v0, Lz0/Y0;->b:Ljava/util/List;

    .line 33
    .line 34
    check-cast v11, Ljava/util/List;

    .line 35
    .line 36
    iget-object v12, v0, Lz0/Y0;->a:Ljava/util/List;

    .line 37
    .line 38
    check-cast v12, Ljava/util/List;

    .line 39
    .line 40
    iget-object v13, v0, Lz0/Y0;->k:Lz0/k0;

    .line 41
    .line 42
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object/from16 v21, v13

    .line 46
    .line 47
    move-object v13, v3

    .line 48
    move-object/from16 v3, v21

    .line 49
    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_1
    iget-object v3, v0, Lz0/Y0;->h:LF/L;

    .line 61
    .line 62
    iget-object v6, v0, Lz0/Y0;->g:Ljava/util/Set;

    .line 63
    .line 64
    check-cast v6, Ljava/util/Set;

    .line 65
    .line 66
    iget-object v7, v0, Lz0/Y0;->f:LF/L;

    .line 67
    .line 68
    iget-object v8, v0, Lz0/Y0;->e:LF/L;

    .line 69
    .line 70
    iget-object v9, v0, Lz0/Y0;->d:LF/L;

    .line 71
    .line 72
    iget-object v10, v0, Lz0/Y0;->c:Ljava/util/List;

    .line 73
    .line 74
    check-cast v10, Ljava/util/List;

    .line 75
    .line 76
    iget-object v11, v0, Lz0/Y0;->b:Ljava/util/List;

    .line 77
    .line 78
    check-cast v11, Ljava/util/List;

    .line 79
    .line 80
    iget-object v12, v0, Lz0/Y0;->a:Ljava/util/List;

    .line 81
    .line 82
    check-cast v12, Ljava/util/List;

    .line 83
    .line 84
    iget-object v13, v0, Lz0/Y0;->k:Lz0/k0;

    .line 85
    .line 86
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object v14, v9

    .line 90
    move-object v9, v3

    .line 91
    move-object v3, v13

    .line 92
    move-object v13, v10

    .line 93
    move-object v10, v12

    .line 94
    move-object v12, v14

    .line 95
    :goto_0
    move-object v15, v6

    .line 96
    move-object v14, v8

    .line 97
    move-object v8, v7

    .line 98
    goto/16 :goto_4

    .line 99
    .line 100
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, v0, Lz0/Y0;->k:Lz0/k0;

    .line 104
    .line 105
    new-instance v6, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    new-instance v7, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 113
    .line 114
    .line 115
    new-instance v8, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-static {}, LF/Y;->a()LF/L;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    invoke-static {}, LF/Y;->a()LF/L;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    new-instance v11, LF/L;

    .line 129
    .line 130
    invoke-direct {v11, v4}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    new-instance v12, LB0/e;

    .line 134
    .line 135
    invoke-direct {v12, v11}, LB0/e;-><init>(LF/X;)V

    .line 136
    .line 137
    .line 138
    invoke-static {}, LF/Y;->a()LF/L;

    .line 139
    .line 140
    .line 141
    move-result-object v13

    .line 142
    move-object/from16 v21, v12

    .line 143
    .line 144
    move-object v12, v6

    .line 145
    move-object/from16 v6, v21

    .line 146
    .line 147
    move-object/from16 v21, v11

    .line 148
    .line 149
    move-object v11, v7

    .line 150
    move-object/from16 v7, v21

    .line 151
    .line 152
    move-object/from16 v21, v10

    .line 153
    .line 154
    move-object v10, v8

    .line 155
    move-object/from16 v8, v21

    .line 156
    .line 157
    :goto_1
    iget-object v14, v0, Lz0/Y0;->l:Lz0/U0;

    .line 158
    .line 159
    iget-object v14, v14, Lz0/U0;->d:Ljava/lang/Object;

    .line 160
    .line 161
    monitor-enter v14

    .line 162
    monitor-exit v14

    .line 163
    iget-object v14, v0, Lz0/Y0;->l:Lz0/U0;

    .line 164
    .line 165
    iput-object v3, v0, Lz0/Y0;->k:Lz0/k0;

    .line 166
    .line 167
    move-object v15, v12

    .line 168
    check-cast v15, Ljava/util/List;

    .line 169
    .line 170
    iput-object v15, v0, Lz0/Y0;->a:Ljava/util/List;

    .line 171
    .line 172
    move-object v15, v11

    .line 173
    check-cast v15, Ljava/util/List;

    .line 174
    .line 175
    iput-object v15, v0, Lz0/Y0;->b:Ljava/util/List;

    .line 176
    .line 177
    move-object v15, v10

    .line 178
    check-cast v15, Ljava/util/List;

    .line 179
    .line 180
    iput-object v15, v0, Lz0/Y0;->c:Ljava/util/List;

    .line 181
    .line 182
    iput-object v9, v0, Lz0/Y0;->d:LF/L;

    .line 183
    .line 184
    iput-object v8, v0, Lz0/Y0;->e:LF/L;

    .line 185
    .line 186
    iput-object v7, v0, Lz0/Y0;->f:LF/L;

    .line 187
    .line 188
    move-object v15, v6

    .line 189
    check-cast v15, Ljava/util/Set;

    .line 190
    .line 191
    iput-object v15, v0, Lz0/Y0;->g:Ljava/util/Set;

    .line 192
    .line 193
    iput-object v13, v0, Lz0/Y0;->h:LF/L;

    .line 194
    .line 195
    iput v1, v0, Lz0/Y0;->j:I

    .line 196
    .line 197
    invoke-virtual {v14}, Lz0/U0;->F()Z

    .line 198
    .line 199
    .line 200
    move-result v15

    .line 201
    if-nez v15, :cond_6

    .line 202
    .line 203
    new-instance v15, LNj/l;

    .line 204
    .line 205
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    invoke-direct {v15, v1, v4}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v15}, LNj/l;->s()V

    .line 213
    .line 214
    .line 215
    iget-object v4, v14, Lz0/U0;->d:Ljava/lang/Object;

    .line 216
    .line 217
    monitor-enter v4

    .line 218
    :try_start_0
    invoke-virtual {v14}, Lz0/U0;->F()Z

    .line 219
    .line 220
    .line 221
    move-result v16

    .line 222
    if-eqz v16, :cond_3

    .line 223
    .line 224
    move-object v14, v15

    .line 225
    goto :goto_2

    .line 226
    :cond_3
    iput-object v15, v14, Lz0/U0;->s:LNj/l;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 227
    .line 228
    const/4 v14, 0x0

    .line 229
    :goto_2
    monitor-exit v4

    .line 230
    if-eqz v14, :cond_4

    .line 231
    .line 232
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 233
    .line 234
    invoke-virtual {v14, v4}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    :cond_4
    invoke-virtual {v15}, LNj/l;->r()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    sget-object v14, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 242
    .line 243
    if-ne v4, v14, :cond_5

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_5
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 247
    .line 248
    goto :goto_3

    .line 249
    :catchall_0
    move-exception v0

    .line 250
    monitor-exit v4

    .line 251
    throw v0

    .line 252
    :cond_6
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 253
    .line 254
    :goto_3
    if-ne v4, v2, :cond_7

    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_7
    move-object v14, v12

    .line 258
    move-object v12, v9

    .line 259
    move-object v9, v13

    .line 260
    move-object v13, v10

    .line 261
    move-object v10, v14

    .line 262
    goto/16 :goto_0

    .line 263
    .line 264
    :goto_4
    iget-object v4, v0, Lz0/Y0;->l:Lz0/U0;

    .line 265
    .line 266
    sget-object v6, Lz0/U0;->A:LQj/y0;

    .line 267
    .line 268
    invoke-virtual {v4}, Lz0/U0;->N()Z

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    if-eqz v4, :cond_d

    .line 273
    .line 274
    iget-object v7, v0, Lz0/Y0;->l:Lz0/U0;

    .line 275
    .line 276
    new-instance v6, Lz0/X0;

    .line 277
    .line 278
    invoke-direct/range {v6 .. v15}, Lz0/X0;-><init>(Lz0/U0;LF/L;LF/L;Ljava/util/List;Ljava/util/List;LF/L;Ljava/util/List;LF/L;Ljava/util/Set;)V

    .line 279
    .line 280
    .line 281
    iput-object v3, v0, Lz0/Y0;->k:Lz0/k0;

    .line 282
    .line 283
    move-object v4, v10

    .line 284
    check-cast v4, Ljava/util/List;

    .line 285
    .line 286
    iput-object v4, v0, Lz0/Y0;->a:Ljava/util/List;

    .line 287
    .line 288
    move-object v4, v11

    .line 289
    check-cast v4, Ljava/util/List;

    .line 290
    .line 291
    iput-object v4, v0, Lz0/Y0;->b:Ljava/util/List;

    .line 292
    .line 293
    move-object v4, v13

    .line 294
    check-cast v4, Ljava/util/List;

    .line 295
    .line 296
    iput-object v4, v0, Lz0/Y0;->c:Ljava/util/List;

    .line 297
    .line 298
    iput-object v12, v0, Lz0/Y0;->d:LF/L;

    .line 299
    .line 300
    iput-object v14, v0, Lz0/Y0;->e:LF/L;

    .line 301
    .line 302
    iput-object v8, v0, Lz0/Y0;->f:LF/L;

    .line 303
    .line 304
    move-object v4, v15

    .line 305
    check-cast v4, Ljava/util/Set;

    .line 306
    .line 307
    iput-object v4, v0, Lz0/Y0;->g:Ljava/util/Set;

    .line 308
    .line 309
    iput-object v9, v0, Lz0/Y0;->h:LF/L;

    .line 310
    .line 311
    iput v5, v0, Lz0/Y0;->j:I

    .line 312
    .line 313
    invoke-interface {v3, v6, v0}, Lz0/k0;->o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    if-ne v4, v2, :cond_8

    .line 318
    .line 319
    :goto_5
    return-object v2

    .line 320
    :cond_8
    move-object v6, v13

    .line 321
    move-object v13, v9

    .line 322
    move-object v9, v12

    .line 323
    move-object v12, v10

    .line 324
    move-object v10, v6

    .line 325
    move-object v7, v8

    .line 326
    move-object v8, v14

    .line 327
    move-object v6, v15

    .line 328
    :goto_6
    iget-object v4, v0, Lz0/Y0;->l:Lz0/U0;

    .line 329
    .line 330
    iget-object v14, v4, Lz0/U0;->d:Ljava/lang/Object;

    .line 331
    .line 332
    monitor-enter v14

    .line 333
    :try_start_1
    iget-object v15, v4, Lz0/U0;->m:LF/K;

    .line 334
    .line 335
    invoke-virtual {v15}, LF/V;->f()Z

    .line 336
    .line 337
    .line 338
    move-result v15

    .line 339
    move/from16 v16, v1

    .line 340
    .line 341
    if-eqz v15, :cond_a

    .line 342
    .line 343
    iget-object v15, v4, Lz0/U0;->m:LF/K;

    .line 344
    .line 345
    invoke-static {v15}, LB0/b;->e(LF/K;)LF/H;

    .line 346
    .line 347
    .line 348
    move-result-object v15

    .line 349
    iget-object v5, v4, Lz0/U0;->m:LF/K;

    .line 350
    .line 351
    invoke-virtual {v5}, LF/K;->g()V

    .line 352
    .line 353
    .line 354
    iget-object v5, v4, Lz0/U0;->n:Lb0/b1;

    .line 355
    .line 356
    iget-object v1, v5, Lb0/b1;->a:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v1, LF/K;

    .line 359
    .line 360
    invoke-virtual {v1}, LF/K;->g()V

    .line 361
    .line 362
    .line 363
    iget-object v1, v5, Lb0/b1;->b:Ljava/lang/Object;

    .line 364
    .line 365
    check-cast v1, LF/K;

    .line 366
    .line 367
    invoke-virtual {v1}, LF/K;->g()V

    .line 368
    .line 369
    .line 370
    iget-object v1, v4, Lz0/U0;->p:LF/K;

    .line 371
    .line 372
    invoke-virtual {v1}, LF/K;->g()V

    .line 373
    .line 374
    .line 375
    new-instance v1, LF/H;

    .line 376
    .line 377
    iget v5, v15, LF/P;->b:I

    .line 378
    .line 379
    invoke-direct {v1, v5}, LF/H;-><init>(I)V

    .line 380
    .line 381
    .line 382
    iget-object v5, v15, LF/P;->a:[Ljava/lang/Object;

    .line 383
    .line 384
    iget v15, v15, LF/P;->b:I

    .line 385
    .line 386
    move-object/from16 v17, v2

    .line 387
    .line 388
    const/4 v2, 0x0

    .line 389
    :goto_7
    if-ge v2, v15, :cond_9

    .line 390
    .line 391
    aget-object v18, v5, v2

    .line 392
    .line 393
    move/from16 v19, v2

    .line 394
    .line 395
    move-object/from16 v2, v18

    .line 396
    .line 397
    check-cast v2, Lz0/p0;

    .line 398
    .line 399
    move-object/from16 v18, v3

    .line 400
    .line 401
    iget-object v3, v4, Lz0/U0;->o:LF/K;

    .line 402
    .line 403
    invoke-virtual {v3, v2}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v3

    .line 407
    move-object/from16 v20, v5

    .line 408
    .line 409
    new-instance v5, Lkotlin/Pair;

    .line 410
    .line 411
    invoke-direct {v5, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v1, v5}, LF/H;->g(Ljava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    add-int/lit8 v2, v19, 0x1

    .line 418
    .line 419
    move-object/from16 v3, v18

    .line 420
    .line 421
    move-object/from16 v5, v20

    .line 422
    .line 423
    goto :goto_7

    .line 424
    :catchall_1
    move-exception v0

    .line 425
    goto :goto_a

    .line 426
    :cond_9
    move-object/from16 v18, v3

    .line 427
    .line 428
    iget-object v2, v4, Lz0/U0;->o:LF/K;

    .line 429
    .line 430
    invoke-virtual {v2}, LF/K;->g()V

    .line 431
    .line 432
    .line 433
    goto :goto_8

    .line 434
    :cond_a
    move-object/from16 v17, v2

    .line 435
    .line 436
    move-object/from16 v18, v3

    .line 437
    .line 438
    const-string v1, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>"

    .line 439
    .line 440
    sget-object v2, LF/Q;->b:LF/H;

    .line 441
    .line 442
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 443
    .line 444
    .line 445
    move-object v1, v2

    .line 446
    :goto_8
    monitor-exit v14

    .line 447
    iget-object v2, v1, LF/P;->a:[Ljava/lang/Object;

    .line 448
    .line 449
    iget v1, v1, LF/P;->b:I

    .line 450
    .line 451
    const/4 v3, 0x0

    .line 452
    :goto_9
    if-ge v3, v1, :cond_c

    .line 453
    .line 454
    aget-object v4, v2, v3

    .line 455
    .line 456
    check-cast v4, Lkotlin/Pair;

    .line 457
    .line 458
    invoke-virtual {v4}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    check-cast v5, Lz0/p0;

    .line 463
    .line 464
    invoke-virtual {v4}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v4

    .line 468
    check-cast v4, Lz0/o0;

    .line 469
    .line 470
    if-eqz v4, :cond_b

    .line 471
    .line 472
    iget-object v5, v5, Lz0/p0;->c:Lz0/L;

    .line 473
    .line 474
    invoke-interface {v5, v4}, Lz0/L;->j(Lz0/o0;)V

    .line 475
    .line 476
    .line 477
    :cond_b
    add-int/lit8 v3, v3, 0x1

    .line 478
    .line 479
    goto :goto_9

    .line 480
    :cond_c
    iget-object v1, v0, Lz0/Y0;->l:Lz0/U0;

    .line 481
    .line 482
    iget-object v1, v1, Lz0/U0;->c:Lz0/w0;

    .line 483
    .line 484
    iget-object v2, v1, Lz0/w0;->a:LH0/a;

    .line 485
    .line 486
    const/4 v3, 0x0

    .line 487
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 488
    .line 489
    .line 490
    new-instance v2, LSb/O4;

    .line 491
    .line 492
    const/4 v3, 0x6

    .line 493
    invoke-direct {v2, v3}, LSb/O4;-><init>(I)V

    .line 494
    .line 495
    .line 496
    iget-object v1, v1, Lz0/w0;->b:LH0/c;

    .line 497
    .line 498
    invoke-virtual {v1, v2}, LH0/c;->b(Loi/l;)V

    .line 499
    .line 500
    .line 501
    move/from16 v1, v16

    .line 502
    .line 503
    move-object/from16 v2, v17

    .line 504
    .line 505
    move-object/from16 v3, v18

    .line 506
    .line 507
    const/4 v4, 0x0

    .line 508
    const/4 v5, 0x2

    .line 509
    goto/16 :goto_1

    .line 510
    .line 511
    :goto_a
    monitor-exit v14

    .line 512
    throw v0

    .line 513
    :cond_d
    move-object v4, v13

    .line 514
    move-object v13, v9

    .line 515
    move-object v9, v12

    .line 516
    move-object v12, v10

    .line 517
    move-object v10, v4

    .line 518
    move-object v7, v8

    .line 519
    move-object v8, v14

    .line 520
    move-object v6, v15

    .line 521
    const/4 v4, 0x0

    .line 522
    goto/16 :goto_1
.end method
