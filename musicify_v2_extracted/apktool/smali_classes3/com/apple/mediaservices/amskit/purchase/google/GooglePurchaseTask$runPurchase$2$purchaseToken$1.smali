.class final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->runPurchase-nV0Vn4s(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1"
    f = "GooglePurchaseTask.kt"
    l = {
        0x126,
        0x12b
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $activity:Landroid/app/Activity;

.field final synthetic $productDetails:Lcom/android/billingclient/api/e;

.field final synthetic $subscriptionOfferDetails:Lcom/android/billingclient/api/e$d;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/e$d;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/e;",
            "Lcom/android/billingclient/api/e$d;",
            "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;",
            "Landroid/app/Activity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$productDetails:Lcom/android/billingclient/api/e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$subscriptionOfferDetails:Lcom/android/billingclient/api/e$d;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$activity:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$productDetails:Lcom/android/billingclient/api/e;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$subscriptionOfferDetails:Lcom/android/billingclient/api/e$d;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$activity:Landroid/app/Activity;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;-><init>(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/e$d;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x2

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v3, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->L$0:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, LNj/N;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->L$0:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, LNj/G;

    .line 42
    .line 43
    new-instance v1, Lcom/android/billingclient/api/c$a;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    new-instance v5, Lcom/android/billingclient/api/c$c$a;

    .line 49
    .line 50
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    iput v6, v5, Lcom/android/billingclient/api/c$c$a;->c:I

    .line 55
    .line 56
    iput-boolean v3, v5, Lcom/android/billingclient/api/c$c$a;->b:Z

    .line 57
    .line 58
    iput-object v5, v1, Lcom/android/billingclient/api/c$a;->b:Lcom/android/billingclient/api/c$c$a;

    .line 59
    .line 60
    new-instance v5, Lcom/android/billingclient/api/c$b$a;

    .line 61
    .line 62
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$productDetails:Lcom/android/billingclient/api/e;

    .line 66
    .line 67
    iput-object v6, v5, Lcom/android/billingclient/api/c$b$a;->a:Lcom/android/billingclient/api/e;

    .line 68
    .line 69
    invoke-virtual {v6}, Lcom/android/billingclient/api/e;->a()Lcom/android/billingclient/api/e$a;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    if-eqz v7, :cond_3

    .line 74
    .line 75
    invoke-virtual {v6}, Lcom/android/billingclient/api/e;->a()Lcom/android/billingclient/api/e$a;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6}, Lcom/android/billingclient/api/e;->a()Lcom/android/billingclient/api/e$a;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    iget-object v6, v6, Lcom/android/billingclient/api/e$a;->d:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v6, :cond_3

    .line 89
    .line 90
    iput-object v6, v5, Lcom/android/billingclient/api/c$b$a;->b:Ljava/lang/String;

    .line 91
    .line 92
    :cond_3
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$subscriptionOfferDetails:Lcom/android/billingclient/api/e$d;

    .line 93
    .line 94
    iget-object v6, v6, Lcom/android/billingclient/api/e$d;->c:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-nez v7, :cond_9

    .line 101
    .line 102
    iput-object v6, v5, Lcom/android/billingclient/api/c$b$a;->b:Ljava/lang/String;

    .line 103
    .line 104
    iget-object v6, v5, Lcom/android/billingclient/api/c$b$a;->a:Lcom/android/billingclient/api/e;

    .line 105
    .line 106
    if-eqz v6, :cond_8

    .line 107
    .line 108
    new-instance v6, Lcom/android/billingclient/api/c$b;

    .line 109
    .line 110
    invoke-direct {v6, v5}, Lcom/android/billingclient/api/c$b;-><init>(Lcom/android/billingclient/api/c$b$a;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v6}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    new-instance v6, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {v6, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 120
    .line 121
    .line 122
    iput-object v6, v1, Lcom/android/billingclient/api/c$a;->a:Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/android/billingclient/api/c$a;->a()Lcom/android/billingclient/api/c;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 129
    .line 130
    invoke-static {v5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getPurchaseResults$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)LPj/h;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-interface {v5}, LPj/v;->B()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    sget-object v5, LNj/I;->UNDISPATCHED:LNj/I;

    .line 138
    .line 139
    new-instance v6, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1;

    .line 140
    .line 141
    iget-object v7, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 142
    .line 143
    invoke-direct {v6, v7, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$resultDeferred$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 144
    .line 145
    .line 146
    invoke-static {p1, v2, v5, v6, v3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    sget-object v5, LUj/q;->a:LOj/e;

    .line 151
    .line 152
    new-instance v6, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;

    .line 153
    .line 154
    iget-object v7, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 155
    .line 156
    iget-object v8, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->$activity:Landroid/app/Activity;

    .line 157
    .line 158
    invoke-direct {v6, v7, v8, v1, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/android/billingclient/api/c;Lkotlin/coroutines/Continuation;)V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->L$0:Ljava/lang/Object;

    .line 162
    .line 163
    iput v3, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->label:I

    .line 164
    .line 165
    invoke-static {v5, v6, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    if-ne v1, v0, :cond_4

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_4
    move-object v9, v1

    .line 173
    move-object v1, p1

    .line 174
    move-object p1, v9

    .line 175
    :goto_0
    const-string v3, "withContext(...)"

    .line 176
    .line 177
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    check-cast p1, Lcom/android/billingclient/api/d;

    .line 181
    .line 182
    const-string v3, "launchBillingFlow"

    .line 183
    .line 184
    invoke-static {p1, v3}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->access$requireSuccessfulBillingResult(Lcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iput-object v2, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->L$0:Ljava/lang/Object;

    .line 188
    .line 189
    iput v4, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->label:I

    .line 190
    .line 191
    invoke-interface {v1, p0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    if-ne p1, v0, :cond_5

    .line 196
    .line 197
    :goto_1
    return-object v0

    .line 198
    :cond_5
    :goto_2
    check-cast p1, Lkotlin/Pair;

    .line 199
    .line 200
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    check-cast p0, Lcom/android/billingclient/api/d;

    .line 205
    .line 206
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    check-cast p1, Ljava/util/List;

    .line 211
    .line 212
    const-string v0, "purchase"

    .line 213
    .line 214
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->access$requireSuccessfulBillingResult(Lcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    if-eqz p1, :cond_7

    .line 218
    .line 219
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    check-cast p0, Ls6/k;

    .line 224
    .line 225
    if-eqz p0, :cond_6

    .line 226
    .line 227
    invoke-virtual {p0}, Ls6/k;->a()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    const-string p1, "getPurchaseToken(...)"

    .line 232
    .line 233
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;->box-impl(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    return-object p0

    .line 245
    :cond_6
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 246
    .line 247
    const/4 v2, 0x0

    .line 248
    const/4 v3, 0x0

    .line 249
    const-string v1, "Purchases list is empty"

    .line 250
    .line 251
    const/4 v4, 0x6

    .line 252
    const/4 v5, 0x0

    .line 253
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 254
    .line 255
    .line 256
    throw v0

    .line 257
    :cond_7
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 258
    .line 259
    const/4 v3, 0x0

    .line 260
    const/4 v4, 0x0

    .line 261
    const-string v2, "null purchase list"

    .line 262
    .line 263
    const/4 v5, 0x6

    .line 264
    const/4 v6, 0x0

    .line 265
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 266
    .line 267
    .line 268
    throw v1

    .line 269
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 270
    .line 271
    const-string p1, "ProductDetails is required for constructing ProductDetailsParams."

    .line 272
    .line 273
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw p0

    .line 277
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 278
    .line 279
    const-string p1, "offerToken can not be empty"

    .line 280
    .line 281
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    throw p0
.end method
