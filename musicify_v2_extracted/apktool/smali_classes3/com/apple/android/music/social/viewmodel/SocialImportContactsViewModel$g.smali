.class public final Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->loadListOfContacts(Z)V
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
    c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$loadListOfContacts$1"
    f = "SocialImportContactsViewModel.kt"
    l = {
        0x92
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/HashMap;

.field public b:Ljava/util/HashMap;

.field public c:Lkb/E;

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->f:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->g:Z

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->f:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->g:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;-><init>(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->e:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v3, 0x1

    .line 4
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    iget v5, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->d:I

    .line 7
    .line 8
    iget-object v6, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->f:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 9
    .line 10
    const-string v7, "contacts"

    .line 11
    .line 12
    const/4 v9, 0x0

    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    if-ne v5, v3, :cond_0

    .line 16
    .line 17
    iget-object v1, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->c:Lkb/E;

    .line 18
    .line 19
    iget-object v2, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->b:Ljava/util/HashMap;

    .line 20
    .line 21
    iget-object v4, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->a:Ljava/util/HashMap;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->e:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, LNj/G;

    .line 26
    .line 27
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    move-object v5, v0

    .line 31
    move-object/from16 v22, v6

    .line 32
    .line 33
    move-object/from16 v0, p1

    .line 34
    .line 35
    goto/16 :goto_c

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
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v5, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->e:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v5, LNj/G;

    .line 51
    .line 52
    invoke-static {v6}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->access$get_contactsList$p(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    .line 55
    move-result-object v10

    .line 56
    new-instance v11, Lcom/apple/android/music/common/T0;

    .line 57
    .line 58
    sget-object v12, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 59
    .line 60
    invoke-direct {v11, v12, v9, v9}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v10, v11}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-boolean v10, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->g:Z

    .line 67
    .line 68
    if-eqz v10, :cond_18

    .line 69
    .line 70
    invoke-static {v6}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->access$getSocialHelper$p(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;)LXa/c;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    const-string v14, "mimetype"

    .line 78
    .line 79
    const-string v15, "data1"

    .line 80
    .line 81
    const-string v11, "contact_id"

    .line 82
    .line 83
    const-string v12, "display_name"

    .line 84
    .line 85
    const-string v13, "photo_uri"

    .line 86
    .line 87
    const-string v16, "data1"

    .line 88
    .line 89
    const-string v17, "is_primary"

    .line 90
    .line 91
    filled-new-array/range {v11 .. v17}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v20

    .line 95
    sget-object v10, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 96
    .line 97
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    invoke-virtual {v10}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 102
    .line 103
    .line 104
    move-result-object v18

    .line 105
    sget-object v19, Landroid/provider/ContactsContract$Data;->CONTENT_URI:Landroid/net/Uri;

    .line 106
    .line 107
    const-string v10, "vnd.android.cursor.item/email_v2"

    .line 108
    .line 109
    const-string v11, "vnd.android.cursor.item/phone_v2"

    .line 110
    .line 111
    filled-new-array {v10, v11}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v22

    .line 115
    const/16 v23, 0x0

    .line 116
    .line 117
    const-string v21, "mimetype=? OR mimetype=?"

    .line 118
    .line 119
    invoke-virtual/range {v18 .. v23}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    new-instance v13, Ljava/util/HashMap;

    .line 124
    .line 125
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-interface {v12}, Landroid/database/Cursor;->moveToFirst()Z

    .line 129
    .line 130
    .line 131
    move-result v14

    .line 132
    if-eqz v14, :cond_6

    .line 133
    .line 134
    :goto_0
    const-string v14, "contact_id"

    .line 135
    .line 136
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    move-result v14

    .line 140
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v14

    .line 144
    const-string v15, "display_name"

    .line 145
    .line 146
    invoke-interface {v12, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 147
    .line 148
    .line 149
    move-result v15

    .line 150
    invoke-interface {v12, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v15

    .line 154
    move/from16 v16, v3

    .line 155
    .line 156
    const-string v3, "photo_uri"

    .line 157
    .line 158
    invoke-interface {v12, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    invoke-interface {v12, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    const/16 v17, 0x4

    .line 167
    .line 168
    const-string v1, "mimetype"

    .line 169
    .line 170
    invoke-interface {v12, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    invoke-interface {v12, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v13, v14}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v18

    .line 182
    if-eqz v18, :cond_2

    .line 183
    .line 184
    invoke-virtual {v13, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    check-cast v3, Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 189
    .line 190
    goto :goto_1

    .line 191
    :cond_2
    new-instance v8, Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 192
    .line 193
    invoke-direct {v8}, Lcom/apple/android/music/model/ContactRequestBodyModel;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v8, v14}, Lcom/apple/android/music/model/ContactRequestBodyModel;->setId(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v8, v15}, Lcom/apple/android/music/model/ContactRequestBodyModel;->setName(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v8, v3}, Lcom/apple/android/music/model/ContactRequestBodyModel;->setImageUrl(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v13, v14, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-object v3, v8

    .line 209
    :goto_1
    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v8

    .line 213
    const-string v14, "data1"

    .line 214
    .line 215
    if-eqz v8, :cond_3

    .line 216
    .line 217
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    invoke-interface {v12, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-virtual {v3, v1}, Lcom/apple/android/music/model/ContactRequestBodyModel;->addPhoneNumber(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    goto :goto_2

    .line 229
    :cond_3
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_4

    .line 234
    .line 235
    const-string v1, "is_primary"

    .line 236
    .line 237
    invoke-interface {v12, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    invoke-interface {v12, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    move-result v8

    .line 249
    invoke-interface {v12, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    invoke-virtual {v3, v8, v1}, Lcom/apple/android/music/model/ContactRequestBodyModel;->addEmailId(Ljava/lang/String;I)V

    .line 254
    .line 255
    .line 256
    :cond_4
    :goto_2
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-nez v1, :cond_5

    .line 261
    .line 262
    goto :goto_3

    .line 263
    :cond_5
    move/from16 v3, v16

    .line 264
    .line 265
    goto/16 :goto_0

    .line 266
    .line 267
    :cond_6
    move/from16 v16, v3

    .line 268
    .line 269
    const/16 v17, 0x4

    .line 270
    .line 271
    :goto_3
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 272
    .line 273
    .line 274
    invoke-static {v6}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->access$getSocialHelper$p(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;)LXa/c;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    .line 280
    .line 281
    new-instance v1, Ljava/util/HashMap;

    .line 282
    .line 283
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v13}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 295
    .line 296
    .line 297
    move-result v8

    .line 298
    if-eqz v8, :cond_9

    .line 299
    .line 300
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v8

    .line 304
    check-cast v8, Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 305
    .line 306
    invoke-virtual {v8}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getPhoneNumbers()Ljava/util/List;

    .line 307
    .line 308
    .line 309
    move-result-object v10

    .line 310
    if-eqz v10, :cond_8

    .line 311
    .line 312
    invoke-virtual {v8}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getPhoneNumbers()Ljava/util/List;

    .line 313
    .line 314
    .line 315
    move-result-object v10

    .line 316
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 317
    .line 318
    .line 319
    move-result v10

    .line 320
    if-nez v10, :cond_8

    .line 321
    .line 322
    invoke-virtual {v8}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getPhoneNumbers()Ljava/util/List;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    :goto_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 331
    .line 332
    .line 333
    move-result v11

    .line 334
    if-eqz v11, :cond_7

    .line 335
    .line 336
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v11

    .line 340
    check-cast v11, Ljava/lang/String;

    .line 341
    .line 342
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 343
    .line 344
    .line 345
    move-result-object v12

    .line 346
    invoke-virtual {v12}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v12

    .line 350
    new-instance v14, Lcom/apple/android/music/model/ContactHash;

    .line 351
    .line 352
    invoke-virtual {v8}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getId()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v15

    .line 356
    const-string v2, "\\D+"

    .line 357
    .line 358
    const-string v9, ""

    .line 359
    .line 360
    invoke-virtual {v11, v2, v9}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    invoke-static {v2}, LE/a;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-direct {v14, v15, v2}, Lcom/apple/android/music/model/ContactHash;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v1, v12, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    const/4 v9, 0x0

    .line 375
    goto :goto_5

    .line 376
    :cond_7
    invoke-virtual {v8}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getEmails()Ljava/util/List;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 385
    .line 386
    .line 387
    move-result v9

    .line 388
    if-eqz v9, :cond_8

    .line 389
    .line 390
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v9

    .line 394
    check-cast v9, Ljava/lang/String;

    .line 395
    .line 396
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    invoke-virtual {v10}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v10

    .line 404
    new-instance v11, Lcom/apple/android/music/model/ContactHash;

    .line 405
    .line 406
    invoke-virtual {v8}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getId()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v12

    .line 410
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v9

    .line 414
    invoke-static {v9}, LE/a;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v9

    .line 418
    invoke-direct {v11, v12, v9}, Lcom/apple/android/music/model/ContactHash;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v1, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    goto :goto_6

    .line 425
    :cond_8
    const/4 v9, 0x0

    .line 426
    goto/16 :goto_4

    .line 427
    .line 428
    :cond_9
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    if-eqz v2, :cond_a

    .line 433
    .line 434
    new-instance v0, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 435
    .line 436
    const/4 v1, 0x0

    .line 437
    invoke-direct {v0, v1, v1}, Lcom/apple/android/music/model/social/ContactsPageData;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 438
    .line 439
    .line 440
    move-object v2, v6

    .line 441
    goto/16 :goto_11

    .line 442
    .line 443
    :cond_a
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    if-eqz v2, :cond_b

    .line 448
    .line 449
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getPartialHashMatchLength()I

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    goto :goto_7

    .line 454
    :cond_b
    const/16 v2, 0x1d

    .line 455
    .line 456
    :goto_7
    sget-object v3, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 457
    .line 458
    new-instance v3, Lgk/z;

    .line 459
    .line 460
    invoke-direct {v3}, Lgk/z;-><init>()V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 464
    .line 465
    .line 466
    move-result v8

    .line 467
    if-eqz v8, :cond_c

    .line 468
    .line 469
    move-object/from16 v22, v6

    .line 470
    .line 471
    goto/16 :goto_b

    .line 472
    .line 473
    :cond_c
    new-instance v8, Lgk/e;

    .line 474
    .line 475
    invoke-direct {v8}, Lgk/e;-><init>()V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 479
    .line 480
    .line 481
    move-result-object v9

    .line 482
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 483
    .line 484
    .line 485
    move-result-object v9

    .line 486
    :goto_8
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 487
    .line 488
    .line 489
    move-result v10

    .line 490
    if-eqz v10, :cond_11

    .line 491
    .line 492
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v10

    .line 496
    check-cast v10, Ljava/util/Map$Entry;

    .line 497
    .line 498
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v11

    .line 502
    check-cast v11, Ljava/lang/String;

    .line 503
    .line 504
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v10

    .line 508
    check-cast v10, Lcom/apple/android/music/model/ContactHash;

    .line 509
    .line 510
    new-instance v12, Lgk/z;

    .line 511
    .line 512
    invoke-direct {v12}, Lgk/z;-><init>()V

    .line 513
    .line 514
    .line 515
    const-string v14, "id"

    .line 516
    .line 517
    invoke-static {v11}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 518
    .line 519
    .line 520
    move-result-object v11

    .line 521
    invoke-virtual {v12, v11, v14}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 522
    .line 523
    .line 524
    iget-object v10, v10, Lcom/apple/android/music/model/ContactHash;->fullHash:Ljava/lang/String;

    .line 525
    .line 526
    new-instance v11, Ljava/math/BigInteger;

    .line 527
    .line 528
    const/16 v14, 0x10

    .line 529
    .line 530
    invoke-direct {v11, v10, v14}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    .line 531
    .line 532
    .line 533
    const/4 v10, 0x2

    .line 534
    invoke-virtual {v11, v10}, Ljava/math/BigInteger;->toString(I)Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v11

    .line 538
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 539
    .line 540
    .line 541
    move-result v15

    .line 542
    const-string v14, "0"

    .line 543
    .line 544
    const/16 v10, 0x100

    .line 545
    .line 546
    if-ge v15, v10, :cond_d

    .line 547
    .line 548
    move-object/from16 v22, v6

    .line 549
    .line 550
    move-object/from16 v19, v9

    .line 551
    .line 552
    const/4 v9, 0x0

    .line 553
    :goto_9
    rsub-int v6, v15, 0x100

    .line 554
    .line 555
    if-ge v9, v6, :cond_e

    .line 556
    .line 557
    invoke-static {v14, v11}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v11

    .line 561
    add-int/lit8 v9, v9, 0x1

    .line 562
    .line 563
    goto :goto_9

    .line 564
    :cond_d
    move-object/from16 v22, v6

    .line 565
    .line 566
    move-object/from16 v19, v9

    .line 567
    .line 568
    :cond_e
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 569
    .line 570
    .line 571
    move-result v6

    .line 572
    if-le v6, v2, :cond_f

    .line 573
    .line 574
    const/4 v6, 0x0

    .line 575
    invoke-virtual {v11, v6, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v9

    .line 579
    rem-int/lit8 v6, v2, 0x4

    .line 580
    .line 581
    rsub-int/lit8 v6, v6, 0x4

    .line 582
    .line 583
    move/from16 v11, v17

    .line 584
    .line 585
    if-eq v6, v11, :cond_10

    .line 586
    .line 587
    const/4 v15, 0x0

    .line 588
    :goto_a
    if-ge v15, v6, :cond_10

    .line 589
    .line 590
    invoke-static {v9, v14}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v9

    .line 594
    add-int/lit8 v15, v15, 0x1

    .line 595
    .line 596
    goto :goto_a

    .line 597
    :cond_f
    move/from16 v11, v17

    .line 598
    .line 599
    const/4 v9, 0x0

    .line 600
    :cond_10
    new-instance v6, Ljava/math/BigInteger;

    .line 601
    .line 602
    const/4 v14, 0x2

    .line 603
    invoke-direct {v6, v9, v14}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    .line 604
    .line 605
    .line 606
    const/16 v9, 0x10

    .line 607
    .line 608
    invoke-virtual {v6, v9}, Ljava/math/BigInteger;->toString(I)Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v6

    .line 612
    invoke-static {v6}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 613
    .line 614
    .line 615
    move-result-object v6

    .line 616
    const-string v9, "tag"

    .line 617
    .line 618
    invoke-virtual {v12, v6, v9}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 619
    .line 620
    .line 621
    invoke-virtual {v12}, Lgk/z;->a()Lgk/y;

    .line 622
    .line 623
    .line 624
    move-result-object v6

    .line 625
    invoke-virtual {v8, v6}, Lgk/e;->a(Lgk/l;)V

    .line 626
    .line 627
    .line 628
    move/from16 v17, v11

    .line 629
    .line 630
    move-object/from16 v9, v19

    .line 631
    .line 632
    move-object/from16 v6, v22

    .line 633
    .line 634
    goto/16 :goto_8

    .line 635
    .line 636
    :cond_11
    move-object/from16 v22, v6

    .line 637
    .line 638
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 639
    .line 640
    invoke-virtual {v8}, Lgk/e;->b()Lgk/d;

    .line 641
    .line 642
    .line 643
    move-result-object v2

    .line 644
    invoke-virtual {v3, v2, v7}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 645
    .line 646
    .line 647
    :goto_b
    invoke-virtual {v3}, Lgk/z;->a()Lgk/y;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    invoke-virtual {v2}, Lgk/y;->toString()Ljava/lang/String;

    .line 652
    .line 653
    .line 654
    move-result-object v2

    .line 655
    sget-object v3, Lkb/E;->a:Lkb/E;

    .line 656
    .line 657
    sget-object v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 658
    .line 659
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 660
    .line 661
    .line 662
    move-result-object v6

    .line 663
    sget-object v8, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 664
    .line 665
    invoke-virtual {v2, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 666
    .line 667
    .line 668
    move-result-object v2

    .line 669
    const-string v8, "getBytes(...)"

    .line 670
    .line 671
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    iput-object v5, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->e:Ljava/lang/Object;

    .line 675
    .line 676
    iput-object v13, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->a:Ljava/util/HashMap;

    .line 677
    .line 678
    iput-object v1, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->b:Ljava/util/HashMap;

    .line 679
    .line 680
    iput-object v3, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->c:Lkb/E;

    .line 681
    .line 682
    move/from16 v8, v16

    .line 683
    .line 684
    iput v8, v0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$g;->d:I

    .line 685
    .line 686
    invoke-interface {v6, v2, v0}, Lw9/a;->r([BLgi/c;)Ljava/lang/Object;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    if-ne v0, v4, :cond_12

    .line 691
    .line 692
    return-object v4

    .line 693
    :cond_12
    move-object v2, v1

    .line 694
    move-object v1, v3

    .line 695
    move-object v4, v13

    .line 696
    :goto_c
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;

    .line 697
    .line 698
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 699
    .line 700
    .line 701
    if-nez v0, :cond_13

    .line 702
    .line 703
    new-instance v0, Lcom/apple/android/music/model/SocialContactsResponse;

    .line 704
    .line 705
    invoke-direct {v0}, Lcom/apple/android/music/model/SocialContactsResponse;-><init>()V

    .line 706
    .line 707
    .line 708
    goto/16 :goto_f

    .line 709
    .line 710
    :cond_13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;->getResults()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;

    .line 711
    .line 712
    .line 713
    move-result-object v1

    .line 714
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 715
    .line 716
    const/16 v6, 0xa

    .line 717
    .line 718
    if-eqz v1, :cond_14

    .line 719
    .line 720
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->getFriendsToFollow()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 721
    .line 722
    .line 723
    move-result-object v1

    .line 724
    if-eqz v1, :cond_14

    .line 725
    .line 726
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->getFriends()Ljava/util/List;

    .line 727
    .line 728
    .line 729
    move-result-object v1

    .line 730
    if-eqz v1, :cond_14

    .line 731
    .line 732
    check-cast v1, Ljava/lang/Iterable;

    .line 733
    .line 734
    new-instance v8, Ljava/util/ArrayList;

    .line 735
    .line 736
    invoke-static {v1, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 737
    .line 738
    .line 739
    move-result v9

    .line 740
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 741
    .line 742
    .line 743
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 748
    .line 749
    .line 750
    move-result v9

    .line 751
    if-eqz v9, :cond_15

    .line 752
    .line 753
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    move-result-object v9

    .line 757
    check-cast v9, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;

    .line 758
    .line 759
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;->getContactId()Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    move-result-object v10

    .line 763
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;->getPayload()Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v9

    .line 767
    invoke-static {v10, v9}, Lkb/E;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 768
    .line 769
    .line 770
    move-result-object v9

    .line 771
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 772
    .line 773
    .line 774
    goto :goto_d

    .line 775
    :cond_14
    move-object v8, v3

    .line 776
    :cond_15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;->getResults()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    if-eqz v0, :cond_16

    .line 781
    .line 782
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;->getContactsToInvite()Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;

    .line 783
    .line 784
    .line 785
    move-result-object v0

    .line 786
    if-eqz v0, :cond_16

    .line 787
    .line 788
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactGroup;->getContacts()Ljava/util/List;

    .line 789
    .line 790
    .line 791
    move-result-object v0

    .line 792
    if-eqz v0, :cond_16

    .line 793
    .line 794
    check-cast v0, Ljava/lang/Iterable;

    .line 795
    .line 796
    new-instance v3, Ljava/util/ArrayList;

    .line 797
    .line 798
    invoke-static {v0, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 799
    .line 800
    .line 801
    move-result v1

    .line 802
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 803
    .line 804
    .line 805
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 806
    .line 807
    .line 808
    move-result-object v0

    .line 809
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 810
    .line 811
    .line 812
    move-result v1

    .line 813
    if-eqz v1, :cond_16

    .line 814
    .line 815
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 816
    .line 817
    .line 818
    move-result-object v1

    .line 819
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;

    .line 820
    .line 821
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;->getContactId()Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v6

    .line 825
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$ContactEntry;->getPayload()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v1

    .line 829
    invoke-static {v6, v1}, Lkb/E;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 830
    .line 831
    .line 832
    move-result-object v1

    .line 833
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 834
    .line 835
    .line 836
    goto :goto_e

    .line 837
    :cond_16
    new-instance v0, Lkotlin/Pair;

    .line 838
    .line 839
    const-string v1, "friends"

    .line 840
    .line 841
    invoke-direct {v0, v1, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 842
    .line 843
    .line 844
    invoke-static {v0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    new-instance v1, Lkotlin/Pair;

    .line 849
    .line 850
    const-string v6, "friendsToFollow"

    .line 851
    .line 852
    invoke-direct {v1, v6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 853
    .line 854
    .line 855
    new-instance v0, Lkotlin/Pair;

    .line 856
    .line 857
    invoke-direct {v0, v7, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 858
    .line 859
    .line 860
    invoke-static {v0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    new-instance v3, Lkotlin/Pair;

    .line 865
    .line 866
    const-string v6, "contactsToInvite"

    .line 867
    .line 868
    invoke-direct {v3, v6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 869
    .line 870
    .line 871
    filled-new-array {v1, v3}, [Lkotlin/Pair;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 876
    .line 877
    .line 878
    move-result-object v0

    .line 879
    sget-object v1, Lkb/E;->b:Lcom/google/gson/Gson;

    .line 880
    .line 881
    invoke-virtual {v1, v0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    move-result-object v0

    .line 885
    const-class v3, Lcom/apple/android/music/model/SocialContactsResponse;

    .line 886
    .line 887
    invoke-virtual {v1, v0, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v0

    .line 891
    const-string v1, "fromJson(...)"

    .line 892
    .line 893
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    check-cast v0, Lcom/apple/android/music/model/SocialContactsResponse;

    .line 897
    .line 898
    :goto_f
    invoke-static/range {v22 .. v22}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->access$getSocialHelper$p(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;)LXa/c;

    .line 899
    .line 900
    .line 901
    move-result-object v1

    .line 902
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 903
    .line 904
    .line 905
    if-eqz v2, :cond_17

    .line 906
    .line 907
    invoke-virtual {v0}, Lcom/apple/android/music/model/SocialContactsResponse;->getContactsToFollow()Ljava/util/List;

    .line 908
    .line 909
    .line 910
    move-result-object v1

    .line 911
    const/4 v6, 0x0

    .line 912
    invoke-static {v4, v2, v1, v6}, LXa/c;->d(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Z)Ljava/util/ArrayList;

    .line 913
    .line 914
    .line 915
    move-result-object v1

    .line 916
    invoke-virtual {v0}, Lcom/apple/android/music/model/SocialContactsResponse;->getContactsToInvite()Ljava/util/List;

    .line 917
    .line 918
    .line 919
    move-result-object v0

    .line 920
    const/4 v8, 0x1

    .line 921
    invoke-static {v4, v2, v0, v8}, LXa/c;->d(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Z)Ljava/util/ArrayList;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    goto :goto_10

    .line 926
    :cond_17
    const/4 v0, 0x0

    .line 927
    const/4 v1, 0x0

    .line 928
    :goto_10
    new-instance v2, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 929
    .line 930
    invoke-direct {v2, v1, v0}, Lcom/apple/android/music/model/social/ContactsPageData;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 931
    .line 932
    .line 933
    move-object v0, v2

    .line 934
    move-object/from16 v2, v22

    .line 935
    .line 936
    const/4 v1, 0x0

    .line 937
    goto :goto_11

    .line 938
    :cond_18
    move-object/from16 v22, v6

    .line 939
    .line 940
    new-instance v0, Lcom/apple/android/music/model/social/ContactsPageData;

    .line 941
    .line 942
    const/4 v1, 0x0

    .line 943
    invoke-direct {v0, v1, v1}, Lcom/apple/android/music/model/social/ContactsPageData;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 944
    .line 945
    .line 946
    move-object/from16 v2, v22

    .line 947
    .line 948
    :goto_11
    invoke-virtual {v2, v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->setContactsPageData(Lcom/apple/android/music/model/social/ContactsPageData;)V

    .line 949
    .line 950
    .line 951
    const-string v3, "<this>"

    .line 952
    .line 953
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 954
    .line 955
    .line 956
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->access$get_contactsList$p(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 957
    .line 958
    .line 959
    move-result-object v2

    .line 960
    new-instance v3, Lcom/apple/android/music/common/T0;

    .line 961
    .line 962
    sget-object v4, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 963
    .line 964
    invoke-direct {v3, v4, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v2, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 968
    .line 969
    .line 970
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 971
    .line 972
    return-object v0
.end method
