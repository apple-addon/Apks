.class public LC3/a;
.super LC3/b;
.source "SourceFile"

# interfaces
.implements Lw3/a;


# static fields
.field public static final rc:I

.field public static final sc:I

.field public static final tc:I

.field public static final uc:I

.field public static final vc:I

.field public static final wc:I

.field public static final xc:I

.field public static final yc:[I

.field public static final zc:[I


# instance fields
.field public pc:[B

.field public qc:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->m:Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sput v0, LC3/a;->rc:I

    .line 8
    .line 9
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->j:Lcom/fasterxml/jackson/core/l$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sput v0, LC3/a;->sc:I

    .line 16
    .line 17
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->l:Lcom/fasterxml/jackson/core/l$a;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sput v0, LC3/a;->tc:I

    .line 24
    .line 25
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->g:Lcom/fasterxml/jackson/core/l$a;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    sput v0, LC3/a;->uc:I

    .line 32
    .line 33
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->f:Lcom/fasterxml/jackson/core/l$a;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    sput v0, LC3/a;->vc:I

    .line 40
    .line 41
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->d:Lcom/fasterxml/jackson/core/l$a;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    sput v0, LC3/a;->wc:I

    .line 48
    .line 49
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->e:Lcom/fasterxml/jackson/core/l$a;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    sput v0, LC3/a;->xc:I

    .line 56
    .line 57
    invoke-static {}, LA3/a;->k()[I

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, LC3/a;->yc:[I

    .line 62
    .line 63
    invoke-static {}, LA3/a;->i()[I

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, LC3/a;->zc:[I

    .line 68
    .line 69
    return-void
.end method

.method public constructor <init>(LA3/d;ILD3/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LC3/b;-><init>(LA3/d;ILD3/a;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lx3/c;->L:[B

    .line 5
    .line 6
    iput-object p1, p0, LC3/a;->pc:[B

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A6(III)Lcom/fasterxml/jackson/core/p;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/b;->cb:[I

    .line 2
    .line 3
    sget-object v1, LC3/a;->zc:[I

    .line 4
    .line 5
    :goto_0
    iget v2, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    iget v3, p0, Lx3/b;->y2:I

    .line 8
    .line 9
    const/4 v4, 0x7

    .line 10
    if-lt v2, v3, :cond_0

    .line 11
    .line 12
    iput p1, p0, LC3/b;->db:I

    .line 13
    .line 14
    iput p2, p0, LC3/b;->fb:I

    .line 15
    .line 16
    iput p3, p0, LC3/b;->gb:I

    .line 17
    .line 18
    iput v4, p0, LC3/b;->lb:I

    .line 19
    .line 20
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 21
    .line 22
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_0
    iget-object v3, p0, LC3/a;->pc:[B

    .line 26
    .line 27
    add-int/lit8 v5, v2, 0x1

    .line 28
    .line 29
    iput v5, p0, Lx3/b;->x2:I

    .line 30
    .line 31
    aget-byte v2, v3, v2

    .line 32
    .line 33
    and-int/lit16 v2, v2, 0xff

    .line 34
    .line 35
    aget v3, v1, v2

    .line 36
    .line 37
    const/4 v5, 0x4

    .line 38
    const/4 v6, 0x1

    .line 39
    if-nez v3, :cond_3

    .line 40
    .line 41
    if-ge p3, v5, :cond_1

    .line 42
    .line 43
    :goto_1
    add-int/lit8 p3, p3, 0x1

    .line 44
    .line 45
    shl-int/lit8 p2, p2, 0x8

    .line 46
    .line 47
    or-int/2addr p2, v2

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    array-length p3, v0

    .line 50
    if-lt p1, p3, :cond_2

    .line 51
    .line 52
    array-length p3, v0

    .line 53
    invoke-static {v0, p3}, Lx3/b;->n5([II)[I

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    iput-object p3, p0, LC3/b;->cb:[I

    .line 58
    .line 59
    move-object v0, p3

    .line 60
    :cond_2
    add-int/lit8 p3, p1, 0x1

    .line 61
    .line 62
    aput p2, v0, p1

    .line 63
    .line 64
    :goto_2
    move p1, p3

    .line 65
    move p2, v2

    .line 66
    const/4 p3, 0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const/16 v3, 0x22

    .line 69
    .line 70
    if-ne v2, v3, :cond_8

    .line 71
    .line 72
    if-lez p3, :cond_5

    .line 73
    .line 74
    array-length v1, v0

    .line 75
    if-lt p1, v1, :cond_4

    .line 76
    .line 77
    array-length v1, v0

    .line 78
    invoke-static {v0, v1}, Lx3/b;->n5([II)[I

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p0, LC3/b;->cb:[I

    .line 83
    .line 84
    :cond_4
    add-int/lit8 v1, p1, 0x1

    .line 85
    .line 86
    invoke-static {p2, p3}, LC3/b;->G5(II)I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    aput p2, v0, p1

    .line 91
    .line 92
    move p1, v1

    .line 93
    goto :goto_3

    .line 94
    :cond_5
    if-nez p1, :cond_6

    .line 95
    .line 96
    const-string p1, ""

    .line 97
    .line 98
    invoke-virtual {p0, p1}, LC3/b;->A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    return-object p1

    .line 103
    :cond_6
    :goto_3
    iget-object p2, p0, LC3/b;->bb:LD3/a;

    .line 104
    .line 105
    invoke-virtual {p2, v0, p1}, LD3/a;->K([II)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    if-nez p2, :cond_7

    .line 110
    .line 111
    invoke-virtual {p0, v0, p1, p3}, LC3/b;->w5([III)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    :cond_7
    invoke-virtual {p0, p2}, LC3/b;->A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    return-object p1

    .line 120
    :cond_8
    const/16 v3, 0x5c

    .line 121
    .line 122
    const/16 v7, 0x8

    .line 123
    .line 124
    if-eq v2, v3, :cond_9

    .line 125
    .line 126
    const-string v3, "name"

    .line 127
    .line 128
    invoke-virtual {p0, v2, v3}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_9
    invoke-virtual {p0}, LC3/a;->S5()I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-gez v2, :cond_a

    .line 137
    .line 138
    iput v7, p0, LC3/b;->lb:I

    .line 139
    .line 140
    iput v4, p0, LC3/b;->mb:I

    .line 141
    .line 142
    iput p1, p0, LC3/b;->db:I

    .line 143
    .line 144
    iput p2, p0, LC3/b;->fb:I

    .line 145
    .line 146
    iput p3, p0, LC3/b;->gb:I

    .line 147
    .line 148
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 149
    .line 150
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 151
    .line 152
    return-object p1

    .line 153
    :cond_a
    :goto_4
    array-length v3, v0

    .line 154
    if-lt p1, v3, :cond_b

    .line 155
    .line 156
    array-length v3, v0

    .line 157
    invoke-static {v0, v3}, Lx3/b;->n5([II)[I

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iput-object v0, p0, LC3/b;->cb:[I

    .line 162
    .line 163
    :cond_b
    const/16 v3, 0x7f

    .line 164
    .line 165
    if-le v2, v3, :cond_f

    .line 166
    .line 167
    const/4 v3, 0x0

    .line 168
    if-lt p3, v5, :cond_c

    .line 169
    .line 170
    add-int/lit8 p3, p1, 0x1

    .line 171
    .line 172
    aput p2, v0, p1

    .line 173
    .line 174
    move p1, p3

    .line 175
    const/4 p2, 0x0

    .line 176
    const/4 p3, 0x0

    .line 177
    :cond_c
    const/16 v4, 0x800

    .line 178
    .line 179
    if-ge v2, v4, :cond_d

    .line 180
    .line 181
    shl-int/lit8 p2, p2, 0x8

    .line 182
    .line 183
    shr-int/lit8 v3, v2, 0x6

    .line 184
    .line 185
    or-int/lit16 v3, v3, 0xc0

    .line 186
    .line 187
    or-int/2addr p2, v3

    .line 188
    add-int/lit8 p3, p3, 0x1

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_d
    shl-int/lit8 p2, p2, 0x8

    .line 192
    .line 193
    shr-int/lit8 v4, v2, 0xc

    .line 194
    .line 195
    or-int/lit16 v4, v4, 0xe0

    .line 196
    .line 197
    or-int/2addr p2, v4

    .line 198
    add-int/lit8 p3, p3, 0x1

    .line 199
    .line 200
    if-lt p3, v5, :cond_e

    .line 201
    .line 202
    add-int/lit8 p3, p1, 0x1

    .line 203
    .line 204
    aput p2, v0, p1

    .line 205
    .line 206
    move p1, p3

    .line 207
    const/4 p3, 0x0

    .line 208
    goto :goto_5

    .line 209
    :cond_e
    move v3, p2

    .line 210
    :goto_5
    shl-int/lit8 p2, v3, 0x8

    .line 211
    .line 212
    shr-int/lit8 v3, v2, 0x6

    .line 213
    .line 214
    and-int/lit8 v3, v3, 0x3f

    .line 215
    .line 216
    or-int/lit16 v3, v3, 0x80

    .line 217
    .line 218
    or-int/2addr p2, v3

    .line 219
    add-int/2addr p3, v6

    .line 220
    :goto_6
    and-int/lit8 v2, v2, 0x3f

    .line 221
    .line 222
    or-int/lit16 v2, v2, 0x80

    .line 223
    .line 224
    :cond_f
    if-ge p3, v5, :cond_10

    .line 225
    .line 226
    goto/16 :goto_1

    .line 227
    .line 228
    :cond_10
    add-int/lit8 p3, p1, 0x1

    .line 229
    .line 230
    aput p2, v0, p1

    .line 231
    .line 232
    goto/16 :goto_2
.end method

.method public final B6(II)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/a;->pc:[B

    .line 2
    .line 3
    sget-object v1, LC3/a;->zc:[I

    .line 4
    .line 5
    add-int/lit8 v2, p1, 0x1

    .line 6
    .line 7
    aget-byte v3, v0, p1

    .line 8
    .line 9
    and-int/lit16 v3, v3, 0xff

    .line 10
    .line 11
    aget v4, v1, v3

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/16 v6, 0x22

    .line 15
    .line 16
    if-nez v4, :cond_6

    .line 17
    .line 18
    shl-int/lit8 p2, p2, 0x8

    .line 19
    .line 20
    or-int/2addr p2, v3

    .line 21
    add-int/lit8 v3, p1, 0x2

    .line 22
    .line 23
    aget-byte v2, v0, v2

    .line 24
    .line 25
    and-int/lit16 v2, v2, 0xff

    .line 26
    .line 27
    aget v4, v1, v2

    .line 28
    .line 29
    if-nez v4, :cond_4

    .line 30
    .line 31
    shl-int/lit8 p2, p2, 0x8

    .line 32
    .line 33
    or-int/2addr p2, v2

    .line 34
    add-int/lit8 v2, p1, 0x3

    .line 35
    .line 36
    aget-byte v3, v0, v3

    .line 37
    .line 38
    and-int/lit16 v3, v3, 0xff

    .line 39
    .line 40
    aget v4, v1, v3

    .line 41
    .line 42
    if-nez v4, :cond_2

    .line 43
    .line 44
    shl-int/lit8 p2, p2, 0x8

    .line 45
    .line 46
    or-int/2addr p2, v3

    .line 47
    const/4 v3, 0x4

    .line 48
    add-int/2addr p1, v3

    .line 49
    aget-byte v0, v0, v2

    .line 50
    .line 51
    and-int/lit16 v0, v0, 0xff

    .line 52
    .line 53
    aget v1, v1, v0

    .line 54
    .line 55
    if-nez v1, :cond_0

    .line 56
    .line 57
    invoke-virtual {p0, p1, v0, p2}, LC3/a;->C6(III)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_0
    if-ne v0, v6, :cond_1

    .line 63
    .line 64
    iput p1, p0, Lx3/b;->x2:I

    .line 65
    .line 66
    iget p1, p0, LC3/b;->eb:I

    .line 67
    .line 68
    invoke-virtual {p0, p1, p2, v3}, LC3/b;->C5(III)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_1
    return-object v5

    .line 74
    :cond_2
    if-ne v3, v6, :cond_3

    .line 75
    .line 76
    iput v2, p0, Lx3/b;->x2:I

    .line 77
    .line 78
    iget p1, p0, LC3/b;->eb:I

    .line 79
    .line 80
    const/4 v0, 0x3

    .line 81
    invoke-virtual {p0, p1, p2, v0}, LC3/b;->C5(III)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    return-object p1

    .line 86
    :cond_3
    return-object v5

    .line 87
    :cond_4
    if-ne v2, v6, :cond_5

    .line 88
    .line 89
    iput v3, p0, Lx3/b;->x2:I

    .line 90
    .line 91
    iget p1, p0, LC3/b;->eb:I

    .line 92
    .line 93
    const/4 v0, 0x2

    .line 94
    invoke-virtual {p0, p1, p2, v0}, LC3/b;->C5(III)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    return-object p1

    .line 99
    :cond_5
    return-object v5

    .line 100
    :cond_6
    if-ne v3, v6, :cond_7

    .line 101
    .line 102
    iput v2, p0, Lx3/b;->x2:I

    .line 103
    .line 104
    iget p1, p0, LC3/b;->eb:I

    .line 105
    .line 106
    const/4 v0, 0x1

    .line 107
    invoke-virtual {p0, p1, p2, v0}, LC3/b;->C5(III)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    return-object p1

    .line 112
    :cond_7
    return-object v5
.end method

.method public final C6(III)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/a;->pc:[B

    .line 2
    .line 3
    sget-object v1, LC3/a;->zc:[I

    .line 4
    .line 5
    add-int/lit8 v2, p1, 0x1

    .line 6
    .line 7
    aget-byte v3, v0, p1

    .line 8
    .line 9
    and-int/lit16 v3, v3, 0xff

    .line 10
    .line 11
    aget v4, v1, v3

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    const/16 v6, 0x22

    .line 15
    .line 16
    if-eqz v4, :cond_1

    .line 17
    .line 18
    if-ne v3, v6, :cond_0

    .line 19
    .line 20
    iput v2, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    iget p1, p0, LC3/b;->eb:I

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p0, p1, p3, p2, v0}, LC3/b;->D5(IIII)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    return-object v5

    .line 31
    :cond_1
    shl-int/lit8 p2, p2, 0x8

    .line 32
    .line 33
    or-int/2addr p2, v3

    .line 34
    add-int/lit8 v3, p1, 0x2

    .line 35
    .line 36
    aget-byte v2, v0, v2

    .line 37
    .line 38
    and-int/lit16 v2, v2, 0xff

    .line 39
    .line 40
    aget v4, v1, v2

    .line 41
    .line 42
    if-eqz v4, :cond_3

    .line 43
    .line 44
    if-ne v2, v6, :cond_2

    .line 45
    .line 46
    iput v3, p0, Lx3/b;->x2:I

    .line 47
    .line 48
    iget p1, p0, LC3/b;->eb:I

    .line 49
    .line 50
    const/4 v0, 0x2

    .line 51
    invoke-virtual {p0, p1, p3, p2, v0}, LC3/b;->D5(IIII)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_2
    return-object v5

    .line 57
    :cond_3
    shl-int/lit8 p2, p2, 0x8

    .line 58
    .line 59
    or-int/2addr p2, v2

    .line 60
    add-int/lit8 v2, p1, 0x3

    .line 61
    .line 62
    aget-byte v3, v0, v3

    .line 63
    .line 64
    and-int/lit16 v3, v3, 0xff

    .line 65
    .line 66
    aget v1, v1, v3

    .line 67
    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    if-ne v3, v6, :cond_4

    .line 71
    .line 72
    iput v2, p0, Lx3/b;->x2:I

    .line 73
    .line 74
    iget p1, p0, LC3/b;->eb:I

    .line 75
    .line 76
    const/4 v0, 0x3

    .line 77
    invoke-virtual {p0, p1, p3, p2, v0}, LC3/b;->D5(IIII)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_4
    return-object v5

    .line 83
    :cond_5
    shl-int/lit8 p2, p2, 0x8

    .line 84
    .line 85
    or-int/2addr p2, v3

    .line 86
    const/4 v1, 0x4

    .line 87
    add-int/2addr p1, v1

    .line 88
    aget-byte v0, v0, v2

    .line 89
    .line 90
    and-int/lit16 v0, v0, 0xff

    .line 91
    .line 92
    if-ne v0, v6, :cond_6

    .line 93
    .line 94
    iput p1, p0, Lx3/b;->x2:I

    .line 95
    .line 96
    iget p1, p0, LC3/b;->eb:I

    .line 97
    .line 98
    invoke-virtual {p0, p1, p3, p2, v1}, LC3/b;->D5(IIII)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    return-object p1

    .line 103
    :cond_6
    return-object v5
.end method

.method public D6(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 2
    .line 3
    invoke-virtual {p1}, LF3/n;->l()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lx3/b;->c5()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "Unrecognized token \'%s\': was expecting %s"

    .line 12
    .line 13
    invoke-virtual {p0, v1, p1, v0}, Lx3/c;->p4(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    return-object p1
.end method

.method public final E6(I)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    const/16 v0, 0x20

    .line 2
    .line 3
    if-eq p1, v0, :cond_3

    .line 4
    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    if-ne p1, v1, :cond_1

    .line 8
    .line 9
    iget p1, p0, Lx3/b;->I2:I

    .line 10
    .line 11
    add-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    iput p1, p0, Lx3/b;->I2:I

    .line 14
    .line 15
    iget p1, p0, Lx3/b;->x2:I

    .line 16
    .line 17
    iput p1, p0, Lx3/b;->V2:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/16 v1, 0xd

    .line 21
    .line 22
    if-ne p1, v1, :cond_2

    .line 23
    .line 24
    iget p1, p0, LC3/b;->qb:I

    .line 25
    .line 26
    add-int/lit8 p1, p1, 0x1

    .line 27
    .line 28
    iput p1, p0, LC3/b;->qb:I

    .line 29
    .line 30
    iget p1, p0, Lx3/b;->x2:I

    .line 31
    .line 32
    iput p1, p0, Lx3/b;->V2:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/16 v1, 0x9

    .line 36
    .line 37
    if-eq p1, v1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lx3/c;->z4(I)V

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_0
    iget p1, p0, Lx3/b;->x2:I

    .line 43
    .line 44
    iget v1, p0, Lx3/b;->y2:I

    .line 45
    .line 46
    if-lt p1, v1, :cond_4

    .line 47
    .line 48
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 49
    .line 50
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    return p1

    .line 54
    :cond_4
    iget-object v1, p0, LC3/a;->pc:[B

    .line 55
    .line 56
    add-int/lit8 v2, p1, 0x1

    .line 57
    .line 58
    iput v2, p0, Lx3/b;->x2:I

    .line 59
    .line 60
    aget-byte p1, v1, p1

    .line 61
    .line 62
    and-int/lit16 p1, p1, 0xff

    .line 63
    .line 64
    if-le p1, v0, :cond_0

    .line 65
    .line 66
    return p1
.end method

.method public final F6(I)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iput p1, p0, LC3/b;->lb:I

    .line 8
    .line 9
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v1, p0, LC3/a;->pc:[B

    .line 15
    .line 16
    add-int/lit8 v2, v0, 0x1

    .line 17
    .line 18
    iput v2, p0, Lx3/b;->x2:I

    .line 19
    .line 20
    aget-byte v0, v1, v0

    .line 21
    .line 22
    and-int/lit16 v0, v0, 0xff

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    if-eq p1, v1, :cond_2

    .line 26
    .line 27
    const/4 v1, 0x5

    .line 28
    if-eq p1, v1, :cond_1

    .line 29
    .line 30
    packed-switch p1, :pswitch_data_0

    .line 31
    .line 32
    .line 33
    invoke-static {}, LF3/p;->f()V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    return-object p1

    .line 38
    :pswitch_0
    invoke-virtual {p0, v0}, LC3/a;->V6(I)Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :pswitch_1
    invoke-virtual {p0, v0}, LC3/a;->W6(I)Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :pswitch_2
    invoke-virtual {p0, v0}, LC3/a;->X6(I)Lcom/fasterxml/jackson/core/p;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :pswitch_3
    invoke-virtual {p0, v0}, LC3/a;->U6(I)Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_1
    invoke-virtual {p0, v0}, LC3/a;->K6(I)Lcom/fasterxml/jackson/core/p;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :cond_2
    invoke-virtual {p0, v0}, LC3/a;->J6(I)Lcom/fasterxml/jackson/core/p;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0xc
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public G6()Lcom/fasterxml/jackson/core/p;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 4
    .line 5
    invoke-virtual {v1}, LF3/n;->n()[C

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LC3/a;->yc:[I

    .line 10
    .line 11
    iget v3, p0, Lx3/b;->y2:I

    .line 12
    .line 13
    array-length v4, v1

    .line 14
    add-int/2addr v4, v0

    .line 15
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    iget-object v4, p0, LC3/a;->pc:[B

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    :goto_0
    if-ge v0, v3, :cond_2

    .line 23
    .line 24
    aget-byte v6, v4, v0

    .line 25
    .line 26
    and-int/lit16 v6, v6, 0xff

    .line 27
    .line 28
    const/16 v7, 0x27

    .line 29
    .line 30
    if-ne v6, v7, :cond_0

    .line 31
    .line 32
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    iput v0, p0, Lx3/b;->x2:I

    .line 35
    .line 36
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 37
    .line 38
    invoke-virtual {v0, v5}, LF3/n;->J(I)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0

    .line 48
    :cond_0
    aget v7, v2, v6

    .line 49
    .line 50
    if-eqz v7, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 54
    .line 55
    add-int/lit8 v7, v5, 0x1

    .line 56
    .line 57
    int-to-char v6, v6

    .line 58
    aput-char v6, v1, v5

    .line 59
    .line 60
    move v5, v7

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    :goto_1
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 63
    .line 64
    invoke-virtual {v1, v5}, LF3/n;->J(I)V

    .line 65
    .line 66
    .line 67
    iput v0, p0, Lx3/b;->x2:I

    .line 68
    .line 69
    invoke-virtual {p0}, LC3/a;->d6()Lcom/fasterxml/jackson/core/p;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    return-object v0
.end method

.method public H3()Lcom/fasterxml/jackson/core/p;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_3

    .line 7
    .line 8
    iget-boolean v0, p0, Lx3/b;->q2:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_0
    iget-boolean v0, p0, LC3/b;->nb:Z

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    sget-object v1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, LC3/a;->x6()Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_1
    invoke-virtual {p0}, LC3/b;->z5()Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_2
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_3
    iget-object v1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 37
    .line 38
    sget-object v3, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    if-ne v1, v3, :cond_4

    .line 41
    .line 42
    invoke-virtual {p0}, LC3/a;->w6()Lcom/fasterxml/jackson/core/p;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_4
    const/4 v1, 0x0

    .line 48
    iput v1, p0, Lx3/b;->ba:I

    .line 49
    .line 50
    iget-wide v3, p0, Lx3/b;->C2:J

    .line 51
    .line 52
    int-to-long v5, v0

    .line 53
    add-long/2addr v3, v5

    .line 54
    iput-wide v3, p0, Lx3/b;->h3:J

    .line 55
    .line 56
    iput-object v2, p0, Lx3/b;->R8:[B

    .line 57
    .line 58
    iget-object v1, p0, LC3/a;->pc:[B

    .line 59
    .line 60
    add-int/lit8 v3, v0, 0x1

    .line 61
    .line 62
    iput v3, p0, Lx3/b;->x2:I

    .line 63
    .line 64
    aget-byte v0, v1, v0

    .line 65
    .line 66
    and-int/lit16 v0, v0, 0xff

    .line 67
    .line 68
    iget v1, p0, LC3/b;->jb:I

    .line 69
    .line 70
    packed-switch v1, :pswitch_data_0

    .line 71
    .line 72
    .line 73
    invoke-static {}, LF3/p;->f()V

    .line 74
    .line 75
    .line 76
    return-object v2

    .line 77
    :pswitch_0
    invoke-virtual {p0, v0}, LC3/a;->X6(I)Lcom/fasterxml/jackson/core/p;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    return-object v0

    .line 82
    :pswitch_1
    invoke-virtual {p0, v0}, LC3/a;->U6(I)Lcom/fasterxml/jackson/core/p;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :pswitch_2
    invoke-virtual {p0, v0}, LC3/a;->W6(I)Lcom/fasterxml/jackson/core/p;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0

    .line 92
    :pswitch_3
    invoke-virtual {p0, v0}, LC3/a;->K6(I)Lcom/fasterxml/jackson/core/p;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :pswitch_4
    invoke-virtual {p0, v0}, LC3/a;->J6(I)Lcom/fasterxml/jackson/core/p;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    return-object v0

    .line 102
    :pswitch_5
    invoke-virtual {p0, v0}, LC3/a;->U6(I)Lcom/fasterxml/jackson/core/p;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    return-object v0

    .line 107
    :pswitch_6
    invoke-virtual {p0, v0}, LC3/a;->H6(I)Lcom/fasterxml/jackson/core/p;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    return-object v0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final H6(I)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    const/16 v0, 0xef

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    iget v0, p0, LC3/b;->lb:I

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v1}, LC3/a;->e6(I)Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    :goto_0
    const/16 v0, 0x20

    .line 18
    .line 19
    if-gt p1, v0, :cond_7

    .line 20
    .line 21
    if-eq p1, v0, :cond_3

    .line 22
    .line 23
    const/16 v0, 0xa

    .line 24
    .line 25
    if-ne p1, v0, :cond_1

    .line 26
    .line 27
    iget p1, p0, Lx3/b;->I2:I

    .line 28
    .line 29
    add-int/2addr p1, v1

    .line 30
    iput p1, p0, Lx3/b;->I2:I

    .line 31
    .line 32
    iget p1, p0, Lx3/b;->x2:I

    .line 33
    .line 34
    iput p1, p0, Lx3/b;->V2:I

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v0, 0xd

    .line 38
    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    iget p1, p0, LC3/b;->qb:I

    .line 42
    .line 43
    add-int/2addr p1, v1

    .line 44
    iput p1, p0, LC3/b;->qb:I

    .line 45
    .line 46
    iget p1, p0, Lx3/b;->x2:I

    .line 47
    .line 48
    iput p1, p0, Lx3/b;->V2:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    const/16 v0, 0x9

    .line 52
    .line 53
    if-eq p1, v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lx3/c;->z4(I)V

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_1
    iget p1, p0, Lx3/b;->x2:I

    .line 59
    .line 60
    iget v0, p0, Lx3/b;->y2:I

    .line 61
    .line 62
    if-lt p1, v0, :cond_6

    .line 63
    .line 64
    const/4 p1, 0x3

    .line 65
    iput p1, p0, LC3/b;->lb:I

    .line 66
    .line 67
    iget-boolean p1, p0, Lx3/b;->q2:Z

    .line 68
    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    return-object p1

    .line 73
    :cond_4
    iget-boolean p1, p0, LC3/b;->nb:Z

    .line 74
    .line 75
    if-eqz p1, :cond_5

    .line 76
    .line 77
    invoke-virtual {p0}, LC3/b;->z5()Lcom/fasterxml/jackson/core/p;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_5
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_6
    iget-object v0, p0, LC3/a;->pc:[B

    .line 86
    .line 87
    add-int/lit8 v2, p1, 0x1

    .line 88
    .line 89
    iput v2, p0, Lx3/b;->x2:I

    .line 90
    .line 91
    aget-byte p1, v0, p1

    .line 92
    .line 93
    and-int/lit16 p1, p1, 0xff

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_7
    invoke-virtual {p0, p1}, LC3/a;->U6(I)Lcom/fasterxml/jackson/core/p;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    return-object p1
.end method

.method public I6()Lcom/fasterxml/jackson/core/p;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, LC3/a;->pc:[B

    .line 10
    .line 11
    add-int/lit8 v2, v0, 0x1

    .line 12
    .line 13
    aget-byte v3, v1, v0

    .line 14
    .line 15
    const/16 v4, 0x61

    .line 16
    .line 17
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    add-int/lit8 v3, v0, 0x2

    .line 20
    .line 21
    aget-byte v2, v1, v2

    .line 22
    .line 23
    const/16 v4, 0x6c

    .line 24
    .line 25
    if-ne v2, v4, :cond_1

    .line 26
    .line 27
    add-int/lit8 v2, v0, 0x3

    .line 28
    .line 29
    aget-byte v3, v1, v3

    .line 30
    .line 31
    const/16 v4, 0x73

    .line 32
    .line 33
    if-ne v3, v4, :cond_1

    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x4

    .line 36
    .line 37
    aget-byte v2, v1, v2

    .line 38
    .line 39
    const/16 v3, 0x65

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    aget-byte v1, v1, v0

    .line 44
    .line 45
    and-int/lit16 v1, v1, 0xff

    .line 46
    .line 47
    const/16 v2, 0x30

    .line 48
    .line 49
    if-lt v1, v2, :cond_0

    .line 50
    .line 51
    const/16 v2, 0x5d

    .line 52
    .line 53
    if-eq v1, v2, :cond_0

    .line 54
    .line 55
    const/16 v2, 0x7d

    .line 56
    .line 57
    if-ne v1, v2, :cond_1

    .line 58
    .line 59
    :cond_0
    iput v0, p0, Lx3/b;->x2:I

    .line 60
    .line 61
    sget-object v0, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0

    .line 68
    :cond_1
    const/16 v0, 0x12

    .line 69
    .line 70
    iput v0, p0, LC3/b;->lb:I

    .line 71
    .line 72
    const-string v0, "false"

    .line 73
    .line 74
    sget-object v1, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 75
    .line 76
    const/4 v2, 0x1

    .line 77
    invoke-virtual {p0, v0, v2, v1}, LC3/a;->n6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    return-object v0
.end method

.method public final J6(I)Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    if-gt p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LC3/a;->E6(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-gtz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x4

    .line 12
    iput p1, p0, LC3/b;->lb:I

    .line 13
    .line 14
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-virtual {p0}, LC3/b;->N5()V

    .line 18
    .line 19
    .line 20
    const/16 v0, 0x22

    .line 21
    .line 22
    if-eq p1, v0, :cond_2

    .line 23
    .line 24
    const/16 v0, 0x7d

    .line 25
    .line 26
    if-ne p1, v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, LC3/b;->y5()Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    invoke-virtual {p0, p1}, LC3/a;->z6(I)Lcom/fasterxml/jackson/core/p;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_2
    iget p1, p0, Lx3/b;->x2:I

    .line 39
    .line 40
    add-int/lit8 p1, p1, 0xd

    .line 41
    .line 42
    iget v0, p0, Lx3/b;->y2:I

    .line 43
    .line 44
    if-gt p1, v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, LC3/a;->b6()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {p0, p1}, LC3/b;->A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_3
    const/4 p1, 0x0

    .line 58
    invoke-virtual {p0, p1, p1, p1}, LC3/a;->A6(III)Lcom/fasterxml/jackson/core/p;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method public final K6(I)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x5

    .line 2
    const/16 v1, 0x20

    .line 3
    .line 4
    if-gt p1, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LC3/a;->E6(I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-gtz p1, :cond_0

    .line 11
    .line 12
    iput v0, p0, LC3/b;->lb:I

    .line 13
    .line 14
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    const/16 v2, 0x2c

    .line 18
    .line 19
    const/16 v3, 0x7d

    .line 20
    .line 21
    if-eq p1, v2, :cond_4

    .line 22
    .line 23
    if-ne p1, v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, LC3/b;->y5()Lcom/fasterxml/jackson/core/p;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_1
    const/16 v2, 0x23

    .line 31
    .line 32
    if-ne p1, v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v0}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_2
    const/16 v2, 0x2f

    .line 40
    .line 41
    if-ne p1, v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0, v0}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v2, "was expecting comma to separate "

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lx3/b;->b4:LB3/d;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/fasterxml/jackson/core/o;->q()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v2, " entries"

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_4
    iget p1, p0, Lx3/b;->x2:I

    .line 80
    .line 81
    iget v0, p0, Lx3/b;->y2:I

    .line 82
    .line 83
    const/4 v2, 0x4

    .line 84
    if-lt p1, v0, :cond_5

    .line 85
    .line 86
    iput v2, p0, LC3/b;->lb:I

    .line 87
    .line 88
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 89
    .line 90
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 91
    .line 92
    return-object p1

    .line 93
    :cond_5
    iget-object v0, p0, LC3/a;->pc:[B

    .line 94
    .line 95
    aget-byte v0, v0, p1

    .line 96
    .line 97
    add-int/lit8 p1, p1, 0x1

    .line 98
    .line 99
    iput p1, p0, Lx3/b;->x2:I

    .line 100
    .line 101
    if-gt v0, v1, :cond_6

    .line 102
    .line 103
    invoke-virtual {p0, v0}, LC3/a;->E6(I)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-gtz v0, :cond_6

    .line 108
    .line 109
    iput v2, p0, LC3/b;->lb:I

    .line 110
    .line 111
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 112
    .line 113
    return-object p1

    .line 114
    :cond_6
    invoke-virtual {p0}, LC3/b;->N5()V

    .line 115
    .line 116
    .line 117
    const/16 p1, 0x22

    .line 118
    .line 119
    if-eq v0, p1, :cond_8

    .line 120
    .line 121
    if-ne v0, v3, :cond_7

    .line 122
    .line 123
    iget p1, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 124
    .line 125
    sget v1, LC3/a;->rc:I

    .line 126
    .line 127
    and-int/2addr p1, v1

    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    invoke-virtual {p0}, LC3/b;->y5()Lcom/fasterxml/jackson/core/p;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    return-object p1

    .line 135
    :cond_7
    invoke-virtual {p0, v0}, LC3/a;->z6(I)Lcom/fasterxml/jackson/core/p;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    return-object p1

    .line 140
    :cond_8
    iget p1, p0, Lx3/b;->x2:I

    .line 141
    .line 142
    add-int/lit8 p1, p1, 0xd

    .line 143
    .line 144
    iget v0, p0, Lx3/b;->y2:I

    .line 145
    .line 146
    if-gt p1, v0, :cond_9

    .line 147
    .line 148
    invoke-virtual {p0}, LC3/a;->b6()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-eqz p1, :cond_9

    .line 153
    .line 154
    invoke-virtual {p0, p1}, LC3/b;->A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    return-object p1

    .line 159
    :cond_9
    const/4 p1, 0x0

    .line 160
    invoke-virtual {p0, p1, p1, p1}, LC3/a;->A6(III)Lcom/fasterxml/jackson/core/p;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    return-object p1
.end method

.method public L6([CII)Lcom/fasterxml/jackson/core/p;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x39

    .line 2
    .line 3
    const/16 v1, 0x30

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/16 v3, 0x2e

    .line 7
    .line 8
    if-ne p3, v3, :cond_5

    .line 9
    .line 10
    array-length p3, p1

    .line 11
    if-lt p2, p3, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 14
    .line 15
    invoke-virtual {p1}, LF3/n;->q()[C

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    add-int/lit8 p3, p2, 0x1

    .line 20
    .line 21
    aput-char v3, p1, p2

    .line 22
    .line 23
    move p2, p3

    .line 24
    const/4 p3, 0x0

    .line 25
    :goto_0
    iget v3, p0, Lx3/b;->x2:I

    .line 26
    .line 27
    iget v4, p0, Lx3/b;->y2:I

    .line 28
    .line 29
    if-lt v3, v4, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, LF3/n;->J(I)V

    .line 34
    .line 35
    .line 36
    const/16 p1, 0x1e

    .line 37
    .line 38
    iput p1, p0, LC3/b;->lb:I

    .line 39
    .line 40
    iput p3, p0, Lx3/b;->Za:I

    .line 41
    .line 42
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 43
    .line 44
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_1
    iget-object v4, p0, LC3/a;->pc:[B

    .line 48
    .line 49
    add-int/lit8 v5, v3, 0x1

    .line 50
    .line 51
    iput v5, p0, Lx3/b;->x2:I

    .line 52
    .line 53
    aget-byte v3, v4, v3

    .line 54
    .line 55
    if-lt v3, v1, :cond_4

    .line 56
    .line 57
    if-le v3, v0, :cond_2

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    array-length v4, p1

    .line 61
    if-lt p2, v4, :cond_3

    .line 62
    .line 63
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 64
    .line 65
    invoke-virtual {p1}, LF3/n;->q()[C

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :cond_3
    add-int/lit8 v4, p2, 0x1

    .line 70
    .line 71
    int-to-char v3, v3

    .line 72
    aput-char v3, p1, p2

    .line 73
    .line 74
    add-int/lit8 p3, p3, 0x1

    .line 75
    .line 76
    move p2, v4

    .line 77
    goto :goto_0

    .line 78
    :cond_4
    :goto_1
    and-int/lit16 v3, v3, 0xff

    .line 79
    .line 80
    if-nez p3, :cond_6

    .line 81
    .line 82
    const-string v4, "Decimal point not followed by a digit"

    .line 83
    .line 84
    invoke-virtual {p0, v3, v4}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    move v3, p3

    .line 89
    const/4 p3, 0x0

    .line 90
    :cond_6
    :goto_2
    iput p3, p0, Lx3/b;->Za:I

    .line 91
    .line 92
    const/16 p3, 0x65

    .line 93
    .line 94
    if-eq v3, p3, :cond_7

    .line 95
    .line 96
    const/16 p3, 0x45

    .line 97
    .line 98
    if-ne v3, p3, :cond_11

    .line 99
    .line 100
    :cond_7
    array-length p3, p1

    .line 101
    if-lt p2, p3, :cond_8

    .line 102
    .line 103
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 104
    .line 105
    invoke-virtual {p1}, LF3/n;->q()[C

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    :cond_8
    add-int/lit8 p3, p2, 0x1

    .line 110
    .line 111
    int-to-char v3, v3

    .line 112
    aput-char v3, p1, p2

    .line 113
    .line 114
    iget v3, p0, Lx3/b;->x2:I

    .line 115
    .line 116
    iget v4, p0, Lx3/b;->y2:I

    .line 117
    .line 118
    if-lt v3, v4, :cond_9

    .line 119
    .line 120
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 121
    .line 122
    invoke-virtual {p1, p3}, LF3/n;->J(I)V

    .line 123
    .line 124
    .line 125
    const/16 p1, 0x1f

    .line 126
    .line 127
    iput p1, p0, LC3/b;->lb:I

    .line 128
    .line 129
    iput v2, p0, Lx3/b;->ab:I

    .line 130
    .line 131
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 132
    .line 133
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 134
    .line 135
    return-object p1

    .line 136
    :cond_9
    iget-object v4, p0, LC3/a;->pc:[B

    .line 137
    .line 138
    add-int/lit8 v5, v3, 0x1

    .line 139
    .line 140
    iput v5, p0, Lx3/b;->x2:I

    .line 141
    .line 142
    aget-byte v3, v4, v3

    .line 143
    .line 144
    const/16 v4, 0x2d

    .line 145
    .line 146
    const/16 v5, 0x20

    .line 147
    .line 148
    if-eq v3, v4, :cond_b

    .line 149
    .line 150
    const/16 v4, 0x2b

    .line 151
    .line 152
    if-ne v3, v4, :cond_a

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_a
    :goto_3
    move p2, p3

    .line 156
    goto :goto_5

    .line 157
    :cond_b
    :goto_4
    array-length v4, p1

    .line 158
    if-lt p3, v4, :cond_c

    .line 159
    .line 160
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 161
    .line 162
    invoke-virtual {p1}, LF3/n;->q()[C

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    :cond_c
    add-int/lit8 p2, p2, 0x2

    .line 167
    .line 168
    int-to-char v3, v3

    .line 169
    aput-char v3, p1, p3

    .line 170
    .line 171
    iget p3, p0, Lx3/b;->x2:I

    .line 172
    .line 173
    iget v3, p0, Lx3/b;->y2:I

    .line 174
    .line 175
    if-lt p3, v3, :cond_d

    .line 176
    .line 177
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 178
    .line 179
    invoke-virtual {p1, p2}, LF3/n;->J(I)V

    .line 180
    .line 181
    .line 182
    iput v5, p0, LC3/b;->lb:I

    .line 183
    .line 184
    iput v2, p0, Lx3/b;->ab:I

    .line 185
    .line 186
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 187
    .line 188
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 189
    .line 190
    return-object p1

    .line 191
    :cond_d
    iget-object v3, p0, LC3/a;->pc:[B

    .line 192
    .line 193
    add-int/lit8 v4, p3, 0x1

    .line 194
    .line 195
    iput v4, p0, Lx3/b;->x2:I

    .line 196
    .line 197
    aget-byte v3, v3, p3

    .line 198
    .line 199
    :goto_5
    if-lt v3, v1, :cond_10

    .line 200
    .line 201
    if-gt v3, v0, :cond_10

    .line 202
    .line 203
    add-int/lit8 v2, v2, 0x1

    .line 204
    .line 205
    array-length p3, p1

    .line 206
    if-lt p2, p3, :cond_e

    .line 207
    .line 208
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 209
    .line 210
    invoke-virtual {p1}, LF3/n;->q()[C

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    :cond_e
    add-int/lit8 p3, p2, 0x1

    .line 215
    .line 216
    int-to-char v3, v3

    .line 217
    aput-char v3, p1, p2

    .line 218
    .line 219
    iget p2, p0, Lx3/b;->x2:I

    .line 220
    .line 221
    iget v3, p0, Lx3/b;->y2:I

    .line 222
    .line 223
    if-lt p2, v3, :cond_f

    .line 224
    .line 225
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 226
    .line 227
    invoke-virtual {p1, p3}, LF3/n;->J(I)V

    .line 228
    .line 229
    .line 230
    iput v5, p0, LC3/b;->lb:I

    .line 231
    .line 232
    iput v2, p0, Lx3/b;->ab:I

    .line 233
    .line 234
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 235
    .line 236
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 237
    .line 238
    return-object p1

    .line 239
    :cond_f
    iget-object v3, p0, LC3/a;->pc:[B

    .line 240
    .line 241
    add-int/lit8 v4, p2, 0x1

    .line 242
    .line 243
    iput v4, p0, Lx3/b;->x2:I

    .line 244
    .line 245
    aget-byte v3, v3, p2

    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_10
    and-int/lit16 p1, v3, 0xff

    .line 249
    .line 250
    if-nez v2, :cond_11

    .line 251
    .line 252
    const-string p3, "Exponent indicator not followed by a digit"

    .line 253
    .line 254
    invoke-virtual {p0, p1, p3}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 255
    .line 256
    .line 257
    :cond_11
    iget p1, p0, Lx3/b;->x2:I

    .line 258
    .line 259
    add-int/lit8 p1, p1, -0x1

    .line 260
    .line 261
    iput p1, p0, Lx3/b;->x2:I

    .line 262
    .line 263
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 264
    .line 265
    invoke-virtual {p1, p2}, LF3/n;->J(I)V

    .line 266
    .line 267
    .line 268
    iput v2, p0, Lx3/b;->ab:I

    .line 269
    .line 270
    sget-object p1, Lcom/fasterxml/jackson/core/p;->s:Lcom/fasterxml/jackson/core/p;

    .line 271
    .line 272
    invoke-virtual {p0, p1}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    return-object p1
.end method

.method public M6()Lcom/fasterxml/jackson/core/p;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lx3/b;->Xa:Z

    .line 3
    .line 4
    iget v1, p0, Lx3/b;->x2:I

    .line 5
    .line 6
    iget v2, p0, Lx3/b;->y2:I

    .line 7
    .line 8
    if-lt v1, v2, :cond_0

    .line 9
    .line 10
    const/16 v0, 0x17

    .line 11
    .line 12
    iput v0, p0, LC3/b;->lb:I

    .line 13
    .line 14
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-object v2, p0, LC3/a;->pc:[B

    .line 20
    .line 21
    add-int/lit8 v3, v1, 0x1

    .line 22
    .line 23
    iput v3, p0, Lx3/b;->x2:I

    .line 24
    .line 25
    aget-byte v1, v2, v1

    .line 26
    .line 27
    and-int/lit16 v1, v1, 0xff

    .line 28
    .line 29
    const/16 v2, 0x39

    .line 30
    .line 31
    const-string v3, "expected digit (0-9) to follow minus sign, for valid numeric value"

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/16 v5, 0x30

    .line 35
    .line 36
    if-gt v1, v5, :cond_2

    .line 37
    .line 38
    if-ne v1, v5, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, LC3/a;->s6()Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :cond_1
    invoke-virtual {p0, v1, v3}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    if-le v1, v2, :cond_4

    .line 50
    .line 51
    const/16 v6, 0x49

    .line 52
    .line 53
    if-ne v1, v6, :cond_3

    .line 54
    .line 55
    const/4 v0, 0x3

    .line 56
    invoke-virtual {p0, v0, v4}, LC3/a;->p6(II)Lcom/fasterxml/jackson/core/p;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    return-object v0

    .line 61
    :cond_3
    invoke-virtual {p0, v1, v3}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_4
    :goto_0
    iget-object v3, p0, Lx3/b;->I4:LF3/n;

    .line 65
    .line 66
    invoke-virtual {v3}, LF3/n;->n()[C

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    const/4 v6, 0x0

    .line 71
    const/16 v7, 0x2d

    .line 72
    .line 73
    aput-char v7, v3, v6

    .line 74
    .line 75
    int-to-char v1, v1

    .line 76
    aput-char v1, v3, v0

    .line 77
    .line 78
    iget v1, p0, Lx3/b;->x2:I

    .line 79
    .line 80
    iget v6, p0, Lx3/b;->y2:I

    .line 81
    .line 82
    const/16 v7, 0x1a

    .line 83
    .line 84
    if-lt v1, v6, :cond_5

    .line 85
    .line 86
    iput v7, p0, LC3/b;->lb:I

    .line 87
    .line 88
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 89
    .line 90
    invoke-virtual {v1, v4}, LF3/n;->J(I)V

    .line 91
    .line 92
    .line 93
    iput v0, p0, Lx3/b;->Ya:I

    .line 94
    .line 95
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 96
    .line 97
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_5
    iget-object v6, p0, LC3/a;->pc:[B

    .line 101
    .line 102
    aget-byte v1, v6, v1

    .line 103
    .line 104
    :goto_1
    if-ge v1, v5, :cond_6

    .line 105
    .line 106
    const/16 v2, 0x2e

    .line 107
    .line 108
    if-ne v1, v2, :cond_7

    .line 109
    .line 110
    add-int/lit8 v2, v4, -0x1

    .line 111
    .line 112
    iput v2, p0, Lx3/b;->Ya:I

    .line 113
    .line 114
    iget v2, p0, Lx3/b;->x2:I

    .line 115
    .line 116
    add-int/2addr v2, v0

    .line 117
    iput v2, p0, Lx3/b;->x2:I

    .line 118
    .line 119
    invoke-virtual {p0, v3, v4, v1}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    return-object v0

    .line 124
    :cond_6
    if-le v1, v2, :cond_9

    .line 125
    .line 126
    const/16 v2, 0x65

    .line 127
    .line 128
    if-eq v1, v2, :cond_8

    .line 129
    .line 130
    const/16 v2, 0x45

    .line 131
    .line 132
    if-ne v1, v2, :cond_7

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_7
    add-int/lit8 v0, v4, -0x1

    .line 136
    .line 137
    iput v0, p0, Lx3/b;->Ya:I

    .line 138
    .line 139
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 140
    .line 141
    invoke-virtual {v0, v4}, LF3/n;->J(I)V

    .line 142
    .line 143
    .line 144
    sget-object v0, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 145
    .line 146
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    return-object v0

    .line 151
    :cond_8
    :goto_2
    add-int/lit8 v2, v4, -0x1

    .line 152
    .line 153
    iput v2, p0, Lx3/b;->Ya:I

    .line 154
    .line 155
    iget v2, p0, Lx3/b;->x2:I

    .line 156
    .line 157
    add-int/2addr v2, v0

    .line 158
    iput v2, p0, Lx3/b;->x2:I

    .line 159
    .line 160
    invoke-virtual {p0, v3, v4, v1}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    return-object v0

    .line 165
    :cond_9
    array-length v6, v3

    .line 166
    if-lt v4, v6, :cond_a

    .line 167
    .line 168
    iget-object v3, p0, Lx3/b;->I4:LF3/n;

    .line 169
    .line 170
    invoke-virtual {v3}, LF3/n;->q()[C

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    :cond_a
    add-int/lit8 v6, v4, 0x1

    .line 175
    .line 176
    int-to-char v1, v1

    .line 177
    aput-char v1, v3, v4

    .line 178
    .line 179
    iget v1, p0, Lx3/b;->x2:I

    .line 180
    .line 181
    add-int/2addr v1, v0

    .line 182
    iput v1, p0, Lx3/b;->x2:I

    .line 183
    .line 184
    iget v4, p0, Lx3/b;->y2:I

    .line 185
    .line 186
    if-lt v1, v4, :cond_b

    .line 187
    .line 188
    iput v7, p0, LC3/b;->lb:I

    .line 189
    .line 190
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 191
    .line 192
    invoke-virtual {v0, v6}, LF3/n;->J(I)V

    .line 193
    .line 194
    .line 195
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 196
    .line 197
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 198
    .line 199
    return-object v0

    .line 200
    :cond_b
    iget-object v4, p0, LC3/a;->pc:[B

    .line 201
    .line 202
    aget-byte v1, v4, v1

    .line 203
    .line 204
    and-int/lit16 v1, v1, 0xff

    .line 205
    .line 206
    move v4, v6

    .line 207
    goto :goto_1
.end method

.method public N4()C
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, LF3/p;->f()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x20

    .line 5
    .line 6
    return v0
.end method

.method public N6()Lcom/fasterxml/jackson/core/p;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x3

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, LC3/a;->pc:[B

    .line 10
    .line 11
    add-int/lit8 v2, v0, 0x1

    .line 12
    .line 13
    aget-byte v3, v1, v0

    .line 14
    .line 15
    const/16 v4, 0x75

    .line 16
    .line 17
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    add-int/lit8 v3, v0, 0x2

    .line 20
    .line 21
    aget-byte v2, v1, v2

    .line 22
    .line 23
    const/16 v4, 0x6c

    .line 24
    .line 25
    if-ne v2, v4, :cond_1

    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x3

    .line 28
    .line 29
    aget-byte v2, v1, v3

    .line 30
    .line 31
    if-ne v2, v4, :cond_1

    .line 32
    .line 33
    aget-byte v1, v1, v0

    .line 34
    .line 35
    and-int/lit16 v1, v1, 0xff

    .line 36
    .line 37
    const/16 v2, 0x30

    .line 38
    .line 39
    if-lt v1, v2, :cond_0

    .line 40
    .line 41
    const/16 v2, 0x5d

    .line 42
    .line 43
    if-eq v1, v2, :cond_0

    .line 44
    .line 45
    const/16 v2, 0x7d

    .line 46
    .line 47
    if-ne v1, v2, :cond_1

    .line 48
    .line 49
    :cond_0
    iput v0, p0, Lx3/b;->x2:I

    .line 50
    .line 51
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0

    .line 58
    :cond_1
    const/16 v0, 0x10

    .line 59
    .line 60
    iput v0, p0, LC3/b;->lb:I

    .line 61
    .line 62
    const-string v0, "null"

    .line 63
    .line 64
    sget-object v1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    invoke-virtual {p0, v0, v2, v1}, LC3/a;->n6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method

.method public O6()Lcom/fasterxml/jackson/core/p;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x18

    .line 8
    .line 9
    iput v0, p0, LC3/b;->lb:I

    .line 10
    .line 11
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v1, p0, LC3/a;->pc:[B

    .line 17
    .line 18
    add-int/lit8 v2, v0, 0x1

    .line 19
    .line 20
    aget-byte v0, v1, v0

    .line 21
    .line 22
    and-int/lit16 v0, v0, 0xff

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/16 v3, 0x30

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    if-ge v0, v3, :cond_1

    .line 29
    .line 30
    const/16 v5, 0x2e

    .line 31
    .line 32
    if-ne v0, v5, :cond_3

    .line 33
    .line 34
    iput v2, p0, Lx3/b;->x2:I

    .line 35
    .line 36
    iput v4, p0, Lx3/b;->Ya:I

    .line 37
    .line 38
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 39
    .line 40
    invoke-virtual {v2}, LF3/n;->n()[C

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    aput-char v3, v2, v1

    .line 45
    .line 46
    invoke-virtual {p0, v2, v4, v0}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0

    .line 51
    :cond_1
    const/16 v5, 0x39

    .line 52
    .line 53
    if-le v0, v5, :cond_5

    .line 54
    .line 55
    const/16 v5, 0x65

    .line 56
    .line 57
    if-eq v0, v5, :cond_4

    .line 58
    .line 59
    const/16 v5, 0x45

    .line 60
    .line 61
    if-ne v0, v5, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/16 v2, 0x5d

    .line 65
    .line 66
    if-eq v0, v2, :cond_3

    .line 67
    .line 68
    const/16 v2, 0x7d

    .line 69
    .line 70
    if-eq v0, v2, :cond_3

    .line 71
    .line 72
    const-string v2, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow \'0\'"

    .line 73
    .line 74
    invoke-virtual {p0, v0, v2}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    const-string v0, "0"

    .line 78
    .line 79
    invoke-virtual {p0, v1, v0}, LC3/b;->P5(ILjava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0

    .line 84
    :cond_4
    :goto_0
    iput v2, p0, Lx3/b;->x2:I

    .line 85
    .line 86
    iput v4, p0, Lx3/b;->Ya:I

    .line 87
    .line 88
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 89
    .line 90
    invoke-virtual {v2}, LF3/n;->n()[C

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    aput-char v3, v2, v1

    .line 95
    .line 96
    invoke-virtual {p0, v2, v4, v0}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    return-object v0

    .line 101
    :cond_5
    invoke-virtual {p0}, LC3/a;->t6()Lcom/fasterxml/jackson/core/p;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    return-object v0
.end method

.method public P6(I)Lcom/fasterxml/jackson/core/p;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lx3/b;->Xa:Z

    .line 3
    .line 4
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 5
    .line 6
    invoke-virtual {v1}, LF3/n;->n()[C

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    int-to-char p1, p1

    .line 11
    aput-char p1, v1, v0

    .line 12
    .line 13
    iget p1, p0, Lx3/b;->x2:I

    .line 14
    .line 15
    iget v0, p0, Lx3/b;->y2:I

    .line 16
    .line 17
    const/16 v2, 0x1a

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-lt p1, v0, :cond_0

    .line 21
    .line 22
    iput v2, p0, LC3/b;->lb:I

    .line 23
    .line 24
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 25
    .line 26
    invoke-virtual {p1, v3}, LF3/n;->J(I)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_0
    iget-object v0, p0, LC3/a;->pc:[B

    .line 35
    .line 36
    aget-byte p1, v0, p1

    .line 37
    .line 38
    and-int/lit16 p1, p1, 0xff

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    :goto_0
    const/16 v4, 0x30

    .line 42
    .line 43
    if-ge p1, v4, :cond_1

    .line 44
    .line 45
    const/16 v2, 0x2e

    .line 46
    .line 47
    if-ne p1, v2, :cond_2

    .line 48
    .line 49
    iput v0, p0, Lx3/b;->Ya:I

    .line 50
    .line 51
    iget v2, p0, Lx3/b;->x2:I

    .line 52
    .line 53
    add-int/2addr v2, v3

    .line 54
    iput v2, p0, Lx3/b;->x2:I

    .line 55
    .line 56
    invoke-virtual {p0, v1, v0, p1}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :cond_1
    const/16 v4, 0x39

    .line 62
    .line 63
    if-le p1, v4, :cond_4

    .line 64
    .line 65
    const/16 v2, 0x65

    .line 66
    .line 67
    if-eq p1, v2, :cond_3

    .line 68
    .line 69
    const/16 v2, 0x45

    .line 70
    .line 71
    if-ne p1, v2, :cond_2

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    iput v0, p0, Lx3/b;->Ya:I

    .line 75
    .line 76
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 77
    .line 78
    invoke-virtual {p1, v0}, LF3/n;->J(I)V

    .line 79
    .line 80
    .line 81
    sget-object p1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 82
    .line 83
    invoke-virtual {p0, p1}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_3
    :goto_1
    iput v0, p0, Lx3/b;->Ya:I

    .line 89
    .line 90
    iget v2, p0, Lx3/b;->x2:I

    .line 91
    .line 92
    add-int/2addr v2, v3

    .line 93
    iput v2, p0, Lx3/b;->x2:I

    .line 94
    .line 95
    invoke-virtual {p0, v1, v0, p1}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    return-object p1

    .line 100
    :cond_4
    array-length v4, v1

    .line 101
    if-lt v0, v4, :cond_5

    .line 102
    .line 103
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 104
    .line 105
    invoke-virtual {v1}, LF3/n;->q()[C

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    :cond_5
    add-int/lit8 v4, v0, 0x1

    .line 110
    .line 111
    int-to-char p1, p1

    .line 112
    aput-char p1, v1, v0

    .line 113
    .line 114
    iget p1, p0, Lx3/b;->x2:I

    .line 115
    .line 116
    add-int/2addr p1, v3

    .line 117
    iput p1, p0, Lx3/b;->x2:I

    .line 118
    .line 119
    iget v0, p0, Lx3/b;->y2:I

    .line 120
    .line 121
    if-lt p1, v0, :cond_6

    .line 122
    .line 123
    iput v2, p0, LC3/b;->lb:I

    .line 124
    .line 125
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 126
    .line 127
    invoke-virtual {p1, v4}, LF3/n;->J(I)V

    .line 128
    .line 129
    .line 130
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 131
    .line 132
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 133
    .line 134
    return-object p1

    .line 135
    :cond_6
    iget-object v0, p0, LC3/a;->pc:[B

    .line 136
    .line 137
    aget-byte p1, v0, p1

    .line 138
    .line 139
    and-int/lit16 p1, p1, 0xff

    .line 140
    .line 141
    move v0, v4

    .line 142
    goto :goto_0
.end method

.method public final Q6(I)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 2
    .line 3
    sget v1, LC3/a;->wc:I

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    const/16 v1, 0x2f

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "maybe a (non-standard) comment? (not recognized as one since Feature \'ALLOW_COMMENTS\' not enabled for parser)"

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lx3/b;->x2:I

    .line 16
    .line 17
    iget v2, p0, Lx3/b;->y2:I

    .line 18
    .line 19
    if-lt v0, v2, :cond_1

    .line 20
    .line 21
    iput p1, p0, LC3/b;->fb:I

    .line 22
    .line 23
    const/16 p1, 0x33

    .line 24
    .line 25
    iput p1, p0, LC3/b;->lb:I

    .line 26
    .line 27
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 28
    .line 29
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_1
    iget-object v2, p0, LC3/a;->pc:[B

    .line 33
    .line 34
    add-int/lit8 v3, v0, 0x1

    .line 35
    .line 36
    iput v3, p0, Lx3/b;->x2:I

    .line 37
    .line 38
    aget-byte v0, v2, v0

    .line 39
    .line 40
    const/16 v2, 0x2a

    .line 41
    .line 42
    if-ne v0, v2, :cond_2

    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    invoke-virtual {p0, p1, v0}, LC3/a;->f6(IZ)Lcom/fasterxml/jackson/core/p;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_2
    if-ne v0, v1, :cond_3

    .line 51
    .line 52
    invoke-virtual {p0, p1}, LC3/a;->g6(I)Lcom/fasterxml/jackson/core/p;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_3
    and-int/lit16 p1, v0, 0xff

    .line 58
    .line 59
    const-string v0, "was expecting either \'*\' or \'/\' for a comment"

    .line 60
    .line 61
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    return-object p1
.end method

.method public R6()Lcom/fasterxml/jackson/core/p;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 4
    .line 5
    invoke-virtual {v1}, LF3/n;->n()[C

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LC3/a;->yc:[I

    .line 10
    .line 11
    iget v3, p0, Lx3/b;->y2:I

    .line 12
    .line 13
    array-length v4, v1

    .line 14
    add-int/2addr v4, v0

    .line 15
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    iget-object v4, p0, LC3/a;->pc:[B

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    :goto_0
    if-ge v0, v3, :cond_1

    .line 23
    .line 24
    aget-byte v6, v4, v0

    .line 25
    .line 26
    and-int/lit16 v6, v6, 0xff

    .line 27
    .line 28
    aget v7, v2, v6

    .line 29
    .line 30
    if-eqz v7, :cond_0

    .line 31
    .line 32
    const/16 v1, 0x22

    .line 33
    .line 34
    if-ne v6, v1, :cond_1

    .line 35
    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    iput v0, p0, Lx3/b;->x2:I

    .line 39
    .line 40
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 41
    .line 42
    invoke-virtual {v0, v5}, LF3/n;->J(I)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    return-object v0

    .line 52
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    add-int/lit8 v7, v5, 0x1

    .line 55
    .line 56
    int-to-char v6, v6

    .line 57
    aput-char v6, v1, v5

    .line 58
    .line 59
    move v5, v7

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 62
    .line 63
    invoke-virtual {v1, v5}, LF3/n;->J(I)V

    .line 64
    .line 65
    .line 66
    iput v0, p0, Lx3/b;->x2:I

    .line 67
    .line 68
    invoke-virtual {p0}, LC3/a;->v6()Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0
.end method

.method public final S5()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->y2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->x2:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    const/4 v1, 0x5

    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-virtual {p0, v0, v1}, LC3/a;->U5(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    invoke-virtual {p0}, LC3/a;->T5()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0
.end method

.method public S6()Lcom/fasterxml/jackson/core/p;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x3

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, LC3/a;->pc:[B

    .line 10
    .line 11
    add-int/lit8 v2, v0, 0x1

    .line 12
    .line 13
    aget-byte v3, v1, v0

    .line 14
    .line 15
    const/16 v4, 0x72

    .line 16
    .line 17
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    add-int/lit8 v3, v0, 0x2

    .line 20
    .line 21
    aget-byte v2, v1, v2

    .line 22
    .line 23
    const/16 v4, 0x75

    .line 24
    .line 25
    if-ne v2, v4, :cond_1

    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x3

    .line 28
    .line 29
    aget-byte v2, v1, v3

    .line 30
    .line 31
    const/16 v3, 0x65

    .line 32
    .line 33
    if-ne v2, v3, :cond_1

    .line 34
    .line 35
    aget-byte v1, v1, v0

    .line 36
    .line 37
    and-int/lit16 v1, v1, 0xff

    .line 38
    .line 39
    const/16 v2, 0x30

    .line 40
    .line 41
    if-lt v1, v2, :cond_0

    .line 42
    .line 43
    const/16 v2, 0x5d

    .line 44
    .line 45
    if-eq v1, v2, :cond_0

    .line 46
    .line 47
    const/16 v2, 0x7d

    .line 48
    .line 49
    if-ne v1, v2, :cond_1

    .line 50
    .line 51
    :cond_0
    iput v0, p0, Lx3/b;->x2:I

    .line 52
    .line 53
    sget-object v0, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0

    .line 60
    :cond_1
    const/16 v0, 0x11

    .line 61
    .line 62
    iput v0, p0, LC3/b;->lb:I

    .line 63
    .line 64
    const-string v0, "true"

    .line 65
    .line 66
    sget-object v1, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 67
    .line 68
    const/4 v2, 0x1

    .line 69
    invoke-virtual {p0, v0, v2, v1}, LC3/a;->n6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    return-object v0
.end method

.method public T3(Ljava/io/OutputStream;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->y2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->x2:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    iget-object v2, p0, LC3/a;->pc:[B

    .line 9
    .line 10
    invoke-virtual {p1, v2, v1, v0}, Ljava/io/OutputStream;->write([BII)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return v0
.end method

.method public final T5()I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/a;->pc:[B

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->x2:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iput v2, p0, Lx3/b;->x2:I

    .line 8
    .line 9
    aget-byte v3, v0, v1

    .line 10
    .line 11
    const/16 v4, 0x22

    .line 12
    .line 13
    if-eq v3, v4, :cond_8

    .line 14
    .line 15
    const/16 v4, 0x2f

    .line 16
    .line 17
    if-eq v3, v4, :cond_8

    .line 18
    .line 19
    const/16 v4, 0x5c

    .line 20
    .line 21
    if-eq v3, v4, :cond_8

    .line 22
    .line 23
    const/16 v4, 0x62

    .line 24
    .line 25
    if-eq v3, v4, :cond_7

    .line 26
    .line 27
    const/16 v4, 0x66

    .line 28
    .line 29
    if-eq v3, v4, :cond_6

    .line 30
    .line 31
    const/16 v4, 0x6e

    .line 32
    .line 33
    if-eq v3, v4, :cond_5

    .line 34
    .line 35
    const/16 v4, 0x72

    .line 36
    .line 37
    if-eq v3, v4, :cond_4

    .line 38
    .line 39
    const/16 v4, 0x74

    .line 40
    .line 41
    if-eq v3, v4, :cond_3

    .line 42
    .line 43
    const/16 v4, 0x75

    .line 44
    .line 45
    if-eq v3, v4, :cond_0

    .line 46
    .line 47
    int-to-char v0, v3

    .line 48
    invoke-virtual {p0, v0}, Lx3/b;->T4(C)C

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    return v0

    .line 53
    :cond_0
    add-int/lit8 v1, v1, 0x2

    .line 54
    .line 55
    iput v1, p0, Lx3/b;->x2:I

    .line 56
    .line 57
    aget-byte v0, v0, v2

    .line 58
    .line 59
    invoke-static {v0}, LA3/a;->c(I)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-ltz v1, :cond_2

    .line 64
    .line 65
    iget-object v0, p0, LC3/a;->pc:[B

    .line 66
    .line 67
    iget v2, p0, Lx3/b;->x2:I

    .line 68
    .line 69
    add-int/lit8 v3, v2, 0x1

    .line 70
    .line 71
    iput v3, p0, Lx3/b;->x2:I

    .line 72
    .line 73
    aget-byte v0, v0, v2

    .line 74
    .line 75
    invoke-static {v0}, LA3/a;->c(I)I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-ltz v2, :cond_2

    .line 80
    .line 81
    shl-int/lit8 v0, v1, 0x4

    .line 82
    .line 83
    or-int/2addr v0, v2

    .line 84
    iget-object v1, p0, LC3/a;->pc:[B

    .line 85
    .line 86
    iget v2, p0, Lx3/b;->x2:I

    .line 87
    .line 88
    add-int/lit8 v3, v2, 0x1

    .line 89
    .line 90
    iput v3, p0, Lx3/b;->x2:I

    .line 91
    .line 92
    aget-byte v1, v1, v2

    .line 93
    .line 94
    invoke-static {v1}, LA3/a;->c(I)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-ltz v2, :cond_1

    .line 99
    .line 100
    shl-int/lit8 v0, v0, 0x4

    .line 101
    .line 102
    or-int/2addr v0, v2

    .line 103
    iget-object v1, p0, LC3/a;->pc:[B

    .line 104
    .line 105
    iget v2, p0, Lx3/b;->x2:I

    .line 106
    .line 107
    add-int/lit8 v3, v2, 0x1

    .line 108
    .line 109
    iput v3, p0, Lx3/b;->x2:I

    .line 110
    .line 111
    aget-byte v1, v1, v2

    .line 112
    .line 113
    invoke-static {v1}, LA3/a;->c(I)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-ltz v2, :cond_1

    .line 118
    .line 119
    shl-int/lit8 v0, v0, 0x4

    .line 120
    .line 121
    or-int/2addr v0, v2

    .line 122
    return v0

    .line 123
    :cond_1
    move v0, v1

    .line 124
    :cond_2
    and-int/lit16 v0, v0, 0xff

    .line 125
    .line 126
    const-string v1, "expected a hex-digit for character escape sequence"

    .line 127
    .line 128
    invoke-virtual {p0, v0, v1}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const/4 v0, -0x1

    .line 132
    return v0

    .line 133
    :cond_3
    const/16 v0, 0x9

    .line 134
    .line 135
    return v0

    .line 136
    :cond_4
    const/16 v0, 0xd

    .line 137
    .line 138
    return v0

    .line 139
    :cond_5
    const/16 v0, 0xa

    .line 140
    .line 141
    return v0

    .line 142
    :cond_6
    const/16 v0, 0xc

    .line 143
    .line 144
    return v0

    .line 145
    :cond_7
    const/16 v0, 0x8

    .line 146
    .line 147
    return v0

    .line 148
    :cond_8
    int-to-char v0, v3

    .line 149
    return v0
.end method

.method public T6(ZI)Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 p1, 0x27

    .line 2
    .line 3
    if-eq p2, p1, :cond_5

    .line 4
    .line 5
    const/16 p1, 0x49

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p2, p1, :cond_4

    .line 9
    .line 10
    const/16 p1, 0x4e

    .line 11
    .line 12
    if-eq p2, p1, :cond_3

    .line 13
    .line 14
    const/16 p1, 0x5d

    .line 15
    .line 16
    if-eq p2, p1, :cond_1

    .line 17
    .line 18
    const/16 p1, 0x7d

    .line 19
    .line 20
    if-eq p2, p1, :cond_6

    .line 21
    .line 22
    const/16 p1, 0x2b

    .line 23
    .line 24
    if-eq p2, p1, :cond_0

    .line 25
    .line 26
    const/16 p1, 0x2c

    .line 27
    .line 28
    if-eq p2, p1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x2

    .line 32
    invoke-virtual {p0, p1, v0}, LC3/a;->p6(II)Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_1
    iget-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->k()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget p1, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 47
    .line 48
    sget v1, LC3/a;->tc:I

    .line 49
    .line 50
    and-int/2addr p1, v1

    .line 51
    if-eqz p1, :cond_6

    .line 52
    .line 53
    iget p1, p0, Lx3/b;->x2:I

    .line 54
    .line 55
    sub-int/2addr p1, v0

    .line 56
    iput p1, p0, Lx3/b;->x2:I

    .line 57
    .line 58
    sget-object p1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 59
    .line 60
    invoke-virtual {p0, p1}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_3
    const/4 p1, 0x0

    .line 66
    invoke-virtual {p0, p1, v0}, LC3/a;->p6(II)Lcom/fasterxml/jackson/core/p;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_4
    invoke-virtual {p0, v0, v0}, LC3/a;->p6(II)Lcom/fasterxml/jackson/core/p;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1

    .line 76
    :cond_5
    iget p1, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 77
    .line 78
    sget v0, LC3/a;->uc:I

    .line 79
    .line 80
    and-int/2addr p1, v0

    .line 81
    if-eqz p1, :cond_6

    .line 82
    .line 83
    invoke-virtual {p0}, LC3/a;->G6()Lcom/fasterxml/jackson/core/p;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_6
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v0, "expected a valid value "

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Lx3/b;->d5()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p0, p2, p1}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const/4 p1, 0x0

    .line 113
    return-object p1
.end method

.method public final U5(II)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    iput p1, p0, LC3/b;->hb:I

    .line 9
    .line 10
    iput p2, p0, LC3/b;->ib:I

    .line 11
    .line 12
    return v2

    .line 13
    :cond_0
    iget-object v3, p0, LC3/a;->pc:[B

    .line 14
    .line 15
    add-int/lit8 v4, v0, 0x1

    .line 16
    .line 17
    iput v4, p0, Lx3/b;->x2:I

    .line 18
    .line 19
    aget-byte v5, v3, v0

    .line 20
    .line 21
    if-ne p2, v2, :cond_9

    .line 22
    .line 23
    const/16 p2, 0x22

    .line 24
    .line 25
    if-eq v5, p2, :cond_8

    .line 26
    .line 27
    const/16 p2, 0x2f

    .line 28
    .line 29
    if-eq v5, p2, :cond_8

    .line 30
    .line 31
    const/16 p2, 0x5c

    .line 32
    .line 33
    if-eq v5, p2, :cond_8

    .line 34
    .line 35
    const/16 p2, 0x62

    .line 36
    .line 37
    if-eq v5, p2, :cond_7

    .line 38
    .line 39
    const/16 p2, 0x66

    .line 40
    .line 41
    if-eq v5, p2, :cond_6

    .line 42
    .line 43
    const/16 p2, 0x6e

    .line 44
    .line 45
    if-eq v5, p2, :cond_5

    .line 46
    .line 47
    const/16 p2, 0x72

    .line 48
    .line 49
    if-eq v5, p2, :cond_4

    .line 50
    .line 51
    const/16 p2, 0x74

    .line 52
    .line 53
    if-eq v5, p2, :cond_3

    .line 54
    .line 55
    const/16 p2, 0x75

    .line 56
    .line 57
    if-eq v5, p2, :cond_1

    .line 58
    .line 59
    int-to-char p1, v5

    .line 60
    invoke-virtual {p0, p1}, Lx3/b;->T4(C)C

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    return p1

    .line 65
    :cond_1
    const/4 p2, 0x0

    .line 66
    if-lt v4, v1, :cond_2

    .line 67
    .line 68
    iput p2, p0, LC3/b;->ib:I

    .line 69
    .line 70
    iput p2, p0, LC3/b;->hb:I

    .line 71
    .line 72
    return v2

    .line 73
    :cond_2
    add-int/lit8 v0, v0, 0x2

    .line 74
    .line 75
    iput v0, p0, Lx3/b;->x2:I

    .line 76
    .line 77
    aget-byte v5, v3, v4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    const/16 p1, 0x9

    .line 81
    .line 82
    return p1

    .line 83
    :cond_4
    const/16 p1, 0xd

    .line 84
    .line 85
    return p1

    .line 86
    :cond_5
    const/16 p1, 0xa

    .line 87
    .line 88
    return p1

    .line 89
    :cond_6
    const/16 p1, 0xc

    .line 90
    .line 91
    return p1

    .line 92
    :cond_7
    const/16 p1, 0x8

    .line 93
    .line 94
    return p1

    .line 95
    :cond_8
    return v5

    .line 96
    :cond_9
    :goto_0
    and-int/lit16 v0, v5, 0xff

    .line 97
    .line 98
    :goto_1
    invoke-static {v0}, LA3/a;->c(I)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-gez v1, :cond_a

    .line 103
    .line 104
    and-int/lit16 v0, v0, 0xff

    .line 105
    .line 106
    const-string v3, "expected a hex-digit for character escape sequence"

    .line 107
    .line 108
    invoke-virtual {p0, v0, v3}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :cond_a
    const/4 v0, 0x4

    .line 112
    shl-int/2addr p1, v0

    .line 113
    or-int/2addr p1, v1

    .line 114
    add-int/lit8 p2, p2, 0x1

    .line 115
    .line 116
    if-ne p2, v0, :cond_b

    .line 117
    .line 118
    return p1

    .line 119
    :cond_b
    iget v0, p0, Lx3/b;->x2:I

    .line 120
    .line 121
    iget v1, p0, Lx3/b;->y2:I

    .line 122
    .line 123
    if-lt v0, v1, :cond_c

    .line 124
    .line 125
    iput p2, p0, LC3/b;->ib:I

    .line 126
    .line 127
    iput p1, p0, LC3/b;->hb:I

    .line 128
    .line 129
    return v2

    .line 130
    :cond_c
    iget-object v1, p0, LC3/a;->pc:[B

    .line 131
    .line 132
    add-int/lit8 v3, v0, 0x1

    .line 133
    .line 134
    iput v3, p0, Lx3/b;->x2:I

    .line 135
    .line 136
    aget-byte v0, v1, v0

    .line 137
    .line 138
    and-int/lit16 v0, v0, 0xff

    .line 139
    .line 140
    goto :goto_1
.end method

.method public final U6(I)Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    const/16 v1, 0xc

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LC3/a;->E6(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-gtz p1, :cond_0

    .line 12
    .line 13
    iput v1, p0, LC3/b;->lb:I

    .line 14
    .line 15
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-virtual {p0}, LC3/b;->N5()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 22
    .line 23
    invoke-virtual {v0}, LB3/d;->x()Z

    .line 24
    .line 25
    .line 26
    const/16 v0, 0x22

    .line 27
    .line 28
    if-ne p1, v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, LC3/a;->R6()Lcom/fasterxml/jackson/core/p;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    const/16 v0, 0x23

    .line 36
    .line 37
    if-eq p1, v0, :cond_a

    .line 38
    .line 39
    const/16 v0, 0x2d

    .line 40
    .line 41
    if-eq p1, v0, :cond_9

    .line 42
    .line 43
    const/16 v0, 0x5b

    .line 44
    .line 45
    if-eq p1, v0, :cond_8

    .line 46
    .line 47
    const/16 v0, 0x5d

    .line 48
    .line 49
    if-eq p1, v0, :cond_7

    .line 50
    .line 51
    const/16 v0, 0x66

    .line 52
    .line 53
    if-eq p1, v0, :cond_6

    .line 54
    .line 55
    const/16 v0, 0x6e

    .line 56
    .line 57
    if-eq p1, v0, :cond_5

    .line 58
    .line 59
    const/16 v0, 0x74

    .line 60
    .line 61
    if-eq p1, v0, :cond_4

    .line 62
    .line 63
    const/16 v0, 0x7b

    .line 64
    .line 65
    if-eq p1, v0, :cond_3

    .line 66
    .line 67
    const/16 v0, 0x7d

    .line 68
    .line 69
    if-eq p1, v0, :cond_2

    .line 70
    .line 71
    packed-switch p1, :pswitch_data_0

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    invoke-virtual {p0, v0, p1}, LC3/a;->T6(ZI)Lcom/fasterxml/jackson/core/p;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :pswitch_0
    invoke-virtual {p0, p1}, LC3/a;->P6(I)Lcom/fasterxml/jackson/core/p;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1

    .line 85
    :pswitch_1
    invoke-virtual {p0}, LC3/a;->O6()Lcom/fasterxml/jackson/core/p;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    return-object p1

    .line 90
    :pswitch_2
    invoke-virtual {p0, v1}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_2
    invoke-virtual {p0}, LC3/b;->y5()Lcom/fasterxml/jackson/core/p;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    return-object p1

    .line 100
    :cond_3
    invoke-virtual {p0}, LC3/b;->M5()Lcom/fasterxml/jackson/core/p;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1

    .line 105
    :cond_4
    invoke-virtual {p0}, LC3/a;->S6()Lcom/fasterxml/jackson/core/p;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1

    .line 110
    :cond_5
    invoke-virtual {p0}, LC3/a;->N6()Lcom/fasterxml/jackson/core/p;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :cond_6
    invoke-virtual {p0}, LC3/a;->I6()Lcom/fasterxml/jackson/core/p;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    return-object p1

    .line 120
    :cond_7
    invoke-virtual {p0}, LC3/b;->x5()Lcom/fasterxml/jackson/core/p;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    return-object p1

    .line 125
    :cond_8
    invoke-virtual {p0}, LC3/b;->L5()Lcom/fasterxml/jackson/core/p;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    return-object p1

    .line 130
    :cond_9
    invoke-virtual {p0}, LC3/a;->M6()Lcom/fasterxml/jackson/core/p;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    return-object p1

    .line 135
    :cond_a
    invoke-virtual {p0, v1}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    return-object p1

    .line 140
    nop

    .line 141
    :pswitch_data_0
    .packed-switch 0x2f
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final V5(IIZ)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p2, v1, :cond_7

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-eq p2, v2, :cond_5

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq p2, v2, :cond_3

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    if-eq p2, v2, :cond_1

    .line 13
    .line 14
    const/16 p2, 0x20

    .line 15
    .line 16
    if-ge p1, p2, :cond_0

    .line 17
    .line 18
    const-string p2, "string value"

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0, p1}, LC3/b;->H5(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 28
    .line 29
    int-to-char p1, p1

    .line 30
    invoke-virtual {p2, p1}, LF3/n;->a(C)V

    .line 31
    .line 32
    .line 33
    return v1

    .line 34
    :cond_1
    and-int/lit8 p1, p1, 0x7

    .line 35
    .line 36
    if-eqz p3, :cond_2

    .line 37
    .line 38
    iget-object p2, p0, LC3/a;->pc:[B

    .line 39
    .line 40
    iget p3, p0, Lx3/b;->x2:I

    .line 41
    .line 42
    add-int/lit8 v0, p3, 0x1

    .line 43
    .line 44
    iput v0, p0, Lx3/b;->x2:I

    .line 45
    .line 46
    aget-byte p2, p2, p3

    .line 47
    .line 48
    invoke-virtual {p0, p1, v1, p2}, LC3/a;->X5(III)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :cond_2
    iput p1, p0, LC3/b;->fb:I

    .line 54
    .line 55
    iput v1, p0, LC3/b;->gb:I

    .line 56
    .line 57
    const/16 p1, 0x2c

    .line 58
    .line 59
    iput p1, p0, LC3/b;->lb:I

    .line 60
    .line 61
    return v0

    .line 62
    :cond_3
    and-int/lit8 p1, p1, 0xf

    .line 63
    .line 64
    if-eqz p3, :cond_4

    .line 65
    .line 66
    iget-object p2, p0, LC3/a;->pc:[B

    .line 67
    .line 68
    iget p3, p0, Lx3/b;->x2:I

    .line 69
    .line 70
    add-int/lit8 v0, p3, 0x1

    .line 71
    .line 72
    iput v0, p0, Lx3/b;->x2:I

    .line 73
    .line 74
    aget-byte p2, p2, p3

    .line 75
    .line 76
    invoke-virtual {p0, p1, v1, p2}, LC3/a;->W5(III)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    return p1

    .line 81
    :cond_4
    const/16 p2, 0x2b

    .line 82
    .line 83
    iput p2, p0, LC3/b;->lb:I

    .line 84
    .line 85
    iput p1, p0, LC3/b;->fb:I

    .line 86
    .line 87
    iput v1, p0, LC3/b;->gb:I

    .line 88
    .line 89
    return v0

    .line 90
    :cond_5
    if-eqz p3, :cond_6

    .line 91
    .line 92
    iget-object p2, p0, LC3/a;->pc:[B

    .line 93
    .line 94
    iget p3, p0, Lx3/b;->x2:I

    .line 95
    .line 96
    add-int/lit8 v0, p3, 0x1

    .line 97
    .line 98
    iput v0, p0, Lx3/b;->x2:I

    .line 99
    .line 100
    aget-byte p2, p2, p3

    .line 101
    .line 102
    invoke-virtual {p0, p1, p2}, LC3/a;->Y5(II)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 107
    .line 108
    int-to-char p1, p1

    .line 109
    invoke-virtual {p2, p1}, LF3/n;->a(C)V

    .line 110
    .line 111
    .line 112
    return v1

    .line 113
    :cond_6
    const/16 p2, 0x2a

    .line 114
    .line 115
    iput p2, p0, LC3/b;->lb:I

    .line 116
    .line 117
    iput p1, p0, LC3/b;->fb:I

    .line 118
    .line 119
    return v0

    .line 120
    :cond_7
    const/4 p1, -0x1

    .line 121
    invoke-virtual {p0, v0, p1}, LC3/a;->U5(II)I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-gez p1, :cond_8

    .line 126
    .line 127
    const/16 p1, 0x29

    .line 128
    .line 129
    iput p1, p0, LC3/b;->lb:I

    .line 130
    .line 131
    return v0

    .line 132
    :cond_8
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 133
    .line 134
    int-to-char p1, p1

    .line 135
    invoke-virtual {p2, p1}, LF3/n;->a(C)V

    .line 136
    .line 137
    .line 138
    return v1
.end method

.method public final V6(I)Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    const/16 v1, 0xf

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LC3/a;->E6(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-gtz p1, :cond_0

    .line 12
    .line 13
    iput v1, p0, LC3/b;->lb:I

    .line 14
    .line 15
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-virtual {p0}, LC3/b;->N5()V

    .line 19
    .line 20
    .line 21
    const/16 v0, 0x22

    .line 22
    .line 23
    if-ne p1, v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, LC3/a;->R6()Lcom/fasterxml/jackson/core/p;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_1
    const/16 v0, 0x23

    .line 31
    .line 32
    if-eq p1, v0, :cond_b

    .line 33
    .line 34
    const/16 v0, 0x2d

    .line 35
    .line 36
    if-eq p1, v0, :cond_a

    .line 37
    .line 38
    const/16 v0, 0x5b

    .line 39
    .line 40
    if-eq p1, v0, :cond_9

    .line 41
    .line 42
    const/16 v0, 0x5d

    .line 43
    .line 44
    if-eq p1, v0, :cond_7

    .line 45
    .line 46
    const/16 v0, 0x66

    .line 47
    .line 48
    if-eq p1, v0, :cond_6

    .line 49
    .line 50
    const/16 v0, 0x6e

    .line 51
    .line 52
    if-eq p1, v0, :cond_5

    .line 53
    .line 54
    const/16 v0, 0x74

    .line 55
    .line 56
    if-eq p1, v0, :cond_4

    .line 57
    .line 58
    const/16 v0, 0x7b

    .line 59
    .line 60
    if-eq p1, v0, :cond_3

    .line 61
    .line 62
    const/16 v0, 0x7d

    .line 63
    .line 64
    if-eq p1, v0, :cond_2

    .line 65
    .line 66
    packed-switch p1, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_0
    invoke-virtual {p0, p1}, LC3/a;->P6(I)Lcom/fasterxml/jackson/core/p;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1

    .line 75
    :pswitch_1
    invoke-virtual {p0}, LC3/a;->O6()Lcom/fasterxml/jackson/core/p;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :pswitch_2
    invoke-virtual {p0, v1}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1

    .line 85
    :cond_2
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 86
    .line 87
    sget v1, LC3/a;->rc:I

    .line 88
    .line 89
    and-int/2addr v0, v1

    .line 90
    if-eqz v0, :cond_8

    .line 91
    .line 92
    invoke-virtual {p0}, LC3/b;->y5()Lcom/fasterxml/jackson/core/p;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1

    .line 97
    :cond_3
    invoke-virtual {p0}, LC3/b;->M5()Lcom/fasterxml/jackson/core/p;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_4
    invoke-virtual {p0}, LC3/a;->S6()Lcom/fasterxml/jackson/core/p;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1

    .line 107
    :cond_5
    invoke-virtual {p0}, LC3/a;->N6()Lcom/fasterxml/jackson/core/p;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    return-object p1

    .line 112
    :cond_6
    invoke-virtual {p0}, LC3/a;->I6()Lcom/fasterxml/jackson/core/p;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :cond_7
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 118
    .line 119
    sget v1, LC3/a;->rc:I

    .line 120
    .line 121
    and-int/2addr v0, v1

    .line 122
    if-eqz v0, :cond_8

    .line 123
    .line 124
    invoke-virtual {p0}, LC3/b;->x5()Lcom/fasterxml/jackson/core/p;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1

    .line 129
    :cond_8
    :goto_0
    const/4 v0, 0x1

    .line 130
    invoke-virtual {p0, v0, p1}, LC3/a;->T6(ZI)Lcom/fasterxml/jackson/core/p;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    return-object p1

    .line 135
    :cond_9
    invoke-virtual {p0}, LC3/b;->L5()Lcom/fasterxml/jackson/core/p;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    return-object p1

    .line 140
    :cond_a
    invoke-virtual {p0}, LC3/a;->M6()Lcom/fasterxml/jackson/core/p;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    return-object p1

    .line 145
    :cond_b
    invoke-virtual {p0, v1}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    return-object p1

    .line 150
    nop

    .line 151
    :pswitch_data_0
    .packed-switch 0x2f
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic W1()Lw3/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC3/a;->Y6()Lw3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final W5(III)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p2, v1, :cond_2

    .line 5
    .line 6
    and-int/lit16 p2, p3, 0xc0

    .line 7
    .line 8
    if-eq p2, v0, :cond_0

    .line 9
    .line 10
    and-int/lit16 p2, p3, 0xff

    .line 11
    .line 12
    iget v2, p0, Lx3/b;->x2:I

    .line 13
    .line 14
    invoke-virtual {p0, p2, v2}, LC3/b;->K5(II)V

    .line 15
    .line 16
    .line 17
    :cond_0
    shl-int/lit8 p1, p1, 0x6

    .line 18
    .line 19
    and-int/lit8 p2, p3, 0x3f

    .line 20
    .line 21
    or-int/2addr p1, p2

    .line 22
    iget p2, p0, Lx3/b;->x2:I

    .line 23
    .line 24
    iget p3, p0, Lx3/b;->y2:I

    .line 25
    .line 26
    if-lt p2, p3, :cond_1

    .line 27
    .line 28
    const/16 p2, 0x2b

    .line 29
    .line 30
    iput p2, p0, LC3/b;->lb:I

    .line 31
    .line 32
    iput p1, p0, LC3/b;->fb:I

    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    iput p1, p0, LC3/b;->gb:I

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    return p1

    .line 39
    :cond_1
    iget-object p3, p0, LC3/a;->pc:[B

    .line 40
    .line 41
    add-int/lit8 v2, p2, 0x1

    .line 42
    .line 43
    iput v2, p0, Lx3/b;->x2:I

    .line 44
    .line 45
    aget-byte p3, p3, p2

    .line 46
    .line 47
    :cond_2
    and-int/lit16 p2, p3, 0xc0

    .line 48
    .line 49
    if-eq p2, v0, :cond_3

    .line 50
    .line 51
    and-int/lit16 p2, p3, 0xff

    .line 52
    .line 53
    iget v0, p0, Lx3/b;->x2:I

    .line 54
    .line 55
    invoke-virtual {p0, p2, v0}, LC3/b;->K5(II)V

    .line 56
    .line 57
    .line 58
    :cond_3
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 59
    .line 60
    shl-int/lit8 p1, p1, 0x6

    .line 61
    .line 62
    and-int/lit8 p3, p3, 0x3f

    .line 63
    .line 64
    or-int/2addr p1, p3

    .line 65
    int-to-char p1, p1

    .line 66
    invoke-virtual {p2, p1}, LF3/n;->a(C)V

    .line 67
    .line 68
    .line 69
    return v1
.end method

.method public final W6(I)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    if-gt p1, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LC3/a;->E6(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-gtz p1, :cond_0

    .line 12
    .line 13
    iput v0, p0, LC3/b;->lb:I

    .line 14
    .line 15
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    const/16 v2, 0x3a

    .line 19
    .line 20
    const/16 v3, 0x23

    .line 21
    .line 22
    if-eq p1, v2, :cond_3

    .line 23
    .line 24
    const/16 v2, 0x2f

    .line 25
    .line 26
    if-ne p1, v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, v0}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    if-ne p1, v3, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0, v0}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_2
    const-string v0, "was expecting a colon to separate field name and value"

    .line 41
    .line 42
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    iget p1, p0, Lx3/b;->x2:I

    .line 46
    .line 47
    iget v0, p0, Lx3/b;->y2:I

    .line 48
    .line 49
    const/16 v2, 0xc

    .line 50
    .line 51
    if-lt p1, v0, :cond_4

    .line 52
    .line 53
    iput v2, p0, LC3/b;->lb:I

    .line 54
    .line 55
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 56
    .line 57
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 58
    .line 59
    return-object p1

    .line 60
    :cond_4
    iget-object v0, p0, LC3/a;->pc:[B

    .line 61
    .line 62
    aget-byte v0, v0, p1

    .line 63
    .line 64
    add-int/lit8 p1, p1, 0x1

    .line 65
    .line 66
    iput p1, p0, Lx3/b;->x2:I

    .line 67
    .line 68
    if-gt v0, v1, :cond_5

    .line 69
    .line 70
    invoke-virtual {p0, v0}, LC3/a;->E6(I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-gtz v0, :cond_5

    .line 75
    .line 76
    iput v2, p0, LC3/b;->lb:I

    .line 77
    .line 78
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 79
    .line 80
    return-object p1

    .line 81
    :cond_5
    invoke-virtual {p0}, LC3/b;->N5()V

    .line 82
    .line 83
    .line 84
    const/16 p1, 0x22

    .line 85
    .line 86
    if-ne v0, p1, :cond_6

    .line 87
    .line 88
    invoke-virtual {p0}, LC3/a;->R6()Lcom/fasterxml/jackson/core/p;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :cond_6
    if-eq v0, v3, :cond_d

    .line 94
    .line 95
    const/16 p1, 0x2d

    .line 96
    .line 97
    if-eq v0, p1, :cond_c

    .line 98
    .line 99
    const/16 p1, 0x5b

    .line 100
    .line 101
    if-eq v0, p1, :cond_b

    .line 102
    .line 103
    const/16 p1, 0x66

    .line 104
    .line 105
    if-eq v0, p1, :cond_a

    .line 106
    .line 107
    const/16 p1, 0x6e

    .line 108
    .line 109
    if-eq v0, p1, :cond_9

    .line 110
    .line 111
    const/16 p1, 0x74

    .line 112
    .line 113
    if-eq v0, p1, :cond_8

    .line 114
    .line 115
    const/16 p1, 0x7b

    .line 116
    .line 117
    if-eq v0, p1, :cond_7

    .line 118
    .line 119
    packed-switch v0, :pswitch_data_0

    .line 120
    .line 121
    .line 122
    const/4 p1, 0x0

    .line 123
    invoke-virtual {p0, p1, v0}, LC3/a;->T6(ZI)Lcom/fasterxml/jackson/core/p;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    return-object p1

    .line 128
    :pswitch_0
    invoke-virtual {p0, v0}, LC3/a;->P6(I)Lcom/fasterxml/jackson/core/p;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    return-object p1

    .line 133
    :pswitch_1
    invoke-virtual {p0}, LC3/a;->O6()Lcom/fasterxml/jackson/core/p;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    return-object p1

    .line 138
    :pswitch_2
    invoke-virtual {p0, v2}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    return-object p1

    .line 143
    :cond_7
    invoke-virtual {p0}, LC3/b;->M5()Lcom/fasterxml/jackson/core/p;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    return-object p1

    .line 148
    :cond_8
    invoke-virtual {p0}, LC3/a;->S6()Lcom/fasterxml/jackson/core/p;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    return-object p1

    .line 153
    :cond_9
    invoke-virtual {p0}, LC3/a;->N6()Lcom/fasterxml/jackson/core/p;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    return-object p1

    .line 158
    :cond_a
    invoke-virtual {p0}, LC3/a;->I6()Lcom/fasterxml/jackson/core/p;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    return-object p1

    .line 163
    :cond_b
    invoke-virtual {p0}, LC3/b;->L5()Lcom/fasterxml/jackson/core/p;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    return-object p1

    .line 168
    :cond_c
    invoke-virtual {p0}, LC3/a;->M6()Lcom/fasterxml/jackson/core/p;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    return-object p1

    .line 173
    :cond_d
    invoke-virtual {p0, v2}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    return-object p1

    .line 178
    nop

    .line 179
    :pswitch_data_0
    .packed-switch 0x2f
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final X5(III)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x2c

    .line 3
    .line 4
    const/4 v2, 0x2

    .line 5
    const/16 v3, 0x80

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    if-ne p2, v4, :cond_2

    .line 9
    .line 10
    and-int/lit16 p2, p3, 0xc0

    .line 11
    .line 12
    if-eq p2, v3, :cond_0

    .line 13
    .line 14
    and-int/lit16 p2, p3, 0xff

    .line 15
    .line 16
    iget v5, p0, Lx3/b;->x2:I

    .line 17
    .line 18
    invoke-virtual {p0, p2, v5}, LC3/b;->K5(II)V

    .line 19
    .line 20
    .line 21
    :cond_0
    shl-int/lit8 p1, p1, 0x6

    .line 22
    .line 23
    and-int/lit8 p2, p3, 0x3f

    .line 24
    .line 25
    or-int/2addr p1, p2

    .line 26
    iget p2, p0, Lx3/b;->x2:I

    .line 27
    .line 28
    iget p3, p0, Lx3/b;->y2:I

    .line 29
    .line 30
    if-lt p2, p3, :cond_1

    .line 31
    .line 32
    iput v1, p0, LC3/b;->lb:I

    .line 33
    .line 34
    iput p1, p0, LC3/b;->fb:I

    .line 35
    .line 36
    iput v2, p0, LC3/b;->gb:I

    .line 37
    .line 38
    return v0

    .line 39
    :cond_1
    iget-object p3, p0, LC3/a;->pc:[B

    .line 40
    .line 41
    add-int/lit8 v5, p2, 0x1

    .line 42
    .line 43
    iput v5, p0, Lx3/b;->x2:I

    .line 44
    .line 45
    aget-byte p3, p3, p2

    .line 46
    .line 47
    const/4 p2, 0x2

    .line 48
    :cond_2
    if-ne p2, v2, :cond_5

    .line 49
    .line 50
    and-int/lit16 p2, p3, 0xc0

    .line 51
    .line 52
    if-eq p2, v3, :cond_3

    .line 53
    .line 54
    and-int/lit16 p2, p3, 0xff

    .line 55
    .line 56
    iget v2, p0, Lx3/b;->x2:I

    .line 57
    .line 58
    invoke-virtual {p0, p2, v2}, LC3/b;->K5(II)V

    .line 59
    .line 60
    .line 61
    :cond_3
    shl-int/lit8 p1, p1, 0x6

    .line 62
    .line 63
    and-int/lit8 p2, p3, 0x3f

    .line 64
    .line 65
    or-int/2addr p1, p2

    .line 66
    iget p2, p0, Lx3/b;->x2:I

    .line 67
    .line 68
    iget p3, p0, Lx3/b;->y2:I

    .line 69
    .line 70
    if-lt p2, p3, :cond_4

    .line 71
    .line 72
    iput v1, p0, LC3/b;->lb:I

    .line 73
    .line 74
    iput p1, p0, LC3/b;->fb:I

    .line 75
    .line 76
    const/4 p1, 0x3

    .line 77
    iput p1, p0, LC3/b;->gb:I

    .line 78
    .line 79
    return v0

    .line 80
    :cond_4
    iget-object p3, p0, LC3/a;->pc:[B

    .line 81
    .line 82
    add-int/lit8 v0, p2, 0x1

    .line 83
    .line 84
    iput v0, p0, Lx3/b;->x2:I

    .line 85
    .line 86
    aget-byte p3, p3, p2

    .line 87
    .line 88
    :cond_5
    and-int/lit16 p2, p3, 0xc0

    .line 89
    .line 90
    if-eq p2, v3, :cond_6

    .line 91
    .line 92
    and-int/lit16 p2, p3, 0xff

    .line 93
    .line 94
    iget v0, p0, Lx3/b;->x2:I

    .line 95
    .line 96
    invoke-virtual {p0, p2, v0}, LC3/b;->K5(II)V

    .line 97
    .line 98
    .line 99
    :cond_6
    shl-int/lit8 p1, p1, 0x6

    .line 100
    .line 101
    and-int/lit8 p2, p3, 0x3f

    .line 102
    .line 103
    or-int/2addr p1, p2

    .line 104
    const/high16 p2, 0x10000

    .line 105
    .line 106
    sub-int/2addr p1, p2

    .line 107
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 108
    .line 109
    shr-int/lit8 p3, p1, 0xa

    .line 110
    .line 111
    const v0, 0xd800

    .line 112
    .line 113
    .line 114
    or-int/2addr p3, v0

    .line 115
    int-to-char p3, p3

    .line 116
    invoke-virtual {p2, p3}, LF3/n;->a(C)V

    .line 117
    .line 118
    .line 119
    and-int/lit16 p1, p1, 0x3ff

    .line 120
    .line 121
    const p2, 0xdc00

    .line 122
    .line 123
    .line 124
    or-int/2addr p1, p2

    .line 125
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 126
    .line 127
    int-to-char p1, p1

    .line 128
    invoke-virtual {p2, p1}, LF3/n;->a(C)V

    .line 129
    .line 130
    .line 131
    return v4
.end method

.method public final X6(I)Lcom/fasterxml/jackson/core/p;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    if-gt p1, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LC3/a;->E6(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-gtz p1, :cond_0

    .line 12
    .line 13
    iput v0, p0, LC3/b;->lb:I

    .line 14
    .line 15
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    const/16 v2, 0x2c

    .line 19
    .line 20
    const/16 v3, 0x23

    .line 21
    .line 22
    const/16 v4, 0x7d

    .line 23
    .line 24
    const/16 v5, 0x5d

    .line 25
    .line 26
    if-eq p1, v2, :cond_5

    .line 27
    .line 28
    if-ne p1, v5, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, LC3/b;->x5()Lcom/fasterxml/jackson/core/p;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    if-ne p1, v4, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, LC3/b;->y5()Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_2
    const/16 v2, 0x2f

    .line 43
    .line 44
    if-ne p1, v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0, v0}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_3
    if-ne p1, v3, :cond_4

    .line 52
    .line 53
    invoke-virtual {p0, v0}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v2, "was expecting comma to separate "

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, Lx3/b;->b4:LB3/d;

    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/fasterxml/jackson/core/o;->q()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, " entries"

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_5
    iget-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 90
    .line 91
    invoke-virtual {p1}, LB3/d;->x()Z

    .line 92
    .line 93
    .line 94
    iget p1, p0, Lx3/b;->x2:I

    .line 95
    .line 96
    iget v0, p0, Lx3/b;->y2:I

    .line 97
    .line 98
    const/16 v2, 0xf

    .line 99
    .line 100
    if-lt p1, v0, :cond_6

    .line 101
    .line 102
    iput v2, p0, LC3/b;->lb:I

    .line 103
    .line 104
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 105
    .line 106
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 107
    .line 108
    return-object p1

    .line 109
    :cond_6
    iget-object v0, p0, LC3/a;->pc:[B

    .line 110
    .line 111
    aget-byte v0, v0, p1

    .line 112
    .line 113
    const/4 v6, 0x1

    .line 114
    add-int/2addr p1, v6

    .line 115
    iput p1, p0, Lx3/b;->x2:I

    .line 116
    .line 117
    if-gt v0, v1, :cond_7

    .line 118
    .line 119
    invoke-virtual {p0, v0}, LC3/a;->E6(I)I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-gtz v0, :cond_7

    .line 124
    .line 125
    iput v2, p0, LC3/b;->lb:I

    .line 126
    .line 127
    iget-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 128
    .line 129
    return-object p1

    .line 130
    :cond_7
    invoke-virtual {p0}, LC3/b;->N5()V

    .line 131
    .line 132
    .line 133
    const/16 p1, 0x22

    .line 134
    .line 135
    if-ne v0, p1, :cond_8

    .line 136
    .line 137
    invoke-virtual {p0}, LC3/a;->R6()Lcom/fasterxml/jackson/core/p;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    return-object p1

    .line 142
    :cond_8
    if-eq v0, v3, :cond_12

    .line 143
    .line 144
    const/16 p1, 0x2d

    .line 145
    .line 146
    if-eq v0, p1, :cond_11

    .line 147
    .line 148
    const/16 p1, 0x5b

    .line 149
    .line 150
    if-eq v0, p1, :cond_10

    .line 151
    .line 152
    if-eq v0, v5, :cond_e

    .line 153
    .line 154
    const/16 p1, 0x66

    .line 155
    .line 156
    if-eq v0, p1, :cond_d

    .line 157
    .line 158
    const/16 p1, 0x6e

    .line 159
    .line 160
    if-eq v0, p1, :cond_c

    .line 161
    .line 162
    const/16 p1, 0x74

    .line 163
    .line 164
    if-eq v0, p1, :cond_b

    .line 165
    .line 166
    const/16 p1, 0x7b

    .line 167
    .line 168
    if-eq v0, p1, :cond_a

    .line 169
    .line 170
    if-eq v0, v4, :cond_9

    .line 171
    .line 172
    packed-switch v0, :pswitch_data_0

    .line 173
    .line 174
    .line 175
    goto :goto_0

    .line 176
    :pswitch_0
    invoke-virtual {p0, v0}, LC3/a;->P6(I)Lcom/fasterxml/jackson/core/p;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    return-object p1

    .line 181
    :pswitch_1
    invoke-virtual {p0}, LC3/a;->O6()Lcom/fasterxml/jackson/core/p;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    return-object p1

    .line 186
    :pswitch_2
    invoke-virtual {p0, v2}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    return-object p1

    .line 191
    :cond_9
    iget p1, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 192
    .line 193
    sget v1, LC3/a;->rc:I

    .line 194
    .line 195
    and-int/2addr p1, v1

    .line 196
    if-eqz p1, :cond_f

    .line 197
    .line 198
    invoke-virtual {p0}, LC3/b;->y5()Lcom/fasterxml/jackson/core/p;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    return-object p1

    .line 203
    :cond_a
    invoke-virtual {p0}, LC3/b;->M5()Lcom/fasterxml/jackson/core/p;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    return-object p1

    .line 208
    :cond_b
    invoke-virtual {p0}, LC3/a;->S6()Lcom/fasterxml/jackson/core/p;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    return-object p1

    .line 213
    :cond_c
    invoke-virtual {p0}, LC3/a;->N6()Lcom/fasterxml/jackson/core/p;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    return-object p1

    .line 218
    :cond_d
    invoke-virtual {p0}, LC3/a;->I6()Lcom/fasterxml/jackson/core/p;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    return-object p1

    .line 223
    :cond_e
    iget p1, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 224
    .line 225
    sget v1, LC3/a;->rc:I

    .line 226
    .line 227
    and-int/2addr p1, v1

    .line 228
    if-eqz p1, :cond_f

    .line 229
    .line 230
    invoke-virtual {p0}, LC3/b;->x5()Lcom/fasterxml/jackson/core/p;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    return-object p1

    .line 235
    :cond_f
    :goto_0
    invoke-virtual {p0, v6, v0}, LC3/a;->T6(ZI)Lcom/fasterxml/jackson/core/p;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    return-object p1

    .line 240
    :cond_10
    invoke-virtual {p0}, LC3/b;->L5()Lcom/fasterxml/jackson/core/p;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    return-object p1

    .line 245
    :cond_11
    invoke-virtual {p0}, LC3/a;->M6()Lcom/fasterxml/jackson/core/p;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    return-object p1

    .line 250
    :cond_12
    invoke-virtual {p0, v2}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    return-object p1

    .line 255
    :pswitch_data_0
    .packed-switch 0x2f
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final Y5(II)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    and-int/lit16 v0, p2, 0xc0

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    and-int/lit16 v0, p2, 0xff

    .line 8
    .line 9
    iget v1, p0, Lx3/b;->x2:I

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, LC3/b;->K5(II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    and-int/lit8 p1, p1, 0x1f

    .line 15
    .line 16
    shl-int/lit8 p1, p1, 0x6

    .line 17
    .line 18
    and-int/lit8 p2, p2, 0x3f

    .line 19
    .line 20
    or-int/2addr p1, p2

    .line 21
    return p1
.end method

.method public Y6()Lw3/a;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final Z5(III)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    and-int/lit8 p1, p1, 0xf

    .line 2
    .line 3
    and-int/lit16 v0, p2, 0xc0

    .line 4
    .line 5
    const/16 v1, 0x80

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    and-int/lit16 v0, p2, 0xff

    .line 10
    .line 11
    iget v2, p0, Lx3/b;->x2:I

    .line 12
    .line 13
    invoke-virtual {p0, v0, v2}, LC3/b;->K5(II)V

    .line 14
    .line 15
    .line 16
    :cond_0
    shl-int/lit8 p1, p1, 0x6

    .line 17
    .line 18
    and-int/lit8 p2, p2, 0x3f

    .line 19
    .line 20
    or-int/2addr p1, p2

    .line 21
    and-int/lit16 p2, p3, 0xc0

    .line 22
    .line 23
    if-eq p2, v1, :cond_1

    .line 24
    .line 25
    and-int/lit16 p2, p3, 0xff

    .line 26
    .line 27
    iget v0, p0, Lx3/b;->x2:I

    .line 28
    .line 29
    invoke-virtual {p0, p2, v0}, LC3/b;->K5(II)V

    .line 30
    .line 31
    .line 32
    :cond_1
    shl-int/lit8 p1, p1, 0x6

    .line 33
    .line 34
    and-int/lit8 p2, p3, 0x3f

    .line 35
    .line 36
    or-int/2addr p1, p2

    .line 37
    return p1
.end method

.method public final a6(IIII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    and-int/lit16 v0, p2, 0xc0

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    and-int/lit16 v0, p2, 0xff

    .line 8
    .line 9
    iget v2, p0, Lx3/b;->x2:I

    .line 10
    .line 11
    invoke-virtual {p0, v0, v2}, LC3/b;->K5(II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    and-int/lit8 p1, p1, 0x7

    .line 15
    .line 16
    shl-int/lit8 p1, p1, 0x6

    .line 17
    .line 18
    and-int/lit8 p2, p2, 0x3f

    .line 19
    .line 20
    or-int/2addr p1, p2

    .line 21
    and-int/lit16 p2, p3, 0xc0

    .line 22
    .line 23
    if-eq p2, v1, :cond_1

    .line 24
    .line 25
    and-int/lit16 p2, p3, 0xff

    .line 26
    .line 27
    iget v0, p0, Lx3/b;->x2:I

    .line 28
    .line 29
    invoke-virtual {p0, p2, v0}, LC3/b;->K5(II)V

    .line 30
    .line 31
    .line 32
    :cond_1
    shl-int/lit8 p1, p1, 0x6

    .line 33
    .line 34
    and-int/lit8 p2, p3, 0x3f

    .line 35
    .line 36
    or-int/2addr p1, p2

    .line 37
    and-int/lit16 p2, p4, 0xc0

    .line 38
    .line 39
    if-eq p2, v1, :cond_2

    .line 40
    .line 41
    and-int/lit16 p2, p4, 0xff

    .line 42
    .line 43
    iget p3, p0, Lx3/b;->x2:I

    .line 44
    .line 45
    invoke-virtual {p0, p2, p3}, LC3/b;->K5(II)V

    .line 46
    .line 47
    .line 48
    :cond_2
    shl-int/lit8 p1, p1, 0x6

    .line 49
    .line 50
    and-int/lit8 p2, p4, 0x3f

    .line 51
    .line 52
    or-int/2addr p1, p2

    .line 53
    const/high16 p2, 0x10000

    .line 54
    .line 55
    sub-int/2addr p1, p2

    .line 56
    return p1
.end method

.method public final b6()Ljava/lang/String;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/a;->pc:[B

    .line 2
    .line 3
    sget-object v1, LC3/a;->zc:[I

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    add-int/lit8 v3, v2, 0x1

    .line 8
    .line 9
    aget-byte v4, v0, v2

    .line 10
    .line 11
    and-int/lit16 v4, v4, 0xff

    .line 12
    .line 13
    aget v5, v1, v4

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    const/16 v7, 0x22

    .line 17
    .line 18
    if-nez v5, :cond_8

    .line 19
    .line 20
    add-int/lit8 v5, v2, 0x2

    .line 21
    .line 22
    aget-byte v3, v0, v3

    .line 23
    .line 24
    and-int/lit16 v3, v3, 0xff

    .line 25
    .line 26
    aget v8, v1, v3

    .line 27
    .line 28
    if-nez v8, :cond_6

    .line 29
    .line 30
    shl-int/lit8 v4, v4, 0x8

    .line 31
    .line 32
    or-int/2addr v3, v4

    .line 33
    add-int/lit8 v4, v2, 0x3

    .line 34
    .line 35
    aget-byte v5, v0, v5

    .line 36
    .line 37
    and-int/lit16 v5, v5, 0xff

    .line 38
    .line 39
    aget v8, v1, v5

    .line 40
    .line 41
    if-nez v8, :cond_4

    .line 42
    .line 43
    shl-int/lit8 v3, v3, 0x8

    .line 44
    .line 45
    or-int/2addr v3, v5

    .line 46
    add-int/lit8 v5, v2, 0x4

    .line 47
    .line 48
    aget-byte v4, v0, v4

    .line 49
    .line 50
    and-int/lit16 v4, v4, 0xff

    .line 51
    .line 52
    aget v8, v1, v4

    .line 53
    .line 54
    if-nez v8, :cond_2

    .line 55
    .line 56
    shl-int/lit8 v3, v3, 0x8

    .line 57
    .line 58
    or-int/2addr v3, v4

    .line 59
    add-int/lit8 v2, v2, 0x5

    .line 60
    .line 61
    aget-byte v0, v0, v5

    .line 62
    .line 63
    and-int/lit16 v0, v0, 0xff

    .line 64
    .line 65
    aget v1, v1, v0

    .line 66
    .line 67
    if-nez v1, :cond_0

    .line 68
    .line 69
    iput v3, p0, LC3/b;->eb:I

    .line 70
    .line 71
    invoke-virtual {p0, v2, v0}, LC3/a;->B6(II)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    return-object v0

    .line 76
    :cond_0
    if-ne v0, v7, :cond_1

    .line 77
    .line 78
    iput v2, p0, Lx3/b;->x2:I

    .line 79
    .line 80
    const/4 v0, 0x4

    .line 81
    invoke-virtual {p0, v3, v0}, LC3/b;->B5(II)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    return-object v0

    .line 86
    :cond_1
    return-object v6

    .line 87
    :cond_2
    if-ne v4, v7, :cond_3

    .line 88
    .line 89
    iput v5, p0, Lx3/b;->x2:I

    .line 90
    .line 91
    const/4 v0, 0x3

    .line 92
    invoke-virtual {p0, v3, v0}, LC3/b;->B5(II)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :cond_3
    return-object v6

    .line 98
    :cond_4
    if-ne v5, v7, :cond_5

    .line 99
    .line 100
    iput v4, p0, Lx3/b;->x2:I

    .line 101
    .line 102
    const/4 v0, 0x2

    .line 103
    invoke-virtual {p0, v3, v0}, LC3/b;->B5(II)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    :cond_5
    return-object v6

    .line 109
    :cond_6
    if-ne v3, v7, :cond_7

    .line 110
    .line 111
    iput v5, p0, Lx3/b;->x2:I

    .line 112
    .line 113
    const/4 v0, 0x1

    .line 114
    invoke-virtual {p0, v4, v0}, LC3/b;->B5(II)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    return-object v0

    .line 119
    :cond_7
    return-object v6

    .line 120
    :cond_8
    if-ne v4, v7, :cond_9

    .line 121
    .line 122
    iput v3, p0, Lx3/b;->x2:I

    .line 123
    .line 124
    const-string v0, ""

    .line 125
    .line 126
    return-object v0

    .line 127
    :cond_9
    return-object v6
.end method

.method public c([BII)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    sub-int/2addr v1, v0

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Still have %d undecoded bytes, should not call \'feedInput\'"

    .line 13
    .line 14
    invoke-virtual {p0, v1, v0}, Lx3/c;->o4(Ljava/lang/String;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    if-ge p3, p2, :cond_1

    .line 18
    .line 19
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Input end (%d) may not be before start (%d)"

    .line 28
    .line 29
    invoke-virtual {p0, v2, v0, v1}, Lx3/c;->p4(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-boolean v0, p0, LC3/b;->nb:Z

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const-string v0, "Already closed, can not feed more input"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-wide v0, p0, Lx3/b;->C2:J

    .line 42
    .line 43
    iget v2, p0, LC3/a;->qc:I

    .line 44
    .line 45
    int-to-long v2, v2

    .line 46
    add-long/2addr v0, v2

    .line 47
    iput-wide v0, p0, Lx3/b;->C2:J

    .line 48
    .line 49
    iget v0, p0, Lx3/b;->y2:I

    .line 50
    .line 51
    iget v1, p0, Lx3/b;->V2:I

    .line 52
    .line 53
    sub-int/2addr v0, v1

    .line 54
    sub-int v0, p2, v0

    .line 55
    .line 56
    iput v0, p0, Lx3/b;->V2:I

    .line 57
    .line 58
    iput p2, p0, LC3/b;->pb:I

    .line 59
    .line 60
    iput-object p1, p0, LC3/a;->pc:[B

    .line 61
    .line 62
    iput p2, p0, Lx3/b;->x2:I

    .line 63
    .line 64
    iput p3, p0, Lx3/b;->y2:I

    .line 65
    .line 66
    sub-int/2addr p3, p2

    .line 67
    iput p3, p0, LC3/a;->qc:I

    .line 68
    .line 69
    return-void
.end method

.method public final c6(III)Lcom/fasterxml/jackson/core/p;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/b;->cb:[I

    .line 2
    .line 3
    sget-object v1, LC3/a;->zc:[I

    .line 4
    .line 5
    :goto_0
    iget v2, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    iget v3, p0, Lx3/b;->y2:I

    .line 8
    .line 9
    const/16 v4, 0x9

    .line 10
    .line 11
    if-lt v2, v3, :cond_0

    .line 12
    .line 13
    iput p1, p0, LC3/b;->db:I

    .line 14
    .line 15
    iput p2, p0, LC3/b;->fb:I

    .line 16
    .line 17
    iput p3, p0, LC3/b;->gb:I

    .line 18
    .line 19
    iput v4, p0, LC3/b;->lb:I

    .line 20
    .line 21
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    iget-object v3, p0, LC3/a;->pc:[B

    .line 27
    .line 28
    add-int/lit8 v5, v2, 0x1

    .line 29
    .line 30
    iput v5, p0, Lx3/b;->x2:I

    .line 31
    .line 32
    aget-byte v2, v3, v2

    .line 33
    .line 34
    and-int/lit16 v2, v2, 0xff

    .line 35
    .line 36
    const/16 v3, 0x27

    .line 37
    .line 38
    if-ne v2, v3, :cond_5

    .line 39
    .line 40
    if-lez p3, :cond_2

    .line 41
    .line 42
    array-length v1, v0

    .line 43
    if-lt p1, v1, :cond_1

    .line 44
    .line 45
    array-length v1, v0

    .line 46
    invoke-static {v0, v1}, Lx3/b;->n5([II)[I

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, LC3/b;->cb:[I

    .line 51
    .line 52
    :cond_1
    add-int/lit8 v1, p1, 0x1

    .line 53
    .line 54
    invoke-static {p2, p3}, LC3/b;->G5(II)I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    aput p2, v0, p1

    .line 59
    .line 60
    move p1, v1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    if-nez p1, :cond_3

    .line 63
    .line 64
    const-string p1, ""

    .line 65
    .line 66
    invoke-virtual {p0, p1}, LC3/b;->A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_3
    :goto_1
    iget-object p2, p0, LC3/b;->bb:LD3/a;

    .line 72
    .line 73
    invoke-virtual {p2, v0, p1}, LD3/a;->K([II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    if-nez p2, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0, v0, p1, p3}, LC3/b;->w5([III)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    :cond_4
    invoke-virtual {p0, p2}, LC3/b;->A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_5
    const/16 v3, 0x22

    .line 89
    .line 90
    const/4 v5, 0x4

    .line 91
    const/4 v6, 0x1

    .line 92
    if-eq v2, v3, :cond_d

    .line 93
    .line 94
    aget v3, v1, v2

    .line 95
    .line 96
    if-eqz v3, :cond_d

    .line 97
    .line 98
    const/16 v3, 0x5c

    .line 99
    .line 100
    const/16 v7, 0x8

    .line 101
    .line 102
    if-eq v2, v3, :cond_6

    .line 103
    .line 104
    const-string v3, "name"

    .line 105
    .line 106
    invoke-virtual {p0, v2, v3}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_6
    invoke-virtual {p0}, LC3/a;->S5()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-gez v2, :cond_7

    .line 115
    .line 116
    iput v7, p0, LC3/b;->lb:I

    .line 117
    .line 118
    iput v4, p0, LC3/b;->mb:I

    .line 119
    .line 120
    iput p1, p0, LC3/b;->db:I

    .line 121
    .line 122
    iput p2, p0, LC3/b;->fb:I

    .line 123
    .line 124
    iput p3, p0, LC3/b;->gb:I

    .line 125
    .line 126
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 127
    .line 128
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 129
    .line 130
    return-object p1

    .line 131
    :cond_7
    :goto_2
    const/16 v3, 0x7f

    .line 132
    .line 133
    if-le v2, v3, :cond_d

    .line 134
    .line 135
    const/4 v3, 0x0

    .line 136
    if-lt p3, v5, :cond_9

    .line 137
    .line 138
    array-length p3, v0

    .line 139
    if-lt p1, p3, :cond_8

    .line 140
    .line 141
    array-length p3, v0

    .line 142
    invoke-static {v0, p3}, Lx3/b;->n5([II)[I

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iput-object v0, p0, LC3/b;->cb:[I

    .line 147
    .line 148
    :cond_8
    add-int/lit8 p3, p1, 0x1

    .line 149
    .line 150
    aput p2, v0, p1

    .line 151
    .line 152
    move p1, p3

    .line 153
    const/4 p2, 0x0

    .line 154
    const/4 p3, 0x0

    .line 155
    :cond_9
    const/16 v4, 0x800

    .line 156
    .line 157
    if-ge v2, v4, :cond_a

    .line 158
    .line 159
    shl-int/lit8 p2, p2, 0x8

    .line 160
    .line 161
    shr-int/lit8 v3, v2, 0x6

    .line 162
    .line 163
    or-int/lit16 v3, v3, 0xc0

    .line 164
    .line 165
    or-int/2addr p2, v3

    .line 166
    add-int/lit8 p3, p3, 0x1

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_a
    shl-int/lit8 p2, p2, 0x8

    .line 170
    .line 171
    shr-int/lit8 v4, v2, 0xc

    .line 172
    .line 173
    or-int/lit16 v4, v4, 0xe0

    .line 174
    .line 175
    or-int/2addr p2, v4

    .line 176
    add-int/lit8 p3, p3, 0x1

    .line 177
    .line 178
    if-lt p3, v5, :cond_c

    .line 179
    .line 180
    array-length p3, v0

    .line 181
    if-lt p1, p3, :cond_b

    .line 182
    .line 183
    array-length p3, v0

    .line 184
    invoke-static {v0, p3}, Lx3/b;->n5([II)[I

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    iput-object v0, p0, LC3/b;->cb:[I

    .line 189
    .line 190
    :cond_b
    add-int/lit8 p3, p1, 0x1

    .line 191
    .line 192
    aput p2, v0, p1

    .line 193
    .line 194
    move p1, p3

    .line 195
    const/4 p3, 0x0

    .line 196
    goto :goto_3

    .line 197
    :cond_c
    move v3, p2

    .line 198
    :goto_3
    shl-int/lit8 p2, v3, 0x8

    .line 199
    .line 200
    shr-int/lit8 v3, v2, 0x6

    .line 201
    .line 202
    and-int/lit8 v3, v3, 0x3f

    .line 203
    .line 204
    or-int/lit16 v3, v3, 0x80

    .line 205
    .line 206
    or-int/2addr p2, v3

    .line 207
    add-int/2addr p3, v6

    .line 208
    :goto_4
    and-int/lit8 v2, v2, 0x3f

    .line 209
    .line 210
    or-int/lit16 v2, v2, 0x80

    .line 211
    .line 212
    :cond_d
    if-ge p3, v5, :cond_e

    .line 213
    .line 214
    add-int/lit8 p3, p3, 0x1

    .line 215
    .line 216
    shl-int/lit8 p2, p2, 0x8

    .line 217
    .line 218
    or-int/2addr p2, v2

    .line 219
    goto/16 :goto_0

    .line 220
    .line 221
    :cond_e
    array-length p3, v0

    .line 222
    if-lt p1, p3, :cond_f

    .line 223
    .line 224
    array-length p3, v0

    .line 225
    invoke-static {v0, p3}, Lx3/b;->n5([II)[I

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    iput-object v0, p0, LC3/b;->cb:[I

    .line 230
    .line 231
    :cond_f
    add-int/lit8 p3, p1, 0x1

    .line 232
    .line 233
    aput p2, v0, p1

    .line 234
    .line 235
    move p1, p3

    .line 236
    move p2, v2

    .line 237
    const/4 p3, 0x1

    .line 238
    goto/16 :goto_0
.end method

.method public final d6()Lcom/fasterxml/jackson/core/p;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LC3/a;->yc:[I

    .line 2
    .line 3
    iget-object v1, p0, LC3/a;->pc:[B

    .line 4
    .line 5
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 6
    .line 7
    invoke-virtual {v2}, LF3/n;->u()[C

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lx3/b;->I4:LF3/n;

    .line 12
    .line 13
    invoke-virtual {v3}, LF3/n;->w()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget v4, p0, Lx3/b;->x2:I

    .line 18
    .line 19
    iget v5, p0, Lx3/b;->y2:I

    .line 20
    .line 21
    add-int/lit8 v5, v5, -0x5

    .line 22
    .line 23
    :cond_0
    :goto_0
    iget v6, p0, Lx3/b;->y2:I

    .line 24
    .line 25
    const/16 v7, 0x2d

    .line 26
    .line 27
    if-lt v4, v6, :cond_1

    .line 28
    .line 29
    iput v4, p0, Lx3/b;->x2:I

    .line 30
    .line 31
    iput v7, p0, LC3/b;->lb:I

    .line 32
    .line 33
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 34
    .line 35
    invoke-virtual {v0, v3}, LF3/n;->J(I)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_1
    array-length v6, v2

    .line 44
    const/4 v8, 0x0

    .line 45
    if-lt v3, v6, :cond_2

    .line 46
    .line 47
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 48
    .line 49
    invoke-virtual {v2}, LF3/n;->s()[C

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const/4 v3, 0x0

    .line 54
    :cond_2
    iget v6, p0, Lx3/b;->y2:I

    .line 55
    .line 56
    array-length v9, v2

    .line 57
    sub-int/2addr v9, v3

    .line 58
    add-int/2addr v9, v4

    .line 59
    invoke-static {v6, v9}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    :goto_1
    if-ge v4, v6, :cond_0

    .line 64
    .line 65
    add-int/lit8 v9, v4, 0x1

    .line 66
    .line 67
    aget-byte v10, v1, v4

    .line 68
    .line 69
    and-int/lit16 v10, v10, 0xff

    .line 70
    .line 71
    aget v11, v0, v10

    .line 72
    .line 73
    if-eqz v11, :cond_d

    .line 74
    .line 75
    const/16 v12, 0x22

    .line 76
    .line 77
    if-eq v10, v12, :cond_d

    .line 78
    .line 79
    const/4 v6, 0x1

    .line 80
    if-lt v9, v5, :cond_5

    .line 81
    .line 82
    iput v9, p0, Lx3/b;->x2:I

    .line 83
    .line 84
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 85
    .line 86
    invoke-virtual {v2, v3}, LF3/n;->J(I)V

    .line 87
    .line 88
    .line 89
    aget v2, v0, v10

    .line 90
    .line 91
    iget v3, p0, Lx3/b;->y2:I

    .line 92
    .line 93
    if-ge v9, v3, :cond_3

    .line 94
    .line 95
    const/4 v8, 0x1

    .line 96
    :cond_3
    invoke-virtual {p0, v10, v2, v8}, LC3/a;->V5(IIZ)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_4

    .line 101
    .line 102
    iput v7, p0, LC3/b;->mb:I

    .line 103
    .line 104
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 105
    .line 106
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_4
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 110
    .line 111
    invoke-virtual {v2}, LF3/n;->u()[C

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iget-object v3, p0, Lx3/b;->I4:LF3/n;

    .line 116
    .line 117
    invoke-virtual {v3}, LF3/n;->w()I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    iget v4, p0, Lx3/b;->x2:I

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_5
    if-eq v11, v6, :cond_b

    .line 125
    .line 126
    const/4 v6, 0x2

    .line 127
    if-eq v11, v6, :cond_a

    .line 128
    .line 129
    const/4 v6, 0x3

    .line 130
    if-eq v11, v6, :cond_9

    .line 131
    .line 132
    const/4 v6, 0x4

    .line 133
    if-eq v11, v6, :cond_7

    .line 134
    .line 135
    const/16 v4, 0x20

    .line 136
    .line 137
    if-ge v10, v4, :cond_6

    .line 138
    .line 139
    const-string v4, "string value"

    .line 140
    .line 141
    invoke-virtual {p0, v10, v4}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_6
    invoke-virtual {p0, v10}, LC3/b;->H5(I)V

    .line 146
    .line 147
    .line 148
    :goto_2
    move v4, v9

    .line 149
    goto :goto_4

    .line 150
    :cond_7
    iget-object v6, p0, LC3/a;->pc:[B

    .line 151
    .line 152
    add-int/lit8 v7, v4, 0x2

    .line 153
    .line 154
    aget-byte v9, v6, v9

    .line 155
    .line 156
    add-int/lit8 v11, v4, 0x3

    .line 157
    .line 158
    aget-byte v7, v6, v7

    .line 159
    .line 160
    add-int/lit8 v4, v4, 0x4

    .line 161
    .line 162
    aget-byte v6, v6, v11

    .line 163
    .line 164
    invoke-virtual {p0, v10, v9, v7, v6}, LC3/a;->a6(IIII)I

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    add-int/lit8 v7, v3, 0x1

    .line 169
    .line 170
    shr-int/lit8 v9, v6, 0xa

    .line 171
    .line 172
    const v10, 0xd800

    .line 173
    .line 174
    .line 175
    or-int/2addr v9, v10

    .line 176
    int-to-char v9, v9

    .line 177
    aput-char v9, v2, v3

    .line 178
    .line 179
    array-length v3, v2

    .line 180
    if-lt v7, v3, :cond_8

    .line 181
    .line 182
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 183
    .line 184
    invoke-virtual {v2}, LF3/n;->s()[C

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    const/4 v3, 0x0

    .line 189
    goto :goto_3

    .line 190
    :cond_8
    move v3, v7

    .line 191
    :goto_3
    and-int/lit16 v6, v6, 0x3ff

    .line 192
    .line 193
    const v7, 0xdc00

    .line 194
    .line 195
    .line 196
    or-int v10, v6, v7

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_9
    iget-object v6, p0, LC3/a;->pc:[B

    .line 200
    .line 201
    add-int/lit8 v7, v4, 0x2

    .line 202
    .line 203
    aget-byte v9, v6, v9

    .line 204
    .line 205
    add-int/lit8 v4, v4, 0x3

    .line 206
    .line 207
    aget-byte v6, v6, v7

    .line 208
    .line 209
    invoke-virtual {p0, v10, v9, v6}, LC3/a;->Z5(III)I

    .line 210
    .line 211
    .line 212
    move-result v10

    .line 213
    goto :goto_4

    .line 214
    :cond_a
    iget-object v6, p0, LC3/a;->pc:[B

    .line 215
    .line 216
    add-int/lit8 v4, v4, 0x2

    .line 217
    .line 218
    aget-byte v6, v6, v9

    .line 219
    .line 220
    invoke-virtual {p0, v10, v6}, LC3/a;->Y5(II)I

    .line 221
    .line 222
    .line 223
    move-result v10

    .line 224
    goto :goto_4

    .line 225
    :cond_b
    iput v9, p0, Lx3/b;->x2:I

    .line 226
    .line 227
    invoke-virtual {p0}, LC3/a;->T5()I

    .line 228
    .line 229
    .line 230
    move-result v10

    .line 231
    iget v4, p0, Lx3/b;->x2:I

    .line 232
    .line 233
    :goto_4
    array-length v6, v2

    .line 234
    if-lt v3, v6, :cond_c

    .line 235
    .line 236
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 237
    .line 238
    invoke-virtual {v2}, LF3/n;->s()[C

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    goto :goto_5

    .line 243
    :cond_c
    move v8, v3

    .line 244
    :goto_5
    add-int/lit8 v3, v8, 0x1

    .line 245
    .line 246
    int-to-char v6, v10

    .line 247
    aput-char v6, v2, v8

    .line 248
    .line 249
    goto/16 :goto_0

    .line 250
    .line 251
    :cond_d
    const/16 v4, 0x27

    .line 252
    .line 253
    if-ne v10, v4, :cond_e

    .line 254
    .line 255
    iput v9, p0, Lx3/b;->x2:I

    .line 256
    .line 257
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 258
    .line 259
    invoke-virtual {v0, v3}, LF3/n;->J(I)V

    .line 260
    .line 261
    .line 262
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 263
    .line 264
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    return-object v0

    .line 269
    :cond_e
    add-int/lit8 v4, v3, 0x1

    .line 270
    .line 271
    int-to-char v10, v10

    .line 272
    aput-char v10, v2, v3

    .line 273
    .line 274
    move v3, v4

    .line 275
    move v4, v9

    .line 276
    goto/16 :goto_1
.end method

.method public e()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LC3/b;->nb:Z

    .line 3
    .line 4
    return-void
.end method

.method public final e6(I)Lcom/fasterxml/jackson/core/p;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ge v0, v1, :cond_4

    .line 7
    .line 8
    iget-object v1, p0, LC3/a;->pc:[B

    .line 9
    .line 10
    add-int/lit8 v3, v0, 0x1

    .line 11
    .line 12
    iput v3, p0, Lx3/b;->x2:I

    .line 13
    .line 14
    aget-byte v0, v1, v0

    .line 15
    .line 16
    and-int/lit16 v0, v0, 0xff

    .line 17
    .line 18
    if-eq p1, v2, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x3

    .line 24
    if-eq p1, v1, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    iget-wide v1, p0, Lx3/b;->C2:J

    .line 28
    .line 29
    const-wide/16 v3, 0x3

    .line 30
    .line 31
    sub-long/2addr v1, v3

    .line 32
    iput-wide v1, p0, Lx3/b;->C2:J

    .line 33
    .line 34
    invoke-virtual {p0, v0}, LC3/a;->H6(I)Lcom/fasterxml/jackson/core/p;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_1
    const/16 v1, 0xbf

    .line 40
    .line 41
    if-eq v0, v1, :cond_3

    .line 42
    .line 43
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM"

    .line 48
    .line 49
    invoke-virtual {p0, v1, v0}, Lx3/c;->o4(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const/16 v1, 0xbb

    .line 54
    .line 55
    if-eq v0, v1, :cond_3

    .line 56
    .line 57
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM"

    .line 62
    .line 63
    invoke-virtual {p0, v1, v0}, Lx3/c;->o4(Ljava/lang/String;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    iput p1, p0, LC3/b;->fb:I

    .line 70
    .line 71
    iput v2, p0, LC3/b;->lb:I

    .line 72
    .line 73
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 74
    .line 75
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 76
    .line 77
    return-object p1
.end method

.method public final f()Z
    .locals 2

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, LC3/b;->nb:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public final f6(IZ)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const/16 p2, 0x34

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/16 p2, 0x35

    .line 13
    .line 14
    :goto_1
    iput p2, p0, LC3/b;->lb:I

    .line 15
    .line 16
    iput p1, p0, LC3/b;->fb:I

    .line 17
    .line 18
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 19
    .line 20
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    iget-object v1, p0, LC3/a;->pc:[B

    .line 24
    .line 25
    add-int/lit8 v2, v0, 0x1

    .line 26
    .line 27
    iput v2, p0, Lx3/b;->x2:I

    .line 28
    .line 29
    aget-byte v0, v1, v0

    .line 30
    .line 31
    and-int/lit16 v0, v0, 0xff

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    if-ge v0, v1, :cond_4

    .line 37
    .line 38
    const/16 p2, 0xa

    .line 39
    .line 40
    if-ne v0, p2, :cond_2

    .line 41
    .line 42
    iget p2, p0, Lx3/b;->I2:I

    .line 43
    .line 44
    add-int/2addr p2, v3

    .line 45
    iput p2, p0, Lx3/b;->I2:I

    .line 46
    .line 47
    iput v2, p0, Lx3/b;->V2:I

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 p2, 0xd

    .line 51
    .line 52
    if-ne v0, p2, :cond_3

    .line 53
    .line 54
    iget p2, p0, LC3/b;->qb:I

    .line 55
    .line 56
    add-int/2addr p2, v3

    .line 57
    iput p2, p0, LC3/b;->qb:I

    .line 58
    .line 59
    iput v2, p0, Lx3/b;->V2:I

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    const/16 p2, 0x9

    .line 63
    .line 64
    if-eq v0, p2, :cond_6

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    const/16 v1, 0x2a

    .line 71
    .line 72
    if-ne v0, v1, :cond_5

    .line 73
    .line 74
    const/4 p2, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_5
    const/16 v1, 0x2f

    .line 77
    .line 78
    if-ne v0, v1, :cond_6

    .line 79
    .line 80
    if-eqz p2, :cond_6

    .line 81
    .line 82
    invoke-virtual {p0, p1}, LC3/a;->F6(I)Lcom/fasterxml/jackson/core/p;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :cond_6
    :goto_2
    const/4 p2, 0x0

    .line 88
    goto :goto_0
.end method

.method public final g6(I)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x36

    .line 8
    .line 9
    iput v0, p0, LC3/b;->lb:I

    .line 10
    .line 11
    iput p1, p0, LC3/b;->fb:I

    .line 12
    .line 13
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_1
    iget-object v1, p0, LC3/a;->pc:[B

    .line 19
    .line 20
    add-int/lit8 v2, v0, 0x1

    .line 21
    .line 22
    iput v2, p0, Lx3/b;->x2:I

    .line 23
    .line 24
    aget-byte v0, v1, v0

    .line 25
    .line 26
    and-int/lit16 v0, v0, 0xff

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    if-ge v0, v1, :cond_0

    .line 31
    .line 32
    const/16 v1, 0xa

    .line 33
    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    iget v0, p0, Lx3/b;->I2:I

    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    iput v0, p0, Lx3/b;->I2:I

    .line 41
    .line 42
    iput v2, p0, Lx3/b;->V2:I

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/16 v1, 0xd

    .line 46
    .line 47
    if-ne v0, v1, :cond_3

    .line 48
    .line 49
    iget v0, p0, LC3/b;->qb:I

    .line 50
    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    iput v0, p0, LC3/b;->qb:I

    .line 54
    .line 55
    iput v2, p0, Lx3/b;->V2:I

    .line 56
    .line 57
    :goto_1
    invoke-virtual {p0, p1}, LC3/a;->F6(I)Lcom/fasterxml/jackson/core/p;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_3
    const/16 v1, 0x9

    .line 63
    .line 64
    if-eq v0, v1, :cond_0

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_0
.end method

.method public h6()Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LC3/a;->pc:[B

    .line 8
    .line 9
    add-int/lit8 v2, v0, 0x1

    .line 10
    .line 11
    iput v2, p0, Lx3/b;->x2:I

    .line 12
    .line 13
    aget-byte v0, v1, v0

    .line 14
    .line 15
    int-to-char v0, v0

    .line 16
    invoke-static {v0}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, LF3/n;->a(C)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 28
    .line 29
    invoke-virtual {v0}, LF3/n;->K()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/16 v1, 0x100

    .line 34
    .line 35
    if-ge v0, v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 39
    .line 40
    invoke-virtual {v0}, LF3/n;->l()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0, v0}, LC3/a;->D6(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :cond_1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 52
    .line 53
    return-object v0
.end method

.method public i6()Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LF3/n;->l()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, LC3/a;->D6(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final j6()Lcom/fasterxml/jackson/core/p;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LC3/b;->hb:I

    .line 2
    .line 3
    iget v1, p0, LC3/b;->ib:I

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, LC3/a;->U5(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    if-gez v0, :cond_0

    .line 12
    .line 13
    iput v1, p0, LC3/b;->lb:I

    .line 14
    .line 15
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    iget v2, p0, LC3/b;->db:I

    .line 19
    .line 20
    iget-object v3, p0, LC3/b;->cb:[I

    .line 21
    .line 22
    array-length v4, v3

    .line 23
    if-lt v2, v4, :cond_1

    .line 24
    .line 25
    const/16 v2, 0x20

    .line 26
    .line 27
    invoke-static {v3, v2}, Lx3/b;->n5([II)[I

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iput-object v2, p0, LC3/b;->cb:[I

    .line 32
    .line 33
    :cond_1
    iget v2, p0, LC3/b;->fb:I

    .line 34
    .line 35
    iget v3, p0, LC3/b;->gb:I

    .line 36
    .line 37
    const/16 v4, 0x7f

    .line 38
    .line 39
    const/4 v5, 0x4

    .line 40
    const/4 v6, 0x1

    .line 41
    if-le v0, v4, :cond_5

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    if-lt v3, v5, :cond_2

    .line 45
    .line 46
    iget-object v3, p0, LC3/b;->cb:[I

    .line 47
    .line 48
    iget v7, p0, LC3/b;->db:I

    .line 49
    .line 50
    add-int/lit8 v8, v7, 0x1

    .line 51
    .line 52
    iput v8, p0, LC3/b;->db:I

    .line 53
    .line 54
    aput v2, v3, v7

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    const/4 v3, 0x0

    .line 58
    :cond_2
    const/16 v7, 0x800

    .line 59
    .line 60
    if-ge v0, v7, :cond_3

    .line 61
    .line 62
    shl-int/2addr v2, v1

    .line 63
    shr-int/lit8 v4, v0, 0x6

    .line 64
    .line 65
    or-int/lit16 v4, v4, 0xc0

    .line 66
    .line 67
    :goto_0
    or-int/2addr v2, v4

    .line 68
    add-int/2addr v3, v6

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    shl-int/2addr v2, v1

    .line 71
    shr-int/lit8 v7, v0, 0xc

    .line 72
    .line 73
    or-int/lit16 v7, v7, 0xe0

    .line 74
    .line 75
    or-int/2addr v2, v7

    .line 76
    add-int/2addr v3, v6

    .line 77
    if-lt v3, v5, :cond_4

    .line 78
    .line 79
    iget-object v3, p0, LC3/b;->cb:[I

    .line 80
    .line 81
    iget v7, p0, LC3/b;->db:I

    .line 82
    .line 83
    add-int/lit8 v8, v7, 0x1

    .line 84
    .line 85
    iput v8, p0, LC3/b;->db:I

    .line 86
    .line 87
    aput v2, v3, v7

    .line 88
    .line 89
    const/4 v3, 0x0

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    move v4, v2

    .line 92
    :goto_1
    shl-int/lit8 v2, v4, 0x8

    .line 93
    .line 94
    shr-int/lit8 v4, v0, 0x6

    .line 95
    .line 96
    and-int/lit8 v4, v4, 0x3f

    .line 97
    .line 98
    or-int/lit16 v4, v4, 0x80

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :goto_2
    and-int/lit8 v0, v0, 0x3f

    .line 102
    .line 103
    or-int/lit16 v0, v0, 0x80

    .line 104
    .line 105
    :cond_5
    if-ge v3, v5, :cond_6

    .line 106
    .line 107
    add-int/2addr v6, v3

    .line 108
    shl-int/lit8 v1, v2, 0x8

    .line 109
    .line 110
    or-int/2addr v0, v1

    .line 111
    goto :goto_3

    .line 112
    :cond_6
    iget-object v1, p0, LC3/b;->cb:[I

    .line 113
    .line 114
    iget v3, p0, LC3/b;->db:I

    .line 115
    .line 116
    add-int/lit8 v4, v3, 0x1

    .line 117
    .line 118
    iput v4, p0, LC3/b;->db:I

    .line 119
    .line 120
    aput v2, v1, v3

    .line 121
    .line 122
    :goto_3
    iget v1, p0, LC3/b;->mb:I

    .line 123
    .line 124
    const/16 v2, 0x9

    .line 125
    .line 126
    if-ne v1, v2, :cond_7

    .line 127
    .line 128
    iget v1, p0, LC3/b;->db:I

    .line 129
    .line 130
    invoke-virtual {p0, v1, v0, v6}, LC3/a;->c6(III)Lcom/fasterxml/jackson/core/p;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0

    .line 135
    :cond_7
    iget v1, p0, LC3/b;->db:I

    .line 136
    .line 137
    invoke-virtual {p0, v1, v0, v6}, LC3/a;->A6(III)Lcom/fasterxml/jackson/core/p;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    return-object v0
.end method

.method public k6(ZI)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/16 p1, 0x20

    .line 4
    .line 5
    iput p1, p0, LC3/b;->lb:I

    .line 6
    .line 7
    const/16 v0, 0x2d

    .line 8
    .line 9
    if-eq p2, v0, :cond_0

    .line 10
    .line 11
    const/16 v0, 0x2b

    .line 12
    .line 13
    if-ne p2, v0, :cond_2

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 16
    .line 17
    int-to-char p2, p2

    .line 18
    invoke-virtual {v0, p2}, LF3/n;->a(C)V

    .line 19
    .line 20
    .line 21
    iget p2, p0, Lx3/b;->x2:I

    .line 22
    .line 23
    iget v0, p0, Lx3/b;->y2:I

    .line 24
    .line 25
    if-lt p2, v0, :cond_1

    .line 26
    .line 27
    iput p1, p0, LC3/b;->lb:I

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput p1, p0, Lx3/b;->ab:I

    .line 31
    .line 32
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    return-object p1

    .line 35
    :cond_1
    iget-object p1, p0, LC3/a;->pc:[B

    .line 36
    .line 37
    add-int/lit8 v0, p2, 0x1

    .line 38
    .line 39
    iput v0, p0, Lx3/b;->x2:I

    .line 40
    .line 41
    aget-byte p2, p1, p2

    .line 42
    .line 43
    :cond_2
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 44
    .line 45
    invoke-virtual {p1}, LF3/n;->u()[C

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 50
    .line 51
    invoke-virtual {v0}, LF3/n;->w()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iget v1, p0, Lx3/b;->ab:I

    .line 56
    .line 57
    :goto_0
    const/16 v2, 0x30

    .line 58
    .line 59
    if-lt p2, v2, :cond_5

    .line 60
    .line 61
    const/16 v2, 0x39

    .line 62
    .line 63
    if-gt p2, v2, :cond_5

    .line 64
    .line 65
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    array-length v2, p1

    .line 68
    if-lt v0, v2, :cond_3

    .line 69
    .line 70
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 71
    .line 72
    invoke-virtual {p1}, LF3/n;->q()[C

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    :cond_3
    add-int/lit8 v2, v0, 0x1

    .line 77
    .line 78
    int-to-char p2, p2

    .line 79
    aput-char p2, p1, v0

    .line 80
    .line 81
    iget p2, p0, Lx3/b;->x2:I

    .line 82
    .line 83
    iget v0, p0, Lx3/b;->y2:I

    .line 84
    .line 85
    if-lt p2, v0, :cond_4

    .line 86
    .line 87
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 88
    .line 89
    invoke-virtual {p1, v2}, LF3/n;->J(I)V

    .line 90
    .line 91
    .line 92
    iput v1, p0, Lx3/b;->ab:I

    .line 93
    .line 94
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 95
    .line 96
    return-object p1

    .line 97
    :cond_4
    iget-object v0, p0, LC3/a;->pc:[B

    .line 98
    .line 99
    add-int/lit8 v3, p2, 0x1

    .line 100
    .line 101
    iput v3, p0, Lx3/b;->x2:I

    .line 102
    .line 103
    aget-byte p2, v0, p2

    .line 104
    .line 105
    move v0, v2

    .line 106
    goto :goto_0

    .line 107
    :cond_5
    and-int/lit16 p1, p2, 0xff

    .line 108
    .line 109
    if-nez v1, :cond_6

    .line 110
    .line 111
    const-string p2, "Exponent indicator not followed by a digit"

    .line 112
    .line 113
    invoke-virtual {p0, p1, p2}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_6
    iget p1, p0, Lx3/b;->x2:I

    .line 117
    .line 118
    add-int/lit8 p1, p1, -0x1

    .line 119
    .line 120
    iput p1, p0, Lx3/b;->x2:I

    .line 121
    .line 122
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 123
    .line 124
    invoke-virtual {p1, v0}, LF3/n;->J(I)V

    .line 125
    .line 126
    .line 127
    iput v1, p0, Lx3/b;->ab:I

    .line 128
    .line 129
    sget-object p1, Lcom/fasterxml/jackson/core/p;->s:Lcom/fasterxml/jackson/core/p;

    .line 130
    .line 131
    invoke-virtual {p0, p1}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1
.end method

.method public l6()Lcom/fasterxml/jackson/core/p;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->Za:I

    .line 2
    .line 3
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 4
    .line 5
    invoke-virtual {v1}, LF3/n;->u()[C

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 10
    .line 11
    invoke-virtual {v2}, LF3/n;->w()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    :goto_0
    iget-object v3, p0, LC3/a;->pc:[B

    .line 16
    .line 17
    iget v4, p0, Lx3/b;->x2:I

    .line 18
    .line 19
    add-int/lit8 v5, v4, 0x1

    .line 20
    .line 21
    iput v5, p0, Lx3/b;->x2:I

    .line 22
    .line 23
    aget-byte v3, v3, v4

    .line 24
    .line 25
    const/16 v4, 0x30

    .line 26
    .line 27
    if-lt v3, v4, :cond_2

    .line 28
    .line 29
    const/16 v4, 0x39

    .line 30
    .line 31
    if-gt v3, v4, :cond_2

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    array-length v4, v1

    .line 36
    if-lt v2, v4, :cond_0

    .line 37
    .line 38
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 39
    .line 40
    invoke-virtual {v1}, LF3/n;->q()[C

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :cond_0
    add-int/lit8 v4, v2, 0x1

    .line 45
    .line 46
    int-to-char v3, v3

    .line 47
    aput-char v3, v1, v2

    .line 48
    .line 49
    iget v2, p0, Lx3/b;->x2:I

    .line 50
    .line 51
    iget v3, p0, Lx3/b;->y2:I

    .line 52
    .line 53
    if-lt v2, v3, :cond_1

    .line 54
    .line 55
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 56
    .line 57
    invoke-virtual {v1, v4}, LF3/n;->J(I)V

    .line 58
    .line 59
    .line 60
    iput v0, p0, Lx3/b;->Za:I

    .line 61
    .line 62
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_1
    move v2, v4

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    if-nez v0, :cond_3

    .line 68
    .line 69
    const-string v1, "Decimal point not followed by a digit"

    .line 70
    .line 71
    invoke-virtual {p0, v3, v1}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    iput v0, p0, Lx3/b;->Za:I

    .line 75
    .line 76
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 77
    .line 78
    invoke-virtual {v0, v2}, LF3/n;->J(I)V

    .line 79
    .line 80
    .line 81
    const/16 v0, 0x65

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    const/4 v4, 0x1

    .line 85
    if-eq v3, v0, :cond_5

    .line 86
    .line 87
    const/16 v0, 0x45

    .line 88
    .line 89
    if-ne v3, v0, :cond_4

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_4
    iget v0, p0, Lx3/b;->x2:I

    .line 93
    .line 94
    sub-int/2addr v0, v4

    .line 95
    iput v0, p0, Lx3/b;->x2:I

    .line 96
    .line 97
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 98
    .line 99
    invoke-virtual {v0, v2}, LF3/n;->J(I)V

    .line 100
    .line 101
    .line 102
    iput v1, p0, Lx3/b;->ab:I

    .line 103
    .line 104
    sget-object v0, Lcom/fasterxml/jackson/core/p;->s:Lcom/fasterxml/jackson/core/p;

    .line 105
    .line 106
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    return-object v0

    .line 111
    :cond_5
    :goto_1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 112
    .line 113
    int-to-char v2, v3

    .line 114
    invoke-virtual {v0, v2}, LF3/n;->a(C)V

    .line 115
    .line 116
    .line 117
    iput v1, p0, Lx3/b;->ab:I

    .line 118
    .line 119
    iget v0, p0, Lx3/b;->x2:I

    .line 120
    .line 121
    iget v1, p0, Lx3/b;->y2:I

    .line 122
    .line 123
    if-lt v0, v1, :cond_6

    .line 124
    .line 125
    const/16 v0, 0x1f

    .line 126
    .line 127
    iput v0, p0, LC3/b;->lb:I

    .line 128
    .line 129
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 130
    .line 131
    return-object v0

    .line 132
    :cond_6
    const/16 v1, 0x20

    .line 133
    .line 134
    iput v1, p0, LC3/b;->lb:I

    .line 135
    .line 136
    iget-object v1, p0, LC3/a;->pc:[B

    .line 137
    .line 138
    add-int/lit8 v2, v0, 0x1

    .line 139
    .line 140
    iput v2, p0, Lx3/b;->x2:I

    .line 141
    .line 142
    aget-byte v0, v1, v0

    .line 143
    .line 144
    and-int/lit16 v0, v0, 0xff

    .line 145
    .line 146
    invoke-virtual {p0, v4, v0}, LC3/a;->k6(ZI)Lcom/fasterxml/jackson/core/p;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    return-object v0
.end method

.method public final m6(I)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 2
    .line 3
    sget v1, LC3/a;->xc:I

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/16 v0, 0x23

    .line 9
    .line 10
    const-string v1, "maybe a (non-standard) comment? (not recognized as one since Feature \'ALLOW_YAML_COMMENTS\' not enabled for parser)"

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 16
    .line 17
    iget v1, p0, Lx3/b;->y2:I

    .line 18
    .line 19
    if-lt v0, v1, :cond_1

    .line 20
    .line 21
    const/16 v0, 0x37

    .line 22
    .line 23
    iput v0, p0, LC3/b;->lb:I

    .line 24
    .line 25
    iput p1, p0, LC3/b;->fb:I

    .line 26
    .line 27
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 28
    .line 29
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_1
    iget-object v1, p0, LC3/a;->pc:[B

    .line 33
    .line 34
    add-int/lit8 v2, v0, 0x1

    .line 35
    .line 36
    iput v2, p0, Lx3/b;->x2:I

    .line 37
    .line 38
    aget-byte v0, v1, v0

    .line 39
    .line 40
    and-int/lit16 v0, v0, 0xff

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    if-ge v0, v1, :cond_0

    .line 45
    .line 46
    const/16 v1, 0xa

    .line 47
    .line 48
    if-ne v0, v1, :cond_2

    .line 49
    .line 50
    iget v0, p0, Lx3/b;->I2:I

    .line 51
    .line 52
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    iput v0, p0, Lx3/b;->I2:I

    .line 55
    .line 56
    iput v2, p0, Lx3/b;->V2:I

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const/16 v1, 0xd

    .line 60
    .line 61
    if-ne v0, v1, :cond_3

    .line 62
    .line 63
    iget v0, p0, LC3/b;->qb:I

    .line 64
    .line 65
    add-int/lit8 v0, v0, 0x1

    .line 66
    .line 67
    iput v0, p0, LC3/b;->qb:I

    .line 68
    .line 69
    iput v2, p0, Lx3/b;->V2:I

    .line 70
    .line 71
    :goto_1
    invoke-virtual {p0, p1}, LC3/a;->F6(I)Lcom/fasterxml/jackson/core/p;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1

    .line 76
    :cond_3
    const/16 v1, 0x9

    .line 77
    .line 78
    if-eq v0, v1, :cond_0

    .line 79
    .line 80
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_0
.end method

.method public n6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    iget v1, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    iget v2, p0, Lx3/b;->y2:I

    .line 8
    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    iput p2, p0, LC3/b;->fb:I

    .line 12
    .line 13
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    iget-object v2, p0, LC3/a;->pc:[B

    .line 19
    .line 20
    aget-byte v1, v2, v1

    .line 21
    .line 22
    if-ne p2, v0, :cond_2

    .line 23
    .line 24
    const/16 v0, 0x30

    .line 25
    .line 26
    if-lt v1, v0, :cond_1

    .line 27
    .line 28
    const/16 v0, 0x5d

    .line 29
    .line 30
    if-eq v1, v0, :cond_1

    .line 31
    .line 32
    const/16 v0, 0x7d

    .line 33
    .line 34
    if-ne v1, v0, :cond_3

    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0, p3}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eq v1, v2, :cond_4

    .line 46
    .line 47
    :cond_3
    const/16 p3, 0x32

    .line 48
    .line 49
    iput p3, p0, LC3/b;->lb:I

    .line 50
    .line 51
    iget-object p3, p0, Lx3/b;->I4:LF3/n;

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    invoke-virtual {p3, p1, v0, p2}, LF3/n;->C(Ljava/lang/String;II)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, LC3/a;->h6()Lcom/fasterxml/jackson/core/p;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_4
    add-int/lit8 p2, p2, 0x1

    .line 63
    .line 64
    iget v1, p0, Lx3/b;->x2:I

    .line 65
    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    iput v1, p0, Lx3/b;->x2:I

    .line 69
    .line 70
    goto :goto_0
.end method

.method public o6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p2, v0, :cond_0

    .line 6
    .line 7
    iput-object p3, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    return-object p3

    .line 10
    :cond_0
    iget-object p3, p0, Lx3/b;->I4:LF3/n;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p3, p1, v0, p2}, LF3/n;->C(Ljava/lang/String;II)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LC3/a;->i6()Lcom/fasterxml/jackson/core/p;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public p6(II)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LC3/b;->F5(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    :goto_0
    iget v2, p0, Lx3/b;->x2:I

    .line 10
    .line 11
    iget v3, p0, Lx3/b;->y2:I

    .line 12
    .line 13
    if-lt v2, v3, :cond_0

    .line 14
    .line 15
    iput p1, p0, LC3/b;->ob:I

    .line 16
    .line 17
    iput p2, p0, LC3/b;->fb:I

    .line 18
    .line 19
    const/16 p1, 0x13

    .line 20
    .line 21
    iput p1, p0, LC3/b;->lb:I

    .line 22
    .line 23
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_0
    iget-object v3, p0, LC3/a;->pc:[B

    .line 29
    .line 30
    aget-byte v2, v3, v2

    .line 31
    .line 32
    if-ne p2, v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x30

    .line 35
    .line 36
    if-lt v2, v1, :cond_1

    .line 37
    .line 38
    const/16 v1, 0x5d

    .line 39
    .line 40
    if-eq v2, v1, :cond_1

    .line 41
    .line 42
    const/16 v1, 0x7d

    .line 43
    .line 44
    if-ne v2, v1, :cond_3

    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0, p1}, LC3/b;->Q5(I)Lcom/fasterxml/jackson/core/p;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_2
    invoke-virtual {v0, p2}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eq v2, v3, :cond_4

    .line 56
    .line 57
    :cond_3
    const/16 p1, 0x32

    .line 58
    .line 59
    iput p1, p0, LC3/b;->lb:I

    .line 60
    .line 61
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-virtual {p1, v0, v1, p2}, LF3/n;->C(Ljava/lang/String;II)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, LC3/a;->h6()Lcom/fasterxml/jackson/core/p;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_4
    add-int/lit8 p2, p2, 0x1

    .line 73
    .line 74
    iget v2, p0, Lx3/b;->x2:I

    .line 75
    .line 76
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    iput v2, p0, Lx3/b;->x2:I

    .line 79
    .line 80
    goto :goto_0
.end method

.method public q6(II)Lcom/fasterxml/jackson/core/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LC3/b;->F5(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ne p2, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LC3/b;->Q5(I)Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v0, v1, p2}, LF3/n;->C(Ljava/lang/String;II)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LC3/a;->i6()Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public r6([CI)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lx3/b;->Xa:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget v1, p0, Lx3/b;->x2:I

    .line 9
    .line 10
    iget v2, p0, Lx3/b;->y2:I

    .line 11
    .line 12
    if-lt v1, v2, :cond_1

    .line 13
    .line 14
    const/16 p1, 0x1a

    .line 15
    .line 16
    iput p1, p0, LC3/b;->lb:I

    .line 17
    .line 18
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 19
    .line 20
    invoke-virtual {p1, p2}, LF3/n;->J(I)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_1
    iget-object v2, p0, LC3/a;->pc:[B

    .line 29
    .line 30
    aget-byte v2, v2, v1

    .line 31
    .line 32
    and-int/lit16 v2, v2, 0xff

    .line 33
    .line 34
    const/16 v3, 0x30

    .line 35
    .line 36
    if-ge v2, v3, :cond_2

    .line 37
    .line 38
    const/16 v3, 0x2e

    .line 39
    .line 40
    if-ne v2, v3, :cond_3

    .line 41
    .line 42
    add-int/2addr v0, p2

    .line 43
    iput v0, p0, Lx3/b;->Ya:I

    .line 44
    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    iput v1, p0, Lx3/b;->x2:I

    .line 48
    .line 49
    invoke-virtual {p0, p1, p2, v2}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_2
    const/16 v3, 0x39

    .line 55
    .line 56
    if-le v2, v3, :cond_5

    .line 57
    .line 58
    const/16 v3, 0x65

    .line 59
    .line 60
    if-eq v2, v3, :cond_4

    .line 61
    .line 62
    const/16 v3, 0x45

    .line 63
    .line 64
    if-ne v2, v3, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    add-int/2addr v0, p2

    .line 68
    iput v0, p0, Lx3/b;->Ya:I

    .line 69
    .line 70
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 71
    .line 72
    invoke-virtual {p1, p2}, LF3/n;->J(I)V

    .line 73
    .line 74
    .line 75
    sget-object p1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_4
    :goto_1
    add-int/2addr v0, p2

    .line 83
    iput v0, p0, Lx3/b;->Ya:I

    .line 84
    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 86
    .line 87
    iput v1, p0, Lx3/b;->x2:I

    .line 88
    .line 89
    invoke-virtual {p0, p1, p2, v2}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    return-object p1

    .line 94
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 95
    .line 96
    iput v1, p0, Lx3/b;->x2:I

    .line 97
    .line 98
    array-length v1, p1

    .line 99
    if-lt p2, v1, :cond_6

    .line 100
    .line 101
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 102
    .line 103
    invoke-virtual {p1}, LF3/n;->q()[C

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    :cond_6
    add-int/lit8 v1, p2, 0x1

    .line 108
    .line 109
    int-to-char v2, v2

    .line 110
    aput-char v2, p1, p2

    .line 111
    .line 112
    move p2, v1

    .line 113
    goto :goto_0
.end method

.method public s6()Lcom/fasterxml/jackson/core/p;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x19

    .line 8
    .line 9
    iput v0, p0, LC3/b;->lb:I

    .line 10
    .line 11
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v1, p0, LC3/a;->pc:[B

    .line 17
    .line 18
    add-int/lit8 v2, v0, 0x1

    .line 19
    .line 20
    iput v2, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    aget-byte v0, v1, v0

    .line 23
    .line 24
    and-int/lit16 v0, v0, 0xff

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    const/16 v2, 0x2d

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    const/16 v4, 0x30

    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    if-ge v0, v4, :cond_1

    .line 34
    .line 35
    const/16 v6, 0x2e

    .line 36
    .line 37
    if-ne v0, v6, :cond_3

    .line 38
    .line 39
    iget-object v6, p0, Lx3/b;->I4:LF3/n;

    .line 40
    .line 41
    invoke-virtual {v6}, LF3/n;->n()[C

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    aput-char v2, v6, v3

    .line 46
    .line 47
    aput-char v4, v6, v5

    .line 48
    .line 49
    iput v5, p0, Lx3/b;->Ya:I

    .line 50
    .line 51
    invoke-virtual {p0, v6, v1, v0}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :cond_1
    const/16 v6, 0x39

    .line 57
    .line 58
    if-le v0, v6, :cond_5

    .line 59
    .line 60
    const/16 v6, 0x65

    .line 61
    .line 62
    if-eq v0, v6, :cond_4

    .line 63
    .line 64
    const/16 v6, 0x45

    .line 65
    .line 66
    if-ne v0, v6, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const/16 v1, 0x5d

    .line 70
    .line 71
    if-eq v0, v1, :cond_3

    .line 72
    .line 73
    const/16 v1, 0x7d

    .line 74
    .line 75
    if-eq v0, v1, :cond_3

    .line 76
    .line 77
    const-string v1, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow \'0\'"

    .line 78
    .line 79
    invoke-virtual {p0, v0, v1}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    iget v0, p0, Lx3/b;->x2:I

    .line 83
    .line 84
    sub-int/2addr v0, v5

    .line 85
    iput v0, p0, Lx3/b;->x2:I

    .line 86
    .line 87
    const-string v0, "0"

    .line 88
    .line 89
    invoke-virtual {p0, v3, v0}, LC3/b;->P5(ILjava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    return-object v0

    .line 94
    :cond_4
    :goto_1
    iget-object v6, p0, Lx3/b;->I4:LF3/n;

    .line 95
    .line 96
    invoke-virtual {v6}, LF3/n;->n()[C

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    aput-char v2, v6, v3

    .line 101
    .line 102
    aput-char v4, v6, v5

    .line 103
    .line 104
    iput v5, p0, Lx3/b;->Ya:I

    .line 105
    .line 106
    invoke-virtual {p0, v6, v1, v0}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    return-object v0

    .line 111
    :cond_5
    iget v6, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 112
    .line 113
    sget v7, LC3/a;->sc:I

    .line 114
    .line 115
    and-int/2addr v6, v7

    .line 116
    if-nez v6, :cond_6

    .line 117
    .line 118
    const-string v6, "Leading zeroes not allowed"

    .line 119
    .line 120
    invoke-virtual {p0, v6}, Lx3/c;->B4(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_6
    if-ne v0, v4, :cond_7

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_7
    iget-object v4, p0, Lx3/b;->I4:LF3/n;

    .line 127
    .line 128
    invoke-virtual {v4}, LF3/n;->n()[C

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    aput-char v2, v4, v3

    .line 133
    .line 134
    int-to-char v0, v0

    .line 135
    aput-char v0, v4, v5

    .line 136
    .line 137
    iput v5, p0, Lx3/b;->Ya:I

    .line 138
    .line 139
    invoke-virtual {p0, v4, v1}, LC3/a;->r6([CI)Lcom/fasterxml/jackson/core/p;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    return-object v0
.end method

.method public t6()Lcom/fasterxml/jackson/core/p;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x18

    .line 8
    .line 9
    iput v0, p0, LC3/b;->lb:I

    .line 10
    .line 11
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v1, p0, LC3/a;->pc:[B

    .line 17
    .line 18
    add-int/lit8 v2, v0, 0x1

    .line 19
    .line 20
    iput v2, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    aget-byte v0, v1, v0

    .line 23
    .line 24
    and-int/lit16 v0, v0, 0xff

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    const/16 v2, 0x30

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    if-ge v0, v2, :cond_1

    .line 31
    .line 32
    const/16 v4, 0x2e

    .line 33
    .line 34
    if-ne v0, v4, :cond_3

    .line 35
    .line 36
    iget-object v4, p0, Lx3/b;->I4:LF3/n;

    .line 37
    .line 38
    invoke-virtual {v4}, LF3/n;->n()[C

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    aput-char v2, v4, v1

    .line 43
    .line 44
    iput v3, p0, Lx3/b;->Ya:I

    .line 45
    .line 46
    invoke-virtual {p0, v4, v3, v0}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0

    .line 51
    :cond_1
    const/16 v4, 0x39

    .line 52
    .line 53
    if-le v0, v4, :cond_5

    .line 54
    .line 55
    const/16 v4, 0x65

    .line 56
    .line 57
    if-eq v0, v4, :cond_4

    .line 58
    .line 59
    const/16 v4, 0x45

    .line 60
    .line 61
    if-ne v0, v4, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    const/16 v2, 0x5d

    .line 65
    .line 66
    if-eq v0, v2, :cond_3

    .line 67
    .line 68
    const/16 v2, 0x7d

    .line 69
    .line 70
    if-eq v0, v2, :cond_3

    .line 71
    .line 72
    const-string v2, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow \'0\'"

    .line 73
    .line 74
    invoke-virtual {p0, v0, v2}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    iget v0, p0, Lx3/b;->x2:I

    .line 78
    .line 79
    sub-int/2addr v0, v3

    .line 80
    iput v0, p0, Lx3/b;->x2:I

    .line 81
    .line 82
    const-string v0, "0"

    .line 83
    .line 84
    invoke-virtual {p0, v1, v0}, LC3/b;->P5(ILjava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0

    .line 89
    :cond_4
    :goto_1
    iget-object v4, p0, Lx3/b;->I4:LF3/n;

    .line 90
    .line 91
    invoke-virtual {v4}, LF3/n;->n()[C

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    aput-char v2, v4, v1

    .line 96
    .line 97
    iput v3, p0, Lx3/b;->Ya:I

    .line 98
    .line 99
    invoke-virtual {p0, v4, v3, v0}, LC3/a;->L6([CII)Lcom/fasterxml/jackson/core/p;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    return-object v0

    .line 104
    :cond_5
    iget v4, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 105
    .line 106
    sget v5, LC3/a;->sc:I

    .line 107
    .line 108
    and-int/2addr v4, v5

    .line 109
    if-nez v4, :cond_6

    .line 110
    .line 111
    const-string v4, "Leading zeroes not allowed"

    .line 112
    .line 113
    invoke-virtual {p0, v4}, Lx3/c;->B4(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_6
    if-ne v0, v2, :cond_7

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_7
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 120
    .line 121
    invoke-virtual {v2}, LF3/n;->n()[C

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    int-to-char v0, v0

    .line 126
    aput-char v0, v2, v1

    .line 127
    .line 128
    iput v3, p0, Lx3/b;->Ya:I

    .line 129
    .line 130
    invoke-virtual {p0, v2, v3}, LC3/a;->r6([CI)Lcom/fasterxml/jackson/core/p;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0
.end method

.method public u6(I)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "expected digit (0-9) to follow minus sign, for valid numeric value"

    .line 3
    .line 4
    const/16 v2, 0x30

    .line 5
    .line 6
    if-gt p1, v2, :cond_1

    .line 7
    .line 8
    if-ne p1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LC3/a;->s6()Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    invoke-virtual {p0, p1, v1}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/16 v2, 0x39

    .line 20
    .line 21
    if-le p1, v2, :cond_3

    .line 22
    .line 23
    const/16 v2, 0x49

    .line 24
    .line 25
    if-ne p1, v2, :cond_2

    .line 26
    .line 27
    const/4 p1, 0x3

    .line 28
    invoke-virtual {p0, p1, v0}, LC3/a;->p6(II)Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_2
    invoke-virtual {p0, p1, v1}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_3
    :goto_0
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 37
    .line 38
    invoke-virtual {v1}, LF3/n;->n()[C

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/4 v2, 0x0

    .line 43
    const/16 v3, 0x2d

    .line 44
    .line 45
    aput-char v3, v1, v2

    .line 46
    .line 47
    int-to-char p1, p1

    .line 48
    const/4 v2, 0x1

    .line 49
    aput-char p1, v1, v2

    .line 50
    .line 51
    iput v2, p0, Lx3/b;->Ya:I

    .line 52
    .line 53
    invoke-virtual {p0, v1, v0}, LC3/a;->r6([CI)Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method

.method public final v6()Lcom/fasterxml/jackson/core/p;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LC3/a;->yc:[I

    .line 2
    .line 3
    iget-object v1, p0, LC3/a;->pc:[B

    .line 4
    .line 5
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 6
    .line 7
    invoke-virtual {v2}, LF3/n;->u()[C

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lx3/b;->I4:LF3/n;

    .line 12
    .line 13
    invoke-virtual {v3}, LF3/n;->w()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget v4, p0, Lx3/b;->x2:I

    .line 18
    .line 19
    iget v5, p0, Lx3/b;->y2:I

    .line 20
    .line 21
    add-int/lit8 v5, v5, -0x5

    .line 22
    .line 23
    :cond_0
    :goto_0
    iget v6, p0, Lx3/b;->y2:I

    .line 24
    .line 25
    const/16 v7, 0x28

    .line 26
    .line 27
    if-lt v4, v6, :cond_1

    .line 28
    .line 29
    iput v4, p0, Lx3/b;->x2:I

    .line 30
    .line 31
    iput v7, p0, LC3/b;->lb:I

    .line 32
    .line 33
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 34
    .line 35
    invoke-virtual {v0, v3}, LF3/n;->J(I)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_1
    array-length v6, v2

    .line 44
    const/4 v8, 0x0

    .line 45
    if-lt v3, v6, :cond_2

    .line 46
    .line 47
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 48
    .line 49
    invoke-virtual {v2}, LF3/n;->s()[C

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const/4 v3, 0x0

    .line 54
    :cond_2
    iget v6, p0, Lx3/b;->y2:I

    .line 55
    .line 56
    array-length v9, v2

    .line 57
    sub-int/2addr v9, v3

    .line 58
    add-int/2addr v9, v4

    .line 59
    invoke-static {v6, v9}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    :goto_1
    if-ge v4, v6, :cond_0

    .line 64
    .line 65
    add-int/lit8 v9, v4, 0x1

    .line 66
    .line 67
    aget-byte v10, v1, v4

    .line 68
    .line 69
    and-int/lit16 v10, v10, 0xff

    .line 70
    .line 71
    aget v11, v0, v10

    .line 72
    .line 73
    if-eqz v11, :cond_e

    .line 74
    .line 75
    const/16 v6, 0x22

    .line 76
    .line 77
    if-ne v10, v6, :cond_3

    .line 78
    .line 79
    iput v9, p0, Lx3/b;->x2:I

    .line 80
    .line 81
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 82
    .line 83
    invoke-virtual {v0, v3}, LF3/n;->J(I)V

    .line 84
    .line 85
    .line 86
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 87
    .line 88
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    return-object v0

    .line 93
    :cond_3
    const/4 v6, 0x1

    .line 94
    if-lt v9, v5, :cond_6

    .line 95
    .line 96
    iput v9, p0, Lx3/b;->x2:I

    .line 97
    .line 98
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 99
    .line 100
    invoke-virtual {v2, v3}, LF3/n;->J(I)V

    .line 101
    .line 102
    .line 103
    aget v2, v0, v10

    .line 104
    .line 105
    iget v3, p0, Lx3/b;->y2:I

    .line 106
    .line 107
    if-ge v9, v3, :cond_4

    .line 108
    .line 109
    const/4 v8, 0x1

    .line 110
    :cond_4
    invoke-virtual {p0, v10, v2, v8}, LC3/a;->V5(IIZ)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-nez v2, :cond_5

    .line 115
    .line 116
    iput v7, p0, LC3/b;->mb:I

    .line 117
    .line 118
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 119
    .line 120
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 121
    .line 122
    return-object v0

    .line 123
    :cond_5
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 124
    .line 125
    invoke-virtual {v2}, LF3/n;->u()[C

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    iget-object v3, p0, Lx3/b;->I4:LF3/n;

    .line 130
    .line 131
    invoke-virtual {v3}, LF3/n;->w()I

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    iget v4, p0, Lx3/b;->x2:I

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_6
    if-eq v11, v6, :cond_c

    .line 139
    .line 140
    const/4 v6, 0x2

    .line 141
    if-eq v11, v6, :cond_b

    .line 142
    .line 143
    const/4 v6, 0x3

    .line 144
    if-eq v11, v6, :cond_a

    .line 145
    .line 146
    const/4 v6, 0x4

    .line 147
    if-eq v11, v6, :cond_8

    .line 148
    .line 149
    const/16 v4, 0x20

    .line 150
    .line 151
    if-ge v10, v4, :cond_7

    .line 152
    .line 153
    const-string v4, "string value"

    .line 154
    .line 155
    invoke-virtual {p0, v10, v4}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_7
    invoke-virtual {p0, v10}, LC3/b;->H5(I)V

    .line 160
    .line 161
    .line 162
    :goto_2
    move v4, v9

    .line 163
    goto :goto_4

    .line 164
    :cond_8
    iget-object v6, p0, LC3/a;->pc:[B

    .line 165
    .line 166
    add-int/lit8 v7, v4, 0x2

    .line 167
    .line 168
    aget-byte v9, v6, v9

    .line 169
    .line 170
    add-int/lit8 v11, v4, 0x3

    .line 171
    .line 172
    aget-byte v7, v6, v7

    .line 173
    .line 174
    add-int/lit8 v4, v4, 0x4

    .line 175
    .line 176
    aget-byte v6, v6, v11

    .line 177
    .line 178
    invoke-virtual {p0, v10, v9, v7, v6}, LC3/a;->a6(IIII)I

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    add-int/lit8 v7, v3, 0x1

    .line 183
    .line 184
    shr-int/lit8 v9, v6, 0xa

    .line 185
    .line 186
    const v10, 0xd800

    .line 187
    .line 188
    .line 189
    or-int/2addr v9, v10

    .line 190
    int-to-char v9, v9

    .line 191
    aput-char v9, v2, v3

    .line 192
    .line 193
    array-length v3, v2

    .line 194
    if-lt v7, v3, :cond_9

    .line 195
    .line 196
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 197
    .line 198
    invoke-virtual {v2}, LF3/n;->s()[C

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    const/4 v3, 0x0

    .line 203
    goto :goto_3

    .line 204
    :cond_9
    move v3, v7

    .line 205
    :goto_3
    and-int/lit16 v6, v6, 0x3ff

    .line 206
    .line 207
    const v7, 0xdc00

    .line 208
    .line 209
    .line 210
    or-int v10, v6, v7

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_a
    iget-object v6, p0, LC3/a;->pc:[B

    .line 214
    .line 215
    add-int/lit8 v7, v4, 0x2

    .line 216
    .line 217
    aget-byte v9, v6, v9

    .line 218
    .line 219
    add-int/lit8 v4, v4, 0x3

    .line 220
    .line 221
    aget-byte v6, v6, v7

    .line 222
    .line 223
    invoke-virtual {p0, v10, v9, v6}, LC3/a;->Z5(III)I

    .line 224
    .line 225
    .line 226
    move-result v10

    .line 227
    goto :goto_4

    .line 228
    :cond_b
    iget-object v6, p0, LC3/a;->pc:[B

    .line 229
    .line 230
    add-int/lit8 v4, v4, 0x2

    .line 231
    .line 232
    aget-byte v6, v6, v9

    .line 233
    .line 234
    invoke-virtual {p0, v10, v6}, LC3/a;->Y5(II)I

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    goto :goto_4

    .line 239
    :cond_c
    iput v9, p0, Lx3/b;->x2:I

    .line 240
    .line 241
    invoke-virtual {p0}, LC3/a;->T5()I

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    iget v4, p0, Lx3/b;->x2:I

    .line 246
    .line 247
    :goto_4
    array-length v6, v2

    .line 248
    if-lt v3, v6, :cond_d

    .line 249
    .line 250
    iget-object v2, p0, Lx3/b;->I4:LF3/n;

    .line 251
    .line 252
    invoke-virtual {v2}, LF3/n;->s()[C

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    goto :goto_5

    .line 257
    :cond_d
    move v8, v3

    .line 258
    :goto_5
    add-int/lit8 v3, v8, 0x1

    .line 259
    .line 260
    int-to-char v6, v10

    .line 261
    aput-char v6, v2, v8

    .line 262
    .line 263
    goto/16 :goto_0

    .line 264
    .line 265
    :cond_e
    add-int/lit8 v4, v3, 0x1

    .line 266
    .line 267
    int-to-char v10, v10

    .line 268
    aput-char v10, v2, v3

    .line 269
    .line 270
    move v3, v4

    .line 271
    move v4, v9

    .line 272
    goto/16 :goto_1
.end method

.method public final w6()Lcom/fasterxml/jackson/core/p;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LC3/b;->lb:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_9

    .line 5
    .line 6
    const/4 v2, 0x4

    .line 7
    if-eq v0, v2, :cond_8

    .line 8
    .line 9
    const/4 v2, 0x5

    .line 10
    if-eq v0, v2, :cond_7

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    packed-switch v0, :pswitch_data_1

    .line 16
    .line 17
    .line 18
    packed-switch v0, :pswitch_data_2

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    packed-switch v0, :pswitch_data_3

    .line 23
    .line 24
    .line 25
    const/16 v3, 0x2d

    .line 26
    .line 27
    packed-switch v0, :pswitch_data_4

    .line 28
    .line 29
    .line 30
    packed-switch v0, :pswitch_data_5

    .line 31
    .line 32
    .line 33
    invoke-static {}, LF3/p;->f()V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    return-object v0

    .line 38
    :pswitch_0
    iget v0, p0, LC3/b;->fb:I

    .line 39
    .line 40
    invoke-virtual {p0, v0}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :pswitch_1
    iget v0, p0, LC3/b;->fb:I

    .line 46
    .line 47
    invoke-virtual {p0, v0}, LC3/a;->g6(I)Lcom/fasterxml/jackson/core/p;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    return-object v0

    .line 52
    :pswitch_2
    iget v0, p0, LC3/b;->fb:I

    .line 53
    .line 54
    invoke-virtual {p0, v0, v2}, LC3/a;->f6(IZ)Lcom/fasterxml/jackson/core/p;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    return-object v0

    .line 59
    :pswitch_3
    iget v0, p0, LC3/b;->fb:I

    .line 60
    .line 61
    invoke-virtual {p0, v0, v1}, LC3/a;->f6(IZ)Lcom/fasterxml/jackson/core/p;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0

    .line 66
    :pswitch_4
    iget v0, p0, LC3/b;->fb:I

    .line 67
    .line 68
    invoke-virtual {p0, v0}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0

    .line 73
    :pswitch_5
    invoke-virtual {p0}, LC3/a;->h6()Lcom/fasterxml/jackson/core/p;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0

    .line 78
    :pswitch_6
    invoke-virtual {p0}, LC3/a;->d6()Lcom/fasterxml/jackson/core/p;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0

    .line 83
    :pswitch_7
    iget v0, p0, LC3/b;->fb:I

    .line 84
    .line 85
    iget v1, p0, LC3/b;->gb:I

    .line 86
    .line 87
    iget-object v2, p0, LC3/a;->pc:[B

    .line 88
    .line 89
    iget v4, p0, Lx3/b;->x2:I

    .line 90
    .line 91
    add-int/lit8 v5, v4, 0x1

    .line 92
    .line 93
    iput v5, p0, Lx3/b;->x2:I

    .line 94
    .line 95
    aget-byte v2, v2, v4

    .line 96
    .line 97
    invoke-virtual {p0, v0, v1, v2}, LC3/a;->X5(III)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_0

    .line 102
    .line 103
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_0
    iget v0, p0, LC3/b;->mb:I

    .line 107
    .line 108
    if-ne v0, v3, :cond_1

    .line 109
    .line 110
    invoke-virtual {p0}, LC3/a;->d6()Lcom/fasterxml/jackson/core/p;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    return-object v0

    .line 115
    :cond_1
    invoke-virtual {p0}, LC3/a;->v6()Lcom/fasterxml/jackson/core/p;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    return-object v0

    .line 120
    :pswitch_8
    iget v0, p0, LC3/b;->fb:I

    .line 121
    .line 122
    iget v1, p0, LC3/b;->gb:I

    .line 123
    .line 124
    iget-object v2, p0, LC3/a;->pc:[B

    .line 125
    .line 126
    iget v4, p0, Lx3/b;->x2:I

    .line 127
    .line 128
    add-int/lit8 v5, v4, 0x1

    .line 129
    .line 130
    iput v5, p0, Lx3/b;->x2:I

    .line 131
    .line 132
    aget-byte v2, v2, v4

    .line 133
    .line 134
    invoke-virtual {p0, v0, v1, v2}, LC3/a;->W5(III)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_2

    .line 139
    .line 140
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 141
    .line 142
    return-object v0

    .line 143
    :cond_2
    iget v0, p0, LC3/b;->mb:I

    .line 144
    .line 145
    if-ne v0, v3, :cond_3

    .line 146
    .line 147
    invoke-virtual {p0}, LC3/a;->d6()Lcom/fasterxml/jackson/core/p;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    return-object v0

    .line 152
    :cond_3
    invoke-virtual {p0}, LC3/a;->v6()Lcom/fasterxml/jackson/core/p;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    return-object v0

    .line 157
    :pswitch_9
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 158
    .line 159
    iget v1, p0, LC3/b;->fb:I

    .line 160
    .line 161
    iget-object v2, p0, LC3/a;->pc:[B

    .line 162
    .line 163
    iget v4, p0, Lx3/b;->x2:I

    .line 164
    .line 165
    add-int/lit8 v5, v4, 0x1

    .line 166
    .line 167
    iput v5, p0, Lx3/b;->x2:I

    .line 168
    .line 169
    aget-byte v2, v2, v4

    .line 170
    .line 171
    invoke-virtual {p0, v1, v2}, LC3/a;->Y5(II)I

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    int-to-char v1, v1

    .line 176
    invoke-virtual {v0, v1}, LF3/n;->a(C)V

    .line 177
    .line 178
    .line 179
    iget v0, p0, LC3/b;->mb:I

    .line 180
    .line 181
    if-ne v0, v3, :cond_4

    .line 182
    .line 183
    invoke-virtual {p0}, LC3/a;->d6()Lcom/fasterxml/jackson/core/p;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    return-object v0

    .line 188
    :cond_4
    invoke-virtual {p0}, LC3/a;->v6()Lcom/fasterxml/jackson/core/p;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    return-object v0

    .line 193
    :pswitch_a
    iget v0, p0, LC3/b;->hb:I

    .line 194
    .line 195
    iget v1, p0, LC3/b;->ib:I

    .line 196
    .line 197
    invoke-virtual {p0, v0, v1}, LC3/a;->U5(II)I

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-gez v0, :cond_5

    .line 202
    .line 203
    sget-object v0, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 204
    .line 205
    return-object v0

    .line 206
    :cond_5
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 207
    .line 208
    int-to-char v0, v0

    .line 209
    invoke-virtual {v1, v0}, LF3/n;->a(C)V

    .line 210
    .line 211
    .line 212
    iget v0, p0, LC3/b;->mb:I

    .line 213
    .line 214
    if-ne v0, v3, :cond_6

    .line 215
    .line 216
    invoke-virtual {p0}, LC3/a;->d6()Lcom/fasterxml/jackson/core/p;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    return-object v0

    .line 221
    :cond_6
    invoke-virtual {p0}, LC3/a;->v6()Lcom/fasterxml/jackson/core/p;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    return-object v0

    .line 226
    :pswitch_b
    invoke-virtual {p0}, LC3/a;->v6()Lcom/fasterxml/jackson/core/p;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    return-object v0

    .line 231
    :pswitch_c
    iget-object v0, p0, LC3/a;->pc:[B

    .line 232
    .line 233
    iget v1, p0, Lx3/b;->x2:I

    .line 234
    .line 235
    add-int/lit8 v3, v1, 0x1

    .line 236
    .line 237
    iput v3, p0, Lx3/b;->x2:I

    .line 238
    .line 239
    aget-byte v0, v0, v1

    .line 240
    .line 241
    and-int/lit16 v0, v0, 0xff

    .line 242
    .line 243
    invoke-virtual {p0, v2, v0}, LC3/a;->k6(ZI)Lcom/fasterxml/jackson/core/p;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    return-object v0

    .line 248
    :pswitch_d
    iget-object v0, p0, LC3/a;->pc:[B

    .line 249
    .line 250
    iget v2, p0, Lx3/b;->x2:I

    .line 251
    .line 252
    add-int/lit8 v3, v2, 0x1

    .line 253
    .line 254
    iput v3, p0, Lx3/b;->x2:I

    .line 255
    .line 256
    aget-byte v0, v0, v2

    .line 257
    .line 258
    and-int/lit16 v0, v0, 0xff

    .line 259
    .line 260
    invoke-virtual {p0, v1, v0}, LC3/a;->k6(ZI)Lcom/fasterxml/jackson/core/p;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    return-object v0

    .line 265
    :pswitch_e
    invoke-virtual {p0}, LC3/a;->l6()Lcom/fasterxml/jackson/core/p;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    return-object v0

    .line 270
    :pswitch_f
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 271
    .line 272
    invoke-virtual {v0}, LF3/n;->u()[C

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 277
    .line 278
    invoke-virtual {v1}, LF3/n;->w()I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    invoke-virtual {p0, v0, v1}, LC3/a;->r6([CI)Lcom/fasterxml/jackson/core/p;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    return-object v0

    .line 287
    :pswitch_10
    invoke-virtual {p0}, LC3/a;->s6()Lcom/fasterxml/jackson/core/p;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    return-object v0

    .line 292
    :pswitch_11
    invoke-virtual {p0}, LC3/a;->t6()Lcom/fasterxml/jackson/core/p;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    return-object v0

    .line 297
    :pswitch_12
    iget-object v0, p0, LC3/a;->pc:[B

    .line 298
    .line 299
    iget v1, p0, Lx3/b;->x2:I

    .line 300
    .line 301
    add-int/lit8 v2, v1, 0x1

    .line 302
    .line 303
    iput v2, p0, Lx3/b;->x2:I

    .line 304
    .line 305
    aget-byte v0, v0, v1

    .line 306
    .line 307
    and-int/lit16 v0, v0, 0xff

    .line 308
    .line 309
    invoke-virtual {p0, v0}, LC3/a;->u6(I)Lcom/fasterxml/jackson/core/p;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    return-object v0

    .line 314
    :pswitch_13
    iget v0, p0, LC3/b;->ob:I

    .line 315
    .line 316
    iget v1, p0, LC3/b;->fb:I

    .line 317
    .line 318
    invoke-virtual {p0, v0, v1}, LC3/a;->p6(II)Lcom/fasterxml/jackson/core/p;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    return-object v0

    .line 323
    :pswitch_14
    iget v0, p0, LC3/b;->fb:I

    .line 324
    .line 325
    sget-object v1, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 326
    .line 327
    const-string v2, "false"

    .line 328
    .line 329
    invoke-virtual {p0, v2, v0, v1}, LC3/a;->n6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    return-object v0

    .line 334
    :pswitch_15
    iget v0, p0, LC3/b;->fb:I

    .line 335
    .line 336
    sget-object v1, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 337
    .line 338
    const-string v2, "true"

    .line 339
    .line 340
    invoke-virtual {p0, v2, v0, v1}, LC3/a;->n6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    return-object v0

    .line 345
    :pswitch_16
    iget v0, p0, LC3/b;->fb:I

    .line 346
    .line 347
    sget-object v1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 348
    .line 349
    const-string v2, "null"

    .line 350
    .line 351
    invoke-virtual {p0, v2, v0, v1}, LC3/a;->n6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    return-object v0

    .line 356
    :pswitch_17
    iget-object v0, p0, LC3/a;->pc:[B

    .line 357
    .line 358
    iget v1, p0, Lx3/b;->x2:I

    .line 359
    .line 360
    add-int/lit8 v2, v1, 0x1

    .line 361
    .line 362
    iput v2, p0, Lx3/b;->x2:I

    .line 363
    .line 364
    aget-byte v0, v0, v1

    .line 365
    .line 366
    and-int/lit16 v0, v0, 0xff

    .line 367
    .line 368
    invoke-virtual {p0, v0}, LC3/a;->V6(I)Lcom/fasterxml/jackson/core/p;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    return-object v0

    .line 373
    :pswitch_18
    iget-object v0, p0, LC3/a;->pc:[B

    .line 374
    .line 375
    iget v1, p0, Lx3/b;->x2:I

    .line 376
    .line 377
    add-int/lit8 v2, v1, 0x1

    .line 378
    .line 379
    iput v2, p0, Lx3/b;->x2:I

    .line 380
    .line 381
    aget-byte v0, v0, v1

    .line 382
    .line 383
    and-int/lit16 v0, v0, 0xff

    .line 384
    .line 385
    invoke-virtual {p0, v0}, LC3/a;->W6(I)Lcom/fasterxml/jackson/core/p;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    return-object v0

    .line 390
    :pswitch_19
    iget-object v0, p0, LC3/a;->pc:[B

    .line 391
    .line 392
    iget v1, p0, Lx3/b;->x2:I

    .line 393
    .line 394
    add-int/lit8 v2, v1, 0x1

    .line 395
    .line 396
    iput v2, p0, Lx3/b;->x2:I

    .line 397
    .line 398
    aget-byte v0, v0, v1

    .line 399
    .line 400
    and-int/lit16 v0, v0, 0xff

    .line 401
    .line 402
    invoke-virtual {p0, v0}, LC3/a;->X6(I)Lcom/fasterxml/jackson/core/p;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    return-object v0

    .line 407
    :pswitch_1a
    iget-object v0, p0, LC3/a;->pc:[B

    .line 408
    .line 409
    iget v1, p0, Lx3/b;->x2:I

    .line 410
    .line 411
    add-int/lit8 v2, v1, 0x1

    .line 412
    .line 413
    iput v2, p0, Lx3/b;->x2:I

    .line 414
    .line 415
    aget-byte v0, v0, v1

    .line 416
    .line 417
    and-int/lit16 v0, v0, 0xff

    .line 418
    .line 419
    invoke-virtual {p0, v0}, LC3/a;->U6(I)Lcom/fasterxml/jackson/core/p;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    return-object v0

    .line 424
    :pswitch_1b
    iget v0, p0, LC3/b;->db:I

    .line 425
    .line 426
    iget v1, p0, LC3/b;->fb:I

    .line 427
    .line 428
    iget v2, p0, LC3/b;->gb:I

    .line 429
    .line 430
    invoke-virtual {p0, v0, v1, v2}, LC3/a;->y6(III)Lcom/fasterxml/jackson/core/p;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    return-object v0

    .line 435
    :pswitch_1c
    iget v0, p0, LC3/b;->db:I

    .line 436
    .line 437
    iget v1, p0, LC3/b;->fb:I

    .line 438
    .line 439
    iget v2, p0, LC3/b;->gb:I

    .line 440
    .line 441
    invoke-virtual {p0, v0, v1, v2}, LC3/a;->c6(III)Lcom/fasterxml/jackson/core/p;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    return-object v0

    .line 446
    :pswitch_1d
    invoke-virtual {p0}, LC3/a;->j6()Lcom/fasterxml/jackson/core/p;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    return-object v0

    .line 451
    :pswitch_1e
    iget v0, p0, LC3/b;->db:I

    .line 452
    .line 453
    iget v1, p0, LC3/b;->fb:I

    .line 454
    .line 455
    iget v2, p0, LC3/b;->gb:I

    .line 456
    .line 457
    invoke-virtual {p0, v0, v1, v2}, LC3/a;->A6(III)Lcom/fasterxml/jackson/core/p;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    return-object v0

    .line 462
    :cond_7
    iget-object v0, p0, LC3/a;->pc:[B

    .line 463
    .line 464
    iget v1, p0, Lx3/b;->x2:I

    .line 465
    .line 466
    add-int/lit8 v2, v1, 0x1

    .line 467
    .line 468
    iput v2, p0, Lx3/b;->x2:I

    .line 469
    .line 470
    aget-byte v0, v0, v1

    .line 471
    .line 472
    and-int/lit16 v0, v0, 0xff

    .line 473
    .line 474
    invoke-virtual {p0, v0}, LC3/a;->K6(I)Lcom/fasterxml/jackson/core/p;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    return-object v0

    .line 479
    :cond_8
    iget-object v0, p0, LC3/a;->pc:[B

    .line 480
    .line 481
    iget v1, p0, Lx3/b;->x2:I

    .line 482
    .line 483
    add-int/lit8 v2, v1, 0x1

    .line 484
    .line 485
    iput v2, p0, Lx3/b;->x2:I

    .line 486
    .line 487
    aget-byte v0, v0, v1

    .line 488
    .line 489
    and-int/lit16 v0, v0, 0xff

    .line 490
    .line 491
    invoke-virtual {p0, v0}, LC3/a;->J6(I)Lcom/fasterxml/jackson/core/p;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    return-object v0

    .line 496
    :cond_9
    iget v0, p0, LC3/b;->fb:I

    .line 497
    .line 498
    invoke-virtual {p0, v0}, LC3/a;->e6(I)Lcom/fasterxml/jackson/core/p;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    return-object v0

    .line 503
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
    .end packed-switch

    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    :pswitch_data_1
    .packed-switch 0xc
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
    .end packed-switch

    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    :pswitch_data_2
    .packed-switch 0x17
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
    .end packed-switch

    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    :pswitch_data_3
    .packed-switch 0x1e
        :pswitch_e
        :pswitch_d
        :pswitch_c
    .end packed-switch

    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    :pswitch_data_4
    .packed-switch 0x28
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    :pswitch_data_5
    .packed-switch 0x32
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x6()Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    iget v1, p0, LC3/b;->lb:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    if-eq v1, v2, :cond_3

    .line 7
    .line 8
    const/16 v2, 0xc

    .line 9
    .line 10
    if-eq v1, v2, :cond_2

    .line 11
    .line 12
    const/16 v2, 0x32

    .line 13
    .line 14
    if-eq v1, v2, :cond_1

    .line 15
    .line 16
    packed-switch v1, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    packed-switch v1, :pswitch_data_1

    .line 21
    .line 22
    .line 23
    packed-switch v1, :pswitch_data_2

    .line 24
    .line 25
    .line 26
    packed-switch v1, :pswitch_data_3

    .line 27
    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, ": was expecting rest of token (internal state: "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget v2, p0, LC3/b;->lb:I

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ")"

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    invoke-virtual {p0, v1, v2}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :pswitch_0
    const-string v0, ": was expecting fraction after exponent marker"

    .line 60
    .line 61
    sget-object v1, Lcom/fasterxml/jackson/core/p;->s:Lcom/fasterxml/jackson/core/p;

    .line 62
    .line 63
    invoke-virtual {p0, v0, v1}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 64
    .line 65
    .line 66
    :pswitch_1
    const-string v0, ": was expecting closing \'*/\' for comment"

    .line 67
    .line 68
    sget-object v1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    invoke-virtual {p0, v0, v1}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 71
    .line 72
    .line 73
    :pswitch_2
    invoke-virtual {p0}, LC3/b;->z5()Lcom/fasterxml/jackson/core/p;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0

    .line 78
    :pswitch_3
    iput v2, p0, Lx3/b;->ab:I

    .line 79
    .line 80
    :pswitch_4
    sget-object v0, Lcom/fasterxml/jackson/core/p;->s:Lcom/fasterxml/jackson/core/p;

    .line 81
    .line 82
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :pswitch_5
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 88
    .line 89
    invoke-virtual {v0}, LF3/n;->w()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iget-boolean v1, p0, Lx3/b;->Xa:Z

    .line 94
    .line 95
    if-eqz v1, :cond_0

    .line 96
    .line 97
    add-int/lit8 v0, v0, -0x1

    .line 98
    .line 99
    :cond_0
    iput v0, p0, Lx3/b;->Ya:I

    .line 100
    .line 101
    sget-object v0, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 102
    .line 103
    invoke-virtual {p0, v0}, LC3/b;->O5(Lcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    return-object v0

    .line 108
    :pswitch_6
    const-string v0, "0"

    .line 109
    .line 110
    invoke-virtual {p0, v2, v0}, LC3/b;->P5(ILjava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    return-object v0

    .line 115
    :pswitch_7
    iget v0, p0, LC3/b;->ob:I

    .line 116
    .line 117
    iget v1, p0, LC3/b;->fb:I

    .line 118
    .line 119
    invoke-virtual {p0, v0, v1}, LC3/a;->q6(II)Lcom/fasterxml/jackson/core/p;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    return-object v0

    .line 124
    :pswitch_8
    iget v0, p0, LC3/b;->fb:I

    .line 125
    .line 126
    sget-object v1, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 127
    .line 128
    const-string v2, "false"

    .line 129
    .line 130
    invoke-virtual {p0, v2, v0, v1}, LC3/a;->o6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0

    .line 135
    :pswitch_9
    iget v0, p0, LC3/b;->fb:I

    .line 136
    .line 137
    sget-object v1, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 138
    .line 139
    const-string v2, "true"

    .line 140
    .line 141
    invoke-virtual {p0, v2, v0, v1}, LC3/a;->o6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0

    .line 146
    :pswitch_a
    iget v0, p0, LC3/b;->fb:I

    .line 147
    .line 148
    sget-object v1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 149
    .line 150
    const-string v2, "null"

    .line 151
    .line 152
    invoke-virtual {p0, v2, v0, v1}, LC3/a;->o6(Ljava/lang/String;ILcom/fasterxml/jackson/core/p;)Lcom/fasterxml/jackson/core/p;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    return-object v0

    .line 157
    :cond_1
    invoke-virtual {p0}, LC3/a;->i6()Lcom/fasterxml/jackson/core/p;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    return-object v0

    .line 162
    :cond_2
    invoke-virtual {p0}, LC3/b;->z5()Lcom/fasterxml/jackson/core/p;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    return-object v0

    .line 167
    :cond_3
    invoke-virtual {p0}, LC3/b;->z5()Lcom/fasterxml/jackson/core/p;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    return-object v0

    .line 172
    nop

    .line 173
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    :pswitch_data_1
    .packed-switch 0x18
        :pswitch_6
        :pswitch_6
        :pswitch_5
    .end packed-switch

    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    :pswitch_data_2
    .packed-switch 0x1e
        :pswitch_3
        :pswitch_0
        :pswitch_4
    .end packed-switch

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    :pswitch_data_3
    .packed-switch 0x34
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

.method public final y6(III)Lcom/fasterxml/jackson/core/p;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC3/b;->cb:[I

    .line 2
    .line 3
    invoke-static {}, LA3/a;->l()[I

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    :goto_0
    iget v2, p0, Lx3/b;->x2:I

    .line 8
    .line 9
    iget v3, p0, Lx3/b;->y2:I

    .line 10
    .line 11
    if-lt v2, v3, :cond_0

    .line 12
    .line 13
    iput p1, p0, LC3/b;->db:I

    .line 14
    .line 15
    iput p2, p0, LC3/b;->fb:I

    .line 16
    .line 17
    iput p3, p0, LC3/b;->gb:I

    .line 18
    .line 19
    const/16 p1, 0xa

    .line 20
    .line 21
    iput p1, p0, LC3/b;->lb:I

    .line 22
    .line 23
    sget-object p1, Lcom/fasterxml/jackson/core/p;->j:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_0
    iget-object v3, p0, LC3/a;->pc:[B

    .line 29
    .line 30
    aget-byte v3, v3, v2

    .line 31
    .line 32
    and-int/lit16 v3, v3, 0xff

    .line 33
    .line 34
    aget v4, v1, v3

    .line 35
    .line 36
    if-eqz v4, :cond_4

    .line 37
    .line 38
    if-lez p3, :cond_2

    .line 39
    .line 40
    array-length v1, v0

    .line 41
    if-lt p1, v1, :cond_1

    .line 42
    .line 43
    array-length v1, v0

    .line 44
    invoke-static {v0, v1}, Lx3/b;->n5([II)[I

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, LC3/b;->cb:[I

    .line 49
    .line 50
    :cond_1
    add-int/lit8 v1, p1, 0x1

    .line 51
    .line 52
    aput p2, v0, p1

    .line 53
    .line 54
    move p1, v1

    .line 55
    :cond_2
    iget-object p2, p0, LC3/b;->bb:LD3/a;

    .line 56
    .line 57
    invoke-virtual {p2, v0, p1}, LD3/a;->K([II)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    if-nez p2, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0, v0, p1, p3}, LC3/b;->w5([III)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :cond_3
    invoke-virtual {p0, p2}, LC3/b;->A5(Ljava/lang/String;)Lcom/fasterxml/jackson/core/p;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 73
    .line 74
    iput v2, p0, Lx3/b;->x2:I

    .line 75
    .line 76
    const/4 v2, 0x4

    .line 77
    if-ge p3, v2, :cond_5

    .line 78
    .line 79
    add-int/lit8 p3, p3, 0x1

    .line 80
    .line 81
    shl-int/lit8 p2, p2, 0x8

    .line 82
    .line 83
    or-int/2addr p2, v3

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    array-length p3, v0

    .line 86
    if-lt p1, p3, :cond_6

    .line 87
    .line 88
    array-length p3, v0

    .line 89
    invoke-static {v0, p3}, Lx3/b;->n5([II)[I

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, LC3/b;->cb:[I

    .line 94
    .line 95
    :cond_6
    add-int/lit8 p3, p1, 0x1

    .line 96
    .line 97
    aput p2, v0, p1

    .line 98
    .line 99
    const/4 p1, 0x1

    .line 100
    move p1, p3

    .line 101
    move p2, v3

    .line 102
    const/4 p3, 0x1

    .line 103
    goto :goto_0
.end method

.method public final z6(I)Lcom/fasterxml/jackson/core/p;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x23

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq p1, v0, :cond_3

    .line 6
    .line 7
    const/16 v0, 0x27

    .line 8
    .line 9
    if-eq p1, v0, :cond_2

    .line 10
    .line 11
    const/16 v0, 0x2f

    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x5d

    .line 16
    .line 17
    if-eq p1, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, LC3/b;->x5()Lcom/fasterxml/jackson/core/p;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    invoke-virtual {p0, v1}, LC3/a;->Q6(I)Lcom/fasterxml/jackson/core/p;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_2
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 31
    .line 32
    sget v1, LC3/a;->uc:I

    .line 33
    .line 34
    and-int/2addr v0, v1

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {p0, v2, v2, v2}, LC3/a;->c6(III)Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_3
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 43
    .line 44
    sget v3, LC3/a;->xc:I

    .line 45
    .line 46
    and-int/2addr v0, v3

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-virtual {p0, v1}, LC3/a;->m6(I)Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_4
    :goto_0
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 55
    .line 56
    sget v1, LC3/a;->vc:I

    .line 57
    .line 58
    and-int/2addr v0, v1

    .line 59
    if-nez v0, :cond_5

    .line 60
    .line 61
    int-to-char v0, p1

    .line 62
    const-string v1, "was expecting double-quote to start field name"

    .line 63
    .line 64
    invoke-virtual {p0, v0, v1}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_5
    invoke-static {}, LA3/a;->l()[I

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    aget v0, v0, p1

    .line 72
    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    const-string v0, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name"

    .line 76
    .line 77
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_6
    const/4 v0, 0x1

    .line 81
    invoke-virtual {p0, v2, p1, v0}, LC3/a;->y6(III)Lcom/fasterxml/jackson/core/p;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    return-object p1
.end method
