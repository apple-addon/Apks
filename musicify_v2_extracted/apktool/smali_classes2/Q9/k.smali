.class public final synthetic LQ9/k;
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
    iput p1, p0, LQ9/k;->a:I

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
    iget p0, p0, LQ9/k;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/String;

    .line 7
    .line 8
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->ADD:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;->serializer()Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->MOVE:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation$Companion;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation$Companion;->serializer()Lbk/c;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->REMOVE:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-eqz p0, :cond_2

    .line 69
    .line 70
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation$Companion;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation$Companion;->serializer()Lbk/c;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->RENAME_UPDATE:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eqz p0, :cond_3

    .line 92
    .line 93
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation$Companion;

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation$Companion;->serializer()Lbk/c;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    goto :goto_0

    .line 100
    :cond_3
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->REMOVE_ALL:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-eqz p0, :cond_4

    .line 115
    .line 116
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;->serializer()Lbk/c;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    :goto_0
    return-object p0

    .line 123
    :cond_4
    new-instance p0, Lbk/i;

    .line 124
    .line 125
    const-string v0, "Anthem Unknown type: "

    .line 126
    .line 127
    invoke-static {v0, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p0

    .line 135
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 136
    .line 137
    const-string p0, "$this$semantics"

    .line 138
    .line 139
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    sget-object p0, Lw1/H;->a:[Lvi/l;

    .line 143
    .line 144
    sget-object p0, Lw1/D;->h:Lw1/K;

    .line 145
    .line 146
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    return-object v0

    .line 152
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 153
    .line 154
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->b(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    return-object p0

    .line 159
    :pswitch_2
    check-cast p1, Lgk/g;

    .line 160
    .line 161
    invoke-static {p1}, Lcom/apple/android/music/mli/MLIViewModel;->i(Lgk/g;)Lkotlin/Unit;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :pswitch_3
    check-cast p1, LV/x;

    .line 167
    .line 168
    const-string p0, "$this$item"

    .line 169
    .line 170
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    const/16 p0, 0xc

    .line 174
    .line 175
    invoke-static {p0}, LGj/a;->b(I)J

    .line 176
    .line 177
    .line 178
    move-result-wide p0

    .line 179
    new-instance v0, LV/c;

    .line 180
    .line 181
    invoke-direct {v0, p0, p1}, LV/c;-><init>(J)V

    .line 182
    .line 183
    .line 184
    return-object v0

    .line 185
    :pswitch_4
    check-cast p1, Ljava/util/List;

    .line 186
    .line 187
    const-string p0, "it"

    .line 188
    .line 189
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    check-cast p1, Ljava/util/Collection;

    .line 193
    .line 194
    new-instance p0, LM0/q;

    .line 195
    .line 196
    invoke-direct {p0}, LM0/q;-><init>()V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, p1}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 200
    .line 201
    .line 202
    return-object p0

    .line 203
    :pswitch_5
    check-cast p1, Ljava/lang/Long;

    .line 204
    .line 205
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 206
    .line 207
    .line 208
    return-object p1

    .line 209
    :pswitch_6
    check-cast p1, Lo5/c;

    .line 210
    .line 211
    const-string p0, "statement"

    .line 212
    .line 213
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    new-instance p0, Lci/i;

    .line 217
    .line 218
    invoke-direct {p0}, Lci/i;-><init>()V

    .line 219
    .line 220
    .line 221
    :goto_1
    invoke-interface {p1}, Lo5/c;->H0()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_5

    .line 226
    .line 227
    const/4 v0, 0x0

    .line 228
    invoke-interface {p1, v0}, Lo5/c;->n0(I)J

    .line 229
    .line 230
    .line 231
    move-result-wide v0

    .line 232
    long-to-int v0, v0

    .line 233
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {p0, v0}, Lci/i;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    goto :goto_1

    .line 241
    :cond_5
    invoke-static {p0}, LG/b;->e(Lci/i;)Lci/i;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    return-object p0

    .line 246
    :pswitch_7
    check-cast p1, Lm1/y0$a;

    .line 247
    .line 248
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 249
    .line 250
    return-object p0

    .line 251
    :pswitch_8
    move-object v0, p1

    .line 252
    check-cast v0, LX0/c;

    .line 253
    .line 254
    const-string p0, "$this$drawWithContent"

    .line 255
    .line 256
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 260
    .line 261
    .line 262
    const/4 p0, 0x0

    .line 263
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    sget-wide v1, LV0/y;->b:J

    .line 268
    .line 269
    new-instance v3, LV0/y;

    .line 270
    .line 271
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 272
    .line 273
    .line 274
    new-instance v4, Lkotlin/Pair;

    .line 275
    .line 276
    invoke-direct {v4, p1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    const p1, 0x3f59999a    # 0.85f

    .line 280
    .line 281
    .line 282
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    new-instance v3, LV0/y;

    .line 287
    .line 288
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 289
    .line 290
    .line 291
    new-instance v1, Lkotlin/Pair;

    .line 292
    .line 293
    invoke-direct {v1, p1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    const/high16 p1, 0x3f800000    # 1.0f

    .line 297
    .line 298
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    sget-wide v2, LV0/y;->h:J

    .line 303
    .line 304
    new-instance v5, LV0/y;

    .line 305
    .line 306
    invoke-direct {v5, v2, v3}, LV0/y;-><init>(J)V

    .line 307
    .line 308
    .line 309
    new-instance v2, Lkotlin/Pair;

    .line 310
    .line 311
    invoke-direct {v2, p1, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    filled-new-array {v4, v1, v2}, [Lkotlin/Pair;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    const/16 v1, 0xe

    .line 319
    .line 320
    invoke-static {p1, p0, p0, v1}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    const/4 v8, 0x0

    .line 325
    const/4 v9, 0x6

    .line 326
    const-wide/16 v2, 0x0

    .line 327
    .line 328
    const-wide/16 v4, 0x0

    .line 329
    .line 330
    const/4 v6, 0x0

    .line 331
    const/4 v7, 0x0

    .line 332
    const/16 v10, 0x3e

    .line 333
    .line 334
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 335
    .line 336
    .line 337
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 338
    .line 339
    return-object p0

    .line 340
    nop

    .line 341
    :pswitch_data_0
    .packed-switch 0x0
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
