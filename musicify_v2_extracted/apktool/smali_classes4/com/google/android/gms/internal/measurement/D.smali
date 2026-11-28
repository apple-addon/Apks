.class public final Lcom/google/android/gms/internal/measurement/D;
.super Lcom/google/android/gms/internal/measurement/y;
.source "MusicApp"


# direct methods
.method public static c(Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/r;
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/T;->zzx:Lcom/google/android/gms/internal/measurement/T;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/measurement/z1;->k(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 15
    .line 16
    invoke-virtual {v2, p0, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/google/android/gms/internal/measurement/q;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 28
    .line 29
    invoke-virtual {v3, p0, v2}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    instance-of v3, v2, Lcom/google/android/gms/internal/measurement/g;

    .line 34
    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    check-cast v2, Lcom/google/android/gms/internal/measurement/g;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/g;->I()Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    new-instance v3, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-le v4, v1, :cond_0

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-interface {p1, v1, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    :cond_0
    new-instance p1, Lcom/google/android/gms/internal/measurement/r;

    .line 63
    .line 64
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {p1, v0, v2, v3, p0}, Lcom/google/android/gms/internal/measurement/r;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lcom/google/android/gms/internal/measurement/m2;)V

    .line 69
    .line 70
    .line 71
    return-object p1

    .line 72
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const-string v0, "FN requires an ArrayValue of parameter names found "

    .line 83
    .line 84
    invoke-static {v0, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
    .locals 7

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/F;->a:[I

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
    const-string v1, "return"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x3

    .line 17
    const/4 v4, 0x2

    .line 18
    const/4 v5, 0x1

    .line 19
    const/4 v6, 0x0

    .line 20
    packed-switch v0, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/y;->b(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v2

    .line 27
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbf:Lcom/google/android/gms/internal/measurement/T;

    .line 28
    .line 29
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 37
    .line 38
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 39
    .line 40
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->f()Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 59
    .line 60
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 61
    .line 62
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_0
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 72
    .line 73
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 74
    .line 75
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :pswitch_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbe:Lcom/google/android/gms/internal/measurement/T;

    .line 81
    .line 82
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 90
    .line 91
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 92
    .line 93
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 102
    .line 103
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 104
    .line 105
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 114
    .line 115
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 116
    .line 117
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 118
    .line 119
    .line 120
    move-result-object p3

    .line 121
    instance-of v0, p1, Lcom/google/android/gms/internal/measurement/g;

    .line 122
    .line 123
    if-eqz v0, :cond_8

    .line 124
    .line 125
    instance-of v0, p3, Lcom/google/android/gms/internal/measurement/g;

    .line 126
    .line 127
    if-eqz v0, :cond_7

    .line 128
    .line 129
    check-cast p1, Lcom/google/android/gms/internal/measurement/g;

    .line 130
    .line 131
    check-cast p3, Lcom/google/android/gms/internal/measurement/g;

    .line 132
    .line 133
    move v0, v6

    .line 134
    :goto_0
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-ge v6, v2, :cond_4

    .line 139
    .line 140
    if-nez v0, :cond_1

    .line 141
    .line 142
    invoke-virtual {p1, v6}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    iget-object v3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 147
    .line 148
    invoke-virtual {v3, p2, v2}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-eqz v2, :cond_3

    .line 157
    .line 158
    :cond_1
    invoke-virtual {p3, v6}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    iget-object v2, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 163
    .line 164
    invoke-virtual {v2, p2, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    instance-of v2, v0, Lcom/google/android/gms/internal/measurement/k;

    .line 169
    .line 170
    if-eqz v2, :cond_2

    .line 171
    .line 172
    move-object p0, v0

    .line 173
    check-cast p0, Lcom/google/android/gms/internal/measurement/k;

    .line 174
    .line 175
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 176
    .line 177
    const-string p1, "break"

    .line 178
    .line 179
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    if-nez p0, :cond_6

    .line 184
    .line 185
    return-object v0

    .line 186
    :cond_2
    move v0, v5

    .line 187
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_4
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    add-int/2addr p0, v5

    .line 195
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-ne p0, v0, :cond_6

    .line 200
    .line 201
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/g;->A()I

    .line 202
    .line 203
    .line 204
    move-result p0

    .line 205
    invoke-virtual {p3, p0}, Lcom/google/android/gms/internal/measurement/g;->u(I)Lcom/google/android/gms/internal/measurement/q;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 210
    .line 211
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/k;

    .line 216
    .line 217
    if-eqz p1, :cond_6

    .line 218
    .line 219
    move-object p1, p0

    .line 220
    check-cast p1, Lcom/google/android/gms/internal/measurement/k;

    .line 221
    .line 222
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/k;->b:Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result p2

    .line 228
    if-nez p2, :cond_5

    .line 229
    .line 230
    const-string p2, "continue"

    .line 231
    .line 232
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result p1

    .line 236
    if-eqz p1, :cond_6

    .line 237
    .line 238
    :cond_5
    return-object p0

    .line 239
    :cond_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 240
    .line 241
    return-object p0

    .line 242
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 243
    .line 244
    const-string p1, "Malformed SWITCH statement, case statements are not a list"

    .line 245
    .line 246
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 251
    .line 252
    const-string p1, "Malformed SWITCH statement, cases are not a list"

    .line 253
    .line 254
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw p0

    .line 258
    :pswitch_2
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 259
    .line 260
    .line 261
    move-result p0

    .line 262
    if-eqz p0, :cond_9

    .line 263
    .line 264
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->B:Lcom/google/android/gms/internal/measurement/k;

    .line 265
    .line 266
    return-object p0

    .line 267
    :cond_9
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzbb:Lcom/google/android/gms/internal/measurement/T;

    .line 268
    .line 269
    invoke-static {p0, v5, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 270
    .line 271
    .line 272
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 277
    .line 278
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 279
    .line 280
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    new-instance p1, Lcom/google/android/gms/internal/measurement/k;

    .line 285
    .line 286
    invoke-direct {p1, v1, p0}, Lcom/google/android/gms/internal/measurement/k;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 287
    .line 288
    .line 289
    return-object p1

    .line 290
    :pswitch_3
    new-instance p0, Lcom/google/android/gms/internal/measurement/g;

    .line 291
    .line 292
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/measurement/g;-><init>(Ljava/util/List;)V

    .line 293
    .line 294
    .line 295
    return-object p0

    .line 296
    :pswitch_4
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzam:Lcom/google/android/gms/internal/measurement/T;

    .line 297
    .line 298
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->k(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 299
    .line 300
    .line 301
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 306
    .line 307
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 308
    .line 309
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 318
    .line 319
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 320
    .line 321
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-le v0, v4, :cond_a

    .line 330
    .line 331
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p3

    .line 335
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 336
    .line 337
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 338
    .line 339
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    :cond_a
    sget-object p3, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 344
    .line 345
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->f()Ljava/lang/Boolean;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 350
    .line 351
    .line 352
    move-result p0

    .line 353
    if-eqz p0, :cond_b

    .line 354
    .line 355
    check-cast p1, Lcom/google/android/gms/internal/measurement/g;

    .line 356
    .line 357
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 358
    .line 359
    .line 360
    move-result-object p0

    .line 361
    goto :goto_1

    .line 362
    :cond_b
    if-eqz v2, :cond_c

    .line 363
    .line 364
    check-cast v2, Lcom/google/android/gms/internal/measurement/g;

    .line 365
    .line 366
    invoke-virtual {p2, v2}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    goto :goto_1

    .line 371
    :cond_c
    move-object p0, p3

    .line 372
    :goto_1
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/k;

    .line 373
    .line 374
    if-eqz p1, :cond_d

    .line 375
    .line 376
    return-object p0

    .line 377
    :cond_d
    return-object p3

    .line 378
    :pswitch_5
    invoke-static {p2, p3}, Lcom/google/android/gms/internal/measurement/D;->c(Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/r;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    return-object p0

    .line 383
    :pswitch_6
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzt:Lcom/google/android/gms/internal/measurement/T;

    .line 384
    .line 385
    invoke-static {p0, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->k(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 386
    .line 387
    .line 388
    invoke-static {p2, p3}, Lcom/google/android/gms/internal/measurement/D;->c(Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/r;

    .line 389
    .line 390
    .line 391
    move-result-object p0

    .line 392
    iget-object p1, p0, Lcom/google/android/gms/internal/measurement/m;->a:Ljava/lang/String;

    .line 393
    .line 394
    if-nez p1, :cond_e

    .line 395
    .line 396
    const-string p1, ""

    .line 397
    .line 398
    invoke-virtual {p2, p1, p0}, Lcom/google/android/gms/internal/measurement/m2;->g(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 399
    .line 400
    .line 401
    return-object p0

    .line 402
    :cond_e
    invoke-virtual {p2, p1, p0}, Lcom/google/android/gms/internal/measurement/m2;->g(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 403
    .line 404
    .line 405
    return-object p0

    .line 406
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzm:Lcom/google/android/gms/internal/measurement/T;

    .line 407
    .line 408
    invoke-static {p0, v6, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 409
    .line 410
    .line 411
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->z:Lcom/google/android/gms/internal/measurement/k;

    .line 412
    .line 413
    return-object p0

    .line 414
    :pswitch_8
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 415
    .line 416
    .line 417
    move-result p0

    .line 418
    if-nez p0, :cond_f

    .line 419
    .line 420
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object p0

    .line 424
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 425
    .line 426
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 427
    .line 428
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 429
    .line 430
    .line 431
    move-result-object p0

    .line 432
    instance-of p1, p0, Lcom/google/android/gms/internal/measurement/g;

    .line 433
    .line 434
    if-eqz p1, :cond_f

    .line 435
    .line 436
    check-cast p0, Lcom/google/android/gms/internal/measurement/g;

    .line 437
    .line 438
    invoke-virtual {p2, p0}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    return-object p0

    .line 443
    :cond_f
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 444
    .line 445
    return-object p0

    .line 446
    :pswitch_9
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzm:Lcom/google/android/gms/internal/measurement/T;

    .line 447
    .line 448
    invoke-static {p0, v6, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 449
    .line 450
    .line 451
    sget-object p0, Lcom/google/android/gms/internal/measurement/q;->A:Lcom/google/android/gms/internal/measurement/k;

    .line 452
    .line 453
    return-object p0

    .line 454
    :pswitch_a
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/m2;->d()Lcom/google/android/gms/internal/measurement/m2;

    .line 455
    .line 456
    .line 457
    move-result-object p0

    .line 458
    new-instance p1, Lcom/google/android/gms/internal/measurement/g;

    .line 459
    .line 460
    invoke-direct {p1, p3}, Lcom/google/android/gms/internal/measurement/g;-><init>(Ljava/util/List;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/m2;->a(Lcom/google/android/gms/internal/measurement/g;)Lcom/google/android/gms/internal/measurement/q;

    .line 464
    .line 465
    .line 466
    move-result-object p0

    .line 467
    return-object p0

    .line 468
    :pswitch_b
    sget-object p0, Lcom/google/android/gms/internal/measurement/T;->zzc:Lcom/google/android/gms/internal/measurement/T;

    .line 469
    .line 470
    invoke-static {p0, v3, p3}, Lcom/google/android/gms/internal/measurement/z1;->f(Lcom/google/android/gms/internal/measurement/T;ILjava/util/ArrayList;)V

    .line 471
    .line 472
    .line 473
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object p0

    .line 477
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 478
    .line 479
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 480
    .line 481
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 482
    .line 483
    .line 484
    move-result-object p0

    .line 485
    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object p1

    .line 489
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 490
    .line 491
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 492
    .line 493
    invoke-virtual {v0, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 494
    .line 495
    .line 496
    move-result-object p1

    .line 497
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object p1

    .line 501
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object p3

    .line 505
    check-cast p3, Lcom/google/android/gms/internal/measurement/q;

    .line 506
    .line 507
    iget-object v0, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 508
    .line 509
    invoke-virtual {v0, p2, p3}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 510
    .line 511
    .line 512
    move-result-object p3

    .line 513
    instance-of v0, p3, Lcom/google/android/gms/internal/measurement/g;

    .line 514
    .line 515
    if-eqz v0, :cond_11

    .line 516
    .line 517
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 518
    .line 519
    .line 520
    move-result v0

    .line 521
    if-nez v0, :cond_10

    .line 522
    .line 523
    check-cast p3, Lcom/google/android/gms/internal/measurement/g;

    .line 524
    .line 525
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/g;->I()Ljava/util/ArrayList;

    .line 526
    .line 527
    .line 528
    move-result-object p3

    .line 529
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/gms/internal/measurement/q;->r(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;

    .line 530
    .line 531
    .line 532
    move-result-object p0

    .line 533
    return-object p0

    .line 534
    :cond_10
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 535
    .line 536
    const-string p1, "Function name for apply is undefined"

    .line 537
    .line 538
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    throw p0

    .line 542
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 543
    .line 544
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 545
    .line 546
    .line 547
    move-result-object p1

    .line 548
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object p1

    .line 552
    const-string p2, "Function arguments for Apply are not a list found "

    .line 553
    .line 554
    invoke-static {p2, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object p1

    .line 558
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    throw p0

    .line 562
    nop

    .line 563
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_8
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
