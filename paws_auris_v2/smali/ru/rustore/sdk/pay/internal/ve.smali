.class public final Lru/rustore/sdk/pay/internal/ve;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/ue;

.field public final b:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final c:Lru/rustore/sdk/pay/internal/pe;

.field public final d:Lru/rustore/sdk/pay/internal/m7;

.field public final e:Lru/rustore/sdk/pay/internal/n7;

.field public final f:Lru/rustore/sdk/pay/internal/se;

.field public final g:Lru/rustore/sdk/pay/internal/fe;

.field public final h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

.field public final i:Lru/rustore/sdk/reactive/subject/Subject;

.field public j:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ue;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 5

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    const-string v2, "consentStatus"

    .line 7
    .line 8
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v2, "purchaseId"

    .line 12
    .line 13
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->a:Lru/rustore/sdk/pay/internal/ue;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ve;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 22
    .line 23
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->V1:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lru/rustore/sdk/pay/internal/pe;

    .line 30
    .line 31
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->c:Lru/rustore/sdk/pay/internal/pe;

    .line 32
    .line 33
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->R2:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lru/rustore/sdk/pay/internal/m7;

    .line 40
    .line 41
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->d:Lru/rustore/sdk/pay/internal/m7;

    .line 42
    .line 43
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/hp;->L2:Lkotlin/Lazy;

    .line 44
    .line 45
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lru/rustore/sdk/pay/internal/n7;

    .line 50
    .line 51
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 52
    .line 53
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/hp;->O3:Lkotlin/Lazy;

    .line 54
    .line 55
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lru/rustore/sdk/pay/internal/se;

    .line 60
    .line 61
    iput-object v3, p0, Lru/rustore/sdk/pay/internal/ve;->f:Lru/rustore/sdk/pay/internal/se;

    .line 62
    .line 63
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->G3:Lkotlin/Lazy;

    .line 64
    .line 65
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lru/rustore/sdk/pay/internal/fe;

    .line 70
    .line 71
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ve;->g:Lru/rustore/sdk/pay/internal/fe;

    .line 72
    .line 73
    new-instance v3, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 74
    .line 75
    sget-object v4, Lru/rustore/sdk/pay/internal/te$a;->a:Lru/rustore/sdk/pay/internal/te$a;

    .line 76
    .line 77
    invoke-direct {v3, v4}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iput-object v3, p0, Lru/rustore/sdk/pay/internal/ve;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 81
    .line 82
    invoke-static {v3}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iput-object v3, p0, Lru/rustore/sdk/pay/internal/ve;->i:Lru/rustore/sdk/reactive/subject/Subject;

    .line 87
    .line 88
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ve;->a()Lru/rustore/sdk/pay/internal/t;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 93
    .line 94
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 95
    .line 96
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 97
    .line 98
    if-eqz p1, :cond_0

    .line 99
    .line 100
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 101
    .line 102
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    new-instance p1, Lkotlin/collections/builders/MapBuilder;

    .line 106
    .line 107
    invoke-direct {p1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/fe;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 111
    .line 112
    invoke-virtual {v4}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {p1, v4}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 117
    .line 118
    .line 119
    if-eqz v3, :cond_1

    .line 120
    .line 121
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 122
    .line 123
    const-string v4, "rustore_payment"

    .line 124
    .line 125
    invoke-virtual {p1, v4, v3}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    check-cast v3, Ljava/lang/String;

    .line 130
    .line 131
    :cond_1
    if-eqz v1, :cond_2

    .line 132
    .line 133
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/InvoiceId;->getValue()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    if-eqz v1, :cond_2

    .line 138
    .line 139
    const-string v3, "invoiceId"

    .line 140
    .line 141
    invoke-virtual {p1, v3, v1}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Ljava/lang/String;

    .line 146
    .line 147
    :cond_2
    invoke-virtual {p2}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-virtual {p1, v2, p2}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iget-object p2, v0, Lru/rustore/sdk/pay/internal/fe;->b:Lru/rustore/sdk/pay/internal/v;

    .line 159
    .line 160
    const-string v0, "PaySheetPaymentPSPConsentShowed"

    .line 161
    .line 162
    invoke-virtual {p2, v0, p1}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_3
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 167
    .line 168
    const-string p2, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 169
    .line 170
    const/4 v0, 0x2

    .line 171
    invoke-direct {p1, p2, v1, v0, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 172
    .line 173
    .line 174
    throw p1
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/internal/t;
    .locals 1

    .line 20
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ve;->e:Lru/rustore/sdk/pay/internal/n7;

    .line 21
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/n7;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 22
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 23
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    if-eqz v0, :cond_0

    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/rd;->f:Lru/rustore/sdk/pay/model/ProductType;

    if-eqz v0, :cond_0

    .line 25
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final a(Lru/rustore/sdk/pay/internal/ue;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ve;->h:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    sget-object v1, Lru/rustore/sdk/pay/internal/te$c;->a:Lru/rustore/sdk/pay/internal/te$c;

    .line 2
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ve;->c:Lru/rustore/sdk/pay/internal/pe;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const-string v1, "status"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/pe;->a:Lru/rustore/sdk/pay/internal/he;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/he;->a:Lru/rustore/sdk/pay/internal/me;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-eq v3, v4, :cond_1

    const/4 v0, 0x2

    if-eq v3, v0, :cond_0

    const/4 v0, 0x3

    if-eq v3, v0, :cond_0

    const/4 v0, 0x4

    if-eq v3, v0, :cond_0

    .line 8
    new-instance p1, Lׅ/zm;

    .line 9
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 10
    throw p1

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported PSP consent status for agreement: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const/4 v4, 0x0

    .line 11
    :cond_2
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v5, Lru/rustore/sdk/pay/internal/ke;

    invoke-direct {v5, v2, v4}, Lru/rustore/sdk/pay/internal/ke;-><init>(Lru/rustore/sdk/pay/internal/me;Z)V

    invoke-virtual {v3, v5}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v3

    .line 12
    sget-object v4, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v5

    invoke-static {v3, v5}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v3

    .line 13
    new-instance v5, Lru/rustore/sdk/pay/internal/le;

    iget-object v2, v2, Lru/rustore/sdk/pay/internal/me;->a:Lru/rustore/sdk/pay/internal/h1;

    invoke-direct {v5, v2}, Lru/rustore/sdk/pay/internal/le;-><init>(Ljava/lang/Object;)V

    invoke-static {v3, v5}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v2

    .line 14
    new-instance v3, Lru/rustore/sdk/pay/internal/ge;

    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/ge;-><init>(Lru/rustore/sdk/pay/internal/he;)V

    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v1

    .line 15
    new-instance v2, Lru/rustore/sdk/pay/internal/oe;

    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pe;->b:Lru/rustore/sdk/pay/internal/ne;

    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/oe;-><init>(Ljava/lang/Object;)V

    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 16
    new-instance v1, Lru/rustore/sdk/pay/internal/ve$a;

    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/ve$a;-><init>(Lru/rustore/sdk/pay/internal/ve;)V

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 17
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v1

    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 18
    new-instance v1, Lru/rustore/sdk/pay/internal/ve$b;

    invoke-direct {v1, p0, p1}, Lru/rustore/sdk/pay/internal/ve$b;-><init>(Lru/rustore/sdk/pay/internal/ve;Lru/rustore/sdk/pay/internal/ue;)V

    new-instance p1, Lru/rustore/sdk/pay/internal/ve$c;

    invoke-direct {p1, p0}, Lru/rustore/sdk/pay/internal/ve$c;-><init>(Lru/rustore/sdk/pay/internal/ve;)V

    invoke-static {v0, v1, p1}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ve;->j:Lru/rustore/sdk/reactive/core/Disposable;

    return-void
.end method

.method public final onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ve;->j:Lru/rustore/sdk/reactive/core/Disposable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
