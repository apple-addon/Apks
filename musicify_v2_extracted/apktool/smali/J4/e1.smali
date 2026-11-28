.class public LJ4/e1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/B$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/e1$c;,
        LJ4/e1$e;,
        LJ4/e1$d;,
        LJ4/e1$a;,
        LJ4/e1$b;
    }
.end annotation


# instance fields
.field public A:Landroid/view/Surface;

.field public B:LJ4/i4$g;

.field public C:LC3/L;

.field public D:LJ4/r;

.field public E:Landroid/media/session/MediaController;

.field public F:J

.field public G:J

.field public H:LJ4/m4;

.field public I:Landroid/os/Bundle;

.field public final a:LJ4/B;

.field public final b:LJ4/q4;

.field public final c:LJ4/z1;

.field public final d:Landroid/content/Context;

.field public final e:LJ4/w4;

.field public final f:Landroid/os/Bundle;

.field public final g:LJ4/g0;

.field public final h:LJ4/e1$e;

.field public final i:LC3/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/w<",
            "Lz3/F$c;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LJ4/e1$a;

.field public final k:LF/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/b<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LJ4/B$c;",
            ">;"
        }
    .end annotation
.end field

.field public final m:Landroid/os/Handler;

.field public n:LJ4/w4;

.field public o:LJ4/e1$d;

.field public p:Z

.field public q:LJ4/m4;

.field public r:Landroid/app/PendingIntent;

.field public s:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public t:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public u:LUf/l0;

.field public v:LUf/l0;

.field public w:LJ4/s4;

.field public x:Lz3/F$a;

.field public y:Lz3/F$a;

.field public z:Lz3/F$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;LJ4/B;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LJ4/m4;->H:LJ4/m4;

    .line 5
    .line 6
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 7
    .line 8
    sget-object v0, LC3/L;->c:LC3/L;

    .line 9
    .line 10
    iput-object v0, p0, LJ4/e1;->C:LC3/L;

    .line 11
    .line 12
    sget-object v0, LJ4/s4;->b:LJ4/s4;

    .line 13
    .line 14
    iput-object v0, p0, LJ4/e1;->w:LJ4/s4;

    .line 15
    .line 16
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 17
    .line 18
    iput-object v0, p0, LJ4/e1;->s:LUf/E;

    .line 19
    .line 20
    iput-object v0, p0, LJ4/e1;->t:LUf/E;

    .line 21
    .line 22
    iput-object v0, p0, LJ4/e1;->u:LUf/l0;

    .line 23
    .line 24
    iput-object v0, p0, LJ4/e1;->v:LUf/l0;

    .line 25
    .line 26
    sget-object v0, LUf/m0;->g:LUf/m0;

    .line 27
    .line 28
    sget-object v0, Lz3/F$a;->b:Lz3/F$a;

    .line 29
    .line 30
    iput-object v0, p0, LJ4/e1;->x:Lz3/F$a;

    .line 31
    .line 32
    iput-object v0, p0, LJ4/e1;->y:Lz3/F$a;

    .line 33
    .line 34
    invoke-virtual {p0, v0, v0}, LJ4/e1;->e(Lz3/F$a;Lz3/F$a;)Lz3/F$a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, LJ4/e1;->z:Lz3/F$a;

    .line 39
    .line 40
    new-instance v0, LC3/w;

    .line 41
    .line 42
    sget-object v1, LC3/j;->a:LC3/Q;

    .line 43
    .line 44
    new-instance v2, LI3/x;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    invoke-direct {v2, p0, v3}, LI3/x;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, p5, v1, v2}, LC3/w;-><init>(Landroid/os/Looper;LC3/Q;LC3/w$b;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LJ4/e1;->i:LC3/w;

    .line 54
    .line 55
    new-instance v0, Landroid/os/Handler;

    .line 56
    .line 57
    invoke-direct {v0, p5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, LJ4/e1;->m:Landroid/os/Handler;

    .line 61
    .line 62
    iput-object p2, p0, LJ4/e1;->a:LJ4/B;

    .line 63
    .line 64
    const-string p2, "context must not be null"

    .line 65
    .line 66
    invoke-static {p1, p2}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string p2, "token must not be null"

    .line 70
    .line 71
    invoke-static {p3, p2}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, LJ4/e1;->d:Landroid/content/Context;

    .line 75
    .line 76
    new-instance p1, LJ4/q4;

    .line 77
    .line 78
    invoke-direct {p1}, LJ4/q4;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, LJ4/e1;->b:LJ4/q4;

    .line 82
    .line 83
    new-instance p1, LJ4/z1;

    .line 84
    .line 85
    invoke-direct {p1, p0}, LJ4/z1;-><init>(LJ4/e1;)V

    .line 86
    .line 87
    .line 88
    iput-object p1, p0, LJ4/e1;->c:LJ4/z1;

    .line 89
    .line 90
    new-instance p1, LF/b;

    .line 91
    .line 92
    const/4 p2, 0x0

    .line 93
    invoke-direct {p1, p2}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iput-object p1, p0, LJ4/e1;->k:LF/b;

    .line 97
    .line 98
    iput-object p3, p0, LJ4/e1;->e:LJ4/w4;

    .line 99
    .line 100
    iput-object p4, p0, LJ4/e1;->f:Landroid/os/Bundle;

    .line 101
    .line 102
    new-instance p1, LJ4/g0;

    .line 103
    .line 104
    invoke-direct {p1, p0}, LJ4/g0;-><init>(LJ4/e1;)V

    .line 105
    .line 106
    .line 107
    iput-object p1, p0, LJ4/e1;->g:LJ4/g0;

    .line 108
    .line 109
    new-instance p1, LJ4/e1$e;

    .line 110
    .line 111
    invoke-direct {p1, p0}, LJ4/e1$e;-><init>(LJ4/e1;)V

    .line 112
    .line 113
    .line 114
    iput-object p1, p0, LJ4/e1;->h:LJ4/e1$e;

    .line 115
    .line 116
    sget-object p1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 117
    .line 118
    iput-object p1, p0, LJ4/e1;->I:Landroid/os/Bundle;

    .line 119
    .line 120
    iget-object p1, p3, LJ4/w4;->a:LJ4/w4$a;

    .line 121
    .line 122
    invoke-interface {p1}, LJ4/w4$a;->getType()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_0

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_0
    new-instance p2, LJ4/e1$d;

    .line 130
    .line 131
    invoke-direct {p2, p0, p4}, LJ4/e1$d;-><init>(LJ4/e1;Landroid/os/Bundle;)V

    .line 132
    .line 133
    .line 134
    :goto_0
    iput-object p2, p0, LJ4/e1;->o:LJ4/e1$d;

    .line 135
    .line 136
    new-instance p1, LJ4/e1$a;

    .line 137
    .line 138
    invoke-direct {p1, p0, p5}, LJ4/e1$a;-><init>(LJ4/e1;Landroid/os/Looper;)V

    .line 139
    .line 140
    .line 141
    iput-object p1, p0, LJ4/e1;->j:LJ4/e1$a;

    .line 142
    .line 143
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    iput-wide p1, p0, LJ4/e1;->F:J

    .line 149
    .line 150
    iput-wide p1, p0, LJ4/e1;->G:J

    .line 151
    .line 152
    new-instance p1, Landroid/util/SparseArray;

    .line 153
    .line 154
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 155
    .line 156
    .line 157
    iput-object p1, p0, LJ4/e1;->l:Landroid/util/SparseArray;

    .line 158
    .line 159
    return-void
.end method

.method public static A0(LJ4/m4;IIZJJ)LJ4/m4;
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v9, p1

    .line 4
    .line 5
    move/from16 v10, p2

    .line 6
    .line 7
    iget-object v11, v0, LJ4/m4;->j:Lz3/M;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    move v4, v3

    .line 21
    :goto_0
    invoke-virtual {v11}, Lz3/M;->o()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const-wide/16 v6, 0x0

    .line 26
    .line 27
    if-ge v4, v5, :cond_2

    .line 28
    .line 29
    if-lt v4, v9, :cond_0

    .line 30
    .line 31
    if-lt v4, v10, :cond_1

    .line 32
    .line 33
    :cond_0
    new-instance v5, Lz3/M$d;

    .line 34
    .line 35
    invoke-direct {v5}, Lz3/M$d;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v11, v4, v5, v6, v7}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-static {v11, v1, v2}, LJ4/e1;->H0(Lz3/M;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v1, v2}, LJ4/e1;->f(Ljava/util/ArrayList;Ljava/util/ArrayList;)Lz3/M$c;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v2, v0, LJ4/m4;->c:LJ4/u4;

    .line 56
    .line 57
    iget-object v2, v2, LJ4/u4;->a:Lz3/F$d;

    .line 58
    .line 59
    iget v12, v2, Lz3/F$d;->b:I

    .line 60
    .line 61
    new-instance v4, Lz3/M$d;

    .line 62
    .line 63
    invoke-direct {v4}, Lz3/M$d;-><init>()V

    .line 64
    .line 65
    .line 66
    if-lt v12, v9, :cond_3

    .line 67
    .line 68
    if-ge v12, v10, :cond_3

    .line 69
    .line 70
    const/4 v5, 0x1

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    move v5, v3

    .line 73
    :goto_1
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    const/4 v14, -0x1

    .line 78
    if-eqz v8, :cond_4

    .line 79
    .line 80
    move v2, v14

    .line 81
    const/16 v16, 0x1

    .line 82
    .line 83
    goto :goto_8

    .line 84
    :cond_4
    if-eqz v5, :cond_c

    .line 85
    .line 86
    invoke-virtual {v11}, Lz3/M;->o()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    move v8, v12

    .line 91
    :goto_2
    iget-boolean v15, v0, LJ4/m4;->i:Z

    .line 92
    .line 93
    const/16 v16, 0x1

    .line 94
    .line 95
    if-ge v3, v2, :cond_7

    .line 96
    .line 97
    iget v13, v0, LJ4/m4;->h:I

    .line 98
    .line 99
    invoke-virtual {v11, v8, v13, v15}, Lz3/M;->e(IIZ)I

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-ne v8, v14, :cond_5

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    if-lt v8, v9, :cond_8

    .line 107
    .line 108
    if-lt v8, v10, :cond_6

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_7
    :goto_3
    move v8, v14

    .line 115
    :cond_8
    :goto_4
    if-ne v8, v14, :cond_9

    .line 116
    .line 117
    invoke-virtual {v1, v15}, Lz3/M$c;->a(Z)I

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    goto :goto_5

    .line 122
    :cond_9
    if-lt v8, v10, :cond_a

    .line 123
    .line 124
    sub-int v2, v10, v9

    .line 125
    .line 126
    sub-int/2addr v8, v2

    .line 127
    :cond_a
    :goto_5
    invoke-virtual {v1, v8, v4, v6, v7}, Lz3/M$c;->m(ILz3/M$d;J)Lz3/M$d;

    .line 128
    .line 129
    .line 130
    iget v3, v4, Lz3/M$d;->o:I

    .line 131
    .line 132
    :cond_b
    :goto_6
    move v2, v8

    .line 133
    goto :goto_8

    .line 134
    :cond_c
    const/16 v16, 0x1

    .line 135
    .line 136
    iget v3, v2, Lz3/F$d;->e:I

    .line 137
    .line 138
    if-lt v12, v10, :cond_e

    .line 139
    .line 140
    sub-int v2, v10, v9

    .line 141
    .line 142
    sub-int v8, v12, v2

    .line 143
    .line 144
    if-ne v3, v14, :cond_d

    .line 145
    .line 146
    goto :goto_6

    .line 147
    :cond_d
    move v2, v9

    .line 148
    :goto_7
    if-ge v2, v10, :cond_b

    .line 149
    .line 150
    new-instance v4, Lz3/M$d;

    .line 151
    .line 152
    invoke-direct {v4}, Lz3/M$d;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v11, v2, v4}, Lz3/M;->n(ILz3/M$d;)V

    .line 156
    .line 157
    .line 158
    iget v13, v4, Lz3/M$d;->p:I

    .line 159
    .line 160
    iget v4, v4, Lz3/M$d;->o:I

    .line 161
    .line 162
    sub-int/2addr v13, v4

    .line 163
    add-int/lit8 v13, v13, 0x1

    .line 164
    .line 165
    sub-int/2addr v3, v13

    .line 166
    add-int/lit8 v2, v2, 0x1

    .line 167
    .line 168
    goto :goto_7

    .line 169
    :cond_e
    move v2, v12

    .line 170
    :goto_8
    const/4 v13, 0x4

    .line 171
    if-eqz v5, :cond_11

    .line 172
    .line 173
    if-ne v2, v14, :cond_f

    .line 174
    .line 175
    sget-object v2, LJ4/u4;->k:Lz3/F$d;

    .line 176
    .line 177
    sget-object v3, LJ4/u4;->l:LJ4/u4;

    .line 178
    .line 179
    invoke-static {v0, v1, v2, v3, v13}, LJ4/e1;->C0(LJ4/m4;Lz3/M;Lz3/F$d;LJ4/u4;I)LJ4/m4;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    goto/16 :goto_9

    .line 184
    .line 185
    :cond_f
    if-eqz p3, :cond_10

    .line 186
    .line 187
    const/4 v8, 0x4

    .line 188
    move-wide/from16 v4, p4

    .line 189
    .line 190
    move-wide/from16 v6, p6

    .line 191
    .line 192
    invoke-static/range {v0 .. v8}, LJ4/e1;->B0(LJ4/m4;Lz3/M$c;IIJJI)LJ4/m4;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    goto :goto_9

    .line 197
    :cond_10
    new-instance v4, Lz3/M$d;

    .line 198
    .line 199
    invoke-direct {v4}, Lz3/M$d;-><init>()V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v2, v4, v6, v7}, Lz3/M$c;->m(ILz3/M$d;J)Lz3/M$d;

    .line 203
    .line 204
    .line 205
    iget-wide v5, v4, Lz3/M$d;->m:J

    .line 206
    .line 207
    invoke-static {v5, v6}, LC3/d0;->e0(J)J

    .line 208
    .line 209
    .line 210
    move-result-wide v24

    .line 211
    iget-wide v5, v4, Lz3/M$d;->n:J

    .line 212
    .line 213
    invoke-static {v5, v6}, LC3/d0;->e0(J)J

    .line 214
    .line 215
    .line 216
    move-result-wide v5

    .line 217
    new-instance v17, Lz3/F$d;

    .line 218
    .line 219
    iget-object v4, v4, Lz3/M$d;->c:Lz3/w;

    .line 220
    .line 221
    const/16 v18, 0x0

    .line 222
    .line 223
    const/16 v21, 0x0

    .line 224
    .line 225
    const/16 v27, -0x1

    .line 226
    .line 227
    const/16 v28, -0x1

    .line 228
    .line 229
    move-wide/from16 v23, v24

    .line 230
    .line 231
    move-wide/from16 v25, v23

    .line 232
    .line 233
    move/from16 v19, v2

    .line 234
    .line 235
    move/from16 v22, v3

    .line 236
    .line 237
    move-object/from16 v20, v4

    .line 238
    .line 239
    invoke-direct/range {v17 .. v28}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 240
    .line 241
    .line 242
    move-wide/from16 v2, v23

    .line 243
    .line 244
    new-instance v4, LJ4/u4;

    .line 245
    .line 246
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 247
    .line 248
    .line 249
    move-result-wide v20

    .line 250
    invoke-static {v2, v3, v5, v6}, LJ4/k4;->b(JJ)I

    .line 251
    .line 252
    .line 253
    move-result v26

    .line 254
    const-wide v29, -0x7fffffffffffffffL    # -4.9E-324

    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    const/16 v19, 0x0

    .line 260
    .line 261
    const-wide/16 v27, 0x0

    .line 262
    .line 263
    move-wide/from16 v31, v5

    .line 264
    .line 265
    move-wide/from16 v33, v2

    .line 266
    .line 267
    move-wide/from16 v24, v2

    .line 268
    .line 269
    move-wide/from16 v22, v5

    .line 270
    .line 271
    move-object/from16 v18, v17

    .line 272
    .line 273
    move-object/from16 v17, v4

    .line 274
    .line 275
    invoke-direct/range {v17 .. v34}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 276
    .line 277
    .line 278
    move-object/from16 v3, v17

    .line 279
    .line 280
    move-object/from16 v2, v18

    .line 281
    .line 282
    invoke-static {v0, v1, v2, v3, v13}, LJ4/e1;->C0(LJ4/m4;Lz3/M;Lz3/F$d;LJ4/u4;I)LJ4/m4;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    goto :goto_9

    .line 287
    :cond_11
    const/4 v8, 0x4

    .line 288
    move-wide/from16 v4, p4

    .line 289
    .line 290
    move-wide/from16 v6, p6

    .line 291
    .line 292
    invoke-static/range {v0 .. v8}, LJ4/e1;->B0(LJ4/m4;Lz3/M$c;IIJJI)LJ4/m4;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    :goto_9
    iget v1, v0, LJ4/m4;->A:I

    .line 297
    .line 298
    move/from16 v2, v16

    .line 299
    .line 300
    if-eq v1, v2, :cond_12

    .line 301
    .line 302
    if-eq v1, v13, :cond_12

    .line 303
    .line 304
    if-ge v9, v10, :cond_12

    .line 305
    .line 306
    invoke-virtual {v11}, Lz3/M;->o()I

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-ne v10, v1, :cond_12

    .line 311
    .line 312
    if-lt v12, v9, :cond_12

    .line 313
    .line 314
    const/4 v1, 0x0

    .line 315
    invoke-virtual {v0, v13, v1}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    :cond_12
    return-object v0
.end method

.method public static B0(LJ4/m4;Lz3/M$c;IIJJI)LJ4/m4;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Lz3/F$d;

    .line 6
    .line 7
    new-instance v3, Lz3/M$d;

    .line 8
    .line 9
    invoke-direct {v3}, Lz3/M$d;-><init>()V

    .line 10
    .line 11
    .line 12
    const-wide/16 v4, 0x0

    .line 13
    .line 14
    move/from16 v6, p2

    .line 15
    .line 16
    invoke-virtual {v1, v6, v3, v4, v5}, Lz3/M$c;->m(ILz3/M$d;J)Lz3/M$d;

    .line 17
    .line 18
    .line 19
    iget-object v5, v3, Lz3/M$d;->c:Lz3/w;

    .line 20
    .line 21
    iget-object v3, v0, LJ4/m4;->c:LJ4/u4;

    .line 22
    .line 23
    iget-object v3, v3, LJ4/u4;->a:Lz3/F$d;

    .line 24
    .line 25
    iget v12, v3, Lz3/F$d;->h:I

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    iget v13, v3, Lz3/F$d;->i:I

    .line 30
    .line 31
    move/from16 v7, p3

    .line 32
    .line 33
    move-wide/from16 v8, p4

    .line 34
    .line 35
    move-wide/from16 v10, p6

    .line 36
    .line 37
    move-object v3, v4

    .line 38
    move/from16 v4, p2

    .line 39
    .line 40
    invoke-direct/range {v2 .. v13}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 41
    .line 42
    .line 43
    new-instance v3, LJ4/u4;

    .line 44
    .line 45
    iget-object v4, v0, LJ4/m4;->c:LJ4/u4;

    .line 46
    .line 47
    iget-boolean v5, v4, LJ4/u4;->b:Z

    .line 48
    .line 49
    move v7, v5

    .line 50
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 51
    .line 52
    .line 53
    move-result-wide v5

    .line 54
    iget-wide v8, v4, LJ4/u4;->i:J

    .line 55
    .line 56
    iget-wide v10, v4, LJ4/u4;->j:J

    .line 57
    .line 58
    move-wide/from16 v16, v8

    .line 59
    .line 60
    move v9, v7

    .line 61
    iget-wide v7, v4, LJ4/u4;->d:J

    .line 62
    .line 63
    move-wide/from16 v18, v10

    .line 64
    .line 65
    move v11, v9

    .line 66
    iget-wide v9, v4, LJ4/u4;->e:J

    .line 67
    .line 68
    move v12, v11

    .line 69
    iget v11, v4, LJ4/u4;->f:I

    .line 70
    .line 71
    move v14, v12

    .line 72
    iget-wide v12, v4, LJ4/u4;->g:J

    .line 73
    .line 74
    move-object/from16 p2, v2

    .line 75
    .line 76
    move-object/from16 p3, v3

    .line 77
    .line 78
    iget-wide v2, v4, LJ4/u4;->h:J

    .line 79
    .line 80
    move v4, v14

    .line 81
    move-wide v14, v2

    .line 82
    move-object/from16 v3, p2

    .line 83
    .line 84
    move-object/from16 v2, p3

    .line 85
    .line 86
    invoke-direct/range {v2 .. v19}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 87
    .line 88
    .line 89
    move-object v4, v2

    .line 90
    move/from16 v2, p8

    .line 91
    .line 92
    invoke-static {v0, v1, v3, v4, v2}, LJ4/e1;->C0(LJ4/m4;Lz3/M;Lz3/F$d;LJ4/u4;I)LJ4/m4;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0
