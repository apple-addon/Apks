.class public final LI/u1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/n1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;",
        "LI/n1<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final a:LF/A;

.field public final b:LF/B;

.field public final c:I

.field public final d:I

.field public e:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public f:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public g:[F

.field public h:LI/a0;

.field public j:[[F

.field public k:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public l:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LF/A;LF/B;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/u1;->a:LF/A;

    .line 5
    .line 6
    iput-object p2, p0, LI/u1;->b:LF/B;

    .line 7
    .line 8
    iput p3, p0, LI/u1;->c:I

    .line 9
    .line 10
    iput p4, p0, LI/u1;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(II)F
    .locals 5

    .line 1
    iget-object v0, p0, LI/u1;->a:LF/A;

    .line 2
    .line 3
    iget v1, v0, LF/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    const-wide/16 v2, 0x3e8

    .line 8
    .line 9
    if-lt p1, v1, :cond_0

    .line 10
    .line 11
    int-to-float p0, p2

    .line 12
    :goto_0
    long-to-float p1, v2

    .line 13
    div-float/2addr p0, p1

    .line 14
    return p0

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, LF/i;->b(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/lit8 v4, p1, 0x1

    .line 20
    .line 21
    invoke-virtual {v0, v4}, LF/i;->b(I)I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-ne p2, v1, :cond_1

    .line 26
    .line 27
    int-to-float p0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sub-int/2addr v4, v1

    .line 30
    invoke-virtual {v0, p1}, LF/i;->b(I)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iget-object p0, p0, LI/u1;->b:LF/B;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lkotlin/Pair;

    .line 41
    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, LI/B;

    .line 49
    .line 50
    if-nez p0, :cond_3

    .line 51
    .line 52
    :cond_2
    sget-object p0, LI/D;->d:LI/C;

    .line 53
    .line 54
    :cond_3
    sub-int/2addr p2, v1

    .line 55
    int-to-float p1, p2

    .line 56
    int-to-float p2, v4

    .line 57
    div-float/2addr p1, p2

    .line 58
    invoke-interface {p0, p1}, LI/B;->a(F)F

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    mul-float/2addr p0, p2

    .line 63
    int-to-float p1, v1

    .line 64
    add-float/2addr p0, p1

    .line 65
    goto :goto_0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LI/u1;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public final f(LI/s;LI/s;LI/s;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TV;TV;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI/u1;->e:LI/s;

    .line 2
    .line 3
    iget-object v1, p0, LI/u1;->a:LF/A;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, LI/s;->c()LI/s;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, LI/u1;->e:LI/s;

    .line 13
    .line 14
    invoke-virtual {p3}, LI/s;->c()LI/s;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    iput-object p3, p0, LI/u1;->f:LI/s;

    .line 19
    .line 20
    iget p3, v1, LF/i;->b:I

    .line 21
    .line 22
    new-array v0, p3, [F

    .line 23
    .line 24
    move v3, v2

    .line 25
    :goto_0
    if-ge v3, p3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1, v3}, LF/i;->b(I)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    int-to-float v4, v4

    .line 32
    const-wide/16 v5, 0x3e8

    .line 33
    .line 34
    long-to-float v5, v5

    .line 35
    div-float/2addr v4, v5

    .line 36
    aput v4, v0, v3

    .line 37
    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iput-object v0, p0, LI/u1;->g:[F

    .line 42
    .line 43
    :cond_1
    iget-object p3, p0, LI/u1;->h:LI/a0;

    .line 44
    .line 45
    if-eqz p3, :cond_3

    .line 46
    .line 47
    iget-object p3, p0, LI/u1;->k:LI/s;

    .line 48
    .line 49
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    if-eqz p3, :cond_3

    .line 54
    .line 55
    iget-object p3, p0, LI/u1;->l:LI/s;

    .line 56
    .line 57
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    if-nez p3, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    :goto_1
    iget-object p3, p0, LI/u1;->k:LI/s;

    .line 66
    .line 67
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p3

    .line 71
    iget-object v0, p0, LI/u1;->l:LI/s;

    .line 72
    .line 73
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput-object p1, p0, LI/u1;->k:LI/s;

    .line 78
    .line 79
    iput-object p2, p0, LI/u1;->l:LI/s;

    .line 80
    .line 81
    invoke-virtual {p1}, LI/s;->b()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    iget-object v4, p0, LI/u1;->j:[[F

    .line 86
    .line 87
    iget-object v5, p0, LI/u1;->b:LF/B;

    .line 88
    .line 89
    iget v6, p0, LI/u1;->c:I

    .line 90
    .line 91
    if-nez v4, :cond_9

    .line 92
    .line 93
    iget p3, v1, LF/i;->b:I

    .line 94
    .line 95
    new-array v4, p3, [[F

    .line 96
    .line 97
    move v0, v2

    .line 98
    :goto_2
    if-ge v0, p3, :cond_8

    .line 99
    .line 100
    invoke-virtual {v1, v0}, LF/i;->b(I)I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    invoke-virtual {v5, v7}, LF/k;->b(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    check-cast v8, Lkotlin/Pair;

    .line 109
    .line 110
    if-nez v7, :cond_4

    .line 111
    .line 112
    if-nez v8, :cond_4

    .line 113
    .line 114
    new-array v7, v3, [F

    .line 115
    .line 116
    move v8, v2

    .line 117
    :goto_3
    if-ge v8, v3, :cond_7

    .line 118
    .line 119
    invoke-virtual {p1, v8}, LI/s;->a(I)F

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    aput v9, v7, v8

    .line 124
    .line 125
    add-int/lit8 v8, v8, 0x1

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_4
    if-ne v7, v6, :cond_5

    .line 129
    .line 130
    if-nez v8, :cond_5

    .line 131
    .line 132
    new-array v7, v3, [F

    .line 133
    .line 134
    move v8, v2

    .line 135
    :goto_4
    if-ge v8, v3, :cond_7

    .line 136
    .line 137
    invoke-virtual {p2, v8}, LI/s;->a(I)F

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    aput v9, v7, v8

    .line 142
    .line 143
    add-int/lit8 v8, v8, 0x1

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_5
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v8}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    check-cast v7, LI/s;

    .line 154
    .line 155
    new-array v8, v3, [F

    .line 156
    .line 157
    move v9, v2

    .line 158
    :goto_5
    if-ge v9, v3, :cond_6

    .line 159
    .line 160
    invoke-virtual {v7, v9}, LI/s;->a(I)F

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    aput v10, v8, v9

    .line 165
    .line 166
    add-int/lit8 v9, v9, 0x1

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_6
    move-object v7, v8

    .line 170
    :cond_7
    aput-object v7, v4, v0

    .line 171
    .line 172
    add-int/lit8 v0, v0, 0x1

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_8
    iput-object v4, p0, LI/u1;->j:[[F

    .line 176
    .line 177
    goto :goto_8

    .line 178
    :cond_9
    if-nez p3, :cond_b

    .line 179
    .line 180
    invoke-virtual {v5, v2}, LF/k;->a(I)Z

    .line 181
    .line 182
    .line 183
    move-result p3

    .line 184
    if-nez p3, :cond_b

    .line 185
    .line 186
    invoke-static {v1, v2}, LF/i;->a(LF/A;I)I

    .line 187
    .line 188
    .line 189
    move-result p3

    .line 190
    new-array v7, v3, [F

    .line 191
    .line 192
    move v8, v2

    .line 193
    :goto_6
    if-ge v8, v3, :cond_a

    .line 194
    .line 195
    invoke-virtual {p1, v8}, LI/s;->a(I)F

    .line 196
    .line 197
    .line 198
    move-result v9

    .line 199
    aput v9, v7, v8

    .line 200
    .line 201
    add-int/lit8 v8, v8, 0x1

    .line 202
    .line 203
    goto :goto_6

    .line 204
    :cond_a
    aput-object v7, v4, p3

    .line 205
    .line 206
    :cond_b
    if-nez v0, :cond_d

    .line 207
    .line 208
    invoke-virtual {v5, v6}, LF/k;->a(I)Z

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    if-nez p1, :cond_d

    .line 213
    .line 214
    invoke-static {v1, v6}, LF/i;->a(LF/A;I)I

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    new-array p3, v3, [F

    .line 219
    .line 220
    :goto_7
    if-ge v2, v3, :cond_c

    .line 221
    .line 222
    invoke-virtual {p2, v2}, LI/s;->a(I)F

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    aput v0, p3, v2

    .line 227
    .line 228
    add-int/lit8 v2, v2, 0x1

    .line 229
    .line 230
    goto :goto_7

    .line 231
    :cond_c
    aput-object p3, v4, p1

    .line 232
    .line 233
    :cond_d
    :goto_8
    new-instance p1, LI/a0;

    .line 234
    .line 235
    iget-object p2, p0, LI/u1;->g:[F

    .line 236
    .line 237
    if-eqz p2, :cond_e

    .line 238
    .line 239
    invoke-direct {p1, p2, v4}, LI/a0;-><init>([F[[F)V

    .line 240
    .line 241
    .line 242
    iput-object p1, p0, LI/u1;->h:LI/a0;

    .line 243
    .line 244
    return-void

    .line 245
    :cond_e
    const-string p0, "times"

    .line 246
    .line 247
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    const/4 p0, 0x0

    .line 251
    throw p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, LI/u1;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final h(JLI/s;LI/s;LI/s;)LI/s;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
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
    const-wide/32 v3, 0xf4240

    .line 8
    .line 9
    .line 10
    div-long v3, p1, v3

    .line 11
    .line 12
    invoke-static {v0, v3, v4}, LI/m1;->a(LI/n1;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    long-to-int v3, v3

    .line 17
    iget-object v4, v0, LI/u1;->b:LF/B;

    .line 18
    .line 19
    invoke-virtual {v4, v3}, LF/k;->b(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Lkotlin/Pair;

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LI/s;

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_0
    iget v4, v0, LI/u1;->c:I

    .line 35
    .line 36
    if-lt v3, v4, :cond_1

    .line 37
    .line 38
    return-object v2

    .line 39
    :cond_1
    if-gtz v3, :cond_2

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_2
    move-object/from16 v4, p5

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2, v4}, LI/u1;->f(LI/s;LI/s;LI/s;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, v0, LI/u1;->a:LF/A;

    .line 48
    .line 49
    invoke-static {v1, v3}, LF/i;->a(LF/A;I)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    const/4 v2, -0x1

    .line 54
    if-ge v1, v2, :cond_3

    .line 55
    .line 56
    add-int/lit8 v1, v1, 0x2

    .line 57
    .line 58
    neg-int v1, v1

    .line 59
    :cond_3
    iget-object v4, v0, LI/u1;->e:LI/s;

    .line 60
    .line 61
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object v5, v0, LI/u1;->h:LI/a0;

    .line 65
    .line 66
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1, v3}, LI/u1;->c(II)F

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iget-object v3, v5, LI/a0;->a:[F

    .line 74
    .line 75
    array-length v6, v3

    .line 76
    iget-object v7, v5, LI/a0;->b:[[F

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    aget-object v9, v7, v8

    .line 80
    .line 81
    array-length v10, v9

    .line 82
    aget v11, v3, v8

    .line 83
    .line 84
    cmpg-float v12, v0, v11

    .line 85
    .line 86
    if-gtz v12, :cond_4

    .line 87
    .line 88
    move v12, v8

    .line 89
    goto :goto_0

    .line 90
    :cond_4
    add-int/lit8 v12, v6, -0x1

    .line 91
    .line 92
    aget v13, v3, v12

    .line 93
    .line 94
    cmpl-float v13, v0, v13

    .line 95
    .line 96
    if-ltz v13, :cond_5

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_5
    move v12, v2

    .line 100
    :goto_0
    iget-object v13, v5, LI/a0;->c:[[F

    .line 101
    .line 102
    if-eq v12, v2, :cond_b

    .line 103
    .line 104
    aget v1, v3, v12

    .line 105
    .line 106
    array-length v2, v9

    .line 107
    array-length v6, v3

    .line 108
    add-int/lit8 v6, v6, -0x1

    .line 109
    .line 110
    aget v9, v3, v6

    .line 111
    .line 112
    cmpg-float v14, v1, v11

    .line 113
    .line 114
    if-gez v14, :cond_6

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_6
    move v11, v1

    .line 118
    :goto_1
    cmpl-float v1, v11, v9

    .line 119
    .line 120
    if-lez v1, :cond_7

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_7
    move v9, v11

    .line 124
    :goto_2
    iget-object v1, v5, LI/a0;->d:[F

    .line 125
    .line 126
    array-length v5, v1

    .line 127
    if-ge v5, v2, :cond_8

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_8
    move v5, v8

    .line 131
    :goto_3
    if-ge v5, v6, :cond_a

    .line 132
    .line 133
    add-int/lit8 v11, v5, 0x1

    .line 134
    .line 135
    aget v14, v3, v11

    .line 136
    .line 137
    cmpg-float v15, v9, v14

    .line 138
    .line 139
    if-gtz v15, :cond_9

    .line 140
    .line 141
    aget v6, v3, v5

    .line 142
    .line 143
    sub-float/2addr v14, v6

    .line 144
    sub-float/2addr v9, v6

    .line 145
    div-float/2addr v9, v14

    .line 146
    move v6, v8

    .line 147
    :goto_4
    if-ge v6, v2, :cond_a

    .line 148
    .line 149
    aget-object v15, v7, v5

    .line 150
    .line 151
    aget v15, v15, v6

    .line 152
    .line 153
    aget-object v16, v7, v11

    .line 154
    .line 155
    aget v16, v16, v6

    .line 156
    .line 157
    aget-object v17, v13, v5

    .line 158
    .line 159
    aget v17, v17, v6

    .line 160
    .line 161
    aget-object v18, v13, v11

    .line 162
    .line 163
    aget v18, v18, v6

    .line 164
    .line 165
    move/from16 p1, v9

    .line 166
    .line 167
    move/from16 p0, v14

    .line 168
    .line 169
    move/from16 p2, v15

    .line 170
    .line 171
    move/from16 p3, v16

    .line 172
    .line 173
    move/from16 p4, v17

    .line 174
    .line 175
    move/from16 p5, v18

    .line 176
    .line 177
    invoke-static/range {p0 .. p5}, Ls7/x;->e(FFFFFF)F

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    move/from16 v15, p1

    .line 182
    .line 183
    div-float/2addr v9, v14

    .line 184
    aput v9, v1, v6

    .line 185
    .line 186
    add-int/lit8 v6, v6, 0x1

    .line 187
    .line 188
    move v9, v15

    .line 189
    goto :goto_4

    .line 190
    :cond_9
    move v5, v11

    .line 191
    goto :goto_3

    .line 192
    :cond_a
    :goto_5
    if-ge v8, v10, :cond_e

    .line 193
    .line 194
    aget-object v2, v7, v12

    .line 195
    .line 196
    aget v2, v2, v8

    .line 197
    .line 198
    aget v5, v3, v12

    .line 199
    .line 200
    sub-float v5, v0, v5

    .line 201
    .line 202
    aget v6, v1, v8

    .line 203
    .line 204
    mul-float/2addr v5, v6

    .line 205
    add-float/2addr v5, v2

    .line 206
    invoke-virtual {v4, v5, v8}, LI/s;->e(FI)V

    .line 207
    .line 208
    .line 209
    add-int/lit8 v8, v8, 0x1

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_b
    add-int/lit8 v6, v6, -0x1

    .line 213
    .line 214
    :goto_6
    if-ge v1, v6, :cond_e

    .line 215
    .line 216
    aget v2, v3, v1

    .line 217
    .line 218
    cmpg-float v5, v0, v2

    .line 219
    .line 220
    if-nez v5, :cond_c

    .line 221
    .line 222
    :goto_7
    if-ge v8, v10, :cond_e

    .line 223
    .line 224
    aget-object v0, v7, v1

    .line 225
    .line 226
    aget v0, v0, v8

    .line 227
    .line 228
    invoke-virtual {v4, v0, v8}, LI/s;->e(FI)V

    .line 229
    .line 230
    .line 231
    add-int/lit8 v8, v8, 0x1

    .line 232
    .line 233
    goto :goto_7

    .line 234
    :cond_c
    add-int/lit8 v5, v1, 0x1

    .line 235
    .line 236
    aget v9, v3, v5

    .line 237
    .line 238
    cmpg-float v11, v0, v9

    .line 239
    .line 240
    if-gez v11, :cond_d

    .line 241
    .line 242
    sub-float/2addr v9, v2

    .line 243
    sub-float/2addr v0, v2

    .line 244
    div-float/2addr v0, v9

    .line 245
    :goto_8
    if-ge v8, v10, :cond_e

    .line 246
    .line 247
    aget-object v2, v7, v1

    .line 248
    .line 249
    aget v2, v2, v8

    .line 250
    .line 251
    aget-object v3, v7, v5

    .line 252
    .line 253
    aget v3, v3, v8

    .line 254
    .line 255
    aget-object v6, v13, v1

    .line 256
    .line 257
    aget v6, v6, v8

    .line 258
    .line 259
    aget-object v11, v13, v5

    .line 260
    .line 261
    aget v11, v11, v8

    .line 262
    .line 263
    mul-float v12, v0, v0

    .line 264
    .line 265
    mul-float v14, v12, v0

    .line 266
    .line 267
    mul-float/2addr v6, v9

    .line 268
    const/4 v15, 0x2

    .line 269
    int-to-float v15, v15

    .line 270
    mul-float v16, v15, v12

    .line 271
    .line 272
    sub-float v16, v0, v16

    .line 273
    .line 274
    add-float v16, v16, v14

    .line 275
    .line 276
    mul-float v16, v16, v6

    .line 277
    .line 278
    mul-float/2addr v11, v9

    .line 279
    sub-float v6, v14, v12

    .line 280
    .line 281
    mul-float/2addr v6, v11

    .line 282
    add-float v6, v6, v16

    .line 283
    .line 284
    add-float/2addr v6, v2

    .line 285
    const/4 v11, 0x3

    .line 286
    int-to-float v11, v11

    .line 287
    mul-float/2addr v11, v12

    .line 288
    mul-float/2addr v15, v14

    .line 289
    sub-float/2addr v11, v15

    .line 290
    sub-float/2addr v2, v3

    .line 291
    mul-float/2addr v2, v11

    .line 292
    sub-float/2addr v6, v2

    .line 293
    invoke-virtual {v4, v6, v8}, LI/s;->e(FI)V

    .line 294
    .line 295
    .line 296
    add-int/lit8 v8, v8, 0x1

    .line 297
    .line 298
    goto :goto_8

    .line 299
    :cond_d
    move v1, v5

    .line 300
    goto :goto_6

    .line 301
    :cond_e
    return-object v4
.end method

.method public final i(JLI/s;LI/s;LI/s;)LI/s;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .line 1
    const-wide/32 v1, 0xf4240

    .line 2
    .line 3
    .line 4
    div-long v1, p1, v1

    .line 5
    .line 6
    invoke-static {p0, v1, v2}, LI/m1;->a(LI/n1;J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    long-to-int v1, v1

    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    move-object/from16 v3, p4

    .line 14
    .line 15
    move-object/from16 v4, p5

    .line 16
    .line 17
    invoke-virtual {p0, v2, v3, v4}, LI/u1;->f(LI/s;LI/s;LI/s;)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, LI/u1;->a:LF/A;

    .line 21
    .line 22
    invoke-static {v2, v1}, LF/i;->a(LF/A;I)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, -0x1

    .line 27
    if-ge v2, v3, :cond_0

    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x2

    .line 30
    .line 31
    neg-int v2, v2

    .line 32
    :cond_0
    iget-object v4, p0, LI/u1;->f:LI/s;

    .line 33
    .line 34
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v5, p0, LI/u1;->h:LI/a0;

    .line 38
    .line 39
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v2, v1}, LI/u1;->c(II)F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object v1, v5, LI/a0;->a:[F

    .line 47
    .line 48
    array-length v6, v1

    .line 49
    iget-object v7, v5, LI/a0;->b:[[F

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    aget-object v9, v7, v8

    .line 53
    .line 54
    array-length v9, v9

    .line 55
    aget v10, v1, v8

    .line 56
    .line 57
    cmpg-float v10, v0, v10

    .line 58
    .line 59
    if-gtz v10, :cond_1

    .line 60
    .line 61
    move v10, v8

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    add-int/lit8 v10, v6, -0x1

    .line 64
    .line 65
    aget v11, v1, v10

    .line 66
    .line 67
    cmpl-float v11, v0, v11

    .line 68
    .line 69
    if-ltz v11, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    move v10, v3

    .line 73
    :goto_0
    iget-object v5, v5, LI/a0;->c:[[F

    .line 74
    .line 75
    if-eq v10, v3, :cond_4

    .line 76
    .line 77
    aget-object v0, v5, v10

    .line 78
    .line 79
    array-length v1, v0

    .line 80
    if-ge v1, v9, :cond_3

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_3
    :goto_1
    if-ge v8, v9, :cond_6

    .line 84
    .line 85
    aget v1, v0, v8

    .line 86
    .line 87
    invoke-virtual {v4, v1, v8}, LI/s;->e(FI)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v8, v8, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    add-int/lit8 v6, v6, -0x1

    .line 94
    .line 95
    :goto_2
    if-ge v2, v6, :cond_6

    .line 96
    .line 97
    add-int/lit8 v3, v2, 0x1

    .line 98
    .line 99
    aget v10, v1, v3

    .line 100
    .line 101
    cmpg-float v11, v0, v10

    .line 102
    .line 103
    if-gtz v11, :cond_5

    .line 104
    .line 105
    aget v1, v1, v2

    .line 106
    .line 107
    sub-float/2addr v10, v1

    .line 108
    sub-float/2addr v0, v1

    .line 109
    div-float/2addr v0, v10

    .line 110
    :goto_3
    if-ge v8, v9, :cond_6

    .line 111
    .line 112
    aget-object v1, v7, v2

    .line 113
    .line 114
    aget v1, v1, v8

    .line 115
    .line 116
    aget-object v6, v7, v3

    .line 117
    .line 118
    aget v6, v6, v8

    .line 119
    .line 120
    aget-object v11, v5, v2

    .line 121
    .line 122
    aget v11, v11, v8

    .line 123
    .line 124
    aget-object v12, v5, v3

    .line 125
    .line 126
    aget v12, v12, v8

    .line 127
    .line 128
    move p1, v0

    .line 129
    move p2, v1

    .line 130
    move/from16 p3, v6

    .line 131
    .line 132
    move p0, v10

    .line 133
    move/from16 p4, v11

    .line 134
    .line 135
    move/from16 p5, v12

    .line 136
    .line 137
    invoke-static/range {p0 .. p5}, Ls7/x;->e(FFFFFF)F

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    move v1, p1

    .line 142
    div-float/2addr v0, v10

    .line 143
    invoke-virtual {v4, v0, v8}, LI/s;->e(FI)V

    .line 144
    .line 145
    .line 146
    add-int/lit8 v8, v8, 0x1

    .line 147
    .line 148
    move v0, v1

    .line 149
    goto :goto_3

    .line 150
    :cond_5
    move v2, v3

    .line 151
    goto :goto_2

    .line 152
    :cond_6
    :goto_4
    return-object v4
.end method
