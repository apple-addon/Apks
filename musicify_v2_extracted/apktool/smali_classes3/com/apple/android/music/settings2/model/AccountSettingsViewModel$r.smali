.class public final Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->resolveSubscriptionOfferState(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveSubscriptionOfferState$2"
    f = "AccountSettingsViewModel.kt"
    l = {
        0x30c,
        0x30f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

.field public final synthetic c:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;",
            "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->b:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->c:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->b:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->c:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->b:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_9

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_7

    .line 33
    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    iget-object v6, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->c:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;

    .line 53
    .line 54
    iget-object v7, v6, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;->b:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    const/4 v8, 0x0

    .line 61
    if-lez v7, :cond_3

    .line 62
    .line 63
    move v7, v5

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    move v7, v8

    .line 66
    :goto_0
    iget-object v9, v6, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;->c:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    if-lez v10, :cond_4

    .line 73
    .line 74
    const-string v10, "google-play"

    .line 75
    .line 76
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    if-nez v9, :cond_4

    .line 81
    .line 82
    move v9, v5

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    move v9, v8

    .line 85
    :goto_1
    if-nez v7, :cond_6

    .line 86
    .line 87
    if-eqz v9, :cond_5

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    move v7, v8

    .line 91
    goto :goto_3

    .line 92
    :cond_6
    :goto_2
    move v7, v5

    .line 93
    :goto_3
    sget-object v9, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 94
    .line 95
    iget-object v6, v6, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;->a:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 96
    .line 97
    if-eq v6, v9, :cond_7

    .line 98
    .line 99
    sget-object v10, Lcom/apple/android/music/model/subscription/MusicStatus;->UNLINKED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 100
    .line 101
    if-eq v6, v10, :cond_7

    .line 102
    .line 103
    move v10, v5

    .line 104
    goto :goto_4

    .line 105
    :cond_7
    move v10, v8

    .line 106
    :goto_4
    if-ne v6, v9, :cond_8

    .line 107
    .line 108
    sget-object v9, LQb/a;->a:LQb/a;

    .line 109
    .line 110
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    invoke-static {}, LQb/a;->i()Z

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    if-nez v9, :cond_8

    .line 118
    .line 119
    move v9, v5

    .line 120
    goto :goto_5

    .line 121
    :cond_8
    move v9, v8

    .line 122
    :goto_5
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    if-eqz v10, :cond_9

    .line 129
    .line 130
    if-nez v7, :cond_9

    .line 131
    .line 132
    move v8, v5

    .line 133
    :cond_9
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$get_subscriptionOfferState$p(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)LQj/j0;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    new-instance v10, LSa/f0;

    .line 138
    .line 139
    if-eqz v8, :cond_a

    .line 140
    .line 141
    invoke-static {v2, p1, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$fallbackPurchaseTitle(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Landroid/content/Context;Z)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    goto :goto_6

    .line 146
    :cond_a
    move-object v11, v3

    .line 147
    :goto_6
    const/4 v12, 0x4

    .line 148
    invoke-direct {v10, v12, v11, v7}, LSa/f0;-><init>(ILjava/lang/String;Z)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v6, v10}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    if-eqz v8, :cond_d

    .line 155
    .line 156
    iput v5, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->a:I

    .line 157
    .line 158
    invoke-static {v2, p1, v1, p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$resolvePurchaseTitle(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-ne p1, v0, :cond_b

    .line 163
    .line 164
    goto :goto_8

    .line 165
    :cond_b
    :goto_7
    move-object v5, p1

    .line 166
    check-cast v5, Ljava/lang/String;

    .line 167
    .line 168
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$get_subscriptionOfferState$p(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)LQj/j0;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    :cond_c
    invoke-interface {v6}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    move-object p1, p0

    .line 177
    check-cast p1, LSa/f0;

    .line 178
    .line 179
    const/4 v0, 0x5

    .line 180
    invoke-static {p1, v5, v3, v0}, LSa/f0;->a(LSa/f0;Ljava/lang/String;Ljava/lang/String;I)LSa/f0;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-interface {v6, p0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    if-eqz p0, :cond_c

    .line 189
    .line 190
    goto :goto_a

    .line 191
    :cond_d
    if-eqz v9, :cond_10

    .line 192
    .line 193
    if-nez v7, :cond_10

    .line 194
    .line 195
    iput v4, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$r;->a:I

    .line 196
    .line 197
    invoke-static {v2, p1, v1, p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$resolveUpgradeSummary(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    if-ne p1, v0, :cond_e

    .line 202
    .line 203
    :goto_8
    return-object v0

    .line 204
    :cond_e
    :goto_9
    check-cast p1, Ljava/lang/String;

    .line 205
    .line 206
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$get_subscriptionOfferState$p(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;)LQj/j0;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    :cond_f
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    move-object v1, v0

    .line 215
    check-cast v1, LSa/f0;

    .line 216
    .line 217
    const/4 v2, 0x3

    .line 218
    invoke-static {v1, v3, p1, v2}, LSa/f0;->a(LSa/f0;Ljava/lang/String;Ljava/lang/String;I)LSa/f0;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_f

    .line 227
    .line 228
    :cond_10
    :goto_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 229
    .line 230
    return-object p0
.end method
