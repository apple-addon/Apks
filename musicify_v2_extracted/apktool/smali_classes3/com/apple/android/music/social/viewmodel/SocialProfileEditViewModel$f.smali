.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->saveEditProfile(Ldb/c;Landroid/net/Uri;)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$saveEditProfile$1"
    f = "SocialProfileEditViewModel.kt"
    l = {
        0xc4,
        0xd0,
        0xdf,
        0xe5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/Map;

.field public b:I

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ldb/c;

.field public final synthetic f:Landroid/net/Uri;

.field public final synthetic g:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;


# direct methods
.method public constructor <init>(Ldb/c;Landroid/net/Uri;Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/c;",
            "Landroid/net/Uri;",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->e:Ldb/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->f:Landroid/net/Uri;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->g:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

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
    .locals 3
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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->f:Landroid/net/Uri;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->g:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->e:Ldb/c;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;-><init>(Ldb/c;Landroid/net/Uri;Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->c:I

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->g:Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->e:Ldb/c;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const-string v6, "artworkToken"

    .line 13
    .line 14
    const/4 v7, 0x4

    .line 15
    const/4 v8, 0x3

    .line 16
    const/4 v9, 0x2

    .line 17
    const/4 v10, 0x1

    .line 18
    iget-object v11, v4, Ldb/c;->b:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v2, :cond_4

    .line 21
    .line 22
    if-eq v2, v10, :cond_3

    .line 23
    .line 24
    if-eq v2, v9, :cond_2

    .line 25
    .line 26
    if-eq v2, v8, :cond_1

    .line 27
    .line 28
    if-ne v2, v7, :cond_0

    .line 29
    .line 30
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    move-object/from16 v0, p1

    .line 34
    .line 35
    goto/16 :goto_8

    .line 36
    .line 37
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_1
    iget v2, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->b:I

    .line 46
    .line 47
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_2
    iget v2, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->b:I

    .line 53
    .line 54
    iget-object v6, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->a:Ljava/util/Map;

    .line 55
    .line 56
    check-cast v6, Ljava/util/Map;

    .line 57
    .line 58
    iget-object v9, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v9, LNj/G;

    .line 61
    .line 62
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move v14, v2

    .line 66
    move-object/from16 v2, p1

    .line 67
    .line 68
    goto/16 :goto_5

    .line 69
    .line 70
    :cond_3
    iget v2, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->b:I

    .line 71
    .line 72
    iget-object v12, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->a:Ljava/util/Map;

    .line 73
    .line 74
    check-cast v12, Ljava/util/Map;

    .line 75
    .line 76
    iget-object v13, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v13, LNj/G;

    .line 79
    .line 80
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move v14, v2

    .line 84
    move-object/from16 v2, p1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object v2, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 91
    .line 92
    move-object v13, v2

    .line 93
    check-cast v13, LNj/G;

    .line 94
    .line 95
    iget-object v2, v4, Ldb/c;->f:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v12, v4, Ldb/c;->a:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v12, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    iget-object v14, v4, Ldb/c;->g:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v11, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    xor-int/2addr v14, v10

    .line 110
    iget-object v15, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->f:Landroid/net/Uri;

    .line 111
    .line 112
    if-eqz v15, :cond_5

    .line 113
    .line 114
    sget-object v7, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 115
    .line 116
    invoke-virtual {v15, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-nez v7, :cond_5

    .line 121
    .line 122
    move v7, v10

    .line 123
    goto :goto_0

    .line 124
    :cond_5
    const/4 v7, 0x0

    .line 125
    :goto_0
    new-instance v8, Ljava/util/LinkedHashMap;

    .line 126
    .line 127
    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 128
    .line 129
    .line 130
    if-nez v2, :cond_6

    .line 131
    .line 132
    const-string v2, "name"

    .line 133
    .line 134
    invoke-interface {v8, v2, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    :cond_6
    if-eqz v7, :cond_a

    .line 138
    .line 139
    invoke-virtual {v3, v15}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setCroppedImageFileUri(Landroid/net/Uri;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->readImageData()[B

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    if-eqz v2, :cond_8

    .line 147
    .line 148
    iput-object v13, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 149
    .line 150
    iput-object v8, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->a:Ljava/util/Map;

    .line 151
    .line 152
    iput v14, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->b:I

    .line 153
    .line 154
    iput v10, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->c:I

    .line 155
    .line 156
    invoke-virtual {v3, v2, v0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->uploadImageToServer([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    if-ne v2, v1, :cond_7

    .line 161
    .line 162
    goto/16 :goto_7

    .line 163
    .line 164
    :cond_7
    move-object v12, v8

    .line 165
    :goto_1
    check-cast v2, Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 166
    .line 167
    move-object v8, v12

    .line 168
    goto :goto_2

    .line 169
    :cond_8
    move-object v2, v5

    .line 170
    :goto_2
    if-eqz v2, :cond_9

    .line 171
    .line 172
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getToken()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    if-eqz v2, :cond_9

    .line 177
    .line 178
    invoke-interface {v8, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    :cond_9
    :goto_3
    move-object v6, v8

    .line 182
    goto :goto_4

    .line 183
    :cond_a
    sget-object v2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 184
    .line 185
    invoke-static {v15, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    if-eqz v2, :cond_9

    .line 190
    .line 191
    const-string v2, " "

    .line 192
    .line 193
    invoke-interface {v8, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :goto_4
    iget-boolean v2, v4, Ldb/c;->h:Z

    .line 198
    .line 199
    if-eqz v2, :cond_b

    .line 200
    .line 201
    iget-boolean v2, v4, Ldb/c;->c:Z

    .line 202
    .line 203
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    const-string v7, "isPrivate"

    .line 208
    .line 209
    invoke-interface {v6, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    :cond_b
    iget-boolean v2, v4, Ldb/c;->j:Z

    .line 213
    .line 214
    if-eqz v2, :cond_c

    .line 215
    .line 216
    iget-boolean v2, v4, Ldb/c;->e:Z

    .line 217
    .line 218
    xor-int/2addr v2, v10

    .line 219
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    const-string v7, "hideListeningTo"

    .line 224
    .line 225
    invoke-interface {v6, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    :cond_c
    sget-object v2, LXa/q;->a:LXa/q;

    .line 229
    .line 230
    iput-object v13, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 231
    .line 232
    move-object v7, v6

    .line 233
    check-cast v7, Ljava/util/Map;

    .line 234
    .line 235
    iput-object v7, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->a:Ljava/util/Map;

    .line 236
    .line 237
    iput v14, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->b:I

    .line 238
    .line 239
    iput v9, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->c:I

    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    invoke-static {v6, v0}, LXa/q;->d(Ljava/util/Map;Lgi/i;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    if-ne v2, v1, :cond_d

    .line 249
    .line 250
    goto/16 :goto_7

    .line 251
    .line 252
    :cond_d
    move-object v9, v13

    .line 253
    :goto_5
    check-cast v2, Ljava/lang/Boolean;

    .line 254
    .line 255
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    if-nez v2, :cond_e

    .line 260
    .line 261
    new-instance v0, LN5/Y;

    .line 262
    .line 263
    const/4 v1, 0x5

    .line 264
    invoke-direct {v0, v6, v1}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 265
    .line 266
    .line 267
    invoke-static {v9, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 268
    .line 269
    .line 270
    new-instance v0, Ldb/f;

    .line 271
    .line 272
    const v1, 0x7f140bbd

    .line 273
    .line 274
    .line 275
    invoke-direct {v0, v1, v5}, Ldb/f;-><init>(ILjava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-static {v3, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->access$postSaveFailure(Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;Ldb/f;)V

    .line 279
    .line 280
    .line 281
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 282
    .line 283
    return-object v0

    .line 284
    :cond_e
    iget-boolean v2, v4, Ldb/c;->i:Z

    .line 285
    .line 286
    if-eqz v2, :cond_11

    .line 287
    .line 288
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    if-eqz v2, :cond_f

    .line 293
    .line 294
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 295
    .line 296
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    if-eqz v2, :cond_f

    .line 301
    .line 302
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 303
    .line 304
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    sget-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->UserInitiatedPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 309
    .line 310
    invoke-virtual {v2, v6, v5, v5}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 311
    .line 312
    .line 313
    :cond_f
    sget-object v2, LXa/q;->a:LXa/q;

    .line 314
    .line 315
    iget-object v4, v4, Ldb/c;->d:Ljava/lang/Object;

    .line 316
    .line 317
    iput-object v5, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 318
    .line 319
    iput-object v5, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->a:Ljava/util/Map;

    .line 320
    .line 321
    iput v14, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->b:I

    .line 322
    .line 323
    const/4 v6, 0x3

    .line 324
    iput v6, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->c:I

    .line 325
    .line 326
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 330
    .line 331
    sget-object v2, LXj/b;->b:LXj/b;

    .line 332
    .line 333
    new-instance v6, LXa/y;

    .line 334
    .line 335
    invoke-direct {v6, v4, v5}, LXa/y;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 336
    .line 337
    .line 338
    invoke-static {v2, v6, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    if-ne v2, v1, :cond_10

    .line 343
    .line 344
    goto :goto_7

    .line 345
    :cond_10
    move v2, v14

    .line 346
    :goto_6
    move v14, v2

    .line 347
    :cond_11
    if-eqz v14, :cond_13

    .line 348
    .line 349
    iput-object v5, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->d:Ljava/lang/Object;

    .line 350
    .line 351
    iput-object v5, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->a:Ljava/util/Map;

    .line 352
    .line 353
    const/4 v2, 0x4

    .line 354
    iput v2, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel$f;->c:I

    .line 355
    .line 356
    invoke-static {v3, v11, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->access$commitHandle(Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    if-ne v0, v1, :cond_12

    .line 361
    .line 362
    :goto_7
    return-object v1

    .line 363
    :cond_12
    :goto_8
    check-cast v0, Ljava/lang/Boolean;

    .line 364
    .line 365
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_13

    .line 370
    .line 371
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 372
    .line 373
    return-object v0

    .line 374
    :cond_13
    invoke-static {v10}, Lja/T0;->n(Z)V

    .line 375
    .line 376
    .line 377
    invoke-static {v3}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->access$get_saveResult$p(Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 382
    .line 383
    sget-object v2, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 384
    .line 385
    invoke-direct {v1, v2, v5, v5}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 392
    .line 393
    return-object v0
.end method
