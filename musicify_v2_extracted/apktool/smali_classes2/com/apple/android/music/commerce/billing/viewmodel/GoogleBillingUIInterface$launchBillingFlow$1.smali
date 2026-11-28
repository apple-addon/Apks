.class final Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V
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
    c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$launchBillingFlow$1"
    f = "GoogleBillingUIInterface.kt"
    l = {
        0xae,
        0xb5,
        0xbb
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
.field final synthetic $activity:Landroid/app/Activity;

.field final synthetic $newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            "Landroid/app/Activity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$activity:Landroid/app/Activity;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$activity:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    sget-object v10, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->label:I

    .line 6
    .line 7
    const/4 v11, 0x0

    .line 8
    const/4 v12, 0x0

    .line 9
    const-string v1, "commerceApi"

    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    const/4 v3, 0x2

    .line 13
    const/4 v4, 0x1

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    if-eq v0, v4, :cond_2

    .line 17
    .line 18
    if-eq v0, v3, :cond_1

    .line 19
    .line 20
    if-ne v0, v2, :cond_0

    .line 21
    .line 22
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$1:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$0:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    move-object v3, v0

    .line 34
    move-object/from16 v0, p1

    .line 35
    .line 36
    goto/16 :goto_6

    .line 37
    .line 38
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$1:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Ljava/lang/String;

    .line 49
    .line 50
    iget-object v3, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$0:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v3, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 53
    .line 54
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    move-object v4, v3

    .line 58
    move-object/from16 v3, p1

    .line 59
    .line 60
    goto/16 :goto_3

    .line 61
    .line 62
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object/from16 v0, p1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v5, Lkotlin/Pair;

    .line 78
    .line 79
    new-instance v6, Ljava/lang/Integer;

    .line 80
    .line 81
    const/16 v8, 0x67

    .line 82
    .line 83
    invoke-direct {v6, v8}, Ljava/lang/Integer;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-direct {v5, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getCommerceApi$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_1b

    .line 99
    .line 100
    iput v4, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->label:I

    .line 101
    .line 102
    invoke-interface {v0, v7}, Lcom/apple/android/music/commerce/billing/network/CommerceApi;->getOffers(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-ne v0, v10, :cond_4

    .line 107
    .line 108
    goto/16 :goto_5

    .line 109
    .line 110
    :cond_4
    :goto_0
    check-cast v0, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 111
    .line 112
    if-eqz v0, :cond_15

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    if-nez v4, :cond_15

    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    if-nez v4, :cond_15

    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    if-eqz v4, :cond_5

    .line 131
    .line 132
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    if-eqz v4, :cond_5

    .line 137
    .line 138
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    goto :goto_1

    .line 143
    :cond_5
    move-object v4, v12

    .line 144
    :goto_1
    iget-object v5, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 145
    .line 146
    invoke-interface {v5}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-lez v5, :cond_9

    .line 151
    .line 152
    if-eqz v4, :cond_9

    .line 153
    .line 154
    iget-object v5, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 155
    .line 156
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    if-eqz v6, :cond_6

    .line 161
    .line 162
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    if-eqz v6, :cond_6

    .line 167
    .line 168
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    goto :goto_2

    .line 173
    :cond_6
    move-object v6, v12

    .line 174
    :goto_2
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    iput-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$0:Ljava/lang/Object;

    .line 178
    .line 179
    iput-object v4, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$1:Ljava/lang/Object;

    .line 180
    .line 181
    iput v3, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->label:I

    .line 182
    .line 183
    invoke-static {v5, v6, v7}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getCurrentPurchaseToken(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    if-ne v3, v10, :cond_7

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_7
    move-object/from16 v19, v4

    .line 191
    .line 192
    move-object v4, v0

    .line 193
    move-object/from16 v0, v19

    .line 194
    .line 195
    :goto_3
    check-cast v3, Ljava/lang/String;

    .line 196
    .line 197
    iget-object v5, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 198
    .line 199
    invoke-static {v5}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    if-eqz v4, :cond_8

    .line 203
    .line 204
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    if-eqz v4, :cond_8

    .line 209
    .line 210
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    if-eqz v4, :cond_8

    .line 215
    .line 216
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    :cond_8
    iget-object v4, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 220
    .line 221
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getExternalOfferId()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-object v13, v0

    .line 225
    goto :goto_4

    .line 226
    :cond_9
    move-object v13, v4

    .line 227
    move-object v3, v12

    .line 228
    :goto_4
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 229
    .line 230
    invoke-static {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getCommerceApi$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    if-eqz v0, :cond_14

    .line 235
    .line 236
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 237
    .line 238
    invoke-interface {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    iget-object v4, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 243
    .line 244
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    iget-object v5, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 249
    .line 250
    invoke-interface {v5}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getExternalOfferId()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    iput-object v13, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$0:Ljava/lang/Object;

    .line 255
    .line 256
    iput-object v3, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->L$1:Ljava/lang/Object;

    .line 257
    .line 258
    iput v2, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->label:I

    .line 259
    .line 260
    const/16 v8, 0x30

    .line 261
    .line 262
    const/4 v9, 0x0

    .line 263
    move v2, v4

    .line 264
    move-object v4, v5

    .line 265
    const/4 v5, 0x0

    .line 266
    const/4 v6, 0x0

    .line 267
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/commerce/billing/network/CommerceApi$DefaultImpls;->verifyEligibility$default(Lcom/apple/android/music/commerce/billing/network/CommerceApi;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    if-ne v0, v10, :cond_a

    .line 272
    .line 273
    :goto_5
    return-object v10

    .line 274
    :cond_a
    move-object v1, v13

    .line 275
    :goto_6
    check-cast v0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 276
    .line 277
    iget-object v2, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 278
    .line 279
    invoke-static {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    if-eqz v0, :cond_f

    .line 286
    .line 287
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    if-nez v2, :cond_f

    .line 292
    .line 293
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    if-nez v2, :cond_f

    .line 298
    .line 299
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 300
    .line 301
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    const/4 v2, 0x6

    .line 306
    if-ne v0, v2, :cond_b

    .line 307
    .line 308
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 309
    .line 310
    invoke-static {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 314
    .line 315
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    if-eqz v1, :cond_b

    .line 319
    .line 320
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 321
    .line 322
    new-instance v2, Lkotlin/Pair;

    .line 323
    .line 324
    iget-object v4, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 325
    .line 326
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    invoke-direct {v2, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    invoke-static {v0, v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$setDowngradeDetailsOldVsNew$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lkotlin/Pair;)V

    .line 334
    .line 335
    .line 336
    :cond_b
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 337
    .line 338
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    if-lez v0, :cond_d

    .line 343
    .line 344
    if-nez v3, :cond_d

    .line 345
    .line 346
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 347
    .line 348
    invoke-static {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 352
    .line 353
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 354
    .line 355
    .line 356
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 357
    .line 358
    invoke-static {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 363
    .line 364
    invoke-interface {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    const-string v1, "launchBillingFlow: unable to get currentPurchaseToken for prorationMode: "

    .line 369
    .line 370
    const-string v2, ". Dropping purchase"

    .line 371
    .line 372
    invoke-static {v0, v1, v2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    sget-object v1, LR6/b;->b:LW6/a;

    .line 377
    .line 378
    if-nez v1, :cond_c

    .line 379
    .line 380
    goto :goto_7

    .line 381
    :cond_c
    const/4 v6, 0x0

    .line 382
    const/4 v2, 0x5

    .line 383
    const/4 v5, 0x0

    .line 384
    invoke-virtual/range {v1 .. v6}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 385
    .line 386
    .line 387
    move-result v11

    .line 388
    :goto_7
    invoke-static {v11}, LNj/K;->c(I)V

    .line 389
    .line 390
    .line 391
    goto/16 :goto_c

    .line 392
    .line 393
    :cond_d
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 394
    .line 395
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 396
    .line 397
    invoke-interface {v1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getProrationMode()I

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    iget-object v4, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 402
    .line 403
    invoke-interface {v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getExternalOfferId()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getBillingParams(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Lcom/apple/android/music/commerce/model/FuseSkuDetails;ILjava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/c;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 412
    .line 413
    invoke-static {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 420
    .line 421
    invoke-static {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getGoogleBillingClient$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Lcom/android/billingclient/api/a;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    if-eqz v1, :cond_e

    .line 426
    .line 427
    iget-object v2, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->$activity:Landroid/app/Activity;

    .line 428
    .line 429
    invoke-virtual {v1, v2, v0}, Lcom/android/billingclient/api/a;->c(Landroid/app/Activity;Lcom/android/billingclient/api/c;)Lcom/android/billingclient/api/d;

    .line 430
    .line 431
    .line 432
    goto/16 :goto_c

    .line 433
    .line 434
    :cond_e
    const-string v0, "googleBillingClient"

    .line 435
    .line 436
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw v12

    .line 440
    :cond_f
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 441
    .line 442
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getErrorAsBundle(Lcom/apple/android/music/commerce/model/CommerceBaseResponse;)Landroid/os/Bundle;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    iget-object v2, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 447
    .line 448
    invoke-static {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    iget-object v2, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 455
    .line 456
    invoke-static {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v15

    .line 460
    new-instance v2, Ljava/lang/StringBuilder;

    .line 461
    .line 462
    const-string v3, "launchBillingFlow:eligibilityResponse error. posting dialog with error "

    .line 463
    .line 464
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 468
    .line 469
    .line 470
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v16

    .line 474
    sget-object v13, LR6/b;->b:LW6/a;

    .line 475
    .line 476
    if-nez v13, :cond_10

    .line 477
    .line 478
    goto :goto_8

    .line 479
    :cond_10
    const/16 v18, 0x0

    .line 480
    .line 481
    const/4 v14, 0x5

    .line 482
    const/16 v17, 0x0

    .line 483
    .line 484
    invoke-virtual/range {v13 .. v18}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 485
    .line 486
    .line 487
    :goto_8
    const/16 v2, 0x69

    .line 488
    .line 489
    if-eqz v1, :cond_11

    .line 490
    .line 491
    iget-object v0, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 492
    .line 493
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    new-instance v3, Lkotlin/Pair;

    .line 498
    .line 499
    new-instance v4, Ljava/lang/Integer;

    .line 500
    .line 501
    invoke-direct {v4, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 502
    .line 503
    .line 504
    invoke-direct {v3, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v0, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    goto :goto_9

    .line 511
    :cond_11
    if-eqz v0, :cond_12

    .line 512
    .line 513
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 514
    .line 515
    .line 516
    move-result-object v12

    .line 517
    :cond_12
    if-eqz v12, :cond_13

    .line 518
    .line 519
    new-instance v0, Landroid/os/Bundle;

    .line 520
    .line 521
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 522
    .line 523
    .line 524
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 525
    .line 526
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    const v3, 0x7f1404bb

    .line 531
    .line 532
    .line 533
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v1

    .line 537
    const-string v3, "dialog_message"

    .line 538
    .line 539
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 543
    .line 544
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 545
    .line 546
    .line 547
    move-result-object v1

    .line 548
    new-instance v3, Lkotlin/Pair;

    .line 549
    .line 550
    new-instance v4, Ljava/lang/Integer;

    .line 551
    .line 552
    invoke-direct {v4, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 553
    .line 554
    .line 555
    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v1, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 559
    .line 560
    .line 561
    :cond_13
    :goto_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 562
    .line 563
    goto :goto_c

    .line 564
    :cond_14
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    throw v12

    .line 568
    :cond_15
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 569
    .line 570
    invoke-static {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    if-eqz v0, :cond_16

    .line 574
    .line 575
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 576
    .line 577
    .line 578
    :cond_16
    if-eqz v0, :cond_17

    .line 579
    .line 580
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    :cond_17
    iget-object v1, v7, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 584
    .line 585
    invoke-static {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v4

    .line 589
    if-eqz v0, :cond_18

    .line 590
    .line 591
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 592
    .line 593
    .line 594
    move-result-object v1

    .line 595
    goto :goto_a

    .line 596
    :cond_18
    move-object v1, v12

    .line 597
    :goto_a
    if-eqz v0, :cond_19

    .line 598
    .line 599
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v12

    .line 603
    :cond_19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 604
    .line 605
    const-string v2, "launchBillingFlow: commerceResp null or error "

    .line 606
    .line 607
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    const-string v1, "/"

    .line 614
    .line 615
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 616
    .line 617
    .line 618
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 619
    .line 620
    .line 621
    const-string v1, ".. Dropping purchase"

    .line 622
    .line 623
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v5

    .line 630
    sget-object v2, LR6/b;->b:LW6/a;

    .line 631
    .line 632
    if-nez v2, :cond_1a

    .line 633
    .line 634
    goto :goto_b

    .line 635
    :cond_1a
    const/4 v7, 0x0

    .line 636
    const/4 v3, 0x5

    .line 637
    const/4 v6, 0x0

    .line 638
    invoke-virtual/range {v2 .. v7}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 639
    .line 640
    .line 641
    move-result v11

    .line 642
    :goto_b
    invoke-static {v11}, LNj/K;->c(I)V

    .line 643
    .line 644
    .line 645
    :goto_c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 646
    .line 647
    return-object v0

    .line 648
    :cond_1b
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    throw v12
.end method
