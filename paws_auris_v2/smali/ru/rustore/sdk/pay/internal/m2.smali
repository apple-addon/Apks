.class public final synthetic Lru/rustore/sdk/pay/internal/m2;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/y2;)V
    .locals 6

    .line 1
    const-string v4, "selectBank"

    .line 2
    .line 3
    const-string v5, "selectBank(Lru/rustore/sdk/pay/internal/bank/domain/BankApp;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/y2;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/y1;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lru/rustore/sdk/pay/internal/y2;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/y2;->m:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 16
    .line 17
    sget-object v2, Lru/rustore/sdk/pay/internal/t2$c;->a:Lru/rustore/sdk/pay/internal/t2$c;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/y2;->a()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/y2;->f:Lru/rustore/sdk/pay/internal/pl;

    .line 27
    .line 28
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/y2;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v3, "purchaseId"

    .line 34
    .line 35
    invoke-static {v10, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/pl;->c:Lru/rustore/sdk/pay/internal/n;

    .line 39
    .line 40
    sget-object v4, Lru/rustore/sdk/pay/internal/m$b;->a:Lru/rustore/sdk/pay/internal/m$b;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const-string v5, "state"

    .line 46
    .line 47
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iput-object v4, v3, Lru/rustore/sdk/pay/internal/n;->a:Lru/rustore/sdk/pay/internal/m;

    .line 51
    .line 52
    if-eqz v1, :cond_0

    .line 53
    .line 54
    new-instance v3, Lru/rustore/sdk/pay/internal/ki$e;

    .line 55
    .line 56
    invoke-direct {v3, v10, v1}, Lru/rustore/sdk/pay/internal/ki$e;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/pl;->d:Lru/rustore/sdk/pay/internal/mi;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 70
    .line 71
    invoke-virtual {v1, v3}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    iget-object v1, v2, Lru/rustore/sdk/pay/internal/pl;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 75
    .line 76
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/pl;->b:Lru/rustore/sdk/pay/internal/x1;

    .line 77
    .line 78
    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/x1;->a()Lru/rustore/sdk/pay/model/Url;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    iget-object v12, v1, Lru/rustore/sdk/pay/internal/uc;->a:Lru/rustore/sdk/pay/internal/pa;

    .line 86
    .line 87
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    iget-object v3, v12, Lru/rustore/sdk/pay/internal/pa;->a:Lru/rustore/sdk/pay/internal/ob;

    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    const-string v9, "SBP"

    .line 96
    .line 97
    const/16 v11, 0x1e

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v7, 0x0

    .line 102
    const/4 v8, 0x0

    .line 103
    invoke-static/range {v3 .. v11}, Lru/rustore/sdk/pay/internal/ob;->a(Lru/rustore/sdk/pay/internal/ob;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;Lru/rustore/sdk/pay/model/SdkTheme;Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;I)Lru/rustore/sdk/reactive/single/Single;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    new-instance v5, Lru/rustore/sdk/pay/internal/mb;

    .line 108
    .line 109
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/ob;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 110
    .line 111
    invoke-direct {v5, v3}, Lru/rustore/sdk/pay/internal/mb;-><init>(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v4, v5}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    new-instance v4, Lru/rustore/sdk/pay/internal/na;

    .line 119
    .line 120
    invoke-direct {v4, v12}, Lru/rustore/sdk/pay/internal/na;-><init>(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v3, v4}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    new-instance v4, Lru/rustore/sdk/pay/internal/sc;

    .line 128
    .line 129
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/uc;->b:Lru/rustore/sdk/pay/internal/pb;

    .line 130
    .line 131
    invoke-direct {v4, v1}, Lru/rustore/sdk/pay/internal/sc;-><init>(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v3, v4}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    new-instance v3, Lru/rustore/sdk/pay/internal/ol;

    .line 139
    .line 140
    invoke-direct {v3, v10, v2}, Lru/rustore/sdk/pay/internal/ol;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/pl;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v1, v3}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 148
    .line 149
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    new-instance v2, Lru/rustore/sdk/pay/internal/w2;

    .line 158
    .line 159
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/w2;-><init>(Lru/rustore/sdk/pay/internal/y2;)V

    .line 160
    .line 161
    .line 162
    new-instance v3, Lru/rustore/sdk/pay/internal/x2;

    .line 163
    .line 164
    invoke-direct {v3, v0, p1}, Lru/rustore/sdk/pay/internal/x2;-><init>(Lru/rustore/sdk/pay/internal/y2;Lru/rustore/sdk/pay/internal/y1;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/y2;->o:Ljava/util/ArrayList;

    .line 172
    .line 173
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p1
.end method
