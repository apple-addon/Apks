.class public final Lru/rustore/sdk/pay/internal/wk;
.super Lׅ/s72;
.source "_"


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cp;

.field public final b:Ljava/util/ArrayList;

.field public final c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final d:Lru/rustore/sdk/reactive/subject/Subject;


# direct methods
.method public constructor <init>()V
    .locals 10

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
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 11
    .line 12
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 13
    .line 14
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lru/rustore/sdk/pay/internal/r9;

    .line 19
    .line 20
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/hp;->P1:Lkotlin/Lazy;

    .line 21
    .line 22
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Lru/rustore/sdk/pay/internal/tt;

    .line 27
    .line 28
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/hp;->i2:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Lru/rustore/sdk/pay/internal/mf;

    .line 35
    .line 36
    new-instance v6, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v6, p0, Lru/rustore/sdk/pay/internal/wk;->b:Ljava/util/ArrayList;

    .line 42
    .line 43
    new-instance v6, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 44
    .line 45
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 46
    .line 47
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    check-cast v7, Lru/rustore/sdk/pay/internal/h7;

    .line 52
    .line 53
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 54
    .line 55
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 56
    .line 57
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 58
    .line 59
    instance-of v8, v7, Lru/rustore/sdk/pay/internal/j$a;

    .line 60
    .line 61
    if-eqz v8, :cond_1

    .line 62
    .line 63
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 64
    .line 65
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lru/rustore/sdk/pay/internal/u7;

    .line 70
    .line 71
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 72
    .line 73
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 74
    .line 75
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    .line 76
    .line 77
    if-nez v0, :cond_0

    .line 78
    .line 79
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 80
    .line 81
    const-string v4, "Could not retrieve application purchase details"

    .line 82
    .line 83
    invoke-direct {v0, v4, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 90
    .line 91
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 95
    .line 96
    .line 97
    sget-object v0, Lru/rustore/sdk/pay/internal/qn$b;->a:Lru/rustore/sdk/pay/internal/qn$b;

    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :cond_0
    new-instance v1, Lru/rustore/sdk/pay/internal/qn$a;

    .line 102
    .line 103
    invoke-direct {v1, v2, v0}, Lru/rustore/sdk/pay/internal/qn$a;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/internal/v0;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    move-object v0, v1

    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :cond_1
    instance-of v8, v7, Lru/rustore/sdk/pay/internal/j$b;

    .line 110
    .line 111
    const-string v9, "Could not retrieve product purchase details"

    .line 112
    .line 113
    if-eqz v8, :cond_3

    .line 114
    .line 115
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 116
    .line 117
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 122
    .line 123
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 124
    .line 125
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 126
    .line 127
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 128
    .line 129
    if-nez v0, :cond_2

    .line 130
    .line 131
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 132
    .line 133
    invoke-direct {v0, v9, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 140
    .line 141
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 145
    .line 146
    .line 147
    sget-object v0, Lru/rustore/sdk/pay/internal/qn$b;->a:Lru/rustore/sdk/pay/internal/qn$b;

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_2
    new-instance v1, Lru/rustore/sdk/pay/internal/qn$c;

    .line 151
    .line 152
    invoke-virtual {v4}, Lru/rustore/sdk/pay/internal/tt;->a()Lru/rustore/sdk/pay/internal/nt;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    iget-object v4, v5, Lru/rustore/sdk/pay/internal/mf;->a:Lru/rustore/sdk/pay/internal/lf;

    .line 157
    .line 158
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/lf;->a:Lru/rustore/sdk/pay/internal/kf;

    .line 159
    .line 160
    iget-boolean v4, v4, Lru/rustore/sdk/pay/internal/kf;->a:Z

    .line 161
    .line 162
    invoke-direct {v1, v2, v0, v3, v4}, Lru/rustore/sdk/pay/internal/qn$c;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_3
    instance-of v4, v7, Lru/rustore/sdk/pay/internal/j$c;

    .line 167
    .line 168
    if-eqz v4, :cond_5

    .line 169
    .line 170
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 171
    .line 172
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 177
    .line 178
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 179
    .line 180
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 181
    .line 182
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 183
    .line 184
    if-nez v0, :cond_4

    .line 185
    .line 186
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 187
    .line 188
    invoke-direct {v0, v9, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 195
    .line 196
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 200
    .line 201
    .line 202
    sget-object v0, Lru/rustore/sdk/pay/internal/qn$b;->a:Lru/rustore/sdk/pay/internal/qn$b;

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_4
    new-instance v1, Lru/rustore/sdk/pay/internal/qn$d;

    .line 206
    .line 207
    invoke-direct {v1, v2, v0}, Lru/rustore/sdk/pay/internal/qn$d;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/internal/rd;)V

    .line 208
    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_5
    if-nez v7, :cond_6

    .line 212
    .line 213
    const-string v0, "Invalid active purchase type on saved card screen"

    .line 214
    .line 215
    invoke-static {v0, v2, v1, v2, v3}, Lru/rustore/sdk/pay/internal/f8;->a(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;Lru/rustore/sdk/pay/internal/r9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayInvalidActivePurchase;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    iget-object v1, v3, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 220
    .line 221
    invoke-static {v1, v0}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    .line 225
    .line 226
    .line 227
    sget-object v0, Lru/rustore/sdk/pay/internal/qn$b;->a:Lru/rustore/sdk/pay/internal/qn$b;

    .line 228
    .line 229
    :goto_1
    invoke-direct {v6, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    iput-object v6, p0, Lru/rustore/sdk/pay/internal/wk;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 233
    .line 234
    invoke-static {v6}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->d:Lru/rustore/sdk/reactive/subject/Subject;

    .line 239
    .line 240
    return-void

    .line 241
    :cond_6
    new-instance v0, Lׅ/zm;

    .line 242
    .line 243
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 244
    .line 245
    .line 246
    throw v0

    .line 247
    :cond_7
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 248
    .line 249
    const-string v3, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 250
    .line 251
    invoke-direct {v0, v3, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 252
    .line 253
    .line 254
    throw v0
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V
    .locals 10

    .line 74
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$b$b;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    .line 75
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz p1, :cond_1

    .line 76
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    move-object v4, v3

    goto :goto_1

    :cond_1
    move-object v4, v1

    :goto_1
    if-eqz p1, :cond_2

    .line 77
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    goto :goto_2

    :cond_2
    move-object v3, v1

    :goto_2
    if-eqz p1, :cond_3

    .line 78
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    if-eqz v5, :cond_3

    .line 79
    invoke-interface {v5}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    move-result-object v5

    goto :goto_3

    :cond_3
    move-object v5, v1

    :goto_3
    if-eqz p1, :cond_4

    .line 80
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    goto :goto_4

    :cond_4
    move-object v6, v1

    :goto_4
    if-eqz p1, :cond_5

    .line 81
    iget-object v7, p1, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    goto :goto_5

    :cond_5
    move-object v7, v1

    :goto_5
    if-eqz p1, :cond_6

    .line 82
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    goto :goto_6

    :cond_6
    move-object v8, v1

    :goto_6
    if-eqz p1, :cond_7

    .line 83
    iget-boolean p1, p1, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 84
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :cond_7
    move-object v9, v7

    move-object v7, v1

    move-object v1, v3

    move-object v3, v6

    move-object v6, v9

    move-object v9, p2

    .line 85
    invoke-direct/range {v0 .. v9}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 86
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 87
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->C2:Lkotlin/Lazy;

    .line 88
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/rk;

    .line 89
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rk;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 p2, 0x0

    .line 91
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Lru/rustore/sdk/pay/internal/ej;Lru/rustore/sdk/pay/model/InvoiceId;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->K2:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/tk;

    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    const-string v1, "purchaseId"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "bindingId"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/tk;->d:Lru/rustore/sdk/pay/internal/n;

    sget-object v2, Lru/rustore/sdk/pay/internal/m$b;->a:Lru/rustore/sdk/pay/internal/m$b;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    const-string v3, "state"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iput-object v2, v1, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 9
    new-instance v1, Lru/rustore/sdk/pay/internal/ki$e;

    invoke-direct {v1, p1, p4}, Lru/rustore/sdk/pay/internal/ki$e;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 10
    iget-object p4, v0, Lru/rustore/sdk/pay/internal/tk;->f:Lru/rustore/sdk/pay/internal/mi;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object p4, p4, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object p4, p4, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    invoke-virtual {p4, v1}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 13
    iget-object p4, v0, Lru/rustore/sdk/pay/internal/tk;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 14
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/tk;->b:Lru/rustore/sdk/pay/internal/es;

    .line 15
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/es;->a:Lru/rustore/sdk/pay/internal/ds;

    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    new-instance v4, Lru/rustore/sdk/pay/model/Url;

    const-string v1, "https://api-m.rustore.ru/payment/redirect/success"

    invoke-direct {v4, v1}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 18
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/tk;->c:Lru/rustore/sdk/pay/internal/b7;

    .line 19
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/b7;->a:Lru/rustore/sdk/pay/internal/a7;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    new-instance v5, Lru/rustore/sdk/pay/model/Url;

    const-string v1, "https://api-m.rustore.ru/payment/redirect/fail"

    invoke-direct {v5, v1}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 22
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/tk;->e:Lru/rustore/sdk/pay/internal/po;

    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/po;->a()Lru/rustore/sdk/pay/model/SdkTheme;

    move-result-object v7

    .line 23
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    iget-object v1, p4, Lru/rustore/sdk/pay/internal/uc;->a:Lru/rustore/sdk/pay/internal/pa;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/pa;->a:Lru/rustore/sdk/pay/internal/ob;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    const-string v8, "CARD_BINDING"

    const/4 v10, 0x1

    const/4 v3, 0x0

    move-object v9, p1

    move-object v6, p2

    invoke-static/range {v2 .. v10}, Lru/rustore/sdk/pay/internal/ob;->a(Lru/rustore/sdk/pay/internal/ob;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;Lru/rustore/sdk/pay/model/SdkTheme;Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;I)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 27
    new-instance p2, Lru/rustore/sdk/pay/internal/kb;

    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ob;->a:Lru/rustore/sdk/pay/internal/h1;

    invoke-direct {p2, v2}, Lru/rustore/sdk/pay/internal/kb;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 28
    new-instance p2, Lru/rustore/sdk/pay/internal/la;

    invoke-direct {p2, v1}, Lru/rustore/sdk/pay/internal/la;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 29
    new-instance p2, Lru/rustore/sdk/pay/internal/qc;

    iget-object p4, p4, Lru/rustore/sdk/pay/internal/uc;->b:Lru/rustore/sdk/pay/internal/pb;

    invoke-direct {p2, p4}, Lru/rustore/sdk/pay/internal/qc;-><init>(Ljava/lang/Object;)V

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 30
    new-instance p2, Lru/rustore/sdk/pay/internal/sk;

    invoke-direct {p2, v9, v0}, Lru/rustore/sdk/pay/internal/sk;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/tk;)V

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 31
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object p2

    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 32
    new-instance p2, Lru/rustore/sdk/pay/internal/wk$a;

    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/wk$a;-><init>(Lru/rustore/sdk/pay/internal/wk;)V

    new-instance p4, Lru/rustore/sdk/pay/internal/wk$b;

    invoke-direct {p4, p0, v9, p3}, Lru/rustore/sdk/pay/internal/wk$b;-><init>(Lru/rustore/sdk/pay/internal/wk;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/ej;)V

    invoke-static {p1, p2, p4}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    .line 33
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/wk;->b:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final a(Lru/rustore/sdk/pay/model/RuStorePaymentException;)V
    .locals 4

    .line 34
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 35
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 36
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/h7;

    .line 37
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 38
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 39
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 40
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    .line 41
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 42
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->v2:Lkotlin/Lazy;

    .line 43
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/u7;

    .line 44
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u7;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 45
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->b:Lru/rustore/sdk/pay/internal/w3;

    .line 46
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/w3;->a:Lru/rustore/sdk/pay/internal/v0;

    if-eqz v0, :cond_0

    .line 47
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    if-eqz v0, :cond_1

    .line 48
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    goto :goto_1

    :cond_1
    move-object v3, v2

    :goto_1
    if-eqz v0, :cond_2

    .line 49
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/v0;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 50
    :cond_2
    new-instance v0, Lru/rustore/sdk/pay/internal/ej$a$b;

    invoke-direct {v0, v1, v3, v2, p1}, Lru/rustore/sdk/pay/internal/ej$a$b;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Throwable;)V

    .line 51
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 52
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->C2:Lkotlin/Lazy;

    .line 53
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/rk;

    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/rk;->a:Lru/rustore/sdk/pay/internal/an;

    const/4 v1, 0x0

    .line 56
    invoke-virtual {p1, v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    return-void

    .line 57
    :cond_3
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_4

    .line 58
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 59
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 60
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 61
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 62
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 63
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 64
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    return-void

    .line 65
    :cond_4
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_5

    .line 66
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 67
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 68
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lru/rustore/sdk/pay/internal/n7;

    .line 69
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 70
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 71
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 72
    invoke-virtual {p0, v0, p1}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    return-void

    :cond_5
    if-nez v0, :cond_6

    .line 73
    invoke-virtual {p0, v2, p1}, Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/RuStorePaymentException;)V

    :cond_6
    return-void
.end method

.method public final onCleared()V
    .locals 13

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->b:Ljava/util/ArrayList;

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
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    check-cast v4, Lru/rustore/sdk/reactive/core/Disposable;

    .line 18
    .line 19
    invoke-interface {v4}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 24
    .line 25
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L3:Lkotlin/Lazy;

    .line 26
    .line 27
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lru/rustore/sdk/pay/internal/lm;

    .line 32
    .line 33
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 34
    .line 35
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/lm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 36
    .line 37
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lm;->c:Lru/rustore/sdk/pay/internal/n;

    .line 38
    .line 39
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/lm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 40
    .line 41
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/lm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 42
    .line 43
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 44
    .line 45
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/lm;->g:Lru/rustore/sdk/pay/internal/om;

    .line 46
    .line 47
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/lm;->h:Lru/rustore/sdk/pay/internal/mm;

    .line 48
    .line 49
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/lm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 50
    .line 51
    iget-object v11, v0, Lru/rustore/sdk/pay/internal/lm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 52
    .line 53
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 54
    .line 55
    const-string v12, "successUrlRepository"

    .line 56
    .line 57
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v1, "failureUrlRepository"

    .line 61
    .line 62
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string v1, "activePurchaseStateRepository"

    .line 66
    .line 67
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v1, "getActivePurchaseUseCase"

    .line 71
    .line 72
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string v1, "getPurchaseApplicationUseCase"

    .line 76
    .line 77
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v1, "getProductPurchaseUseCase"

    .line 81
    .line 82
    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v1, "rejectPurchaseUseCase"

    .line 86
    .line 87
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v1, "router"

    .line 91
    .line 92
    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v1, "analytics"

    .line 96
    .line 97
    invoke-static {v10, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const-string v1, "postMessageFactory"

    .line 101
    .line 102
    invoke-static {v11, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string v1, "logger"

    .line 106
    .line 107
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    new-instance v0, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 113
    .line 114
    .line 115
    new-instance v1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 116
    .line 117
    sget-object v3, Lru/rustore/sdk/pay/internal/nm$a;->a:Lru/rustore/sdk/pay/internal/nm$a;

    .line 118
    .line 119
    invoke-direct {v1, v3}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v1}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    :goto_1
    if-ge v2, v1, :cond_1

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    add-int/lit8 v2, v2, 0x1

    .line 136
    .line 137
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 138
    .line 139
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_1
    return-void
.end method
