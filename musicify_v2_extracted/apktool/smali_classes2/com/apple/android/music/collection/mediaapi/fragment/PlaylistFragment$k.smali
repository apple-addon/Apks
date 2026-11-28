.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->H1(Lcom/apple/android/music/collection/mediaapi/viewmodel/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k$a;
    }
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
    c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$onCollabUpsell$1"
    f = "PlaylistFragment.kt"
    l = {
        0x9b7,
        0x9b7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

.field public final synthetic d:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/f;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/f;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->a:I

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v3, :cond_2

    .line 9
    .line 10
    if-eq v3, v4, :cond_1

    .line 11
    .line 12
    if-ne v3, v1, :cond_0

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, LNj/G;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v3, LNj/G;

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, LNj/G;

    .line 44
    .line 45
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->b:Ljava/lang/Object;

    .line 46
    .line 47
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->a:I

    .line 48
    .line 49
    invoke-static {p0}, Lja/T0;->f(Lgi/i;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-ne v3, v2, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    move-object v12, v3

    .line 57
    move-object v3, p1

    .line 58
    move-object p1, v12

    .line 59
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_6

    .line 66
    .line 67
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->b:Ljava/lang/Object;

    .line 68
    .line 69
    iput v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->a:I

    .line 70
    .line 71
    invoke-static {p0}, Lja/T0;->g(Lgi/c;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v2, :cond_4

    .line 76
    .line 77
    :goto_1
    return-object v2

    .line 78
    :cond_4
    move-object v2, v3

    .line 79
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    move-object v3, v2

    .line 88
    goto :goto_3

    .line 89
    :cond_5
    const/4 p1, 0x0

    .line 90
    goto :goto_4

    .line 91
    :cond_6
    :goto_3
    move-object v2, v3

    .line 92
    move p1, v4

    .line 93
    :goto_4
    new-instance v3, Landroid/os/Bundle;

    .line 94
    .line 95
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 96
    .line 97
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-direct {v3, v6}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    const/4 v7, 0x0

    .line 113
    if-eqz v6, :cond_7

    .line 114
    .line 115
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    goto :goto_5

    .line 120
    :cond_7
    move-object v6, v7

    .line 121
    :goto_5
    const-string v8, "titleOfPage"

    .line 122
    .line 123
    invoke-virtual {v3, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 127
    .line 128
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    const-string v8, "collab_upsell_type"

    .line 133
    .line 134
    invoke-virtual {v3, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    const-string v8, "collab_url"

    .line 146
    .line 147
    invoke-virtual {v3, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    if-eqz v6, :cond_8

    .line 159
    .line 160
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    goto :goto_6

    .line 165
    :cond_8
    move-object v6, v7

    .line 166
    :goto_6
    const-string v8, "adamId"

    .line 167
    .line 168
    invoke-virtual {v3, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    if-eqz v6, :cond_9

    .line 180
    .line 181
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    if-eqz v6, :cond_9

    .line 186
    .line 187
    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    .line 188
    .line 189
    .line 190
    move-result-wide v8

    .line 191
    const-string v6, "medialibrary_pid"

    .line 192
    .line 193
    invoke-virtual {v3, v6, v8, v9}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 194
    .line 195
    .line 196
    :cond_9
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    if-eqz v6, :cond_a

    .line 205
    .line 206
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    goto :goto_7

    .line 211
    :cond_a
    move-object v6, v7

    .line 212
    :goto_7
    instance-of v8, v6, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 213
    .line 214
    if-eqz v8, :cond_b

    .line 215
    .line 216
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 217
    .line 218
    goto :goto_8

    .line 219
    :cond_b
    move-object v6, v7

    .line 220
    :goto_8
    const-wide/16 v8, 0x0

    .line 221
    .line 222
    if-eqz v6, :cond_c

    .line 223
    .line 224
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getNonCollaborativeTracksCount()J

    .line 225
    .line 226
    .line 227
    move-result-wide v10

    .line 228
    goto :goto_9

    .line 229
    :cond_c
    move-wide v10, v8

    .line 230
    :goto_9
    const-string v6, "non_collabortive_track_count"

    .line 231
    .line 232
    invoke-virtual {v3, v6, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 233
    .line 234
    .line 235
    const-string v6, "social_profile_onboard"

    .line 236
    .line 237
    invoke-virtual {v3, v6, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 238
    .line 239
    .line 240
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k$a;->a:[I

    .line 241
    .line 242
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    aget p1, p1, v6

    .line 247
    .line 248
    if-eq p1, v4, :cond_13

    .line 249
    .line 250
    if-eq p1, v1, :cond_12

    .line 251
    .line 252
    const/4 v4, 0x3

    .line 253
    if-eq p1, v4, :cond_12

    .line 254
    .line 255
    if-ne p1, v0, :cond_11

    .line 256
    .line 257
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    if-eqz p1, :cond_d

    .line 266
    .line 267
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    goto :goto_a

    .line 272
    :cond_d
    move-object p1, v7

    .line 273
    :goto_a
    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 274
    .line 275
    if-eqz v4, :cond_e

    .line 276
    .line 277
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 278
    .line 279
    goto :goto_b

    .line 280
    :cond_e
    move-object p1, v7

    .line 281
    :goto_b
    if-eqz p1, :cond_f

    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getNonCollaborativeTracksCount()J

    .line 284
    .line 285
    .line 286
    move-result-wide v10

    .line 287
    goto :goto_c

    .line 288
    :cond_f
    move-wide v10, v8

    .line 289
    :goto_c
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 290
    .line 291
    cmp-long p1, v10, v8

    .line 292
    .line 293
    if-lez p1, :cond_10

    .line 294
    .line 295
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 296
    .line 297
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 298
    .line 299
    .line 300
    const v3, 0x7f140345

    .line 301
    .line 302
    .line 303
    invoke-virtual {v5, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    iput-object v3, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 308
    .line 309
    const v3, 0x7f140343

    .line 310
    .line 311
    .line 312
    invoke-virtual {v5, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    iput-object v3, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 317
    .line 318
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 319
    .line 320
    const v4, 0x7f140295

    .line 321
    .line 322
    .line 323
    invoke-virtual {v5, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    invoke-direct {v3, v4, v7}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 328
    .line 329
    .line 330
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 331
    .line 332
    const v6, 0x7f140275

    .line 333
    .line 334
    .line 335
    invoke-virtual {v5, v6}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    new-instance v8, LD9/h;

    .line 340
    .line 341
    invoke-direct {v8, v5, v1}, LD9/h;-><init>(Ljava/lang/Object;I)V

    .line 342
    .line 343
    .line 344
    invoke-direct {v4, v6, v8}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 345
    .line 346
    .line 347
    filled-new-array {v3, v4}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-static {v1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    iput-object v1, p1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 356
    .line 357
    invoke-virtual {v5, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 358
    .line 359
    .line 360
    goto :goto_d

    .line 361
    :cond_10
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;

    .line 362
    .line 363
    invoke-direct {v7}, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;-><init>()V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v7, v3}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 367
    .line 368
    .line 369
    goto :goto_d

    .line 370
    :cond_11
    new-instance p0, Lai/n;

    .line 371
    .line 372
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 373
    .line 374
    .line 375
    throw p0

    .line 376
    :cond_12
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/JoinCollabUpsellFragment;

    .line 377
    .line 378
    invoke-direct {v7}, Lcom/apple/android/music/collection/mediaapi/fragment/JoinCollabUpsellFragment;-><init>()V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v7, v3}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 382
    .line 383
    .line 384
    goto :goto_d

    .line 385
    :cond_13
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;

    .line 386
    .line 387
    invoke-direct {v7}, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;-><init>()V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v7, v3}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 391
    .line 392
    .line 393
    :goto_d
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 394
    .line 395
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    if-nez v7, :cond_14

    .line 402
    .line 403
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 404
    .line 405
    return-object p0

    .line 406
    :cond_14
    invoke-static {v2}, LNj/H;->f(LNj/G;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 410
    .line 411
    .line 412
    move-result-object p1

    .line 413
    new-instance v1, Ljava/lang/StringBuilder;

    .line 414
    .line 415
    const-string v2, "JoinSocialSessionFragment_collab_"

    .line 416
    .line 417
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object p0

    .line 427
    invoke-virtual {v7, p1, p0}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 431
    .line 432
    .line 433
    move-result-object p0

    .line 434
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object p0

    .line 438
    if-eqz p0, :cond_17

    .line 439
    .line 440
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 441
    .line 442
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 443
    .line 444
    .line 445
    move-result-object p1

    .line 446
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 451
    .line 452
    .line 453
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 454
    .line 455
    .line 456
    move-result-object p0

    .line 457
    invoke-virtual {p0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    invoke-virtual {p0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 470
    .line 471
    .line 472
    check-cast p1, Ljava/lang/Iterable;

    .line 473
    .line 474
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 475
    .line 476
    .line 477
    move-result-object p1

    .line 478
    :cond_15
    :goto_e
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 479
    .line 480
    .line 481
    move-result v2

    .line 482
    if-eqz v2, :cond_16

    .line 483
    .line 484
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v2

    .line 488
    check-cast v2, Ljava/lang/String;

    .line 489
    .line 490
    const-string v3, "a"

    .line 491
    .line 492
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v3

    .line 496
    if-nez v3, :cond_15

    .line 497
    .line 498
    invoke-virtual {p0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    invoke-virtual {p0, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v3

    .line 505
    invoke-virtual {v1, v2, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 506
    .line 507
    .line 508
    goto :goto_e

    .line 509
    :cond_16
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 510
    .line 511
    .line 512
    move-result-object p0

    .line 513
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object p0

    .line 517
    const-string p1, "toString(...)"

    .line 518
    .line 519
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 523
    .line 524
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 525
    .line 526
    .line 527
    move-result-object p1

    .line 528
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setUrl(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 532
    .line 533
    .line 534
    move-result-object p1

    .line 535
    if-eqz p1, :cond_17

    .line 536
    .line 537
    const-string v1, "url"

    .line 538
    .line 539
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    :cond_17
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 543
    .line 544
    .line 545
    move-result-object p0

    .line 546
    sget-object p1, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 547
    .line 548
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 549
    .line 550
    .line 551
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getKEY_UPSELL_API_RESULT$cp()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object p1

    .line 555
    new-instance v1, LC2/e;

    .line 556
    .line 557
    invoke-direct {v1, v5, v0}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {p0, p1, v5, v1}, Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V

    .line 561
    .line 562
    .line 563
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 564
    .line 565
    return-object p0
.end method
