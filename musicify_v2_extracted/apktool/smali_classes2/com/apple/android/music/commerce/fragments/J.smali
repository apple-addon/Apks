.class public final synthetic Lcom/apple/android/music/commerce/fragments/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/J;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/J;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, LO1/l;

    .line 12
    .line 13
    check-cast p2, LO1/a;

    .line 14
    .line 15
    iget-wide v4, p2, LO1/a;->a:J

    .line 16
    .line 17
    invoke-static {v4, v5}, LO1/a;->g(J)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    int-to-float p0, p0

    .line 22
    new-instance p2, Lx0/f0;

    .line 23
    .line 24
    new-instance v4, LWi/v;

    .line 25
    .line 26
    invoke-direct {v4, v3}, LWi/v;-><init>(I)V

    .line 27
    .line 28
    .line 29
    sget-object v5, Lw0/o4;->Hidden:Lw0/o4;

    .line 30
    .line 31
    invoke-virtual {v4, v5, p0}, LWi/v;->b(Lw0/o4;F)V

    .line 32
    .line 33
    .line 34
    iget-wide v6, p1, LO1/l;->a:J

    .line 35
    .line 36
    const-wide v8, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long/2addr v6, v8

    .line 42
    long-to-int v6, v6

    .line 43
    int-to-float v6, v6

    .line 44
    int-to-float v7, v3

    .line 45
    div-float v7, p0, v7

    .line 46
    .line 47
    cmpl-float v6, v6, v7

    .line 48
    .line 49
    check-cast v2, Lw0/n4;

    .line 50
    .line 51
    if-lez v6, :cond_0

    .line 52
    .line 53
    iget-boolean v6, v2, Lw0/n4;->a:Z

    .line 54
    .line 55
    if-nez v6, :cond_0

    .line 56
    .line 57
    sget-object v6, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 58
    .line 59
    const/high16 v7, 0x40000000    # 2.0f

    .line 60
    .line 61
    div-float v7, p0, v7

    .line 62
    .line 63
    invoke-virtual {v4, v6, v7}, LWi/v;->b(Lw0/o4;F)V

    .line 64
    .line 65
    .line 66
    :cond_0
    iget-wide v6, p1, LO1/l;->a:J

    .line 67
    .line 68
    and-long/2addr v6, v8

    .line 69
    long-to-int p1, v6

    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    sget-object v6, Lw0/o4;->Expanded:Lw0/o4;

    .line 73
    .line 74
    int-to-float p1, p1

    .line 75
    sub-float/2addr p0, p1

    .line 76
    const/4 p1, 0x0

    .line 77
    invoke-static {p1, p0}, Ljava/lang/Math;->max(FF)F

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    invoke-virtual {v4, v6, p0}, LWi/v;->b(Lw0/o4;F)V

    .line 82
    .line 83
    .line 84
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    iget-object p0, v4, LWi/v;->c:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p0, Ljava/util/LinkedHashMap;

    .line 89
    .line 90
    invoke-direct {p2, p0}, Lx0/f0;-><init>(Ljava/util/Map;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, v2, Lw0/n4;->d:Lx0/v;

    .line 94
    .line 95
    iget-object p1, p1, Lx0/v;->h:Lz0/M;

    .line 96
    .line 97
    invoke-virtual {p1}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Lw0/o4;

    .line 102
    .line 103
    sget-object v2, Lw0/N2$b;->a:[I

    .line 104
    .line 105
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    aget p1, v2, p1

    .line 110
    .line 111
    if-eq p1, v1, :cond_5

    .line 112
    .line 113
    if-eq p1, v3, :cond_3

    .line 114
    .line 115
    if-ne p1, v0, :cond_2

    .line 116
    .line 117
    sget-object p1, Lw0/o4;->Expanded:Lw0/o4;

    .line 118
    .line 119
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eqz p0, :cond_5

    .line 124
    .line 125
    :goto_0
    move-object v5, p1

    .line 126
    goto :goto_1

    .line 127
    :cond_2
    new-instance p0, Lai/n;

    .line 128
    .line 129
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 130
    .line 131
    .line 132
    throw p0

    .line 133
    :cond_3
    sget-object p1, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 134
    .line 135
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_4

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_4
    sget-object p1, Lw0/o4;->Expanded:Lw0/o4;

    .line 143
    .line 144
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    if-eqz p0, :cond_5

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_5
    :goto_1
    new-instance p0, Lkotlin/Pair;

    .line 152
    .line 153
    invoke-direct {p0, p2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_0
    check-cast p1, Lxb/d;

    .line 158
    .line 159
    check-cast p2, Lxb/d$a;

    .line 160
    .line 161
    const-string p0, "action"

    .line 162
    .line 163
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    const-string p0, "result"

    .line 167
    .line 168
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;

    .line 172
    .line 173
    check-cast v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 174
    .line 175
    const/4 v3, 0x0

    .line 176
    if-ne p2, p0, :cond_7

    .line 177
    .line 178
    invoke-virtual {v2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    invoke-interface {p1}, Lxb/d;->type()Lxb/d$c;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    sget-object p2, Lxb/d$c;->Purchase:Lxb/d$c;

    .line 189
    .line 190
    const/4 v4, 0x0

    .line 191
    if-ne p0, p2, :cond_6

    .line 192
    .line 193
    check-cast p1, Lwb/u;

    .line 194
    .line 195
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    iget-object p1, p1, Lwb/u;->a:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setBuyParams(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->L1()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2, v3}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 208
    .line 209
    .line 210
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    new-instance p2, Lcom/apple/android/music/commerce/fragments/Q;

    .line 215
    .line 216
    invoke-direct {p2, p1, v2, v4}, Lcom/apple/android/music/commerce/fragments/Q;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lkotlin/coroutines/Continuation;)V

    .line 217
    .line 218
    .line 219
    invoke-static {p0, v4, v4, p2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 220
    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_6
    sget-object p1, Lxb/d$c;->CreateAccount:Lxb/d$c;

    .line 224
    .line 225
    if-ne p0, p1, :cond_8

    .line 226
    .line 227
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->G1()Z

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->setAccountCreated(Z)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    new-instance p1, Lcom/apple/android/music/commerce/fragments/S;

    .line 259
    .line 260
    invoke-direct {p1, v2, v4}, Lcom/apple/android/music/commerce/fragments/S;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lkotlin/coroutines/Continuation;)V

    .line 261
    .line 262
    .line 263
    invoke-static {p0, v4, v4, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 267
    .line 268
    .line 269
    move-result p0

    .line 270
    if-eqz p0, :cond_8

    .line 271
    .line 272
    sget-object p0, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 273
    .line 274
    sget-object p0, Lcom/apple/android/music/utils/O;->a:Lcom/apple/android/music/utils/O;

    .line 275
    .line 276
    invoke-static {p0}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 277
    .line 278
    .line 279
    iget-object p0, v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->x:Landroidx/lifecycle/d0;

    .line 280
    .line 281
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    check-cast p0, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 286
    .line 287
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->cancelAction()V

    .line 288
    .line 289
    .line 290
    goto :goto_2

    .line 291
    :cond_7
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->K1()V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v2, v3}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 295
    .line 296
    .line 297
    :cond_8
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 298
    .line 299
    return-object p0

    .line 300
    nop

    .line 301
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
