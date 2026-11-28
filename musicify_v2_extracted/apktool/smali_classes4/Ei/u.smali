.class public final LEi/u;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LEi/D;Ldj/b;)LEi/e;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "classId"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, LEi/u;->b(LEi/D;Ldj/b;)LEi/h;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of p1, p0, LEi/e;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p0, LEi/e;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public static final b(LEi/D;Ldj/b;)LEi/h;
    .locals 7

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "classId"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lgj/r;->a:LEi/C;

    .line 12
    .line 13
    invoke-interface {p0, v0}, LEi/D;->i0(LEi/C;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lgj/q;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Lgj/q;->a()LEi/D;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :goto_0
    const/4 v2, 0x1

    .line 29
    iget-object v3, p1, Ldj/b;->b:Ldj/c;

    .line 30
    .line 31
    iget-object p1, p1, Ldj/b;->a:Ldj/c;

    .line 32
    .line 33
    if-nez v0, :cond_5

    .line 34
    .line 35
    invoke-interface {p0, p1}, LEi/D;->o0(Ldj/c;)LEi/P;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iget-object p1, v3, Ldj/c;->a:Ldj/d;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, Ldj/d;->e(Ldj/d;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p0}, LEi/P;->l()Lnj/l;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Ldj/f;

    .line 57
    .line 58
    sget-object v3, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 59
    .line 60
    check-cast p0, Lnj/a;

    .line 61
    .line 62
    invoke-virtual {p0, v0, v3}, Lnj/a;->g(Ldj/f;LMi/a;)LEi/h;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-nez p0, :cond_1

    .line 67
    .line 68
    goto/16 :goto_9

    .line 69
    .line 70
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    invoke-interface {p1, v2, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Ldj/f;

    .line 93
    .line 94
    instance-of v2, p0, LEi/e;

    .line 95
    .line 96
    if-nez v2, :cond_2

    .line 97
    .line 98
    goto/16 :goto_9

    .line 99
    .line 100
    :cond_2
    check-cast p0, LEi/e;

    .line 101
    .line 102
    invoke-interface {p0}, LEi/e;->S()Lnj/l;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    sget-object v2, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 107
    .line 108
    invoke-interface {p0, v0, v2}, Lnj/o;->g(Ldj/f;LMi/a;)LEi/h;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    instance-of v0, p0, LEi/e;

    .line 113
    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    check-cast p0, LEi/e;

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_3
    move-object p0, v1

    .line 120
    :goto_2
    if-eqz p0, :cond_e

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    return-object p0

    .line 124
    :cond_5
    invoke-interface {v0, p1}, LEi/D;->o0(Ldj/c;)LEi/P;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v4, v3, Ldj/c;->a:Ldj/d;

    .line 129
    .line 130
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-static {v4}, Ldj/d;->e(Ldj/d;)Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-interface {v0}, LEi/P;->l()Lnj/l;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v4}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    check-cast v5, Ldj/f;

    .line 146
    .line 147
    sget-object v6, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 148
    .line 149
    check-cast v0, Lnj/a;

    .line 150
    .line 151
    invoke-virtual {v0, v5, v6}, Lnj/a;->g(Ldj/f;LMi/a;)LEi/h;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-nez v0, :cond_7

    .line 156
    .line 157
    :cond_6
    :goto_3
    move-object v0, v1

    .line 158
    goto :goto_6

    .line 159
    :cond_7
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    invoke-interface {v4, v2, v5}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_a

    .line 176
    .line 177
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    check-cast v5, Ldj/f;

    .line 182
    .line 183
    instance-of v6, v0, LEi/e;

    .line 184
    .line 185
    if-nez v6, :cond_8

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_8
    check-cast v0, LEi/e;

    .line 189
    .line 190
    invoke-interface {v0}, LEi/e;->S()Lnj/l;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    sget-object v6, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 195
    .line 196
    invoke-interface {v0, v5, v6}, Lnj/o;->g(Ldj/f;LMi/a;)LEi/h;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    instance-of v5, v0, LEi/e;

    .line 201
    .line 202
    if-eqz v5, :cond_9

    .line 203
    .line 204
    check-cast v0, LEi/e;

    .line 205
    .line 206
    goto :goto_5

    .line 207
    :cond_9
    move-object v0, v1

    .line 208
    :goto_5
    if-eqz v0, :cond_6

    .line 209
    .line 210
    goto :goto_4

    .line 211
    :cond_a
    :goto_6
    if-nez v0, :cond_10

    .line 212
    .line 213
    invoke-interface {p0, p1}, LEi/D;->o0(Ldj/c;)LEi/P;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    iget-object p1, v3, Ldj/c;->a:Ldj/d;

    .line 218
    .line 219
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    .line 221
    .line 222
    invoke-static {p1}, Ldj/d;->e(Ldj/d;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-interface {p0}, LEi/P;->l()Lnj/l;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    check-cast v0, Ldj/f;

    .line 235
    .line 236
    sget-object v3, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 237
    .line 238
    check-cast p0, Lnj/a;

    .line 239
    .line 240
    invoke-virtual {p0, v0, v3}, Lnj/a;->g(Ldj/f;LMi/a;)LEi/h;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    if-nez p0, :cond_b

    .line 245
    .line 246
    goto :goto_9

    .line 247
    :cond_b
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    invoke-interface {p1, v2, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_f

    .line 264
    .line 265
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    check-cast v0, Ldj/f;

    .line 270
    .line 271
    instance-of v2, p0, LEi/e;

    .line 272
    .line 273
    if-nez v2, :cond_c

    .line 274
    .line 275
    goto :goto_9

    .line 276
    :cond_c
    check-cast p0, LEi/e;

    .line 277
    .line 278
    invoke-interface {p0}, LEi/e;->S()Lnj/l;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    sget-object v2, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 283
    .line 284
    invoke-interface {p0, v0, v2}, Lnj/o;->g(Ldj/f;LMi/a;)LEi/h;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    instance-of v0, p0, LEi/e;

    .line 289
    .line 290
    if-eqz v0, :cond_d

    .line 291
    .line 292
    check-cast p0, LEi/e;

    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_d
    move-object p0, v1

    .line 296
    :goto_8
    if-eqz p0, :cond_e

    .line 297
    .line 298
    goto :goto_7

    .line 299
    :cond_e
    :goto_9
    return-object v1

    .line 300
    :cond_f
    return-object p0

    .line 301
    :cond_10
    return-object v0
.end method

.method public static final c(LEi/D;Ldj/b;LEi/H;)LEi/e;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "classId"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notFoundClasses"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1}, LEi/u;->a(LEi/D;Ldj/b;)LEi/e;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, LEi/u$a;->a:LEi/u$a;

    .line 24
    .line 25
    invoke-static {p0, p1}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object v0, LEi/t;->a:LEi/t;

    .line 30
    .line 31
    invoke-static {p0, v0}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p2, p1, p0}, LEi/H;->a(Ldj/b;Ljava/util/List;)LEi/e;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
