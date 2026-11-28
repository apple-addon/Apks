.class public final Lru/rustore/sdk/pay/internal/j3;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/k3;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/k3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/j3;->a:Lru/rustore/sdk/pay/internal/k3;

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
    .locals 24

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Ljava/util/List;

    .line 4
    .line 5
    const-string v1, "dtoList"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/j3;->a:Lru/rustore/sdk/pay/internal/k3;

    .line 13
    .line 14
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/k3;->b:Lru/rustore/sdk/pay/internal/i3;

    .line 15
    .line 16
    new-instance v3, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Lru/rustore/sdk/pay/internal/d3;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    const-string v5, "dto"

    .line 45
    .line 46
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v7, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 50
    .line 51
    iget-object v5, v4, Lru/rustore/sdk/pay/internal/d3;->a:Ljava/lang/String;

    .line 52
    .line 53
    invoke-direct {v7, v5}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v5, Lru/rustore/sdk/pay/model/ProductId;

    .line 57
    .line 58
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/d3;->b:Ljava/lang/String;

    .line 59
    .line 60
    invoke-direct {v5, v6}, Lru/rustore/sdk/pay/model/ProductId;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    new-instance v8, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 64
    .line 65
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/d3;->c:Ljava/lang/String;

    .line 66
    .line 67
    invoke-direct {v8, v6}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object v6, v4, Lru/rustore/sdk/pay/internal/d3;->d:Ljava/lang/String;

    .line 71
    .line 72
    if-eqz v6, :cond_0

    .line 73
    .line 74
    new-instance v10, Lru/rustore/sdk/pay/model/OrderId;

    .line 75
    .line 76
    invoke-direct {v10, v6}, Lru/rustore/sdk/pay/model/OrderId;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_0
    const/4 v10, 0x0

    .line 81
    :goto_1
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/i3;->b:Lru/rustore/sdk/pay/internal/uj;

    .line 82
    .line 83
    iget-object v11, v4, Lru/rustore/sdk/pay/internal/d3;->e:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v6, v11}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    iget-object v11, v2, Lru/rustore/sdk/pay/internal/i3;->a:Lru/rustore/sdk/pay/internal/xq;

    .line 90
    .line 91
    iget-object v12, v4, Lru/rustore/sdk/pay/internal/d3;->f:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v11, v12}, Lru/rustore/sdk/pay/internal/xq;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    new-instance v12, Lru/rustore/sdk/pay/model/Description;

    .line 98
    .line 99
    iget-object v13, v4, Lru/rustore/sdk/pay/internal/d3;->g:Ljava/lang/String;

    .line 100
    .line 101
    invoke-direct {v12, v13}, Lru/rustore/sdk/pay/model/Description;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v13, v2, Lru/rustore/sdk/pay/internal/i3;->c:Lru/rustore/sdk/pay/internal/o5;

    .line 105
    .line 106
    iget-object v14, v4, Lru/rustore/sdk/pay/internal/d3;->h:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {v14}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 112
    .line 113
    .line 114
    move-result-object v13

    .line 115
    new-instance v14, Lru/rustore/sdk/pay/model/Price;

    .line 116
    .line 117
    iget v15, v4, Lru/rustore/sdk/pay/internal/d3;->i:I

    .line 118
    .line 119
    invoke-direct {v14, v15}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 120
    .line 121
    .line 122
    new-instance v15, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 123
    .line 124
    iget-object v9, v4, Lru/rustore/sdk/pay/internal/d3;->j:Ljava/lang/String;

    .line 125
    .line 126
    invoke-direct {v15, v9}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    new-instance v9, Lru/rustore/sdk/pay/model/Currency;

    .line 130
    .line 131
    move-object/from16 v23, v0

    .line 132
    .line 133
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/d3;->k:Ljava/lang/String;

    .line 134
    .line 135
    invoke-direct {v9, v0}, Lru/rustore/sdk/pay/model/Currency;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/d3;->l:Ljava/lang/String;

    .line 139
    .line 140
    if-eqz v0, :cond_1

    .line 141
    .line 142
    new-instance v1, Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 143
    .line 144
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/model/DeveloperPayload;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    move-object/from16 v17, v1

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_1
    const/16 v17, 0x0

    .line 151
    .line 152
    :goto_2
    iget-boolean v0, v4, Lru/rustore/sdk/pay/internal/d3;->p:Z

    .line 153
    .line 154
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/i3;->c:Lru/rustore/sdk/pay/internal/o5;

    .line 155
    .line 156
    move/from16 v18, v0

    .line 157
    .line 158
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/d3;->m:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/o5;->a(Ljava/lang/String;)Ljava/util/Date;

    .line 164
    .line 165
    .line 166
    move-result-object v20

    .line 167
    iget-object v0, v4, Lru/rustore/sdk/pay/internal/d3;->n:Ljava/lang/String;

    .line 168
    .line 169
    const-string v1, "GRACE"

    .line 170
    .line 171
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v21

    .line 175
    new-instance v0, Lru/rustore/sdk/pay/model/SubscriptionToken;

    .line 176
    .line 177
    iget-object v1, v4, Lru/rustore/sdk/pay/internal/d3;->o:Ljava/lang/String;

    .line 178
    .line 179
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/model/SubscriptionToken;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    move-object/from16 v16, v9

    .line 183
    .line 184
    move-object v9, v10

    .line 185
    move-object v10, v6

    .line 186
    new-instance v6, Lru/rustore/sdk/pay/model/BillingSubscription;

    .line 187
    .line 188
    move-object/from16 v22, v0

    .line 189
    .line 190
    move-object/from16 v19, v5

    .line 191
    .line 192
    invoke-direct/range {v6 .. v22}, Lru/rustore/sdk/pay/model/BillingSubscription;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;Lru/rustore/sdk/pay/model/Description;Ljava/util/Date;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/DeveloperPayload;ZLru/rustore/sdk/pay/model/ProductId;Ljava/util/Date;ZLru/rustore/sdk/pay/model/SubscriptionToken;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-object/from16 v1, p0

    .line 199
    .line 200
    move-object/from16 v0, v23

    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_2
    return-object v3
.end method
