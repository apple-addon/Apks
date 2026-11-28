.class public final Lru/rustore/sdk/pay/internal/ve$b;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/ve;->a(Lru/rustore/sdk/pay/internal/ue;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ve;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/ue;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ve;Lru/rustore/sdk/pay/internal/ue;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ve$b;->a:Lru/rustore/sdk/pay/internal/ve;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ve$b;->b:Lru/rustore/sdk/pay/internal/ue;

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
    .locals 10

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ve$b;->a:Lru/rustore/sdk/pay/internal/ve;

    .line 9
    .line 10
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ve;->g:Lru/rustore/sdk/pay/internal/fe;

    .line 11
    .line 12
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/ve$b;->b:Lru/rustore/sdk/pay/internal/ue;

    .line 13
    .line 14
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/ve;->a()Lru/rustore/sdk/pay/internal/t;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/ve$b;->a:Lru/rustore/sdk/pay/internal/ve;

    .line 19
    .line 20
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/ve;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 21
    .line 22
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 23
    .line 24
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 25
    .line 26
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v4, v5

    .line 35
    :goto_0
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/ve;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/s;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    instance-of v8, p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 46
    .line 47
    if-eqz v8, :cond_1

    .line 48
    .line 49
    check-cast p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object p1, v5

    .line 53
    :goto_1
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->getCode()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const-string p1, "consentStatus"

    .line 63
    .line 64
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string p1, "purchaseId"

    .line 68
    .line 69
    invoke-static {v3, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v8, "errorType"

    .line 73
    .line 74
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v8, Lkotlin/collections/builders/MapBuilder;

    .line 78
    .line 79
    invoke-direct {v8}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v9, v1, Lru/rustore/sdk/pay/internal/fe;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 83
    .line 84
    invoke-virtual {v9}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    invoke-virtual {v8, v9}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 89
    .line 90
    .line 91
    sget-object v9, Lru/rustore/sdk/pay/internal/ue;->a:Lru/rustore/sdk/pay/internal/ue;

    .line 92
    .line 93
    if-ne v2, v9, :cond_3

    .line 94
    .line 95
    const-string v2, "agree"

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    const-string v2, "not_now"

    .line 99
    .line 100
    :goto_2
    const-string v9, "consent_result"

    .line 101
    .line 102
    invoke-virtual {v8, v9, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    if-nez v6, :cond_4

    .line 106
    .line 107
    const-string v6, ""

    .line 108
    .line 109
    :cond_4
    const-string v2, "error_message"

    .line 110
    .line 111
    invoke-virtual {v8, v2, v6}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    const-string v2, "error_type"

    .line 115
    .line 116
    invoke-virtual {v8, v2, v7}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    if-eqz v5, :cond_5

    .line 120
    .line 121
    const-string v2, "error_code"

    .line 122
    .line 123
    invoke-virtual {v8, v2, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Ljava/lang/String;

    .line 128
    .line 129
    :cond_5
    if-eqz v0, :cond_6

    .line 130
    .line 131
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 132
    .line 133
    const-string v2, "rustore_payment"

    .line 134
    .line 135
    invoke-virtual {v8, v2, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Ljava/lang/String;

    .line 140
    .line 141
    :cond_6
    if-eqz v4, :cond_7

    .line 142
    .line 143
    invoke-virtual {v4}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    if-eqz v0, :cond_7

    .line 148
    .line 149
    const-string v2, "invoiceId"

    .line 150
    .line 151
    invoke-virtual {v8, v2, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Ljava/lang/String;

    .line 156
    .line 157
    :cond_7
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v8, p1, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v8}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/fe;->b:Lru/rustore/sdk/pay/internal/v;

    .line 169
    .line 170
    const-string v1, "PaySheetPaymentPSPCardsAddError"

    .line 171
    .line 172
    invoke-virtual {v0, v1, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 173
    .line 174
    .line 175
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ve$b;->a:Lru/rustore/sdk/pay/internal/ve;

    .line 176
    .line 177
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ve;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 178
    .line 179
    new-instance v0, Lru/rustore/sdk/pay/internal/te$b;

    .line 180
    .line 181
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ve$b;->b:Lru/rustore/sdk/pay/internal/ue;

    .line 182
    .line 183
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/internal/te$b;-><init>(Lru/rustore/sdk/pay/internal/ue;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p1
.end method
