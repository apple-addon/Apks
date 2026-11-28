.class final Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->doPanamaHouseKeeping(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)V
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$doPanamaHouseKeeping$1"
    f = "GoogleBillingViewModel.kt"
    l = {
        0x133,
        0x13b,
        0x146,
        0x14d
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->$googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->$googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x1

    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    if-eq v1, v6, :cond_3

    .line 13
    .line 14
    if-eq v1, v5, :cond_2

    .line 15
    .line 16
    if-eq v1, v4, :cond_1

    .line 17
    .line 18
    if-ne v1, v3, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_b

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    goto/16 :goto_9

    .line 37
    .line 38
    :catch_0
    move-exception p1

    .line 39
    goto/16 :goto_8

    .line 40
    .line 41
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Ljava/lang/String;

    .line 44
    .line 45
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object p1, LQb/a;->a:LQb/a;

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    invoke-static {}, LQb/a;->h()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_d

    .line 66
    .line 67
    :try_start_3
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 68
    .line 69
    iput v6, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->label:I

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    sget-object v1, Lja/a1;->m:LO2/e$a;

    .line 79
    .line 80
    invoke-virtual {p1, v1, p0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-ne p1, v0, :cond_5

    .line 85
    .line 86
    goto/16 :goto_a

    .line 87
    .line 88
    :cond_5
    :goto_0
    check-cast p1, Ljava/lang/String;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 89
    .line 90
    move-object v1, p1

    .line 91
    goto :goto_1

    .line 92
    :catch_1
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 93
    .line 94
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-object v1, v2

    .line 98
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    if-eqz v1, :cond_d

    .line 104
    .line 105
    :try_start_4
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->$googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 106
    .line 107
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getRepository()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->L$0:Ljava/lang/Object;

    .line 112
    .line 113
    iput v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->label:I

    .line 114
    .line 115
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->querySkuDetails(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v0, :cond_6

    .line 120
    .line 121
    goto/16 :goto_a

    .line 122
    .line 123
    :cond_6
    :goto_2
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 124
    .line 125
    if-eqz p1, :cond_7

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getCurrentSkuId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    goto :goto_3

    .line 132
    :cond_7
    move-object p1, v2

    .line 133
    :goto_3
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->h(Ljava/lang/String;)Lcom/apple/android/music/pushnotifications/PendingDialog;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    if-eqz v1, :cond_8

    .line 138
    .line 139
    invoke-virtual {v1}, Lcom/apple/android/music/pushnotifications/PendingDialog;->getPayload()Lcom/apple/android/music/model/notifications/Payload;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    goto :goto_4

    .line 144
    :cond_8
    move-object v1, v2

    .line 145
    :goto_4
    instance-of v5, v1, Lcom/apple/android/music/model/notifications/PUPayload;

    .line 146
    .line 147
    if-eqz v5, :cond_9

    .line 148
    .line 149
    check-cast v1, Lcom/apple/android/music/model/notifications/PUPayload;

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_9
    move-object v1, v2

    .line 153
    :goto_5
    if-eqz v1, :cond_a

    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/PUPayload;->getPriceChangeSkuId()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    goto :goto_6

    .line 160
    :cond_a
    move-object v1, v2

    .line 161
    :goto_6
    iget-object v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 162
    .line 163
    invoke-static {v5}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    if-eqz v1, :cond_b

    .line 167
    .line 168
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    if-ne p1, v6, :cond_b

    .line 173
    .line 174
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 175
    .line 176
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->showPendingPriceChangeDialog()V

    .line 180
    .line 181
    .line 182
    goto :goto_9

    .line 183
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 184
    .line 185
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 189
    .line 190
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->L$0:Ljava/lang/Object;

    .line 191
    .line 192
    iput v4, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->label:I

    .line 193
    .line 194
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    sget-object v1, Lja/a1;->m:LO2/e$a;

    .line 202
    .line 203
    invoke-virtual {p1, v1, v2, p0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 208
    .line 209
    if-ne p1, v1, :cond_c

    .line 210
    .line 211
    goto :goto_7

    .line 212
    :cond_c
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 213
    .line 214
    :goto_7
    if-ne p1, v0, :cond_d

    .line 215
    .line 216
    goto :goto_a

    .line 217
    :goto_8
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 218
    .line 219
    invoke-static {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    const-string v4, "doPanamaHouseKeeping: exception trying to calculate sku for priceChange: "

    .line 224
    .line 225
    invoke-static {v1, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    invoke-static {p1}, LNj/K;->c(I)V

    .line 230
    .line 231
    .line 232
    :cond_d
    :goto_9
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 233
    .line 234
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->$googleBilling:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 235
    .line 236
    iput-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->L$0:Ljava/lang/Object;

    .line 237
    .line 238
    iput v3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$doPanamaHouseKeeping$1;->label:I

    .line 239
    .line 240
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$ackPendingPurchasesIfAny(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    if-ne p0, v0, :cond_e

    .line 245
    .line 246
    :goto_a
    return-object v0

    .line 247
    :cond_e
    :goto_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 248
    .line 249
    return-object p0
.end method
