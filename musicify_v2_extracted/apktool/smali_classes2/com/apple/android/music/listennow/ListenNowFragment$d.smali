.class public final Lcom/apple/android/music/listennow/ListenNowFragment$d;
.super Ln8/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ln8/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment$d;->b:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ln8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->e:I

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
    iput v1, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment$d;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-boolean p1, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->b:Z

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->a:Lcom/apple/android/music/listennow/ListenNowFragment$d;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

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
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iput-object p0, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->a:Lcom/apple/android/music/listennow/ListenNowFragment$d;

    .line 60
    .line 61
    iput-boolean p1, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->b:Z

    .line 62
    .line 63
    iput v3, v0, Lcom/apple/android/music/listennow/ListenNowFragment$d$a;->e:I

    .line 64
    .line 65
    iget-object v0, p0, Ln8/a;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 66
    .line 67
    invoke-virtual {v0, p2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    if-ne p2, v1, :cond_3

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_3
    :goto_1
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowFragment$d;->b:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 76
    .line 77
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 78
    .line 79
    invoke-virtual {p2}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getRecommendationsLiveResult()Landroidx/lifecycle/H;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    check-cast p2, Lcom/apple/android/music/common/T0;

    .line 92
    .line 93
    if-eqz p2, :cond_a

    .line 94
    .line 95
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 96
    .line 97
    iget-object v1, p2, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 98
    .line 99
    const/4 v2, 0x0

    .line 100
    if-ne v1, v0, :cond_4

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_4
    move-object p2, v2

    .line 104
    :goto_2
    if-eqz p2, :cond_a

    .line 105
    .line 106
    iget-object p2, p2, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 107
    .line 108
    move-object v4, p2

    .line 109
    check-cast v4, Ljava/util/List;

    .line 110
    .line 111
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowFragment$d;->b:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 112
    .line 113
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUserSocialProfileLiveResult()Landroidx/lifecycle/H;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 126
    .line 127
    if-eqz p0, :cond_5

    .line 128
    .line 129
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 132
    .line 133
    move-object v5, p0

    .line 134
    goto :goto_3

    .line 135
    :cond_5
    move-object v5, v2

    .line 136
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 149
    .line 150
    if-eqz p0, :cond_6

    .line 151
    .line 152
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast p0, Ljava/util/Map;

    .line 155
    .line 156
    move-object v6, p0

    .line 157
    goto :goto_4

    .line 158
    :cond_6
    move-object v6, v2

    .line 159
    :goto_4
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 172
    .line 173
    if-eqz p0, :cond_7

    .line 174
    .line 175
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast p0, Ljava/util/Map;

    .line 178
    .line 179
    move-object v7, p0

    .line 180
    goto :goto_5

    .line 181
    :cond_7
    move-object v7, v2

    .line 182
    :goto_5
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 183
    .line 184
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p2}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    check-cast p2, Lcom/apple/android/music/common/T0;

    .line 197
    .line 198
    if-eqz p2, :cond_8

    .line 199
    .line 200
    iget-object p2, p2, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast p2, LR7/a;

    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_8
    move-object p2, v2

    .line 206
    :goto_6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    invoke-static {p2}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 210
    .line 211
    .line 212
    move-result-object v8

    .line 213
    new-instance v9, Lcom/apple/android/music/listennow/b;

    .line 214
    .line 215
    iget-object p0, v3, Lcom/apple/android/music/listennow/ListenNowFragment;->b0:Lai/t;

    .line 216
    .line 217
    invoke-virtual {p0}, Lai/t;->isInitialized()Z

    .line 218
    .line 219
    .line 220
    move-result p2

    .line 221
    if-eqz p2, :cond_9

    .line 222
    .line 223
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowFragment$c;

    .line 228
    .line 229
    iget-object p0, p0, Ln8/a;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 230
    .line 231
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    move-object v2, p0

    .line 236
    check-cast v2, Lj8/B;

    .line 237
    .line 238
    :cond_9
    invoke-direct {v9, p1, v2}, Lcom/apple/android/music/listennow/b;-><init>(ZLj8/B;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual/range {v3 .. v9}, Lcom/apple/android/music/listennow/ListenNowFragment;->F1(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V

    .line 242
    .line 243
    .line 244
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    .line 246
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowFragment$d;->c(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
