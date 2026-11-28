.class public final Lru/rustore/sdk/pay/internal/bs;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/xr;

.field public final b:Lru/rustore/sdk/reactive/subject/Subject;

.field public final c:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 8

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_6

    .line 5
    .line 6
    const-string v2, "email"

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
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 15
    .line 16
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lru/rustore/sdk/pay/internal/n7;

    .line 21
    .line 22
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->Q3:Lkotlin/Lazy;

    .line 23
    .line 24
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Lru/rustore/sdk/pay/internal/xr;

    .line 29
    .line 30
    iput-object v3, p0, Lru/rustore/sdk/pay/internal/bs;->a:Lru/rustore/sdk/pay/internal/xr;

    .line 31
    .line 32
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->R3:Lkotlin/Lazy;

    .line 33
    .line 34
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lru/rustore/sdk/pay/internal/vr;

    .line 39
    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 41
    .line 42
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lru/rustore/sdk/pay/internal/mf;

    .line 47
    .line 48
    new-instance v4, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 49
    .line 50
    new-instance v5, Lru/rustore/sdk/pay/internal/yr;

    .line 51
    .line 52
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 53
    .line 54
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 55
    .line 56
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 57
    .line 58
    invoke-direct {v5, p1, v0}, Lru/rustore/sdk/pay/internal/yr;-><init>(Ljava/lang/String;Z)V

    .line 59
    .line 60
    .line 61
    invoke-direct {v4, v5}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v4}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/bs;->b:Lru/rustore/sdk/reactive/subject/Subject;

    .line 69
    .line 70
    iget-object p1, v2, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 71
    .line 72
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 73
    .line 74
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 75
    .line 76
    if-eqz p1, :cond_0

    .line 77
    .line 78
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 79
    .line 80
    if-eqz v0, :cond_0

    .line 81
    .line 82
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    goto :goto_0

    .line 87
    :cond_0
    move-object v0, v1

    .line 88
    :goto_0
    if-eqz p1, :cond_1

    .line 89
    .line 90
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    move-object v2, v1

    .line 94
    :goto_1
    if-eqz p1, :cond_2

    .line 95
    .line 96
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_2
    move-object p1, v1

    .line 100
    :goto_2
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    new-instance v4, Lkotlin/collections/builders/MapBuilder;

    .line 104
    .line 105
    invoke-direct {v4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    iget-object v5, v3, Lru/rustore/sdk/pay/internal/vr;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 109
    .line 110
    invoke-virtual {v5}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v4, v5}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 115
    .line 116
    .line 117
    if-eqz v0, :cond_3

    .line 118
    .line 119
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 120
    .line 121
    const-string v5, "rustore_payment"

    .line 122
    .line 123
    invoke-virtual {v4, v5, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Ljava/lang/String;

    .line 128
    .line 129
    :cond_3
    if-eqz v2, :cond_4

    .line 130
    .line 131
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-eqz v0, :cond_4

    .line 136
    .line 137
    const-string v2, "invoiceId"

    .line 138
    .line 139
    invoke-virtual {v4, v2, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Ljava/lang/String;

    .line 144
    .line 145
    :cond_4
    if-eqz p1, :cond_5

    .line 146
    .line 147
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    if-eqz p1, :cond_5

    .line 152
    .line 153
    const-string v0, "purchaseId"

    .line 154
    .line 155
    invoke-virtual {v4, v0, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    :cond_5
    invoke-virtual {v4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iget-object v0, v3, Lru/rustore/sdk/pay/internal/vr;->b:Lru/rustore/sdk/pay/internal/v;

    .line 163
    .line 164
    const-string v2, "PaySheetGetReceiptSended"

    .line 165
    .line 166
    invoke-virtual {v0, v2, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 167
    .line 168
    .line 169
    sget-object p1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 170
    .line 171
    sget-object v0, Lru/rustore/sdk/pay/internal/zr;->a:Lru/rustore/sdk/pay/internal/zr;

    .line 172
    .line 173
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    const/4 v6, 0x2

    .line 178
    const/4 v7, 0x0

    .line 179
    const-wide/16 v3, 0xbb8

    .line 180
    .line 181
    const/4 v5, 0x0

    .line 182
    invoke-static/range {v2 .. v7}, Lru/rustore/sdk/reactive/single/SingleDelayKt;->delay$default(Lru/rustore/sdk/reactive/single/Single;JLru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 187
    .line 188
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    new-instance v0, Lru/rustore/sdk/pay/internal/as;

    .line 205
    .line 206
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/as;-><init>(Lru/rustore/sdk/pay/internal/bs;)V

    .line 207
    .line 208
    .line 209
    const/4 v2, 0x1

    .line 210
    invoke-static {p1, v1, v0, v2, v1}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/bs;->c:Lru/rustore/sdk/reactive/core/Disposable;

    .line 215
    .line 216
    return-void

    .line 217
    :cond_6
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 218
    .line 219
    const-string v0, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 220
    .line 221
    const/4 v2, 0x2

    .line 222
    invoke-direct {p1, v0, v1, v2, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 223
    .line 224
    .line 225
    throw p1
.end method


# virtual methods
.method public final onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/bs;->c:Lru/rustore/sdk/reactive/core/Disposable;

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
