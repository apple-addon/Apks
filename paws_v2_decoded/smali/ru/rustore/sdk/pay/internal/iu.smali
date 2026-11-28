.class public final Lru/rustore/sdk/pay/internal/iu;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/Url;

.field public final b:Lru/rustore/sdk/pay/internal/n7;

.field public final c:Lru/rustore/sdk/pay/internal/cq;

.field public final d:Lru/rustore/sdk/pay/internal/eu;

.field public final e:Lru/rustore/sdk/pay/internal/r9;

.field public final f:Lru/rustore/sdk/pay/internal/ku;

.field public final g:Lru/rustore/sdk/pay/internal/bu;

.field public final h:Lru/rustore/sdk/reactive/subject/Subject;

.field public final i:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/Url;)V
    .locals 4

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "authUrl"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/iu;->a:Lru/rustore/sdk/pay/model/Url;

    .line 14
    .line 15
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/hp;->c4:Lkotlin/Lazy;

    .line 16
    .line 17
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lru/rustore/sdk/pay/internal/l7;

    .line 22
    .line 23
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lru/rustore/sdk/pay/internal/n7;

    .line 30
    .line 31
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/iu;->b:Lru/rustore/sdk/pay/internal/n7;

    .line 32
    .line 33
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/cp;->y4:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lru/rustore/sdk/pay/internal/cq;

    .line 40
    .line 41
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/iu;->c:Lru/rustore/sdk/pay/internal/cq;

    .line 42
    .line 43
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/hp;->Y3:Lkotlin/Lazy;

    .line 44
    .line 45
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lru/rustore/sdk/pay/internal/eu;

    .line 50
    .line 51
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/iu;->d:Lru/rustore/sdk/pay/internal/eu;

    .line 52
    .line 53
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/hp;->X3:Lkotlin/Lazy;

    .line 54
    .line 55
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lru/rustore/sdk/pay/internal/r9;

    .line 60
    .line 61
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/iu;->e:Lru/rustore/sdk/pay/internal/r9;

    .line 62
    .line 63
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/hp;->I:Lkotlin/Lazy;

    .line 64
    .line 65
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Lru/rustore/sdk/pay/internal/ku;

    .line 70
    .line 71
    iput-object v2, p0, Lru/rustore/sdk/pay/internal/iu;->f:Lru/rustore/sdk/pay/internal/ku;

    .line 72
    .line 73
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Z3:Lkotlin/Lazy;

    .line 74
    .line 75
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lru/rustore/sdk/pay/internal/bu;

    .line 80
    .line 81
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/iu;->g:Lru/rustore/sdk/pay/internal/bu;

    .line 82
    .line 83
    new-instance v2, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 84
    .line 85
    new-instance v3, Lru/rustore/sdk/pay/internal/fu;

    .line 86
    .line 87
    invoke-virtual {v1, p1}, Lru/rustore/sdk/pay/internal/l7;->a(Lru/rustore/sdk/pay/model/Url;)Lru/rustore/sdk/pay/model/Url;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-direct {v3, p1}, Lru/rustore/sdk/pay/internal/fu;-><init>(Lru/rustore/sdk/pay/model/Url;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {v2, v3}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v2}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/iu;->h:Lru/rustore/sdk/reactive/subject/Subject;

    .line 102
    .line 103
    new-instance p1, Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/iu;->i:Ljava/util/ArrayList;

    .line 109
    .line 110
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/bu;->b:Lru/rustore/sdk/pay/internal/v;

    .line 111
    .line 112
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    .line 113
    .line 114
    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/bu;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 118
    .line 119
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v1, v0}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 124
    .line 125
    .line 126
    const-string v0, "rustore_payment"

    .line 127
    .line 128
    const-string v2, "3"

    .line 129
    .line 130
    invoke-virtual {v1, v0, v2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const-string v1, "payAuthAppears"

    .line 138
    .line 139
    invoke-virtual {p1, v1, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 144
    .line 145
    const-string v0, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 146
    .line 147
    const/4 v1, 0x2

    .line 148
    const/4 v2, 0x0

    .line 149
    invoke-direct {p1, v0, v2, v1, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 150
    .line 151
    .line 152
    throw p1
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 13

    .line 1
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/s;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v3, p1

    .line 11
    check-cast v3, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v3, v2

    .line 15
    :goto_0
    if-eqz v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->getCode()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move-object v3, v2

    .line 23
    :goto_1
    if-eqz v1, :cond_2

    .line 24
    .line 25
    move-object v1, p1

    .line 26
    check-cast v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_2
    move-object v1, v2

    .line 30
    :goto_2
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-nez v1, :cond_4

    .line 37
    .line 38
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-nez v1, :cond_4

    .line 43
    .line 44
    const-string v1, "Unknown error"

    .line 45
    .line 46
    :cond_4
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/iu;->g:Lru/rustore/sdk/pay/internal/bu;

    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    const-string v5, "errorType"

    .line 52
    .line 53
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v5, Lkotlin/collections/builders/MapBuilder;

    .line 57
    .line 58
    invoke-direct {v5}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    new-instance v6, Lkotlin/collections/builders/MapBuilder;

    .line 62
    .line 63
    invoke-direct {v6}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    iget-object v7, v4, Lru/rustore/sdk/pay/internal/bu;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 67
    .line 68
    invoke-virtual {v7}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 73
    .line 74
    .line 75
    const-string v7, "rustore_payment"

    .line 76
    .line 77
    const-string v8, "3"

    .line 78
    .line 79
    invoke-virtual {v6, v7, v8}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v5, v6}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    const-string v6, "error_type"

    .line 90
    .line 91
    invoke-virtual {v5, v6, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    const-string v0, "error_message"

    .line 95
    .line 96
    invoke-virtual {v5, v0, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    if-eqz v3, :cond_5

    .line 100
    .line 101
    const-string v0, "error_code"

    .line 102
    .line 103
    invoke-virtual {v5, v0, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_5
    invoke-virtual {v5}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, v4, Lru/rustore/sdk/pay/internal/bu;->b:Lru/rustore/sdk/pay/internal/v;

    .line 111
    .line 112
    const-string v3, "payAuthError"

    .line 113
    .line 114
    invoke-virtual {v1, v3, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/iu;->e:Lru/rustore/sdk/pay/internal/r9;

    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 123
    .line 124
    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/iu;->b:Lru/rustore/sdk/pay/internal/n7;

    .line 128
    .line 129
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 130
    .line 131
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 132
    .line 133
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 134
    .line 135
    new-instance v3, Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 136
    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 140
    .line 141
    move-object v5, v1

    .line 142
    goto :goto_3

    .line 143
    :cond_6
    move-object v5, v2

    .line 144
    :goto_3
    if-eqz v0, :cond_7

    .line 145
    .line 146
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 147
    .line 148
    move-object v7, v1

    .line 149
    goto :goto_4

    .line 150
    :cond_7
    move-object v7, v2

    .line 151
    :goto_4
    if-eqz v0, :cond_8

    .line 152
    .line 153
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->a:Lru/rustore/sdk/pay/model/OrderId;

    .line 154
    .line 155
    move-object v4, v1

    .line 156
    goto :goto_5

    .line 157
    :cond_8
    move-object v4, v2

    .line 158
    :goto_5
    if-eqz v0, :cond_9

    .line 159
    .line 160
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->g:Lru/rustore/sdk/pay/internal/wi;

    .line 161
    .line 162
    if-eqz v1, :cond_9

    .line 163
    .line 164
    invoke-interface {v1}, Lru/rustore/sdk/pay/internal/wi;->getQuantity()Lru/rustore/sdk/pay/model/Quantity;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    move-object v8, v1

    .line 169
    goto :goto_6

    .line 170
    :cond_9
    move-object v8, v2

    .line 171
    :goto_6
    if-eqz v0, :cond_a

    .line 172
    .line 173
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->b:Lru/rustore/sdk/pay/model/ProductId;

    .line 174
    .line 175
    move-object v6, v1

    .line 176
    goto :goto_7

    .line 177
    :cond_a
    move-object v6, v2

    .line 178
    :goto_7
    if-eqz v0, :cond_b

    .line 179
    .line 180
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->e:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 181
    .line 182
    move-object v9, v1

    .line 183
    goto :goto_8

    .line 184
    :cond_b
    move-object v9, v2

    .line 185
    :goto_8
    if-eqz v0, :cond_c

    .line 186
    .line 187
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    .line 188
    .line 189
    move-object v11, v1

    .line 190
    goto :goto_9

    .line 191
    :cond_c
    move-object v11, v2

    .line 192
    :goto_9
    if-eqz v0, :cond_d

    .line 193
    .line 194
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/rd;->h:Z

    .line 195
    .line 196
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    :cond_d
    move-object v12, p1

    .line 201
    move-object v10, v2

    .line 202
    invoke-direct/range {v3 .. v12}, Lru/rustore/sdk/pay/internal/ej$b$b;-><init>(Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/PurchaseType;Ljava/lang/Boolean;Lru/rustore/sdk/pay/model/ProductType;Ljava/lang/Throwable;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/iu;->d:Lru/rustore/sdk/pay/internal/eu;

    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/eu;->a:Lru/rustore/sdk/pay/internal/an;

    .line 211
    .line 212
    const/4 v0, 0x0

    .line 213
    invoke-virtual {p1, v3, v0}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/ej;Z)V

    .line 214
    .line 215
    .line 216
    return-void
.end method

.method public final onCleared()V
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/iu;->i:Ljava/util/ArrayList;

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
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 17
    .line 18
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method
