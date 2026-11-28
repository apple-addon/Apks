.class public final Lcom/apple/android/music/commerce/fragments/T$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/fragments/T$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/fragments/T$a$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

.field public final synthetic b:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/T$a$a;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/T$a$a;->b:LNj/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP9/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/commerce/fragments/T$a$a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/fragments/T$a$a$b;-><init>(Lcom/apple/android/music/commerce/fragments/T$a$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;->a:Lcom/apple/android/music/commerce/fragments/T$a$a;

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_1

    .line 43
    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 56
    .line 57
    sget-object v2, Lcom/apple/android/music/commerce/fragments/T$a$a$a;->a:[I

    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    aget p2, v2, p2

    .line 64
    .line 65
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/T$a$a;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 66
    .line 67
    const/4 v5, 0x2

    .line 68
    const-string v6, "StorePageFragment"

    .line 69
    .line 70
    if-eq p2, v3, :cond_a

    .line 71
    .line 72
    if-eq p2, v5, :cond_3

    .line 73
    .line 74
    new-instance p0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string p2, "listenToAppEvents: unhandled event "

    .line 77
    .line 78
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-static {v6, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-static {p0}, LNj/K;->c(I)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_2

    .line 98
    .line 99
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getWaitForLatestSubStatusToCloseBundle()Landroid/os/Bundle;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-eqz p0, :cond_5

    .line 108
    .line 109
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->k:Landroidx/lifecycle/MutableLiveData;

    .line 110
    .line 111
    if-eqz p0, :cond_4

    .line 112
    .line 113
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getWaitForLatestSubStatusToCloseBundle()Landroid/os/Bundle;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->r1(Landroid/os/Bundle;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/WebViewModel;->setWaitForLatestSubStatusToCloseBundle(Landroid/os/Bundle;)V

    .line 134
    .line 135
    .line 136
    goto/16 :goto_2

    .line 137
    .line 138
    :cond_5
    iget-object p0, p1, LP9/a;->b:Ljava/lang/Object;

    .line 139
    .line 140
    instance-of p1, p0, LP9/i;

    .line 141
    .line 142
    if-eqz p1, :cond_6

    .line 143
    .line 144
    move-object v4, p0

    .line 145
    check-cast v4, LP9/i;

    .line 146
    .line 147
    :cond_6
    if-nez v4, :cond_7

    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :cond_7
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionCheckCallback()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionCheckCallback()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    iget-object p1, v4, LP9/i;->c:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 168
    .line 169
    if-eqz p0, :cond_8

    .line 170
    .line 171
    invoke-static {p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getSubscriptionResponseWrapped(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionCheckCallback()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    const-string v0, "javascript:"

    .line 184
    .line 185
    const-string v1, "( \'"

    .line 186
    .line 187
    const-string v3, "\');"

    .line 188
    .line 189
    invoke-static {v0, p2, v1, p0, v3}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    :cond_8
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isVisible()Z

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    iget-boolean p0, v4, LP9/i;->b:Z

    .line 210
    .line 211
    if-eqz p0, :cond_9

    .line 212
    .line 213
    const/4 p0, 0x0

    .line 214
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->P1(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V

    .line 218
    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    const-string p1, "onEvent: no change in subscription status.. status = "

    .line 224
    .line 225
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    iget-boolean p1, v4, LP9/i;->a:Z

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    invoke-static {v6, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    move-result p0

    .line 241
    invoke-static {p0}, LNj/K;->c(I)V

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_a
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    new-instance p2, Lcom/apple/android/music/commerce/fragments/V;

    .line 250
    .line 251
    invoke-direct {p2, v5, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 252
    .line 253
    .line 254
    const/4 v7, 0x3

    .line 255
    invoke-static {p1, v4, v4, p2, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 256
    .line 257
    .line 258
    const-string p1, "javascript:Android.accountChanged()"

    .line 259
    .line 260
    invoke-virtual {v2, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    if-eqz p1, :cond_c

    .line 276
    .line 277
    sget-object p1, LQb/a;->a:LQb/a;

    .line 278
    .line 279
    iput-object p0, v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;->a:Lcom/apple/android/music/commerce/fragments/T$a$a;

    .line 280
    .line 281
    iput v3, v0, Lcom/apple/android/music/commerce/fragments/T$a$a$b;->d:I

    .line 282
    .line 283
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    invoke-static {p1, v3, v0, v5}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    if-ne p1, v1, :cond_b

    .line 291
    .line 292
    return-object v1

    .line 293
    :cond_b
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/T$a$a;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 294
    .line 295
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->g1(Lcom/apple/android/music/storeapi/model/Error;)V

    .line 296
    .line 297
    .line 298
    goto :goto_2

    .line 299
    :cond_c
    const-string p0, " listenToAppEvents: not logged in"

    .line 300
    .line 301
    invoke-static {v6, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 302
    .line 303
    .line 304
    move-result p0

    .line 305
    invoke-static {p0}, LNj/K;->c(I)V

    .line 306
    .line 307
    .line 308
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 309
    .line 310
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/T$a$a;->c(LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
