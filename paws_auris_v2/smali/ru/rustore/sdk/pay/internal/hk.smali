.class public final Lru/rustore/sdk/pay/internal/hk;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/uc;

.field public final b:Lru/rustore/sdk/pay/internal/es;

.field public final c:Lru/rustore/sdk/pay/internal/b7;

.field public final d:Lru/rustore/sdk/pay/internal/po;

.field public final e:Lru/rustore/sdk/pay/internal/n;

.field public final f:Lru/rustore/sdk/pay/internal/mi;

.field public final g:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/b7;Lru/rustore/sdk/pay/internal/r9;Lru/rustore/sdk/pay/internal/uc;Lru/rustore/sdk/pay/internal/mi;Lru/rustore/sdk/pay/internal/po;Lru/rustore/sdk/pay/internal/es;)V
    .locals 1

    .line 1
    const-string v0, "paymentRepository"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "successUrlRepository"

    .line 7
    .line 8
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "failureUrlRepository"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "sdkThemeRepository"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "activePurchaseStateRepository"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "purchaseEventRepository"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "logger"

    .line 32
    .line 33
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/hk;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 40
    .line 41
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/hk;->b:Lru/rustore/sdk/pay/internal/es;

    .line 42
    .line 43
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/hk;->c:Lru/rustore/sdk/pay/internal/b7;

    .line 44
    .line 45
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/hk;->d:Lru/rustore/sdk/pay/internal/po;

    .line 46
    .line 47
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hk;->e:Lru/rustore/sdk/pay/internal/n;

    .line 48
    .line 49
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/hk;->f:Lru/rustore/sdk/pay/internal/mi;

    .line 50
    .line 51
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/hk;->g:Lru/rustore/sdk/pay/internal/r9;

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)Lru/rustore/sdk/reactive/single/Single;
    .locals 10

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hk;->e:Lru/rustore/sdk/pay/internal/n;

    .line 7
    .line 8
    sget-object v1, Lru/rustore/sdk/pay/internal/m$b;->a:Lru/rustore/sdk/pay/internal/m$b;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string v2, "state"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    new-instance v0, Lru/rustore/sdk/pay/internal/ki$e;

    .line 23
    .line 24
    invoke-direct {v0, p1, p2}, Lru/rustore/sdk/pay/internal/ki$e;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 25
    .line 26
    .line 27
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/hk;->f:Lru/rustore/sdk/pay/internal/mi;

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 38
    .line 39
    invoke-virtual {p2, v0}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/hk;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 43
    .line 44
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hk;->b:Lru/rustore/sdk/pay/internal/es;

    .line 45
    .line 46
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/es;->a:Lru/rustore/sdk/pay/internal/ds;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    new-instance v3, Lru/rustore/sdk/pay/model/Url;

    .line 52
    .line 53
    const-string v0, "https://api-m.rustore.ru/payment/redirect/success"

    .line 54
    .line 55
    invoke-direct {v3, v0}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hk;->c:Lru/rustore/sdk/pay/internal/b7;

    .line 59
    .line 60
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/b7;->a:Lru/rustore/sdk/pay/internal/a7;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    new-instance v4, Lru/rustore/sdk/pay/model/Url;

    .line 66
    .line 67
    const-string v0, "https://api-m.rustore.ru/payment/redirect/fail"

    .line 68
    .line 69
    invoke-direct {v4, v0}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/hk;->d:Lru/rustore/sdk/pay/internal/po;

    .line 73
    .line 74
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/po;->a()Lru/rustore/sdk/pay/model/SdkTheme;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    iget-object v0, p2, Lru/rustore/sdk/pay/internal/uc;->a:Lru/rustore/sdk/pay/internal/pa;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/pa;->a:Lru/rustore/sdk/pay/internal/ob;

    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    const-string v7, "MOBILE"

    .line 92
    .line 93
    const/16 v9, 0x9

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    const/4 v5, 0x0

    .line 97
    move-object v8, p1

    .line 98
    invoke-static/range {v1 .. v9}, Lru/rustore/sdk/pay/internal/ob;->a(Lru/rustore/sdk/pay/internal/ob;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;Lru/rustore/sdk/pay/model/SdkTheme;Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;I)Lru/rustore/sdk/reactive/single/Single;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance v2, Lru/rustore/sdk/pay/internal/ib;

    .line 103
    .line 104
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ob;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 105
    .line 106
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/ib;-><init>(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance v1, Lru/rustore/sdk/pay/internal/ja;

    .line 114
    .line 115
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/ja;-><init>(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p1, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-instance v0, Lru/rustore/sdk/pay/internal/oc;

    .line 123
    .line 124
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/uc;->b:Lru/rustore/sdk/pay/internal/pb;

    .line 125
    .line 126
    invoke-direct {v0, p2}, Lru/rustore/sdk/pay/internal/oc;-><init>(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    new-instance p2, Lru/rustore/sdk/pay/internal/hk$a;

    .line 134
    .line 135
    invoke-direct {p2, v8, p0}, Lru/rustore/sdk/pay/internal/hk$a;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/hk;)V

    .line 136
    .line 137
    .line 138
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    return-object p1
.end method
