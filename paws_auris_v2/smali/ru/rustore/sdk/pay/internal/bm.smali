.class public final Lru/rustore/sdk/pay/internal/bm;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/dm;

.field public final synthetic b:Lru/rustore/sdk/pay/model/AppUserEmail;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/dm;Lru/rustore/sdk/pay/model/AppUserEmail;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/bm;->a:Lru/rustore/sdk/pay/internal/dm;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/bm;->b:Lru/rustore/sdk/pay/model/AppUserEmail;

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
    .locals 8

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "throwable"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/bm;->a:Lru/rustore/sdk/pay/internal/dm;

    .line 9
    .line 10
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/dm;->b:Lru/rustore/sdk/pay/internal/n7;

    .line 11
    .line 12
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 13
    .line 14
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 15
    .line 16
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 17
    .line 18
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/dm;->e:Lru/rustore/sdk/pay/internal/rl;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    invoke-static {v4}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v4, v3

    .line 33
    :goto_0
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 36
    .line 37
    :cond_1
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dm;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 38
    .line 39
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/s;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    const-string v5, "purchaseId"

    .line 51
    .line 52
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v6, "errorType"

    .line 56
    .line 57
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    new-instance v6, Lkotlin/collections/builders/MapBuilder;

    .line 61
    .line 62
    invoke-direct {v6}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/rl;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 66
    .line 67
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 72
    .line 73
    .line 74
    const-string v7, "error_type"

    .line 75
    .line 76
    invoke-virtual {v6, v7, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    if-eqz v4, :cond_2

    .line 80
    .line 81
    iget-object v1, v4, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 82
    .line 83
    const-string v4, "rustore_payment"

    .line 84
    .line 85
    invoke-virtual {v6, v4, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Ljava/lang/String;

    .line 90
    .line 91
    :cond_2
    if-eqz v3, :cond_3

    .line 92
    .line 93
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    const-string v3, "invoiceId"

    .line 100
    .line 101
    invoke-virtual {v6, v3, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Ljava/lang/String;

    .line 106
    .line 107
    :cond_3
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v6, v5, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    if-nez p1, :cond_4

    .line 115
    .line 116
    const-string p1, ""

    .line 117
    .line 118
    :cond_4
    const-string v0, "error_message"

    .line 119
    .line 120
    invoke-virtual {v6, v0, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v6}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget-object v0, v2, Lru/rustore/sdk/pay/internal/rl;->b:Lru/rustore/sdk/pay/internal/v;

    .line 128
    .line 129
    const-string v1, "PaySheetGetReceiptSendError"

    .line 130
    .line 131
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/bm;->a:Lru/rustore/sdk/pay/internal/dm;

    .line 135
    .line 136
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/dm;->f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 137
    .line 138
    new-instance v0, Lru/rustore/sdk/pay/internal/am$b;

    .line 139
    .line 140
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/bm;->b:Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 141
    .line 142
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/internal/am$b;-><init>(Lru/rustore/sdk/pay/model/AppUserEmail;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 149
    .line 150
    return-object p1
.end method
