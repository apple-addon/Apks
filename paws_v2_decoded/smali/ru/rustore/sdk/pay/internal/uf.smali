.class public final Lru/rustore/sdk/pay/internal/uf;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/hh;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/fh;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/zf;

.field public final synthetic d:Z

.field public final synthetic e:Lru/rustore/sdk/pay/internal/t;

.field public final synthetic f:Lru/rustore/sdk/pay/model/InvoiceId;

.field public final synthetic g:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final synthetic h:Lru/rustore/sdk/pay/internal/ih;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/hh;Lru/rustore/sdk/pay/internal/fh;Lru/rustore/sdk/pay/internal/zf;ZLru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/ih;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/uf;->a:Lru/rustore/sdk/pay/internal/hh;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/uf;->b:Lru/rustore/sdk/pay/internal/fh;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/uf;->c:Lru/rustore/sdk/pay/internal/zf;

    .line 6
    .line 7
    iput-boolean p4, p0, Lru/rustore/sdk/pay/internal/uf;->d:Z

    .line 8
    .line 9
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/uf;->e:Lru/rustore/sdk/pay/internal/t;

    .line 10
    .line 11
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/uf;->f:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 12
    .line 13
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/uf;->g:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 14
    .line 15
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/uf;->h:Lru/rustore/sdk/pay/internal/ih;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "error"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/uf;->a:Lru/rustore/sdk/pay/internal/hh;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/uf;->b:Lru/rustore/sdk/pay/internal/fh;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/hh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/uf;->c:Lru/rustore/sdk/pay/internal/zf;

    .line 16
    .line 17
    iget-boolean v1, p0, Lru/rustore/sdk/pay/internal/uf;->d:Z

    .line 18
    .line 19
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/uf;->e:Lru/rustore/sdk/pay/internal/t;

    .line 20
    .line 21
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/uf;->f:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 22
    .line 23
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/uf;->g:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 24
    .line 25
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/uf;->h:Lru/rustore/sdk/pay/internal/ih;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    sget-object v1, Lru/rustore/sdk/pay/internal/t5;->a:Lru/rustore/sdk/pay/internal/t5;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sget-object v1, Lru/rustore/sdk/pay/internal/v5;->a:Lru/rustore/sdk/pay/internal/v5;

    .line 33
    .line 34
    :goto_0
    invoke-virtual {v5, v1}, Lru/rustore/sdk/pay/internal/ih;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/s;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    instance-of v5, p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    if-eqz v5, :cond_1

    .line 45
    .line 46
    move-object v5, p1

    .line 47
    check-cast v5, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move-object v5, v6

    .line 51
    :goto_1
    if-eqz v5, :cond_2

    .line 52
    .line 53
    invoke-virtual {v5}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->getCode()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    const-string p1, ""

    .line 64
    .line 65
    :cond_3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zf;->d:Lru/rustore/sdk/pay/internal/sf;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    const-string v5, "analyticsProductType"

    .line 71
    .line 72
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v5, Lkotlin/collections/builders/MapBuilder;

    .line 76
    .line 77
    invoke-direct {v5}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 81
    .line 82
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-virtual {v5, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 90
    .line 91
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->c()Ljava/util/Map;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    invoke-virtual {v5, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 96
    .line 97
    .line 98
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/sf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 99
    .line 100
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->b()Ljava/util/Map;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-virtual {v5, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 105
    .line 106
    .line 107
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 108
    .line 109
    const-string v7, "rustore_payment"

    .line 110
    .line 111
    invoke-virtual {v5, v7, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    if-eqz v3, :cond_4

    .line 115
    .line 116
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-eqz v2, :cond_4

    .line 121
    .line 122
    const-string v3, "invoiceId"

    .line 123
    .line 124
    invoke-virtual {v5, v3, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Ljava/lang/String;

    .line 129
    .line 130
    :cond_4
    if-eqz v4, :cond_5

    .line 131
    .line 132
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-eqz v2, :cond_5

    .line 137
    .line 138
    const-string v3, "purchaseId"

    .line 139
    .line 140
    invoke-virtual {v5, v3, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    check-cast v2, Ljava/lang/String;

    .line 145
    .line 146
    :cond_5
    const-string v2, "error_message"

    .line 147
    .line 148
    invoke-virtual {v5, v2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    if-eqz v1, :cond_6

    .line 152
    .line 153
    const-string p1, "error_type"

    .line 154
    .line 155
    invoke-virtual {v5, p1, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    check-cast p1, Ljava/lang/String;

    .line 160
    .line 161
    :cond_6
    if-eqz v6, :cond_7

    .line 162
    .line 163
    const-string p1, "error_code"

    .line 164
    .line 165
    invoke-virtual {v5, p1, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    :cond_7
    invoke-virtual {v5}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/sf;->b:Lru/rustore/sdk/pay/internal/v;

    .line 173
    .line 174
    const-string v1, "paySheetDiscountError"

    .line 175
    .line 176
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 177
    .line 178
    .line 179
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 180
    .line 181
    return-object p1
.end method
