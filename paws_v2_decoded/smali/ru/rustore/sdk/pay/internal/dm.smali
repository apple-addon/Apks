.class public final Lru/rustore/sdk/pay/internal/dm;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final b:Lru/rustore/sdk/pay/internal/n7;

.field public final c:Lru/rustore/sdk/pay/internal/yl;

.field public final d:Lru/rustore/sdk/pay/internal/zl;

.field public final e:Lru/rustore/sdk/pay/internal/rl;

.field public final f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final g:Lru/rustore/sdk/reactive/subject/Subject;

.field public h:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 3

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const-string v2, "purchaseId"

    .line 7
    .line 8
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 15
    .line 16
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 17
    .line 18
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lru/rustore/sdk/pay/internal/n7;

    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->b:Lru/rustore/sdk/pay/internal/n7;

    .line 25
    .line 26
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->M3:Lkotlin/Lazy;

    .line 27
    .line 28
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lru/rustore/sdk/pay/internal/o0;

    .line 33
    .line 34
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/hp;->S3:Lkotlin/Lazy;

    .line 35
    .line 36
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lru/rustore/sdk/pay/internal/yl;

    .line 41
    .line 42
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/dm;->c:Lru/rustore/sdk/pay/internal/yl;

    .line 43
    .line 44
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/hp;->N3:Lkotlin/Lazy;

    .line 45
    .line 46
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Lru/rustore/sdk/pay/internal/zl;

    .line 51
    .line 52
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/dm;->d:Lru/rustore/sdk/pay/internal/zl;

    .line 53
    .line 54
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->P3:Lkotlin/Lazy;

    .line 55
    .line 56
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lru/rustore/sdk/pay/internal/rl;

    .line 61
    .line 62
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/dm;->e:Lru/rustore/sdk/pay/internal/rl;

    .line 63
    .line 64
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 65
    .line 66
    new-instance v2, Lru/rustore/sdk/pay/internal/am$a;

    .line 67
    .line 68
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/o0;->a:Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 69
    .line 70
    invoke-direct {v2, p1, v1}, Lru/rustore/sdk/pay/internal/am$a;-><init>(Lru/rustore/sdk/pay/model/AppUserEmail;Lru/rustore/sdk/pay/internal/vt;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v0, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/dm;->f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 77
    .line 78
    invoke-static {v0}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->g:Lru/rustore/sdk/reactive/subject/Subject;

    .line 83
    .line 84
    return-void

    .line 85
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 86
    .line 87
    const-string v0, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 88
    .line 89
    const/4 v2, 0x2

    .line 90
    invoke-direct {p1, v0, v1, v2, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dm;->b:Lru/rustore/sdk/pay/internal/n7;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 6
    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 8
    .line 9
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/dm;->e:Lru/rustore/sdk/pay/internal/rl;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-static {v3}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v3, v2

    .line 24
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v0, v2

    .line 30
    :goto_1
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/dm;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const-string v5, "purchaseId"

    .line 36
    .line 37
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v6, Lkotlin/collections/builders/MapBuilder;

    .line 41
    .line 42
    invoke-direct {v6}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/rl;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 46
    .line 47
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 52
    .line 53
    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 57
    .line 58
    const-string v7, "rustore_payment"

    .line 59
    .line 60
    invoke-virtual {v6, v7, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Ljava/lang/String;

    .line 65
    .line 66
    :cond_2
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    const-string v3, "invoiceId"

    .line 75
    .line 76
    invoke-virtual {v6, v3, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Ljava/lang/String;

    .line 81
    .line 82
    :cond_3
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v6, v5, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v6}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rl;->b:Lru/rustore/sdk/pay/internal/v;

    .line 94
    .line 95
    const-string v3, "PaySheetGetReceiptSend.clicked"

    .line 96
    .line 97
    invoke-virtual {v1, v3, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 98
    .line 99
    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_4

    .line 107
    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :cond_4
    new-instance v0, Lkotlin/text/Regex;

    .line 111
    .line 112
    const-string v1, "^([a-zA-Z0-9_\\-\\.]+)@((([a-zA-Z0-9\\-]+\\.)+))([a-zA-Z]{1,10}|[0-9]{1,3})(\\]?)$"

    .line 113
    .line 114
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0, p1}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/String;)Lkotlin/text/MatchResult;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-nez v0, :cond_5

    .line 126
    .line 127
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dm;->f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 128
    .line 129
    new-instance v1, Lru/rustore/sdk/pay/internal/am$a;

    .line 130
    .line 131
    new-instance v2, Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 132
    .line 133
    invoke-direct {v2, p1}, Lru/rustore/sdk/pay/model/AppUserEmail;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    sget-object p1, Lru/rustore/sdk/pay/internal/vt$b;->a:Lru/rustore/sdk/pay/internal/vt$b;

    .line 137
    .line 138
    invoke-direct {v1, v2, p1}, Lru/rustore/sdk/pay/internal/am$a;-><init>(Lru/rustore/sdk/pay/model/AppUserEmail;Lru/rustore/sdk/pay/internal/vt;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_5
    new-instance v0, Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 146
    .line 147
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/model/AppUserEmail;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 151
    .line 152
    sget-object v1, Lru/rustore/sdk/pay/internal/am$c;->a:Lru/rustore/sdk/pay/internal/am$c;

    .line 153
    .line 154
    invoke-virtual {p1, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->c:Lru/rustore/sdk/pay/internal/yl;

    .line 158
    .line 159
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/dm;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/yl;->a:Lru/rustore/sdk/pay/internal/tl;

    .line 168
    .line 169
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/tl;->a:Lru/rustore/sdk/pay/internal/xl;

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    sget-object v2, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 175
    .line 176
    new-instance v3, Lru/rustore/sdk/pay/internal/vl;

    .line 177
    .line 178
    invoke-direct {v3, p1, v1, v0}, Lru/rustore/sdk/pay/internal/vl;-><init>(Lru/rustore/sdk/pay/internal/xl;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/AppUserEmail;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v3}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 186
    .line 187
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-static {v1, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    new-instance v3, Lru/rustore/sdk/pay/internal/wl;

    .line 196
    .line 197
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/xl;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 198
    .line 199
    invoke-direct {v3, p1}, Lru/rustore/sdk/pay/internal/wl;-><init>(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v1, v3}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    sget-object v1, Lru/rustore/sdk/pay/internal/sl;->a:Lru/rustore/sdk/pay/internal/sl;

    .line 207
    .line 208
    invoke-static {p1, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-static {p1, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    new-instance v1, Lru/rustore/sdk/pay/internal/bm;

    .line 221
    .line 222
    invoke-direct {v1, p0, v0}, Lru/rustore/sdk/pay/internal/bm;-><init>(Lru/rustore/sdk/pay/internal/dm;Lru/rustore/sdk/pay/model/AppUserEmail;)V

    .line 223
    .line 224
    .line 225
    new-instance v2, Lru/rustore/sdk/pay/internal/cm;

    .line 226
    .line 227
    invoke-direct {v2, p0, v0}, Lru/rustore/sdk/pay/internal/cm;-><init>(Lru/rustore/sdk/pay/internal/dm;Lru/rustore/sdk/pay/model/AppUserEmail;)V

    .line 228
    .line 229
    .line 230
    invoke-static {p1, v1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->h:Lru/rustore/sdk/reactive/core/Disposable;

    .line 235
    .line 236
    return-void

    .line 237
    :cond_6
    :goto_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 238
    .line 239
    new-instance v0, Lru/rustore/sdk/pay/internal/am$a;

    .line 240
    .line 241
    sget-object v1, Lru/rustore/sdk/pay/internal/vt$a;->a:Lru/rustore/sdk/pay/internal/vt$a;

    .line 242
    .line 243
    invoke-direct {v0, v2, v1}, Lru/rustore/sdk/pay/internal/am$a;-><init>(Lru/rustore/sdk/pay/model/AppUserEmail;Lru/rustore/sdk/pay/internal/vt;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    return-void
.end method

.method public final onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/dm;->h:Lru/rustore/sdk/reactive/core/Disposable;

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
    return-void
.end method
