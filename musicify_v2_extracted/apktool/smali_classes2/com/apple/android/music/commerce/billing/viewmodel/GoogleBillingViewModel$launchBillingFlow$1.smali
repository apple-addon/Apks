.class final Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V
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
    c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$launchBillingFlow$1"
    f = "GoogleBillingViewModel.kt"
    l = {
        0xac,
        0xaf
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

.field final synthetic $params:Landroid/os/Bundle;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Landroid/os/Bundle;Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;",
            "Landroid/os/Bundle;",
            "Landroid/app/Activity;",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$params:Landroid/os/Bundle;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$activity:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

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
    new-instance v0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$params:Landroid/os/Bundle;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$activity:Landroid/app/Activity;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Landroid/os/Bundle;Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->label:I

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
    goto/16 :goto_4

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
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->L$0:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$params:Landroid/os/Bundle;

    .line 44
    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    const-string v1, "pageParams"

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    move-object p1, v4

    .line 55
    :goto_0
    instance-of v1, p1, Ljava/util/HashMap;

    .line 56
    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    check-cast p1, Ljava/util/HashMap;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    move-object p1, v4

    .line 63
    :goto_1
    if-eqz p1, :cond_5

    .line 64
    .line 65
    const-string v1, "type"

    .line 66
    .line 67
    const-string v5, "0"

    .line 68
    .line 69
    invoke-virtual {p1, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ljava/lang/String;

    .line 74
    .line 75
    :cond_5
    const-string v1, "x-android-apple-music-source"

    .line 76
    .line 77
    const-string v5, "GooglePlay"

    .line 78
    .line 79
    invoke-static {v1, v5}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iget-object v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 84
    .line 85
    iput-object v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->L$0:Ljava/lang/Object;

    .line 86
    .line 87
    iput v3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->label:I

    .line 88
    .line 89
    invoke-interface {v5, v1, p1, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->updateUnidaysStatus(Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v0, :cond_6

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_6
    move-object v1, v5

    .line 97
    :goto_2
    check-cast p1, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 98
    .line 99
    invoke-static {v1, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$setUnidaysResponse$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 103
    .line 104
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 108
    .line 109
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 114
    .line 115
    invoke-static {v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    if-eqz v1, :cond_7

    .line 120
    .line 121
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;->getStatus()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    new-instance v3, Ljava/lang/Integer;

    .line 126
    .line 127
    invoke-direct {v3, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 128
    .line 129
    .line 130
    :cond_7
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 134
    .line 135
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-eqz p1, :cond_8

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;->getStatus()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-nez p1, :cond_8

    .line 146
    .line 147
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 148
    .line 149
    sget-object p1, LUj/q;->a:LOj/e;

    .line 150
    .line 151
    new-instance v1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1$1;

    .line 152
    .line 153
    iget-object v3, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 154
    .line 155
    iget-object v5, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$activity:Landroid/app/Activity;

    .line 156
    .line 157
    iget-object v6, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->$newSku:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 158
    .line 159
    invoke-direct {v1, v3, v5, v6, v4}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lkotlin/coroutines/Continuation;)V

    .line 160
    .line 161
    .line 162
    iput-object v4, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->L$0:Ljava/lang/Object;

    .line 163
    .line 164
    iput v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->label:I

    .line 165
    .line 166
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    if-ne p0, v0, :cond_a

    .line 171
    .line 172
    :goto_3
    return-object v0

    .line 173
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getPageAction()Landroidx/lifecycle/MutableLiveData;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    new-instance v0, Lkotlin/Pair;

    .line 180
    .line 181
    new-instance v1, Ljava/lang/Integer;

    .line 182
    .line 183
    const/16 v2, 0x69

    .line 184
    .line 185
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 189
    .line 190
    invoke-static {v2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getGoogleBilling$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$launchBillingFlow$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 195
    .line 196
    invoke-static {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getErrorAsBundle(Lcom/apple/android/music/commerce/model/CommerceBaseResponse;)Landroid/os/Bundle;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    if-nez p0, :cond_9

    .line 205
    .line 206
    new-instance p0, Landroid/os/Bundle;

    .line 207
    .line 208
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 209
    .line 210
    .line 211
    :cond_9
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_a
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object p0
.end method