.end method

.method public static C0(LJ4/m4;Lz3/M;Lz3/F$d;LJ4/u4;I)LJ4/m4;
    .locals 40

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LJ4/m4;->a:Lz3/D;

    .line 4
    .line 5
    iget-object v2, v0, LJ4/m4;->c:LJ4/u4;

    .line 6
    .line 7
    iget-object v4, v2, LJ4/u4;->a:Lz3/F$d;

    .line 8
    .line 9
    invoke-virtual/range {p1 .. p1}, Lz3/M;->p()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    move-object/from16 v3, p3

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    iget-object v2, v3, LJ4/u4;->a:Lz3/F$d;

    .line 18
    .line 19
    iget v2, v2, Lz3/F$d;->b:I

    .line 20
    .line 21
    invoke-virtual/range {p1 .. p1}, Lz3/M;->o()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-ge v2, v5, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 31
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 32
    .line 33
    .line 34
    new-instance v2, LJ4/m4;

    .line 35
    .line 36
    iget-object v5, v0, LJ4/m4;->F:Lz3/Q;

    .line 37
    .line 38
    iget-object v6, v0, LJ4/m4;->G:Lz3/P;

    .line 39
    .line 40
    move-object v7, v2

    .line 41
    iget v2, v0, LJ4/m4;->b:I

    .line 42
    .line 43
    move-object v8, v7

    .line 44
    iget-object v7, v0, LJ4/m4;->g:Lz3/E;

    .line 45
    .line 46
    move-object v9, v8

    .line 47
    iget v8, v0, LJ4/m4;->h:I

    .line 48
    .line 49
    move-object v10, v9

    .line 50
    iget-boolean v9, v0, LJ4/m4;->i:Z

    .line 51
    .line 52
    move-object v11, v10

    .line 53
    iget-object v10, v0, LJ4/m4;->l:Lz3/W;

    .line 54
    .line 55
    iget v12, v0, LJ4/m4;->k:I

    .line 56
    .line 57
    iget-object v13, v0, LJ4/m4;->m:Lz3/y;

    .line 58
    .line 59
    iget v14, v0, LJ4/m4;->n:F

    .line 60
    .line 61
    iget v15, v0, LJ4/m4;->o:F

    .line 62
    .line 63
    move-object/from16 v16, v1

    .line 64
    .line 65
    iget-object v1, v0, LJ4/m4;->q:Lz3/f;

    .line 66
    .line 67
    move-object/from16 v17, v1

    .line 68
    .line 69
    iget v1, v0, LJ4/m4;->p:I

    .line 70
    .line 71
    move/from16 v18, v1

    .line 72
    .line 73
    iget-object v1, v0, LJ4/m4;->r:LB3/c;

    .line 74
    .line 75
    move-object/from16 v19, v1

    .line 76
    .line 77
    iget-object v1, v0, LJ4/m4;->s:Lz3/o;

    .line 78
    .line 79
    move-object/from16 v20, v1

    .line 80
    .line 81
    iget v1, v0, LJ4/m4;->t:I

    .line 82
    .line 83
    move/from16 v21, v1

    .line 84
    .line 85
    iget-boolean v1, v0, LJ4/m4;->u:Z

    .line 86
    .line 87
    move/from16 v22, v1

    .line 88
    .line 89
    iget-boolean v1, v0, LJ4/m4;->v:Z

    .line 90
    .line 91
    move/from16 v23, v1

    .line 92
    .line 93
    iget v1, v0, LJ4/m4;->w:I

    .line 94
    .line 95
    move/from16 v24, v1

    .line 96
    .line 97
    iget v1, v0, LJ4/m4;->z:I

    .line 98
    .line 99
    move/from16 v25, v1

    .line 100
    .line 101
    iget v1, v0, LJ4/m4;->A:I

    .line 102
    .line 103
    move/from16 v26, v1

    .line 104
    .line 105
    iget-boolean v1, v0, LJ4/m4;->x:Z

    .line 106
    .line 107
    move/from16 v27, v1

    .line 108
    .line 109
    iget-boolean v1, v0, LJ4/m4;->y:Z

    .line 110
    .line 111
    move/from16 v28, v1

    .line 112
    .line 113
    iget-object v1, v0, LJ4/m4;->B:Lz3/y;

    .line 114
    .line 115
    move-object/from16 v30, v1

    .line 116
    .line 117
    move/from16 v29, v2

    .line 118
    .line 119
    iget-wide v1, v0, LJ4/m4;->C:J

    .line 120
    .line 121
    move-wide/from16 v31, v1

    .line 122
    .line 123
    iget-wide v1, v0, LJ4/m4;->D:J

    .line 124
    .line 125
    move-wide/from16 v33, v1

    .line 126
    .line 127
    iget-wide v0, v0, LJ4/m4;->E:J

    .line 128
    .line 129
    move-object/from16 v35, v5

    .line 130
    .line 131
    move-object/from16 v36, v6

    .line 132
    .line 133
    move/from16 v2, v29

    .line 134
    .line 135
    move-object/from16 v5, p2

    .line 136
    .line 137
    move/from16 v6, p4

    .line 138
    .line 139
    move-object/from16 v37, v11

    .line 140
    .line 141
    move-object/from16 v11, p1

    .line 142
    .line 143
    move-wide/from16 v38, v0

    .line 144
    .line 145
    move-object/from16 v0, v37

    .line 146
    .line 147
    move-object/from16 v1, v16

    .line 148
    .line 149
    move-object/from16 v16, v17

    .line 150
    .line 151
    move/from16 v17, v18

    .line 152
    .line 153
    move-object/from16 v18, v19

    .line 154
    .line 155
    move-object/from16 v19, v20

    .line 156
    .line 157
    move/from16 v20, v21

    .line 158
    .line 159
    move/from16 v21, v22

    .line 160
    .line 161
    move/from16 v22, v23

    .line 162
    .line 163
    move/from16 v23, v24

    .line 164
    .line 165
    move/from16 v24, v25

    .line 166
    .line 167
    move/from16 v25, v26

    .line 168
    .line 169
    move/from16 v26, v27

    .line 170
    .line 171
    move/from16 v27, v28

    .line 172
    .line 173
    move-object/from16 v28, v30

    .line 174
    .line 175
    move-wide/from16 v29, v31

    .line 176
    .line 177
    move-wide/from16 v31, v33

    .line 178
    .line 179
    move-wide/from16 v33, v38

    .line 180
    .line 181
    invoke-direct/range {v0 .. v36}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 182
    .line 183
    .line 184
    move-object v11, v0

    .line 185
    return-object v11
.end method

.method public static H0(Lz3/M;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    move v4, v0

    .line 3
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-ge v4, v1, :cond_3

    .line 8
    .line 9
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lz3/M$d;

    .line 14
    .line 15
    iget v2, v1, Lz3/M$d;->o:I

    .line 16
    .line 17
    iget v3, v1, Lz3/M$d;->p:I

    .line 18
    .line 19
    const/4 v5, -0x1

    .line 20
    if-eq v2, v5, :cond_1

    .line 21
    .line 22
    if-ne v3, v5, :cond_0

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    iput v5, v1, Lz3/M$d;->o:I

    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    sub-int v6, v3, v2

    .line 36
    .line 37
    add-int/2addr v6, v5

    .line 38
    iput v6, v1, Lz3/M$d;->p:I

    .line 39
    .line 40
    :goto_1
    if-gt v2, v3, :cond_2

    .line 41
    .line 42
    new-instance v1, Lz3/M$b;

    .line 43
    .line 44
    invoke-direct {v1}, Lz3/M$b;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v2, v1, v0}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 48
    .line 49
    .line 50
    iput v4, v1, Lz3/M$b;->c:I

    .line 51
    .line 52
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    :goto_2
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    iput v2, v1, Lz3/M$d;->o:I

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    iput v2, v1, Lz3/M$d;->p:I

    .line 69
    .line 70
    new-instance v1, Lz3/M$b;

    .line 71
    .line 72
    invoke-direct {v1}, Lz3/M$b;-><init>()V

    .line 73
    .line 74
    .line 75
    sget-object v9, Lz3/a;->f:Lz3/a;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    const/4 v10, 0x1

    .line 79
    const/4 v2, 0x0

    .line 80
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    const-wide/16 v7, 0x0

    .line 86
    .line 87
    invoke-virtual/range {v1 .. v10}, Lz3/M$b;->i(Ljava/lang/Object;Ljava/lang/Object;IJJLz3/a;Z)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    return-void
.end method

