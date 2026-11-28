.class public final synthetic LU3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU3/n$g$a;


# instance fields
.field public final synthetic a:LU3/n$d;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:[I

.field public final synthetic d:Landroid/graphics/Point;


# direct methods
.method public synthetic constructor <init>(LU3/n$d;Ljava/lang/String;[ILandroid/graphics/Point;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU3/h;->a:LU3/n$d;

    .line 5
    .line 6
    iput-object p2, p0, LU3/h;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LU3/h;->c:[I

    .line 9
    .line 10
    iput-object p4, p0, LU3/h;->d:Landroid/graphics/Point;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(ILz3/N;[I)LUf/l0;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    iget-object v1, v0, LU3/h;->c:[I

    .line 6
    .line 7
    aget v8, v1, p1

    .line 8
    .line 9
    iget-object v5, v0, LU3/h;->a:LU3/n$d;

    .line 10
    .line 11
    iget-object v1, v0, LU3/h;->d:Landroid/graphics/Point;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget v2, v1, Landroid/graphics/Point;->x:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget v2, v5, Lz3/P;->i:I

    .line 19
    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget v1, v1, Landroid/graphics/Point;->y:I

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget v1, v5, Lz3/P;->j:I

    .line 26
    .line 27
    :goto_1
    iget-boolean v4, v5, Lz3/P;->l:Z

    .line 28
    .line 29
    const v11, 0x7fffffff

    .line 30
    .line 31
    .line 32
    if-eq v2, v11, :cond_9

    .line 33
    .line 34
    if-ne v1, v11, :cond_2

    .line 35
    .line 36
    goto/16 :goto_7

    .line 37
    .line 38
    :cond_2
    move v7, v11

    .line 39
    const/4 v6, 0x0

    .line 40
    :goto_2
    iget v9, v3, Lz3/N;->a:I

    .line 41
    .line 42
    if-ge v6, v9, :cond_8

    .line 43
    .line 44
    iget-object v9, v3, Lz3/N;->d:[Lz3/r;

    .line 45
    .line 46
    aget-object v9, v9, v6

    .line 47
    .line 48
    iget v13, v9, Lz3/r;->v:I

    .line 49
    .line 50
    if-lez v13, :cond_7

    .line 51
    .line 52
    iget v14, v9, Lz3/r;->w:I

    .line 53
    .line 54
    if-lez v14, :cond_7

    .line 55
    .line 56
    if-eqz v4, :cond_5

    .line 57
    .line 58
    if-le v13, v14, :cond_3

    .line 59
    .line 60
    const/4 v15, 0x1

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/4 v15, 0x0

    .line 63
    :goto_3
    if-le v2, v1, :cond_4

    .line 64
    .line 65
    const/4 v10, 0x1

    .line 66
    goto :goto_4

    .line 67
    :cond_4
    const/4 v10, 0x0

    .line 68
    :goto_4
    if-eq v15, v10, :cond_5

    .line 69
    .line 70
    move v15, v1

    .line 71
    move v10, v2

    .line 72
    goto :goto_5

    .line 73
    :cond_5
    move v10, v1

    .line 74
    move v15, v2

    .line 75
    :goto_5
    mul-int v12, v13, v10

    .line 76
    .line 77
    mul-int v11, v14, v15

    .line 78
    .line 79
    if-lt v12, v11, :cond_6

    .line 80
    .line 81
    new-instance v10, Landroid/graphics/Point;

    .line 82
    .line 83
    invoke-static {v11, v13}, LC3/d0;->g(II)I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    invoke-direct {v10, v15, v11}, Landroid/graphics/Point;-><init>(II)V

    .line 88
    .line 89
    .line 90
    goto :goto_6

    .line 91
    :cond_6
    new-instance v11, Landroid/graphics/Point;

    .line 92
    .line 93
    invoke-static {v12, v14}, LC3/d0;->g(II)I

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    invoke-direct {v11, v12, v10}, Landroid/graphics/Point;-><init>(II)V

    .line 98
    .line 99
    .line 100
    move-object v10, v11

    .line 101
    :goto_6
    iget v9, v9, Lz3/r;->v:I

    .line 102
    .line 103
    mul-int v11, v9, v14

    .line 104
    .line 105
    iget v12, v10, Landroid/graphics/Point;->x:I

    .line 106
    .line 107
    int-to-float v12, v12

    .line 108
    const v13, 0x3f7ae148    # 0.98f

    .line 109
    .line 110
    .line 111
    mul-float/2addr v12, v13

    .line 112
    float-to-int v12, v12

    .line 113
    if-lt v9, v12, :cond_7

    .line 114
    .line 115
    iget v9, v10, Landroid/graphics/Point;->y:I

    .line 116
    .line 117
    int-to-float v9, v9

    .line 118
    mul-float/2addr v9, v13

    .line 119
    float-to-int v9, v9

    .line 120
    if-lt v14, v9, :cond_7

    .line 121
    .line 122
    if-ge v11, v7, :cond_7

    .line 123
    .line 124
    move v7, v11

    .line 125
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 126
    .line 127
    const v11, 0x7fffffff

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_8
    move v10, v7

    .line 132
    goto :goto_8

    .line 133
    :cond_9
    :goto_7
    const v10, 0x7fffffff

    .line 134
    .line 135
    .line 136
    :goto_8
    new-instance v11, LUf/E$a;

    .line 137
    .line 138
    invoke-direct {v11}, LUf/E$a;-><init>()V

    .line 139
    .line 140
    .line 141
    new-instance v1, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    const-string v2, "VideoTrackInfo createForTrackGroup() trackGroup.length: "

    .line 144
    .line 145
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    iget v2, v3, Lz3/N;->a:I

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    const/4 v4, 0x0

    .line 161
    :goto_9
    iget v1, v3, Lz3/N;->a:I

    .line 162
    .line 163
    if-ge v4, v1, :cond_e

    .line 164
    .line 165
    iget-object v1, v3, Lz3/N;->d:[Lz3/r;

    .line 166
    .line 167
    aget-object v1, v1, v4

    .line 168
    .line 169
    iget v2, v1, Lz3/r;->v:I

    .line 170
    .line 171
    const/4 v6, -0x1

    .line 172
    if-eq v2, v6, :cond_b

    .line 173
    .line 174
    iget v1, v1, Lz3/r;->w:I

    .line 175
    .line 176
    if-ne v1, v6, :cond_a

    .line 177
    .line 178
    goto :goto_b

    .line 179
    :cond_a
    mul-int/2addr v2, v1

    .line 180
    :goto_a
    const v12, 0x7fffffff

    .line 181
    .line 182
    .line 183
    goto :goto_c

    .line 184
    :cond_b
    :goto_b
    move v2, v6

    .line 185
    goto :goto_a

    .line 186
    :goto_c
    if-eq v10, v12, :cond_d

    .line 187
    .line 188
    if-eq v2, v6, :cond_c

    .line 189
    .line 190
    if-gt v2, v10, :cond_c

    .line 191
    .line 192
    goto :goto_d

    .line 193
    :cond_c
    const/4 v9, 0x0

    .line 194
    goto :goto_e

    .line 195
    :cond_d
    :goto_d
    const/4 v9, 0x1

    .line 196
    :goto_e
    new-instance v1, LU3/n$h;

    .line 197
    .line 198
    aget v6, p3, v4

    .line 199
    .line 200
    iget-object v7, v0, LU3/h;->b:Ljava/lang/String;

    .line 201
    .line 202
    move/from16 v2, p1

    .line 203
    .line 204
    invoke-direct/range {v1 .. v9}, LU3/n$h;-><init>(ILz3/N;ILU3/n$d;ILjava/lang/String;IZ)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v11, v1}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    add-int/lit8 v4, v4, 0x1

    .line 211
    .line 212
    move-object/from16 v3, p2

    .line 213
    .line 214
    goto :goto_9

    .line 215
    :cond_e
    invoke-virtual {v11}, LUf/E$a;->g()LUf/l0;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    return-object v0
.end method
