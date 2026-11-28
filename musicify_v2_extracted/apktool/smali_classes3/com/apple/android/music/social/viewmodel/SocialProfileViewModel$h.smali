.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->reload(Z)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileViewModel$reload$2"
    f = "SocialProfileViewModel.kt"
    l = {
        0x9a,
        0xb9,
        0xbb
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

.field public final synthetic e:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->e:Z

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->e:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 6
    .line 7
    const-string v3, "<this>"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x1

    .line 13
    const/4 v8, 0x0

    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    if-eq v1, v7, :cond_2

    .line 17
    .line 18
    if-eq v1, v6, :cond_1

    .line 19
    .line 20
    if-ne v1, v5, :cond_0

    .line 21
    .line 22
    iget v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->a:I

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, LNj/G;

    .line 27
    .line 28
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_a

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
    iget v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->a:I

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, LNj/G;

    .line 46
    .line 47
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_8

    .line 51
    .line 52
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v1, LNj/G;

    .line 55
    .line 56
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception p1

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 66
    .line 67
    move-object v1, p1

    .line 68
    check-cast v1, LNj/G;

    .line 69
    .line 70
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$get_sectionsState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    instance-of p1, p1, Lab/g$c;

    .line 82
    .line 83
    if-nez p1, :cond_4

    .line 84
    .line 85
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$get_sectionsState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    sget-object v9, Lab/g$b;->a:Lab/g$b;

    .line 90
    .line 91
    invoke-virtual {p1, v9}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    new-instance v9, Lcom/apple/android/music/common/T0;

    .line 99
    .line 100
    sget-object v10, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 101
    .line 102
    invoke-direct {v9, v10, v8, v8}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v9}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-nez p1, :cond_a

    .line 113
    .line 114
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getHandle$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_a

    .line 119
    .line 120
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 121
    .line 122
    .line 123
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getHandle$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iput-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 128
    .line 129
    iput v7, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->b:I

    .line 130
    .line 131
    invoke-static {p1, v7, p0}, LMb/p;->c(Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-ne p1, v0, :cond_5

    .line 136
    .line 137
    goto/16 :goto_9

    .line 138
    .line 139
    :cond_5
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/social/SocialProfileResponse;->getRelationship()Ljava/util/Map;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_6

    .line 146
    .line 147
    const-string v9, "socialProfileId"

    .line 148
    .line 149
    invoke-interface {p1, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    goto :goto_1

    .line 154
    :cond_6
    move-object p1, v8

    .line 155
    :goto_1
    instance-of v9, p1, Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v9, :cond_7

    .line 158
    .line 159
    check-cast p1, Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :goto_2
    instance-of v9, p1, Ljava/util/concurrent/CancellationException;

    .line 163
    .line 164
    if-nez v9, :cond_9

    .line 165
    .line 166
    new-instance p1, LF7/v;

    .line 167
    .line 168
    const/4 v9, 0x4

    .line 169
    invoke-direct {p1, v2, v9}, LF7/v;-><init>(Ljava/lang/Object;I)V

    .line 170
    .line 171
    .line 172
    invoke-static {v1, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 173
    .line 174
    .line 175
    :cond_7
    move-object p1, v8

    .line 176
    :goto_3
    if-nez p1, :cond_8

    .line 177
    .line 178
    new-instance p0, LK/k1;

    .line 179
    .line 180
    const/4 p1, 0x7

    .line 181
    invoke-direct {p0, v2, p1}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 182
    .line 183
    .line 184
    invoke-static {v1, p0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$get_sectionsState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    new-instance p1, Lab/g$a;

    .line 192
    .line 193
    invoke-direct {p1}, Lab/g;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 204
    .line 205
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 206
    .line 207
    invoke-direct {p1, v0, v8, v8}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object p0

    .line 216
    :cond_8
    invoke-static {v2, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$setProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_9
    throw p1

    .line 221
    :cond_a
    :goto_4
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 222
    .line 223
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    invoke-virtual {v9}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    invoke-static {}, LA/b;->g()Z

    .line 236
    .line 237
    .line 238
    move-result v10

    .line 239
    if-eqz v10, :cond_b

    .line 240
    .line 241
    invoke-static {}, LJ3/F;->b()J

    .line 242
    .line 243
    .line 244
    move-result-wide v10

    .line 245
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 246
    .line 247
    .line 248
    move-result-object v12

    .line 249
    invoke-virtual {v12}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 250
    .line 251
    .line 252
    move-result-object v12

    .line 253
    invoke-interface {v12, v10, v11}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 254
    .line 255
    .line 256
    move-result-object v10

    .line 257
    if-eqz v10, :cond_b

    .line 258
    .line 259
    invoke-virtual {v10}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v10

    .line 263
    goto :goto_5

    .line 264
    :cond_b
    move-object v10, v8

    .line 265
    :goto_5
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    if-eqz v11, :cond_d

    .line 270
    .line 271
    if-eqz v10, :cond_c

    .line 272
    .line 273
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v11

    .line 277
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v10

    .line 281
    if-eqz v10, :cond_c

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_c
    move v10, v4

    .line 285
    goto :goto_7

    .line 286
    :cond_d
    :goto_6
    move v10, v7

    .line 287
    :goto_7
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    if-eqz v10, :cond_f

    .line 291
    .line 292
    sget-object p1, LXa/q;->a:LXa/q;

    .line 293
    .line 294
    iput-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 295
    .line 296
    iput v10, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->a:I

    .line 297
    .line 298
    iput v6, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->b:I

    .line 299
    .line 300
    iget-boolean v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->e:Z

    .line 301
    .line 302
    invoke-virtual {p1, v3, p0}, LXa/q;->b(ZLkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    if-ne p1, v0, :cond_e

    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_e
    move-object p0, v1

    .line 310
    move v0, v10

    .line 311
    :goto_8
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 312
    .line 313
    goto :goto_b

    .line 314
    :cond_f
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    iput-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput v10, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->a:I

    .line 327
    .line 328
    iput v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$h;->b:I

    .line 329
    .line 330
    invoke-interface {p1, v3, v9, p0}, Lw9/a;->u(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    if-ne p1, v0, :cond_10

    .line 335
    .line 336
    :goto_9
    return-object v0

    .line 337
    :cond_10
    move-object p0, v1

    .line 338
    move v0, v10

    .line 339
    :goto_a
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 340
    .line 341
    if-eqz p1, :cond_11

    .line 342
    .line 343
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 344
    .line 345
    .line 346
    move-result-object p1

    .line 347
    if-eqz p1, :cond_11

    .line 348
    .line 349
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object p1

    .line 353
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 354
    .line 355
    goto :goto_b

    .line 356
    :cond_11
    move-object p1, v8

    .line 357
    :goto_b
    if-nez p1, :cond_12

    .line 358
    .line 359
    new-instance p1, LSa/d;

    .line 360
    .line 361
    const/4 v0, 0x5

    .line 362
    invoke-direct {p1, v0}, LSa/d;-><init>(I)V

    .line 363
    .line 364
    .line 365
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 366
    .line 367
    .line 368
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$get_sectionsState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    new-instance p1, Lab/g$a;

    .line 373
    .line 374
    invoke-direct {p1}, Lab/g;-><init>()V

    .line 375
    .line 376
    .line 377
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 381
    .line 382
    .line 383
    move-result-object p0

    .line 384
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 385
    .line 386
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 387
    .line 388
    invoke-direct {p1, v0, v8, v8}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 395
    .line 396
    return-object p0

    .line 397
    :cond_12
    if-eqz v0, :cond_13

    .line 398
    .line 399
    move v4, v7

    .line 400
    :cond_13
    invoke-static {v2, p1, v4}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$buildSectionsFromEntity(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 404
    .line 405
    .line 406
    move-result-object p0

    .line 407
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 408
    .line 409
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 410
    .line 411
    invoke-direct {p1, v0, v8, v8}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 418
    .line 419
    return-object p0
.end method