.method public static K0(LUf/l0;Ljava/util/List;Landroid/os/Bundle;LJ4/s4;Lz3/F$a;I)LUf/l0;
    .locals 2

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p3, p4}, LJ4/f;->g(Ljava/util/List;LJ4/s4;Lz3/F$a;)LUf/l0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p1, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 p3, 0x0

    .line 19
    const/4 v0, 0x1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x6

    .line 23
    const/4 v1, 0x7

    .line 24
    filled-new-array {p1, v1}, [I

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v1, p4, Lz3/F$a;->a:Lz3/q;

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Lz3/q;->a([I)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    move p1, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move p1, p3

    .line 39
    :goto_0
    const-string v1, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 40
    .line 41
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-nez p2, :cond_2

    .line 46
    .line 47
    const/16 p2, 0x8

    .line 48
    .line 49
    const/16 v1, 0x9

    .line 50
    .line 51
    filled-new-array {p2, v1}, [I

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    iget-object p4, p4, Lz3/F$a;->a:Lz3/q;

    .line 56
    .line 57
    invoke-virtual {p4, p2}, Lz3/q;->a([I)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-nez p2, :cond_2

    .line 62
    .line 63
    move p3, v0

    .line 64
    :cond_2
    invoke-static {p0, p1, p3, p5}, LJ4/f;->j(Ljava/util/List;ZZI)LUf/l0;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public static L0(Ljava/util/List;Ljava/util/List;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p3, p4}, LJ4/f;->k(Ljava/util/List;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    invoke-static {p0, p2, p3}, LJ4/f;->g(Ljava/util/List;LJ4/s4;Lz3/F$a;)LUf/l0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static f(Ljava/util/ArrayList;Ljava/util/ArrayList;)Lz3/M$c;
    .locals 4

    .line 1
    new-instance v0, Lz3/M$c;

    .line 2
    .line 3
    new-instance v1, LUf/E$a;

    .line 4
    .line 5
    invoke-direct {v1}, LUf/E$a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, p0}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, LUf/E$a;

    .line 16
    .line 17
    invoke-direct {v2}, LUf/E$a;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p1}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, LUf/E$a;->g()LUf/l0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    sget-object v2, LJ4/k4;->a:LK4/g$b;

    .line 32
    .line 33
    new-array v2, p0, [I

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    :goto_0
    if-ge v3, p0, :cond_0

    .line 37
    .line 38
    aput v3, v2, v3

    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-direct {v0, v1, p1, v2}, Lz3/M$c;-><init>(LUf/l0;LUf/l0;[I)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public static s0(LJ4/m4;)I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/u4;->a:Lz3/F$d;

    .line 4
    .line 5
    iget p0, p0, Lz3/F$d;->b:I

    .line 6
    .line 7
    return p0
.end method

.method public static z0(LJ4/m4;ILjava/util/List;JJ)LJ4/m4;
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/m4;",
            "I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;JJ)",
            "LJ4/m4;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LJ4/m4;->j:Lz3/M;

    .line 6
    .line 7
    new-instance v3, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v4, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    move v6, v5

    .line 19
    :goto_0
    invoke-virtual {v2}, Lz3/M;->o()I

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    if-ge v6, v7, :cond_0

    .line 24
    .line 25
    new-instance v7, Lz3/M$d;

    .line 26
    .line 27
    invoke-direct {v7}, Lz3/M$d;-><init>()V

    .line 28
    .line 29
    .line 30
    const-wide/16 v8, 0x0

    .line 31
    .line 32
    invoke-virtual {v2, v6, v7, v8, v9}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    add-int/lit8 v6, v6, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v6, v5

    .line 43
    :goto_1
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-ge v6, v7, :cond_1

    .line 48
    .line 49
    add-int v7, v6, v1

    .line 50
    .line 51
    move-object/from16 v8, p2

    .line 52
    .line 53
    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    move-object v12, v9

    .line 58
    check-cast v12, Lz3/w;

    .line 59
    .line 60
    new-instance v10, Lz3/M$d;

    .line 61
    .line 62
    invoke-direct {v10}, Lz3/M$d;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    const/16 v28, -0x1

    .line 70
    .line 71
    const-wide/16 v29, 0x0

    .line 72
    .line 73
    const/4 v13, 0x0

    .line 74
    const-wide/16 v14, 0x0

    .line 75
    .line 76
    const-wide/16 v16, 0x0

    .line 77
    .line 78
    const-wide/16 v18, 0x0

    .line 79
    .line 80
    const/16 v20, 0x1

    .line 81
    .line 82
    const/16 v21, 0x0

    .line 83
    .line 84
    const/16 v22, 0x0

    .line 85
    .line 86
    const-wide/16 v23, 0x0

    .line 87
    .line 88
    const-wide v25, -0x7fffffffffffffffL    # -4.9E-324

    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    const/16 v27, -0x1

    .line 94
    .line 95
    invoke-virtual/range {v10 .. v30}, Lz3/M$d;->b(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJ)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3, v7, v10}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    add-int/lit8 v6, v6, 0x1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    move-object/from16 v8, p2

    .line 105
    .line 106
    invoke-static {v2, v3, v4}, LJ4/e1;->H0(Lz3/M;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v3, v4}, LJ4/e1;->f(Ljava/util/ArrayList;Ljava/util/ArrayList;)Lz3/M$c;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    iget-object v3, v0, LJ4/m4;->j:Lz3/M;

    .line 114
    .line 115
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_2

    .line 120
    .line 121
    move v3, v5

    .line 122
    goto :goto_4

    .line 123
    :cond_2
    iget-object v3, v0, LJ4/m4;->c:LJ4/u4;

    .line 124
    .line 125
    iget-object v4, v3, LJ4/u4;->a:Lz3/F$d;

    .line 126
    .line 127
    iget v4, v4, Lz3/F$d;->b:I

    .line 128
    .line 129
    if-lt v4, v1, :cond_3

    .line 130
    .line 131
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    add-int/2addr v5, v4

    .line 136
    goto :goto_2

    .line 137
    :cond_3
    move v5, v4

    .line 138
    :goto_2
    iget-object v3, v3, LJ4/u4;->a:Lz3/F$d;

    .line 139
    .line 140
    iget v3, v3, Lz3/F$d;->e:I

    .line 141
    .line 142
    if-lt v3, v1, :cond_4

    .line 143
    .line 144
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    add-int/2addr v1, v3

    .line 149
    goto :goto_3

    .line 150
    :cond_4
    move v1, v3

    .line 151
    :goto_3
    move v3, v1

    .line 152
    :goto_4
    const/4 v8, 0x5

    .line 153
    move-wide/from16 v6, p5

    .line 154
    .line 155
    move-object v1, v2

    .line 156
    move v2, v5

    .line 157
    move-wide/from16 v4, p3

    .line 158
    .line 159
    invoke-static/range {v0 .. v8}, LJ4/e1;->B0(LJ4/m4;Lz3/M$c;IIJJI)LJ4/m4;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    return-object v0
.end method


# virtual methods
.method public final A()Lz3/Q;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->F:Lz3/Q;

    .line 4
    .line 5
    return-object p0
.end method

.method public final B()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/e1;->u0()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final C()LB3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->r:LB3/c;

    .line 4
    .line 5
    return-object p0
.end method

.method public final D(Z)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/l0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/l0;-><init>(Ljava/lang/Object;Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-boolean v1, v0, LJ4/m4;->u:Z

    .line 21
    .line 22
    if-eq v1, p1, :cond_1

    .line 23
    .line 24
    iget v1, v0, LJ4/m4;->t:I

    .line 25
    .line 26
    invoke-virtual {v0, v1, p1}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 31
    .line 32
    new-instance v0, LJ4/n0;

    .line 33
    .line 34
    invoke-direct {v0, p0, p1}, LJ4/n0;-><init>(LJ4/e1;Z)V

    .line 35
    .line 36
    .line 37
    const/16 p1, 0x1e

    .line 38
    .line 39
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LC3/w;->b()V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final D0(III)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 6
    .line 7
    iget-object v2, v2, LJ4/m4;->j:Lz3/M;

    .line 8
    .line 9
    invoke-virtual {v2}, Lz3/M;->o()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    move/from16 v4, p2

    .line 14
    .line 15
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    sub-int v5, v4, v1

    .line 20
    .line 21
    sub-int v6, v3, v5

    .line 22
    .line 23
    move/from16 v7, p3

    .line 24
    .line 25
    invoke-static {v7, v6}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-ge v1, v3, :cond_5

    .line 30
    .line 31
    if-eq v1, v4, :cond_5

    .line 32
    .line 33
    if-ne v1, v6, :cond_0

    .line 34
    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_0
    new-instance v7, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v8, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    move v10, v9

    .line 49
    :goto_0
    const-wide/16 v11, 0x0

    .line 50
    .line 51
    if-ge v10, v3, :cond_1

    .line 52
    .line 53
    new-instance v13, Lz3/M$d;

    .line 54
    .line 55
    invoke-direct {v13}, Lz3/M$d;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v10, v13, v11, v12}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 59
    .line 60
    .line 61
    move-result-object v11

    .line 62
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    add-int/lit8 v10, v10, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-static {v1, v4, v6, v7}, LC3/d0;->M(IIILjava/util/ArrayList;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v2, v7, v8}, LJ4/e1;->H0(Lz3/M;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v7, v8}, LJ4/e1;->f(Ljava/util/ArrayList;Ljava/util/ArrayList;)Lz3/M$c;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-nez v7, :cond_5

    .line 83
    .line 84
    iget-object v7, v0, LJ4/e1;->q:LJ4/m4;

    .line 85
    .line 86
    invoke-static {v7}, LJ4/e1;->s0(LJ4/m4;)I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-lt v7, v1, :cond_2

    .line 91
    .line 92
    if-ge v7, v4, :cond_2

    .line 93
    .line 94
    sub-int v1, v7, v1

    .line 95
    .line 96
    add-int/2addr v1, v6

    .line 97
    :goto_1
    move v13, v1

    .line 98
    goto :goto_2

    .line 99
    :cond_2
    if-gt v4, v7, :cond_3

    .line 100
    .line 101
    if-le v6, v7, :cond_3

    .line 102
    .line 103
    sub-int v1, v7, v5

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    if-le v4, v7, :cond_4

    .line 107
    .line 108
    if-gt v6, v7, :cond_4

    .line 109
    .line 110
    add-int v1, v7, v5

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    move v13, v7

    .line 114
    :goto_2
    new-instance v1, Lz3/M$d;

    .line 115
    .line 116
    invoke-direct {v1}, Lz3/M$d;-><init>()V

    .line 117
    .line 118
    .line 119
    iget-object v4, v0, LJ4/e1;->q:LJ4/m4;

    .line 120
    .line 121
    iget-object v4, v4, LJ4/m4;->c:LJ4/u4;

    .line 122
    .line 123
    iget-object v4, v4, LJ4/u4;->a:Lz3/F$d;

    .line 124
    .line 125
    iget v4, v4, Lz3/F$d;->e:I

    .line 126
    .line 127
    invoke-virtual {v2, v7, v1, v11, v12}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    iget v2, v2, Lz3/M$d;->o:I

    .line 132
    .line 133
    sub-int/2addr v4, v2

    .line 134
    invoke-virtual {v3, v13, v1, v11, v12}, Lz3/M$c;->m(ILz3/M$d;J)Lz3/M$d;

    .line 135
    .line 136
    .line 137
    iget v1, v1, Lz3/M$d;->o:I

    .line 138
    .line 139
    add-int v14, v1, v4

    .line 140
    .line 141
    iget-object v11, v0, LJ4/e1;->q:LJ4/m4;

    .line 142
    .line 143
    invoke-virtual {v0}, LJ4/e1;->getCurrentPosition()J

    .line 144
    .line 145
    .line 146
    move-result-wide v15

    .line 147
    invoke-virtual {v0}, LJ4/e1;->getContentPosition()J

    .line 148
    .line 149
    .line 150
    move-result-wide v17

    .line 151
    const/16 v19, 0x5

    .line 152
    .line 153
    move-object v12, v3

    .line 154
    invoke-static/range {v11 .. v19}, LJ4/e1;->B0(LJ4/m4;Lz3/M$c;IIJJI)LJ4/m4;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    const/4 v5, 0x0

    .line 163
    const/4 v3, 0x0

    .line 164
    const/4 v4, 0x0

    .line 165
    invoke-virtual/range {v0 .. v5}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 166
    .line 167
    .line 168
    :cond_5
    :goto_3
    return-void
.end method

.method public final E(Lz3/y;)V
    .locals 2

    .line 1
    const/16 v0, 0x13

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/Q;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/Q;-><init>(LJ4/e1;Lz3/y;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v0, v0, LJ4/m4;->m:Lz3/y;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lz3/y;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LJ4/m4;->g(Lz3/y;)LJ4/m4;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 35
    .line 36
    new-instance v0, LJ4/S;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {v0, p1, v1}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    const/16 p1, 0xf

    .line 43
    .line 44
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 45
    .line 46
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, LC3/w;->b()V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public final E0(LJ4/m4;LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 1

    .line 1
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance v0, LJ4/E0;

    .line 6
    .line 7
    invoke-direct {v0, p2, p3}, LJ4/E0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-virtual {p0, p3, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    if-eqz p5, :cond_1

    .line 15
    .line 16
    new-instance p3, LJ4/P;

    .line 17
    .line 18
    invoke-direct {p3, p2, p5}, LJ4/P;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    const/16 p5, 0xb

    .line 22
    .line 23
    invoke-virtual {p0, p5, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-virtual {p2}, LJ4/m4;->s()Lz3/w;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    if-eqz p6, :cond_2

    .line 31
    .line 32
    new-instance p5, LJ4/O0;

    .line 33
    .line 34
    invoke-direct {p5, p3, p6}, LJ4/O0;-><init>(Lz3/w;Ljava/lang/Integer;)V

    .line 35
    .line 36
    .line 37
    const/4 p3, 0x1

    .line 38
    invoke-virtual {p0, p3, p5}, LC3/w;->c(ILC3/w$a;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object p3, p1, LJ4/m4;->a:Lz3/D;

    .line 42
    .line 43
    iget-object p5, p2, LJ4/m4;->a:Lz3/D;

    .line 44
    .line 45
    if-eq p3, p5, :cond_4

    .line 46
    .line 47
    if-eqz p3, :cond_3

    .line 48
    .line 49
    invoke-virtual {p3, p5}, Lz3/D;->a(Lz3/D;)Z

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    if-eqz p3, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    new-instance p3, LG8/p;

    .line 57
    .line 58
    const/4 p6, 0x1

    .line 59
    invoke-direct {p3, p5, p6}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    const/16 p6, 0xa

    .line 63
    .line 64
    invoke-virtual {p0, p6, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 65
    .line 66
    .line 67
    if-eqz p5, :cond_4

    .line 68
    .line 69
    new-instance p3, LJ4/P0;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-direct {p3, p5, v0}, LJ4/P0;-><init>(Ljava/lang/Object;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, p6, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    :goto_0
    iget-object p3, p1, LJ4/m4;->F:Lz3/Q;

    .line 79
    .line 80
    iget-object p5, p2, LJ4/m4;->F:Lz3/Q;

    .line 81
    .line 82
    invoke-virtual {p3, p5}, Lz3/Q;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    if-nez p3, :cond_5

    .line 87
    .line 88
    new-instance p3, LG8/r;

    .line 89
    .line 90
    const/4 p5, 0x3

    .line 91
    invoke-direct {p3, p2, p5}, LG8/r;-><init>(Ljava/lang/Object;I)V

    .line 92
    .line 93
    .line 94
    const/4 p5, 0x2

    .line 95
    invoke-virtual {p0, p5, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 96
    .line 97
    .line 98
    :cond_5
    iget-object p3, p1, LJ4/m4;->B:Lz3/y;

    .line 99
    .line 100
    iget-object p5, p2, LJ4/m4;->B:Lz3/y;

    .line 101
    .line 102
    invoke-virtual {p3, p5}, Lz3/y;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    if-nez p3, :cond_6

    .line 107
    .line 108
    new-instance p3, LEa/m;

    .line 109
    .line 110
    const/4 p5, 0x4

    .line 111
    invoke-direct {p3, p2, p5}, LEa/m;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    const/16 p5, 0xe

    .line 115
    .line 116
    invoke-virtual {p0, p5, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    iget-boolean p3, p1, LJ4/m4;->y:Z

    .line 120
    .line 121
    iget-boolean p5, p2, LJ4/m4;->y:Z

    .line 122
    .line 123
    if-eq p3, p5, :cond_7

    .line 124
    .line 125
    new-instance p3, LG8/s;

    .line 126
    .line 127
    const/4 p5, 0x2

    .line 128
    invoke-direct {p3, p2, p5}, LG8/s;-><init>(Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    const/4 p5, 0x3

    .line 132
    invoke-virtual {p0, p5, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 133
    .line 134
    .line 135
    :cond_7
    iget p3, p1, LJ4/m4;->A:I

    .line 136
    .line 137
    iget p5, p2, LJ4/m4;->A:I

    .line 138
    .line 139
    if-eq p3, p5, :cond_8

    .line 140
    .line 141
    new-instance p3, LG8/t;

    .line 142
    .line 143
    const/4 p5, 0x5

    .line 144
    invoke-direct {p3, p2, p5}, LG8/t;-><init>(Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    const/4 p5, 0x4

    .line 148
    invoke-virtual {p0, p5, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 149
    .line 150
    .line 151
    :cond_8
    if-eqz p4, :cond_9

    .line 152
    .line 153
    new-instance p3, LJ4/Q0;

    .line 154
    .line 155
    invoke-direct {p3, p2, p4}, LJ4/Q0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    const/4 p4, 0x5

    .line 159
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 160
    .line 161
    .line 162
    :cond_9
    iget p3, p1, LJ4/m4;->z:I

    .line 163
    .line 164
    iget p4, p2, LJ4/m4;->z:I

    .line 165
    .line 166
    if-eq p3, p4, :cond_a

    .line 167
    .line 168
    new-instance p3, LJ4/F0;

    .line 169
    .line 170
    invoke-direct {p3, p2}, LJ4/F0;-><init>(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    const/4 p4, 0x6

    .line 174
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 175
    .line 176
    .line 177
    :cond_a
    iget-boolean p3, p1, LJ4/m4;->x:Z

    .line 178
    .line 179
    iget-boolean p4, p2, LJ4/m4;->x:Z

    .line 180
    .line 181
    if-eq p3, p4, :cond_b

    .line 182
    .line 183
    new-instance p3, LJ4/G0;

    .line 184
    .line 185
    const/4 p4, 0x0

    .line 186
    invoke-direct {p3, p2, p4}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 187
    .line 188
    .line 189
    const/4 p4, 0x7

    .line 190
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 191
    .line 192
    .line 193
    :cond_b
    iget-object p3, p1, LJ4/m4;->g:Lz3/E;

    .line 194
    .line 195
    iget-object p4, p2, LJ4/m4;->g:Lz3/E;

    .line 196
    .line 197
    invoke-virtual {p3, p4}, Lz3/E;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    if-nez p3, :cond_c

    .line 202
    .line 203
    new-instance p3, LJ4/H0;

    .line 204
    .line 205
    invoke-direct {p3, p2}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    const/16 p4, 0xc

    .line 209
    .line 210
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 211
    .line 212
    .line 213
    :cond_c
    iget p3, p1, LJ4/m4;->h:I

    .line 214
    .line 215
    iget p4, p2, LJ4/m4;->h:I

    .line 216
    .line 217
    if-eq p3, p4, :cond_d

    .line 218
    .line 219
    new-instance p3, LFd/b;

    .line 220
    .line 221
    const/4 p4, 0x1

    .line 222
    invoke-direct {p3, p2, p4}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 223
    .line 224
    .line 225
    const/16 p4, 0x8

    .line 226
    .line 227
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 228
    .line 229
    .line 230
    :cond_d
    iget-boolean p3, p1, LJ4/m4;->i:Z

    .line 231
    .line 232
    iget-boolean p4, p2, LJ4/m4;->i:Z

    .line 233
    .line 234
    if-eq p3, p4, :cond_e

    .line 235
    .line 236
    new-instance p3, LJ4/I0;

    .line 237
    .line 238
    invoke-direct {p3, p2}, LJ4/I0;-><init>(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    const/16 p4, 0x9

    .line 242
    .line 243
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 244
    .line 245
    .line 246
    :cond_e
    iget-object p3, p1, LJ4/m4;->m:Lz3/y;

    .line 247
    .line 248
    iget-object p4, p2, LJ4/m4;->m:Lz3/y;

    .line 249
    .line 250
    invoke-virtual {p3, p4}, Lz3/y;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result p3

    .line 254
    if-nez p3, :cond_f

    .line 255
    .line 256
    new-instance p3, LJ3/g;

    .line 257
    .line 258
    const/4 p4, 0x1

    .line 259
    invoke-direct {p3, p2, p4}, LJ3/g;-><init>(Ljava/lang/Object;I)V

    .line 260
    .line 261
    .line 262
    const/16 p4, 0xf

    .line 263
    .line 264
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 265
    .line 266
    .line 267
    :cond_f
    iget p3, p1, LJ4/m4;->n:F

    .line 268
    .line 269
    iget p4, p2, LJ4/m4;->n:F

    .line 270
    .line 271
    cmpl-float p3, p3, p4

    .line 272
    .line 273
    if-eqz p3, :cond_10

    .line 274
    .line 275
    new-instance p3, LJ4/K;

    .line 276
    .line 277
    const/4 p4, 0x1

    .line 278
    invoke-direct {p3, p2, p4}, LJ4/K;-><init>(Ljava/lang/Object;I)V

    .line 279
    .line 280
    .line 281
    const/16 p4, 0x16

    .line 282
    .line 283
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 284
    .line 285
    .line 286
    :cond_10
    iget-object p3, p1, LJ4/m4;->q:Lz3/f;

    .line 287
    .line 288
    iget-object p4, p2, LJ4/m4;->q:Lz3/f;

    .line 289
    .line 290
    invoke-virtual {p3, p4}, Lz3/f;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result p3

    .line 294
    if-nez p3, :cond_11

    .line 295
    .line 296
    new-instance p3, LJ4/K0;

    .line 297
    .line 298
    invoke-direct {p3, p2}, LJ4/K0;-><init>(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    const/16 p4, 0x14

    .line 302
    .line 303
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 304
    .line 305
    .line 306
    :cond_11
    iget p3, p1, LJ4/m4;->p:I

    .line 307
    .line 308
    iget p4, p2, LJ4/m4;->p:I

    .line 309
    .line 310
    if-eq p3, p4, :cond_12

    .line 311
    .line 312
    new-instance p3, LJ4/L0;

    .line 313
    .line 314
    invoke-direct {p3, p2}, LJ4/L0;-><init>(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    const/16 p4, 0x15

    .line 318
    .line 319
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 320
    .line 321
    .line 322
    :cond_12
    iget-object p3, p1, LJ4/m4;->r:LB3/c;

    .line 323
    .line 324
    iget-object p3, p3, LB3/c;->a:LUf/l0;

    .line 325
    .line 326
    iget-object p4, p2, LJ4/m4;->r:LB3/c;

    .line 327
    .line 328
    iget-object p4, p4, LB3/c;->a:LUf/l0;

    .line 329
    .line 330
    invoke-virtual {p3, p4}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result p3

    .line 334
    if-nez p3, :cond_13

    .line 335
    .line 336
    new-instance p3, LJ4/M0;

    .line 337
    .line 338
    invoke-direct {p3, p2}, LJ4/M0;-><init>(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    const/16 p4, 0x1b

    .line 342
    .line 343
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 344
    .line 345
    .line 346
    new-instance p3, LJ3/n;

    .line 347
    .line 348
    const/4 p5, 0x2

    .line 349
    invoke-direct {p3, p2, p5}, LJ3/n;-><init>(Ljava/lang/Object;I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 353
    .line 354
    .line 355
    :cond_13
    iget-object p3, p1, LJ4/m4;->s:Lz3/o;

    .line 356
    .line 357
    iget-object p4, p2, LJ4/m4;->s:Lz3/o;

    .line 358
    .line 359
    invoke-virtual {p3, p4}, Lz3/o;->equals(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result p3

    .line 363
    if-nez p3, :cond_14

    .line 364
    .line 365
    new-instance p3, LG8/g;

    .line 366
    .line 367
    const/4 p4, 0x1

    .line 368
    invoke-direct {p3, p2, p4}, LG8/g;-><init>(Ljava/lang/Object;I)V

    .line 369
    .line 370
    .line 371
    const/16 p4, 0x1d

    .line 372
    .line 373
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 374
    .line 375
    .line 376
    :cond_14
    iget p3, p1, LJ4/m4;->t:I

    .line 377
    .line 378
    iget p4, p2, LJ4/m4;->t:I

    .line 379
    .line 380
    if-ne p3, p4, :cond_15

    .line 381
    .line 382
    iget-boolean p3, p1, LJ4/m4;->u:Z

    .line 383
    .line 384
    iget-boolean p4, p2, LJ4/m4;->u:Z

    .line 385
    .line 386
    if-eq p3, p4, :cond_16

    .line 387
    .line 388
    :cond_15
    new-instance p3, LJ4/S;

    .line 389
    .line 390
    const/4 p4, 0x1

    .line 391
    invoke-direct {p3, p2, p4}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 392
    .line 393
    .line 394
    const/16 p4, 0x1e

    .line 395
    .line 396
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 397
    .line 398
    .line 399
    :cond_16
    iget-object p3, p1, LJ4/m4;->l:Lz3/W;

    .line 400
    .line 401
    iget-object p4, p2, LJ4/m4;->l:Lz3/W;

    .line 402
    .line 403
    invoke-virtual {p3, p4}, Lz3/W;->equals(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result p3

    .line 407
    if-nez p3, :cond_17

    .line 408
    .line 409
    new-instance p3, LG8/i;

    .line 410
    .line 411
    const/4 p4, 0x1

    .line 412
    invoke-direct {p3, p2, p4}, LG8/i;-><init>(Ljava/lang/Object;I)V

    .line 413
    .line 414
    .line 415
    const/16 p4, 0x19

    .line 416
    .line 417
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 418
    .line 419
    .line 420
    :cond_17
    iget-wide p3, p1, LJ4/m4;->C:J

    .line 421
    .line 422
    iget-wide p5, p2, LJ4/m4;->C:J

    .line 423
    .line 424
    cmp-long p3, p3, p5

    .line 425
    .line 426
    if-eqz p3, :cond_18

    .line 427
    .line 428
    new-instance p3, LJ4/U;

    .line 429
    .line 430
    invoke-direct {p3, p2}, LJ4/U;-><init>(Ljava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    const/16 p4, 0x10

    .line 434
    .line 435
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 436
    .line 437
    .line 438
    :cond_18
    iget-wide p3, p1, LJ4/m4;->D:J

    .line 439
    .line 440
    iget-wide p5, p2, LJ4/m4;->D:J

    .line 441
    .line 442
    cmp-long p3, p3, p5

    .line 443
    .line 444
    if-eqz p3, :cond_19

    .line 445
    .line 446
    new-instance p3, LG8/k;

    .line 447
    .line 448
    invoke-direct {p3, p2}, LG8/k;-><init>(Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    const/16 p4, 0x11

    .line 452
    .line 453
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 454
    .line 455
    .line 456
    :cond_19
    iget-wide p3, p1, LJ4/m4;->E:J

    .line 457
    .line 458
    iget-wide p5, p2, LJ4/m4;->E:J

    .line 459
    .line 460
    cmp-long p3, p3, p5

    .line 461
    .line 462
    if-eqz p3, :cond_1a

    .line 463
    .line 464
    new-instance p3, LJ4/N0;

    .line 465
    .line 466
    const/4 p4, 0x0

    .line 467
    invoke-direct {p3, p2, p4}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 468
    .line 469
    .line 470
    const/16 p4, 0x12

    .line 471
    .line 472
    invoke-virtual {p0, p4, p3}, LC3/w;->c(ILC3/w$a;)V

    .line 473
    .line 474
    .line 475
    :cond_1a
    iget-object p1, p1, LJ4/m4;->G:Lz3/P;

    .line 476
    .line 477
    iget-object p3, p2, LJ4/m4;->G:Lz3/P;

    .line 478
    .line 479
    invoke-virtual {p1, p3}, Lz3/P;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result p1

    .line 483
    if-nez p1, :cond_1b

    .line 484
    .line 485
    new-instance p1, LJ4/Y;

    .line 486
    .line 487
    const/4 p3, 0x1

    .line 488
    invoke-direct {p1, p2, p3}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    .line 489
    .line 490
    .line 491
    const/16 p2, 0x13

    .line 492
    .line 493
    invoke-virtual {p0, p2, p1}, LC3/w;->c(ILC3/w$a;)V

    .line 494
    .line 495
    .line 496
    :cond_1b
    invoke-virtual {p0}, LC3/w;->b()V

    .line 497
    .line 498
    .line 499
    return-void
.end method

.method public final F()V
    .locals 3

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LI3/J;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, v1}, LI3/J;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 20
    .line 21
    iget v1, v0, LJ4/m4;->n:F

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    cmpl-float v1, v1, v2

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, v2}, LJ4/m4;->p(F)LJ4/m4;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 33
    .line 34
    new-instance v0, LG4/I;

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    invoke-direct {v0, v1}, LG4/I;-><init>(I)V

    .line 38
    .line 39
    .line 40
    const/16 v1, 0x16

    .line 41
    .line 42
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 43
    .line 44
    invoke-virtual {p0, v1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LC3/w;->b()V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    return-void
.end method

.method public final F0(LJ4/m4;LJ4/m4$a;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0}, LJ4/e1;->x0()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x6

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x1

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    move v9, v4

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v9, v3

    .line 20
    :goto_0
    iget-object v5, p0, LJ4/e1;->H:LJ4/m4;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v5, :cond_3

    .line 24
    .line 25
    iget-object v8, p0, LJ4/e1;->z:Lz3/F$a;

    .line 26
    .line 27
    iget-object v10, p0, LJ4/e1;->n:LJ4/w4;

    .line 28
    .line 29
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-object v6, p1

    .line 33
    move-object v7, p2

    .line 34
    invoke-static/range {v5 .. v10}, LJ4/k4;->e(LJ4/m4;LJ4/m4;LJ4/m4$a;Lz3/F$a;ZLJ4/w4;)LJ4/m4;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iput-object v2, p0, LJ4/e1;->H:LJ4/m4;

    .line 39
    .line 40
    iget-object v2, p0, LJ4/e1;->k:LF/b;

    .line 41
    .line 42
    invoke-virtual {v2}, LF/b;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    iget-object v2, p0, LJ4/e1;->H:LJ4/m4;

    .line 49
    .line 50
    sget-object v5, LJ4/m4$a;->c:LJ4/m4$a;

    .line 51
    .line 52
    iput-object v1, p0, LJ4/e1;->H:LJ4/m4;

    .line 53
    .line 54
    move-object v6, v2

    .line 55
    move-object v7, v5

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    :goto_1
    return-void

    .line 58
    :cond_3
    move-object v6, p1

    .line 59
    move-object v7, p2

    .line 60
    :goto_2
    iget-object v5, p0, LJ4/e1;->q:LJ4/m4;

    .line 61
    .line 62
    iget-object v8, p0, LJ4/e1;->z:Lz3/F$a;

    .line 63
    .line 64
    iget-object v10, p0, LJ4/e1;->n:LJ4/w4;

    .line 65
    .line 66
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-static/range {v5 .. v10}, LJ4/k4;->e(LJ4/m4;LJ4/m4;LJ4/m4$a;Lz3/F$a;ZLJ4/w4;)LJ4/m4;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object v2, p0, LJ4/e1;->q:LJ4/m4;

    .line 74
    .line 75
    iget-object v7, v5, LJ4/m4;->d:Lz3/F$d;

    .line 76
    .line 77
    iget-object v8, v6, LJ4/m4;->d:Lz3/F$d;

    .line 78
    .line 79
    invoke-virtual {v7, v8}, Lz3/F$d;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    iget-object v8, v5, LJ4/m4;->e:Lz3/F$d;

    .line 84
    .line 85
    if-eqz v7, :cond_5

    .line 86
    .line 87
    iget-object v6, v6, LJ4/m4;->e:Lz3/F$d;

    .line 88
    .line 89
    invoke-virtual {v8, v6}, Lz3/F$d;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-nez v6, :cond_4

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_4
    move-object v6, v1

    .line 97
    goto :goto_4

    .line 98
    :cond_5
    :goto_3
    iget v6, v2, LJ4/m4;->f:I

    .line 99
    .line 100
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    :goto_4
    invoke-virtual {v5}, LJ4/m4;->s()Lz3/w;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-virtual {v2}, LJ4/m4;->s()Lz3/w;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    invoke-static {v7, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-nez v7, :cond_6

    .line 117
    .line 118
    iget v9, v2, LJ4/m4;->b:I

    .line 119
    .line 120
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    goto :goto_5

    .line 125
    :cond_6
    move-object v9, v1

    .line 126
    :goto_5
    if-eqz v7, :cond_a

    .line 127
    .line 128
    if-eqz v6, :cond_a

    .line 129
    .line 130
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-eqz v7, :cond_7

    .line 135
    .line 136
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-ne v7, v4, :cond_a

    .line 141
    .line 142
    :cond_7
    iget v7, v8, Lz3/F$d;->b:I

    .line 143
    .line 144
    iget-object v8, v2, LJ4/m4;->e:Lz3/F$d;

    .line 145
    .line 146
    iget v10, v8, Lz3/F$d;->b:I

    .line 147
    .line 148
    if-eq v7, v10, :cond_9

    .line 149
    .line 150
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-nez v3, :cond_8

    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_8
    const/4 v4, 0x2

    .line 158
    :goto_6
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    goto :goto_7

    .line 163
    :cond_9
    iget v4, v5, LJ4/m4;->h:I

    .line 164
    .line 165
    if-eqz v4, :cond_a

    .line 166
    .line 167
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-nez v4, :cond_a

    .line 172
    .line 173
    iget-object v4, v5, LJ4/m4;->d:Lz3/F$d;

    .line 174
    .line 175
    iget v4, v4, Lz3/F$d;->h:I

    .line 176
    .line 177
    const/4 v7, -0x1

    .line 178
    if-ne v4, v7, :cond_a

    .line 179
    .line 180
    iget v4, v8, Lz3/F$d;->h:I

    .line 181
    .line 182
    if-ne v4, v7, :cond_a

    .line 183
    .line 184
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    :cond_a
    :goto_7
    iget-object v3, v5, LJ4/m4;->j:Lz3/M;

    .line 189
    .line 190
    iget-object v4, v2, LJ4/m4;->j:Lz3/M;

    .line 191
    .line 192
    invoke-virtual {v3, v4}, Lz3/M;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-nez v3, :cond_b

    .line 197
    .line 198
    iget v3, v2, LJ4/m4;->k:I

    .line 199
    .line 200
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    goto :goto_8

    .line 205
    :cond_b
    move-object v3, v1

    .line 206
    :goto_8
    iget v4, v5, LJ4/m4;->w:I

    .line 207
    .line 208
    iget v7, v2, LJ4/m4;->w:I

    .line 209
    .line 210
    if-ne v4, v7, :cond_d

    .line 211
    .line 212
    iget-boolean v4, v5, LJ4/m4;->v:Z

    .line 213
    .line 214
    iget-boolean v8, v2, LJ4/m4;->v:Z

    .line 215
    .line 216
    if-eq v4, v8, :cond_c

    .line 217
    .line 218
    goto :goto_a

    .line 219
    :cond_c
    :goto_9
    move-object v0, p0

    .line 220
    move-object v4, v1

    .line 221
    move-object v1, v5

    .line 222
    move-object v5, v6

    .line 223
    move-object v6, v9

    .line 224
    goto :goto_b

    .line 225
    :cond_d
    :goto_a
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    goto :goto_9

    .line 230
    :goto_b
    invoke-virtual/range {v0 .. v6}, LJ4/e1;->E0(LJ4/m4;LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method public final G()V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LI3/u;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LI3/u;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget v1, v0, LJ4/m4;->t:I

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    iget-object v2, v0, LJ4/m4;->s:Lz3/o;

    .line 25
    .line 26
    iget v2, v2, Lz3/o;->c:I

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    if-gt v1, v2, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    return-void

    .line 34
    :cond_2
    :goto_1
    iget-boolean v2, v0, LJ4/m4;->u:Z

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 41
    .line 42
    new-instance v0, LJ4/f0;

    .line 43
    .line 44
    invoke-direct {v0, p0, v1}, LJ4/f0;-><init>(Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x1e

    .line 48
    .line 49
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 50
    .line 51
    invoke-virtual {p0, v1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, LC3/w;->b()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final G0(II)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/e1;->C:LC3/L;

    .line 2
    .line 3
    iget v1, v0, LC3/L;->a:I

    .line 4
    .line 5
    if-ne v1, p1, :cond_1

    .line 6
    .line 7
    iget v0, v0, LC3/L;->b:I

    .line 8
    .line 9
    if-eq v0, p2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    new-instance v0, LC3/L;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, LC3/L;-><init>(II)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LJ4/e1;->C:LC3/L;

    .line 19
    .line 20
    new-instance v0, LJ4/s0;

    .line 21
    .line 22
    invoke-direct {v0, p1, p2}, LJ4/s0;-><init>(II)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 26
    .line 27
    const/16 p1, 0x18

    .line 28
    .line 29
    invoke-virtual {p0, p1, v0}, LC3/w;->f(ILC3/w$a;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final H()Lz3/P;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->G:Lz3/P;

    .line 4
    .line 5
    return-object p0
.end method

.method public final I()V
    .locals 8

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LI3/v;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, v1}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 20
    .line 21
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 22
    .line 23
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0}, LJ4/e1;->isPlayingAd()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p0}, LJ4/e1;->B()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x1

    .line 41
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0}, LJ4/e1;->u0()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p0, v0, v2, v3, v4}, LJ4/e1;->M0(IIJ)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 57
    .line 58
    invoke-static {v1}, LJ4/e1;->s0(LJ4/m4;)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    new-instance v5, Lz3/M$d;

    .line 63
    .line 64
    invoke-direct {v5}, Lz3/M$d;-><init>()V

    .line 65
    .line 66
    .line 67
    const-wide/16 v6, 0x0

    .line 68
    .line 69
    invoke-virtual {v0, v1, v5, v6, v7}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-boolean v1, v0, Lz3/M$d;->j:Z

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0}, Lz3/M$d;->a()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 84
    .line 85
    invoke-static {v0}, LJ4/e1;->s0(LJ4/m4;)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-virtual {p0, v0, v2, v3, v4}, LJ4/e1;->M0(IIJ)V

    .line 90
    .line 91
    .line 92
    :cond_3
    :goto_0
    return-void
.end method

.method public final I0(II)V
    .locals 12

    .line 1
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object v1, v1, LJ4/m4;->j:Lz3/M;

    .line 4
    .line 5
    invoke-virtual {v1}, Lz3/M;->o()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-ge p1, v1, :cond_5

    .line 14
    .line 15
    if-eq p1, v3, :cond_5

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 21
    .line 22
    invoke-static {v1}, LJ4/e1;->s0(LJ4/m4;)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v9, 0x1

    .line 27
    const/4 v10, 0x0

    .line 28
    if-lt v1, p1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 31
    .line 32
    invoke-static {v1}, LJ4/e1;->s0(LJ4/m4;)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-ge v1, v3, :cond_1

    .line 37
    .line 38
    move v11, v9

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v11, v10

    .line 41
    :goto_0
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 42
    .line 43
    invoke-virtual {p0}, LJ4/e1;->getCurrentPosition()J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    invoke-virtual {p0}, LJ4/e1;->getContentPosition()J

    .line 48
    .line 49
    .line 50
    move-result-wide v7

    .line 51
    const/4 v4, 0x0

    .line 52
    move v2, p1

    .line 53
    invoke-static/range {v1 .. v8}, LJ4/e1;->A0(LJ4/m4;IIZJJ)LJ4/m4;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget-object v4, p0, LJ4/e1;->q:LJ4/m4;

    .line 58
    .line 59
    iget-object v4, v4, LJ4/m4;->c:LJ4/u4;

    .line 60
    .line 61
    iget-object v4, v4, LJ4/u4;->a:Lz3/F$d;

    .line 62
    .line 63
    iget v4, v4, Lz3/F$d;->b:I

    .line 64
    .line 65
    if-lt v4, p1, :cond_2

    .line 66
    .line 67
    if-ge v4, v3, :cond_2

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    move v9, v10

    .line 71
    :goto_1
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const/4 v3, 0x0

    .line 76
    if-eqz v11, :cond_3

    .line 77
    .line 78
    const/4 v4, 0x4

    .line 79
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    move-object v4, v3

    .line 85
    :goto_2
    if-eqz v9, :cond_4

    .line 86
    .line 87
    const/4 v3, 0x3

    .line 88
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    :cond_4
    move-object v5, v3

    .line 93
    const/4 v3, 0x0

    .line 94
    move-object v0, p0

    .line 95
    invoke-virtual/range {v0 .. v5}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 96
    .line 97
    .line 98
    :cond_5
    :goto_3
    return-void
.end method

.method public final J()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget p0, p0, LJ4/m4;->t:I

    .line 4
    .line 5
    return p0
.end method

.method public final J0(IILjava/util/List;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 6
    .line 7
    iget-object v2, v2, LJ4/m4;->j:Lz3/M;

    .line 8
    .line 9
    invoke-virtual {v2}, Lz3/M;->o()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-le v1, v2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v3, v0, LJ4/e1;->q:LJ4/m4;

    .line 17
    .line 18
    iget-object v3, v3, LJ4/m4;->j:Lz3/M;

    .line 19
    .line 20
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v2, -0x1

    .line 28
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    move-object/from16 v1, p3

    .line 34
    .line 35
    invoke-virtual/range {v0 .. v5}, LJ4/e1;->O0(Ljava/util/List;IJZ)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    move-object v8, v0

    .line 40
    move/from16 v0, p2

    .line 41
    .line 42
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    iget-object v9, v8, LJ4/e1;->q:LJ4/m4;

    .line 47
    .line 48
    invoke-virtual {v8}, LJ4/e1;->getCurrentPosition()J

    .line 49
    .line 50
    .line 51
    move-result-wide v12

    .line 52
    invoke-virtual {v8}, LJ4/e1;->getContentPosition()J

    .line 53
    .line 54
    .line 55
    move-result-wide v14

    .line 56
    move-object/from16 v11, p3

    .line 57
    .line 58
    move v10, v2

    .line 59
    invoke-static/range {v9 .. v15}, LJ4/e1;->z0(LJ4/m4;ILjava/util/List;JJ)LJ4/m4;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v8}, LJ4/e1;->getCurrentPosition()J

    .line 64
    .line 65
    .line 66
    move-result-wide v4

    .line 67
    invoke-virtual {v8}, LJ4/e1;->getContentPosition()J

    .line 68
    .line 69
    .line 70
    move-result-wide v6

    .line 71
    const/4 v3, 0x1

    .line 72
    invoke-static/range {v0 .. v7}, LJ4/e1;->A0(LJ4/m4;IIZJJ)LJ4/m4;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v3, v8, LJ4/e1;->q:LJ4/m4;

    .line 77
    .line 78
    iget-object v3, v3, LJ4/m4;->c:LJ4/u4;

    .line 79
    .line 80
    iget-object v3, v3, LJ4/u4;->a:Lz3/F$d;

    .line 81
    .line 82
    iget v3, v3, Lz3/F$d;->b:I

    .line 83
    .line 84
    const/4 v4, 0x0

    .line 85
    if-lt v3, v1, :cond_2

    .line 86
    .line 87
    if-ge v3, v2, :cond_2

    .line 88
    .line 89
    const/4 v1, 0x1

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    move v1, v4

    .line 92
    :goto_0
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    const/4 v3, 0x0

    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    const/4 v4, 0x4

    .line 100
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    goto :goto_1

    .line 105
    :cond_3
    move-object v4, v3

    .line 106
    :goto_1
    if-eqz v1, :cond_4

    .line 107
    .line 108
    const/4 v1, 0x3

    .line 109
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    :cond_4
    move-object v5, v3

    .line 114
    const/4 v3, 0x0

    .line 115
    move-object v1, v0

    .line 116
    move-object v0, v8

    .line 117
    invoke-virtual/range {v0 .. v5}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final K()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/u4;->h:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final L()Lz3/F$a;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->z:Lz3/F$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final M(Lz3/P;)V
    .locals 2

    .line 1
    const/16 v0, 0x1d

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LD9/j;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LD9/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v1, v0, LJ4/m4;->G:Lz3/P;

    .line 21
    .line 22
    if-eq p1, v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LJ4/m4;->o(Lz3/P;)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 29
    .line 30
    new-instance v0, LD9/k;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-direct {v0, p1, v1}, LD9/k;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    const/16 p1, 0x13

    .line 37
    .line 38
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 39
    .line 40
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, LC3/w;->b()V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    return-void
.end method

.method public final M0(IIJ)V
    .locals 49

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v3, p1

    .line 4
    .line 5
    move-wide/from16 v13, p3

    .line 6
    .line 7
    iget-object v1, v0, LJ4/e1;->q:LJ4/m4;

    .line 8
    .line 9
    iget-object v1, v1, LJ4/m4;->j:Lz3/M;

    .line 10
    .line 11
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Lz3/M;->o()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ge v3, v2, :cond_e

    .line 22
    .line 23
    :cond_0
    invoke-virtual {v0}, LJ4/e1;->isPlayingAd()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    goto/16 :goto_a

    .line 30
    .line 31
    :cond_1
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 32
    .line 33
    iget v4, v2, LJ4/m4;->A:I

    .line 34
    .line 35
    const/4 v15, 0x1

    .line 36
    if-ne v4, v15, :cond_2

    .line 37
    .line 38
    move v4, v15

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v4, 0x2

    .line 41
    :goto_0
    iget-object v5, v2, LJ4/m4;->a:Lz3/D;

    .line 42
    .line 43
    invoke-virtual {v2, v4, v5}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v0, v1, v3, v13, v14}, LJ4/e1;->v0(Lz3/M;IJ)LJ4/e1$b;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const/4 v5, 0x0

    .line 52
    const-wide/16 v6, 0x0

    .line 53
    .line 54
    if-nez v4, :cond_7

    .line 55
    .line 56
    new-instance v1, Lz3/F$d;

    .line 57
    .line 58
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    cmp-long v16, v13, v8

    .line 64
    .line 65
    move-wide v9, v6

    .line 66
    if-nez v16, :cond_3

    .line 67
    .line 68
    move-wide v7, v9

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move-wide v7, v13

    .line 71
    :goto_1
    move-wide v11, v9

    .line 72
    if-nez v16, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    move-wide v9, v13

    .line 76
    :goto_2
    const/4 v4, 0x0

    .line 77
    move v2, v5

    .line 78
    const/4 v5, 0x0

    .line 79
    move v6, v2

    .line 80
    const/4 v2, 0x0

    .line 81
    move-wide/from16 v17, v11

    .line 82
    .line 83
    const/4 v11, -0x1

    .line 84
    const/4 v12, -0x1

    .line 85
    move/from16 v19, v6

    .line 86
    .line 87
    move/from16 v6, p1

    .line 88
    .line 89
    move-wide/from16 v13, v17

    .line 90
    .line 91
    invoke-direct/range {v1 .. v12}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 92
    .line 93
    .line 94
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 95
    .line 96
    iget-object v3, v2, LJ4/m4;->j:Lz3/M;

    .line 97
    .line 98
    move/from16 v4, v16

    .line 99
    .line 100
    new-instance v16, LJ4/u4;

    .line 101
    .line 102
    iget-object v5, v0, LJ4/e1;->q:LJ4/m4;

    .line 103
    .line 104
    iget-object v5, v5, LJ4/m4;->c:LJ4/u4;

    .line 105
    .line 106
    iget-boolean v5, v5, LJ4/u4;->b:Z

    .line 107
    .line 108
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 109
    .line 110
    .line 111
    move-result-wide v19

    .line 112
    iget-object v6, v0, LJ4/e1;->q:LJ4/m4;

    .line 113
    .line 114
    iget-object v6, v6, LJ4/m4;->c:LJ4/u4;

    .line 115
    .line 116
    iget-wide v7, v6, LJ4/u4;->d:J

    .line 117
    .line 118
    if-nez v4, :cond_5

    .line 119
    .line 120
    move-wide/from16 v23, v13

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    move-wide/from16 v23, p3

    .line 124
    .line 125
    :goto_3
    if-nez v4, :cond_6

    .line 126
    .line 127
    move-wide/from16 v32, v13

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_6
    move-wide/from16 v32, p3

    .line 131
    .line 132
    :goto_4
    const/16 v25, 0x0

    .line 133
    .line 134
    const-wide/16 v26, 0x0

    .line 135
    .line 136
    iget-wide v9, v6, LJ4/u4;->h:J

    .line 137
    .line 138
    iget-wide v11, v6, LJ4/u4;->i:J

    .line 139
    .line 140
    move-object/from16 v17, v1

    .line 141
    .line 142
    move/from16 v18, v5

    .line 143
    .line 144
    move-wide/from16 v21, v7

    .line 145
    .line 146
    move-wide/from16 v28, v9

    .line 147
    .line 148
    move-wide/from16 v30, v11

    .line 149
    .line 150
    invoke-direct/range {v16 .. v33}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 151
    .line 152
    .line 153
    move-object/from16 v4, v16

    .line 154
    .line 155
    invoke-static {v2, v3, v1, v4, v15}, LJ4/e1;->C0(LJ4/m4;Lz3/M;Lz3/F$d;LJ4/u4;I)LJ4/m4;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    move-object v2, v1

    .line 160
    move v1, v15

    .line 161
    const/4 v6, 0x0

    .line 162
    goto/16 :goto_8

    .line 163
    .line 164
    :cond_7
    move-wide v13, v6

    .line 165
    iget-object v3, v2, LJ4/m4;->c:LJ4/u4;

    .line 166
    .line 167
    iget-object v5, v3, LJ4/u4;->a:Lz3/F$d;

    .line 168
    .line 169
    iget v5, v5, Lz3/F$d;->e:I

    .line 170
    .line 171
    new-instance v6, Lz3/M$b;

    .line 172
    .line 173
    invoke-direct {v6}, Lz3/M$b;-><init>()V

    .line 174
    .line 175
    .line 176
    const/4 v7, 0x0

    .line 177
    invoke-virtual {v1, v5, v6, v7}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 178
    .line 179
    .line 180
    new-instance v8, Lz3/M$b;

    .line 181
    .line 182
    invoke-direct {v8}, Lz3/M$b;-><init>()V

    .line 183
    .line 184
    .line 185
    iget v9, v4, LJ4/e1$b;->a:I

    .line 186
    .line 187
    invoke-virtual {v1, v9, v8, v7}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 188
    .line 189
    .line 190
    if-eq v5, v9, :cond_8

    .line 191
    .line 192
    move v10, v15

    .line 193
    goto :goto_5

    .line 194
    :cond_8
    move v10, v7

    .line 195
    :goto_5
    invoke-virtual {v0}, LJ4/e1;->getCurrentPosition()J

    .line 196
    .line 197
    .line 198
    move-result-wide v11

    .line 199
    invoke-static {v11, v12}, LC3/d0;->N(J)J

    .line 200
    .line 201
    .line 202
    move-result-wide v11

    .line 203
    iget-wide v13, v6, Lz3/M$b;->e:J

    .line 204
    .line 205
    sub-long/2addr v11, v13

    .line 206
    iget-wide v13, v4, LJ4/e1$b;->b:J

    .line 207
    .line 208
    if-nez v10, :cond_9

    .line 209
    .line 210
    cmp-long v4, v13, v11

    .line 211
    .line 212
    if-nez v4, :cond_9

    .line 213
    .line 214
    move v6, v7

    .line 215
    move v1, v15

    .line 216
    goto/16 :goto_8

    .line 217
    .line 218
    :cond_9
    iget-object v3, v3, LJ4/u4;->a:Lz3/F$d;

    .line 219
    .line 220
    iget v4, v3, Lz3/F$d;->h:I

    .line 221
    .line 222
    const/4 v15, -0x1

    .line 223
    if-ne v4, v15, :cond_a

    .line 224
    .line 225
    const/4 v4, 0x1

    .line 226
    goto :goto_6

    .line 227
    :cond_a
    move v4, v7

    .line 228
    :goto_6
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 229
    .line 230
    .line 231
    new-instance v16, Lz3/F$d;

    .line 232
    .line 233
    iget v4, v6, Lz3/M$b;->c:I

    .line 234
    .line 235
    iget-object v3, v3, Lz3/F$d;->c:Lz3/w;

    .line 236
    .line 237
    move-object/from16 p1, v8

    .line 238
    .line 239
    iget-wide v7, v6, Lz3/M$b;->e:J

    .line 240
    .line 241
    add-long/2addr v7, v11

    .line 242
    invoke-static {v7, v8}, LC3/d0;->e0(J)J

    .line 243
    .line 244
    .line 245
    move-result-wide v22

    .line 246
    iget-wide v6, v6, Lz3/M$b;->e:J

    .line 247
    .line 248
    add-long/2addr v6, v11

    .line 249
    invoke-static {v6, v7}, LC3/d0;->e0(J)J

    .line 250
    .line 251
    .line 252
    move-result-wide v24

    .line 253
    const/16 v26, -0x1

    .line 254
    .line 255
    const/16 v27, -0x1

    .line 256
    .line 257
    const/16 v17, 0x0

    .line 258
    .line 259
    const/16 v20, 0x0

    .line 260
    .line 261
    move-object/from16 v19, v3

    .line 262
    .line 263
    move/from16 v18, v4

    .line 264
    .line 265
    move/from16 v21, v5

    .line 266
    .line 267
    invoke-direct/range {v16 .. v27}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 268
    .line 269
    .line 270
    move-object/from16 v3, v16

    .line 271
    .line 272
    move-object/from16 v4, p1

    .line 273
    .line 274
    const/4 v6, 0x0

    .line 275
    invoke-virtual {v1, v9, v4, v6}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 276
    .line 277
    .line 278
    new-instance v5, Lz3/M$d;

    .line 279
    .line 280
    invoke-direct {v5}, Lz3/M$d;-><init>()V

    .line 281
    .line 282
    .line 283
    iget v7, v4, Lz3/M$b;->c:I

    .line 284
    .line 285
    invoke-virtual {v1, v7, v5}, Lz3/M;->n(ILz3/M$d;)V

    .line 286
    .line 287
    .line 288
    iget-wide v7, v4, Lz3/M$b;->e:J

    .line 289
    .line 290
    add-long/2addr v7, v13

    .line 291
    invoke-static {v7, v8}, LC3/d0;->e0(J)J

    .line 292
    .line 293
    .line 294
    move-result-wide v22

    .line 295
    new-instance v32, Lz3/F$d;

    .line 296
    .line 297
    iget v1, v4, Lz3/M$b;->c:I

    .line 298
    .line 299
    iget-object v7, v5, Lz3/M$d;->c:Lz3/w;

    .line 300
    .line 301
    const/16 v26, -0x1

    .line 302
    .line 303
    const/16 v27, -0x1

    .line 304
    .line 305
    const/16 v17, 0x0

    .line 306
    .line 307
    const/16 v20, 0x0

    .line 308
    .line 309
    move-wide/from16 v24, v22

    .line 310
    .line 311
    move/from16 v18, v1

    .line 312
    .line 313
    move-object/from16 v19, v7

    .line 314
    .line 315
    move/from16 v21, v9

    .line 316
    .line 317
    move-object/from16 v16, v32

    .line 318
    .line 319
    invoke-direct/range {v16 .. v27}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 320
    .line 321
    .line 322
    move-object/from16 v9, v16

    .line 323
    .line 324
    move-wide/from16 v7, v22

    .line 325
    .line 326
    const/4 v1, 0x1

    .line 327
    invoke-virtual {v2, v3, v9, v1}, LJ4/m4;->h(Lz3/F$d;Lz3/F$d;I)LJ4/m4;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    if-nez v10, :cond_b

    .line 332
    .line 333
    cmp-long v3, v13, v11

    .line 334
    .line 335
    if-gez v3, :cond_c

    .line 336
    .line 337
    :cond_b
    move-object/from16 v32, v9

    .line 338
    .line 339
    goto :goto_7

    .line 340
    :cond_c
    iget-object v3, v2, LJ4/m4;->c:LJ4/u4;

    .line 341
    .line 342
    iget-wide v7, v3, LJ4/u4;->g:J

    .line 343
    .line 344
    invoke-static {v7, v8}, LC3/d0;->N(J)J

    .line 345
    .line 346
    .line 347
    move-result-wide v7

    .line 348
    sub-long v10, v13, v11

    .line 349
    .line 350
    sub-long/2addr v7, v10

    .line 351
    const-wide/16 v11, 0x0

    .line 352
    .line 353
    invoke-static {v11, v12, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 354
    .line 355
    .line 356
    move-result-wide v7

    .line 357
    iget-wide v3, v4, Lz3/M$b;->e:J

    .line 358
    .line 359
    add-long/2addr v3, v13

    .line 360
    add-long/2addr v3, v7

    .line 361
    invoke-static {v3, v4}, LC3/d0;->e0(J)J

    .line 362
    .line 363
    .line 364
    move-result-wide v3

    .line 365
    new-instance v31, LJ4/u4;

    .line 366
    .line 367
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 368
    .line 369
    .line 370
    move-result-wide v34

    .line 371
    iget-wide v10, v5, Lz3/M$d;->n:J

    .line 372
    .line 373
    invoke-static {v10, v11}, LC3/d0;->e0(J)J

    .line 374
    .line 375
    .line 376
    move-result-wide v36

    .line 377
    iget-wide v10, v5, Lz3/M$d;->n:J

    .line 378
    .line 379
    invoke-static {v10, v11}, LC3/d0;->e0(J)J

    .line 380
    .line 381
    .line 382
    move-result-wide v10

    .line 383
    invoke-static {v3, v4, v10, v11}, LJ4/k4;->b(JJ)I

    .line 384
    .line 385
    .line 386
    move-result v40

    .line 387
    invoke-static {v7, v8}, LC3/d0;->e0(J)J

    .line 388
    .line 389
    .line 390
    move-result-wide v41

    .line 391
    const/16 v33, 0x0

    .line 392
    .line 393
    const-wide v43, -0x7fffffffffffffffL    # -4.9E-324

    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    const-wide v45, -0x7fffffffffffffffL    # -4.9E-324

    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    move-wide/from16 v47, v3

    .line 404
    .line 405
    move-wide/from16 v38, v3

    .line 406
    .line 407
    move-object/from16 v32, v9

    .line 408
    .line 409
    invoke-direct/range {v31 .. v48}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 410
    .line 411
    .line 412
    move-object/from16 v3, v31

    .line 413
    .line 414
    invoke-virtual {v2, v3}, LJ4/m4;->j(LJ4/u4;)LJ4/m4;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    goto :goto_8

    .line 419
    :goto_7
    new-instance v31, LJ4/u4;

    .line 420
    .line 421
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 422
    .line 423
    .line 424
    move-result-wide v34

    .line 425
    iget-wide v3, v5, Lz3/M$d;->n:J

    .line 426
    .line 427
    invoke-static {v3, v4}, LC3/d0;->e0(J)J

    .line 428
    .line 429
    .line 430
    move-result-wide v36

    .line 431
    iget-wide v3, v5, Lz3/M$d;->n:J

    .line 432
    .line 433
    invoke-static {v3, v4}, LC3/d0;->e0(J)J

    .line 434
    .line 435
    .line 436
    move-result-wide v3

    .line 437
    invoke-static {v7, v8, v3, v4}, LJ4/k4;->b(JJ)I

    .line 438
    .line 439
    .line 440
    move-result v40

    .line 441
    const-wide v43, -0x7fffffffffffffffL    # -4.9E-324

    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    const-wide v45, -0x7fffffffffffffffL    # -4.9E-324

    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    const/16 v33, 0x0

    .line 452
    .line 453
    const-wide/16 v41, 0x0

    .line 454
    .line 455
    move-wide/from16 v47, v7

    .line 456
    .line 457
    move-wide/from16 v38, v7

    .line 458
    .line 459
    invoke-direct/range {v31 .. v48}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 460
    .line 461
    .line 462
    move-object/from16 v3, v31

    .line 463
    .line 464
    invoke-virtual {v2, v3}, LJ4/m4;->j(LJ4/u4;)LJ4/m4;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    :goto_8
    iget-object v3, v0, LJ4/e1;->q:LJ4/m4;

    .line 469
    .line 470
    iget-object v3, v3, LJ4/m4;->j:Lz3/M;

    .line 471
    .line 472
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 473
    .line 474
    .line 475
    move-result v3

    .line 476
    iget-object v4, v2, LJ4/m4;->c:LJ4/u4;

    .line 477
    .line 478
    if-nez v3, :cond_d

    .line 479
    .line 480
    iget-object v3, v4, LJ4/u4;->a:Lz3/F$d;

    .line 481
    .line 482
    iget v3, v3, Lz3/F$d;->b:I

    .line 483
    .line 484
    iget-object v5, v0, LJ4/e1;->q:LJ4/m4;

    .line 485
    .line 486
    iget-object v5, v5, LJ4/m4;->c:LJ4/u4;

    .line 487
    .line 488
    iget-object v5, v5, LJ4/u4;->a:Lz3/F$d;

    .line 489
    .line 490
    iget v5, v5, Lz3/F$d;->b:I

    .line 491
    .line 492
    if-eq v3, v5, :cond_d

    .line 493
    .line 494
    move v15, v1

    .line 495
    goto :goto_9

    .line 496
    :cond_d
    move v15, v6

    .line 497
    :goto_9
    if-nez v15, :cond_f

    .line 498
    .line 499
    iget-object v1, v4, LJ4/u4;->a:Lz3/F$d;

    .line 500
    .line 501
    iget-wide v3, v1, Lz3/F$d;->f:J

    .line 502
    .line 503
    iget-object v1, v0, LJ4/e1;->q:LJ4/m4;

    .line 504
    .line 505
    iget-object v1, v1, LJ4/m4;->c:LJ4/u4;

    .line 506
    .line 507
    iget-object v1, v1, LJ4/u4;->a:Lz3/F$d;

    .line 508
    .line 509
    iget-wide v5, v1, Lz3/F$d;->f:J

    .line 510
    .line 511
    cmp-long v1, v3, v5

    .line 512
    .line 513
    if-eqz v1, :cond_e

    .line 514
    .line 515
    goto :goto_b

    .line 516
    :cond_e
    :goto_a
    return-void

    .line 517
    :cond_f
    :goto_b
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    if-eqz v15, :cond_10

    .line 522
    .line 523
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    :goto_c
    move-object v5, v1

    .line 528
    move-object v1, v2

    .line 529
    goto :goto_d

    .line 530
    :cond_10
    const/4 v1, 0x0

    .line 531
    goto :goto_c

    .line 532
    :goto_d
    const/4 v2, 0x0

    .line 533
    const/4 v3, 0x0

    .line 534
    invoke-virtual/range {v0 .. v5}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 535
    .line 536
    .line 537
    return-void
.end method

.method public final N()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-wide v0, p0, LJ4/m4;->E:J

    .line 4
    .line 5
    return-wide v0
.end method

.method public final N0(IJ)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LJ4/e1;->getCurrentPosition()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    add-long/2addr v0, p2

    .line 6
    invoke-virtual {p0}, LJ4/e1;->getDuration()J

    .line 7
    .line 8
    .line 9
    move-result-wide p2

    .line 10
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    cmp-long v2, p2, v2

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-static {v0, v1, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    :cond_0
    const-wide/16 p2, 0x0

    .line 24
    .line 25
    invoke-static {v0, v1, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 26
    .line 27
    .line 28
    move-result-wide p2

    .line 29
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 30
    .line 31
    invoke-static {v0}, LJ4/e1;->s0(LJ4/m4;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0, v0, p1, p2, p3}, LJ4/e1;->M0(IIJ)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final O()Lz3/W;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->l:Lz3/W;

    .line 4
    .line 5
    return-object p0
.end method

.method public final O0(Ljava/util/List;IJZ)V
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;IJZ)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    new-instance v4, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v5, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    move v12, v6

    .line 24
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    if-ge v12, v7, :cond_0

    .line 29
    .line 30
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    move-object v9, v7

    .line 35
    check-cast v9, Lz3/w;

    .line 36
    .line 37
    sget-object v7, LJ4/t;->a:LUf/L;

    .line 38
    .line 39
    new-instance v7, Lz3/M$d;

    .line 40
    .line 41
    invoke-direct {v7}, Lz3/M$d;-><init>()V

    .line 42
    .line 43
    .line 44
    const-wide v22, -0x7fffffffffffffffL    # -4.9E-324

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    const-wide/16 v26, 0x0

    .line 50
    .line 51
    const/4 v10, 0x0

    .line 52
    move/from16 v24, v12

    .line 53
    .line 54
    const-wide/16 v11, 0x0

    .line 55
    .line 56
    const-wide/16 v13, 0x0

    .line 57
    .line 58
    const-wide/16 v15, 0x0

    .line 59
    .line 60
    const/16 v17, 0x1

    .line 61
    .line 62
    const/16 v18, 0x0

    .line 63
    .line 64
    const/16 v19, 0x0

    .line 65
    .line 66
    const-wide/16 v20, 0x0

    .line 67
    .line 68
    move/from16 v25, v24

    .line 69
    .line 70
    invoke-virtual/range {v7 .. v27}, Lz3/M$d;->b(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    new-instance v9, Lz3/M$b;

    .line 77
    .line 78
    invoke-direct {v9}, Lz3/M$b;-><init>()V

    .line 79
    .line 80
    .line 81
    sget-object v17, Lz3/a;->f:Lz3/a;

    .line 82
    .line 83
    const/4 v11, 0x0

    .line 84
    const/16 v18, 0x1

    .line 85
    .line 86
    const/4 v10, 0x0

    .line 87
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    const-wide/16 v15, 0x0

    .line 93
    .line 94
    move/from16 v12, v24

    .line 95
    .line 96
    invoke-virtual/range {v9 .. v18}, Lz3/M$b;->i(Ljava/lang/Object;Ljava/lang/Object;IJJLz3/a;Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    add-int/lit8 v12, v24, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    invoke-static {v4, v5}, LJ4/e1;->f(Ljava/util/ArrayList;Ljava/util/ArrayList;)Lz3/M$c;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v4}, Lz3/M;->p()Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    iget-object v7, v4, Lz3/M$c;->e:LUf/l0;

    .line 114
    .line 115
    if-nez v5, :cond_2

    .line 116
    .line 117
    iget v5, v7, LUf/l0;->d:I

    .line 118
    .line 119
    if-ge v2, v5, :cond_1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_1
    new-instance v0, Lz3/u;

    .line 123
    .line 124
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 125
    .line 126
    .line 127
    throw v0

    .line 128
    :cond_2
    :goto_1
    const/4 v5, -0x1

    .line 129
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    if-eqz p5, :cond_4

    .line 135
    .line 136
    invoke-virtual {v4}, Lz3/M;->p()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_3

    .line 141
    .line 142
    move v2, v6

    .line 143
    goto :goto_2

    .line 144
    :cond_3
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 145
    .line 146
    iget-boolean v2, v2, LJ4/m4;->i:Z

    .line 147
    .line 148
    invoke-virtual {v4, v2}, Lz3/M$c;->a(Z)I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    :goto_2
    move-wide v12, v9

    .line 153
    goto :goto_3

    .line 154
    :cond_4
    if-ne v2, v5, :cond_6

    .line 155
    .line 156
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 157
    .line 158
    iget-object v2, v2, LJ4/m4;->c:LJ4/u4;

    .line 159
    .line 160
    iget-object v2, v2, LJ4/u4;->a:Lz3/F$d;

    .line 161
    .line 162
    iget v11, v2, Lz3/F$d;->b:I

    .line 163
    .line 164
    invoke-virtual {v4}, Lz3/M;->p()Z

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    if-nez v12, :cond_5

    .line 169
    .line 170
    iget v7, v7, LUf/l0;->d:I

    .line 171
    .line 172
    if-lt v11, v7, :cond_5

    .line 173
    .line 174
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 175
    .line 176
    iget-boolean v2, v2, LJ4/m4;->i:Z

    .line 177
    .line 178
    invoke-virtual {v4, v2}, Lz3/M$c;->a(Z)I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    move v6, v3

    .line 183
    goto :goto_2

    .line 184
    :cond_5
    iget-wide v12, v2, Lz3/F$d;->f:J

    .line 185
    .line 186
    move v2, v11

    .line 187
    goto :goto_3

    .line 188
    :cond_6
    move-wide/from16 v12, p3

    .line 189
    .line 190
    :goto_3
    invoke-virtual {v0, v4, v2, v12, v13}, LJ4/e1;->v0(Lz3/M;IJ)LJ4/e1$b;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    if-nez v7, :cond_b

    .line 195
    .line 196
    new-instance v14, Lz3/F$d;

    .line 197
    .line 198
    cmp-long v1, v12, v9

    .line 199
    .line 200
    const-wide/16 v9, 0x0

    .line 201
    .line 202
    if-nez v1, :cond_7

    .line 203
    .line 204
    move-wide/from16 v20, v9

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_7
    move-wide/from16 v20, v12

    .line 208
    .line 209
    :goto_4
    if-nez v1, :cond_8

    .line 210
    .line 211
    move-wide/from16 v22, v9

    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_8
    move-wide/from16 v22, v12

    .line 215
    .line 216
    :goto_5
    const/16 v17, 0x0

    .line 217
    .line 218
    const/16 v18, 0x0

    .line 219
    .line 220
    const/4 v15, 0x0

    .line 221
    const/16 v24, -0x1

    .line 222
    .line 223
    const/16 v25, -0x1

    .line 224
    .line 225
    move/from16 v19, v2

    .line 226
    .line 227
    move/from16 v16, v2

    .line 228
    .line 229
    invoke-direct/range {v14 .. v25}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 230
    .line 231
    .line 232
    new-instance v7, LJ4/u4;

    .line 233
    .line 234
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 235
    .line 236
    .line 237
    move-result-wide v17

    .line 238
    if-nez v1, :cond_9

    .line 239
    .line 240
    move-wide/from16 v21, v9

    .line 241
    .line 242
    goto :goto_6

    .line 243
    :cond_9
    move-wide/from16 v21, v12

    .line 244
    .line 245
    :goto_6
    if-nez v1, :cond_a

    .line 246
    .line 247
    move-wide/from16 v30, v9

    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_a
    move-wide/from16 v30, v12

    .line 251
    .line 252
    :goto_7
    const-wide v26, -0x7fffffffffffffffL    # -4.9E-324

    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    const-wide v28, -0x7fffffffffffffffL    # -4.9E-324

    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    const/16 v16, 0x0

    .line 263
    .line 264
    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    const/16 v23, 0x0

    .line 270
    .line 271
    const-wide/16 v24, 0x0

    .line 272
    .line 273
    move-object v15, v14

    .line 274
    move-object v14, v7

    .line 275
    invoke-direct/range {v14 .. v31}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 276
    .line 277
    .line 278
    move-object v14, v15

    .line 279
    goto :goto_8

    .line 280
    :cond_b
    new-instance v14, Lz3/F$d;

    .line 281
    .line 282
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    move-object/from16 v17, v1

    .line 287
    .line 288
    check-cast v17, Lz3/w;

    .line 289
    .line 290
    iget-wide v9, v7, LJ4/e1$b;->b:J

    .line 291
    .line 292
    invoke-static {v9, v10}, LC3/d0;->e0(J)J

    .line 293
    .line 294
    .line 295
    move-result-wide v20

    .line 296
    invoke-static {v9, v10}, LC3/d0;->e0(J)J

    .line 297
    .line 298
    .line 299
    move-result-wide v22

    .line 300
    const/16 v18, 0x0

    .line 301
    .line 302
    iget v1, v7, LJ4/e1$b;->a:I

    .line 303
    .line 304
    const/4 v15, 0x0

    .line 305
    const/16 v24, -0x1

    .line 306
    .line 307
    const/16 v25, -0x1

    .line 308
    .line 309
    move/from16 v19, v1

    .line 310
    .line 311
    move/from16 v16, v2

    .line 312
    .line 313
    invoke-direct/range {v14 .. v25}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 314
    .line 315
    .line 316
    new-instance v16, LJ4/u4;

    .line 317
    .line 318
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 319
    .line 320
    .line 321
    move-result-wide v19

    .line 322
    invoke-static {v9, v10}, LC3/d0;->e0(J)J

    .line 323
    .line 324
    .line 325
    move-result-wide v23

    .line 326
    invoke-static {v9, v10}, LC3/d0;->e0(J)J

    .line 327
    .line 328
    .line 329
    move-result-wide v32

    .line 330
    const-wide v28, -0x7fffffffffffffffL    # -4.9E-324

    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    const-wide v30, -0x7fffffffffffffffL    # -4.9E-324

    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    const/16 v18, 0x0

    .line 341
    .line 342
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    const/16 v25, 0x0

    .line 348
    .line 349
    const-wide/16 v26, 0x0

    .line 350
    .line 351
    move-object/from16 v17, v14

    .line 352
    .line 353
    invoke-direct/range {v16 .. v33}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 354
    .line 355
    .line 356
    move-object/from16 v7, v16

    .line 357
    .line 358
    :goto_8
    iget-object v1, v0, LJ4/e1;->q:LJ4/m4;

    .line 359
    .line 360
    const/4 v9, 0x4

    .line 361
    invoke-static {v1, v4, v14, v7, v9}, LJ4/e1;->C0(LJ4/m4;Lz3/M;Lz3/F$d;LJ4/u4;I)LJ4/m4;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    iget v7, v1, LJ4/m4;->A:I

    .line 366
    .line 367
    if-eq v2, v5, :cond_e

    .line 368
    .line 369
    if-eq v7, v3, :cond_e

    .line 370
    .line 371
    invoke-virtual {v4}, Lz3/M;->p()Z

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    if-nez v2, :cond_d

    .line 376
    .line 377
    if-eqz v6, :cond_c

    .line 378
    .line 379
    goto :goto_9

    .line 380
    :cond_c
    const/4 v7, 0x2

    .line 381
    goto :goto_a

    .line 382
    :cond_d
    :goto_9
    move v7, v9

    .line 383
    :cond_e
    :goto_a
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 384
    .line 385
    iget-object v2, v2, LJ4/m4;->a:Lz3/D;

    .line 386
    .line 387
    invoke-virtual {v1, v7, v2}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 392
    .line 393
    iget-object v2, v2, LJ4/m4;->j:Lz3/M;

    .line 394
    .line 395
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 396
    .line 397
    .line 398
    move-result v2

    .line 399
    const/4 v3, 0x0

    .line 400
    if-nez v2, :cond_f

    .line 401
    .line 402
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 403
    .line 404
    .line 405
    move-result-object v2

    .line 406
    move-object v4, v2

    .line 407
    goto :goto_b

    .line 408
    :cond_f
    move-object v4, v3

    .line 409
    :goto_b
    iget-object v2, v0, LJ4/e1;->q:LJ4/m4;

    .line 410
    .line 411
    iget-object v2, v2, LJ4/m4;->j:Lz3/M;

    .line 412
    .line 413
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 414
    .line 415
    .line 416
    move-result v2

    .line 417
    if-eqz v2, :cond_11

    .line 418
    .line 419
    iget-object v2, v1, LJ4/m4;->j:Lz3/M;

    .line 420
    .line 421
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    if-nez v2, :cond_10

    .line 426
    .line 427
    goto :goto_d

    .line 428
    :cond_10
    :goto_c
    move-object v5, v3

    .line 429
    goto :goto_e

    .line 430
    :cond_11
    :goto_d
    const/4 v2, 0x3

    .line 431
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    goto :goto_c

    .line 436
    :goto_e
    const/4 v3, 0x0

    .line 437
    move-object v2, v8

    .line 438
    invoke-virtual/range {v0 .. v5}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 439
    .line 440
    .line 441
    return-void
.end method

.method public final P(Lz3/w;I)V
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p2, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 16
    .line 17
    .line 18
    new-instance v0, LJ4/W0;

    .line 19
    .line 20
    invoke-direct {v0, p0, p2, p1}, LJ4/W0;-><init>(LJ4/e1;ILz3/w;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, p2, 0x1

    .line 27
    .line 28
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p2, v0, p1}, LJ4/e1;->J0(IILjava/util/List;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final P0(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget v1, v0, LJ4/m4;->z:I

    .line 4
    .line 5
    const/4 v7, 0x1

    .line 6
    if-ne v1, v7, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    move v8, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v8, v1

    .line 12
    :goto_0
    iget-boolean v2, v0, LJ4/m4;->v:Z

    .line 13
    .line 14
    if-ne v2, p1, :cond_1

    .line 15
    .line 16
    if-ne v1, v8, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget-wide v1, p0, LJ4/e1;->F:J

    .line 20
    .line 21
    iget-wide v3, p0, LJ4/e1;->G:J

    .line 22
    .line 23
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    iget-wide v5, v5, LJ4/B;->f:J

    .line 28
    .line 29
    invoke-static/range {v0 .. v6}, LJ4/k4;->c(LJ4/m4;JJJ)J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iput-wide v0, p0, LJ4/e1;->F:J

    .line 34
    .line 35
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    iput-wide v0, p0, LJ4/e1;->G:J

    .line 40
    .line 41
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 42
    .line 43
    invoke-virtual {v0, v7, v8, p1}, LJ4/m4;->d(IIZ)LJ4/m4;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    move-object v1, p0

    .line 55
    invoke-virtual/range {v1 .. v6}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final Q()Lz3/o;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->s:Lz3/o;

    .line 4
    .line 5
    return-object p0
.end method

.method public final Q0(Landroid/view/Surface;II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, LJ4/e1;->x0()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x8

    .line 13
    .line 14
    if-lt v0, v1, :cond_1

    .line 15
    .line 16
    new-instance v0, LJ4/c1;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, LJ4/c1;-><init>(LJ4/e1;Landroid/view/Surface;II)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, LJ4/e1;->i(LJ4/e1$c;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    new-instance p2, LJ4/P;

    .line 26
    .line 27
    invoke-direct {p2, p0, p1}, LJ4/P;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, LJ4/e1;->i(LJ4/e1$c;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final R(II)V
    .locals 2

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/V;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1, p2}, LJ4/V;-><init>(LJ4/e1;II)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object p2, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v0, p2, LJ4/m4;->s:Lz3/o;

    .line 21
    .line 22
    iget v1, p2, LJ4/m4;->t:I

    .line 23
    .line 24
    if-eq v1, p1, :cond_2

    .line 25
    .line 26
    iget v1, v0, Lz3/o;->b:I

    .line 27
    .line 28
    if-gt v1, p1, :cond_2

    .line 29
    .line 30
    iget v0, v0, Lz3/o;->c:I

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    if-gt p1, v0, :cond_2

    .line 35
    .line 36
    :cond_1
    iget-boolean v0, p2, LJ4/m4;->u:Z

    .line 37
    .line 38
    invoke-virtual {p2, p1, v0}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iput-object p2, p0, LJ4/e1;->q:LJ4/m4;

    .line 43
    .line 44
    new-instance p2, LJ4/W;

    .line 45
    .line 46
    invoke-direct {p2, p0, p1}, LJ4/W;-><init>(LJ4/e1;I)V

    .line 47
    .line 48
    .line 49
    const/16 p1, 0x1e

    .line 50
    .line 51
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 52
    .line 53
    invoke-virtual {p0, p1, p2}, LC3/w;->c(ILC3/w$a;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, LC3/w;->b()V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_0
    return-void
.end method

.method public final R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 7

    .line 1
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iput-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-object v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move-object v4, p3

    .line 9
    move-object v5, p4

    .line 10
    move-object v6, p5

    .line 11
    invoke-virtual/range {v0 .. v6}, LJ4/e1;->E0(LJ4/m4;LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final S(Lz3/w;)V
    .locals 8

    .line 1
    const/16 v0, 0x1f

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LJ4/M;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1, p1}, LJ4/M;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v4, -0x1

    .line 24
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    const/4 v7, 0x1

    .line 30
    move-object v2, p0

    .line 31
    invoke-virtual/range {v2 .. v7}, LJ4/e1;->O0(Ljava/util/List;IJZ)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final T(Ljava/util/List;IJ)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;IJ)V"
        }
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v1, LJ4/F;

    .line 11
    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move v4, p2

    .line 15
    move-wide v5, p3

    .line 16
    invoke-direct/range {v1 .. v6}, LJ4/F;-><init>(LJ4/e1;Ljava/util/List;IJ)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v1}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 20
    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    invoke-virtual/range {v2 .. v7}, LJ4/e1;->O0(Ljava/util/List;IJZ)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final U()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-wide v0, p0, LJ4/m4;->D:J

    .line 4
    .line 5
    return-wide v0
.end method

.method public final V(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 16
    .line 17
    .line 18
    new-instance v0, LJ4/I;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1, p2}, LJ4/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, LJ4/e1;->c(ILjava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final W(Lz3/w;J)V
    .locals 7

    .line 1
    const/16 v0, 0x1f

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LJ4/a1;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1, p2, p3}, LJ4/a1;-><init>(LJ4/e1;Lz3/w;J)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v3, -0x1

    .line 23
    const/4 v6, 0x0

    .line 24
    move-object v1, p0

    .line 25
    move-wide v4, p2

    .line 26
    invoke-virtual/range {v1 .. v6}, LJ4/e1;->O0(Ljava/util/List;IJZ)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final X()Lz3/y;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->m:Lz3/y;

    .line 4
    .line 5
    return-object p0
.end method

.method public final Y(Lz3/F$c;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC3/w;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Z()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    invoke-static {p0}, LJ4/e1;->s0(LJ4/m4;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final a()Lz3/D;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->a:Lz3/D;

    .line 4
    .line 5
    return-object p0
.end method

.method public final a0(II)V
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p1, :cond_1

    .line 11
    .line 12
    if-ltz p2, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 18
    .line 19
    .line 20
    new-instance v0, LJ4/u0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1, p2}, LJ4/u0;-><init>(LJ4/e1;II)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, p1, 0x1

    .line 29
    .line 30
    invoke-virtual {p0, p1, v0, p2}, LJ4/e1;->D0(III)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final b(Lz3/E;)V
    .locals 2

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/J0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/J0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v0, v0, LJ4/m4;->g:Lz3/E;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lz3/E;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LJ4/m4;->e(Lz3/E;)LJ4/m4;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 35
    .line 36
    new-instance v0, LG8/l;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-direct {v0, p1, v1}, LG8/l;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    const/16 p1, 0xc

    .line 43
    .line 44
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 45
    .line 46
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, LC3/w;->b()V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public final b0(III)V
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p1, :cond_1

    .line 11
    .line 12
    if-gt p1, p2, :cond_1

    .line 13
    .line 14
    if-ltz p3, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LJ4/c0;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1, p2, p3}, LJ4/c0;-><init>(LJ4/e1;III)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, p2, p3}, LJ4/e1;->D0(III)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final c(ILjava/util/List;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 9
    .line 10
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 11
    .line 12
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v3, -0x1

    .line 20
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p2

    .line 27
    invoke-virtual/range {v1 .. v6}, LJ4/e1;->O0(Ljava/util/List;IJZ)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    move-object v1, p0

    .line 32
    move-object v2, p2

    .line 33
    iget-object p0, v1, LJ4/e1;->q:LJ4/m4;

    .line 34
    .line 35
    iget-object p0, p0, LJ4/m4;->j:Lz3/M;

    .line 36
    .line 37
    invoke-virtual {p0}, Lz3/M;->o()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    move-object v4, v2

    .line 46
    iget-object v2, v1, LJ4/e1;->q:LJ4/m4;

    .line 47
    .line 48
    invoke-virtual {v1}, LJ4/e1;->getCurrentPosition()J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    invoke-virtual {v1}, LJ4/e1;->getContentPosition()J

    .line 53
    .line 54
    .line 55
    move-result-wide v7

    .line 56
    invoke-static/range {v2 .. v8}, LJ4/e1;->z0(LJ4/m4;ILjava/util/List;JJ)LJ4/m4;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    iget-object p0, v1, LJ4/e1;->q:LJ4/m4;

    .line 61
    .line 62
    iget-object p0, p0, LJ4/m4;->j:Lz3/M;

    .line 63
    .line 64
    invoke-virtual {p0}, Lz3/M;->p()Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-eqz p0, :cond_2

    .line 69
    .line 70
    const/4 p0, 0x3

    .line 71
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    :goto_0
    move-object v12, p0

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    const/4 p0, 0x0

    .line 78
    goto :goto_0

    .line 79
    :goto_1
    const/4 p0, 0x0

    .line 80
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    const/4 v10, 0x0

    .line 85
    const/4 v11, 0x0

    .line 86
    move-object v7, v1

    .line 87
    invoke-virtual/range {v7 .. v12}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final c0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LJ4/N;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/N;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 21
    .line 22
    invoke-virtual {v0}, Lz3/M;->o()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p0, v0, p1}, LJ4/e1;->c(ILjava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/e1;->B:LJ4/i4$g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, LJ4/e1;->h:LJ4/e1$e;

    .line 7
    .line 8
    invoke-virtual {v0, v2}, LJ4/i4$g;->removeCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, LJ4/e1;->B:LJ4/i4$g;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LJ4/e1;->A:Landroid/view/Surface;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iput-object v1, p0, LJ4/e1;->A:Landroid/view/Surface;

    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final d0()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-boolean p0, p0, LJ4/m4;->u:Z

    .line 4
    .line 5
    return p0
.end method

.method public final e(Lz3/F$a;Lz3/F$a;)Lz3/F$a;
    .locals 6

    .line 1
    invoke-static {p1, p2}, LJ4/k4;->d(Lz3/F$a;Lz3/F$a;)Lz3/F$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/m4;->s:Lz3/o;

    .line 8
    .line 9
    iget p0, p0, Lz3/o;->a:I

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    const/16 p2, 0x20

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lz3/F$a;->a(I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/16 v1, 0x22

    .line 23
    .line 24
    const/16 v2, 0x1a

    .line 25
    .line 26
    const/16 v3, 0x21

    .line 27
    .line 28
    const/16 v4, 0x19

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    filled-new-array {v4, v3, v2, v1}, [I

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v5, p1, Lz3/F$a;->a:Lz3/q;

    .line 39
    .line 40
    invoke-virtual {v5, v0}, Lz3/q;->a([I)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    :cond_1
    return-object p1

    .line 47
    :cond_2
    new-instance v0, Lz3/F$a$a;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lz3/F$a$a;-><init>(Lz3/F$a;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, v0, Lz3/F$a$a;->a:Lz3/q$a;

    .line 53
    .line 54
    invoke-virtual {p1, p2}, Lz3/q$a;->a(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v4, p0}, Lz3/F$a$a;->c(IZ)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v3, p0}, Lz3/F$a$a;->c(IZ)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2, p0}, Lz3/F$a$a;->c(IZ)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1, p0}, Lz3/F$a$a;->c(IZ)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lz3/F$a$a;->b()Lz3/F$a;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method public final e0(I)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/y0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/y0;-><init>(LJ4/e1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v1, v0, LJ4/m4;->s:Lz3/o;

    .line 21
    .line 22
    iget v2, v0, LJ4/m4;->t:I

    .line 23
    .line 24
    if-eq v2, p1, :cond_2

    .line 25
    .line 26
    iget v2, v1, Lz3/o;->b:I

    .line 27
    .line 28
    if-gt v2, p1, :cond_2

    .line 29
    .line 30
    iget v1, v1, Lz3/o;->c:I

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    if-gt p1, v1, :cond_2

    .line 35
    .line 36
    :cond_1
    iget-boolean v1, v0, LJ4/m4;->u:Z

    .line 37
    .line 38
    invoke-virtual {v0, p1, v1}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 43
    .line 44
    new-instance v0, LJ4/z0;

    .line 45
    .line 46
    invoke-direct {v0, p0, p1}, LJ4/z0;-><init>(LJ4/e1;I)V

    .line 47
    .line 48
    .line 49
    const/16 p1, 0x1e

    .line 50
    .line 51
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, LC3/w;->b()V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_0
    return-void
.end method

.method public final f0(LJ4/i4$g;)V
    .locals 4

    .line 1
    const/16 v0, 0x1b

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez p1, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, LJ4/e1;->d()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1, v2, v2}, LJ4/e1;->Q0(Landroid/view/Surface;II)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v2, v2}, LJ4/e1;->G0(II)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    iget-object v0, p0, LJ4/e1;->B:LJ4/i4$g;

    .line 32
    .line 33
    if-ne v0, p1, :cond_3

    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :cond_3
    invoke-virtual {p0}, LJ4/e1;->d()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LJ4/e1;->B:LJ4/i4$g;

    .line 40
    .line 41
    iget-object v0, p0, LJ4/e1;->h:LJ4/e1$e;

    .line 42
    .line 43
    iput-object v0, p1, LJ4/i4$g;->c:Landroid/view/SurfaceHolder$Callback;

    .line 44
    .line 45
    iget-object v0, p1, LJ4/i4$g;->a:Landroid/view/Surface;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    iput-object v0, p0, LJ4/e1;->A:Landroid/view/Surface;

    .line 56
    .line 57
    iget-object p1, p1, LJ4/i4$g;->b:Landroid/graphics/Rect;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-virtual {p0, v0, v1, v2}, LJ4/e1;->Q0(Landroid/view/Surface;II)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-virtual {p0, v0, p1}, LJ4/e1;->G0(II)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_4
    iput-object v1, p0, LJ4/e1;->A:Landroid/view/Surface;

    .line 83
    .line 84
    invoke-virtual {p0, v1, v2, v2}, LJ4/e1;->Q0(Landroid/view/Surface;II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2, v2}, LJ4/e1;->G0(II)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final g(LJ4/r;LJ4/e1$c;Z)LZf/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/r;",
            "LJ4/e1$c;",
            "Z)",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v1, 0x1f

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LJ4/e1;->E:Landroid/media/session/MediaController;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getTransportControls()Landroid/media/session/MediaController$TransportControls;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST"

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/media/session/MediaController$TransportControls;->sendCustomAction(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    new-instance v0, LJ4/v4;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-direct {v0, v1}, LJ4/v4;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, LJ4/e1;->b:LJ4/q4;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, LJ4/q4;->a(LJ4/v4;)LJ4/q4$a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v2, p0, LJ4/e1;->k:LF/b;

    .line 36
    .line 37
    iget v3, v0, LJ4/q4$a;->h:I

    .line 38
    .line 39
    if-eqz p3, :cond_2

    .line 40
    .line 41
    invoke-virtual {v2}, LF/b;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    if-eqz p3, :cond_1

    .line 46
    .line 47
    iget-object p3, p0, LJ4/e1;->q:LJ4/m4;

    .line 48
    .line 49
    iput-object p3, p0, LJ4/e1;->H:LJ4/m4;

    .line 50
    .line 51
    :cond_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {v2, p0}, LF/b;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_2
    :try_start_0
    invoke-interface {p2, p1, v3}, LJ4/e1$c;->e(LJ4/r;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :catch_0
    move-exception p0

    .line 63
    const-string p1, "Cannot connect to the service or the session is gone"

    .line 64
    .line 65
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {v2, p0}, LF/b;->remove(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    new-instance p0, LJ4/v4;

    .line 76
    .line 77
    const/16 p1, -0x64

    .line 78
    .line 79
    invoke-direct {p0, p1}, LJ4/v4;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v3, p0}, LJ4/q4;->d(ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_3
    const/4 p0, -0x4

    .line 87
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0
.end method

.method public final g0()V
    .locals 3

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LJ3/n;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, v1}, LJ3/n;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 20
    .line 21
    iget-wide v0, v0, LJ4/m4;->D:J

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {p0, v2, v0, v1}, LJ4/e1;->N0(IJ)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final getAudioAttributes()Lz3/f;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->q:Lz3/f;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getBufferedPercentage()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget p0, p0, LJ4/u4;->f:I

    .line 6
    .line 7
    return p0
.end method

.method public final getBufferedPosition()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/u4;->e:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final getContentBufferedPosition()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/u4;->j:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final getContentDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/u4;->i:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final getContentPosition()J
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-boolean v1, v0, LJ4/u4;->b:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/e1;->getCurrentPosition()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    iget-object p0, v0, LJ4/u4;->a:Lz3/F$d;

    .line 15
    .line 16
    iget-wide v0, p0, Lz3/F$d;->g:J

    .line 17
    .line 18
    return-wide v0
.end method

.method public final getCurrentAdGroupIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/u4;->a:Lz3/F$d;

    .line 6
    .line 7
    iget p0, p0, Lz3/F$d;->h:I

    .line 8
    .line 9
    return p0
.end method

.method public final getCurrentAdIndexInAdGroup()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/u4;->a:Lz3/F$d;

    .line 6
    .line 7
    iget p0, p0, Lz3/F$d;->i:I

    .line 8
    .line 9
    return p0
.end method

.method public final getCurrentPeriodIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/u4;->a:Lz3/F$d;

    .line 6
    .line 7
    iget p0, p0, Lz3/F$d;->e:I

    .line 8
    .line 9
    return p0
.end method

.method public final getCurrentPosition()J
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-wide v1, p0, LJ4/e1;->F:J

    .line 4
    .line 5
    iget-wide v3, p0, LJ4/e1;->G:J

    .line 6
    .line 7
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    iget-wide v5, v5, LJ4/B;->f:J

    .line 12
    .line 13
    invoke-static/range {v0 .. v6}, LJ4/k4;->c(LJ4/m4;JJJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, LJ4/e1;->F:J

    .line 18
    .line 19
    return-wide v0
.end method

.method public final getCurrentTimeline()Lz3/M;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->j:Lz3/M;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/u4;->d:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final getPlayWhenReady()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-boolean p0, p0, LJ4/m4;->v:Z

    .line 4
    .line 5
    return p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->g:Lz3/E;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getPlaybackState()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget p0, p0, LJ4/m4;->A:I

    .line 4
    .line 5
    return p0
.end method

.method public final getPlaybackSuppressionReason()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget p0, p0, LJ4/m4;->z:I

    .line 4
    .line 5
    return p0
.end method

.method public final getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget p0, p0, LJ4/m4;->h:I

    .line 4
    .line 5
    return p0
.end method

.method public final getShuffleModeEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-boolean p0, p0, LJ4/m4;->i:Z

    .line 4
    .line 5
    return p0
.end method

.method public final getTotalBufferedDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/u4;->g:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final getVolume()F
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget p0, p0, LJ4/m4;->n:F

    .line 4
    .line 5
    return p0
.end method

.method public final h(LJ4/e1$c;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/e1;->j:LJ4/e1$a;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/e1$a;->b:LJ4/e1;

    .line 4
    .line 5
    iget-object v1, v1, LJ4/e1;->D:LJ4/r;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, LJ4/e1$a;->a:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, LJ4/e1;->D:LJ4/r;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1, v2}, LJ4/e1;->g(LJ4/r;LJ4/e1$c;Z)LZf/q;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final h0()V
    .locals 3

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LG8/v;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LG8/v;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-wide v0, v0, LJ4/m4;->C:J

    .line 21
    .line 22
    neg-long v0, v0

    .line 23
    const/4 v2, 0x7

    .line 24
    invoke-virtual {p0, v2, v0, v1}, LJ4/e1;->N0(IJ)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final i(LJ4/e1$c;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/e1;->j:LJ4/e1$a;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/e1$a;->b:LJ4/e1;

    .line 4
    .line 5
    iget-object v1, v1, LJ4/e1;->D:LJ4/r;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, LJ4/e1$a;->a:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, LJ4/e1;->D:LJ4/r;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1, v2}, LJ4/e1;->g(LJ4/r;LJ4/e1$c;Z)LZf/q;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :try_start_0
    invoke-static {p1}, LJ4/t;->v(LZf/q;)V
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    move-exception v0

    .line 32
    instance-of v1, p1, LJ4/q4$a;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    check-cast p1, LJ4/q4$a;

    .line 37
    .line 38
    iget p1, p1, LJ4/q4$a;->h:I

    .line 39
    .line 40
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, LJ4/e1;->k:LF/b;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, LF/b;->remove(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    new-instance v1, LJ4/v4;

    .line 50
    .line 51
    const/4 v2, -0x1

    .line 52
    invoke-direct {v1, v2}, LJ4/v4;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, LJ4/e1;->b:LJ4/q4;

    .line 56
    .line 57
    invoke-virtual {p0, p1, v1}, LJ4/q4;->d(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    const-string p0, "Synchronous command takes too long on the session side."

    .line 61
    .line 62
    invoke-static {p0, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catch_1
    move-exception p0

    .line 67
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw p1
.end method

.method public final i0()Lz3/y;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->B:Lz3/y;

    .line 4
    .line 5
    return-object p0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-boolean p0, p0, LJ4/m4;->y:Z

    .line 4
    .line 5
    return p0
.end method

.method public final isPlaying()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-boolean p0, p0, LJ4/m4;->x:Z

    .line 4
    .line 5
    return p0
.end method

.method public final isPlayingAd()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 4
    .line 5
    iget-boolean p0, p0, LJ4/u4;->b:Z

    .line 6
    .line 7
    return p0
.end method

.method public final j(F)V
    .locals 2

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/X;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/X;-><init>(LJ4/e1;F)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v0, v0, LJ4/m4;->g:Lz3/E;

    .line 21
    .line 22
    iget v1, v0, Lz3/E;->a:F

    .line 23
    .line 24
    cmpl-float v1, v1, p1

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    new-instance v1, Lz3/E;

    .line 29
    .line 30
    iget v0, v0, Lz3/E;->b:F

    .line 31
    .line 32
    invoke-direct {v1, p1, v0}, Lz3/E;-><init>(FF)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, LJ4/m4;->e(Lz3/E;)LJ4/m4;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 42
    .line 43
    new-instance p1, LJ4/Y;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-direct {p1, v1, v0}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    const/16 v0, 0xc

    .line 50
    .line 51
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 52
    .line 53
    invoke-virtual {p0, v0, p1}, LC3/w;->c(ILC3/w$a;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, LC3/w;->b()V

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    return-void
.end method

.method public final j0(Ljava/util/List;)V
    .locals 7

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LJ4/H;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    const/4 v3, -0x1

    .line 19
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    const/4 v6, 0x1

    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p1

    .line 27
    invoke-virtual/range {v1 .. v6}, LJ4/e1;->O0(Ljava/util/List;IJZ)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final k()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->D:LJ4/r;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final k0()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-wide v0, p0, LJ4/m4;->C:J

    .line 4
    .line 5
    return-wide v0
.end method

.method public final l()V
    .locals 2

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LI6/t;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, v1}, LI6/t;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    const v1, 0x7fffffff

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0, v1}, LJ4/e1;->I0(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final l0()LJ4/s4;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->w:LJ4/s4;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m(Lz3/F$c;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC3/w;->e(Lz3/F$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m0()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->I:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()V
    .locals 4

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, LJ4/Z;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p0, v1}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LJ4/e1;->w0()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, -0x1

    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, LJ4/e1;->w0()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x1

    .line 30
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, v1, v2, v3}, LJ4/e1;->M0(IIJ)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public final n0()V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/e1;->e:LJ4/w4;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/w4;->a:LJ4/w4$a;

    .line 4
    .line 5
    invoke-interface {v1}, LJ4/w4$a;->getType()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, v0, LJ4/w4;->a:LJ4/w4$a;

    .line 10
    .line 11
    iget-object v3, p0, LJ4/e1;->d:Landroid/content/Context;

    .line 12
    .line 13
    iget-object v4, p0, LJ4/e1;->f:Landroid/os/Bundle;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, LJ4/e1;->o:LJ4/e1$d;

    .line 19
    .line 20
    invoke-interface {v2}, LJ4/w4$a;->w()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    check-cast v0, Landroid/os/IBinder;

    .line 28
    .line 29
    sget v1, LJ4/r$a;->f:I

    .line 30
    .line 31
    const-string v1, "androidx.media3.session.IMediaSession"

    .line 32
    .line 33
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    instance-of v2, v1, LJ4/r;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    check-cast v1, LJ4/r;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v1, LJ4/r$a$a;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, v1, LJ4/r$a$a;->f:Landroid/os/IBinder;

    .line 52
    .line 53
    :goto_0
    iget-object v0, p0, LJ4/e1;->b:LJ4/q4;

    .line 54
    .line 55
    invoke-virtual {v0}, LJ4/q4;->b()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    new-instance v2, LJ4/l;

    .line 60
    .line 61
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    iget-object v6, p0, LJ4/e1;->a:LJ4/B;

    .line 70
    .line 71
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-direct {v2, v3, v5, v4}, LJ4/l;-><init>(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 75
    .line 76
    .line 77
    :try_start_0
    iget-object v3, p0, LJ4/e1;->c:LJ4/z1;

    .line 78
    .line 79
    invoke-virtual {v2}, LJ4/l;->b()Landroid/os/Bundle;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-interface {v1, v3, v0, v2}, LJ4/r;->c1(LJ4/q;ILandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :catch_0
    move-exception v0

    .line 88
    const-string v1, "Failed to call connection request."

    .line 89
    .line 90
    invoke-static {v1, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_1
    new-instance v1, LJ4/e1$d;

    .line 95
    .line 96
    invoke-direct {v1, p0, v4}, LJ4/e1$d;-><init>(LJ4/e1;Landroid/os/Bundle;)V

    .line 97
    .line 98
    .line 99
    iput-object v1, p0, LJ4/e1;->o:LJ4/e1$d;

    .line 100
    .line 101
    const-string v1, "bind to "

    .line 102
    .line 103
    new-instance v4, Landroid/content/Intent;

    .line 104
    .line 105
    const-string v5, "androidx.media3.session.MediaSessionService"

    .line 106
    .line 107
    invoke-direct {v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v2}, LJ4/w4$a;->v()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-interface {v2}, LJ4/w4$a;->x()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v4, v5, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 119
    .line 120
    .line 121
    :try_start_1
    iget-object v2, p0, LJ4/e1;->o:LJ4/e1$d;

    .line 122
    .line 123
    const/16 v5, 0x1001

    .line 124
    .line 125
    invoke-virtual {v3, v4, v2, v5}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_2

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v3, " failed"

    .line 141
    .line 142
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :catch_1
    move-exception v2

    .line 154
    new-instance v3, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v0, " not allowed"

    .line 163
    .line 164
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-static {v0, v2}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    :goto_1
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    new-instance v1, LJ4/m0;

    .line 186
    .line 187
    const/4 v2, 0x0

    .line 188
    invoke-direct {v1, p0, v2}, LJ4/m0;-><init>(Ljava/lang/Object;I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, LJ4/B;->p0(Ljava/lang/Runnable;)V

    .line 192
    .line 193
    .line 194
    :goto_2
    return-void
.end method

.method public final o(IZ)V
    .locals 1

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/a0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2, p1}, LJ4/a0;-><init>(LJ4/e1;ZI)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-boolean v0, p1, LJ4/m4;->u:Z

    .line 21
    .line 22
    if-eq v0, p2, :cond_1

    .line 23
    .line 24
    iget v0, p1, LJ4/m4;->t:I

    .line 25
    .line 26
    invoke-virtual {p1, v0, p2}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 31
    .line 32
    new-instance p1, LJ4/b0;

    .line 33
    .line 34
    invoke-direct {p1, p0, p2}, LJ4/b0;-><init>(LJ4/e1;Z)V

    .line 35
    .line 36
    .line 37
    const/16 p2, 0x1e

    .line 38
    .line 39
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 40
    .line 41
    invoke-virtual {p0, p2, p1}, LC3/w;->c(ILC3/w$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LC3/w;->b()V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final o0()LUf/E;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/E<",
            "LJ4/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LJ4/e1;->u:LUf/l0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LC2/f;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget v1, v0, LJ4/m4;->t:I

    .line 21
    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 23
    .line 24
    iget-object v2, v0, LJ4/m4;->s:Lz3/o;

    .line 25
    .line 26
    iget v2, v2, Lz3/o;->b:I

    .line 27
    .line 28
    if-lt v1, v2, :cond_1

    .line 29
    .line 30
    iget-boolean v2, v0, LJ4/m4;->u:Z

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 37
    .line 38
    new-instance v0, LJ4/A0;

    .line 39
    .line 40
    invoke-direct {v0, p0, v1}, LJ4/A0;-><init>(LJ4/e1;I)V

    .line 41
    .line 42
    .line 43
    const/16 v1, 0x1e

    .line 44
    .line 45
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 46
    .line 47
    invoke-virtual {p0, v1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, LC3/w;->b()V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    return-void
.end method

.method public final p0(LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/e1;->x0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, LJ4/e1;->x0()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ge v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, LJ4/e1;->p0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance v0, LJ4/T0;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1, p2}, LJ4/T0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1, v0}, LJ4/e1;->r0(LJ4/r4;LJ4/e1$c;)LZf/q;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    new-instance v0, LJ4/T;

    .line 30
    .line 31
    invoke-direct {v0, p0, p1, p2}, LJ4/T;-><init>(LJ4/e1;LJ4/r4;Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1, v0}, LJ4/e1;->r0(LJ4/r4;LJ4/e1$c;)LZf/q;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public final pause()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, LG8/w;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, p0, v1}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0}, LJ4/e1;->P0(Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final play()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const-string p0, "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground."

    .line 9
    .line 10
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v1, LI3/B;

    .line 15
    .line 16
    invoke-direct {v1, p0}, LI3/B;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, LJ4/e1;->P0(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final prepare()V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v1, LJ4/k0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, LJ4/k0;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v1}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget v2, v1, LJ4/m4;->A:I

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    if-ne v2, v3, :cond_2

    .line 24
    .line 25
    iget-object v2, v1, LJ4/m4;->j:Lz3/M;

    .line 26
    .line 27
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    :cond_1
    const/4 v2, 0x0

    .line 35
    invoke-virtual {v1, v0, v2}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v8, 0x0

    .line 43
    move-object v3, p0

    .line 44
    invoke-virtual/range {v3 .. v8}, LJ4/e1;->R0(LJ4/m4;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public final q(I)V
    .locals 2

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/h0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/h0;-><init>(LJ4/e1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget v0, p1, LJ4/m4;->t:I

    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    iget-object v1, p1, LJ4/m4;->s:Lz3/o;

    .line 25
    .line 26
    iget v1, v1, Lz3/o;->c:I

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    if-gt v0, v1, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    return-void

    .line 34
    :cond_2
    :goto_1
    iget-boolean v1, p1, LJ4/m4;->u:Z

    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 41
    .line 42
    new-instance p1, LJ4/i0;

    .line 43
    .line 44
    invoke-direct {p1, p0, v0}, LJ4/i0;-><init>(LJ4/e1;I)V

    .line 45
    .line 46
    .line 47
    const/16 v0, 0x1e

    .line 48
    .line 49
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 50
    .line 51
    invoke-virtual {p0, v0, p1}, LC3/w;->c(ILC3/w$a;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, LC3/w;->b()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final q0()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->f:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r(Lz3/w;)V
    .locals 8

    .line 1
    const/16 v0, 0x1f

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LJ4/X0;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1, p1}, LJ4/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v7, 0x1

    .line 24
    const/4 v4, -0x1

    .line 25
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    move-object v2, p0

    .line 31
    invoke-virtual/range {v2 .. v7}, LJ4/e1;->O0(Ljava/util/List;IJZ)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final r0(LJ4/r4;LJ4/e1$c;)LZf/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/r4;",
            "LJ4/e1$c;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p1, LJ4/r4;->a:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v0, v1

    .line 9
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LJ4/e1;->w:LJ4/s4;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, LJ4/s4;->a:LUf/L;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object p1, p1, LJ4/r4;->b:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p1}, LJ4/f;->n(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, "Controller isn\'t allowed to call custom session command:"

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, LC3/x;->g(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iget-object p1, p0, LJ4/e1;->D:LJ4/r;

    .line 45
    .line 46
    :goto_1
    invoke-virtual {p0, p1, p2, v1}, LJ4/e1;->g(LJ4/r;LJ4/e1$c;Z)LZf/q;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final release()V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/e1;->D:LJ4/r;

    .line 2
    .line 3
    iget-boolean v1, p0, LJ4/e1;->p:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, LJ4/e1;->p:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iput-object v2, p0, LJ4/e1;->n:LJ4/w4;

    .line 13
    .line 14
    iget-object v3, p0, LJ4/e1;->m:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LJ4/e1;->d()V

    .line 20
    .line 21
    .line 22
    iget-object v3, p0, LJ4/e1;->j:LJ4/e1$a;

    .line 23
    .line 24
    iget-object v4, v3, LJ4/e1$a;->a:Landroid/os/Handler;

    .line 25
    .line 26
    invoke-virtual {v4, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, LJ4/e1$a;->a()V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {v4, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, LJ4/e1;->D:LJ4/r;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1}, Landroid/os/IBinder;->isBinderAlive()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    iget-object v1, p0, LJ4/e1;->b:LJ4/q4;

    .line 53
    .line 54
    invoke-virtual {v1}, LJ4/q4;->b()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    :try_start_0
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    iget-object v4, p0, LJ4/e1;->g:LJ4/g0;

    .line 63
    .line 64
    const/4 v5, 0x0

    .line 65
    invoke-interface {v3, v4, v5}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    .line 66
    .line 67
    .line 68
    iget-object v3, p0, LJ4/e1;->c:LJ4/z1;

    .line 69
    .line 70
    invoke-interface {v0, v3, v1}, LJ4/r;->H(LJ4/q;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    :catch_0
    :cond_2
    iget-object v0, p0, LJ4/e1;->i:LC3/w;

    .line 74
    .line 75
    invoke-virtual {v0}, LC3/w;->d()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LJ4/e1;->b:LJ4/q4;

    .line 79
    .line 80
    new-instance v1, LJ4/Y0;

    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    invoke-direct {v1, p0, v3}, LJ4/Y0;-><init>(Ljava/lang/Object;I)V

    .line 84
    .line 85
    .line 86
    iget-object p0, v0, LJ4/q4;->a:Ljava/lang/Object;

    .line 87
    .line 88
    monitor-enter p0

    .line 89
    :try_start_1
    invoke-static {v2}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    iput-object v2, v0, LJ4/q4;->e:Landroid/os/Handler;

    .line 94
    .line 95
    iput-object v1, v0, LJ4/q4;->d:LJ4/Y0;

    .line 96
    .line 97
    iget-object v1, v0, LJ4/q4;->c:LF/a;

    .line 98
    .line 99
    invoke-virtual {v1}, LF/b0;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_3

    .line 104
    .line 105
    invoke-virtual {v0}, LJ4/q4;->c()V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :catchall_0
    move-exception v0

    .line 110
    goto :goto_2

    .line 111
    :cond_3
    new-instance v1, LJ4/p4;

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    invoke-direct {v1, v0, v3}, LJ4/p4;-><init>(Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    const-wide/16 v3, 0x7530

    .line 118
    .line 119
    invoke-virtual {v2, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 120
    .line 121
    .line 122
    :goto_0
    monitor-exit p0

    .line 123
    :goto_1
    return-void

    .line 124
    :goto_2
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    throw v0
.end method

.method public final s(IILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p1, :cond_1

    .line 11
    .line 12
    if-gt p1, p2, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 18
    .line 19
    .line 20
    new-instance v0, LJ4/b1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3, p1, p2}, LJ4/b1;-><init>(LJ4/e1;Ljava/util/List;II)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2, p3}, LJ4/e1;->J0(IILjava/util/List;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final seekTo(IJ)V
    .locals 2

    const/16 v0, 0xa

    .line 5
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    if-ltz p1, :cond_1

    move v1, v0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 7
    new-instance v1, LJ4/V0;

    invoke-direct {v1, p0, p1, p2, p3}, LJ4/V0;-><init>(LJ4/e1;IJ)V

    invoke-virtual {p0, v1}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 8
    invoke-virtual {p0, p1, v0, p2, p3}, LJ4/e1;->M0(IIJ)V

    return-void
.end method

.method public final seekTo(J)V
    .locals 2

    const/4 v0, 0x5

    .line 1
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, LJ4/R0;

    invoke-direct {v0, p0, p1, p2}, LJ4/R0;-><init>(LJ4/e1;J)V

    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 3
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    invoke-static {v0}, LJ4/e1;->s0(LJ4/m4;)I

    move-result v0

    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, v0, v1, p1, p2}, LJ4/e1;->M0(IIJ)V

    return-void
.end method

.method public final seekToDefaultPosition()V
    .locals 4

    const/4 v0, 0x4

    .line 1
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, LJ4/U;

    invoke-direct {v0, p0}, LJ4/U;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 3
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    invoke-static {v0}, LJ4/e1;->s0(LJ4/m4;)I

    move-result v0

    const/4 v1, 0x1

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    invoke-virtual {p0, v0, v1, v2, v3}, LJ4/e1;->M0(IIJ)V

    return-void
.end method

.method public final seekToDefaultPosition(I)V
    .locals 3

    const/16 v0, 0xa

    .line 5
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    if-ltz p1, :cond_1

    move v1, v0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 7
    new-instance v1, LJ4/E;

    invoke-direct {v1, p0, p1}, LJ4/E;-><init>(LJ4/e1;I)V

    invoke-virtual {p0, v1}, LJ4/e1;->h(LJ4/e1$c;)V

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    invoke-virtual {p0, p1, v0, v1, v2}, LJ4/e1;->M0(IIJ)V

    return-void
.end method

.method public final setPlayWhenReady(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string p0, "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground."

    .line 11
    .line 12
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    new-instance v0, LJ4/t0;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, LJ4/t0;-><init>(LJ4/e1;Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ4/e1;->P0(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 2

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/w0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/w0;-><init>(LJ4/e1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget v1, v0, LJ4/m4;->h:I

    .line 21
    .line 22
    if-eq v1, p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LJ4/m4;->i(I)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 29
    .line 30
    new-instance v0, LJ4/x0;

    .line 31
    .line 32
    invoke-direct {v0, p1}, LJ4/x0;-><init>(I)V

    .line 33
    .line 34
    .line 35
    const/16 p1, 0x8

    .line 36
    .line 37
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 38
    .line 39
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, LC3/w;->b()V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
.end method

.method public final setShuffleModeEnabled(Z)V
    .locals 2

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/d0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/d0;-><init>(LJ4/e1;Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-boolean v1, v0, LJ4/m4;->i:Z

    .line 21
    .line 22
    if-eq v1, p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LJ4/m4;->k(Z)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 29
    .line 30
    new-instance v0, LJ4/e0;

    .line 31
    .line 32
    invoke-direct {v0, p1}, LJ4/e0;-><init>(Z)V

    .line 33
    .line 34
    .line 35
    const/16 p1, 0x9

    .line 36
    .line 37
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 38
    .line 39
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, LC3/w;->b()V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
.end method

.method public final setVideoSurface(Landroid/view/Surface;)V
    .locals 1

    .line 1
    const/16 v0, 0x1b

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, LJ4/e1;->d()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LJ4/e1;->A:Landroid/view/Surface;

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, -0x1

    .line 20
    :goto_0
    invoke-virtual {p0, p1, v0, v0}, LJ4/e1;->Q0(Landroid/view/Surface;II)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0, v0}, LJ4/e1;->G0(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final setVolume(F)V
    .locals 2

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/o0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/o0;-><init>(LJ4/e1;F)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget v1, v0, LJ4/m4;->n:F

    .line 21
    .line 22
    cmpl-float v1, v1, p1

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, p1}, LJ4/m4;->p(F)LJ4/m4;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 31
    .line 32
    new-instance v0, LJ4/p0;

    .line 33
    .line 34
    invoke-direct {v0, p1}, LJ4/p0;-><init>(F)V

    .line 35
    .line 36
    .line 37
    const/16 p1, 0x16

    .line 38
    .line 39
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LC3/w;->b()V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final stop()V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, LJ4/e1;->y0(I)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :cond_0
    new-instance v1, LJ4/j0;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, v0, v2}, LJ4/j0;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, LJ4/e1;->q:LJ4/m4;

    .line 22
    .line 23
    new-instance v2, LJ4/u4;

    .line 24
    .line 25
    iget-object v3, v0, LJ4/e1;->q:LJ4/m4;

    .line 26
    .line 27
    iget-object v3, v3, LJ4/m4;->c:LJ4/u4;

    .line 28
    .line 29
    iget-object v4, v3, LJ4/u4;->a:Lz3/F$d;

    .line 30
    .line 31
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 32
    .line 33
    .line 34
    move-result-wide v5

    .line 35
    iget-object v7, v0, LJ4/e1;->q:LJ4/m4;

    .line 36
    .line 37
    iget-object v7, v7, LJ4/m4;->c:LJ4/u4;

    .line 38
    .line 39
    iget-wide v8, v7, LJ4/u4;->d:J

    .line 40
    .line 41
    iget-object v7, v7, LJ4/u4;->a:Lz3/F$d;

    .line 42
    .line 43
    iget-wide v10, v7, Lz3/F$d;->f:J

    .line 44
    .line 45
    move-wide v12, v10

    .line 46
    invoke-static {v12, v13, v8, v9}, LJ4/k4;->b(JJ)I

    .line 47
    .line 48
    .line 49
    move-result v11

    .line 50
    iget-object v7, v0, LJ4/e1;->q:LJ4/m4;

    .line 51
    .line 52
    iget-object v7, v7, LJ4/m4;->c:LJ4/u4;

    .line 53
    .line 54
    iget-wide v14, v7, LJ4/u4;->h:J

    .line 55
    .line 56
    iget-object v10, v7, LJ4/u4;->a:Lz3/F$d;

    .line 57
    .line 58
    move-object/from16 v16, v4

    .line 59
    .line 60
    move-wide/from16 v17, v5

    .line 61
    .line 62
    iget-wide v4, v10, Lz3/F$d;->f:J

    .line 63
    .line 64
    move-wide/from16 v19, v8

    .line 65
    .line 66
    move-wide v9, v12

    .line 67
    const-wide/16 v12, 0x0

    .line 68
    .line 69
    iget-boolean v3, v3, LJ4/u4;->b:Z

    .line 70
    .line 71
    iget-wide v6, v7, LJ4/u4;->i:J

    .line 72
    .line 73
    move-wide/from16 v21, v4

    .line 74
    .line 75
    move v4, v3

    .line 76
    move-object/from16 v3, v16

    .line 77
    .line 78
    move-wide/from16 v23, v17

    .line 79
    .line 80
    move-wide/from16 v25, v19

    .line 81
    .line 82
    move-wide/from16 v18, v21

    .line 83
    .line 84
    move-wide/from16 v16, v6

    .line 85
    .line 86
    move-wide/from16 v5, v23

    .line 87
    .line 88
    move-wide/from16 v7, v25

    .line 89
    .line 90
    invoke-direct/range {v2 .. v19}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v2}, LJ4/m4;->j(LJ4/u4;)LJ4/m4;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iput-object v1, v0, LJ4/e1;->q:LJ4/m4;

    .line 98
    .line 99
    iget v2, v1, LJ4/m4;->A:I

    .line 100
    .line 101
    const/4 v3, 0x1

    .line 102
    if-eq v2, v3, :cond_1

    .line 103
    .line 104
    iget-object v2, v1, LJ4/m4;->a:Lz3/D;

    .line 105
    .line 106
    invoke-virtual {v1, v3, v2}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iput-object v1, v0, LJ4/e1;->q:LJ4/m4;

    .line 111
    .line 112
    new-instance v1, LJ3/A;

    .line 113
    .line 114
    const/4 v2, 0x1

    .line 115
    invoke-direct {v1, v2}, LJ3/A;-><init>(I)V

    .line 116
    .line 117
    .line 118
    const/4 v2, 0x4

    .line 119
    iget-object v0, v0, LJ4/e1;->i:LC3/w;

    .line 120
    .line 121
    invoke-virtual {v0, v2, v1}, LC3/w;->c(ILC3/w$a;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, LC3/w;->b()V

    .line 125
    .line 126
    .line 127
    :cond_1
    :goto_0
    return-void
.end method

.method public final t(I)V
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 16
    .line 17
    .line 18
    new-instance v0, LJ4/S0;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1}, LJ4/S0;-><init>(LJ4/e1;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, p1, 0x1

    .line 27
    .line 28
    invoke-virtual {p0, p1, v0}, LJ4/e1;->I0(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public t0()LJ4/B;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->a:LJ4/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public final u(Lz3/f;Z)V
    .locals 1

    .line 1
    const/16 v0, 0x23

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/B0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1, p2}, LJ4/B0;-><init>(LJ4/e1;Lz3/f;Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object p2, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object p2, p2, LJ4/m4;->q:Lz3/f;

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Lz3/f;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-nez p2, :cond_1

    .line 27
    .line 28
    iget-object p2, p0, LJ4/e1;->q:LJ4/m4;

    .line 29
    .line 30
    invoke-virtual {p2, p1}, LJ4/m4;->a(Lz3/f;)LJ4/m4;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p0, LJ4/e1;->q:LJ4/m4;

    .line 35
    .line 36
    new-instance p2, LD9/o;

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-direct {p2, p1, v0}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    const/16 p1, 0x14

    .line 43
    .line 44
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2}, LC3/w;->c(ILC3/w$a;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, LC3/w;->b()V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public final u0()I
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, -0x1

    .line 12
    return p0

    .line 13
    :cond_0
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 14
    .line 15
    iget-object v1, v0, LJ4/m4;->j:Lz3/M;

    .line 16
    .line 17
    invoke-static {v0}, LJ4/e1;->s0(LJ4/m4;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 22
    .line 23
    iget v2, p0, LJ4/m4;->h:I

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    if-ne v2, v3, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    :cond_1
    iget-boolean p0, p0, LJ4/m4;->i:Z

    .line 30
    .line 31
    invoke-virtual {v1, v0, v2, p0}, Lz3/M;->e(IIZ)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method

.method public final v(II)V
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-ltz p1, :cond_1

    .line 11
    .line 12
    if-lt p2, p1, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 18
    .line 19
    .line 20
    new-instance v0, LJ4/D0;

    .line 21
    .line 22
    invoke-direct {v0, p1, p2, p0}, LJ4/D0;-><init>(IILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, LJ4/e1;->I0(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final v0(Lz3/M;IJ)LJ4/e1$b;
    .locals 5

    .line 1
    invoke-virtual {p1}, Lz3/M;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Lz3/M$d;

    .line 9
    .line 10
    invoke-direct {v0}, Lz3/M$d;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lz3/M$b;

    .line 14
    .line 15
    invoke-direct {v1}, Lz3/M$b;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v2, -0x1

    .line 19
    if-eq p2, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lz3/M;->o()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-lt p2, v2, :cond_2

    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 28
    .line 29
    iget-boolean p0, p0, LJ4/m4;->i:Z

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Lz3/M;->a(Z)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    const-wide/16 p3, 0x0

    .line 36
    .line 37
    invoke-virtual {p1, p2, v0, p3, p4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-wide p3, p0, Lz3/M$d;->m:J

    .line 42
    .line 43
    invoke-static {p3, p4}, LC3/d0;->e0(J)J

    .line 44
    .line 45
    .line 46
    move-result-wide p3

    .line 47
    :cond_2
    invoke-static {p3, p4}, LC3/d0;->N(J)J

    .line 48
    .line 49
    .line 50
    move-result-wide p3

    .line 51
    invoke-virtual {p1}, Lz3/M;->o()I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    invoke-static {p2, p0}, LF3/m;->s(II)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p2, v0}, Lz3/M;->n(ILz3/M$d;)V

    .line 59
    .line 60
    .line 61
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    cmp-long p0, p3, v2

    .line 67
    .line 68
    if-nez p0, :cond_3

    .line 69
    .line 70
    iget-wide p3, v0, Lz3/M$d;->m:J

    .line 71
    .line 72
    cmp-long p0, p3, v2

    .line 73
    .line 74
    if-nez p0, :cond_3

    .line 75
    .line 76
    :goto_0
    const/4 p0, 0x0

    .line 77
    return-object p0

    .line 78
    :cond_3
    iget p0, v0, Lz3/M$d;->o:I

    .line 79
    .line 80
    const/4 p2, 0x0

    .line 81
    invoke-virtual {p1, p0, v1, p2}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 82
    .line 83
    .line 84
    :goto_1
    iget v2, v0, Lz3/M$d;->p:I

    .line 85
    .line 86
    if-ge p0, v2, :cond_4

    .line 87
    .line 88
    iget-wide v2, v1, Lz3/M$b;->e:J

    .line 89
    .line 90
    cmp-long v2, v2, p3

    .line 91
    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    add-int/lit8 v2, p0, 0x1

    .line 95
    .line 96
    invoke-virtual {p1, v2, v1, p2}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    iget-wide v3, v3, Lz3/M$b;->e:J

    .line 101
    .line 102
    cmp-long v3, v3, p3

    .line 103
    .line 104
    if-gtz v3, :cond_4

    .line 105
    .line 106
    move p0, v2

    .line 107
    goto :goto_1

    .line 108
    :cond_4
    invoke-virtual {p1, p0, v1, p2}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 109
    .line 110
    .line 111
    iget-wide p1, v1, Lz3/M$b;->e:J

    .line 112
    .line 113
    sub-long/2addr p3, p1

    .line 114
    new-instance p1, LJ4/e1$b;

    .line 115
    .line 116
    invoke-direct {p1, p0, p3, p4}, LJ4/e1$b;-><init>(IJ)V

    .line 117
    .line 118
    .line 119
    return-object p1
.end method

.method public final w()V
    .locals 10

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    new-instance v0, LG8/t;

    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    invoke-direct {v0, p0, v1}, LG8/t;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 21
    .line 22
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_5

    .line 27
    .line 28
    invoke-virtual {p0}, LJ4/e1;->isPlayingAd()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0}, LJ4/e1;->w0()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v2, -0x1

    .line 40
    if-eq v1, v2, :cond_2

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x0

    .line 45
    :goto_0
    iget-object v2, p0, LJ4/e1;->q:LJ4/m4;

    .line 46
    .line 47
    invoke-static {v2}, LJ4/e1;->s0(LJ4/m4;)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    new-instance v3, Lz3/M$d;

    .line 52
    .line 53
    invoke-direct {v3}, Lz3/M$d;-><init>()V

    .line 54
    .line 55
    .line 56
    const-wide/16 v4, 0x0

    .line 57
    .line 58
    invoke-virtual {v0, v2, v3, v4, v5}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-boolean v2, v0, Lz3/M$d;->j:Z

    .line 63
    .line 64
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    const/4 v3, 0x1

    .line 70
    if-eqz v2, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0}, Lz3/M$d;->a()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    invoke-virtual {p0}, LJ4/e1;->w0()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-virtual {p0, v0, v3, v6, v7}, LJ4/e1;->M0(IIJ)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    if-eqz v1, :cond_4

    .line 89
    .line 90
    invoke-virtual {p0}, LJ4/e1;->getCurrentPosition()J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    iget-object v2, p0, LJ4/e1;->q:LJ4/m4;

    .line 95
    .line 96
    iget-wide v8, v2, LJ4/m4;->E:J

    .line 97
    .line 98
    cmp-long v0, v0, v8

    .line 99
    .line 100
    if-gtz v0, :cond_4

    .line 101
    .line 102
    invoke-virtual {p0}, LJ4/e1;->w0()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    invoke-virtual {p0, v0, v3, v6, v7}, LJ4/e1;->M0(IIJ)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_4
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 111
    .line 112
    invoke-static {v0}, LJ4/e1;->s0(LJ4/m4;)I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    invoke-virtual {p0, v0, v3, v4, v5}, LJ4/e1;->M0(IIJ)V

    .line 117
    .line 118
    .line 119
    :cond_5
    :goto_1
    return-void
.end method

.method public final w0()I
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, -0x1

    .line 12
    return p0

    .line 13
    :cond_0
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 14
    .line 15
    iget-object v1, v0, LJ4/m4;->j:Lz3/M;

    .line 16
    .line 17
    invoke-static {v0}, LJ4/e1;->s0(LJ4/m4;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object p0, p0, LJ4/e1;->q:LJ4/m4;

    .line 22
    .line 23
    iget v2, p0, LJ4/m4;->h:I

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    if-ne v2, v3, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    :cond_1
    iget-boolean p0, p0, LJ4/m4;->i:Z

    .line 30
    .line 31
    invoke-virtual {v1, v0, v2, p0}, Lz3/M;->k(IIZ)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method

.method public final x()V
    .locals 4

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, LJ4/e1;->q:LJ4/m4;

    .line 11
    .line 12
    iget v0, v0, LJ4/m4;->o:F

    .line 13
    .line 14
    new-instance v1, LJ4/q0;

    .line 15
    .line 16
    invoke-direct {v1, p0, v0}, LJ4/q0;-><init>(LJ4/e1;F)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 23
    .line 24
    iget v2, v1, LJ4/m4;->n:F

    .line 25
    .line 26
    iget v3, v1, LJ4/m4;->o:F

    .line 27
    .line 28
    cmpl-float v3, v2, v3

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    cmpl-float v2, v2, v3

    .line 34
    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1, v0}, LJ4/m4;->p(F)LJ4/m4;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, LJ4/e1;->q:LJ4/m4;

    .line 42
    .line 43
    new-instance v1, LJ4/r0;

    .line 44
    .line 45
    invoke-direct {v1, v0}, LJ4/r0;-><init>(F)V

    .line 46
    .line 47
    .line 48
    const/16 v0, 0x16

    .line 49
    .line 50
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 51
    .line 52
    invoke-virtual {p0, v0, v1}, LC3/w;->c(ILC3/w$a;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, LC3/w;->b()V

    .line 56
    .line 57
    .line 58
    :cond_1
    :goto_0
    return-void
.end method

.method public final x0()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->n:LJ4/w4;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/w4;->a:LJ4/w4$a;

    .line 7
    .line 8
    invoke-interface {p0}, LJ4/w4$a;->y()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final y()V
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LC2/c;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-direct {v0, p0, v1}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LJ4/e1;->u0()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, -0x1

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, LJ4/e1;->u0()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x1

    .line 31
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0, v1, v2, v3}, LJ4/e1;->M0(IIJ)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    return-void
.end method

.method public final y0(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/e1;->z:Lz3/F$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz3/F$a;->a(I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const-string p0, "Controller isn\'t allowed to call command= "

    .line 10
    .line 11
    invoke-static {p1, p0}, LA3/f;->f(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final z(I)V
    .locals 2

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/e1;->y0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LJ4/v0;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, LJ4/v0;-><init>(LJ4/e1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, LJ4/e1;->h(LJ4/e1$c;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 19
    .line 20
    iget v0, p1, LJ4/m4;->t:I

    .line 21
    .line 22
    add-int/lit8 v0, v0, -0x1

    .line 23
    .line 24
    iget-object v1, p1, LJ4/m4;->s:Lz3/o;

    .line 25
    .line 26
    iget v1, v1, Lz3/o;->b:I

    .line 27
    .line 28
    if-lt v0, v1, :cond_1

    .line 29
    .line 30
    iget-boolean v1, p1, LJ4/m4;->u:Z

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, LJ4/e1;->q:LJ4/m4;

    .line 37
    .line 38
    new-instance p1, LJ4/C0;

    .line 39
    .line 40
    invoke-direct {p1, p0, v0}, LJ4/C0;-><init>(LJ4/e1;I)V

    .line 41
    .line 42
    .line 43
    const/16 v0, 0x1e

    .line 44
    .line 45
    iget-object p0, p0, LJ4/e1;->i:LC3/w;

    .line 46
    .line 47
    invoke-virtual {p0, v0, p1}, LC3/w;->c(ILC3/w$a;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, LC3/w;->b()V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    return-void
.end method
