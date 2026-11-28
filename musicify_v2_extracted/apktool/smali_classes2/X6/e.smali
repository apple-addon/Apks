.class public final LX6/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LX6/e;

.field public static final b:Ljava/lang/String;

.field public static final c:LQj/y0;

.field public static final d:LQj/y0;

.field public static final e:LQj/y0;

.field public static final f:LQj/y0;

.field public static final g:LZj/c;

.field public static h:LNj/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:LQj/y0;

.field public static final j:LQj/o0;

.field public static final k:LQj/k0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LX6/e;

    .line 2
    .line 3
    invoke-direct {v0}, LX6/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LX6/e;->a:LX6/e;

    .line 7
    .line 8
    const-class v0, LX6/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LX6/e;->b:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sput-object v1, LX6/e;->c:LQj/y0;

    .line 22
    .line 23
    sput-object v1, LX6/e;->d:LQj/y0;

    .line 24
    .line 25
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sput-object v1, LX6/e;->e:LQj/y0;

    .line 30
    .line 31
    sput-object v1, LX6/e;->f:LQj/y0;

    .line 32
    .line 33
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sput-object v1, LX6/e;->g:LZj/c;

    .line 38
    .line 39
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sput-object v1, LX6/e;->i:LQj/y0;

    .line 46
    .line 47
    const/4 v1, 0x5

    .line 48
    const/4 v2, 0x0

    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-static {v2, v3, v0, v1}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, LX6/e;->j:LQj/o0;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, LX6/e;->k:LQj/k0;

    .line 61
    .line 62
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LX6/e;Lg7/b$a;Lgi/c;I)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p1, Lg7/b$a;->ORGANIC:Lg7/b$a;

    .line 6
    .line 7
    :cond_0
    const/4 p3, 0x0

    .line 8
    invoke-virtual {p0, p1, p3, p2}, LX6/e;->b(Lg7/b$a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method


# virtual methods
.method public final a(Lg7/b$a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p3, LX6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LX6/a;

    .line 7
    .line 8
    iget v1, v0, LX6/a;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LX6/a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LX6/a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LX6/a;-><init>(LX6/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LX6/a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LX6/a;->e:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    sget-object v3, LX6/e;->c:LQj/y0;

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x2

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    if-eq v1, v4, :cond_2

    .line 39
    .line 40
    if-ne v1, v5, :cond_1

    .line 41
    .line 42
    iget-object p1, v0, LX6/a;->b:Ljava/lang/String;

    .line 43
    .line 44
    iget-object p2, v0, LX6/a;->a:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, LX6/e;->e:LQj/y0;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    new-instance p0, Lyb/a;

    .line 75
    .line 76
    invoke-direct {p0}, Lyb/c;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Llb/a;->e()Lnb/a;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v6, "dialogContext"

    .line 92
    .line 93
    invoke-static {v6, p1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast v1, Lg7/b;

    .line 98
    .line 99
    iput-object p1, v1, Lg7/b;->b:Ljava/util/Map;

    .line 100
    .line 101
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Llb/a;->e()Lnb/a;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Lg7/b;

    .line 110
    .line 111
    iget-object p1, p1, Lg7/b;->b:Ljava/util/Map;

    .line 112
    .line 113
    if-eqz p1, :cond_4

    .line 114
    .line 115
    iput-object p1, p0, Lyb/c;->h:Ljava/util/Map;

    .line 116
    .line 117
    :cond_4
    sget-object p1, Lyb/c$b;->Authentication:Lyb/c$b;

    .line 118
    .line 119
    const-string v1, "kind"

    .line 120
    .line 121
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Lyb/c;->a:Lyb/c$b;

    .line 125
    .line 126
    :try_start_1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Llb/a;->e()Lnb/a;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    iput v4, v0, LX6/a;->e:I

    .line 135
    .line 136
    invoke-virtual {p1, p0, p2, v0}, Lnb/a;->f(Lyb/a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-ne p0, p3, :cond_5

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_5
    :goto_1
    check-cast p0, Lyb/d;

    .line 144
    .line 145
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :catch_0
    new-instance p0, Lyb/d;

    .line 150
    .line 151
    invoke-direct {p0}, Lyb/d;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-boolean v4, p0, Lyb/d;->c:Z

    .line 155
    .line 156
    :goto_2
    sget-object p0, LX6/e;->d:LQj/y0;

    .line 157
    .line 158
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-static {p1}, LNj/u0;->m(Lei/e;)Z

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_c

    .line 174
    .line 175
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    sget-object p2, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 180
    .line 181
    if-ne p1, p2, :cond_9

    .line 182
    .line 183
    new-instance p0, LP9/a;

    .line 184
    .line 185
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->ACCOUNT_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 186
    .line 187
    invoke-direct {p0, p1, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 191
    .line 192
    .line 193
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    if-eqz p0, :cond_6

    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Account;->getStoreFront()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    move-object p1, p0

    .line 212
    goto :goto_3

    .line 213
    :cond_6
    move-object p1, v2

    .line 214
    :goto_3
    sget-object p0, Lja/c;->a:Lja/c;

    .line 215
    .line 216
    iput-object p1, v0, LX6/a;->a:Ljava/lang/String;

    .line 217
    .line 218
    iput-object p1, v0, LX6/a;->b:Ljava/lang/String;

    .line 219
    .line 220
    iput v5, v0, LX6/a;->e:I

    .line 221
    .line 222
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    sget-object p2, Lja/c;->r:LO2/e$a;

    .line 230
    .line 231
    invoke-virtual {p0, p2, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    if-ne p0, p3, :cond_7

    .line 236
    .line 237
    :goto_4
    return-object p3

    .line 238
    :cond_7
    move-object p2, p1

    .line 239
    :goto_5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    if-nez p0, :cond_8

    .line 244
    .line 245
    new-instance p0, LP9/a;

    .line 246
    .line 247
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->STORE_FRONT_UPDATE:Lcom/apple/android/music/viewmodel/e;

    .line 248
    .line 249
    invoke-direct {p0, p1, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 253
    .line 254
    .line 255
    sget-object p0, Lja/c;->a:Lja/c;

    .line 256
    .line 257
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    .line 259
    .line 260
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    sget-object p1, Lja/c;->r:LO2/e$a;

    .line 265
    .line 266
    invoke-virtual {p0, p1, p2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    :cond_8
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 270
    .line 271
    return-object p0

    .line 272
    :cond_9
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    sget-object p2, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 277
    .line 278
    if-ne p1, p2, :cond_b

    .line 279
    .line 280
    invoke-static {}, LA/b;->g()Z

    .line 281
    .line 282
    .line 283
    move-result p0

    .line 284
    if-eqz p0, :cond_a

    .line 285
    .line 286
    new-instance p0, LP9/a;

    .line 287
    .line 288
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->ACCOUNT_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 289
    .line 290
    invoke-direct {p0, p1, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 294
    .line 295
    .line 296
    sget-object p0, LX6/e;->i:LQj/y0;

    .line 297
    .line 298
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    check-cast p0, Ljava/lang/Boolean;

    .line 303
    .line 304
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 305
    .line 306
    .line 307
    move-result p0

    .line 308
    goto :goto_6

    .line 309
    :cond_a
    const/4 p0, 0x0

    .line 310
    :goto_6
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    return-object p0

    .line 315
    :cond_b
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    :cond_c
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 323
    .line 324
    return-object p0
.end method

.method public final b(Lg7/b$a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p3, LX6/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LX6/b;

    .line 7
    .line 8
    iget v1, v0, LX6/b;->k:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LX6/b;->k:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LX6/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LX6/b;-><init>(LX6/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LX6/b;->h:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LX6/b;->k:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    packed-switch v2, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :pswitch_0
    iget p0, v0, LX6/b;->f:I

    .line 47
    .line 48
    iget-object p1, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Throwable;

    .line 51
    .line 52
    iget-object p2, v0, LX6/b;->a:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p2, LNj/r;

    .line 55
    .line 56
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_b

    .line 60
    .line 61
    :pswitch_1
    iget p0, v0, LX6/b;->f:I

    .line 62
    .line 63
    iget-object p1, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 64
    .line 65
    check-cast p1, Ljava/lang/Boolean;

    .line 66
    .line 67
    iget-object p2, v0, LX6/b;->a:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p2, LNj/r;

    .line 70
    .line 71
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_8

    .line 75
    .line 76
    :pswitch_2
    iget-boolean p0, v0, LX6/b;->g:Z

    .line 77
    .line 78
    iget-object p1, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 79
    .line 80
    check-cast p1, Ljava/lang/Boolean;

    .line 81
    .line 82
    iget-object p2, v0, LX6/b;->a:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p2, LNj/r;

    .line 85
    .line 86
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_5

    .line 90
    .line 91
    :pswitch_3
    iget-boolean p0, v0, LX6/b;->g:Z

    .line 92
    .line 93
    iget-object p1, v0, LX6/b;->a:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p1, LNj/r;

    .line 96
    .line 97
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    .line 99
    .line 100
    goto/16 :goto_4

    .line 101
    .line 102
    :catchall_0
    move-exception p2

    .line 103
    move-object v8, p2

    .line 104
    move-object p2, p1

    .line 105
    move-object p1, v8

    .line 106
    goto/16 :goto_9

    .line 107
    .line 108
    :pswitch_4
    iget p0, v0, LX6/b;->f:I

    .line 109
    .line 110
    iget-object p1, v0, LX6/b;->a:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p1, LNj/r;

    .line 113
    .line 114
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 115
    .line 116
    .line 117
    goto/16 :goto_3

    .line 118
    .line 119
    :catch_0
    move-object p2, p1

    .line 120
    goto/16 :goto_7

    .line 121
    .line 122
    :pswitch_5
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    return-object p3

    .line 126
    :pswitch_6
    iget-object p0, v0, LX6/b;->e:LZj/c;

    .line 127
    .line 128
    iget-object p1, v0, LX6/b;->d:LNj/s;

    .line 129
    .line 130
    iget-object p2, v0, LX6/b;->c:Landroid/os/Bundle;

    .line 131
    .line 132
    iget-object v2, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 133
    .line 134
    check-cast v2, Lg7/b$a;

    .line 135
    .line 136
    iget-object v7, v0, LX6/b;->a:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v7, LX6/e;

    .line 139
    .line 140
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :pswitch_7
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    new-instance p3, LNj/s;

    .line 148
    .line 149
    invoke-direct {p3}, LNj/s;-><init>()V

    .line 150
    .line 151
    .line 152
    iput-object p0, v0, LX6/b;->a:Ljava/lang/Object;

    .line 153
    .line 154
    iput-object p1, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 155
    .line 156
    iput-object p2, v0, LX6/b;->c:Landroid/os/Bundle;

    .line 157
    .line 158
    iput-object p3, v0, LX6/b;->d:LNj/s;

    .line 159
    .line 160
    sget-object v2, LX6/e;->g:LZj/c;

    .line 161
    .line 162
    iput-object v2, v0, LX6/b;->e:LZj/c;

    .line 163
    .line 164
    iput v5, v0, LX6/b;->k:I

    .line 165
    .line 166
    invoke-virtual {v2, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    if-ne v7, v1, :cond_1

    .line 171
    .line 172
    goto/16 :goto_a

    .line 173
    .line 174
    :cond_1
    move-object v7, p0

    .line 175
    move-object p0, v2

    .line 176
    move-object v2, p1

    .line 177
    move-object p1, p3

    .line 178
    :goto_1
    :try_start_2
    sget-object p3, LX6/e;->h:LNj/r;

    .line 179
    .line 180
    if-nez p3, :cond_2

    .line 181
    .line 182
    sput-object p1, LX6/e;->h:LNj/r;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 183
    .line 184
    move-object p3, p1

    .line 185
    goto :goto_2

    .line 186
    :catchall_1
    move-exception p1

    .line 187
    goto/16 :goto_c

    .line 188
    .line 189
    :cond_2
    :goto_2
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    if-eq p3, p1, :cond_4

    .line 193
    .line 194
    iput-object v6, v0, LX6/b;->a:Ljava/lang/Object;

    .line 195
    .line 196
    iput-object v6, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 197
    .line 198
    iput-object v6, v0, LX6/b;->c:Landroid/os/Bundle;

    .line 199
    .line 200
    iput-object v6, v0, LX6/b;->d:LNj/s;

    .line 201
    .line 202
    iput-object v6, v0, LX6/b;->e:LZj/c;

    .line 203
    .line 204
    iput v4, v0, LX6/b;->k:I

    .line 205
    .line 206
    invoke-interface {p3, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    if-ne p0, v1, :cond_3

    .line 211
    .line 212
    goto/16 :goto_a

    .line 213
    .line 214
    :cond_3
    return-object p0

    .line 215
    :cond_4
    :try_start_3
    iput-object p1, v0, LX6/b;->a:Ljava/lang/Object;

    .line 216
    .line 217
    iput-object v6, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 218
    .line 219
    iput-object v6, v0, LX6/b;->c:Landroid/os/Bundle;

    .line 220
    .line 221
    iput-object v6, v0, LX6/b;->d:LNj/s;

    .line 222
    .line 223
    iput-object v6, v0, LX6/b;->e:LZj/c;

    .line 224
    .line 225
    iput v3, v0, LX6/b;->f:I

    .line 226
    .line 227
    const/4 p0, 0x3

    .line 228
    iput p0, v0, LX6/b;->k:I

    .line 229
    .line 230
    invoke-virtual {v7, v2, p2, v0}, LX6/e;->a(Lg7/b$a;Landroid/os/Bundle;Lgi/c;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p3
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 234
    if-ne p3, v1, :cond_5

    .line 235
    .line 236
    goto/16 :goto_a

    .line 237
    .line 238
    :cond_5
    move p0, v3

    .line 239
    :goto_3
    :try_start_4
    check-cast p3, Ljava/lang/Boolean;

    .line 240
    .line 241
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 242
    .line 243
    .line 244
    move-result p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 245
    if-eqz p0, :cond_8

    .line 246
    .line 247
    :try_start_5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 248
    .line 249
    .line 250
    move-result-object p2

    .line 251
    invoke-virtual {p2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    invoke-interface {p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 256
    .line 257
    .line 258
    move-result p2

    .line 259
    if-eqz p2, :cond_7

    .line 260
    .line 261
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 262
    .line 263
    .line 264
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    invoke-virtual {p2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    invoke-interface {p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 273
    .line 274
    .line 275
    move-result-wide p2

    .line 276
    iput-object p1, v0, LX6/b;->a:Ljava/lang/Object;

    .line 277
    .line 278
    iput-boolean p0, v0, LX6/b;->g:Z

    .line 279
    .line 280
    const/4 v2, 0x4

    .line 281
    iput v2, v0, LX6/b;->k:I

    .line 282
    .line 283
    invoke-static {p2, p3, v0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object p3

    .line 287
    if-ne p3, v1, :cond_6

    .line 288
    .line 289
    goto/16 :goto_a

    .line 290
    .line 291
    :cond_6
    :goto_4
    check-cast p3, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 292
    .line 293
    if-eqz p3, :cond_7

    .line 294
    .line 295
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 296
    .line 297
    .line 298
    move-result-object p2

    .line 299
    invoke-virtual {p2}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 300
    .line 301
    .line 302
    move-result-object p2

    .line 303
    invoke-interface {p2, p3}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->addProfile(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 304
    .line 305
    .line 306
    :cond_7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 307
    .line 308
    :catch_1
    :cond_8
    move-object p2, p1

    .line 309
    :try_start_6
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 310
    .line 311
    .line 312
    move-result-object p1
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 313
    sget-object p3, LNj/C0;->a:LNj/C0;

    .line 314
    .line 315
    new-instance v2, LX6/c;

    .line 316
    .line 317
    invoke-direct {v2, v4, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 318
    .line 319
    .line 320
    iput-object p2, v0, LX6/b;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object p1, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 323
    .line 324
    iput-boolean p0, v0, LX6/b;->g:Z

    .line 325
    .line 326
    const/4 v3, 0x5

    .line 327
    iput v3, v0, LX6/b;->k:I

    .line 328
    .line 329
    invoke-static {p3, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object p3

    .line 333
    if-ne p3, v1, :cond_9

    .line 334
    .line 335
    goto :goto_a

    .line 336
    :cond_9
    :goto_5
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    invoke-interface {p2, p0}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    return-object p1

    .line 344
    :goto_6
    move-object p2, p1

    .line 345
    move-object p1, p0

    .line 346
    move p0, v3

    .line 347
    goto :goto_9

    .line 348
    :catch_2
    move-object p2, p1

    .line 349
    move p0, v3

    .line 350
    goto :goto_7

    .line 351
    :catchall_2
    move-exception p0

    .line 352
    goto :goto_6

    .line 353
    :catch_3
    :goto_7
    :try_start_7
    sget-object p1, LX6/e;->c:LQj/y0;

    .line 354
    .line 355
    sget-object p3, Lcom/apple/android/music/storeapi/model/Error;->HttpRequestFailed:Lcom/apple/android/music/storeapi/model/Error;

    .line 356
    .line 357
    invoke-virtual {p1, p3}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 361
    .line 362
    sget-object p3, LNj/C0;->a:LNj/C0;

    .line 363
    .line 364
    new-instance v2, LX6/c;

    .line 365
    .line 366
    invoke-direct {v2, v4, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 367
    .line 368
    .line 369
    iput-object p2, v0, LX6/b;->a:Ljava/lang/Object;

    .line 370
    .line 371
    iput-object p1, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 372
    .line 373
    iput-object v6, v0, LX6/b;->c:Landroid/os/Bundle;

    .line 374
    .line 375
    iput-object v6, v0, LX6/b;->d:LNj/s;

    .line 376
    .line 377
    iput-object v6, v0, LX6/b;->e:LZj/c;

    .line 378
    .line 379
    iput p0, v0, LX6/b;->f:I

    .line 380
    .line 381
    const/4 v4, 0x6

    .line 382
    iput v4, v0, LX6/b;->k:I

    .line 383
    .line 384
    invoke-static {p3, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object p3

    .line 388
    if-ne p3, v1, :cond_a

    .line 389
    .line 390
    goto :goto_a

    .line 391
    :cond_a
    :goto_8
    if-eqz p0, :cond_b

    .line 392
    .line 393
    move v3, v5

    .line 394
    :cond_b
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 395
    .line 396
    .line 397
    move-result-object p0

    .line 398
    invoke-interface {p2, p0}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    return-object p1

    .line 402
    :catchall_3
    move-exception p1

    .line 403
    :goto_9
    sget-object p3, LNj/C0;->a:LNj/C0;

    .line 404
    .line 405
    new-instance v2, LX6/c;

    .line 406
    .line 407
    invoke-direct {v2, v4, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 408
    .line 409
    .line 410
    iput-object p2, v0, LX6/b;->a:Ljava/lang/Object;

    .line 411
    .line 412
    iput-object p1, v0, LX6/b;->b:Ljava/io/Serializable;

    .line 413
    .line 414
    iput-object v6, v0, LX6/b;->c:Landroid/os/Bundle;

    .line 415
    .line 416
    iput-object v6, v0, LX6/b;->d:LNj/s;

    .line 417
    .line 418
    iput-object v6, v0, LX6/b;->e:LZj/c;

    .line 419
    .line 420
    iput p0, v0, LX6/b;->f:I

    .line 421
    .line 422
    const/4 v4, 0x7

    .line 423
    iput v4, v0, LX6/b;->k:I

    .line 424
    .line 425
    invoke-static {p3, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object p3

    .line 429
    if-ne p3, v1, :cond_c

    .line 430
    .line 431
    :goto_a
    return-object v1

    .line 432
    :cond_c
    :goto_b
    if-eqz p0, :cond_d

    .line 433
    .line 434
    move v3, v5

    .line 435
    :cond_d
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 436
    .line 437
    .line 438
    move-result-object p0

    .line 439
    invoke-interface {p2, p0}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    throw p1

    .line 443
    :goto_c
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    throw p1

    .line 447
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

.method public final d(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LX6/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LX6/d;

    .line 7
    .line 8
    iget v1, v0, LX6/d;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LX6/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LX6/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LX6/d;-><init>(LX6/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LX6/d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LX6/d;->c:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x2

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    if-ne v1, v4, :cond_1

    .line 39
    .line 40
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :catch_0
    move-exception p0

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    :try_start_1
    invoke-static {}, Lcom/apple/mediaservices/amsfacade/AmsApiKt;->getAmsApi()Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iput v3, v0, LX6/d;->c:I

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amsfacade/AmsApi;->signOut(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 76
    if-ne p0, p1, :cond_4

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :goto_1
    sget-object v1, LX6/e;->b:Ljava/lang/String;

    .line 80
    .line 81
    const-string v3, "AMS sign out failed"

    .line 82
    .line 83
    invoke-static {v1, v3, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    invoke-static {p0}, LNj/K;->c(I)V

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_2
    sget-object p0, LX6/e;->c:LQj/y0;

    .line 91
    .line 92
    invoke-virtual {p0, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    sget-object p0, LX6/e;->e:LQj/y0;

    .line 96
    .line 97
    invoke-virtual {p0, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    iput v4, v0, LX6/d;->c:I

    .line 105
    .line 106
    new-instance v1, Llb/g;

    .line 107
    .line 108
    invoke-direct {v1, p0, v2}, Llb/g;-><init>(Llb/b;Lkotlin/coroutines/Continuation;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v1, v0}, LPb/e;->a(Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, p1, :cond_5

    .line 116
    .line 117
    :goto_3
    return-object p1

    .line 118
    :cond_5
    :goto_4
    check-cast p0, Lcom/apple/android/music/storeapi/model/ErrorCode;

    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/ErrorCode;->getValue()Lcom/apple/android/music/storeapi/model/Error;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    sget-object p1, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 125
    .line 126
    if-eq p0, p1, :cond_6

    .line 127
    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_6
    new-instance p0, LP9/a;

    .line 132
    .line 133
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->ACCOUNT_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 134
    .line 135
    invoke-direct {p0, p1, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 139
    .line 140
    .line 141
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0
.end method
