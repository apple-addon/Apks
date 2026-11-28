.class public final synthetic Lru/rustore/sdk/pay/internal/ph;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 6

    .line 1
    const-string v4, "proceedSuccessApplicationPurchase"

    .line 2
    .line 3
    const-string v5, "proceedSuccessApplicationPurchase(Lkotlin/Pair;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/gh;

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
    .locals 11

    .line 1
    check-cast p1, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lru/rustore/sdk/pay/internal/gh;

    .line 11
    .line 12
    sget-object v1, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lru/rustore/sdk/pay/internal/sa;

    .line 22
    .line 23
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    move-object v8, p1

    .line 28
    check-cast v8, Lru/rustore/sdk/pay/internal/v0;

    .line 29
    .line 30
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/sa;->b:Lru/rustore/sdk/pay/internal/qb;

    .line 31
    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 35
    .line 36
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->Н(Ljava/util/List;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lru/rustore/sdk/pay/internal/qb;

    .line 41
    .line 42
    :cond_0
    move-object v9, p1

    .line 43
    new-instance v2, Lru/rustore/sdk/pay/internal/fh$a;

    .line 44
    .line 45
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 46
    .line 47
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->z3:Lkotlin/Lazy;

    .line 48
    .line 49
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Lru/rustore/sdk/pay/internal/dt;

    .line 54
    .line 55
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    invoke-static {v3, v9, p1, p1}, Lru/rustore/sdk/pay/internal/dt;->a(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;ZZ)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 66
    .line 67
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/hp;->J1:Lkotlin/Lazy;

    .line 68
    .line 69
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    check-cast v4, Lru/rustore/sdk/pay/internal/w4;

    .line 74
    .line 75
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 76
    .line 77
    sget-object v6, Lru/rustore/sdk/pay/internal/v4$a;->a:Lru/rustore/sdk/pay/internal/v4$a;

    .line 78
    .line 79
    invoke-virtual {v4, v5, v6}, Lru/rustore/sdk/pay/internal/w4;->a(Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/v4;)Lru/rustore/sdk/pay/internal/v4;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    iget-object v5, v1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 84
    .line 85
    invoke-virtual {v0, v5}, Lru/rustore/sdk/pay/internal/gh;->a(Lru/rustore/sdk/pay/internal/q5;)Lru/rustore/sdk/pay/internal/t3;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 90
    .line 91
    iget-object v6, v6, Lru/rustore/sdk/pay/internal/hp;->L1:Lkotlin/Lazy;

    .line 92
    .line 93
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    check-cast v6, Lru/rustore/sdk/pay/internal/ed;

    .line 98
    .line 99
    iget-object v7, v8, Lru/rustore/sdk/pay/internal/v0;->e:Lru/rustore/sdk/pay/internal/u0;

    .line 100
    .line 101
    iget-object v7, v7, Lru/rustore/sdk/pay/internal/u0;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 102
    .line 103
    invoke-virtual {v6, v1, v7}, Lru/rustore/sdk/pay/internal/ed;->a(Lru/rustore/sdk/pay/internal/sa;Lru/rustore/sdk/pay/model/AmountLabel;)Lru/rustore/sdk/pay/internal/dd;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    iget-object v1, v8, Lru/rustore/sdk/pay/internal/v0;->c:Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;

    .line 108
    .line 109
    sget-object v7, Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;->PROCESSING:Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;

    .line 110
    .line 111
    if-ne v1, v7, :cond_1

    .line 112
    .line 113
    const/4 p1, 0x1

    .line 114
    const/4 v7, 0x1

    .line 115
    goto :goto_0

    .line 116
    :cond_1
    const/4 v7, 0x0

    .line 117
    :goto_0
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 118
    .line 119
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->h3:Lkotlin/Lazy;

    .line 120
    .line 121
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Lru/rustore/sdk/pay/internal/w7;

    .line 126
    .line 127
    invoke-virtual {p1}, Lru/rustore/sdk/pay/internal/w7;->a()Lru/rustore/sdk/pay/internal/nn;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iget-boolean v10, p1, Lru/rustore/sdk/pay/internal/nn;->a:Z

    .line 132
    .line 133
    invoke-direct/range {v2 .. v10}, Lru/rustore/sdk/pay/internal/fh$a;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/v4;Lru/rustore/sdk/pay/internal/t3;Lru/rustore/sdk/pay/internal/dd;ZLru/rustore/sdk/pay/internal/v0;Lru/rustore/sdk/pay/internal/qb;Z)V

    .line 134
    .line 135
    .line 136
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/gh;->d:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 137
    .line 138
    invoke-virtual {p1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 142
    .line 143
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 144
    .line 145
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Lru/rustore/sdk/pay/internal/sf;

    .line 150
    .line 151
    sget-object v1, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 152
    .line 153
    iget-object v2, v8, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 154
    .line 155
    iget-object v3, v8, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 156
    .line 157
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    const-string v4, "analyticsProductType"

    .line 161
    .line 162
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    const-string v1, "invoiceId"

    .line 166
    .line 167
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    const-string v4, "purchaseId"

    .line 171
    .line 172
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    new-instance v5, Lkotlin/collections/builders/MapBuilder;

    .line 176
    .line 177
    invoke-direct {v5}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 181
    .line 182
    invoke-virtual {v6}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 187
    .line 188
    .line 189
    const-string v6, "rustore_payment"

    .line 190
    .line 191
    const-string v7, "1"

    .line 192
    .line 193
    invoke-virtual {v5, v6, v7}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v5, v1, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v5, v4, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v5}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    .line 215
    .line 216
    const-string v2, "PaySheetLoaded"

    .line 217
    .line 218
    invoke-virtual {p1, v2, v1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/gh;->d()V

    .line 222
    .line 223
    .line 224
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 225
    .line 226
    return-object p1
.end method
