.class public final LG4/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG4/J$a;,
        LG4/J$b;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LC3/U;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LC3/K;

.field public final e:Landroid/util/SparseIntArray;

.field public final f:LG4/i;

.field public final g:Lw4/n$a;

.field public final h:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LG4/K;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Landroid/util/SparseBooleanArray;

.field public final j:Landroid/util/SparseBooleanArray;

.field public final k:LG4/H;

.field public l:LG4/G;

.field public m:LZ3/p;

.field public n:I

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:LG4/K;

.field public s:I

.field public t:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(IILw4/n$a;LC3/U;LG4/i;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, LG4/J;->f:LG4/i;

    .line 5
    .line 6
    iput p1, p0, LG4/J;->a:I

    .line 7
    .line 8
    iput p2, p0, LG4/J;->b:I

    .line 9
    .line 10
    iput-object p3, p0, LG4/J;->g:Lw4/n$a;

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    if-eq p1, p2, :cond_1

    .line 14
    .line 15
    const/4 p2, 0x2

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LG4/J;->c:Ljava/util/List;

    .line 25
    .line 26
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    invoke-static {p4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LG4/J;->c:Ljava/util/List;

    .line 35
    .line 36
    :goto_1
    new-instance p1, LC3/K;

    .line 37
    .line 38
    const/16 p2, 0x24b8

    .line 39
    .line 40
    new-array p2, p2, [B

    .line 41
    .line 42
    const/4 p3, 0x0

    .line 43
    invoke-direct {p1, p2, p3}, LC3/K;-><init>([BI)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, LG4/J;->d:LC3/K;

    .line 47
    .line 48
    new-instance p1, Landroid/util/SparseBooleanArray;

    .line 49
    .line 50
    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, LG4/J;->i:Landroid/util/SparseBooleanArray;

    .line 54
    .line 55
    new-instance p2, Landroid/util/SparseBooleanArray;

    .line 56
    .line 57
    invoke-direct {p2}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object p2, p0, LG4/J;->j:Landroid/util/SparseBooleanArray;

    .line 61
    .line 62
    new-instance p2, Landroid/util/SparseArray;

    .line 63
    .line 64
    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p2, p0, LG4/J;->h:Landroid/util/SparseArray;

    .line 68
    .line 69
    new-instance p4, Landroid/util/SparseIntArray;

    .line 70
    .line 71
    invoke-direct {p4}, Landroid/util/SparseIntArray;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object p4, p0, LG4/J;->e:Landroid/util/SparseIntArray;

    .line 75
    .line 76
    new-instance p4, LG4/H;

    .line 77
    .line 78
    invoke-direct {p4}, LG4/H;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p4, p0, LG4/J;->k:LG4/H;

    .line 82
    .line 83
    sget-object p4, LZ3/p;->q:LZ3/p$a;

    .line 84
    .line 85
    iput-object p4, p0, LG4/J;->m:LZ3/p;

    .line 86
    .line 87
    const/4 p4, -0x1

    .line 88
    iput p4, p0, LG4/J;->t:I

    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/util/SparseArray;->clear()V

    .line 94
    .line 95
    .line 96
    new-instance p1, Landroid/util/SparseArray;

    .line 97
    .line 98
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 102
    .line 103
    .line 104
    move-result p4

    .line 105
    move p5, p3

    .line 106
    :goto_2
    if-ge p5, p4, :cond_2

    .line 107
    .line 108
    invoke-virtual {p1, p5}, Landroid/util/SparseArray;->keyAt(I)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    invoke-virtual {p1, p5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, LG4/K;

    .line 117
    .line 118
    invoke-virtual {p2, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    add-int/lit8 p5, p5, 0x1

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_2
    new-instance p1, LG4/D;

    .line 125
    .line 126
    new-instance p4, LG4/J$a;

    .line 127
    .line 128
    invoke-direct {p4, p0}, LG4/J$a;-><init>(LG4/J;)V

    .line 129
    .line 130
    .line 131
    invoke-direct {p1, p4}, LG4/D;-><init>(LG4/C;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, p3, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    const/4 p1, 0x0

    .line 138
    iput-object p1, p0, LG4/J;->r:LG4/K;

    .line 139
    .line 140
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 2

    .line 1
    iget v0, p0, LG4/J;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lw4/o;

    .line 8
    .line 9
    iget-object v1, p0, LG4/J;->g:Lw4/n$a;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1}, Lw4/o;-><init>(LZ3/p;Lw4/n$a;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :cond_0
    iput-object p1, p0, LG4/J;->m:LZ3/p;

    .line 16
    .line 17
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LG4/J;->d:LC3/K;

    .line 2
    .line 3
    iget-object p0, p0, LC3/K;->a:[B

    .line 4
    .line 5
    check-cast p1, LZ3/j;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/16 v1, 0x3ac

    .line 9
    .line 10
    invoke-virtual {p1, p0, v0, v1, v0}, LZ3/j;->peekFully([BIIZ)Z

    .line 11
    .line 12
    .line 13
    move v1, v0

    .line 14
    :goto_0
    const/16 v2, 0xbc

    .line 15
    .line 16
    if-ge v1, v2, :cond_2

    .line 17
    .line 18
    move v2, v0

    .line 19
    :goto_1
    const/4 v3, 0x5

    .line 20
    if-ge v2, v3, :cond_1

    .line 21
    .line 22
    mul-int/lit16 v3, v2, 0xbc

    .line 23
    .line 24
    add-int/2addr v3, v1

    .line 25
    aget-byte v3, p0, v3

    .line 26
    .line 27
    const/16 v4, 0x47

    .line 28
    .line 29
    if-eq v3, v4, :cond_0

    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {p1, v1, v0}, LZ3/j;->h(IZ)Z

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    return p0

    .line 42
    :cond_2
    return v0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    check-cast v2, LZ3/j;

    .line 8
    .line 9
    iget-wide v12, v2, LZ3/j;->c:J

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    iget v4, v0, LG4/J;->a:I

    .line 14
    .line 15
    const/4 v5, 0x2

    .line 16
    if-ne v4, v5, :cond_0

    .line 17
    .line 18
    move/from16 v17, v3

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move/from16 v17, v2

    .line 22
    .line 23
    :goto_0
    iget-boolean v6, v0, LG4/J;->o:Z

    .line 24
    .line 25
    const/16 v7, 0x47

    .line 26
    .line 27
    const-wide/16 v18, -0x1

    .line 28
    .line 29
    if-eqz v6, :cond_14

    .line 30
    .line 31
    cmp-long v6, v12, v18

    .line 32
    .line 33
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    iget-object v10, v0, LG4/J;->k:LG4/H;

    .line 39
    .line 40
    if-eqz v6, :cond_10

    .line 41
    .line 42
    if-nez v17, :cond_10

    .line 43
    .line 44
    iget-boolean v6, v10, LG4/H;->c:Z

    .line 45
    .line 46
    if-nez v6, :cond_10

    .line 47
    .line 48
    iget v0, v0, LG4/J;->t:I

    .line 49
    .line 50
    if-gtz v0, :cond_1

    .line 51
    .line 52
    move-object/from16 v0, p1

    .line 53
    .line 54
    check-cast v0, LZ3/j;

    .line 55
    .line 56
    invoke-virtual {v10, v0}, LG4/H;->a(LZ3/j;)V

    .line 57
    .line 58
    .line 59
    return v2

    .line 60
    :cond_1
    iget-boolean v4, v10, LG4/H;->e:Z

    .line 61
    .line 62
    iget-object v5, v10, LG4/H;->b:LC3/K;

    .line 63
    .line 64
    const v6, 0x1b8a0

    .line 65
    .line 66
    .line 67
    if-nez v4, :cond_8

    .line 68
    .line 69
    move-object/from16 v4, p1

    .line 70
    .line 71
    check-cast v4, LZ3/j;

    .line 72
    .line 73
    int-to-long v11, v6

    .line 74
    iget-wide v13, v4, LZ3/j;->c:J

    .line 75
    .line 76
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->min(JJ)J

    .line 77
    .line 78
    .line 79
    move-result-wide v11

    .line 80
    long-to-int v6, v11

    .line 81
    int-to-long v11, v6

    .line 82
    sub-long/2addr v13, v11

    .line 83
    iget-wide v11, v4, LZ3/j;->d:J

    .line 84
    .line 85
    cmp-long v11, v11, v13

    .line 86
    .line 87
    if-eqz v11, :cond_2

    .line 88
    .line 89
    iput-wide v13, v1, LZ3/E;->a:J

    .line 90
    .line 91
    return v3

    .line 92
    :cond_2
    invoke-virtual {v5, v6}, LC3/K;->K(I)V

    .line 93
    .line 94
    .line 95
    iput v2, v4, LZ3/j;->f:I

    .line 96
    .line 97
    iget-object v1, v5, LC3/K;->a:[B

    .line 98
    .line 99
    invoke-virtual {v4, v1, v2, v6, v2}, LZ3/j;->peekFully([BIIZ)Z

    .line 100
    .line 101
    .line 102
    iget v1, v5, LC3/K;->b:I

    .line 103
    .line 104
    iget v4, v5, LC3/K;->c:I

    .line 105
    .line 106
    add-int/lit16 v6, v4, -0xbc

    .line 107
    .line 108
    :goto_1
    if-lt v6, v1, :cond_7

    .line 109
    .line 110
    iget-object v11, v5, LC3/K;->a:[B

    .line 111
    .line 112
    const/4 v12, -0x4

    .line 113
    move v13, v2

    .line 114
    :goto_2
    const/4 v14, 0x4

    .line 115
    if-gt v12, v14, :cond_6

    .line 116
    .line 117
    mul-int/lit16 v14, v12, 0xbc

    .line 118
    .line 119
    add-int/2addr v14, v6

    .line 120
    if-lt v14, v1, :cond_4

    .line 121
    .line 122
    if-ge v14, v4, :cond_4

    .line 123
    .line 124
    aget-byte v14, v11, v14

    .line 125
    .line 126
    if-eq v14, v7, :cond_3

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_3
    add-int/2addr v13, v3

    .line 130
    const/4 v14, 0x5

    .line 131
    if-ne v13, v14, :cond_5

    .line 132
    .line 133
    invoke-static {v5, v6, v0}, LG4/L;->e(LC3/K;II)J

    .line 134
    .line 135
    .line 136
    move-result-wide v11

    .line 137
    cmp-long v13, v11, v8

    .line 138
    .line 139
    if-eqz v13, :cond_6

    .line 140
    .line 141
    move-wide v8, v11

    .line 142
    goto :goto_4

    .line 143
    :cond_4
    :goto_3
    move v13, v2

    .line 144
    :cond_5
    add-int/lit8 v12, v12, 0x1

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_6
    add-int/lit8 v6, v6, -0x1

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_7
    :goto_4
    iput-wide v8, v10, LG4/H;->g:J

    .line 151
    .line 152
    iput-boolean v3, v10, LG4/H;->e:Z

    .line 153
    .line 154
    return v2

    .line 155
    :cond_8
    iget-wide v11, v10, LG4/H;->g:J

    .line 156
    .line 157
    cmp-long v4, v11, v8

    .line 158
    .line 159
    if-nez v4, :cond_9

    .line 160
    .line 161
    move-object/from16 v0, p1

    .line 162
    .line 163
    check-cast v0, LZ3/j;

    .line 164
    .line 165
    invoke-virtual {v10, v0}, LG4/H;->a(LZ3/j;)V

    .line 166
    .line 167
    .line 168
    return v2

    .line 169
    :cond_9
    iget-boolean v4, v10, LG4/H;->d:Z

    .line 170
    .line 171
    if-nez v4, :cond_e

    .line 172
    .line 173
    int-to-long v11, v6

    .line 174
    move-object/from16 v4, p1

    .line 175
    .line 176
    check-cast v4, LZ3/j;

    .line 177
    .line 178
    iget-wide v13, v4, LZ3/j;->c:J

    .line 179
    .line 180
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->min(JJ)J

    .line 181
    .line 182
    .line 183
    move-result-wide v11

    .line 184
    long-to-int v6, v11

    .line 185
    iget-wide v11, v4, LZ3/j;->d:J

    .line 186
    .line 187
    int-to-long v13, v2

    .line 188
    cmp-long v11, v11, v13

    .line 189
    .line 190
    if-eqz v11, :cond_a

    .line 191
    .line 192
    iput-wide v13, v1, LZ3/E;->a:J

    .line 193
    .line 194
    return v3

    .line 195
    :cond_a
    invoke-virtual {v5, v6}, LC3/K;->K(I)V

    .line 196
    .line 197
    .line 198
    iput v2, v4, LZ3/j;->f:I

    .line 199
    .line 200
    iget-object v1, v5, LC3/K;->a:[B

    .line 201
    .line 202
    invoke-virtual {v4, v1, v2, v6, v2}, LZ3/j;->peekFully([BIIZ)Z

    .line 203
    .line 204
    .line 205
    iget v1, v5, LC3/K;->b:I

    .line 206
    .line 207
    iget v4, v5, LC3/K;->c:I

    .line 208
    .line 209
    :goto_5
    if-ge v1, v4, :cond_d

    .line 210
    .line 211
    iget-object v6, v5, LC3/K;->a:[B

    .line 212
    .line 213
    aget-byte v6, v6, v1

    .line 214
    .line 215
    if-eq v6, v7, :cond_b

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_b
    invoke-static {v5, v1, v0}, LG4/L;->e(LC3/K;II)J

    .line 219
    .line 220
    .line 221
    move-result-wide v11

    .line 222
    cmp-long v6, v11, v8

    .line 223
    .line 224
    if-eqz v6, :cond_c

    .line 225
    .line 226
    move-wide v8, v11

    .line 227
    goto :goto_7

    .line 228
    :cond_c
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_d
    :goto_7
    iput-wide v8, v10, LG4/H;->f:J

    .line 232
    .line 233
    iput-boolean v3, v10, LG4/H;->d:Z

    .line 234
    .line 235
    return v2

    .line 236
    :cond_e
    iget-wide v0, v10, LG4/H;->f:J

    .line 237
    .line 238
    cmp-long v3, v0, v8

    .line 239
    .line 240
    if-nez v3, :cond_f

    .line 241
    .line 242
    move-object/from16 v0, p1

    .line 243
    .line 244
    check-cast v0, LZ3/j;

    .line 245
    .line 246
    invoke-virtual {v10, v0}, LG4/H;->a(LZ3/j;)V

    .line 247
    .line 248
    .line 249
    return v2

    .line 250
    :cond_f
    iget-object v3, v10, LG4/H;->a:LC3/U;

    .line 251
    .line 252
    invoke-virtual {v3, v0, v1}, LC3/U;->b(J)J

    .line 253
    .line 254
    .line 255
    move-result-wide v0

    .line 256
    iget-wide v4, v10, LG4/H;->g:J

    .line 257
    .line 258
    invoke-virtual {v3, v4, v5}, LC3/U;->c(J)J

    .line 259
    .line 260
    .line 261
    move-result-wide v3

    .line 262
    sub-long/2addr v3, v0

    .line 263
    iput-wide v3, v10, LG4/H;->h:J

    .line 264
    .line 265
    move-object/from16 v0, p1

    .line 266
    .line 267
    check-cast v0, LZ3/j;

    .line 268
    .line 269
    invoke-virtual {v10, v0}, LG4/H;->a(LZ3/j;)V

    .line 270
    .line 271
    .line 272
    return v2

    .line 273
    :cond_10
    iget-boolean v6, v0, LG4/J;->p:Z

    .line 274
    .line 275
    if-nez v6, :cond_12

    .line 276
    .line 277
    iput-boolean v3, v0, LG4/J;->p:Z

    .line 278
    .line 279
    move v11, v7

    .line 280
    iget-wide v6, v10, LG4/H;->h:J

    .line 281
    .line 282
    cmp-long v8, v6, v8

    .line 283
    .line 284
    if-eqz v8, :cond_11

    .line 285
    .line 286
    move v8, v3

    .line 287
    new-instance v3, LG4/G;

    .line 288
    .line 289
    iget v9, v0, LG4/J;->t:I

    .line 290
    .line 291
    move v14, v4

    .line 292
    new-instance v4, LZ3/e$b;

    .line 293
    .line 294
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 295
    .line 296
    .line 297
    move v15, v5

    .line 298
    new-instance v5, LG4/G$a;

    .line 299
    .line 300
    iget-object v10, v10, LG4/H;->a:LC3/U;

    .line 301
    .line 302
    invoke-direct {v5, v9, v10}, LG4/G$a;-><init>(ILC3/U;)V

    .line 303
    .line 304
    .line 305
    const-wide/16 v9, 0x1

    .line 306
    .line 307
    add-long/2addr v9, v6

    .line 308
    const/16 v16, 0x3ac

    .line 309
    .line 310
    move-wide/from16 v20, v9

    .line 311
    .line 312
    move v9, v11

    .line 313
    const-wide/16 v10, 0x0

    .line 314
    .line 315
    move/from16 v22, v14

    .line 316
    .line 317
    move/from16 v23, v15

    .line 318
    .line 319
    const-wide/16 v14, 0xbc

    .line 320
    .line 321
    move-wide/from16 v8, v20

    .line 322
    .line 323
    move/from16 v25, v22

    .line 324
    .line 325
    invoke-direct/range {v3 .. v16}, LZ3/e;-><init>(LZ3/e$d;LZ3/e$f;JJJJJI)V

    .line 326
    .line 327
    .line 328
    iput-object v3, v0, LG4/J;->l:LG4/G;

    .line 329
    .line 330
    iget-object v4, v0, LG4/J;->m:LZ3/p;

    .line 331
    .line 332
    iget-object v3, v3, LZ3/e;->a:LZ3/e$a;

    .line 333
    .line 334
    invoke-interface {v4, v3}, LZ3/p;->b(LZ3/F;)V

    .line 335
    .line 336
    .line 337
    goto :goto_8

    .line 338
    :cond_11
    move/from16 v25, v4

    .line 339
    .line 340
    iget-object v3, v0, LG4/J;->m:LZ3/p;

    .line 341
    .line 342
    new-instance v4, LZ3/F$b;

    .line 343
    .line 344
    invoke-direct {v4, v6, v7}, LZ3/F$b;-><init>(J)V

    .line 345
    .line 346
    .line 347
    invoke-interface {v3, v4}, LZ3/p;->b(LZ3/F;)V

    .line 348
    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_12
    move/from16 v25, v4

    .line 352
    .line 353
    :goto_8
    iget-boolean v3, v0, LG4/J;->q:Z

    .line 354
    .line 355
    if-eqz v3, :cond_13

    .line 356
    .line 357
    iput-boolean v2, v0, LG4/J;->q:Z

    .line 358
    .line 359
    const-wide/16 v3, 0x0

    .line 360
    .line 361
    invoke-virtual {v0, v3, v4, v3, v4}, LG4/J;->seek(JJ)V

    .line 362
    .line 363
    .line 364
    move-object/from16 v5, p1

    .line 365
    .line 366
    check-cast v5, LZ3/j;

    .line 367
    .line 368
    iget-wide v5, v5, LZ3/j;->d:J

    .line 369
    .line 370
    cmp-long v5, v5, v3

    .line 371
    .line 372
    if-eqz v5, :cond_13

    .line 373
    .line 374
    iput-wide v3, v1, LZ3/E;->a:J

    .line 375
    .line 376
    const/4 v8, 0x1

    .line 377
    return v8

    .line 378
    :cond_13
    const/4 v8, 0x1

    .line 379
    iget-object v3, v0, LG4/J;->l:LG4/G;

    .line 380
    .line 381
    if-eqz v3, :cond_15

    .line 382
    .line 383
    iget-object v4, v3, LZ3/e;->c:LZ3/e$c;

    .line 384
    .line 385
    if-eqz v4, :cond_15

    .line 386
    .line 387
    move-object/from16 v0, p1

    .line 388
    .line 389
    check-cast v0, LZ3/j;

    .line 390
    .line 391
    invoke-virtual {v3, v0, v1}, LZ3/e;->a(LZ3/j;LZ3/E;)I

    .line 392
    .line 393
    .line 394
    move-result v0

    .line 395
    return v0

    .line 396
    :cond_14
    move v8, v3

    .line 397
    move/from16 v25, v4

    .line 398
    .line 399
    :cond_15
    iget-object v1, v0, LG4/J;->d:LC3/K;

    .line 400
    .line 401
    iget-object v3, v1, LC3/K;->a:[B

    .line 402
    .line 403
    iget v4, v1, LC3/K;->b:I

    .line 404
    .line 405
    rsub-int v4, v4, 0x24b8

    .line 406
    .line 407
    const/16 v5, 0xbc

    .line 408
    .line 409
    if-ge v4, v5, :cond_17

    .line 410
    .line 411
    invoke-virtual {v1}, LC3/K;->a()I

    .line 412
    .line 413
    .line 414
    move-result v4

    .line 415
    if-lez v4, :cond_16

    .line 416
    .line 417
    iget v6, v1, LC3/K;->b:I

    .line 418
    .line 419
    invoke-static {v3, v6, v3, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 420
    .line 421
    .line 422
    :cond_16
    invoke-virtual {v1, v3, v4}, LC3/K;->L([BI)V

    .line 423
    .line 424
    .line 425
    :cond_17
    :goto_9
    invoke-virtual {v1}, LC3/K;->a()I

    .line 426
    .line 427
    .line 428
    move-result v4

    .line 429
    iget-object v6, v0, LG4/J;->h:Landroid/util/SparseArray;

    .line 430
    .line 431
    if-ge v4, v5, :cond_1e

    .line 432
    .line 433
    iget v4, v1, LC3/K;->c:I

    .line 434
    .line 435
    rsub-int v7, v4, 0x24b8

    .line 436
    .line 437
    move-object/from16 v9, p1

    .line 438
    .line 439
    check-cast v9, LZ3/j;

    .line 440
    .line 441
    invoke-virtual {v9, v3, v4, v7}, LZ3/j;->read([BII)I

    .line 442
    .line 443
    .line 444
    move-result v7

    .line 445
    const/4 v9, -0x1

    .line 446
    if-ne v7, v9, :cond_1d

    .line 447
    .line 448
    move v0, v2

    .line 449
    :goto_a
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 450
    .line 451
    .line 452
    move-result v1

    .line 453
    if-ge v0, v1, :cond_1c

    .line 454
    .line 455
    invoke-virtual {v6, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    check-cast v1, LG4/K;

    .line 460
    .line 461
    instance-of v3, v1, LG4/x;

    .line 462
    .line 463
    if-eqz v3, :cond_1b

    .line 464
    .line 465
    check-cast v1, LG4/x;

    .line 466
    .line 467
    if-eqz v17, :cond_19

    .line 468
    .line 469
    invoke-virtual {v1}, LG4/x;->d()Z

    .line 470
    .line 471
    .line 472
    move-result v3

    .line 473
    if-eqz v3, :cond_18

    .line 474
    .line 475
    goto :goto_b

    .line 476
    :cond_18
    move v3, v2

    .line 477
    goto :goto_c

    .line 478
    :cond_19
    :goto_b
    move v3, v8

    .line 479
    :goto_c
    iget v4, v1, LG4/x;->c:I

    .line 480
    .line 481
    const/4 v5, 0x3

    .line 482
    if-ne v4, v5, :cond_1b

    .line 483
    .line 484
    iget v4, v1, LG4/x;->j:I

    .line 485
    .line 486
    if-ne v4, v9, :cond_1b

    .line 487
    .line 488
    if-eqz v17, :cond_1a

    .line 489
    .line 490
    iget-object v4, v1, LG4/x;->a:LG4/l;

    .line 491
    .line 492
    instance-of v4, v4, LG4/m;

    .line 493
    .line 494
    if-nez v4, :cond_1b

    .line 495
    .line 496
    :cond_1a
    if-eqz v3, :cond_1b

    .line 497
    .line 498
    new-instance v3, LC3/K;

    .line 499
    .line 500
    invoke-direct {v3}, LC3/K;-><init>()V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v1, v8, v3}, LG4/x;->b(ILC3/K;)V

    .line 504
    .line 505
    .line 506
    :cond_1b
    add-int/lit8 v0, v0, 0x1

    .line 507
    .line 508
    goto :goto_a

    .line 509
    :cond_1c
    return v9

    .line 510
    :cond_1d
    add-int/2addr v4, v7

    .line 511
    invoke-virtual {v1, v4}, LC3/K;->M(I)V

    .line 512
    .line 513
    .line 514
    goto :goto_9

    .line 515
    :cond_1e
    iget v3, v1, LC3/K;->b:I

    .line 516
    .line 517
    iget v4, v1, LC3/K;->c:I

    .line 518
    .line 519
    iget-object v5, v1, LC3/K;->a:[B

    .line 520
    .line 521
    move v7, v3

    .line 522
    :goto_d
    if-ge v7, v4, :cond_1f

    .line 523
    .line 524
    aget-byte v9, v5, v7

    .line 525
    .line 526
    const/16 v11, 0x47

    .line 527
    .line 528
    if-eq v9, v11, :cond_1f

    .line 529
    .line 530
    add-int/lit8 v7, v7, 0x1

    .line 531
    .line 532
    goto :goto_d

    .line 533
    :cond_1f
    invoke-virtual {v1, v7}, LC3/K;->N(I)V

    .line 534
    .line 535
    .line 536
    add-int/lit16 v5, v7, 0xbc

    .line 537
    .line 538
    const/4 v9, 0x0

    .line 539
    if-le v5, v4, :cond_21

    .line 540
    .line 541
    iget v4, v0, LG4/J;->s:I

    .line 542
    .line 543
    sub-int/2addr v7, v3

    .line 544
    add-int/2addr v7, v4

    .line 545
    iput v7, v0, LG4/J;->s:I

    .line 546
    .line 547
    move/from16 v14, v25

    .line 548
    .line 549
    const/4 v15, 0x2

    .line 550
    if-ne v14, v15, :cond_22

    .line 551
    .line 552
    const/16 v3, 0x178

    .line 553
    .line 554
    if-gt v7, v3, :cond_20

    .line 555
    .line 556
    goto :goto_e

    .line 557
    :cond_20
    const-string v0, "Cannot find sync byte. Most likely not a Transport Stream."

    .line 558
    .line 559
    invoke-static {v9, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    throw v0

    .line 564
    :cond_21
    move/from16 v14, v25

    .line 565
    .line 566
    const/4 v15, 0x2

    .line 567
    iput v2, v0, LG4/J;->s:I

    .line 568
    .line 569
    :cond_22
    :goto_e
    iget v3, v1, LC3/K;->c:I

    .line 570
    .line 571
    if-le v5, v3, :cond_23

    .line 572
    .line 573
    return v2

    .line 574
    :cond_23
    invoke-virtual {v1}, LC3/K;->m()I

    .line 575
    .line 576
    .line 577
    move-result v4

    .line 578
    const/high16 v7, 0x800000

    .line 579
    .line 580
    and-int/2addr v7, v4

    .line 581
    if-eqz v7, :cond_24

    .line 582
    .line 583
    invoke-virtual {v1, v5}, LC3/K;->N(I)V

    .line 584
    .line 585
    .line 586
    return v2

    .line 587
    :cond_24
    const/high16 v7, 0x400000

    .line 588
    .line 589
    and-int/2addr v7, v4

    .line 590
    if-eqz v7, :cond_25

    .line 591
    .line 592
    move v7, v8

    .line 593
    goto :goto_f

    .line 594
    :cond_25
    move v7, v2

    .line 595
    :goto_f
    const v10, 0x1fff00

    .line 596
    .line 597
    .line 598
    and-int/2addr v10, v4

    .line 599
    shr-int/lit8 v10, v10, 0x8

    .line 600
    .line 601
    and-int/lit8 v11, v4, 0x20

    .line 602
    .line 603
    if-eqz v11, :cond_26

    .line 604
    .line 605
    move v11, v8

    .line 606
    goto :goto_10

    .line 607
    :cond_26
    move v11, v2

    .line 608
    :goto_10
    and-int/lit8 v16, v4, 0x10

    .line 609
    .line 610
    if-eqz v16, :cond_27

    .line 611
    .line 612
    invoke-virtual {v6, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v6

    .line 616
    move-object v9, v6

    .line 617
    check-cast v9, LG4/K;

    .line 618
    .line 619
    :cond_27
    if-nez v9, :cond_28

    .line 620
    .line 621
    invoke-virtual {v1, v5}, LC3/K;->N(I)V

    .line 622
    .line 623
    .line 624
    return v2

    .line 625
    :cond_28
    if-eq v14, v15, :cond_2a

    .line 626
    .line 627
    and-int/lit8 v4, v4, 0xf

    .line 628
    .line 629
    iget-object v6, v0, LG4/J;->e:Landroid/util/SparseIntArray;

    .line 630
    .line 631
    move/from16 v24, v8

    .line 632
    .line 633
    add-int/lit8 v8, v4, -0x1

    .line 634
    .line 635
    invoke-virtual {v6, v10, v8}, Landroid/util/SparseIntArray;->get(II)I

    .line 636
    .line 637
    .line 638
    move-result v8

    .line 639
    invoke-virtual {v6, v10, v4}, Landroid/util/SparseIntArray;->put(II)V

    .line 640
    .line 641
    .line 642
    if-ne v8, v4, :cond_29

    .line 643
    .line 644
    invoke-virtual {v1, v5}, LC3/K;->N(I)V

    .line 645
    .line 646
    .line 647
    return v2

    .line 648
    :cond_29
    add-int/lit8 v8, v8, 0x1

    .line 649
    .line 650
    and-int/lit8 v6, v8, 0xf

    .line 651
    .line 652
    if-eq v4, v6, :cond_2b

    .line 653
    .line 654
    invoke-interface {v9}, LG4/K;->seek()V

    .line 655
    .line 656
    .line 657
    goto :goto_11

    .line 658
    :cond_2a
    move/from16 v24, v8

    .line 659
    .line 660
    :cond_2b
    :goto_11
    if-eqz v11, :cond_2d

    .line 661
    .line 662
    invoke-virtual {v1}, LC3/K;->A()I

    .line 663
    .line 664
    .line 665
    move-result v4

    .line 666
    invoke-virtual {v1}, LC3/K;->A()I

    .line 667
    .line 668
    .line 669
    move-result v6

    .line 670
    and-int/lit8 v6, v6, 0x40

    .line 671
    .line 672
    if-eqz v6, :cond_2c

    .line 673
    .line 674
    move v6, v15

    .line 675
    goto :goto_12

    .line 676
    :cond_2c
    move v6, v2

    .line 677
    :goto_12
    or-int/2addr v7, v6

    .line 678
    add-int/lit8 v4, v4, -0x1

    .line 679
    .line 680
    invoke-virtual {v1, v4}, LC3/K;->O(I)V

    .line 681
    .line 682
    .line 683
    :cond_2d
    iget-boolean v4, v0, LG4/J;->o:Z

    .line 684
    .line 685
    if-eq v14, v15, :cond_2e

    .line 686
    .line 687
    if-nez v4, :cond_2e

    .line 688
    .line 689
    iget-object v6, v0, LG4/J;->j:Landroid/util/SparseBooleanArray;

    .line 690
    .line 691
    invoke-virtual {v6, v10, v2}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 692
    .line 693
    .line 694
    move-result v6

    .line 695
    if-nez v6, :cond_2f

    .line 696
    .line 697
    :cond_2e
    invoke-virtual {v1, v5}, LC3/K;->M(I)V

    .line 698
    .line 699
    .line 700
    invoke-interface {v9, v7, v1}, LG4/K;->b(ILC3/K;)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v1, v3}, LC3/K;->M(I)V

    .line 704
    .line 705
    .line 706
    :cond_2f
    if-eq v14, v15, :cond_30

    .line 707
    .line 708
    if-nez v4, :cond_30

    .line 709
    .line 710
    iget-boolean v3, v0, LG4/J;->o:Z

    .line 711
    .line 712
    if-eqz v3, :cond_30

    .line 713
    .line 714
    cmp-long v3, v12, v18

    .line 715
    .line 716
    if-eqz v3, :cond_30

    .line 717
    .line 718
    move/from16 v8, v24

    .line 719
    .line 720
    iput-boolean v8, v0, LG4/J;->q:Z

    .line 721
    .line 722
    :cond_30
    invoke-virtual {v1, v5}, LC3/K;->N(I)V

    .line 723
    .line 724
    .line 725
    return v2
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 10

    .line 1
    iget p1, p0, LG4/J;->a:I

    .line 2
    .line 3
    const/4 p2, 0x2

    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p1, p2, :cond_0

    .line 7
    .line 8
    move p1, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p1, v1

    .line 11
    :goto_0
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LG4/J;->c:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    move v2, v1

    .line 21
    :goto_1
    const-wide/16 v3, 0x0

    .line 22
    .line 23
    if-ge v2, p2, :cond_5

    .line 24
    .line 25
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    check-cast v5, LC3/U;

    .line 30
    .line 31
    monitor-enter v5

    .line 32
    :try_start_0
    iget-wide v6, v5, LC3/U;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    monitor-exit v5

    .line 35
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    cmp-long v6, v6, v8

    .line 41
    .line 42
    if-nez v6, :cond_1

    .line 43
    .line 44
    move v6, v0

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    move v6, v1

    .line 47
    :goto_2
    if-nez v6, :cond_3

    .line 48
    .line 49
    invoke-virtual {v5}, LC3/U;->d()J

    .line 50
    .line 51
    .line 52
    move-result-wide v6

    .line 53
    cmp-long v8, v6, v8

    .line 54
    .line 55
    if-eqz v8, :cond_2

    .line 56
    .line 57
    cmp-long v3, v6, v3

    .line 58
    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    cmp-long v3, v6, p3

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    move v6, v0

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    move v6, v1

    .line 68
    :cond_3
    :goto_3
    if-eqz v6, :cond_4

    .line 69
    .line 70
    invoke-virtual {v5, p3, p4}, LC3/U;->f(J)V

    .line 71
    .line 72
    .line 73
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception p0

    .line 77
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw p0

    .line 79
    :cond_5
    cmp-long p1, p3, v3

    .line 80
    .line 81
    if-eqz p1, :cond_6

    .line 82
    .line 83
    iget-object p1, p0, LG4/J;->l:LG4/G;

    .line 84
    .line 85
    if-eqz p1, :cond_6

    .line 86
    .line 87
    invoke-virtual {p1, p3, p4}, LZ3/e;->c(J)V

    .line 88
    .line 89
    .line 90
    :cond_6
    iget-object p1, p0, LG4/J;->d:LC3/K;

    .line 91
    .line 92
    invoke-virtual {p1, v1}, LC3/K;->K(I)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, LG4/J;->e:Landroid/util/SparseIntArray;

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/util/SparseIntArray;->clear()V

    .line 98
    .line 99
    .line 100
    move p1, v1

    .line 101
    :goto_4
    iget-object p2, p0, LG4/J;->h:Landroid/util/SparseArray;

    .line 102
    .line 103
    invoke-virtual {p2}, Landroid/util/SparseArray;->size()I

    .line 104
    .line 105
    .line 106
    move-result p3

    .line 107
    if-ge p1, p3, :cond_7

    .line 108
    .line 109
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    check-cast p2, LG4/K;

    .line 114
    .line 115
    invoke-interface {p2}, LG4/K;->seek()V

    .line 116
    .line 117
    .line 118
    add-int/lit8 p1, p1, 0x1

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_7
    iput v1, p0, LG4/J;->s:I

    .line 122
    .line 123
    return-void
.end method
