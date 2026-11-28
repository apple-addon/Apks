.class public final Lz0/o0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lz0/l1;


# direct methods
.method public constructor <init>(Lz0/l1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/o0;->a:Lz0/l1;

    .line 5
    .line 6
    return-void
.end method

.method public static final a(Lz0/o1;I)V
    .locals 1

    .line 1
    :goto_0
    iget v0, p0, Lz0/o1;->v:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lz0/o1;->u:I

    .line 6
    .line 7
    if-gt v0, p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lz0/o1;->O()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lz0/o1;->j()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(Lz0/c;LF/P;)LF/K;
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p2, LF/P;->a:[Ljava/lang/Object;

    .line 3
    .line 4
    iget v2, p2, LF/P;->b:I

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    move v4, v3

    .line 8
    :goto_0
    iget-object v5, p0, Lz0/o0;->a:Lz0/l1;

    .line 9
    .line 10
    if-ge v4, v2, :cond_3

    .line 11
    .line 12
    aget-object v6, v1, v4

    .line 13
    .line 14
    check-cast v6, Lz0/p0;

    .line 15
    .line 16
    iget-object v6, v6, Lz0/p0;->e:Lz0/a;

    .line 17
    .line 18
    invoke-virtual {v5, v6}, Lz0/l1;->q(Lz0/a;)Z

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    if-nez v6, :cond_2

    .line 23
    .line 24
    new-instance v1, LF/H;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v1, v2}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p2, LF/P;->a:[Ljava/lang/Object;

    .line 31
    .line 32
    iget p2, p2, LF/P;->b:I

    .line 33
    .line 34
    move v4, v3

    .line 35
    :goto_1
    if-ge v4, p2, :cond_1

    .line 36
    .line 37
    aget-object v6, v2, v4

    .line 38
    .line 39
    move-object v7, v6

    .line 40
    check-cast v7, Lz0/p0;

    .line 41
    .line 42
    iget-object v7, v7, Lz0/p0;->e:Lz0/a;

    .line 43
    .line 44
    invoke-virtual {v5, v7}, Lz0/l1;->q(Lz0/a;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_0

    .line 49
    .line 50
    invoke-virtual {v1, v6}, LF/H;->g(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    add-int/2addr v4, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move-object p2, v1

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    add-int/2addr v4, v0

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    :goto_2
    new-instance v1, LBa/f0;

    .line 60
    .line 61
    const/16 v2, 0x8

    .line 62
    .line 63
    invoke-direct {v1, p0, v2}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    iget p0, p2, LF/P;->b:I

    .line 67
    .line 68
    if-gt p0, v0, :cond_4

    .line 69
    .line 70
    goto :goto_6

    .line 71
    :cond_4
    invoke-virtual {p2, v3}, LF/P;->b(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v1, p0}, LBa/f0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Ljava/lang/Comparable;

    .line 80
    .line 81
    iget v2, p2, LF/P;->b:I

    .line 82
    .line 83
    move v4, v0

    .line 84
    :goto_3
    if-ge v4, v2, :cond_9

    .line 85
    .line 86
    invoke-virtual {p2, v4}, LF/P;->b(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v1, v6}, LBa/f0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    check-cast v6, Ljava/lang/Comparable;

    .line 95
    .line 96
    invoke-interface {p0, v6}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-lez p0, :cond_8

    .line 101
    .line 102
    new-instance p0, LF/H;

    .line 103
    .line 104
    iget v2, p2, LF/P;->b:I

    .line 105
    .line 106
    invoke-direct {p0, v2}, LF/H;-><init>(I)V

    .line 107
    .line 108
    .line 109
    iget-object v2, p2, LF/P;->a:[Ljava/lang/Object;

    .line 110
    .line 111
    iget p2, p2, LF/P;->b:I

    .line 112
    .line 113
    move v4, v3

    .line 114
    :goto_4
    if-ge v4, p2, :cond_5

    .line 115
    .line 116
    aget-object v6, v2, v4

    .line 117
    .line 118
    invoke-virtual {p0, v6}, LF/H;->g(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    add-int/2addr v4, v0

    .line 122
    goto :goto_4

    .line 123
    :cond_5
    iget-object p2, p0, LF/H;->c:LF/H$b;

    .line 124
    .line 125
    if-eqz p2, :cond_6

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_6
    new-instance p2, LF/H$b;

    .line 129
    .line 130
    invoke-direct {p2, p0}, LF/H$b;-><init>(LF/H;)V

    .line 131
    .line 132
    .line 133
    iput-object p2, p0, LF/H;->c:LF/H$b;

    .line 134
    .line 135
    :goto_5
    iget-object v2, p2, LF/H$b;->a:LF/H;

    .line 136
    .line 137
    iget v2, v2, LF/P;->b:I

    .line 138
    .line 139
    if-le v2, v0, :cond_7

    .line 140
    .line 141
    new-instance v2, LB0/a;

    .line 142
    .line 143
    invoke-direct {v2, v1, v3}, LB0/a;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    invoke-static {p2, v2}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 147
    .line 148
    .line 149
    :cond_7
    move-object p2, p0

    .line 150
    goto :goto_6

    .line 151
    :cond_8
    add-int/2addr v4, v0

    .line 152
    move-object p0, v6

    .line 153
    goto :goto_3

    .line 154
    :cond_9
    :goto_6
    invoke-virtual {p2}, LF/P;->d()Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    if-eqz p0, :cond_a

    .line 159
    .line 160
    sget-object p0, LF/W;->b:LF/K;

    .line 161
    .line 162
    const-string p1, "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>"

    .line 163
    .line 164
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    return-object p0

    .line 168
    :cond_a
    invoke-static {}, LF/W;->b()LF/K;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {v5}, Lz0/l1;->g()Lz0/o1;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    :try_start_0
    iget-object v2, p2, LF/P;->a:[Ljava/lang/Object;

    .line 177
    .line 178
    iget p2, p2, LF/P;->b:I

    .line 179
    .line 180
    move v4, v3

    .line 181
    :goto_7
    if-ge v4, p2, :cond_f

    .line 182
    .line 183
    aget-object v5, v2, v4

    .line 184
    .line 185
    check-cast v5, Lz0/p0;

    .line 186
    .line 187
    iget-object v6, v5, Lz0/p0;->e:Lz0/a;

    .line 188
    .line 189
    invoke-virtual {v1, v6}, Lz0/o1;->c(Lz0/a;)I

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    iget-object v7, v1, Lz0/o1;->b:[I

    .line 194
    .line 195
    invoke-virtual {v1, v6, v7}, Lz0/o1;->G(I[I)I

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    invoke-static {v1, v7}, Lz0/o0;->a(Lz0/o1;I)V

    .line 200
    .line 201
    .line 202
    invoke-static {v1, v7}, Lz0/o0;->a(Lz0/o1;I)V

    .line 203
    .line 204
    .line 205
    :goto_8
    iget v8, v1, Lz0/o1;->t:I

    .line 206
    .line 207
    if-eq v8, v7, :cond_d

    .line 208
    .line 209
    iget v9, v1, Lz0/o1;->u:I

    .line 210
    .line 211
    if-ne v8, v9, :cond_b

    .line 212
    .line 213
    goto :goto_9

    .line 214
    :cond_b
    invoke-virtual {v1, v8}, Lz0/o1;->u(I)I

    .line 215
    .line 216
    .line 217
    move-result v9

    .line 218
    add-int/2addr v9, v8

    .line 219
    if-ge v7, v9, :cond_c

    .line 220
    .line 221
    invoke-virtual {v1}, Lz0/o1;->R()V

    .line 222
    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_c
    invoke-virtual {v1}, Lz0/o1;->N()I

    .line 226
    .line 227
    .line 228
    goto :goto_8

    .line 229
    :cond_d
    :goto_9
    if-ne v8, v7, :cond_e

    .line 230
    .line 231
    goto :goto_a

    .line 232
    :cond_e
    const-string v7, "Unexpected slot table structure"

    .line 233
    .line 234
    invoke-static {v7}, Lz0/v;->a(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    :goto_a
    invoke-virtual {v1}, Lz0/o1;->R()V

    .line 238
    .line 239
    .line 240
    iget v7, v1, Lz0/o1;->t:I

    .line 241
    .line 242
    sub-int/2addr v6, v7

    .line 243
    invoke-virtual {v1, v6}, Lz0/o1;->a(I)V

    .line 244
    .line 245
    .line 246
    iget-object v6, v5, Lz0/p0;->c:Lz0/L;

    .line 247
    .line 248
    invoke-static {v6, v5, v1, p1}, Lz0/v;->c(Lz0/L;Lz0/p0;Lz0/o1;Lz0/c;)Lz0/o0;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    invoke-virtual {p0, v5, v6}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    add-int/2addr v4, v0

    .line 256
    goto :goto_7

    .line 257
    :catchall_0
    move-exception p0

    .line 258
    goto :goto_b

    .line 259
    :cond_f
    const p1, 0x7fffffff

    .line 260
    .line 261
    .line 262
    invoke-static {v1, p1}, Lz0/o0;->a(Lz0/o1;I)V

    .line 263
    .line 264
    .line 265
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 266
    .line 267
    invoke-virtual {v1, v0}, Lz0/o1;->e(Z)V

    .line 268
    .line 269
    .line 270
    return-object p0

    .line 271
    :goto_b
    invoke-virtual {v1, v3}, Lz0/o1;->e(Z)V

    .line 272
    .line 273
    .line 274
    throw p0
.end method
