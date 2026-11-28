.class public final Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->loadUserProfileWithHandleSuggestion()V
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
    c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$loadUserProfileWithHandleSuggestion$1"
    f = "ProfileEditViewModel.kt"
    l = {
        0xbf,
        0xc7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/UserProfile;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->d:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->d:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->d:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 6
    .line 7
    const-string v3, "<this>"

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    const/4 v7, 0x0

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    if-eq v1, v6, :cond_1

    .line 16
    .line 17
    if-ne v1, v4, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, LNj/G;

    .line 24
    .line 25
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :catch_0
    move-exception p1

    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, LNj/G;

    .line 44
    .line 45
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object v12, v1

    .line 49
    move-object v1, p1

    .line 50
    move-object p1, v12

    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, LNj/G;

    .line 59
    .line 60
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v6}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 64
    .line 65
    .line 66
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->access$get_userProfileResult$p(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    new-instance v8, Lcom/apple/android/music/common/T0;

    .line 71
    .line 72
    sget-object v9, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 73
    .line 74
    invoke-direct {v8, v9, v7, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v8}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-nez v1, :cond_3

    .line 89
    .line 90
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    const-string v0, "AccountStore is null"

    .line 93
    .line 94
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, LI/q0;

    .line 98
    .line 99
    const/16 v1, 0x9

    .line 100
    .line 101
    invoke-direct {v0, p0, v1}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    invoke-static {p1, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 108
    .line 109
    .line 110
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->access$get_userProfileResult$p(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 115
    .line 116
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 117
    .line 118
    invoke-direct {v0, v1, v7, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :cond_3
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 128
    .line 129
    .line 130
    move-result-wide v8

    .line 131
    const-wide/16 v10, 0x0

    .line 132
    .line 133
    cmp-long v1, v8, v10

    .line 134
    .line 135
    if-nez v1, :cond_4

    .line 136
    .line 137
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 138
    .line 139
    const-string v0, "Invalid DSID: "

    .line 140
    .line 141
    invoke-static {v8, v9, v0}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    new-instance v0, LF5/j;

    .line 149
    .line 150
    const/16 v1, 0x8

    .line 151
    .line 152
    invoke-direct {v0, p0, v1}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 153
    .line 154
    .line 155
    invoke-static {p1, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2, v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 159
    .line 160
    .line 161
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->access$get_userProfileResult$p(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 166
    .line 167
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 168
    .line 169
    invoke-direct {v0, v1, v7, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_4
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 179
    .line 180
    .line 181
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->c:Ljava/lang/Object;

    .line 182
    .line 183
    iput v6, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->b:I

    .line 184
    .line 185
    invoke-static {v8, v9, p0}, Lzb/q;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    if-ne v1, v0, :cond_5

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_5
    :goto_0
    check-cast v1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 193
    .line 194
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v1}, LXa/q;->a(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 198
    .line 199
    .line 200
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 201
    .line 202
    .line 203
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->c:Ljava/lang/Object;

    .line 204
    .line 205
    iput-object v1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->a:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 206
    .line 207
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;->b:I

    .line 208
    .line 209
    invoke-static {p0}, LBb/g;->d(Lgi/c;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 213
    if-ne p0, v0, :cond_6

    .line 214
    .line 215
    :goto_1
    return-object v0

    .line 216
    :cond_6
    move-object v0, p1

    .line 217
    move-object p1, p0

    .line 218
    move-object p0, v0

    .line 219
    move-object v0, v1

    .line 220
    :goto_2
    :try_start_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 221
    .line 222
    goto :goto_5

    .line 223
    :goto_3
    move-object v0, p1

    .line 224
    move-object p1, p0

    .line 225
    move-object p0, v0

    .line 226
    move-object v0, v1

    .line 227
    goto :goto_4

    .line 228
    :catch_1
    move-exception p0

    .line 229
    goto :goto_3

    .line 230
    :goto_4
    new-instance v1, LSb/w1;

    .line 231
    .line 232
    const/16 v4, 0x8

    .line 233
    .line 234
    invoke-direct {v1, p1, v4}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 235
    .line 236
    .line 237
    invoke-static {p0, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 238
    .line 239
    .line 240
    move-object p1, v7

    .line 241
    :goto_5
    if-eqz v0, :cond_7

    .line 242
    .line 243
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    goto :goto_6

    .line 248
    :cond_7
    move-object v1, v7

    .line 249
    :goto_6
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-eqz v1, :cond_b

    .line 254
    .line 255
    if-eqz p1, :cond_8

    .line 256
    .line 257
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse;->getHandles()Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    goto :goto_7

    .line 262
    :cond_8
    move-object v1, v7

    .line 263
    :goto_7
    check-cast v1, Ljava/util/Collection;

    .line 264
    .line 265
    if-eqz v1, :cond_b

    .line 266
    .line 267
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_9

    .line 272
    .line 273
    goto :goto_9

    .line 274
    :cond_9
    if-eqz p1, :cond_a

    .line 275
    .line 276
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileSuggestedHandlesResponse;->getHandles()Ljava/util/List;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    if-eqz p1, :cond_a

    .line 281
    .line 282
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    check-cast p1, Ljava/lang/String;

    .line 287
    .line 288
    if-eqz p1, :cond_a

    .line 289
    .line 290
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    goto :goto_a

    .line 294
    :cond_a
    :goto_8
    move-object p1, v7

    .line 295
    goto :goto_a

    .line 296
    :cond_b
    :goto_9
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    goto :goto_8

    .line 300
    :goto_a
    if-eqz p1, :cond_d

    .line 301
    .line 302
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-nez v1, :cond_d

    .line 307
    .line 308
    if-eqz v0, :cond_c

    .line 309
    .line 310
    invoke-virtual {v0, p1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setHandle(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    :cond_c
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    :cond_d
    invoke-virtual {v2, v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 317
    .line 318
    .line 319
    new-instance v1, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;

    .line 320
    .line 321
    invoke-direct {v1, v0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;-><init>(Lcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->access$get_userProfileResult$p(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 329
    .line 330
    sget-object v2, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 331
    .line 332
    invoke-direct {v0, v2, v1, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 342
    .line 343
    return-object p0
.end method
