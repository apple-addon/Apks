.class final Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->processPurchases(Ljava/util/List;)V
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
    c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface$processPurchases$1"
    f = "GoogleBillingUIInterface.kt"
    l = {
        0x1bb,
        0x1cf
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
.field final synthetic $purchases:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ls6/k;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;",
            "Ljava/util/List<",
            "Ls6/k;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->$purchases:Ljava/util/List;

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
    new-instance p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->$purchases:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-eq v1, v3, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto/16 :goto_6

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getRepository$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_10

    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;

    .line 43
    .line 44
    new-instance v5, Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;

    .line 45
    .line 46
    invoke-direct {v5}, Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-direct {v1, v5}, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;-><init>(Lcom/apple/android/music/commerce/model/mappers/DataMapper;)V

    .line 50
    .line 51
    .line 52
    iget-object v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->$purchases:Ljava/util/List;

    .line 53
    .line 54
    invoke-virtual {v1, v5}, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;->map(Ljava/util/List;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput v3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->label:I

    .line 59
    .line 60
    invoke-virtual {p1, v1, p0}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->updatePurchaseToken(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_3

    .line 65
    .line 66
    goto/16 :goto_5

    .line 67
    .line 68
    :cond_3
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 69
    .line 70
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 71
    .line 72
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 73
    .line 74
    .line 75
    check-cast p1, Ljava/lang/Iterable;

    .line 76
    .line 77
    iget-object v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 78
    .line 79
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_d

    .line 88
    .line 89
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Lcom/apple/android/music/commerce/model/UpdateTokenResponse;

    .line 94
    .line 95
    if-eqz v6, :cond_5

    .line 96
    .line 97
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    goto :goto_2

    .line 102
    :cond_5
    move-object v7, v4

    .line 103
    :goto_2
    if-nez v7, :cond_8

    .line 104
    .line 105
    if-eqz v6, :cond_6

    .line 106
    .line 107
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    goto :goto_3

    .line 112
    :cond_6
    move-object v7, v4

    .line 113
    :goto_3
    if-eqz v7, :cond_7

    .line 114
    .line 115
    array-length v7, v7

    .line 116
    if-nez v7, :cond_8

    .line 117
    .line 118
    :cond_7
    iput-boolean v3, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_8
    invoke-static {v5}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    if-eqz v6, :cond_9

    .line 125
    .line 126
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    :cond_9
    if-eqz v6, :cond_a

    .line 130
    .line 131
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 132
    .line 133
    .line 134
    :cond_a
    if-eqz v6, :cond_b

    .line 135
    .line 136
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getResponseCode()Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    :cond_b
    if-eqz v6, :cond_c

    .line 140
    .line 141
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getResponseCode()Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    goto :goto_4

    .line 146
    :cond_c
    move-object v7, v4

    .line 147
    :goto_4
    if-eqz v7, :cond_4

    .line 148
    .line 149
    new-instance v7, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;

    .line 150
    .line 151
    sget-object v8, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;->SUBSCRIPTION_PURCHASE:Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;

    .line 152
    .line 153
    invoke-virtual {v6}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getResponseCode()Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    const-string v9, "null cannot be cast to non-null type kotlin.Int"

    .line 158
    .line 159
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result v6

    .line 166
    invoke-direct {v7, v8, v6}, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;-><init>(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;I)V

    .line 167
    .line 168
    .line 169
    invoke-static {v7}, Lcom/apple/android/music/metrics/b;->s(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;)V

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_d
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 174
    .line 175
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    iget-boolean p1, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 179
    .line 180
    if-eqz p1, :cond_e

    .line 181
    .line 182
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 183
    .line 184
    iput v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->label:I

    .line 185
    .line 186
    const-wide/16 v1, 0x4e20

    .line 187
    .line 188
    invoke-static {p1, v1, v2, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->access$checkSubscription(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    if-ne p0, v0, :cond_f

    .line 193
    .line 194
    :goto_5
    return-object v0

    .line 195
    :cond_e
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface$processPurchases$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getPageAction()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    new-instance p1, Lkotlin/Pair;

    .line 202
    .line 203
    new-instance v0, Ljava/lang/Integer;

    .line 204
    .line 205
    invoke-direct {v0, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 206
    .line 207
    .line 208
    invoke-direct {p1, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    :cond_f
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object p0

    .line 217
    :cond_10
    const-string p0, "repository"

    .line 218
    .line 219
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw v4
.end method
