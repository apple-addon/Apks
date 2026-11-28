.class public final Lru/rustore/sdk/pay/internal/y2;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final b:Lru/rustore/sdk/pay/internal/h7;

.field public final c:Lru/rustore/sdk/pay/internal/u7;

.field public final d:Lru/rustore/sdk/pay/internal/n7;

.field public final e:Lru/rustore/sdk/pay/internal/i7;

.field public final f:Lru/rustore/sdk/pay/internal/pl;

.field public final g:Lru/rustore/sdk/pay/internal/gt;

.field public final h:Lru/rustore/sdk/pay/internal/mt;

.field public final i:Lru/rustore/sdk/pay/internal/s2;

.field public final j:Lru/rustore/sdk/pay/internal/zp;

.field public final k:Lru/rustore/sdk/pay/internal/h2;

.field public final l:Lru/rustore/sdk/pay/internal/r9;

.field public final m:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final n:Lru/rustore/sdk/reactive/subject/Subject;

.field public final o:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 6

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "purchaseId"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/y2;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 14
    .line 15
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->k3:Lkotlin/Lazy;

    .line 16
    .line 17
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lru/rustore/sdk/pay/internal/j7;

    .line 22
    .line 23
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lru/rustore/sdk/pay/internal/h7;

    .line 30
    .line 31
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->b:Lru/rustore/sdk/pay/internal/h7;

    .line 32
    .line 33
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lru/rustore/sdk/pay/internal/u7;

    .line 40
    .line 41
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->c:Lru/rustore/sdk/pay/internal/u7;

    .line 42
    .line 43
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 44
    .line 45
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lru/rustore/sdk/pay/internal/n7;

    .line 50
    .line 51
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->d:Lru/rustore/sdk/pay/internal/n7;

    .line 52
    .line 53
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->n3:Lkotlin/Lazy;

    .line 54
    .line 55
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lru/rustore/sdk/pay/internal/i7;

    .line 60
    .line 61
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->e:Lru/rustore/sdk/pay/internal/i7;

    .line 62
    .line 63
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->o3:Lkotlin/Lazy;

    .line 64
    .line 65
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lru/rustore/sdk/pay/internal/pl;

    .line 70
    .line 71
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->f:Lru/rustore/sdk/pay/internal/pl;

    .line 72
    .line 73
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->D2:Lkotlin/Lazy;

    .line 74
    .line 75
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Lru/rustore/sdk/pay/internal/gt;

    .line 80
    .line 81
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->g:Lru/rustore/sdk/pay/internal/gt;

    .line 82
    .line 83
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->E2:Lkotlin/Lazy;

    .line 84
    .line 85
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lru/rustore/sdk/pay/internal/mt;

    .line 90
    .line 91
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->h:Lru/rustore/sdk/pay/internal/mt;

    .line 92
    .line 93
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->l3:Lkotlin/Lazy;

    .line 94
    .line 95
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Lru/rustore/sdk/pay/internal/s2;

    .line 100
    .line 101
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->i:Lru/rustore/sdk/pay/internal/s2;

    .line 102
    .line 103
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->w3:Lkotlin/Lazy;

    .line 104
    .line 105
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Lru/rustore/sdk/pay/internal/zp;

    .line 110
    .line 111
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->j:Lru/rustore/sdk/pay/internal/zp;

    .line 112
    .line 113
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->E3:Lkotlin/Lazy;

    .line 114
    .line 115
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lru/rustore/sdk/pay/internal/h2;

    .line 120
    .line 121
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/y2;->k:Lru/rustore/sdk/pay/internal/h2;

    .line 122
    .line 123
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 124
    .line 125
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Lru/rustore/sdk/pay/internal/r9;

    .line 130
    .line 131
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->l:Lru/rustore/sdk/pay/internal/r9;

    .line 132
    .line 133
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 134
    .line 135
    sget-object v1, Lru/rustore/sdk/pay/internal/t2$c;->a:Lru/rustore/sdk/pay/internal/t2$c;

    .line 136
    .line 137
    invoke-direct {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->m:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 141
    .line 142
    invoke-static {v0}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->n:Lru/rustore/sdk/reactive/subject/Subject;

    .line 147
    .line 148
    new-instance v0, Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 151
    .line 152
    .line 153
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->o:Ljava/util/ArrayList;

    .line 154
    .line 155
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/j7;->a:Lru/rustore/sdk/pay/internal/r2;

    .line 156
    .line 157
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/r2;->a:Lru/rustore/sdk/pay/internal/j2;

    .line 158
    .line 159
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/j2;->a:Lru/rustore/sdk/pay/internal/p2;

    .line 160
    .line 161
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 165
    .line 166
    new-instance v4, Lru/rustore/sdk/pay/internal/n2;

    .line 167
    .line 168
    invoke-direct {v4, v2}, Lru/rustore/sdk/pay/internal/n2;-><init>(Lru/rustore/sdk/pay/internal/p2;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    sget-object v4, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 176
    .line 177
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    invoke-static {v3, v5}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    new-instance v5, Lru/rustore/sdk/pay/internal/o2;

    .line 186
    .line 187
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/p2;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 188
    .line 189
    invoke-direct {v5, v2}, Lru/rustore/sdk/pay/internal/o2;-><init>(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v3, v5}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    new-instance v3, Lru/rustore/sdk/pay/internal/i2;

    .line 197
    .line 198
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/i2;-><init>(Lru/rustore/sdk/pay/internal/j2;)V

    .line 199
    .line 200
    .line 201
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    new-instance v2, Lru/rustore/sdk/pay/internal/q2;

    .line 206
    .line 207
    invoke-direct {v2, p1}, Lru/rustore/sdk/pay/internal/q2;-><init>(Lru/rustore/sdk/pay/internal/r2;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-static {p1, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    new-instance v1, Lru/rustore/sdk/pay/internal/u2;

    .line 223
    .line 224
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/u2;-><init>(Lru/rustore/sdk/pay/internal/y2;)V

    .line 225
    .line 226
    .line 227
    new-instance v2, Lru/rustore/sdk/pay/internal/v2;

    .line 228
    .line 229
    invoke-direct {v2, p0}, Lru/rustore/sdk/pay/internal/v2;-><init>(Lru/rustore/sdk/pay/internal/y2;)V

    .line 230
    .line 231
    .line 232
    invoke-static {p1, v1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 241
    .line 242
    const-string v0, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 243
    .line 244
    const/4 v1, 0x2

    .line 245
    const/4 v2, 0x0

    .line 246
    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 247
    .line 248
    .line 249
    throw p1
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/y2;)Lru/rustore/sdk/pay/internal/t;
    .locals 3

    .line 23
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->b:Lru/rustore/sdk/pay/internal/h7;

    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 25
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 26
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 27
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v1, :cond_0

    sget-object p0, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    return-object p0

    .line 28
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    .line 29
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/y2;->d:Lru/rustore/sdk/pay/internal/n7;

    .line 30
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 31
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 32
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz p0, :cond_1

    .line 33
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    if-eqz p0, :cond_1

    .line 34
    invoke-static {p0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v2

    .line 35
    :cond_2
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_4

    .line 36
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/y2;->d:Lru/rustore/sdk/pay/internal/n7;

    .line 37
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 38
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 39
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz p0, :cond_3

    .line 40
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    if-eqz p0, :cond_3

    .line 41
    invoke-static {p0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object p0

    return-object p0

    :cond_3
    return-object v2

    :cond_4
    if-nez v0, :cond_5

    return-object v2

    .line 42
    :cond_5
    new-instance p0, Lׅ/zm;

    .line 43
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 44
    throw p0
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/model/InvoiceId;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->b:Lru/rustore/sdk/pay/internal/h7;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 4
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 5
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->c:Lru/rustore/sdk/pay/internal/u7;

    .line 6
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    if-eqz v0, :cond_0

    .line 9
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    return-object v0

    :cond_0
    return-object v2

    .line 10
    :cond_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_3

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->d:Lru/rustore/sdk/pay/internal/n7;

    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 12
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 13
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz v0, :cond_2

    .line 14
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    return-object v0

    :cond_2
    return-object v2

    .line 15
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_5

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->d:Lru/rustore/sdk/pay/internal/n7;

    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 17
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 18
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz v0, :cond_4

    .line 19
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    return-object v0

    :cond_4
    return-object v2

    :cond_5
    if-nez v0, :cond_6

    return-object v2

    .line 20
    :cond_6
    new-instance v0, Lׅ/zm;

    .line 21
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 22
    throw v0
.end method

.method public final a(Ljava/lang/Throwable;)V
    .locals 5

    .line 45
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->b:Lru/rustore/sdk/pay/internal/h7;

    .line 46
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 47
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 48
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 49
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    .line 50
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->c:Lru/rustore/sdk/pay/internal/u7;

    .line 51
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 52
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 53
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 54
    new-instance v1, Lru/rustore/sdk/pay/internal/ej$a$b;

    if-eqz v0, :cond_0

    .line 55
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz v0, :cond_1

    .line 56
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_1

    :cond_1
    move-object v4, v2

    :goto_1
    if-eqz v0, :cond_2

    .line 57
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 58
    :cond_2
    invoke-direct {v1, v4, v2, v3, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 59
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/y2;->i:Lru/rustore/sdk/pay/internal/s2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/s2;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 v0, 0x1

    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 61
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_4

    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/y2;->b(Ljava/lang/Throwable;)V

    return-void

    .line 62
    :cond_4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_5

    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/y2;->b(Ljava/lang/Throwable;)V

    return-void

    :cond_5
    if-nez v0, :cond_6

    .line 63
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    const-string v0, "Invalid active purchase type on the Bank Apps screen"

    const/4 v1, 0x2

    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 64
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->l:Lru/rustore/sdk/pay/internal/r9;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 66
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/y2;->b(Ljava/lang/Throwable;)V

    :cond_6
    return-void
.end method

.method public final b(Ljava/lang/Throwable;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->d:Lru/rustore/sdk/pay/internal/n7;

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
    new-instance v1, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v3, v2

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 21
    .line 22
    move-object v5, v4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move-object v5, v2

    .line 25
    :goto_1
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-object v4, v2

    .line 31
    :goto_2
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 34
    .line 35
    if-eqz v6, :cond_3

    .line 36
    .line 37
    invoke-interface {v6}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    move-object v6, v2

    .line 43
    :goto_3
    if-eqz v0, :cond_4

    .line 44
    .line 45
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-object v7, v2

    .line 49
    :goto_4
    if-eqz v0, :cond_5

    .line 50
    .line 51
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 52
    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move-object v8, v2

    .line 55
    :goto_5
    if-eqz v0, :cond_6

    .line 56
    .line 57
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 58
    .line 59
    goto :goto_6

    .line 60
    :cond_6
    move-object v9, v2

    .line 61
    :goto_6
    if-eqz v0, :cond_7

    .line 62
    .line 63
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 64
    .line 65
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    :cond_7
    move-object v10, v8

    .line 70
    move-object v8, v2

    .line 71
    move-object v2, v4

    .line 72
    move-object v4, v7

    .line 73
    move-object v7, v10

    .line 74
    move-object v10, p1

    .line 75
    invoke-direct/range {v1 .. v10}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/y2;->i:Lru/rustore/sdk/pay/internal/s2;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/s2;->a:Lru/rustore/sdk/pay/internal/an;

    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final onCleared()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y2;->o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 17
    .line 18
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method
