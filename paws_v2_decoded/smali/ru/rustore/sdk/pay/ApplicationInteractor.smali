.class public final Lru/rustore/sdk/pay/ApplicationInteractor;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/pay/internal/t0;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/t0;)V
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
    iput-object p1, p0, Lru/rustore/sdk/pay/ApplicationInteractor;->В:Lru/rustore/sdk/pay/internal/t0;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic purchase$default(Lru/rustore/sdk/pay/ApplicationInteractor;Lru/rustore/sdk/pay/model/PackageName;Lru/rustore/sdk/pay/model/SdkTheme;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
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
    invoke-virtual {p0, p1, p2}, Lru/rustore/sdk/pay/ApplicationInteractor;->purchase(Lru/rustore/sdk/pay/model/PackageName;Lru/rustore/sdk/pay/model/SdkTheme;)Lru/rustore/sdk/core/tasks/Task;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final purchase(Lru/rustore/sdk/pay/model/PackageName;Lru/rustore/sdk/pay/model/SdkTheme;)Lru/rustore/sdk/core/tasks/Task;
    .locals 3

    .line 1
    const-string v0, "packageName"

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
    iget-object v0, p0, Lru/rustore/sdk/pay/ApplicationInteractor;->В:Lru/rustore/sdk/pay/internal/t0;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/t0;->c:Lru/rustore/sdk/pay/internal/f4;

    .line 17
    .line 18
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/f4;->a()V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lru/rustore/sdk/pay/internal/j$a;

    .line 22
    .line 23
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/j$a;-><init>(Lru/rustore/sdk/pay/model/PackageName;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t0;->a:Lru/rustore/sdk/pay/internal/yp;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/yp;->a:Lru/rustore/sdk/pay/internal/l;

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
    iput-object v1, p1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 42
    .line 43
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t0;->d:Lru/rustore/sdk/pay/internal/po;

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
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t0;->e:Lru/rustore/sdk/pay/internal/aa;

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
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/t0;->b:Lru/rustore/sdk/pay/internal/w9;

    .line 93
    .line 94
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/w9;->a:Lru/rustore/sdk/pay/internal/ij;

    .line 95
    .line 96
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ij;->a:Lru/rustore/sdk/pay/internal/gj;

    .line 97
    .line 98
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/gj;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 99
    .line 100
    const/4 p2, 0x0

    .line 101
    const/4 v1, 0x1

    .line 102
    invoke-static {p1, p2, v1, p2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 107
    .line 108
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const/4 v2, 0x0

    .line 117
    invoke-static {p1, v2, v1, p2}, Lru/rustore/sdk/reactive/observable/ObservableTakeFirstKt;->takeFirst$default(Lru/rustore/sdk/reactive/observable/Observable;IILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    new-instance p2, Lru/rustore/sdk/pay/internal/s0;

    .line 122
    .line 123
    invoke-direct {p2, v0}, Lru/rustore/sdk/pay/internal/s0;-><init>(Lru/rustore/sdk/pay/internal/t0;)V

    .line 124
    .line 125
    .line 126
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/observable/ObservableMapKt;->map(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/observable/Observable;)Lru/rustore/sdk/core/tasks/Task;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    return-object p1
.end method
