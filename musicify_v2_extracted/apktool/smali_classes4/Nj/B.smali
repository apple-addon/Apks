.class public final synthetic LNj/B;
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
    iput p1, p0, LNj/B;->a:I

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
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, LNj/B;->a:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v0, p1

    .line 9
    .line 10
    check-cast v0, Lw1/L;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-static {v0, v1}, Lw1/H;->n(Lw1/L;I)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object v0

    .line 19
    :pswitch_0
    move-object/from16 v0, p1

    .line 20
    .line 21
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->c(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)Lkotlin/Unit;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :pswitch_1
    invoke-static/range {p1 .. p1}, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;->a(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :pswitch_2
    move-object/from16 v0, p1

    .line 38
    .line 39
    check-cast v0, Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->i(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0

    .line 46
    :pswitch_3
    move-object/from16 v0, p1

    .line 47
    .line 48
    check-cast v0, Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;->a(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0

    .line 55
    :pswitch_4
    move-object/from16 v0, p1

    .line 56
    .line 57
    check-cast v0, Lz1/c$d;

    .line 58
    .line 59
    iget-object v1, v0, Lz1/c$d;->a:Ljava/lang/Object;

    .line 60
    .line 61
    instance-of v2, v1, Lz1/o;

    .line 62
    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation"

    .line 66
    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    check-cast v1, Lz1/o;

    .line 71
    .line 72
    invoke-virtual {v1}, Lz1/o;->b()Lz1/S;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    iget-object v3, v1, Lz1/S;->a:Lz1/L;

    .line 79
    .line 80
    if-nez v3, :cond_0

    .line 81
    .line 82
    iget-object v3, v1, Lz1/S;->b:Lz1/L;

    .line 83
    .line 84
    if-nez v3, :cond_0

    .line 85
    .line 86
    iget-object v3, v1, Lz1/S;->c:Lz1/L;

    .line 87
    .line 88
    if-nez v3, :cond_0

    .line 89
    .line 90
    iget-object v1, v1, Lz1/S;->d:Lz1/L;

    .line 91
    .line 92
    if-nez v1, :cond_0

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    new-instance v1, Lz1/c$d;

    .line 96
    .line 97
    iget-object v3, v0, Lz1/c$d;->a:Ljava/lang/Object;

    .line 98
    .line 99
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast v3, Lz1/o;

    .line 103
    .line 104
    invoke-virtual {v3}, Lz1/o;->b()Lz1/S;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-eqz v2, :cond_1

    .line 109
    .line 110
    iget-object v2, v2, Lz1/S;->a:Lz1/L;

    .line 111
    .line 112
    if-nez v2, :cond_2

    .line 113
    .line 114
    :cond_1
    new-instance v3, Lz1/L;

    .line 115
    .line 116
    const/16 v20, 0x0

    .line 117
    .line 118
    const/16 v21, 0x0

    .line 119
    .line 120
    const-wide/16 v4, 0x0

    .line 121
    .line 122
    const-wide/16 v6, 0x0

    .line 123
    .line 124
    const/4 v8, 0x0

    .line 125
    const/4 v9, 0x0

    .line 126
    const/4 v10, 0x0

    .line 127
    const/4 v11, 0x0

    .line 128
    const/4 v12, 0x0

    .line 129
    const-wide/16 v13, 0x0

    .line 130
    .line 131
    const/4 v15, 0x0

    .line 132
    const/16 v16, 0x0

    .line 133
    .line 134
    const/16 v17, 0x0

    .line 135
    .line 136
    const-wide/16 v18, 0x0

    .line 137
    .line 138
    const v22, 0xffff

    .line 139
    .line 140
    .line 141
    invoke-direct/range {v3 .. v22}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 142
    .line 143
    .line 144
    move-object v2, v3

    .line 145
    :cond_2
    iget v3, v0, Lz1/c$d;->b:I

    .line 146
    .line 147
    iget v4, v0, Lz1/c$d;->c:I

    .line 148
    .line 149
    invoke-direct {v1, v3, v4, v2}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    filled-new-array {v0, v1}, [Lz1/c$d;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {v0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    goto :goto_1

    .line 161
    :cond_3
    :goto_0
    filled-new-array {v0}, [Lz1/c$d;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-static {v0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    :goto_1
    return-object v0

    .line 170
    :pswitch_5
    move-object/from16 v0, p1

    .line 171
    .line 172
    check-cast v0, Ljava/util/List;

    .line 173
    .line 174
    new-instance v1, LU/L;

    .line 175
    .line 176
    const/4 v2, 0x0

    .line 177
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Ljava/lang/Number;

    .line 182
    .line 183
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    const/4 v3, 0x1

    .line 188
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    check-cast v0, Ljava/lang/Number;

    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    invoke-direct {v1, v2, v0}, LU/L;-><init>(II)V

    .line 199
    .line 200
    .line 201
    return-object v1

    .line 202
    :pswitch_6
    move-object/from16 v0, p1

    .line 203
    .line 204
    check-cast v0, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 205
    .line 206
    const-string v1, "errorCode"

    .line 207
    .line 208
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsfacade/ErrorCode;->getValue()Lcom/apple/mediaservices/amsfacade/Error;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsfacade/ErrorCode;->getValue()Lcom/apple/mediaservices/amsfacade/Error;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    sget-object v2, Lcom/apple/mediaservices/amsfacade/Error;->Success:Lcom/apple/mediaservices/amsfacade/Error;

    .line 223
    .line 224
    if-ne v1, v2, :cond_4

    .line 225
    .line 226
    sget-object v0, LX6/e;->a:LX6/e;

    .line 227
    .line 228
    sget-object v1, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    sget-object v0, LX6/e;->c:LQj/y0;

    .line 234
    .line 235
    invoke-virtual {v0, v1}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    sget-object v2, LX6/e;->j:LQj/o0;

    .line 239
    .line 240
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 241
    .line 242
    invoke-virtual {v2, v3}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    new-instance v2, LP9/a;

    .line 246
    .line 247
    sget-object v3, Lcom/apple/android/music/viewmodel/e;->ACCOUNT_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 248
    .line 249
    const/4 v4, 0x0

    .line 250
    invoke-direct {v2, v3, v4}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    invoke-static {v2}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v1}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    goto :goto_2

    .line 260
    :cond_4
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsfacade/ErrorCode;->getValue()Lcom/apple/mediaservices/amsfacade/Error;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsfacade/ErrorCode;->getServerCode()Ljava/lang/Integer;

    .line 265
    .line 266
    .line 267
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-eqz v1, :cond_5

    .line 283
    .line 284
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsfacade/ErrorCode;->getValue()Lcom/apple/mediaservices/amsfacade/Error;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->UserCancelled:Lcom/apple/mediaservices/amsfacade/Error;

    .line 289
    .line 290
    if-ne v0, v1, :cond_5

    .line 291
    .line 292
    sget-object v0, LX6/e;->a:LX6/e;

    .line 293
    .line 294
    sget-object v1, Lcom/apple/android/music/storeapi/model/Error;->ReAuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 295
    .line 296
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    sget-object v0, LX6/e;->e:LQj/y0;

    .line 300
    .line 301
    invoke-virtual {v0, v1}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    goto :goto_2

    .line 305
    :cond_5
    sget-object v0, LX6/e;->a:LX6/e;

    .line 306
    .line 307
    sget-object v1, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 308
    .line 309
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    .line 311
    .line 312
    sget-object v0, LX6/e;->c:LQj/y0;

    .line 313
    .line 314
    invoke-virtual {v0, v1}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 318
    .line 319
    return-object v0

    .line 320
    :pswitch_7
    move-object/from16 v0, p1

    .line 321
    .line 322
    check-cast v0, Lei/e$a;

    .line 323
    .line 324
    instance-of v1, v0, LNj/C;

    .line 325
    .line 326
    if-eqz v1, :cond_6

    .line 327
    .line 328
    check-cast v0, LNj/C;

    .line 329
    .line 330
    goto :goto_3

    .line 331
    :cond_6
    const/4 v0, 0x0

    .line 332
    :goto_3
    return-object v0

    .line 333
    :pswitch_data_0
    .packed-switch 0x0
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
