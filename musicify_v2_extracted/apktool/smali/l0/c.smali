.class public final Ll0/c;
.super Ll0/A0;
.source "MusicApp"


# instance fields
.field public b:LNj/r0;

.field public c:Ll0/C0;

.field public d:LQj/o0;


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    iget-object v0, p0, Ll0/A0;->a:Ll0/w0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Ll0/b;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2, p0, v0, v2}, Ll0/b;-><init>(Ll0/a;Ll0/c;Ll0/w0;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iget-boolean v3, v0, LO0/i$c;->H:Z

    .line 13
    .line 14
    if-nez v3, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v0}, LO0/i$c;->f2()LNj/G;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    sget-object v4, LNj/I;->UNDISPATCHED:LNj/I;

    .line 22
    .line 23
    new-instance v5, Ll0/v0;

    .line 24
    .line 25
    invoke-direct {v5, v0, v1, v2}, Ll0/v0;-><init>(Ll0/w0;Ll0/b;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-static {v3, v2, v4, v5, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    :goto_0
    iput-object v2, p0, Ll0/c;->b:LNj/r0;

    .line 34
    .line 35
    return-void
.end method

.method public final b(LE1/L;LE1/B;Lz1/Q;Lb0/s1;LU0/d;LU0/d;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/c;->c:Ll0/C0;

    .line 2
    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    iget-object p0, p0, Ll0/C0;->m:Ll0/z0;

    .line 6
    .line 7
    iget-object p4, p0, Ll0/z0;->c:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter p4

    .line 10
    :try_start_0
    iput-object p1, p0, Ll0/z0;->j:LE1/L;

    .line 11
    .line 12
    iput-object p2, p0, Ll0/z0;->l:LE1/B;

    .line 13
    .line 14
    iput-object p3, p0, Ll0/z0;->k:Lz1/Q;

    .line 15
    .line 16
    iput-object p5, p0, Ll0/z0;->m:LU0/d;

    .line 17
    .line 18
    iput-object p6, p0, Ll0/z0;->n:LU0/d;

    .line 19
    .line 20
    iget-boolean p1, p0, Ll0/z0;->e:Z

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-boolean p1, p0, Ll0/z0;->d:Z

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    invoke-virtual {p0}, Ll0/z0;->a()V

    .line 32
    .line 33
    .line 34
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    monitor-exit p4

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit p4

    .line 39
    throw p0

    .line 40
    :cond_2
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll0/c;->b:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Ll0/c;->b:LNj/r0;

    .line 10
    .line 11
    invoke-virtual {p0}, Ll0/c;->k()LQj/i0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    check-cast p0, LQj/o0;

    .line 18
    .line 19
    invoke-virtual {p0}, LQj/o0;->h()V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final d(LE1/L;LE1/L;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Ll0/c;->c:Ll0/C0;

    .line 3
    .line 4
    if-eqz p0, :cond_e

    .line 5
    .line 6
    iget-object v1, p0, Ll0/C0;->h:LE1/L;

    .line 7
    .line 8
    iget-wide v1, v1, LE1/L;->b:J

    .line 9
    .line 10
    iget-wide v3, p2, LE1/L;->b:J

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v4}, Lz1/W;->c(JJ)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Ll0/C0;->h:LE1/L;

    .line 20
    .line 21
    iget-object v1, v1, LE1/L;->c:Lz1/W;

    .line 22
    .line 23
    iget-object v3, p2, LE1/L;->c:Lz1/W;

    .line 24
    .line 25
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v1, v2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    move v1, v0

    .line 35
    :goto_1
    iput-object p2, p0, Ll0/C0;->h:LE1/L;

    .line 36
    .line 37
    iget-object v3, p0, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    move v4, v2

    .line 44
    :goto_2
    if-ge v4, v3, :cond_3

    .line 45
    .line 46
    iget-object v5, p0, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Ljava/lang/ref/WeakReference;

    .line 53
    .line 54
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    check-cast v5, Ll0/F0;

    .line 59
    .line 60
    if-eqz v5, :cond_2

    .line 61
    .line 62
    iput-object p2, v5, Ll0/F0;->g:LE1/L;

    .line 63
    .line 64
    :cond_2
    add-int/2addr v4, v0

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    iget-object v3, p0, Ll0/C0;->m:Ll0/z0;

    .line 67
    .line 68
    iget-object v4, v3, Ll0/z0;->c:Ljava/lang/Object;

    .line 69
    .line 70
    monitor-enter v4

    .line 71
    const/4 v5, 0x0

    .line 72
    :try_start_0
    iput-object v5, v3, Ll0/z0;->j:LE1/L;

    .line 73
    .line 74
    iput-object v5, v3, Ll0/z0;->l:LE1/B;

    .line 75
    .line 76
    iput-object v5, v3, Ll0/z0;->k:Lz1/Q;

    .line 77
    .line 78
    iput-object v5, v3, Ll0/z0;->m:LU0/d;

    .line 79
    .line 80
    iput-object v5, v3, Ll0/z0;->n:LU0/d;

    .line 81
    .line 82
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    monitor-exit v4

    .line 85
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const/4 v4, -0x1

    .line 90
    if-eqz v3, :cond_6

    .line 91
    .line 92
    if-eqz v1, :cond_e

    .line 93
    .line 94
    iget-object p1, p0, Ll0/C0;->b:Ll0/t0;

    .line 95
    .line 96
    iget-wide v0, p2, LE1/L;->b:J

    .line 97
    .line 98
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    iget-wide v1, p2, LE1/L;->b:J

    .line 103
    .line 104
    invoke-static {v1, v2}, Lz1/W;->f(J)I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    iget-object v1, p0, Ll0/C0;->h:LE1/L;

    .line 109
    .line 110
    iget-object v1, v1, LE1/L;->c:Lz1/W;

    .line 111
    .line 112
    if-eqz v1, :cond_4

    .line 113
    .line 114
    iget-wide v1, v1, Lz1/W;->a:J

    .line 115
    .line 116
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    move v1, v4

    .line 122
    :goto_3
    iget-object p0, p0, Ll0/C0;->h:LE1/L;

    .line 123
    .line 124
    iget-object p0, p0, LE1/L;->c:Lz1/W;

    .line 125
    .line 126
    if-eqz p0, :cond_5

    .line 127
    .line 128
    iget-wide v2, p0, Lz1/W;->a:J

    .line 129
    .line 130
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    :cond_5
    invoke-virtual {p1, v0, p2, v1, v4}, Ll0/t0;->b(IIII)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_6
    if-eqz p1, :cond_8

    .line 139
    .line 140
    iget-object v1, p1, LE1/L;->a:Lz1/c;

    .line 141
    .line 142
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 143
    .line 144
    iget-object v3, p2, LE1/L;->a:Lz1/c;

    .line 145
    .line 146
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 147
    .line 148
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    iget-wide v5, p1, LE1/L;->b:J

    .line 155
    .line 156
    iget-wide v7, p2, LE1/L;->b:J

    .line 157
    .line 158
    invoke-static {v5, v6, v7, v8}, Lz1/W;->c(JJ)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_8

    .line 163
    .line 164
    iget-object p1, p1, LE1/L;->c:Lz1/W;

    .line 165
    .line 166
    iget-object p2, p2, LE1/L;->c:Lz1/W;

    .line 167
    .line 168
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    if-nez p1, :cond_8

    .line 173
    .line 174
    :cond_7
    iget-object p0, p0, Ll0/C0;->b:Ll0/t0;

    .line 175
    .line 176
    invoke-virtual {p0}, Ll0/t0;->a()Landroid/view/inputmethod/InputMethodManager;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    iget-object p0, p0, Ll0/t0;->a:Landroid/view/View;

    .line 181
    .line 182
    invoke-virtual {p1, p0}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_8
    iget-object p1, p0, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 187
    .line 188
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    :goto_4
    if-ge v2, p1, :cond_e

    .line 193
    .line 194
    iget-object p2, p0, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 195
    .line 196
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    check-cast p2, Ljava/lang/ref/WeakReference;

    .line 201
    .line 202
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    check-cast p2, Ll0/F0;

    .line 207
    .line 208
    if-eqz p2, :cond_d

    .line 209
    .line 210
    iget-object v1, p0, Ll0/C0;->h:LE1/L;

    .line 211
    .line 212
    iget-object v3, p0, Ll0/C0;->b:Ll0/t0;

    .line 213
    .line 214
    iget-boolean v5, p2, Ll0/F0;->k:Z

    .line 215
    .line 216
    if-nez v5, :cond_9

    .line 217
    .line 218
    goto :goto_7

    .line 219
    :cond_9
    iput-object v1, p2, Ll0/F0;->g:LE1/L;

    .line 220
    .line 221
    iget-boolean v5, p2, Ll0/F0;->i:Z

    .line 222
    .line 223
    if-eqz v5, :cond_a

    .line 224
    .line 225
    iget p2, p2, Ll0/F0;->h:I

    .line 226
    .line 227
    invoke-static {v1}, LE5/c;->c(LE1/L;)Landroid/view/inputmethod/ExtractedText;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    invoke-virtual {v3}, Ll0/t0;->a()Landroid/view/inputmethod/InputMethodManager;

    .line 232
    .line 233
    .line 234
    move-result-object v6

    .line 235
    iget-object v7, v3, Ll0/t0;->a:Landroid/view/View;

    .line 236
    .line 237
    invoke-virtual {v6, v7, p2, v5}, Landroid/view/inputmethod/InputMethodManager;->updateExtractedText(Landroid/view/View;ILandroid/view/inputmethod/ExtractedText;)V

    .line 238
    .line 239
    .line 240
    :cond_a
    iget-object p2, v1, LE1/L;->c:Lz1/W;

    .line 241
    .line 242
    if-eqz p2, :cond_b

    .line 243
    .line 244
    iget-wide v5, p2, Lz1/W;->a:J

    .line 245
    .line 246
    invoke-static {v5, v6}, Lz1/W;->g(J)I

    .line 247
    .line 248
    .line 249
    move-result p2

    .line 250
    goto :goto_5

    .line 251
    :cond_b
    move p2, v4

    .line 252
    :goto_5
    iget-object v5, v1, LE1/L;->c:Lz1/W;

    .line 253
    .line 254
    if-eqz v5, :cond_c

    .line 255
    .line 256
    iget-wide v5, v5, Lz1/W;->a:J

    .line 257
    .line 258
    invoke-static {v5, v6}, Lz1/W;->f(J)I

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    goto :goto_6

    .line 263
    :cond_c
    move v5, v4

    .line 264
    :goto_6
    iget-wide v6, v1, LE1/L;->b:J

    .line 265
    .line 266
    invoke-static {v6, v7}, Lz1/W;->g(J)I

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    invoke-static {v6, v7}, Lz1/W;->f(J)I

    .line 271
    .line 272
    .line 273
    move-result v6

    .line 274
    invoke-virtual {v3, v1, v6, p2, v5}, Ll0/t0;->b(IIII)V

    .line 275
    .line 276
    .line 277
    :cond_d
    :goto_7
    add-int/2addr v2, v0

    .line 278
    goto :goto_4

    .line 279
    :catchall_0
    move-exception p0

    .line 280
    monitor-exit v4

    .line 281
    throw p0

    .line 282
    :cond_e
    return-void
.end method

.method public final g(LE1/L;LE1/q;Lb0/r1;LBa/a0;)V
    .locals 6

    .line 1
    new-instance v0, Ll0/a;

    .line 2
    .line 3
    move-object v2, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, Ll0/a;-><init>(LE1/L;Ll0/c;LE1/q;Lb0/r1;LBa/a0;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, v2, Ll0/A0;->a:Ll0/w0;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p1, Ll0/b;

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    invoke-direct {p1, v0, v2, p0, p2}, Ll0/b;-><init>(Ll0/a;Ll0/c;Ll0/w0;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    iget-boolean p3, p0, LO0/i$c;->H:Z

    .line 23
    .line 24
    if-nez p3, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    sget-object p4, LNj/I;->UNDISPATCHED:LNj/I;

    .line 32
    .line 33
    new-instance v0, Ll0/v0;

    .line 34
    .line 35
    invoke-direct {v0, p0, p1, p2}, Ll0/v0;-><init>(Ll0/w0;Ll0/b;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    invoke-static {p3, p2, p4, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    :goto_0
    iput-object p2, v2, Ll0/c;->b:LNj/r0;

    .line 44
    .line 45
    return-void
.end method

.method public final h(LU0/d;)V
    .locals 4

    .line 1
    iget-object p0, p0, Ll0/c;->c:Ll0/C0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    .line 7
    iget v1, p1, LU0/d;->a:F

    .line 8
    .line 9
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget v2, p1, LU0/d;->b:F

    .line 14
    .line 15
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v3, p1, LU0/d;->c:F

    .line 20
    .line 21
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    iget p1, p1, LU0/d;->d:F

    .line 26
    .line 27
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Ll0/C0;->l:Landroid/graphics/Rect;

    .line 35
    .line 36
    iget-object p1, p0, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object p1, p0, Ll0/C0;->l:Landroid/graphics/Rect;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    new-instance v0, Landroid/graphics/Rect;

    .line 49
    .line 50
    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, Ll0/C0;->a:Landroid/view/View;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method public final i()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll0/c;->k()LQj/i0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
    check-cast p0, LQj/o0;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final k()LQj/i0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/i0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll0/c;->d:LQj/o0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-boolean v0, Lj0/d;->a:Z

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_1
    sget-object v0, LPj/a;->DROP_LATEST:LPj/a;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x2

    .line 17
    invoke-static {v1, v2, v0, v3}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Ll0/c;->d:LQj/o0;

    .line 22
    .line 23
    return-object v0
.end method
