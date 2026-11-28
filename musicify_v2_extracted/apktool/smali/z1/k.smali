.class public final Lz1/k;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lz1/P;


# direct methods
.method public constructor <init>(Lz1/P;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz1/k;->a:Lz1/P;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_0

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lz1/k;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_1
    iget-object p0, p0, Lz1/k;->a:Lz1/P;

    .line 12
    .line 13
    check-cast p1, Lz1/k;

    .line 14
    .line 15
    iget-object v0, p1, Lz1/k;->a:Lz1/P;

    .line 16
    .line 17
    iget-object v1, p0, Lz1/P;->a:Lz1/c;

    .line 18
    .line 19
    iget-object v0, v0, Lz1/P;->a:Lz1/c;

    .line 20
    .line 21
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    iget-object p1, p1, Lz1/k;->a:Lz1/P;

    .line 29
    .line 30
    iget-object v0, p0, Lz1/P;->b:Lz1/X;

    .line 31
    .line 32
    iget-object v1, p1, Lz1/P;->b:Lz1/X;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lz1/X;->c(Lz1/X;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_3
    iget-object v0, p0, Lz1/P;->c:Ljava/util/List;

    .line 42
    .line 43
    iget-object v1, p1, Lz1/P;->c:Ljava/util/List;

    .line 44
    .line 45
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_4

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    iget v0, p0, Lz1/P;->d:I

    .line 53
    .line 54
    iget v1, p1, Lz1/P;->d:I

    .line 55
    .line 56
    if-eq v0, v1, :cond_5

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_5
    iget-boolean v0, p0, Lz1/P;->e:Z

    .line 60
    .line 61
    iget-boolean v1, p1, Lz1/P;->e:Z

    .line 62
    .line 63
    if-eq v0, v1, :cond_6

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_6
    iget v0, p0, Lz1/P;->f:I

    .line 67
    .line 68
    iget v1, p1, Lz1/P;->f:I

    .line 69
    .line 70
    if-ne v0, v1, :cond_b

    .line 71
    .line 72
    iget-object v0, p0, Lz1/P;->g:LO1/c;

    .line 73
    .line 74
    iget-object v1, p1, Lz1/P;->g:LO1/c;

    .line 75
    .line 76
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_7

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_7
    iget-object v0, p0, Lz1/P;->h:LO1/n;

    .line 84
    .line 85
    iget-object v1, p1, Lz1/P;->h:LO1/n;

    .line 86
    .line 87
    if-eq v0, v1, :cond_8

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_8
    iget-object v0, p0, Lz1/P;->i:LD1/f$a;

    .line 91
    .line 92
    iget-object v1, p1, Lz1/P;->i:LD1/f$a;

    .line 93
    .line 94
    if-eq v0, v1, :cond_9

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_9
    iget-wide v0, p0, Lz1/P;->j:J

    .line 98
    .line 99
    iget-wide p0, p1, Lz1/P;->j:J

    .line 100
    .line 101
    invoke-static {v0, v1, p0, p1}, LO1/a;->b(JJ)Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-nez p0, :cond_a

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_a
    :goto_0
    const/4 p0, 0x1

    .line 109
    return p0

    .line 110
    :cond_b
    :goto_1
    const/4 p0, 0x0

    .line 111
    return p0
.end method

.method public final hashCode()I
    .locals 8

    .line 1
    iget-object p0, p0, Lz1/k;->a:Lz1/P;

    .line 2
    .line 3
    iget-object v0, p0, Lz1/P;->a:Lz1/c;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz1/c;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-object v2, p0, Lz1/P;->b:Lz1/X;

    .line 13
    .line 14
    iget-object v3, v2, Lz1/X;->a:Lz1/L;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object v4, LO1/p;->b:[LO1/r;

    .line 20
    .line 21
    iget-wide v4, v3, Lz1/L;->b:J

    .line 22
    .line 23
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    mul-int/2addr v4, v1

    .line 28
    const/4 v5, 0x0

    .line 29
    iget-object v6, v3, Lz1/L;->c:LD1/p;

    .line 30
    .line 31
    if-eqz v6, :cond_0

    .line 32
    .line 33
    iget v6, v6, LD1/p;->a:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v6, v5

    .line 37
    :goto_0
    add-int/2addr v4, v6

    .line 38
    mul-int/2addr v4, v1

    .line 39
    iget-object v6, v3, Lz1/L;->d:LD1/n;

    .line 40
    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    iget v6, v6, LD1/n;->a:I

    .line 44
    .line 45
    invoke-static {v6}, Ljava/lang/Integer;->hashCode(I)I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v6, v5

    .line 51
    :goto_1
    add-int/2addr v4, v6

    .line 52
    mul-int/2addr v4, v1

    .line 53
    iget-object v6, v3, Lz1/L;->e:LD1/o;

    .line 54
    .line 55
    if-eqz v6, :cond_2

    .line 56
    .line 57
    iget v6, v6, LD1/o;->a:I

    .line 58
    .line 59
    invoke-static {v6}, Ljava/lang/Integer;->hashCode(I)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    move v6, v5

    .line 65
    :goto_2
    add-int/2addr v4, v6

    .line 66
    mul-int/2addr v4, v1

    .line 67
    iget-object v6, v3, Lz1/L;->f:LD1/f;

    .line 68
    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    goto :goto_3

    .line 76
    :cond_3
    move v6, v5

    .line 77
    :goto_3
    add-int/2addr v4, v6

    .line 78
    mul-int/2addr v4, v1

    .line 79
    iget-object v6, v3, Lz1/L;->g:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v6, :cond_4

    .line 82
    .line 83
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    goto :goto_4

    .line 88
    :cond_4
    move v6, v5

    .line 89
    :goto_4
    add-int/2addr v4, v6

    .line 90
    mul-int/2addr v4, v1

    .line 91
    iget-wide v6, v3, Lz1/L;->h:J

    .line 92
    .line 93
    invoke-static {v4, v1, v6, v7}, LF9/h;->b(IIJ)I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    iget-object v6, v3, Lz1/L;->i:LK1/a;

    .line 98
    .line 99
    if-eqz v6, :cond_5

    .line 100
    .line 101
    iget v6, v6, LK1/a;->a:F

    .line 102
    .line 103
    invoke-static {v6}, Ljava/lang/Float;->hashCode(F)I

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    goto :goto_5

    .line 108
    :cond_5
    move v6, v5

    .line 109
    :goto_5
    add-int/2addr v4, v6

    .line 110
    mul-int/2addr v4, v1

    .line 111
    iget-object v6, v3, Lz1/L;->j:LK1/l;

    .line 112
    .line 113
    if-eqz v6, :cond_6

    .line 114
    .line 115
    invoke-virtual {v6}, LK1/l;->hashCode()I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    goto :goto_6

    .line 120
    :cond_6
    move v6, v5

    .line 121
    :goto_6
    add-int/2addr v4, v6

    .line 122
    mul-int/2addr v4, v1

    .line 123
    iget-object v6, v3, Lz1/L;->k:LG1/c;

    .line 124
    .line 125
    if-eqz v6, :cond_7

    .line 126
    .line 127
    iget-object v6, v6, LG1/c;->a:Ljava/util/List;

    .line 128
    .line 129
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    goto :goto_7

    .line 134
    :cond_7
    move v6, v5

    .line 135
    :goto_7
    add-int/2addr v4, v6

    .line 136
    mul-int/2addr v4, v1

    .line 137
    sget v6, LV0/y;->j:I

    .line 138
    .line 139
    iget-wide v6, v3, Lz1/L;->l:J

    .line 140
    .line 141
    invoke-static {v4, v1, v6, v7}, LF9/h;->b(IIJ)I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    iget-object v3, v3, Lz1/L;->o:Lz1/C;

    .line 146
    .line 147
    if-eqz v3, :cond_8

    .line 148
    .line 149
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    goto :goto_8

    .line 154
    :cond_8
    move v3, v5

    .line 155
    :goto_8
    add-int/2addr v4, v3

    .line 156
    mul-int/2addr v4, v1

    .line 157
    iget-object v3, v2, Lz1/X;->b:Lz1/y;

    .line 158
    .line 159
    invoke-virtual {v3}, Lz1/y;->hashCode()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    add-int/2addr v3, v4

    .line 164
    mul-int/2addr v3, v1

    .line 165
    iget-object v2, v2, Lz1/X;->c:Lz1/D;

    .line 166
    .line 167
    if-eqz v2, :cond_9

    .line 168
    .line 169
    invoke-virtual {v2}, Lz1/D;->hashCode()I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    :cond_9
    add-int/2addr v3, v5

    .line 174
    add-int/2addr v3, v0

    .line 175
    mul-int/2addr v3, v1

    .line 176
    iget-object v0, p0, Lz1/P;->c:Ljava/util/List;

    .line 177
    .line 178
    invoke-static {v3, v1, v0}, LF9/i;->d(IILjava/util/List;)I

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    iget v2, p0, Lz1/P;->d:I

    .line 183
    .line 184
    add-int/2addr v0, v2

    .line 185
    mul-int/2addr v0, v1

    .line 186
    iget-boolean v2, p0, Lz1/P;->e:Z

    .line 187
    .line 188
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    iget v2, p0, Lz1/P;->f:I

    .line 193
    .line 194
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    iget-object v2, p0, Lz1/P;->g:LO1/c;

    .line 199
    .line 200
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    add-int/2addr v2, v0

    .line 205
    mul-int/2addr v2, v1

    .line 206
    iget-object v0, p0, Lz1/P;->h:LO1/n;

    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    add-int/2addr v0, v2

    .line 213
    mul-int/2addr v0, v1

    .line 214
    iget-object v2, p0, Lz1/P;->i:LD1/f$a;

    .line 215
    .line 216
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    add-int/2addr v2, v0

    .line 221
    mul-int/2addr v2, v1

    .line 222
    iget-wide v0, p0, Lz1/P;->j:J

    .line 223
    .line 224
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 225
    .line 226
    .line 227
    move-result p0

    .line 228
    add-int/2addr p0, v2

    .line 229
    return p0
.end method
