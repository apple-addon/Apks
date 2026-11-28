.class public final synthetic Lb0/x1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lb0/x1;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    iget p0, p0, Lb0/x1;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p1, Ljava/util/List;

    .line 19
    .line 20
    new-instance p0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, Ljava/util/Collection;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    :goto_0
    if-ge v3, v0, :cond_2

    .line 37
    .line 38
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v4, Lz1/H;->B:LL0/u;

    .line 43
    .line 44
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_1

    .line 51
    .line 52
    :cond_0
    move-object v1, v2

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    if-eqz v1, :cond_0

    .line 55
    .line 56
    iget-object v4, v4, LL0/u;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v4, Loi/l;

    .line 59
    .line 60
    invoke-interface {v4, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, LG1/b;

    .line 65
    .line 66
    :goto_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    new-instance p1, LG1/c;

    .line 76
    .line 77
    invoke-direct {p1, p0}, LG1/c;-><init>(Ljava/util/List;)V

    .line 78
    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_0
    move-object v0, p1

    .line 82
    check-cast v0, LX0/c;

    .line 83
    .line 84
    const-string p0, "$this$onDrawWithContent"

    .line 85
    .line 86
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x0

    .line 93
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    sget-wide v1, LV0/y;->e:J

    .line 98
    .line 99
    new-instance p1, LV0/y;

    .line 100
    .line 101
    invoke-direct {p1, v1, v2}, LV0/y;-><init>(J)V

    .line 102
    .line 103
    .line 104
    new-instance v3, Lkotlin/Pair;

    .line 105
    .line 106
    invoke-direct {v3, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    const/high16 p0, 0x3f000000    # 0.5f

    .line 110
    .line 111
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    const p1, 0x3f666666    # 0.9f

    .line 116
    .line 117
    .line 118
    invoke-static {v1, v2, p1}, LV0/y;->b(JF)J

    .line 119
    .line 120
    .line 121
    move-result-wide v4

    .line 122
    new-instance p1, LV0/y;

    .line 123
    .line 124
    invoke-direct {p1, v4, v5}, LV0/y;-><init>(J)V

    .line 125
    .line 126
    .line 127
    new-instance v4, Lkotlin/Pair;

    .line 128
    .line 129
    invoke-direct {v4, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    const/high16 p0, 0x3f800000    # 1.0f

    .line 133
    .line 134
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    const p1, 0x3f19999a    # 0.6f

    .line 139
    .line 140
    .line 141
    invoke-static {v1, v2, p1}, LV0/y;->b(JF)J

    .line 142
    .line 143
    .line 144
    move-result-wide v1

    .line 145
    new-instance p1, LV0/y;

    .line 146
    .line 147
    invoke-direct {p1, v1, v2}, LV0/y;-><init>(J)V

    .line 148
    .line 149
    .line 150
    new-instance v1, Lkotlin/Pair;

    .line 151
    .line 152
    invoke-direct {v1, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    filled-new-array {v3, v4, v1}, [Lkotlin/Pair;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    const-wide/16 v6, 0x0

    .line 160
    .line 161
    const/16 v10, 0xe

    .line 162
    .line 163
    const-wide/16 v8, 0x0

    .line 164
    .line 165
    invoke-static/range {v5 .. v10}, LV0/v$a;->d([Lkotlin/Pair;JJI)LV0/S;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    const/4 v7, 0x0

    .line 170
    const/16 v10, 0x3e

    .line 171
    .line 172
    const-wide/16 v2, 0x0

    .line 173
    .line 174
    const-wide/16 v4, 0x0

    .line 175
    .line 176
    const/4 v6, 0x0

    .line 177
    const/4 v8, 0x0

    .line 178
    const/4 v9, 0x6

    .line 179
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0

    .line 185
    :pswitch_1
    check-cast p1, LU0/c;

    .line 186
    .line 187
    iget-wide v2, p1, LU0/c;->a:J

    .line 188
    .line 189
    const-wide v4, 0x7fffffff7fffffffL

    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    and-long/2addr v4, v2

    .line 195
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    cmp-long p0, v4, v6

    .line 201
    .line 202
    if-eqz p0, :cond_3

    .line 203
    .line 204
    new-instance p0, LI/p;

    .line 205
    .line 206
    const/16 v4, 0x20

    .line 207
    .line 208
    shr-long/2addr v2, v4

    .line 209
    long-to-int v2, v2

    .line 210
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    iget-wide v3, p1, LU0/c;->a:J

    .line 215
    .line 216
    and-long/2addr v0, v3

    .line 217
    long-to-int p1, v0

    .line 218
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    invoke-direct {p0, v2, p1}, LI/p;-><init>(FF)V

    .line 223
    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_3
    sget-object p0, Lp0/X;->a:LI/p;

    .line 227
    .line 228
    :goto_2
    return-object p0

    .line 229
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 230
    .line 231
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->l(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    return-object p0

    .line 236
    :pswitch_3
    check-cast p1, Lgk/g;

    .line 237
    .line 238
    invoke-static {p1}, Lcom/apple/android/music/mli/MLIViewModel;->f(Lgk/g;)Lkotlin/Unit;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    return-object p0

    .line 243
    :pswitch_4
    check-cast p1, Lp0/g0;

    .line 244
    .line 245
    iget-object p0, p1, Lp0/k;->g:Lz1/c;

    .line 246
    .line 247
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 248
    .line 249
    iget-wide v4, p1, Lp0/k;->f:J

    .line 250
    .line 251
    sget v6, Lz1/W;->c:I

    .line 252
    .line 253
    and-long/2addr v4, v0

    .line 254
    long-to-int v4, v4

    .line 255
    const/4 v5, -0x1

    .line 256
    if-gtz v4, :cond_4

    .line 257
    .line 258
    :goto_3
    move p0, v5

    .line 259
    goto :goto_4

    .line 260
    :cond_4
    invoke-static {}, LFi/i;->i()Landroidx/emoji2/text/c;

    .line 261
    .line 262
    .line 263
    move-result-object v6

    .line 264
    if-nez v6, :cond_6

    .line 265
    .line 266
    if-gtz v4, :cond_5

    .line 267
    .line 268
    goto :goto_3

    .line 269
    :cond_5
    invoke-static {p0, v4, v5}, Ljava/lang/Character;->offsetByCodePoints(Ljava/lang/CharSequence;II)I

    .line 270
    .line 271
    .line 272
    move-result p0

    .line 273
    goto :goto_4

    .line 274
    :cond_6
    add-int/lit8 v7, v4, -0x1

    .line 275
    .line 276
    invoke-virtual {v6, v7, p0}, Landroidx/emoji2/text/c;->b(ILjava/lang/CharSequence;)I

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    if-gez v6, :cond_8

    .line 281
    .line 282
    if-gtz v4, :cond_7

    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_7
    invoke-static {p0, v4, v5}, Ljava/lang/Character;->offsetByCodePoints(Ljava/lang/CharSequence;II)I

    .line 286
    .line 287
    .line 288
    move-result p0

    .line 289
    goto :goto_4

    .line 290
    :cond_8
    move p0, v6

    .line 291
    :goto_4
    if-ne p0, v5, :cond_9

    .line 292
    .line 293
    goto :goto_5

    .line 294
    :cond_9
    new-instance v2, LE1/h;

    .line 295
    .line 296
    iget-wide v4, p1, Lp0/k;->f:J

    .line 297
    .line 298
    and-long/2addr v0, v4

    .line 299
    long-to-int p1, v0

    .line 300
    sub-int/2addr p1, p0

    .line 301
    invoke-direct {v2, p1, v3}, LE1/h;-><init>(II)V

    .line 302
    .line 303
    .line 304
    :goto_5
    return-object v2

    .line 305
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
