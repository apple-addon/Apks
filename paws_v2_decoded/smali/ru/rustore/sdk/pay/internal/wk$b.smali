.class public final Lru/rustore/sdk/pay/internal/wk$b;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/wk;->a(Lru/rustore/sdk/pay/model/PurchaseId;Ljava/lang/String;Lru/rustore/sdk/pay/internal/ej;Lru/rustore/sdk/pay/model/InvoiceId;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/wk;

.field public final synthetic b:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/ej;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/wk;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/ej;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wk$b;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/wk$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/wk$b;->c:Lru/rustore/sdk/pay/internal/ej;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/ea;

    .line 2
    .line 3
    const-string v0, "paymentWithSavedCard"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk$b;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 11
    .line 12
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->w3:Lkotlin/Lazy;

    .line 13
    .line 14
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lru/rustore/sdk/pay/internal/zp;

    .line 19
    .line 20
    new-instance v1, Lru/rustore/sdk/pay/internal/vc$d;

    .line 21
    .line 22
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/wk$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 23
    .line 24
    invoke-direct {v1, v2}, Lru/rustore/sdk/pay/internal/vc$d;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk$b;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 31
    .line 32
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 33
    .line 34
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->E2:Lkotlin/Lazy;

    .line 35
    .line 36
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lru/rustore/sdk/pay/internal/mt;

    .line 41
    .line 42
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ea;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ea;->a:Lru/rustore/sdk/pay/model/Url;

    .line 48
    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk$b;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 52
    .line 53
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wk;->c:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 54
    .line 55
    iget-object v1, v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, Lru/rustore/sdk/pay/internal/qn;

    .line 58
    .line 59
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/qn$a;

    .line 60
    .line 61
    const-string v3, "purchase"

    .line 62
    .line 63
    if-eqz v2, :cond_0

    .line 64
    .line 65
    check-cast v1, Lru/rustore/sdk/pay/internal/qn$a;

    .line 66
    .line 67
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/qn$a;->b:Lru/rustore/sdk/pay/internal/v0;

    .line 68
    .line 69
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Lru/rustore/sdk/pay/internal/qn$a;

    .line 73
    .line 74
    invoke-direct {v2, p1, v1}, Lru/rustore/sdk/pay/internal/qn$a;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/internal/v0;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    move-object v1, v2

    .line 78
    goto :goto_1

    .line 79
    :cond_0
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/qn$c;

    .line 80
    .line 81
    if-eqz v2, :cond_1

    .line 82
    .line 83
    check-cast v1, Lru/rustore/sdk/pay/internal/qn$c;

    .line 84
    .line 85
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/qn$c;->b:Lru/rustore/sdk/pay/internal/rd;

    .line 86
    .line 87
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/qn$c;->c:Lru/rustore/sdk/pay/internal/nt;

    .line 88
    .line 89
    iget-boolean v1, v1, Lru/rustore/sdk/pay/internal/qn$c;->d:Z

    .line 90
    .line 91
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    new-instance v3, Lru/rustore/sdk/pay/internal/qn$c;

    .line 95
    .line 96
    invoke-direct {v3, p1, v2, v4, v1}, Lru/rustore/sdk/pay/internal/qn$c;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/internal/nt;Z)V

    .line 97
    .line 98
    .line 99
    move-object v1, v3

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    instance-of v2, v1, Lru/rustore/sdk/pay/internal/qn$d;

    .line 102
    .line 103
    if-eqz v2, :cond_2

    .line 104
    .line 105
    check-cast v1, Lru/rustore/sdk/pay/internal/qn$d;

    .line 106
    .line 107
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/qn$d;->b:Lru/rustore/sdk/pay/internal/rd;

    .line 108
    .line 109
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance v2, Lru/rustore/sdk/pay/internal/qn$d;

    .line 113
    .line 114
    invoke-direct {v2, p1, v1}, Lru/rustore/sdk/pay/internal/qn$d;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/internal/rd;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    instance-of p1, v1, Lru/rustore/sdk/pay/internal/qn$b;

    .line 119
    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    :goto_1
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_3
    new-instance p1, Lׅ/zm;

    .line 127
    .line 128
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 129
    .line 130
    .line 131
    throw p1

    .line 132
    :cond_4
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/wk$b;->a:Lru/rustore/sdk/pay/internal/wk;

    .line 133
    .line 134
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wk$b;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 135
    .line 136
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wk$b;->c:Lru/rustore/sdk/pay/internal/ej;

    .line 137
    .line 138
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 139
    .line 140
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->z2:Lkotlin/Lazy;

    .line 141
    .line 142
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    check-cast v2, Lru/rustore/sdk/pay/internal/v9;

    .line 147
    .line 148
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    const-string v3, "purchaseId"

    .line 152
    .line 153
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    sget-object v3, Lru/rustore/sdk/reactive/observable/Observable;->Companion:Lru/rustore/sdk/reactive/observable/Observable$Companion;

    .line 157
    .line 158
    new-instance v4, Lru/rustore/sdk/pay/internal/s9;

    .line 159
    .line 160
    invoke-direct {v4, v2, v0}, Lru/rustore/sdk/pay/internal/s9;-><init>(Lru/rustore/sdk/pay/internal/v9;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 161
    .line 162
    .line 163
    const/4 v0, 0x0

    .line 164
    const/4 v5, 0x1

    .line 165
    invoke-static {v3, v0, v4, v5, v0}, Lru/rustore/sdk/reactive/observable/Observable$Companion;->create$default(Lru/rustore/sdk/reactive/observable/Observable$Companion;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    sget-object v4, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 170
    .line 171
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-static {v3, v6}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    new-instance v6, Lru/rustore/sdk/pay/internal/t9;

    .line 180
    .line 181
    invoke-direct {v6, v2}, Lru/rustore/sdk/pay/internal/t9;-><init>(Lru/rustore/sdk/pay/internal/v9;)V

    .line 182
    .line 183
    .line 184
    invoke-static {v3, v6}, Lru/rustore/sdk/reactive/observable/ObservableFilterKt;->filter(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    new-instance v3, Lru/rustore/sdk/pay/internal/u9;

    .line 189
    .line 190
    invoke-direct {v3, v5}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 191
    .line 192
    .line 193
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/observable/ObservableMapKt;->map(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    const/4 v3, 0x0

    .line 198
    invoke-static {v2, v3, v5, v0}, Lru/rustore/sdk/reactive/observable/ObservableTakeFirstKt;->takeFirst$default(Lru/rustore/sdk/reactive/observable/Observable;IILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    const/4 v4, 0x2

    .line 207
    invoke-static {v2, v3, v0, v4, v0}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    new-instance v6, Lru/rustore/sdk/pay/internal/uk;

    .line 212
    .line 213
    invoke-direct {v6, p1}, Lru/rustore/sdk/pay/internal/uk;-><init>(Lru/rustore/sdk/pay/internal/wk;)V

    .line 214
    .line 215
    .line 216
    new-instance v8, Lru/rustore/sdk/pay/internal/vk;

    .line 217
    .line 218
    invoke-direct {v8, p1, v1}, Lru/rustore/sdk/pay/internal/vk;-><init>(Lru/rustore/sdk/pay/internal/wk;Lru/rustore/sdk/pay/internal/ej;)V

    .line 219
    .line 220
    .line 221
    const/4 v9, 0x2

    .line 222
    const/4 v10, 0x0

    .line 223
    const/4 v7, 0x0

    .line 224
    invoke-static/range {v5 .. v10}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/wk;->b:Ljava/util/ArrayList;

    .line 229
    .line 230
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    :goto_2
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p1
.end method
