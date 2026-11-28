.class public final Lcom/google/android/gms/internal/measurement/I;
.super Lcom/google/android/gms/internal/measurement/y;
.source "MusicApp"


# direct methods
.method public static c(Lcom/google/android/gms/internal/measurement/L;Ljava/util/Iterator;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/internal/measurement/L;",
            "Ljava/util/Iterator<",
            "Lcom/google/android/gms/internal/measurement/q;",
            ">;",
            "Lcom/google/android/gms/internal/measurement/q;",
            ")",
            "Lcom/google/android/gms/internal/measurement/q;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 14
    .line 15
    invoke-interface {p0, v0}, Lcom/google/android/gms/internal/measurement/L;->a(Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/m2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v1, p2

    .line 20
    check-cast v1, Lcom/google/android/gms/internal/measurement/g;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/k;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    check-cast v0, Lcom/google/android/gms/internal/measurement/k;

    .line 31
    .line 32
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 33
    .line 34
    const-string v2, "break"

    .line 35
    .line 36
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_1
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 46
    .line 47
    const-string v2, "return"

    .line 48
    .line 49
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 57
    .line 58
    return-object p0
.end method

.method public static d(Lcom/google/android/gms/internal/measurement/L;Lcom/google/android/gms/internal/measurement/q;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Iterable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Iterable;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/I;->c(Lcom/google/android/gms/internal/measurement/L;Ljava/util/Iterator;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p1, "Non-iterable type in for...of loop."

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
    .locals 9

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/K;->a:[I

    .line 2
    .line 3
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/z1;->b(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/T;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const-string v2, "return"

    .line 15
    .line 16
    const-string v3, "break"

    .line 17
    .line 18
    const/4 v4, 0x3

    .line 19
    const/4 v5, 0x2

    .line 20
    const/4 v6, 0x1

    .line 21
    const/4 v7, 0x0

    .line 22
    packed-switch v0, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/y;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    throw p0

    .line 30
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbj:Lcom/google/android/gms/internal/measurement/T;

    .line 31
    .line 32
    invoke-static {p0, v1, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 40
    .line 41
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 46
    .line 47
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 52
    .line 53
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 58
    .line 59
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 60
    .line 61
    invoke-virtual {v1, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 66
    .line 67
    invoke-virtual {v1, p2, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->f()Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_0

    .line 80
    .line 81
    move-object v0, p3

    .line 82
    check-cast v0, Lcom/google/android/gms/internal/measurement/g;

    .line 83
    .line 84
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/k;

    .line 89
    .line 90
    if-eqz v1, :cond_0

    .line 91
    .line 92
    check-cast v0, Lcom/google/android/gms/internal/measurement/k;

    .line 93
    .line 94
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_2

    .line 101
    .line 102
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_0

    .line 109
    .line 110
    return-object v0

    .line 111
    :cond_0
    :goto_0
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 112
    .line 113
    invoke-virtual {v0, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->f()Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_2

    .line 126
    .line 127
    move-object v0, p3

    .line 128
    check-cast v0, Lcom/google/android/gms/internal/measurement/g;

    .line 129
    .line 130
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/k;

    .line 135
    .line 136
    if-eqz v1, :cond_1

    .line 137
    .line 138
    check-cast v0, Lcom/google/android/gms/internal/measurement/k;

    .line 139
    .line 140
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-nez v1, :cond_2

    .line 147
    .line 148
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_1

    .line 155
    .line 156
    return-object v0

    .line 157
    :cond_1
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/measurement/m2;->b(Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzae:Lcom/google/android/gms/internal/measurement/T;

    .line 165
    .line 166
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    instance-of p0, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 174
    .line 175
    if-eqz p0, :cond_3

    .line 176
    .line 177
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 182
    .line 183
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 192
    .line 193
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 194
    .line 195
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p3

    .line 203
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 204
    .line 205
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 206
    .line 207
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 208
    .line 209
    .line 210
    move-result-object p3

    .line 211
    new-instance v0, LOd/n;

    .line 212
    .line 213
    invoke-direct {v0, p2, p0}, LOd/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v0, p1, p3}, Lcom/google/android/gms/internal/measurement/I;->d(Lcom/google/android/gms/internal/measurement/L;Lcom/google/android/gms/internal/measurement/q;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    return-object p0

    .line 221
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 222
    .line 223
    const-string p1, "Variable name in FOR_OF_LET must be a string"

    .line 224
    .line 225
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw p0

    .line 229
    :pswitch_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzad:Lcom/google/android/gms/internal/measurement/T;

    .line 230
    .line 231
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 232
    .line 233
    .line 234
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    instance-of p0, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 239
    .line 240
    if-eqz p0, :cond_4

    .line 241
    .line 242
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 247
    .line 248
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 257
    .line 258
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 259
    .line 260
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object p3

    .line 268
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 269
    .line 270
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 271
    .line 272
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 273
    .line 274
    .line 275
    move-result-object p3

    .line 276
    new-instance v0, LEg/a;

    .line 277
    .line 278
    invoke-direct {v0, p0, p2}, LEg/a;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    invoke-static {v0, p1, p3}, Lcom/google/android/gms/internal/measurement/I;->d(Lcom/google/android/gms/internal/measurement/L;Lcom/google/android/gms/internal/measurement/q;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    return-object p0

    .line 286
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 287
    .line 288
    const-string p1, "Variable name in FOR_OF_CONST must be a string"

    .line 289
    .line 290
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw p0

    .line 294
    :pswitch_3
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzac:Lcom/google/android/gms/internal/measurement/T;

    .line 295
    .line 296
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 297
    .line 298
    .line 299
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    instance-of p0, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 304
    .line 305
    if-eqz p0, :cond_5

    .line 306
    .line 307
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 312
    .line 313
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 322
    .line 323
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 324
    .line 325
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object p3

    .line 333
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 334
    .line 335
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 336
    .line 337
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 338
    .line 339
    .line 340
    move-result-object p3

    .line 341
    new-instance v0, LRc/b;

    .line 342
    .line 343
    invoke-direct {v0, p2, p0}, LRc/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    invoke-static {v0, p1, p3}, Lcom/google/android/gms/internal/measurement/I;->d(Lcom/google/android/gms/internal/measurement/L;Lcom/google/android/gms/internal/measurement/q;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    return-object p0

    .line 351
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 352
    .line 353
    const-string p1, "Variable name in FOR_OF must be a string"

    .line 354
    .line 355
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    throw p0

    .line 359
    :pswitch_4
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzab:Lcom/google/android/gms/internal/measurement/T;

    .line 360
    .line 361
    invoke-static {p0, v1, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 362
    .line 363
    .line 364
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 369
    .line 370
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 371
    .line 372
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/g;

    .line 377
    .line 378
    if-eqz p1, :cond_a

    .line 379
    .line 380
    check-cast p0, Lcom/google/android/gms/internal/measurement/g;

    .line 381
    .line 382
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object p1

    .line 386
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 387
    .line 388
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 393
    .line 394
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object p3

    .line 398
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 399
    .line 400
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 401
    .line 402
    invoke-virtual {v1, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 403
    .line 404
    .line 405
    move-result-object p3

    .line 406
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/m2;->d()Lcom/google/android/gms/internal/measurement/m2;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    move v4, v7

    .line 411
    :goto_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 412
    .line 413
    .line 414
    move-result v5

    .line 415
    if-ge v4, v5, :cond_6

    .line 416
    .line 417
    invoke-virtual {p0, v4}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    invoke-interface {v5}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    invoke-virtual {p2, v5}, Lcom/google/android/gms/internal/measurement/m2;->c(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q;

    .line 426
    .line 427
    .line 428
    move-result-object v6

    .line 429
    invoke-virtual {v1, v5, v6}, Lcom/google/android/gms/internal/measurement/m2;->g(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 430
    .line 431
    .line 432
    add-int/lit8 v4, v4, 0x1

    .line 433
    .line 434
    goto :goto_1

    .line 435
    :cond_6
    :goto_2
    iget-object v4, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 436
    .line 437
    invoke-virtual {v4, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    invoke-interface {v4}, Lcom/google/android/gms/internal/measurement/q;->f()Ljava/lang/Boolean;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 446
    .line 447
    .line 448
    move-result v4

    .line 449
    if-eqz v4, :cond_9

    .line 450
    .line 451
    move-object v4, p3

    .line 452
    check-cast v4, Lcom/google/android/gms/internal/measurement/g;

    .line 453
    .line 454
    invoke-virtual {p2, v4}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 455
    .line 456
    .line 457
    move-result-object v4

    .line 458
    instance-of v5, v4, Lcom/google/android/gms/internal/measurement/k;

    .line 459
    .line 460
    if-eqz v5, :cond_7

    .line 461
    .line 462
    check-cast v4, Lcom/google/android/gms/internal/measurement/k;

    .line 463
    .line 464
    iget-object v5, v4, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 465
    .line 466
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    move-result v5

    .line 470
    if-nez v5, :cond_9

    .line 471
    .line 472
    iget-object v5, v4, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 473
    .line 474
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v5

    .line 478
    if-eqz v5, :cond_7

    .line 479
    .line 480
    return-object v4

    .line 481
    :cond_7
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/m2;->d()Lcom/google/android/gms/internal/measurement/m2;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    move v5, v7

    .line 486
    :goto_3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 487
    .line 488
    .line 489
    move-result v6

    .line 490
    if-ge v5, v6, :cond_8

    .line 491
    .line 492
    invoke-virtual {p0, v5}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 493
    .line 494
    .line 495
    move-result-object v6

    .line 496
    invoke-interface {v6}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v6

    .line 500
    invoke-virtual {v1, v6}, Lcom/google/android/gms/internal/measurement/m2;->c(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q;

    .line 501
    .line 502
    .line 503
    move-result-object v8

    .line 504
    invoke-virtual {v4, v6, v8}, Lcom/google/android/gms/internal/measurement/m2;->g(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 505
    .line 506
    .line 507
    add-int/lit8 v5, v5, 0x1

    .line 508
    .line 509
    goto :goto_3

    .line 510
    :cond_8
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/measurement/m2;->b(Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 511
    .line 512
    .line 513
    move-object v1, v4

    .line 514
    goto :goto_2

    .line 515
    :cond_9
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 516
    .line 517
    return-object p0

    .line 518
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 519
    .line 520
    const-string p1, "Initializer variables in FOR_LET must be an ArrayList"

    .line 521
    .line 522
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    throw p0

    .line 526
    :pswitch_5
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzaa:Lcom/google/android/gms/internal/measurement/T;

    .line 527
    .line 528
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 529
    .line 530
    .line 531
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object p0

    .line 535
    instance-of p0, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 536
    .line 537
    if-eqz p0, :cond_e

    .line 538
    .line 539
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object p0

    .line 543
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 544
    .line 545
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object p0

    .line 549
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object p1

    .line 553
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 554
    .line 555
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 556
    .line 557
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 558
    .line 559
    .line 560
    move-result-object p1

    .line 561
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object p3

    .line 565
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 566
    .line 567
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 568
    .line 569
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 570
    .line 571
    .line 572
    move-result-object p3

    .line 573
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->g()Ljava/util/Iterator;

    .line 574
    .line 575
    .line 576
    move-result-object p1

    .line 577
    if-eqz p1, :cond_d

    .line 578
    .line 579
    :cond_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 580
    .line 581
    .line 582
    move-result v0

    .line 583
    if-eqz v0, :cond_d

    .line 584
    .line 585
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 590
    .line 591
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/m2;->d()Lcom/google/android/gms/internal/measurement/m2;

    .line 592
    .line 593
    .line 594
    move-result-object v1

    .line 595
    invoke-virtual {v1, p0, v0}, Lcom/google/android/gms/internal/measurement/m2;->e(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 596
    .line 597
    .line 598
    move-object v0, p3

    .line 599
    check-cast v0, Lcom/google/android/gms/internal/measurement/g;

    .line 600
    .line 601
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/k;

    .line 606
    .line 607
    if-eqz v1, :cond_b

    .line 608
    .line 609
    check-cast v0, Lcom/google/android/gms/internal/measurement/k;

    .line 610
    .line 611
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 612
    .line 613
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result v1

    .line 617
    if-eqz v1, :cond_c

    .line 618
    .line 619
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 620
    .line 621
    goto :goto_4

    .line 622
    :cond_c
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 623
    .line 624
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v1

    .line 628
    if-eqz v1, :cond_b

    .line 629
    .line 630
    goto :goto_4

    .line 631
    :cond_d
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 632
    .line 633
    :goto_4
    return-object v0

    .line 634
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 635
    .line 636
    const-string p1, "Variable name in FOR_IN_LET must be a string"

    .line 637
    .line 638
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    throw p0

    .line 642
    :pswitch_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzz:Lcom/google/android/gms/internal/measurement/T;

    .line 643
    .line 644
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 645
    .line 646
    .line 647
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object p0

    .line 651
    instance-of p0, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 652
    .line 653
    if-eqz p0, :cond_f

    .line 654
    .line 655
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object p0

    .line 659
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 660
    .line 661
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 662
    .line 663
    .line 664
    move-result-object p0

    .line 665
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object p1

    .line 669
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 670
    .line 671
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 672
    .line 673
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 674
    .line 675
    .line 676
    move-result-object p1

    .line 677
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object p3

    .line 681
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 682
    .line 683
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 684
    .line 685
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 686
    .line 687
    .line 688
    move-result-object p3

    .line 689
    new-instance v0, LEg/a;

    .line 690
    .line 691
    invoke-direct {v0, p0, p2}, LEg/a;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 692
    .line 693
    .line 694
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->g()Ljava/util/Iterator;

    .line 695
    .line 696
    .line 697
    move-result-object p0

    .line 698
    invoke-static {v0, p0, p3}, Lcom/google/android/gms/internal/measurement/I;->c(Lcom/google/android/gms/internal/measurement/L;Ljava/util/Iterator;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 699
    .line 700
    .line 701
    move-result-object p0

    .line 702
    return-object p0

    .line 703
    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 704
    .line 705
    const-string p1, "Variable name in FOR_IN_CONST must be a string"

    .line 706
    .line 707
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    throw p0

    .line 711
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzy:Lcom/google/android/gms/internal/measurement/T;

    .line 712
    .line 713
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 714
    .line 715
    .line 716
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object p0

    .line 720
    instance-of p0, p0, Lcom/google/android/gms/internal/measurement/s;

    .line 721
    .line 722
    if-eqz p0, :cond_13

    .line 723
    .line 724
    invoke-interface {p3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object p0

    .line 728
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 729
    .line 730
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object p0

    .line 734
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object p1

    .line 738
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 739
    .line 740
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 741
    .line 742
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 743
    .line 744
    .line 745
    move-result-object p1

    .line 746
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object p3

    .line 750
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 751
    .line 752
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 753
    .line 754
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 755
    .line 756
    .line 757
    move-result-object p3

    .line 758
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->g()Ljava/util/Iterator;

    .line 759
    .line 760
    .line 761
    move-result-object p1

    .line 762
    if-eqz p1, :cond_12

    .line 763
    .line 764
    :cond_10
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 765
    .line 766
    .line 767
    move-result v0

    .line 768
    if-eqz v0, :cond_12

    .line 769
    .line 770
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v0

    .line 774
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 775
    .line 776
    invoke-virtual {p2, p0, v0}, Lcom/google/android/gms/internal/measurement/m2;->e(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 777
    .line 778
    .line 779
    move-object v0, p3

    .line 780
    check-cast v0, Lcom/google/android/gms/internal/measurement/g;

    .line 781
    .line 782
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 783
    .line 784
    .line 785
    move-result-object v0

    .line 786
    instance-of v1, v0, Lcom/google/android/gms/internal/measurement/k;

    .line 787
    .line 788
    if-eqz v1, :cond_10

    .line 789
    .line 790
    check-cast v0, Lcom/google/android/gms/internal/measurement/k;

    .line 791
    .line 792
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 793
    .line 794
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 795
    .line 796
    .line 797
    move-result v1

    .line 798
    if-eqz v1, :cond_11

    .line 799
    .line 800
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 801
    .line 802
    goto :goto_5

    .line 803
    :cond_11
    iget-object v1, v0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 804
    .line 805
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 806
    .line 807
    .line 808
    move-result v1

    .line 809
    if-eqz v1, :cond_10

    .line 810
    .line 811
    goto :goto_5

    .line 812
    :cond_12
    sget-object v0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 813
    .line 814
    :goto_5
    return-object v0

    .line 815
    :cond_13
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 816
    .line 817
    const-string p1, "Variable name in FOR_IN must be a string"

    .line 818
    .line 819
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 820
    .line 821
    .line 822
    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
