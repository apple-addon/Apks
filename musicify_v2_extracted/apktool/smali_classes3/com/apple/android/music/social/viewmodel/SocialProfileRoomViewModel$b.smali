.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->load()V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$load$1"
    f = "SocialProfileRoomViewModel.kt"
    l = {
        0x71,
        0x73
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LNj/G;

    .line 19
    .line 20
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto/16 :goto_1

    .line 24
    .line 25
    :catch_0
    move-exception p1

    .line 26
    goto/16 :goto_a

    .line 27
    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, LNj/G;

    .line 39
    .line 40
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 41
    .line 42
    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, LNj/G;

    .line 51
    .line 52
    :try_start_2
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v6}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-interface {v6}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_3

    .line 71
    .line 72
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v6}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v7}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    invoke-interface {v7}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 89
    .line 90
    .line 91
    move-result-wide v7

    .line 92
    invoke-interface {v6, v7, v8}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    if-eqz v6, :cond_3

    .line 97
    .line 98
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    goto :goto_0

    .line 103
    :catch_1
    move-exception p0

    .line 104
    move-object v9, p1

    .line 105
    move-object p1, p0

    .line 106
    move-object p0, v9

    .line 107
    goto/16 :goto_a

    .line 108
    .line 109
    :cond_3
    move-object v6, v5

    .line 110
    :goto_0
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    if-eqz v7, :cond_7

    .line 115
    .line 116
    if-eqz v6, :cond_4

    .line 117
    .line 118
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-static {v7, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_4

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_4
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getProfileId$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-virtual {v6}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    const-string v7, "toLanguageTag(...)"

    .line 145
    .line 146
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->b:Ljava/lang/Object;

    .line 150
    .line 151
    iput v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->a:I

    .line 152
    .line 153
    invoke-interface {v1, v4, v6, p0}, Lw9/a;->u(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 157
    if-ne p0, v0, :cond_5

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_5
    move-object v9, p1

    .line 161
    move-object p1, p0

    .line 162
    move-object p0, v9

    .line 163
    :goto_1
    :try_start_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 164
    .line 165
    if-eqz p1, :cond_6

    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    if-eqz p1, :cond_6

    .line 172
    .line 173
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_6
    move-object p1, v5

    .line 181
    goto :goto_5

    .line 182
    :cond_7
    :goto_2
    :try_start_4
    sget-object v1, LXa/q;->a:LXa/q;

    .line 183
    .line 184
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->b:Ljava/lang/Object;

    .line 185
    .line 186
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$b;->a:I

    .line 187
    .line 188
    invoke-virtual {v1, v4, p0}, LXa/q;->b(ZLkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 189
    .line 190
    .line 191
    move-result-object p0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 192
    if-ne p0, v0, :cond_8

    .line 193
    .line 194
    :goto_3
    return-object v0

    .line 195
    :cond_8
    move-object v9, p1

    .line 196
    move-object p1, p0

    .line 197
    move-object p0, v9

    .line 198
    :goto_4
    :try_start_5
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 199
    .line 200
    :goto_5
    if-eqz p1, :cond_9

    .line 201
    .line 202
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    if-eqz p1, :cond_9

    .line 207
    .line 208
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getRelationshipKey$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_9
    move-object p1, v5

    .line 220
    :goto_6
    if-eqz p1, :cond_a

    .line 221
    .line 222
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    goto :goto_7

    .line 227
    :cond_a
    move-object v0, v5

    .line 228
    :goto_7
    invoke-static {v2, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$setNextPageUrl$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    if-eqz p1, :cond_b

    .line 232
    .line 233
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    if-eqz p1, :cond_b

    .line 238
    .line 239
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    goto :goto_8

    .line 244
    :cond_b
    move-object p1, v5

    .line 245
    :goto_8
    if-nez p1, :cond_c

    .line 246
    .line 247
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 248
    .line 249
    :cond_c
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$isPeople$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_d

    .line 254
    .line 255
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getPeople$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 260
    .line 261
    .line 262
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getPeopleEntities$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 267
    .line 268
    .line 269
    invoke-static {v2, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$addPeople(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/util/List;)Z

    .line 270
    .line 271
    .line 272
    goto :goto_9

    .line 273
    :cond_d
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getContent$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 278
    .line 279
    .line 280
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getContent$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    check-cast p1, Ljava/util/Collection;

    .line 285
    .line 286
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 287
    .line 288
    .line 289
    :goto_9
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$publish(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 297
    .line 298
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 299
    .line 300
    invoke-direct {v0, v1, v5, v5}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 304
    .line 305
    .line 306
    goto :goto_b

    .line 307
    :goto_a
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;

    .line 308
    .line 309
    const/4 v1, 0x3

    .line 310
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;-><init>(I)V

    .line 311
    .line 312
    .line 313
    invoke-static {p0, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 314
    .line 315
    .line 316
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$get_uiState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    new-instance v0, Lcom/apple/android/music/social/viewmodel/c$c;

    .line 321
    .line 322
    invoke-direct {v0, p1}, Lcom/apple/android/music/social/viewmodel/c$c;-><init>(Ljava/lang/Exception;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 329
    .line 330
    .line 331
    move-result-object p0

    .line 332
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 333
    .line 334
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 335
    .line 336
    invoke-direct {v0, v1, v5, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    :goto_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 343
    .line 344
    return-object p0
.end method
