.class public final Lcom/google/android/gms/internal/measurement/p4;
.super Lcom/google/android/gms/internal/measurement/p;
.source "MusicApp"


# instance fields
.field public final b:Lcom/google/android/gms/internal/measurement/d;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/p4;->b:Lcom/google/android/gms/internal/measurement/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
    .locals 12

    .line 1
    const-string v0, "setEventName"

    .line 2
    .line 3
    const-string v1, "setParamValue"

    .line 4
    .line 5
    const-string v2, "getParams"

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const-string v4, "getParamValue"

    .line 9
    .line 10
    const-string v5, "getTimestamp"

    .line 11
    .line 12
    const-string v6, "getEventName"

    .line 13
    .line 14
    const/4 v7, 0x1

    .line 15
    iget-object v8, p0, Lcom/google/android/gms/internal/measurement/p4;->b:Lcom/google/android/gms/internal/measurement/d;

    .line 16
    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v10, -0x1

    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v11

    .line 23
    sparse-switch v11, :sswitch_data_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v11

    .line 31
    if-nez v11, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v10, 0x5

    .line 35
    goto :goto_0

    .line 36
    :sswitch_1
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v11

    .line 40
    if-nez v11, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v10, 0x4

    .line 44
    goto :goto_0

    .line 45
    :sswitch_2
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v11

    .line 49
    if-nez v11, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v10, 0x3

    .line 53
    goto :goto_0

    .line 54
    :sswitch_3
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v11

    .line 58
    if-nez v11, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    move v10, v3

    .line 62
    goto :goto_0

    .line 63
    :sswitch_4
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    if-nez v11, :cond_4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    move v10, v7

    .line 71
    goto :goto_0

    .line 72
    :sswitch_5
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    if-nez v11, :cond_5

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_5
    move v10, v9

    .line 80
    :goto_0
    packed-switch v10, :pswitch_data_0

    .line 81
    .line 82
    .line 83
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/gms/internal/measurement/p;->r(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :pswitch_0
    invoke-static {v7, v0, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 96
    .line 97
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 98
    .line 99
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    sget-object p1, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 104
    .line 105
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/measurement/x;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-nez p1, :cond_6

    .line 110
    .line 111
    sget-object p1, Lcom/google/android/gms/internal/measurement/q;->w:Lcom/google/android/gms/internal/measurement/o;

    .line 112
    .line 113
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/measurement/o;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_6

    .line 118
    .line 119
    iget-object p1, v8, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 120
    .line 121
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    iput-object p2, p1, Lcom/google/android/gms/internal/measurement/e;->a:Ljava/lang/String;

    .line 126
    .line 127
    new-instance p1, Lcom/google/android/gms/internal/measurement/s;

    .line 128
    .line 129
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-object p1

    .line 137
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 138
    .line 139
    const-string p1, "Illegal event name"

    .line 140
    .line 141
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p0

    .line 145
    :pswitch_1
    invoke-static {v3, v1, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 153
    .line 154
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 155
    .line 156
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, Lcom/google/android/gms/internal/measurement/q;

    .line 169
    .line 170
    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 171
    .line 172
    invoke-virtual {p3, p2, p1}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    iget-object p2, v8, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 177
    .line 178
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/z1;->c(Lcom/google/android/gms/internal/measurement/q;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p3

    .line 182
    iget-object p2, p2, Lcom/google/android/gms/internal/measurement/e;->c:Ljava/util/HashMap;

    .line 183
    .line 184
    if-nez p3, :cond_7

    .line 185
    .line 186
    invoke-virtual {p2, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    return-object p1

    .line 190
    :cond_7
    invoke-virtual {p2, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {p0, v0, p3}, Lcom/google/android/gms/internal/measurement/e;->a(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p3

    .line 198
    invoke-virtual {p2, p0, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    return-object p1

    .line 202
    :pswitch_2
    invoke-static {v9, v2, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 203
    .line 204
    .line 205
    iget-object p0, v8, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 206
    .line 207
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/e;->c:Ljava/util/HashMap;

    .line 208
    .line 209
    new-instance p1, Lcom/google/android/gms/internal/measurement/p;

    .line 210
    .line 211
    invoke-direct {p1}, Lcom/google/android/gms/internal/measurement/p;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 223
    .line 224
    .line 225
    move-result p3

    .line 226
    if-eqz p3, :cond_8

    .line 227
    .line 228
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p3

    .line 232
    check-cast p3, Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {p0, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/Y2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/q;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {p1, p3, v0}, Lcom/google/android/gms/internal/measurement/p;->s(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_8
    return-object p1

    .line 247
    :pswitch_3
    invoke-static {v7, v4, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    check-cast p0, Lcom/google/android/gms/internal/measurement/q;

    .line 255
    .line 256
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 257
    .line 258
    invoke-virtual {p1, p2, p0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    iget-object p1, v8, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 267
    .line 268
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/e;->c:Ljava/util/HashMap;

    .line 269
    .line 270
    invoke-virtual {p1, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result p2

    .line 274
    if-eqz p2, :cond_9

    .line 275
    .line 276
    invoke-virtual {p1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    goto :goto_2

    .line 281
    :cond_9
    const/4 p0, 0x0

    .line 282
    :goto_2
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/Y2;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/q;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    return-object p0

    .line 287
    :pswitch_4
    invoke-static {v9, v5, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 288
    .line 289
    .line 290
    iget-object p0, v8, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 291
    .line 292
    new-instance p1, Lcom/google/android/gms/internal/measurement/j;

    .line 293
    .line 294
    iget-wide p2, p0, Lcom/google/android/gms/internal/measurement/e;->b:J

    .line 295
    .line 296
    long-to-double p2, p2

    .line 297
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/measurement/j;-><init>(Ljava/lang/Double;)V

    .line 302
    .line 303
    .line 304
    return-object p1

    .line 305
    :pswitch_5
    invoke-static {v9, v6, p3}, Lcom/google/android/gms/internal/measurement/z1;->e(ILjava/lang/String;Ljava/util/List;)V

    .line 306
    .line 307
    .line 308
    iget-object p0, v8, Lcom/google/android/gms/internal/measurement/d;->b:Lcom/google/android/gms/internal/measurement/e;

    .line 309
    .line 310
    new-instance p1, Lcom/google/android/gms/internal/measurement/s;

    .line 311
    .line 312
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/e;->a:Ljava/lang/String;

    .line 313
    .line 314
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    return-object p1

    .line 318
    nop

    .line 319
    :sswitch_data_0
    .sparse-switch
        0x149f58f -> :sswitch_5
        0x2b69a60 -> :sswitch_4
        0x8bc90da -> :sswitch_3
        0x29c21c7c -> :sswitch_2
        0x36e0dee6 -> :sswitch_1
        0x5d9db603 -> :sswitch_0
    .end sparse-switch

    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
