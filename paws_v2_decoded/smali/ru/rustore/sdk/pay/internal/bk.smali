.class public final Lru/rustore/sdk/pay/internal/bk;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ck;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ck;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/bk;->a:Lru/rustore/sdk/pay/internal/ck;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/ba;

    .line 2
    .line 3
    const-string v0, "paymentWithErip"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/bk;->a:Lru/rustore/sdk/pay/internal/ck;

    .line 9
    .line 10
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ck;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 11
    .line 12
    iget-object v1, v1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lru/rustore/sdk/pay/internal/r6;

    .line 15
    .line 16
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/r6$b;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 22
    .line 23
    const-string v2, "Unsupported purchase type during purchase with ERIP."

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v1, v2, v3, v4, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/ck;->f:Lru/rustore/sdk/pay/internal/r9;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 35
    .line 36
    invoke-static {v2, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/ck;->a(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/r6$a;

    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ck;->c:Lru/rustore/sdk/pay/internal/gt;

    .line 48
    .line 49
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ba;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/gt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/r6$c;

    .line 56
    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ck;->d:Lru/rustore/sdk/pay/internal/mt;

    .line 60
    .line 61
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ba;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/bk;->a:Lru/rustore/sdk/pay/internal/ck;

    .line 67
    .line 68
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ck;->b:Lru/rustore/sdk/pay/internal/zp;

    .line 69
    .line 70
    sget-object v1, Lru/rustore/sdk/pay/internal/vc$a;->a:Lru/rustore/sdk/pay/internal/vc$a;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/bk;->a:Lru/rustore/sdk/pay/internal/ck;

    .line 76
    .line 77
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ck;->g:Lru/rustore/sdk/pay/internal/vj;

    .line 78
    .line 79
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ck;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 80
    .line 81
    iget-object v0, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, Lru/rustore/sdk/pay/internal/r6;

    .line 84
    .line 85
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/r6$b;

    .line 86
    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/r6$a;

    .line 91
    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    sget-object v3, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    instance-of v2, v0, Lru/rustore/sdk/pay/internal/r6$c;

    .line 98
    .line 99
    if-eqz v2, :cond_6

    .line 100
    .line 101
    check-cast v0, Lru/rustore/sdk/pay/internal/r6$c;

    .line 102
    .line 103
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r6$c;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 104
    .line 105
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 106
    .line 107
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    :goto_1
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/ba;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 112
    .line 113
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/ba;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    const-string v4, "invoiceId"

    .line 119
    .line 120
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string v5, "purchaseId"

    .line 124
    .line 125
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    new-instance v6, Lkotlin/collections/builders/MapBuilder;

    .line 129
    .line 130
    invoke-direct {v6}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    iget-object v7, v1, Lru/rustore/sdk/pay/internal/vj;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 134
    .line 135
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 140
    .line 141
    .line 142
    if-eqz v3, :cond_5

    .line 143
    .line 144
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 145
    .line 146
    const-string v7, "rustore_payment"

    .line 147
    .line 148
    invoke-virtual {v6, v7, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    check-cast v3, Ljava/lang/String;

    .line 153
    .line 154
    :cond_5
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v6, v4, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v6, v5, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v6}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/vj;->b:Lru/rustore/sdk/pay/internal/v;

    .line 173
    .line 174
    const-string v2, "PaySheetPaymentERIP.redirect.start"

    .line 175
    .line 176
    invoke-virtual {v1, v2, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/bk;->a:Lru/rustore/sdk/pay/internal/ck;

    .line 180
    .line 181
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ck;->e:Lru/rustore/sdk/pay/internal/xj;

    .line 182
    .line 183
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ba;->a:Lru/rustore/sdk/pay/model/Url;

    .line 184
    .line 185
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    const-string v2, "url"

    .line 193
    .line 194
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/xj;->a:Lru/rustore/sdk/pay/internal/an;

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/an;->a(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/bk;->a:Lru/rustore/sdk/pay/internal/ck;

    .line 203
    .line 204
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ck;->e:Lru/rustore/sdk/pay/internal/xj;

    .line 205
    .line 206
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ba;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    .line 210
    .line 211
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/xj;->a:Lru/rustore/sdk/pay/internal/an;

    .line 215
    .line 216
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/an;->b(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 217
    .line 218
    .line 219
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 220
    .line 221
    return-object p1

    .line 222
    :cond_6
    new-instance p1, Lׅ/zm;

    .line 223
    .line 224
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 225
    .line 226
    .line 227
    throw p1
.end method
