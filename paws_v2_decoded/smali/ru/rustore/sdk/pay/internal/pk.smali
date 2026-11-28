.class public final Lru/rustore/sdk/pay/internal/pk;
.super Lׅ/s72;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cp;

.field public final b:Lru/rustore/sdk/reactive/subject/Subject;


# direct methods
.method public constructor <init>()V
    .locals 12

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/s72;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/pk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L3:Lkotlin/Lazy;

    .line 11
    .line 12
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lru/rustore/sdk/pay/internal/lm;

    .line 17
    .line 18
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 19
    .line 20
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/lm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 21
    .line 22
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/lm;->c:Lru/rustore/sdk/pay/internal/n;

    .line 23
    .line 24
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 25
    .line 26
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/lm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 27
    .line 28
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/lm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 29
    .line 30
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lm;->g:Lru/rustore/sdk/pay/internal/om;

    .line 31
    .line 32
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/lm;->h:Lru/rustore/sdk/pay/internal/mm;

    .line 33
    .line 34
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/lm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 35
    .line 36
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/lm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 37
    .line 38
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 39
    .line 40
    const-string v11, "successUrlRepository"

    .line 41
    .line 42
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v1, "failureUrlRepository"

    .line 46
    .line 47
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v1, "activePurchaseStateRepository"

    .line 51
    .line 52
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v1, "getActivePurchaseUseCase"

    .line 56
    .line 57
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v1, "getPurchaseApplicationUseCase"

    .line 61
    .line 62
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string v1, "getProductPurchaseUseCase"

    .line 66
    .line 67
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v1, "rejectPurchaseUseCase"

    .line 71
    .line 72
    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string v1, "router"

    .line 76
    .line 77
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v1, "analytics"

    .line 81
    .line 82
    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v1, "postMessageFactory"

    .line 86
    .line 87
    invoke-static {v10, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v1, "logger"

    .line 91
    .line 92
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 98
    .line 99
    .line 100
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 101
    .line 102
    sget-object v1, Lru/rustore/sdk/pay/internal/nm$a;->a:Lru/rustore/sdk/pay/internal/nm$a;

    .line 103
    .line 104
    invoke-direct {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/pk;->b:Lru/rustore/sdk/reactive/subject/Subject;

    .line 112
    .line 113
    return-void

    .line 114
    :cond_0
    new-instance v0, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 115
    .line 116
    const-string v1, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 117
    .line 118
    const/4 v2, 0x2

    .line 119
    const/4 v3, 0x0

    .line 120
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 121
    .line 122
    .line 123
    throw v0
.end method


# virtual methods
.method public final onCleared()V
    .locals 12

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/pk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L3:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/internal/lm;

    .line 10
    .line 11
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/lm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 12
    .line 13
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/lm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 14
    .line 15
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/lm;->c:Lru/rustore/sdk/pay/internal/n;

    .line 16
    .line 17
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 18
    .line 19
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/lm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 20
    .line 21
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/lm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 22
    .line 23
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lm;->g:Lru/rustore/sdk/pay/internal/om;

    .line 24
    .line 25
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/lm;->h:Lru/rustore/sdk/pay/internal/mm;

    .line 26
    .line 27
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/lm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 28
    .line 29
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/lm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 30
    .line 31
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 32
    .line 33
    const-string v11, "successUrlRepository"

    .line 34
    .line 35
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "failureUrlRepository"

    .line 39
    .line 40
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v1, "activePurchaseStateRepository"

    .line 44
    .line 45
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "getActivePurchaseUseCase"

    .line 49
    .line 50
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v1, "getPurchaseApplicationUseCase"

    .line 54
    .line 55
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v1, "getProductPurchaseUseCase"

    .line 59
    .line 60
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v1, "rejectPurchaseUseCase"

    .line 64
    .line 65
    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v1, "router"

    .line 69
    .line 70
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v1, "analytics"

    .line 74
    .line 75
    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v1, "postMessageFactory"

    .line 79
    .line 80
    invoke-static {v10, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v1, "logger"

    .line 84
    .line 85
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v0, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    new-instance v1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 94
    .line 95
    sget-object v2, Lru/rustore/sdk/pay/internal/nm$a;->a:Lru/rustore/sdk/pay/internal/nm$a;

    .line 96
    .line 97
    invoke-direct {v1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1}, Lru/rustore/sdk/reactive/subject/SubjectExtensionsKt;->asSubject(Lru/rustore/sdk/reactive/subject/MutableStateSubject;)Lru/rustore/sdk/reactive/subject/Subject;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    const/4 v2, 0x0

    .line 108
    :goto_0
    if-ge v2, v1, :cond_0

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    add-int/lit8 v2, v2, 0x1

    .line 115
    .line 116
    check-cast v3, Lru/rustore/sdk/reactive/core/Disposable;

    .line 117
    .line 118
    invoke-interface {v3}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_0
    return-void
.end method
