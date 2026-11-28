.class public final Lru/rustore/sdk/pay/internal/ur;
.super Lׅ/s72;
.source "_"


# static fields
.field public static final synthetic o:I


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/m7;

.field public final b:Lru/rustore/sdk/pay/internal/mi;

.field public final c:Lru/rustore/sdk/pay/internal/t8;

.field public final d:Lru/rustore/sdk/pay/internal/ok;

.field public final e:Lru/rustore/sdk/pay/internal/hk;

.field public final f:Lru/rustore/sdk/pay/internal/mt;

.field public final g:Lru/rustore/sdk/pay/internal/zp;

.field public final h:Lru/rustore/sdk/pay/internal/fr;

.field public final i:Lru/rustore/sdk/pay/internal/jr;

.field public final j:Lru/rustore/sdk/pay/internal/r9;

.field public final k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final l:Lru/rustore/sdk/reactive/subject/Subject;

.field public final m:Lru/rustore/sdk/reactive/core/Disposable;

.field public final n:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-direct {v0}, Lׅ/s72;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/hp;->g2:Lkotlin/Lazy;

    .line 13
    .line 14
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Lru/rustore/sdk/pay/internal/zd;

    .line 19
    .line 20
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/hp;->R2:Lkotlin/Lazy;

    .line 21
    .line 22
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    check-cast v5, Lru/rustore/sdk/pay/internal/m7;

    .line 27
    .line 28
    iput-object v5, v0, Lru/rustore/sdk/pay/internal/ur;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 29
    .line 30
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 31
    .line 32
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    check-cast v5, Lru/rustore/sdk/pay/internal/h7;

    .line 37
    .line 38
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/hp;->Y1:Lkotlin/Lazy;

    .line 39
    .line 40
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Lru/rustore/sdk/pay/internal/mi;

    .line 45
    .line 46
    iput-object v6, v0, Lru/rustore/sdk/pay/internal/ur;->b:Lru/rustore/sdk/pay/internal/mi;

    .line 47
    .line 48
    iget-object v6, v1, Lru/rustore/sdk/pay/internal/hp;->s2:Lkotlin/Lazy;

    .line 49
    .line 50
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    check-cast v6, Lru/rustore/sdk/pay/internal/t8;

    .line 55
    .line 56
    iput-object v6, v0, Lru/rustore/sdk/pay/internal/ur;->c:Lru/rustore/sdk/pay/internal/t8;

    .line 57
    .line 58
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/hp;->J2:Lkotlin/Lazy;

    .line 59
    .line 60
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    check-cast v7, Lru/rustore/sdk/pay/internal/ok;

    .line 65
    .line 66
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->d:Lru/rustore/sdk/pay/internal/ok;

    .line 67
    .line 68
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/hp;->g4:Lkotlin/Lazy;

    .line 69
    .line 70
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    check-cast v7, Lru/rustore/sdk/pay/internal/hk;

    .line 75
    .line 76
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->e:Lru/rustore/sdk/pay/internal/hk;

    .line 77
    .line 78
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/hp;->E2:Lkotlin/Lazy;

    .line 79
    .line 80
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    check-cast v7, Lru/rustore/sdk/pay/internal/mt;

    .line 85
    .line 86
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->f:Lru/rustore/sdk/pay/internal/mt;

    .line 87
    .line 88
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/hp;->w3:Lkotlin/Lazy;

    .line 89
    .line 90
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    check-cast v7, Lru/rustore/sdk/pay/internal/zp;

    .line 95
    .line 96
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->g:Lru/rustore/sdk/pay/internal/zp;

    .line 97
    .line 98
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/hp;->Y2:Lkotlin/Lazy;

    .line 99
    .line 100
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    check-cast v7, Lru/rustore/sdk/pay/internal/fr;

    .line 105
    .line 106
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->h:Lru/rustore/sdk/pay/internal/fr;

    .line 107
    .line 108
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/hp;->q:Lkotlin/Lazy;

    .line 109
    .line 110
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    check-cast v7, Lru/rustore/sdk/pay/internal/jr;

    .line 115
    .line 116
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    .line 117
    .line 118
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 119
    .line 120
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    check-cast v1, Lru/rustore/sdk/pay/internal/r9;

    .line 125
    .line 126
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/ur;->j:Lru/rustore/sdk/pay/internal/r9;

    .line 127
    .line 128
    new-instance v7, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 129
    .line 130
    sget-object v8, Lru/rustore/sdk/pay/internal/kr$b;->a:Lru/rustore/sdk/pay/internal/kr$b;

    .line 131
    .line 132
    invoke-direct {v7, v8}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 136
    .line 137
    invoke-static {v7}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->l:Lru/rustore/sdk/reactive/subject/Subject;

    .line 142
    .line 143
    new-instance v7, Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 146
    .line 147
    .line 148
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/ur;->n:Ljava/util/ArrayList;

    .line 149
    .line 150
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 151
    .line 152
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 153
    .line 154
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 155
    .line 156
    instance-of v8, v5, Lru/rustore/sdk/pay/internal/j$c;

    .line 157
    .line 158
    if-nez v8, :cond_0

    .line 159
    .line 160
    const-string v4, "No active update subscription purchase found"

    .line 161
    .line 162
    invoke-static {v4, v3, v2, v3, v1}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 167
    .line 168
    invoke-static {v1, v2}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v2}, Lru/rustore/sdk/pay/internal/ur;->a(Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_0
    check-cast v5, Lru/rustore/sdk/pay/internal/j$c;

    .line 176
    .line 177
    new-instance v8, Lru/rustore/sdk/pay/model/ProductPurchaseParams;

    .line 178
    .line 179
    iget-object v9, v5, Lru/rustore/sdk/pay/internal/j$c;->a:Lru/rustore/sdk/pay/model/ProductId;

    .line 180
    .line 181
    const/16 v15, 0x3e

    .line 182
    .line 183
    const/16 v16, 0x0

    .line 184
    .line 185
    const/4 v10, 0x0

    .line 186
    const/4 v11, 0x0

    .line 187
    const/4 v12, 0x0

    .line 188
    const/4 v13, 0x0

    .line 189
    const/4 v14, 0x0

    .line 190
    invoke-direct/range {v8 .. v16}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;-><init>(Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/DeveloperPayload;Lru/rustore/sdk/pay/model/AppUserId;Lru/rustore/sdk/pay/model/AppUserEmail;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 191
    .line 192
    .line 193
    sget-object v1, Lru/rustore/sdk/pay/internal/p$a$a;->a:Lru/rustore/sdk/pay/internal/p$a$a;

    .line 194
    .line 195
    const/4 v2, 0x0

    .line 196
    invoke-virtual {v4, v8, v1, v2}, Lru/rustore/sdk/pay/internal/zd;->a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p$a;Z)Lru/rustore/sdk/reactive/single/Single;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    new-instance v2, Lru/rustore/sdk/pay/internal/mr;

    .line 201
    .line 202
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/mr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    .line 203
    .line 204
    .line 205
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 210
    .line 211
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    new-instance v2, Lru/rustore/sdk/pay/internal/nr;

    .line 220
    .line 221
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/nr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    .line 222
    .line 223
    .line 224
    new-instance v4, Lru/rustore/sdk/pay/internal/or;

    .line 225
    .line 226
    invoke-direct {v4, v0}, Lru/rustore/sdk/pay/internal/or;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v1, v4, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    :goto_0
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ur;->m:Lru/rustore/sdk/reactive/core/Disposable;

    .line 237
    .line 238
    if-eqz v1, :cond_1

    .line 239
    .line 240
    invoke-interface {v1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 241
    .line 242
    .line 243
    :cond_1
    iget-object v1, v6, Lru/rustore/sdk/pay/internal/t8;->b:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 244
    .line 245
    const/4 v2, 0x1

    .line 246
    invoke-static {v1, v3, v2, v3}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 251
    .line 252
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    new-instance v6, Lru/rustore/sdk/pay/internal/pr;

    .line 261
    .line 262
    invoke-direct {v6, v0}, Lru/rustore/sdk/pay/internal/pr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    .line 263
    .line 264
    .line 265
    const/4 v7, 0x3

    .line 266
    const/4 v8, 0x0

    .line 267
    const/4 v4, 0x0

    .line 268
    const/4 v5, 0x0

    .line 269
    invoke-static/range {v3 .. v8}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/ur;->m:Lru/rustore/sdk/reactive/core/Disposable;

    .line 274
    .line 275
    return-void

    .line 276
    :cond_2
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 277
    .line 278
    const-string v4, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 279
    .line 280
    invoke-direct {v1, v4, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 281
    .line 282
    .line 283
    throw v1
.end method


# virtual methods
.method public final a()V
    .locals 11

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/kr$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Lru/rustore/sdk/pay/internal/kr$a;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_1

    goto/16 :goto_2

    .line 4
    :cond_1
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/kr$a;->c:Lru/rustore/sdk/pay/internal/qb;

    if-nez v1, :cond_2

    goto/16 :goto_2

    .line 5
    :cond_2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kr$a;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 6
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/ur;->h:Lru/rustore/sdk/pay/internal/fr;

    .line 7
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 8
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v4

    .line 9
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 10
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    const-string v7, "analyticsProductType"

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "invoiceId"

    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "purchaseId"

    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    new-instance v9, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v9}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 14
    iget-object v10, v3, Lru/rustore/sdk/pay/internal/fr;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v10}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v10

    .line 15
    invoke-virtual {v9, v10}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 16
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 17
    const-string v10, "rustore_payment"

    invoke-static {v9, v10, v4, v5, v7}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 18
    invoke-virtual {v6}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v9, v8, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/qb;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "method_type"

    invoke-virtual {v9, v5, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    instance-of v4, v1, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz v4, :cond_3

    .line 21
    move-object v5, v1

    check-cast v5, Lru/rustore/sdk/pay/internal/qb$h;

    .line 22
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 23
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 24
    const-string v6, "selectedBankName"

    invoke-virtual {v9, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    :cond_3
    invoke-virtual {v9}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v5

    .line 26
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/fr;->b:Lru/rustore/sdk/pay/internal/v;

    const-string v6, "PaySheetPaymentProceed"

    invoke-virtual {v3, v6, v5}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 27
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/qb$c;

    if-eqz v3, :cond_4

    .line 28
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    sget-object v2, Lru/rustore/sdk/pay/internal/kr$b;->a:Lru/rustore/sdk/pay/internal/kr$b;

    .line 29
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 30
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->d:Lru/rustore/sdk/pay/internal/ok;

    .line 31
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 32
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 33
    invoke-virtual {v1, v2, v0}, Lru/rustore/sdk/pay/internal/ok;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 34
    sget-object v1, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v1

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 35
    new-instance v1, Lru/rustore/sdk/pay/internal/sr;

    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/sr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    .line 36
    new-instance v2, Lru/rustore/sdk/pay/internal/tr;

    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/tr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    invoke-static {v0, v1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object v0

    .line 37
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->n:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    .line 38
    :cond_4
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/qb$e;

    const-string v5, "bindingId"

    if-eqz v3, :cond_5

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    check-cast v1, Lru/rustore/sdk/pay/internal/qb$e;

    .line 39
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/qb$e;->a:Ljava/lang/String;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->b(Ljava/lang/String;)V

    return-void

    .line 43
    :cond_5
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/qb$g;

    if-eqz v3, :cond_6

    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    .line 44
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v1, v0}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    :cond_6
    if-eqz v4, :cond_7

    .line 48
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    .line 49
    check-cast v1, Lru/rustore/sdk/pay/internal/qb$h;

    .line 50
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/qb$h;->a:Ljava/lang/String;

    .line 51
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 52
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v2, v1, v0}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 55
    :cond_7
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/qb$f;

    if-eqz v3, :cond_8

    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    .line 56
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 57
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v1, v0}, Lru/rustore/sdk/pay/internal/an;->d(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 60
    :cond_8
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/qb$b;

    if-eqz v3, :cond_9

    .line 61
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    sget-object v2, Lru/rustore/sdk/pay/internal/kr$b;->a:Lru/rustore/sdk/pay/internal/kr$b;

    .line 62
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 63
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->e:Lru/rustore/sdk/pay/internal/hk;

    .line 64
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 65
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 66
    invoke-virtual {v1, v2, v0}, Lru/rustore/sdk/pay/internal/hk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 67
    sget-object v1, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v1}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v1

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 68
    new-instance v1, Lru/rustore/sdk/pay/internal/qr;

    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/qr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    .line 69
    new-instance v2, Lru/rustore/sdk/pay/internal/rr;

    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/rr;-><init>(Lru/rustore/sdk/pay/internal/ur;)V

    invoke-static {v0, v1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object v0

    .line 70
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->n:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    .line 71
    :cond_9
    instance-of v3, v1, Lru/rustore/sdk/pay/internal/qb$a;

    if-eqz v3, :cond_a

    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    .line 72
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 73
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {v0, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v1, v0}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-void

    .line 76
    :cond_a
    instance-of v0, v1, Lru/rustore/sdk/pay/internal/qb$d;

    if-eqz v0, :cond_b

    const/4 v0, 0x1

    goto :goto_1

    .line 77
    :cond_b
    instance-of v0, v1, Lru/rustore/sdk/pay/internal/qb$i;

    :goto_1
    if-eqz v0, :cond_c

    .line 78
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported payment method: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x2

    invoke-direct {v0, v1, v2, v3, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 79
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->j:Lru/rustore/sdk/pay/internal/r9;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 81
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/ur;->a(Ljava/lang/Throwable;)V

    :cond_c
    :goto_2
    return-void
.end method

.method public final a(Ljava/lang/Throwable;)V
    .locals 13

    .line 124
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/et;

    if-eqz v0, :cond_0

    .line 125
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    check-cast p1, Lru/rustore/sdk/pay/internal/et;

    .line 126
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/et;->a:Lru/rustore/sdk/pay/model/Url;

    .line 127
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    const-string v1, "url"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/an;->c(Lru/rustore/sdk/pay/model/Url;)V

    return-void

    .line 130
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 131
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 132
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/kr$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    check-cast v0, Lru/rustore/sdk/pay/internal/kr$a;

    goto :goto_0

    :cond_1
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_2

    .line 133
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kr$a;->a:Lru/rustore/sdk/pay/internal/rd;

    goto :goto_1

    :cond_2
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_3

    .line 134
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    move-object v5, v1

    goto :goto_2

    :cond_3
    move-object v5, v2

    :goto_2
    if-eqz v0, :cond_4

    .line 135
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v7, v1

    goto :goto_3

    :cond_4
    move-object v7, v2

    :goto_3
    if-eqz v0, :cond_5

    .line 136
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    move-object v4, v1

    goto :goto_4

    :cond_5
    move-object v4, v2

    :goto_4
    if-eqz v0, :cond_6

    .line 137
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v1, :cond_6

    .line 138
    invoke-interface {v1}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v1

    move-object v8, v1

    goto :goto_5

    :cond_6
    move-object v8, v2

    :goto_5
    if-eqz v0, :cond_7

    .line 139
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    move-object v6, v1

    goto :goto_6

    :cond_7
    move-object v6, v2

    :goto_6
    if-eqz v0, :cond_8

    .line 140
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    move-object v9, v1

    goto :goto_7

    :cond_8
    move-object v9, v2

    :goto_7
    if-eqz v0, :cond_9

    .line 141
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    move-object v11, v1

    goto :goto_8

    :cond_9
    move-object v11, v2

    :goto_8
    if-eqz v0, :cond_a

    .line 142
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 143
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :cond_a
    move-object v10, v2

    .line 144
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$b;

    move-object v12, p1

    invoke-direct/range {v3 .. v12}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 145
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ur;->i:Lru/rustore/sdk/pay/internal/jr;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/jr;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 v0, 0x0

    .line 147
    invoke-virtual {p1, v3, v0}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/qb;)V
    .locals 8

    const-string v0, "method"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 83
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 84
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/kr$a;

    if-eqz v1, :cond_0

    check-cast v0, Lru/rustore/sdk/pay/internal/kr$a;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-void

    .line 85
    :cond_1
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->c:Lru/rustore/sdk/pay/internal/t8;

    .line 86
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 87
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 88
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ur;->c:Lru/rustore/sdk/pay/internal/t8;

    .line 89
    iput-object p1, v1, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 90
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/t8;->b:Lru/rustore/sdk/reactive/subject/MutableSubject;

    invoke-virtual {v1, p1}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 91
    :cond_2
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/kr$a;->b:Ljava/util/List;

    .line 92
    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 93
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 94
    check-cast v2, Lru/rustore/sdk/pay/internal/ct;

    .line 95
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 96
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    iget-object v5, v2, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    iget-boolean v2, v2, Lru/rustore/sdk/pay/internal/ct;->c:Z

    .line 97
    const-string v6, "paymentMethod"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v6, Lru/rustore/sdk/pay/internal/ct;

    invoke-direct {v6, v5, v3, v2}, Lru/rustore/sdk/pay/internal/ct;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 98
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 99
    :cond_3
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/kr$a;->a:Lru/rustore/sdk/pay/internal/rd;

    iget-object v6, v0, Lru/rustore/sdk/pay/internal/kr$a;->d:Ljava/lang/String;

    iget-object v7, v0, Lru/rustore/sdk/pay/internal/kr$a;->e:Ljava/lang/String;

    .line 100
    const-string v0, "productPurchase"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productImageUrl"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productTitle"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Lru/rustore/sdk/pay/internal/kr$a;

    move-object v5, p1

    invoke-direct/range {v2 .. v7}, Lru/rustore/sdk/pay/internal/kr$a;-><init>(Lru/rustore/sdk/pay/internal/rd;Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ur;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 102
    invoke-virtual {p1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 103
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ur;->h:Lru/rustore/sdk/pay/internal/fr;

    .line 104
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 105
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v0

    .line 106
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 107
    iget-object v2, v3, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 108
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    const-string v3, "analyticsProductType"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "invoiceId"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "purchaseId"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    new-instance v6, Lkotlin/collections/builders/MapBuilder;

    invoke-direct {v6}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 111
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/fr;->a:Lru/rustore/sdk/pay/internal/g7;

    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    move-result-object v7

    .line 112
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 113
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 114
    const-string v7, "rustore_payment"

    invoke-static {v6, v7, v0, v1, v3}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 115
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v4, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/qb;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "method_type"

    invoke-virtual {v6, v1, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    instance-of v0, v5, Lru/rustore/sdk/pay/internal/qb$h;

    if-eqz v0, :cond_4

    .line 118
    move-object v0, v5

    check-cast v0, Lru/rustore/sdk/pay/internal/qb$h;

    .line 119
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 120
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 121
    const-string v1, "selectedBankName"

    invoke-virtual {v6, v1, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    :cond_4
    invoke-virtual {v6}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    move-result-object v0

    .line 123
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fr;->b:Lru/rustore/sdk/pay/internal/v;

    const-string v1, "PaySheetPaymentMethodSelect"

    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public final onCleared()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ur;->m:Lru/rustore/sdk/reactive/core/Disposable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ur;->n:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 24
    .line 25
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method
