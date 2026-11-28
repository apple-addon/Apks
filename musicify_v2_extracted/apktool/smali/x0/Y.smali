.class public final Lx0/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS1/S;


# instance fields
.field public final a:J

.field public final b:LO1/c;

.field public final c:I

.field public final d:La7/b;

.field public final e:Lx0/f;

.field public final f:Lx0/f;

.field public final g:Lx0/I0;

.field public final h:Lx0/I0;

.field public final j:Lx0/g;

.field public final k:Lx0/g;

.field public final l:Lx0/g;

.field public final x:Lx0/J0;

.field public final y:Lx0/J0;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(JLO1/c;La7/b;)V
    .locals 3

    .line 1
    sget v0, Lw0/j2;->a:F

    invoke-interface {p3, v0}, LO1/c;->x0(F)I

    move-result v0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lx0/Y;->a:J

    .line 4
    iput-object p3, p0, Lx0/Y;->b:LO1/c;

    .line 5
    iput v0, p0, Lx0/Y;->c:I

    .line 6
    iput-object p4, p0, Lx0/Y;->d:La7/b;

    const/16 p4, 0x20

    shr-long v1, p1, p4

    long-to-int p4, v1

    .line 7
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    .line 8
    invoke-interface {p3, p4}, LO1/c;->x0(F)I

    move-result p4

    .line 9
    new-instance v1, Lx0/f;

    .line 10
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    .line 11
    invoke-direct {v1, v2, v2, p4}, Lx0/f;-><init>(LO0/e$a;LO0/e$a;I)V

    .line 12
    iput-object v1, p0, Lx0/Y;->e:Lx0/f;

    .line 13
    new-instance v1, Lx0/f;

    .line 14
    sget-object v2, LO0/c$a;->o:LO0/e$a;

    .line 15
    invoke-direct {v1, v2, v2, p4}, Lx0/f;-><init>(LO0/e$a;LO0/e$a;I)V

    .line 16
    iput-object v1, p0, Lx0/Y;->f:Lx0/f;

    .line 17
    new-instance p4, Lx0/I0;

    .line 18
    sget-object v1, LO0/a;->c:LO0/d$a;

    .line 19
    invoke-direct {p4, v1}, Lx0/I0;-><init>(LO0/d$a;)V

    .line 20
    iput-object p4, p0, Lx0/Y;->g:Lx0/I0;

    .line 21
    new-instance p4, Lx0/I0;

    .line 22
    sget-object v1, LO0/a;->d:LO0/d$a;

    .line 23
    invoke-direct {p4, v1}, Lx0/I0;-><init>(LO0/d$a;)V

    .line 24
    iput-object p4, p0, Lx0/Y;->h:Lx0/I0;

    const-wide v1, 0xffffffffL

    and-long/2addr p1, v1

    long-to-int p1, p1

    .line 25
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    .line 26
    invoke-interface {p3, p1}, LO1/c;->x0(F)I

    move-result p1

    .line 27
    new-instance p2, Lx0/g;

    .line 28
    sget-object p3, LO0/c$a;->j:LO0/e$b;

    .line 29
    sget-object p4, LO0/c$a;->l:LO0/e$b;

    .line 30
    invoke-direct {p2, p3, p4, p1}, Lx0/g;-><init>(LO0/e$b;LO0/e$b;I)V

    .line 31
    iput-object p2, p0, Lx0/Y;->j:Lx0/g;

    .line 32
    new-instance p2, Lx0/g;

    invoke-direct {p2, p4, p3, p1}, Lx0/g;-><init>(LO0/e$b;LO0/e$b;I)V

    .line 33
    iput-object p2, p0, Lx0/Y;->k:Lx0/g;

    .line 34
    new-instance p2, Lx0/g;

    .line 35
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 36
    invoke-direct {p2, v1, p3, p1}, Lx0/g;-><init>(LO0/e$b;LO0/e$b;I)V

    .line 37
    iput-object p2, p0, Lx0/Y;->l:Lx0/g;

    .line 38
    new-instance p1, Lx0/J0;

    invoke-direct {p1, p3, v0}, Lx0/J0;-><init>(LO0/e$b;I)V

    .line 39
    iput-object p1, p0, Lx0/Y;->x:Lx0/J0;

    .line 40
    new-instance p1, Lx0/J0;

    invoke-direct {p1, p4, v0}, Lx0/J0;-><init>(LO0/e$b;I)V

    .line 41
    iput-object p1, p0, Lx0/Y;->y:Lx0/J0;

    return-void
.end method


