.class public final Lru/rustore/sdk/pay/internal/sh;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gh;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/j$b;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;Lru/rustore/sdk/pay/internal/j$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/sh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/sh;->b:Lru/rustore/sdk/pay/internal/j$b;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/rd;

    .line 2
    .line 3
    const-string v0, "productPurchase"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/sh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/sh;->b:Lru/rustore/sdk/pay/internal/j$b;

    .line 11
    .line 12
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/j$b;->b:Lru/rustore/sdk/pay/internal/p;

    .line 13
    .line 14
    sget-object v2, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 15
    .line 16
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 17
    .line 18
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 23
    .line 24
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 25
    .line 26
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 27
    .line 28
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->X2:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lru/rustore/sdk/pay/internal/sf;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    const-string v5, "analyticsProductType"

    .line 40
    .line 41
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v5, "invoiceId"

    .line 45
    .line 46
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v6, "purchaseId"

    .line 50
    .line 51
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v7, "purchaseType"

    .line 55
    .line 56
    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance v7, Lkotlin/collections/builders/MapBuilder;

    .line 60
    .line 61
    invoke-direct {v7}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 65
    .line 66
    invoke-virtual {v8}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-virtual {v7, v8}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 71
    .line 72
    .line 73
    instance-of v8, v1, Lru/rustore/sdk/pay/internal/p$a$a;

    .line 74
    .line 75
    if-eqz v8, :cond_0

    .line 76
    .line 77
    const-string v1, "3"

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    instance-of v8, v1, Lru/rustore/sdk/pay/internal/p$a$b;

    .line 81
    .line 82
    if-eqz v8, :cond_1

    .line 83
    .line 84
    const-string v1, "4"

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    instance-of v1, v1, Lru/rustore/sdk/pay/internal/o;

    .line 88
    .line 89
    if-eqz v1, :cond_2

    .line 90
    .line 91
    const-string v1, "2"

    .line 92
    .line 93
    :goto_0
    const-string v8, "purchase_type"

    .line 94
    .line 95
    invoke-virtual {v7, v8, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 99
    .line 100
    const-string v2, "rustore_payment"

    .line 101
    .line 102
    invoke-static {v7, v2, v1, v3, v5}, Lru/rustore/sdk/pay/internal/rf;->a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v7, v6, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v7}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    .line 117
    .line 118
    const-string v2, "paySheet.purchaseProduct"

    .line 119
    .line 120
    invoke-virtual {v0, v2, v1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/sh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 124
    .line 125
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 126
    .line 127
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 128
    .line 129
    new-instance v3, Lru/rustore/sdk/pay/internal/ki$c;

    .line 130
    .line 131
    invoke-direct {v3, v1, v2}, Lru/rustore/sdk/pay/internal/ki$c;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 135
    .line 136
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Y1:Lkotlin/Lazy;

    .line 137
    .line 138
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Lru/rustore/sdk/pay/internal/mi;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 148
    .line 149
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 153
    .line 154
    invoke-virtual {v0, v3}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/sh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 158
    .line 159
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 160
    .line 161
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->R2:Lkotlin/Lazy;

    .line 162
    .line 163
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Lru/rustore/sdk/pay/internal/m7;

    .line 168
    .line 169
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/m7;->a(Lru/rustore/sdk/pay/model/PurchaseId;)Lru/rustore/sdk/reactive/single/Single;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    new-instance v1, Lru/rustore/sdk/pay/internal/rh;

    .line 176
    .line 177
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/sh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 178
    .line 179
    invoke-direct {v1, v2, p1}, Lru/rustore/sdk/pay/internal/rh;-><init>(Lru/rustore/sdk/pay/internal/gh;Lru/rustore/sdk/pay/internal/rd;)V

    .line 180
    .line 181
    .line 182
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    return-object p1

    .line 187
    :cond_2
    new-instance p1, Lׅ/zm;

    .line 188
    .line 189
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 190
    .line 191
    .line 192
    throw p1
.end method
