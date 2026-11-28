.class public final Lru/rustore/sdk/pay/internal/y6;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cp;

.field public final b:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final c:Lru/rustore/sdk/pay/internal/r9;

.field public final d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final e:Lru/rustore/sdk/reactive/subject/Subject;

.field public f:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 8

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    const-string v3, "purchaseId"

    .line 8
    .line 9
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 16
    .line 17
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 18
    .line 19
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 20
    .line 21
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lru/rustore/sdk/pay/internal/r9;

    .line 26
    .line 27
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->c:Lru/rustore/sdk/pay/internal/r9;

    .line 28
    .line 29
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 30
    .line 31
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lru/rustore/sdk/pay/internal/tt;

    .line 36
    .line 37
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 38
    .line 39
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lru/rustore/sdk/pay/internal/mf;

    .line 44
    .line 45
    new-instance v4, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 46
    .line 47
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 48
    .line 49
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    check-cast v5, Lru/rustore/sdk/pay/internal/h7;

    .line 54
    .line 55
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 56
    .line 57
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 58
    .line 59
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 60
    .line 61
    instance-of v6, v5, Lru/rustore/sdk/pay/internal/j$a;

    .line 62
    .line 63
    if-eqz v6, :cond_1

    .line 64
    .line 65
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 66
    .line 67
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Lru/rustore/sdk/pay/internal/u7;

    .line 72
    .line 73
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 74
    .line 75
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 76
    .line 77
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 78
    .line 79
    if-eqz p1, :cond_0

    .line 80
    .line 81
    new-instance v0, Lru/rustore/sdk/pay/internal/v6$a;

    .line 82
    .line 83
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/v6$a;-><init>(Lru/rustore/sdk/pay/internal/v0;)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_0

    .line 87
    .line 88
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 89
    .line 90
    const-string v0, "Application purchase data not found on external payment screen"

    .line 91
    .line 92
    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 96
    .line 97
    .line 98
    sget-object v0, Lru/rustore/sdk/pay/internal/v6$b;->a:Lru/rustore/sdk/pay/internal/v6$b;

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    instance-of v6, v5, Lru/rustore/sdk/pay/internal/j$b;

    .line 102
    .line 103
    const-string v7, "Product purchase data not found on external payment screen"

    .line 104
    .line 105
    if-eqz v6, :cond_3

    .line 106
    .line 107
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 108
    .line 109
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 114
    .line 115
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 116
    .line 117
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 118
    .line 119
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 120
    .line 121
    if-eqz v0, :cond_2

    .line 122
    .line 123
    new-instance v1, Lru/rustore/sdk/pay/internal/v6$c;

    .line 124
    .line 125
    invoke-virtual {p1}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    iget-object v2, v3, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 130
    .line 131
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 132
    .line 133
    iget-boolean v2, v2, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 134
    .line 135
    invoke-direct {v1, v0, p1, v2}, Lru/rustore/sdk/pay/internal/v6$c;-><init>(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 136
    .line 137
    .line 138
    move-object v0, v1

    .line 139
    goto :goto_0

    .line 140
    :cond_2
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 141
    .line 142
    invoke-direct {p1, v7, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 146
    .line 147
    .line 148
    sget-object v0, Lru/rustore/sdk/pay/internal/v6$b;->a:Lru/rustore/sdk/pay/internal/v6$b;

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_3
    instance-of p1, v5, Lru/rustore/sdk/pay/internal/j$c;

    .line 152
    .line 153
    if-eqz p1, :cond_5

    .line 154
    .line 155
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 156
    .line 157
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lru/rustore/sdk/pay/internal/n7;

    .line 162
    .line 163
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 164
    .line 165
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 166
    .line 167
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 168
    .line 169
    if-eqz p1, :cond_4

    .line 170
    .line 171
    new-instance v0, Lru/rustore/sdk/pay/internal/v6$d;

    .line 172
    .line 173
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/v6$d;-><init>(Lru/rustore/sdk/pay/internal/rd;)V

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_4
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 178
    .line 179
    invoke-direct {p1, v7, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 183
    .line 184
    .line 185
    sget-object v0, Lru/rustore/sdk/pay/internal/v6$b;->a:Lru/rustore/sdk/pay/internal/v6$b;

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_5
    if-nez v5, :cond_6

    .line 189
    .line 190
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 191
    .line 192
    const-string v0, "No active purchase found on external payment screen"

    .line 193
    .line 194
    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 198
    .line 199
    .line 200
    sget-object v0, Lru/rustore/sdk/pay/internal/v6$b;->a:Lru/rustore/sdk/pay/internal/v6$b;

    .line 201
    .line 202
    :goto_0
    invoke-direct {v4, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    iput-object v4, p0, Lru/rustore/sdk/pay/internal/y6;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 206
    .line 207
    invoke-static {v4}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->e:Lru/rustore/sdk/reactive/subject/Subject;

    .line 212
    .line 213
    return-void

    .line 214
    :cond_6
    new-instance p1, Lׅ/zm;

    .line 215
    .line 216
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 217
    .line 218
    .line 219
    throw p1

    .line 220
    :cond_7
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 221
    .line 222
    const-string v0, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 223
    .line 224
    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 225
    .line 226
    .line 227
    throw p1
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 14

    .line 62
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 63
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 64
    check-cast v0, Lru/rustore/sdk/pay/internal/v6;

    .line 65
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/v6$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 66
    new-instance v1, Lru/rustore/sdk/pay/internal/ej$a$b;

    .line 67
    check-cast v0, Lru/rustore/sdk/pay/internal/v6$a;

    .line 68
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v6$a;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 69
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 70
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 71
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 72
    invoke-direct {v1, v4, v0, v3, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 73
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 74
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 75
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    .line 78
    invoke-virtual {p1, v1, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 79
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/v6$c;

    if-eqz v1, :cond_1

    .line 80
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 81
    check-cast v0, Lru/rustore/sdk/pay/internal/v6$c;

    .line 82
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 83
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 84
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 85
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    .line 86
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 87
    invoke-interface {v1}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v8

    .line 88
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 89
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    .line 90
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 91
    iget-object v11, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 92
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 93
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    move-object v12, p1

    .line 94
    invoke-direct/range {v3 .. v12}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 95
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 96
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 97
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    .line 100
    invoke-virtual {p1, v3, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    :cond_1
    move-object v12, p1

    .line 101
    instance-of p1, v0, Lru/rustore/sdk/pay/internal/v6$d;

    if-eqz p1, :cond_2

    .line 102
    new-instance v4, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 103
    check-cast v0, Lru/rustore/sdk/pay/internal/v6$d;

    .line 104
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/v6$d;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 105
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 106
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 107
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    .line 108
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 109
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v9

    .line 110
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/v6$d;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 111
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    .line 112
    iget-object v10, p1, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    move-object v13, v12

    .line 113
    iget-object v12, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 114
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 115
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v11

    .line 116
    invoke-direct/range {v4 .. v13}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 117
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 118
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 119
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 120
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    .line 122
    invoke-virtual {p1, v4, v2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    :cond_2
    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V
    .locals 10

    .line 44
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$b$b;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    .line 45
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz p1, :cond_1

    .line 46
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v4, v3

    goto :goto_1

    :cond_1
    move-object v4, v1

    :goto_1
    if-eqz p1, :cond_2

    .line 47
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    goto :goto_2

    :cond_2
    move-object v3, v1

    :goto_2
    if-eqz p1, :cond_3

    .line 48
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v5, :cond_3

    .line 49
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v5

    goto :goto_3

    :cond_3
    move-object v5, v1

    :goto_3
    if-eqz p1, :cond_4

    .line 50
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    goto :goto_4

    :cond_4
    move-object v6, v1

    :goto_4
    if-eqz p1, :cond_5

    .line 51
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_5

    :cond_5
    move-object v7, v1

    :goto_5
    if-eqz p1, :cond_6

    .line 52
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    goto :goto_6

    :cond_6
    move-object v8, v1

    :goto_6
    if-eqz p1, :cond_7

    .line 53
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 54
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :cond_7
    move-object v9, v7

    move-object v7, v1

    move-object v1, v3

    move-object v3, v6

    move-object v6, v9

    move-object v9, p2

    .line 55
    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 56
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 57
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 58
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 p2, 0x0

    .line 61
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->c:Lru/rustore/sdk/pay/internal/r9;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    const-string v1, "throwable"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 6
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 7
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 9
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 10
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    .line 11
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 12
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 13
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/u7;

    .line 14
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 15
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    if-eqz v0, :cond_0

    .line 17
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    if-eqz v0, :cond_1

    .line 18
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_1

    :cond_1
    move-object v3, v2

    :goto_1
    if-eqz v0, :cond_2

    .line 19
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 20
    :cond_2
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {v0, v1, v3, v2, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 21
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 22
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->q3:Lkotlin/Lazy;

    .line 23
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/u6;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/u6;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 v1, 0x0

    .line 26
    invoke-virtual {p1, v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 27
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_4

    .line 28
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 29
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 30
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 31
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 32
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 33
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 34
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    return-void

    .line 35
    :cond_4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_5

    .line 36
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 37
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 38
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 39
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 41
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 42
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    return-void

    :cond_5
    if-nez v0, :cond_6

    .line 43
    invoke-virtual {p0, v2, p1}, Lru/rustore/sdk/pay/internal/y6;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    :cond_6
    return-void
.end method

.method public final onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y6;->f:Lru/rustore/sdk/reactive/core/Disposable;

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
