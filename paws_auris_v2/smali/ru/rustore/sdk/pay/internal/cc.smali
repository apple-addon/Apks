.class public final synthetic Lru/rustore/sdk/pay/internal/cc;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/jc;)V
    .locals 6

    .line 1
    const-string v4, "selectPaymentMethod"

    .line 2
    .line 3
    const-string v5, "selectPaymentMethod(Lru/rustore/sdk/pay/internal/payment/method/domain/PaymentMethod;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/jc;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Lru/rustore/sdk/pay/internal/qb;

    .line 3
    .line 4
    const-string p1, "p0"

    .line 5
    .line 6
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lru/rustore/sdk/pay/internal/jc;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/jc;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 17
    .line 18
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 19
    .line 20
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/gc$a;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    check-cast v0, Lru/rustore/sdk/pay/internal/gc$a;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_1
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/gc$a;->a:Ljava/util/List;

    .line 33
    .line 34
    move-object v3, v1

    .line 35
    new-instance v1, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_4

    .line 53
    .line 54
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Lru/rustore/sdk/pay/internal/zs;

    .line 59
    .line 60
    instance-of v5, v4, Lru/rustore/sdk/pay/internal/zs$a;

    .line 61
    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    check-cast v4, Lru/rustore/sdk/pay/internal/zs$a;

    .line 65
    .line 66
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 67
    .line 68
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 73
    .line 74
    iget-boolean v4, v4, Lru/rustore/sdk/pay/internal/zs$a;->c:Z

    .line 75
    .line 76
    const-string v7, "method"

    .line 77
    .line 78
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v7, Lru/rustore/sdk/pay/internal/zs$a;

    .line 82
    .line 83
    invoke-direct {v7, v6, v5, v4}, Lru/rustore/sdk/pay/internal/zs$a;-><init>(Lru/rustore/sdk/pay/internal/qb;ZZ)V

    .line 84
    .line 85
    .line 86
    move-object v4, v7

    .line 87
    goto :goto_2

    .line 88
    :cond_2
    instance-of v5, v4, Lru/rustore/sdk/pay/internal/zs$b;

    .line 89
    .line 90
    if-eqz v5, :cond_3

    .line 91
    .line 92
    :goto_2
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    new-instance p1, Lׅ/zm;

    .line 97
    .line 98
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 99
    .line 100
    .line 101
    throw p1

    .line 102
    :cond_4
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/jc;->e:Lru/rustore/sdk/pay/internal/yb;

    .line 103
    .line 104
    if-eqz v3, :cond_6

    .line 105
    .line 106
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 107
    .line 108
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->V2:Lkotlin/Lazy;

    .line 109
    .line 110
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    check-cast v4, Lru/rustore/sdk/pay/internal/xb;

    .line 115
    .line 116
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    new-instance v5, Lkotlin/collections/builders/MapBuilder;

    .line 120
    .line 121
    invoke-direct {v5}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/xb;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 125
    .line 126
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 131
    .line 132
    .line 133
    iget-object v6, v3, Lru/rustore/sdk/pay/internal/yb;->a:Lru/rustore/sdk/pay/internal/t;

    .line 134
    .line 135
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 136
    .line 137
    const-string v7, "rustore_payment"

    .line 138
    .line 139
    invoke-virtual {v5, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    iget-object v6, v3, Lru/rustore/sdk/pay/internal/yb;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 143
    .line 144
    invoke-virtual {v6}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    const-string v7, "invoiceId"

    .line 149
    .line 150
    invoke-virtual {v5, v7, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/yb;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 154
    .line 155
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    const-string v6, "purchaseId"

    .line 160
    .line 161
    invoke-virtual {v5, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/internal/qb;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    const-string v6, "method_type"

    .line 169
    .line 170
    invoke-virtual {v5, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/qb$h;

    .line 174
    .line 175
    if-eqz v3, :cond_5

    .line 176
    .line 177
    move-object v3, v2

    .line 178
    check-cast v3, Lru/rustore/sdk/pay/internal/qb$h;

    .line 179
    .line 180
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/qb$h;->c:Lru/rustore/sdk/pay/internal/vn;

    .line 181
    .line 182
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/vn;->a:Ljava/lang/String;

    .line 183
    .line 184
    const-string v6, "selectedBankName"

    .line 185
    .line 186
    invoke-virtual {v5, v6, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    :cond_5
    invoke-virtual {v5}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/xb;->b:Lru/rustore/sdk/pay/internal/v;

    .line 194
    .line 195
    const-string v5, "PaySheetPaymentMethodSelect"

    .line 196
    .line 197
    invoke-virtual {v4, v5, v3}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 198
    .line 199
    .line 200
    :cond_6
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/qb$i;

    .line 201
    .line 202
    if-nez v3, :cond_7

    .line 203
    .line 204
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/jc;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 205
    .line 206
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/hp;->s2:Lkotlin/Lazy;

    .line 207
    .line 208
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    check-cast v3, Lru/rustore/sdk/pay/internal/t8;

    .line 213
    .line 214
    iput-object v2, v3, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 215
    .line 216
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/t8;->b:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 217
    .line 218
    invoke-virtual {v3, v2}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    :cond_7
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/jc;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 222
    .line 223
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/gc$a;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 224
    .line 225
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/gc$a;->d:Lru/rustore/sdk/pay/internal/br;

    .line 226
    .line 227
    iget-boolean v5, v0, Lru/rustore/sdk/pay/internal/gc$a;->e:Z

    .line 228
    .line 229
    iget-boolean v6, v0, Lru/rustore/sdk/pay/internal/gc$a;->f:Z

    .line 230
    .line 231
    const-string v0, "amountLabel"

    .line 232
    .line 233
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    new-instance v0, Lru/rustore/sdk/pay/internal/gc$a;

    .line 237
    .line 238
    invoke-direct/range {v0 .. v6}, Lru/rustore/sdk/pay/internal/gc$a;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/internal/br;ZZ)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :goto_3
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 245
    .line 246
    return-object p1
.end method
