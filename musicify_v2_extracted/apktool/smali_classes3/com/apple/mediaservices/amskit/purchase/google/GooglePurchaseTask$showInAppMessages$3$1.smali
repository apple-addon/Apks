.class final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->showInAppMessages(Landroid/app/Activity;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Ls6/i;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1"
    f = "GooglePurchaseTask.kt"
    l = {
        0x246
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Ls6/i;",
        "<anonymous>",
        "(LNj/G;)Ls6/i;"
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

.field final synthetic $params:Ls6/g;

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Ls6/g;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;",
            "Landroid/app/Activity;",
            "Ls6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->$activity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->$params:Ls6/g;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->$activity:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->$params:Ls6/g;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Ls6/g;Lkotlin/coroutines/Continuation;)V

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
            "Ls6/i;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->L$2:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ls6/g;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->L$1:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Landroid/app/Activity;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->L$0:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->$activity:Landroid/app/Activity;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->$params:Ls6/g;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->L$0:Ljava/lang/Object;

    .line 44
    .line 45
    iput-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->L$1:Ljava/lang/Object;

    .line 46
    .line 47
    iput-object v3, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->L$2:Ljava/lang/Object;

    .line 48
    .line 49
    iput v2, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;->label:I

    .line 50
    .line 51
    new-instance v4, LNj/l;

    .line 52
    .line 53
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-direct {v4, v2, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4}, LNj/l;->s()V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    new-instance p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1$1$launchResult$1;

    .line 68
    .line 69
    invoke-direct {p1, v4}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1$1$launchResult$1;-><init>(LNj/j;)V

    .line 70
    .line 71
    .line 72
    check-cast p0, Lcom/android/billingclient/api/b;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->H()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    const/4 v5, 0x5

    .line 79
    const-string v6, "BillingClient"

    .line 80
    .line 81
    if-nez v2, :cond_2

    .line 82
    .line 83
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 84
    .line 85
    invoke-static {v6, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 86
    .line 87
    .line 88
    sget-object p0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_2
    iget-boolean v2, p0, Lcom/android/billingclient/api/b;->q:Z

    .line 93
    .line 94
    if-nez v2, :cond_3

    .line 95
    .line 96
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 97
    .line 98
    invoke-static {v6, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 99
    .line 100
    .line 101
    sget-object p0, Lcom/android/billingclient/api/i;->t:Lcom/android/billingclient/api/d;

    .line 102
    .line 103
    goto/16 :goto_0

    .line 104
    .line 105
    :cond_3
    const v2, 0x1020002

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v2}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    if-nez v7, :cond_4

    .line 117
    .line 118
    sget v8, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 119
    .line 120
    invoke-static {v6, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 121
    .line 122
    .line 123
    :cond_4
    new-instance v5, Landroid/graphics/Rect;

    .line 124
    .line 125
    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v5}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 129
    .line 130
    .line 131
    new-instance v2, Landroid/os/Bundle;

    .line 132
    .line 133
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v6, "KEY_WINDOW_TOKEN"

    .line 137
    .line 138
    invoke-virtual {v2, v6, v7}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 139
    .line 140
    .line 141
    iget v6, v5, Landroid/graphics/Rect;->left:I

    .line 142
    .line 143
    const-string v7, "KEY_DIMEN_LEFT"

    .line 144
    .line 145
    invoke-virtual {v2, v7, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 146
    .line 147
    .line 148
    iget v6, v5, Landroid/graphics/Rect;->top:I

    .line 149
    .line 150
    const-string v7, "KEY_DIMEN_TOP"

    .line 151
    .line 152
    invoke-virtual {v2, v7, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 153
    .line 154
    .line 155
    iget v6, v5, Landroid/graphics/Rect;->right:I

    .line 156
    .line 157
    const-string v7, "KEY_DIMEN_RIGHT"

    .line 158
    .line 159
    invoke-virtual {v2, v7, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 160
    .line 161
    .line 162
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    .line 163
    .line 164
    const-string v6, "KEY_DIMEN_BOTTOM"

    .line 165
    .line 166
    invoke-virtual {v2, v6, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 167
    .line 168
    .line 169
    iget-object v5, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 170
    .line 171
    const-string v6, "playBillingLibraryVersion"

    .line 172
    .line 173
    invoke-virtual {v2, v6, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    iget-object v5, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 177
    .line 178
    if-eqz v5, :cond_5

    .line 179
    .line 180
    const-string v6, "playBillingLibraryWrapperVersion"

    .line 181
    .line 182
    invoke-virtual {v2, v6, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :cond_5
    iget-object v3, v3, Ls6/g;->a:Ljava/util/ArrayList;

    .line 186
    .line 187
    const-string v5, "KEY_CATEGORY_IDS"

    .line 188
    .line 189
    invoke-virtual {v2, v5, v3}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 190
    .line 191
    .line 192
    const/4 v3, 0x0

    .line 193
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-nez v5, :cond_6

    .line 198
    .line 199
    const-string v5, "accountName"

    .line 200
    .line 201
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    :cond_6
    iget-object v10, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 205
    .line 206
    new-instance v3, Ls6/A;

    .line 207
    .line 208
    invoke-direct {v3, p0, v10, p1}, Ls6/A;-><init>(Lcom/android/billingclient/api/b;Landroid/os/Handler;Ls6/h;)V

    .line 209
    .line 210
    .line 211
    new-instance v6, Ls6/x;

    .line 212
    .line 213
    invoke-direct {v6, p0, v2, v1, v3}, Ls6/x;-><init>(Lcom/android/billingclient/api/b;Landroid/os/Bundle;Landroid/app/Activity;Ls6/A;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 217
    .line 218
    .line 219
    move-result-object v11

    .line 220
    const-wide/16 v7, 0x1388

    .line 221
    .line 222
    const/4 v9, 0x0

    .line 223
    invoke-static/range {v6 .. v11}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 224
    .line 225
    .line 226
    sget-object p0, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 227
    .line 228
    :goto_0
    const-string p1, "showInAppMessages(...)"

    .line 229
    .line 230
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const-string p1, "showInAppMessages"

    .line 234
    .line 235
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->access$requireSuccessfulBillingResult(Lcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v4}, LNj/l;->r()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    if-ne p0, v0, :cond_7

    .line 243
    .line 244
    return-object v0

    .line 245
    :cond_7
    return-object p0
.end method
