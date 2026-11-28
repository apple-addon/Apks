.class public final Lru/rustore/sdk/pay/SubscriptionInteractor;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/pay/internal/rq;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/rq;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/SubscriptionInteractor;->В:Lru/rustore/sdk/pay/internal/rq;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic update$default(Lru/rustore/sdk/pay/SubscriptionInteractor;Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/SdkTheme;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, Lru/rustore/sdk/pay/model/SdkTheme;->LIGHT:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lru/rustore/sdk/pay/SubscriptionInteractor;->update(Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/SdkTheme;)Lru/rustore/sdk/core/tasks/Task;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final update(Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/SdkTheme;)Lru/rustore/sdk/core/tasks/Task;
    .locals 3

    .line 1
    const-string v0, "productId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sdkTheme"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/pay/SubscriptionInteractor;->В:Lru/rustore/sdk/pay/internal/rq;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rq;->c:Lru/rustore/sdk/pay/internal/f4;

    .line 17
    .line 18
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/f4;->a()V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/rq;->a:Lru/rustore/sdk/pay/internal/yp;

    .line 22
    .line 23
    new-instance v2, Lru/rustore/sdk/pay/internal/j$c;

    .line 24
    .line 25
    invoke-direct {v2, p1}, Lru/rustore/sdk/pay/internal/j$c;-><init>(Lru/rustore/sdk/pay/model/ProductId;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object p1, v1, Lru/rustore/sdk/pay/internal/yp;->a:Lru/rustore/sdk/pay/internal/l;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    iput-object v2, p1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 42
    .line 43
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/rq;->d:Lru/rustore/sdk/pay/internal/po;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/po;->a:Lru/rustore/sdk/pay/internal/oo;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/oo;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/rq;->e:Lru/rustore/sdk/pay/internal/aa;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/aa;->a:Landroid/content/Context;

    .line 64
    .line 65
    sget v1, Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity;->a:I

    .line 66
    .line 67
    const-string v1, "context"

    .line 68
    .line 69
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Landroid/content/Intent;

    .line 73
    .line 74
    const-class v2, Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity;

    .line 75
    .line 76
    invoke-direct {v1, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 77
    .line 78
    .line 79
    const/high16 v2, 0x10000000

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    const-string v2, "SDK_THEME_TAG"

    .line 85
    .line 86
    invoke-virtual {v1, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    const-string p2, "START_DESTINATION_TAG"

    .line 90
    .line 91
    const-string v2, "START_DESTINATION_SUBSCRIPTION_UPDATE"

    .line 92
    .line 93
    invoke-virtual {v1, p2, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/rq;->b:Lru/rustore/sdk/pay/internal/w9;

    .line 100
    .line 101
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/w9;->a:Lru/rustore/sdk/pay/internal/ij;

    .line 102
    .line 103
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ij;->a:Lru/rustore/sdk/pay/internal/gj;

    .line 104
    .line 105
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/gj;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 106
    .line 107
    const/4 p2, 0x0

    .line 108
    const/4 v1, 0x1

    .line 109
    invoke-static {p1, p2, v1, p2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 114
    .line 115
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    const/4 v2, 0x0

    .line 124
    invoke-static {p1, v2, v1, p2}, Lru/rustore/sdk/reactive/observable/ObservableTakeFirstKt;->takeFirst$default(Lru/rustore/sdk/reactive/observable/Observable;IILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-instance p2, Lru/rustore/sdk/pay/internal/qq;

    .line 129
    .line 130
    invoke-direct {p2, v0}, Lru/rustore/sdk/pay/internal/qq;-><init>(Lru/rustore/sdk/pay/internal/rq;)V

    .line 131
    .line 132
    .line 133
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/observable/ObservableMapKt;->map(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/observable/Observable;)Lru/rustore/sdk/core/tasks/Task;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    return-object p1
.end method
