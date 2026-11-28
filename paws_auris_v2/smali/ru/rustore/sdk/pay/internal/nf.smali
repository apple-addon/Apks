.class public final Lru/rustore/sdk/pay/internal/nf;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/pay/internal/nf$a;
    }
.end annotation


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/v7;

.field public final b:Lru/rustore/sdk/pay/internal/dj;

.field public final c:Lru/rustore/sdk/pay/internal/b;

.field public final d:Lru/rustore/sdk/pay/internal/k3;

.field public final e:Lru/rustore/sdk/pay/internal/q8;

.field public final f:Lru/rustore/sdk/pay/internal/j4;

.field public final g:Lru/rustore/sdk/pay/internal/d4;

.field public final h:Lru/rustore/sdk/pay/internal/yp;

.field public final i:Lru/rustore/sdk/pay/internal/w9;

.field public final j:Lru/rustore/sdk/pay/internal/f4;

.field public final k:Lru/rustore/sdk/pay/internal/o0;

.field public final l:Lru/rustore/sdk/pay/internal/po;

.field public final m:Lru/rustore/sdk/pay/internal/aa;

.field public final n:Lru/rustore/sdk/pay/internal/qf;

.field public final o:Lru/rustore/sdk/pay/internal/mi;

.field public final p:Lru/rustore/sdk/pay/internal/r9;

.field public final q:Lru/rustore/sdk/pay/internal/x1;

.field public final r:Lru/rustore/sdk/pay/internal/ut;

