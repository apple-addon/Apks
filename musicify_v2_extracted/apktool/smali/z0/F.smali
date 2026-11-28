.class public final Lz0/F;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz0/P0;Loi/p;Lz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/P0<",
            "*>;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x8ed3d8b

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lz0/v;->b:Lz0/y0;

    .line 13
    .line 14
    const/16 v2, 0xc9

    .line 15
    .line 16
    invoke-virtual {p2, v2, v1}, Lz0/q;->A0(ILz0/y0;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 24
    .line 25
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x0

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    move-object v1, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"

    .line 35
    .line 36
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast v1, Lz0/I1;

    .line 40
    .line 41
    :goto_0
    iget-object v2, p0, Lz0/P0;->a:Lz0/O0;

    .line 42
    .line 43
    invoke-virtual {v2, p0, v1}, Lz0/O0;->c(Lz0/P0;Lz0/I1;)Lz0/I1;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_1

    .line 52
    .line 53
    invoke-virtual {p2, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-boolean v5, p2, Lz0/q;->S:Z

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    const/4 v7, 0x1

    .line 60
    if-eqz v5, :cond_5

    .line 61
    .line 62
    iget-boolean v1, p0, Lz0/P0;->f:Z

    .line 63
    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_3

    .line 71
    .line 72
    :cond_2
    invoke-interface {v0, v2, v4}, Lz0/J0;->L0(Lz0/O0;Lz0/I1;)LH0/l;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    :cond_3
    iput-boolean v7, p2, Lz0/q;->J:Z

    .line 77
    .line 78
    :cond_4
    move v1, v6

    .line 79
    goto :goto_4

    .line 80
    :cond_5
    iget-object v5, p2, Lz0/q;->G:Lz0/k1;

    .line 81
    .line 82
    iget v8, v5, Lz0/k1;->g:I

    .line 83
    .line 84
    iget-object v9, v5, Lz0/k1;->b:[I

    .line 85
    .line 86
    invoke-virtual {v5, v8, v9}, Lz0/k1;->b(I[I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    const-string v8, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"

    .line 91
    .line 92
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    check-cast v5, Lz0/J0;

    .line 96
    .line 97
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-eqz v8, :cond_6

    .line 102
    .line 103
    if-nez v1, :cond_7

    .line 104
    .line 105
    :cond_6
    iget-boolean v8, p0, Lz0/P0;->f:Z

    .line 106
    .line 107
    if-nez v8, :cond_a

    .line 108
    .line 109
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-nez v8, :cond_7

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_7
    if-eqz v1, :cond_8

    .line 117
    .line 118
    iget-boolean v1, p2, Lz0/q;->w:Z

    .line 119
    .line 120
    if-nez v1, :cond_8

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_8
    iget-boolean v1, p2, Lz0/q;->w:Z

    .line 124
    .line 125
    if-eqz v1, :cond_9

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_9
    :goto_1
    move-object v0, v5

    .line 129
    goto :goto_3

    .line 130
    :cond_a
    :goto_2
    invoke-interface {v0, v2, v4}, Lz0/J0;->L0(Lz0/O0;Lz0/I1;)LH0/l;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    :goto_3
    iget-boolean v1, p2, Lz0/q;->y:Z

    .line 135
    .line 136
    if-nez v1, :cond_b

    .line 137
    .line 138
    if-eq v5, v0, :cond_4

    .line 139
    .line 140
    :cond_b
    move v1, v7

    .line 141
    :goto_4
    if-eqz v1, :cond_c

    .line 142
    .line 143
    iget-boolean v2, p2, Lz0/q;->S:Z

    .line 144
    .line 145
    if-nez v2, :cond_c

    .line 146
    .line 147
    invoke-virtual {p2, v0}, Lz0/q;->q0(Lz0/J0;)V

    .line 148
    .line 149
    .line 150
    :cond_c
    iget-boolean v2, p2, Lz0/q;->w:Z

    .line 151
    .line 152
    iget-object v4, p2, Lz0/q;->x:LAg/b;

    .line 153
    .line 154
    invoke-virtual {v4, v2}, LAg/b;->c(I)V

    .line 155
    .line 156
    .line 157
    iput-boolean v1, p2, Lz0/q;->w:Z

    .line 158
    .line 159
    iput-object v0, p2, Lz0/q;->K:Lz0/J0;

    .line 160
    .line 161
    sget-object v1, Lz0/v;->c:Lz0/y0;

    .line 162
    .line 163
    const/16 v2, 0xca

    .line 164
    .line 165
    invoke-virtual {p2, v2, v6, v1, v0}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    shr-int/lit8 v0, p3, 0x3

    .line 169
    .line 170
    and-int/lit8 v0, v0, 0xe

    .line 171
    .line 172
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-interface {p1, p2, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2, v6}, Lz0/q;->Y(Z)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2, v6}, Lz0/q;->Y(Z)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4}, LAg/b;->b()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_d

    .line 190
    .line 191
    move v6, v7

    .line 192
    :cond_d
    iput-boolean v6, p2, Lz0/q;->w:Z

    .line 193
    .line 194
    iput-object v3, p2, Lz0/q;->K:Lz0/J0;

    .line 195
    .line 196
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    if-eqz p2, :cond_e

    .line 201
    .line 202
    new-instance v0, Lz0/E;

    .line 203
    .line 204
    invoke-direct {v0, p0, p1, p3}, Lz0/E;-><init>(Lz0/P0;Loi/p;I)V

    .line 205
    .line 206
    .line 207
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 208
    .line 209
    :cond_e
    return-void
.end method

.method public static final b([Lz0/P0;Loi/p;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lz0/P0<",
            "*>;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x18bf8a0a

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lz0/v;->b:Lz0/y0;

    .line 13
    .line 14
    const/16 v2, 0xc9

    .line 15
    .line 16
    invoke-virtual {p2, v2, v1}, Lz0/q;->A0(ILz0/y0;)V

    .line 17
    .line 18
    .line 19
    iget-boolean v1, p2, Lz0/q;->S:Z

    .line 20
    .line 21
    sget-object v2, Lz0/v;->d:Lz0/y0;

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    const/4 v4, 0x0

    .line 25
    const/16 v5, 0xcc

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    sget-object v1, LH0/l;->d:LH0/l;

    .line 30
    .line 31
    invoke-static {p0, v0, v1}, Lz0/H;->b([Lz0/P0;Lz0/J0;Lz0/J0;)Lz0/J0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v0}, Lz0/J0;->r()LH0/l$a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v1}, LE0/f;->putAll(Ljava/util/Map;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, LH0/l$a;->i()LH0/l;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p2, v5, v2}, Lz0/q;->A0(ILz0/y0;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2}, Lz0/q;->k0()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v0}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2}, Lz0/q;->k0()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 62
    .line 63
    .line 64
    iput-boolean v3, p2, Lz0/q;->J:Z

    .line 65
    .line 66
    :cond_0
    :goto_0
    move v1, v4

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    iget-object v1, p2, Lz0/q;->G:Lz0/k1;

    .line 69
    .line 70
    iget v6, v1, Lz0/k1;->g:I

    .line 71
    .line 72
    invoke-virtual {v1, v6, v4}, Lz0/k1;->h(II)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const-string v6, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"

    .line 77
    .line 78
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    check-cast v1, Lz0/J0;

    .line 82
    .line 83
    iget-object v7, p2, Lz0/q;->G:Lz0/k1;

    .line 84
    .line 85
    iget v8, v7, Lz0/k1;->g:I

    .line 86
    .line 87
    invoke-virtual {v7, v8, v3}, Lz0/k1;->h(II)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-static {v7, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    check-cast v7, Lz0/J0;

    .line 95
    .line 96
    invoke-static {p0, v0, v7}, Lz0/H;->b([Lz0/P0;Lz0/J0;Lz0/J0;)Lz0/J0;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-eqz v8, :cond_3

    .line 105
    .line 106
    iget-boolean v8, p2, Lz0/q;->y:Z

    .line 107
    .line 108
    if-nez v8, :cond_3

    .line 109
    .line 110
    invoke-virtual {v7, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-nez v7, :cond_2

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_2
    iget v0, p2, Lz0/q;->l:I

    .line 118
    .line 119
    iget-object v2, p2, Lz0/q;->G:Lz0/k1;

    .line 120
    .line 121
    invoke-virtual {v2}, Lz0/k1;->s()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    add-int/2addr v2, v0

    .line 126
    iput v2, p2, Lz0/q;->l:I

    .line 127
    .line 128
    move-object v0, v1

    .line 129
    goto :goto_0

    .line 130
    :cond_3
    :goto_1
    invoke-interface {v0}, Lz0/J0;->r()LH0/l$a;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0, v6}, LE0/f;->putAll(Ljava/util/Map;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, LH0/l$a;->i()LH0/l;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {p2, v5, v2}, Lz0/q;->A0(ILz0/y0;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2}, Lz0/q;->k0()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2, v0}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p2}, Lz0/q;->k0()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p2, v6}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 157
    .line 158
    .line 159
    iget-boolean v2, p2, Lz0/q;->y:Z

    .line 160
    .line 161
    if-nez v2, :cond_4

    .line 162
    .line 163
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-nez v1, :cond_0

    .line 168
    .line 169
    :cond_4
    move v1, v3

    .line 170
    :goto_2
    if-eqz v1, :cond_5

    .line 171
    .line 172
    iget-boolean v2, p2, Lz0/q;->S:Z

    .line 173
    .line 174
    if-nez v2, :cond_5

    .line 175
    .line 176
    invoke-virtual {p2, v0}, Lz0/q;->q0(Lz0/J0;)V

    .line 177
    .line 178
    .line 179
    :cond_5
    iget-boolean v2, p2, Lz0/q;->w:Z

    .line 180
    .line 181
    iget-object v5, p2, Lz0/q;->x:LAg/b;

    .line 182
    .line 183
    invoke-virtual {v5, v2}, LAg/b;->c(I)V

    .line 184
    .line 185
    .line 186
    iput-boolean v1, p2, Lz0/q;->w:Z

    .line 187
    .line 188
    iput-object v0, p2, Lz0/q;->K:Lz0/J0;

    .line 189
    .line 190
    sget-object v1, Lz0/v;->c:Lz0/y0;

    .line 191
    .line 192
    const/16 v2, 0xca

    .line 193
    .line 194
    invoke-virtual {p2, v2, v4, v1, v0}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    shr-int/lit8 v0, p3, 0x3

    .line 198
    .line 199
    and-int/lit8 v0, v0, 0xe

    .line 200
    .line 201
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-interface {p1, p2, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v5}, LAg/b;->b()I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_6

    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_6
    move v3, v4

    .line 222
    :goto_3
    iput-boolean v3, p2, Lz0/q;->w:Z

    .line 223
    .line 224
    const/4 v0, 0x0

    .line 225
    iput-object v0, p2, Lz0/q;->K:Lz0/J0;

    .line 226
    .line 227
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 228
    .line 229
    .line 230
    move-result-object p2

    .line 231
    if-eqz p2, :cond_7

    .line 232
    .line 233
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;

    .line 234
    .line 235
    const/4 v1, 0x2

    .line 236
    invoke-direct {v0, p0, p1, p3, v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;-><init>(Ljava/lang/Object;Loi/p;II)V

    .line 237
    .line 238
    .line 239
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 240
    .line 241
    :cond_7
    return-void
.end method