# virtual methods
.method public final a(LO1/k;JLO1/n;J)J
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v7, p5

    .line 4
    .line 5
    const/4 v9, 0x3

    .line 6
    const/4 v10, 0x0

    .line 7
    const/4 v11, 0x1

    .line 8
    const/4 v12, 0x2

    .line 9
    invoke-virtual/range {p1 .. p1}, LO1/k;->a()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    const/16 v13, 0x20

    .line 14
    .line 15
    shr-long/2addr v1, v13

    .line 16
    long-to-int v1, v1

    .line 17
    shr-long v2, p2, v13

    .line 18
    .line 19
    long-to-int v14, v2

    .line 20
    div-int/lit8 v2, v14, 0x2

    .line 21
    .line 22
    if-ge v1, v2, :cond_0

    .line 23
    .line 24
    iget-object v1, v0, Lx0/Y;->g:Lx0/I0;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v1, v0, Lx0/Y;->h:Lx0/I0;

    .line 28
    .line 29
    :goto_0
    iget-object v2, v0, Lx0/Y;->e:Lx0/f;

    .line 30
    .line 31
    iget-object v3, v0, Lx0/Y;->f:Lx0/f;

    .line 32
    .line 33
    new-array v4, v9, [Lx0/g0;

    .line 34
    .line 35
    aput-object v2, v4, v10

    .line 36
    .line 37
    aput-object v3, v4, v11

    .line 38
    .line 39
    aput-object v1, v4, v12

    .line 40
    .line 41
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v15

    .line 45
    move-object v1, v15

    .line 46
    check-cast v1, Ljava/util/Collection;

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    move v2, v10

    .line 53
    :goto_1
    if-ge v2, v1, :cond_2

    .line 54
    .line 55
    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lx0/g0;

    .line 60
    .line 61
    shr-long v4, v7, v13

    .line 62
    .line 63
    long-to-int v5, v4

    .line 64
    move-object/from16 v6, p4

    .line 65
    .line 66
    move/from16 v16, v1

    .line 67
    .line 68
    move-object v1, v3

    .line 69
    move/from16 v17, v9

    .line 70
    .line 71
    move-wide/from16 v3, p2

    .line 72
    .line 73
    move v9, v2

    .line 74
    move-object/from16 v2, p1

    .line 75
    .line 76
    invoke-interface/range {v1 .. v6}, Lx0/g0;->a(LO1/k;JILO1/n;)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-static {v15}, Lbi/o;->s(Ljava/util/List;)I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eq v9, v6, :cond_3

    .line 85
    .line 86
    if-ltz v1, :cond_1

    .line 87
    .line 88
    add-int/2addr v5, v1

    .line 89
    if-gt v5, v14, :cond_1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_1
    add-int/lit8 v1, v9, 0x1

    .line 93
    .line 94
    move v2, v1

    .line 95
    move/from16 v1, v16

    .line 96
    .line 97
    move/from16 v9, v17

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    move-object/from16 v2, p1

    .line 101
    .line 102
    move-wide/from16 v3, p2

    .line 103
    .line 104
    move/from16 v17, v9

    .line 105
    .line 106
    move v1, v10

    .line 107
    :cond_3
    :goto_2
    invoke-virtual {v2}, LO1/k;->a()J

    .line 108
    .line 109
    .line 110
    move-result-wide v5

    .line 111
    const-wide v14, 0xffffffffL

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    and-long/2addr v5, v14

    .line 117
    long-to-int v5, v5

    .line 118
    move v6, v10

    .line 119
    move v9, v11

    .line 120
    and-long v10, v3, v14

    .line 121
    .line 122
    long-to-int v10, v10

    .line 123
    div-int/lit8 v11, v10, 0x2

    .line 124
    .line 125
    if-ge v5, v11, :cond_4

    .line 126
    .line 127
    iget-object v5, v0, Lx0/Y;->x:Lx0/J0;

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_4
    iget-object v5, v0, Lx0/Y;->y:Lx0/J0;

    .line 131
    .line 132
    :goto_3
    iget-object v11, v0, Lx0/Y;->j:Lx0/g;

    .line 133
    .line 134
    move/from16 p4, v6

    .line 135
    .line 136
    iget-object v6, v0, Lx0/Y;->k:Lx0/g;

    .line 137
    .line 138
    move/from16 v16, v9

    .line 139
    .line 140
    iget-object v9, v0, Lx0/Y;->l:Lx0/g;

    .line 141
    .line 142
    move/from16 v18, v12

    .line 143
    .line 144
    const/4 v12, 0x4

    .line 145
    new-array v12, v12, [Lx0/h0;

    .line 146
    .line 147
    aput-object v11, v12, p4

    .line 148
    .line 149
    aput-object v6, v12, v16

    .line 150
    .line 151
    aput-object v9, v12, v18

    .line 152
    .line 153
    aput-object v5, v12, v17

    .line 154
    .line 155
    invoke-static {v12}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    move-object v6, v5

    .line 160
    check-cast v6, Ljava/util/Collection;

    .line 161
    .line 162
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 163
    .line 164
    .line 165
    move-result v6

    .line 166
    move/from16 v9, p4

    .line 167
    .line 168
    :goto_4
    if-ge v9, v6, :cond_7

    .line 169
    .line 170
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v11

    .line 174
    check-cast v11, Lx0/h0;

    .line 175
    .line 176
    move v12, v13

    .line 177
    move-wide/from16 v17, v14

    .line 178
    .line 179
    and-long v13, v7, v17

    .line 180
    .line 181
    long-to-int v13, v13

    .line 182
    invoke-interface {v11, v2, v3, v4, v13}, Lx0/h0;->a(LO1/k;JI)I

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    invoke-static {v5}, Lbi/o;->s(Ljava/util/List;)I

    .line 187
    .line 188
    .line 189
    move-result v14

    .line 190
    if-eq v9, v14, :cond_6

    .line 191
    .line 192
    iget v14, v0, Lx0/Y;->c:I

    .line 193
    .line 194
    if-lt v11, v14, :cond_5

    .line 195
    .line 196
    add-int/2addr v13, v11

    .line 197
    sub-int v14, v10, v14

    .line 198
    .line 199
    if-gt v13, v14, :cond_5

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 203
    .line 204
    move v13, v12

    .line 205
    move-wide/from16 v14, v17

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_6
    :goto_5
    move v10, v11

    .line 209
    goto :goto_6

    .line 210
    :cond_7
    move v12, v13

    .line 211
    move-wide/from16 v17, v14

    .line 212
    .line 213
    move/from16 v10, p4

    .line 214
    .line 215
    :goto_6
    int-to-long v3, v1

    .line 216
    shl-long/2addr v3, v12

    .line 217
    int-to-long v5, v10

    .line 218
    and-long v5, v5, v17

    .line 219
    .line 220
    or-long/2addr v3, v5

    .line 221
    invoke-static {v3, v4, v7, v8}, LC3/b;->b(JJ)LO1/k;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    iget-object v0, v0, Lx0/Y;->d:La7/b;

    .line 226
    .line 227
    invoke-virtual {v0, v2, v1}, La7/b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    return-wide v3
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lx0/Y;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    check-cast p1, Lx0/Y;

    .line 11
    .line 12
    iget-wide v2, p1, Lx0/Y;->a:J

    .line 13
    .line 14
    iget-wide v4, p0, Lx0/Y;->a:J

    .line 15
    .line 16
    cmp-long v0, v4, v2

    .line 17
    .line 18
    if-nez v0, :cond_5

    .line 19
    .line 20
    iget-object v0, p0, Lx0/Y;->b:LO1/c;

    .line 21
    .line 22
    iget-object v2, p1, Lx0/Y;->b:LO1/c;

    .line 23
    .line 24
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget v0, p0, Lx0/Y;->c:I

    .line 32
    .line 33
    iget v2, p1, Lx0/Y;->c:I

    .line 34
    .line 35
    if-eq v0, v2, :cond_3

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    iget-object p0, p0, Lx0/Y;->d:La7/b;

    .line 39
    .line 40
    iget-object p1, p1, Lx0/Y;->d:La7/b;

    .line 41
    .line 42
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_4

    .line 47
    .line 48
    :goto_0
    return v1

    .line 49
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_5
    return v1
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-wide v0, p0, Lx0/Y;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lx0/Y;->b:LO1/c;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget v0, p0, Lx0/Y;->c:I

    .line 19
    .line 20
    invoke-static {v0, v2, v1}, LI/W;->a(III)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-object p0, p0, Lx0/Y;->d:La7/b;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    add-int/2addr p0, v0

    .line 31
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "DropdownMenuPositionProvider(contentOffset="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, Lx0/Y;->a:J

    .line 9
    .line 10
    invoke-static {v1, v2}, LO1/g;->a(J)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ", density="

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lx0/Y;->b:LO1/c;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ", verticalMargin="

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget v1, p0, Lx0/Y;->c:I

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v1, ", onPositionCalculated="

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lx0/Y;->d:La7/b;

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const/16 p0, 0x29

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method