.field public s:Lru/rustore/sdk/reactive/core/Disposable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/v7;Lru/rustore/sdk/pay/internal/dj;Lru/rustore/sdk/pay/internal/b;Lru/rustore/sdk/pay/internal/k3;Lru/rustore/sdk/pay/internal/q8;Lru/rustore/sdk/pay/internal/j4;Lru/rustore/sdk/pay/internal/d4;Lru/rustore/sdk/pay/internal/yp;Lru/rustore/sdk/pay/internal/w9;Lru/rustore/sdk/pay/internal/f4;Lru/rustore/sdk/pay/internal/o0;Lru/rustore/sdk/pay/internal/po;Lru/rustore/sdk/pay/internal/aa;Lru/rustore/sdk/pay/internal/qf;Lru/rustore/sdk/pay/internal/mi;Lru/rustore/sdk/pay/internal/r9;Lru/rustore/sdk/pay/internal/x1;Lru/rustore/sdk/pay/internal/ut;)V
    .locals 16

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    const-string v0, "getPurchaseUseCase"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "purchaseRepository"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "acknowledgeStateRepository"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "billingSubscriptionRepository"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isPurchasesAvailableUseCase"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "confirmTwoStepProductPurchaseUseCase"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cancelTwoStepProductPurchaseUseCase"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "setActivePurchaseUseCase"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "observePurchaseResultUseCase"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "clearCachedPaymentDataUseCase"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appUserEmailRepository"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkThemeRepository"

    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "payActivityNavigator"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analytics"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "purchaseEventRepository"

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "backUrlRepository"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "validateDeeplinkSchemeUseCase"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    .line 2
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/nf;->a:Lru/rustore/sdk/pay/internal/v7;

    .line 3
    iput-object v2, v0, Lru/rustore/sdk/pay/internal/nf;->b:Lru/rustore/sdk/pay/internal/dj;

    .line 4
    iput-object v3, v0, Lru/rustore/sdk/pay/internal/nf;->c:Lru/rustore/sdk/pay/internal/b;

    .line 5
    iput-object v4, v0, Lru/rustore/sdk/pay/internal/nf;->d:Lru/rustore/sdk/pay/internal/k3;

    .line 6
    iput-object v5, v0, Lru/rustore/sdk/pay/internal/nf;->e:Lru/rustore/sdk/pay/internal/q8;

    .line 7
    iput-object v6, v0, Lru/rustore/sdk/pay/internal/nf;->f:Lru/rustore/sdk/pay/internal/j4;

    .line 8
    iput-object v7, v0, Lru/rustore/sdk/pay/internal/nf;->g:Lru/rustore/sdk/pay/internal/d4;

    .line 9
    iput-object v8, v0, Lru/rustore/sdk/pay/internal/nf;->h:Lru/rustore/sdk/pay/internal/yp;

    .line 10
    iput-object v9, v0, Lru/rustore/sdk/pay/internal/nf;->i:Lru/rustore/sdk/pay/internal/w9;

    .line 11
    iput-object v10, v0, Lru/rustore/sdk/pay/internal/nf;->j:Lru/rustore/sdk/pay/internal/f4;

    .line 12
    iput-object v11, v0, Lru/rustore/sdk/pay/internal/nf;->k:Lru/rustore/sdk/pay/internal/o0;

    .line 13
    iput-object v12, v0, Lru/rustore/sdk/pay/internal/nf;->l:Lru/rustore/sdk/pay/internal/po;

    .line 14
    iput-object v13, v0, Lru/rustore/sdk/pay/internal/nf;->m:Lru/rustore/sdk/pay/internal/aa;

    .line 15
    iput-object v14, v0, Lru/rustore/sdk/pay/internal/nf;->n:Lru/rustore/sdk/pay/internal/qf;

    move-object/from16 v1, p15

    .line 16
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/nf;->o:Lru/rustore/sdk/pay/internal/mi;

    move-object/from16 v1, p16

    .line 17
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/nf;->p:Lru/rustore/sdk/pay/internal/r9;

    move-object/from16 v1, p17

    .line 18
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/nf;->q:Lru/rustore/sdk/pay/internal/x1;

    .line 19
    iput-object v15, v0, Lru/rustore/sdk/pay/internal/nf;->r:Lru/rustore/sdk/pay/internal/ut;

    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 11

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/nf;->j:Lru/rustore/sdk/pay/internal/f4;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/f4;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/nf;->s:Lru/rustore/sdk/reactive/core/Disposable;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz p4, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/nf;->o:Lru/rustore/sdk/pay/internal/mi;

    .line 18
    .line 19
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 20
    .line 21
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 22
    .line 23
    invoke-static {v2, v1, v0, v1}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 28
    .line 29
    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->х:Lru/rustore/sdk/reactive/core/TrampolineDispatcher;

    .line 38
    .line 39
    const/4 v4, 0x2

    .line 40
    invoke-static {v2, v3, v1, v4, v1}, Lru/rustore/sdk/reactive/observable/ObservableObserveOnKt;->observeOn$default(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    new-instance v8, Lru/rustore/sdk/pay/internal/pf;

    .line 45
    .line 46
    invoke-direct {v8, p4}, Lru/rustore/sdk/pay/internal/pf;-><init>(Lru/rustore/sdk/pay/callback/PurchaseEventListener;)V

    .line 47
    .line 48
    .line 49
    const/4 v9, 0x3

    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    invoke-static/range {v5 .. v10}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/nf;->s:Lru/rustore/sdk/reactive/core/Disposable;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iput-object v1, p0, Lru/rustore/sdk/pay/internal/nf;->s:Lru/rustore/sdk/reactive/core/Disposable;

    .line 61
    .line 62
    :goto_0
    iget-object p4, p0, Lru/rustore/sdk/pay/internal/nf;->h:Lru/rustore/sdk/pay/internal/yp;

    .line 63
    .line 64
    new-instance v2, Lru/rustore/sdk/pay/internal/j$b;

    .line 65
    .line 66
    invoke-direct {v2, p1, p2}, Lru/rustore/sdk/pay/internal/j$b;-><init>(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget-object p2, p4, Lru/rustore/sdk/pay/internal/yp;->a:Lru/rustore/sdk/pay/internal/l;

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    iput-object v2, p2, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 83
    .line 84
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchaseParams;->getAppUserEmail()Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_2

    .line 89
    .line 90
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/nf;->k:Lru/rustore/sdk/pay/internal/o0;

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    iput-object p1, p2, Lru/rustore/sdk/pay/internal/o0;->a:Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 96
    .line 97
    :cond_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nf;->l:Lru/rustore/sdk/pay/internal/po;

    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    const-string p2, "theme"

    .line 103
    .line 104
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/po;->a:Lru/rustore/sdk/pay/internal/oo;

    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/oo;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 113
    .line 114
    invoke-virtual {p1, p3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nf;->m:Lru/rustore/sdk/pay/internal/aa;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/aa;->a:Landroid/content/Context;

    .line 123
    .line 124
    sget p2, Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity;->a:I

    .line 125
    .line 126
    const-string p2, "context"

    .line 127
    .line 128
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    new-instance p2, Landroid/content/Intent;

    .line 132
    .line 133
    const-class p4, Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity;

    .line 134
    .line 135
    invoke-direct {p2, p1, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 136
    .line 137
    .line 138
    const/high16 p4, 0x10000000

    .line 139
    .line 140
    invoke-virtual {p2, p4}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 141
    .line 142
    .line 143
    const-string p4, "SDK_THEME_TAG"

    .line 144
    .line 145
    invoke-virtual {p2, p4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nf;->i:Lru/rustore/sdk/pay/internal/w9;

    .line 152
    .line 153
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/w9;->a:Lru/rustore/sdk/pay/internal/ij;

    .line 154
    .line 155
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ij;->a:Lru/rustore/sdk/pay/internal/gj;

    .line 156
    .line 157
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/gj;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 158
    .line 159
    invoke-static {p1, v1, v0, v1}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 164
    .line 165
    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    const/4 p2, 0x0

    .line 174
    invoke-static {p1, p2, v0, v1}, Lru/rustore/sdk/reactive/observable/ObservableTakeFirstKt;->takeFirst$default(Lru/rustore/sdk/reactive/observable/Observable;IILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    new-instance p2, Lru/rustore/sdk/pay/internal/nf$b;

    .line 179
    .line 180
    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/nf$b;-><init>(Lru/rustore/sdk/pay/internal/nf;)V

    .line 181
    .line 182
    .line 183
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/observable/ObservableMapKt;->map(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/observable/Observable;)Lru/rustore/sdk/core/tasks/Task;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    return-object p1
.end method
