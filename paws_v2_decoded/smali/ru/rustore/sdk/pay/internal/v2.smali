.class public final Lru/rustore/sdk/pay/internal/v2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/y2;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/y2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/v2;->a:Lru/rustore/sdk/pay/internal/y2;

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
    .locals 10

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    const-string v0, "bankApps"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 9
    .line 10
    new-instance v1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    move-object v3, v2

    .line 30
    check-cast v3, Lru/rustore/sdk/pay/internal/y1;

    .line 31
    .line 32
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/y2;->e:Lru/rustore/sdk/pay/internal/i7;

    .line 33
    .line 34
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/y1;->c:Lru/rustore/sdk/pay/model/PackageName;

    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    const-string v5, "packageName"

    .line 40
    .line 41
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/i7;->a:Lru/rustore/sdk/pay/internal/k0;

    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget-object v4, v4, Lru/rustore/sdk/pay/internal/k0;->a:Lru/rustore/sdk/pay/internal/j0;

    .line 50
    .line 51
    invoke-virtual {v4, v3}, Lru/rustore/sdk/pay/internal/j0;->a(Lru/rustore/sdk/pay/model/PackageName;)Lru/rustore/sdk/pay/internal/i0;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    iget-boolean v3, v3, Lru/rustore/sdk/pay/internal/i0;->a:Z

    .line 56
    .line 57
    if-eqz v3, :cond_0

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/v2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 64
    .line 65
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/y2;->k:Lru/rustore/sdk/pay/internal/h2;

    .line 66
    .line 67
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/y2;->a(Lru/rustore/sdk/pay/internal/y2;)Lru/rustore/sdk/pay/internal/t;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/v2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 72
    .line 73
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/y2;->a()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/v2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 78
    .line 79
    iget-object v8, v2, Lru/rustore/sdk/pay/internal/y2;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    const-string v9, "purchaseId"

    .line 85
    .line 86
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sget-object v5, Lru/rustore/sdk/pay/internal/g2;->a:Lru/rustore/sdk/pay/internal/g2;

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    const/16 v6, 0x1e

    .line 93
    .line 94
    const-string v2, "/"

    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    invoke-static/range {v1 .. v6}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    new-instance v3, Lkotlin/collections/builders/MapBuilder;

    .line 102
    .line 103
    invoke-direct {v3}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/h2;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 107
    .line 108
    invoke-virtual {v4}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    invoke-virtual {v3, v4}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 113
    .line 114
    .line 115
    const-string v4, "installed_banks"

    .line 116
    .line 117
    invoke-virtual {v3, v4, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    if-eqz p1, :cond_2

    .line 121
    .line 122
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 123
    .line 124
    const-string v2, "rustore_payment"

    .line 125
    .line 126
    invoke-virtual {v3, v2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Ljava/lang/String;

    .line 131
    .line 132
    :cond_2
    if-eqz v7, :cond_3

    .line 133
    .line 134
    invoke-virtual {v7}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_3

    .line 139
    .line 140
    const-string v2, "invoiceId"

    .line 141
    .line 142
    invoke-virtual {v3, v2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Ljava/lang/String;

    .line 147
    .line 148
    :cond_3
    invoke-virtual {v8}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {v3, v9, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    const-string v2, "installedAppsCount"

    .line 164
    .line 165
    invoke-virtual {v3, v2, p1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v3}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h2;->b:Lru/rustore/sdk/pay/internal/v;

    .line 173
    .line 174
    const-string v2, "PaySheetPaymentSBP"

    .line 175
    .line 176
    invoke-virtual {v0, v2, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/v2;->a:Lru/rustore/sdk/pay/internal/y2;

    .line 180
    .line 181
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/y2;->m:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_4

    .line 188
    .line 189
    sget-object v0, Lru/rustore/sdk/pay/internal/t2$b;->a:Lru/rustore/sdk/pay/internal/t2$b;

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_4
    new-instance v0, Lru/rustore/sdk/pay/internal/t2$a;

    .line 193
    .line 194
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/internal/t2$a;-><init>(Ljava/util/ArrayList;)V

    .line 195
    .line 196
    .line 197
    :goto_1
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 201
    .line 202
    return-object p1
.end method
