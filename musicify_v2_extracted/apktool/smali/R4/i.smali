.class public final synthetic LR4/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LR4/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR4/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LR4/i;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LR4/i;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/lang/String;

    .line 10
    .line 11
    const-string p0, "it"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Lcom/apple/android/music/widget/charts/a;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/widget/charts/a;->g1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->onSearchQueryChange(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 29
    .line 30
    check-cast p1, Ljava/lang/Throwable;

    .line 31
    .line 32
    invoke-static {v1, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->g(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    const-string p0, "entity"

    .line 40
    .line 41
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast v1, Lla/d;

    .line 45
    .line 46
    iget-object p0, v1, Lla/d;->k:LK/F;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, LK/F;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_2
    check-cast v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 55
    .line 56
    check-cast p1, Ljava/lang/Throwable;

    .line 57
    .line 58
    invoke-static {v1, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->a(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_3
    check-cast p1, Lz0/S;

    .line 64
    .line 65
    const-string p0, "$this$DisposableEffect"

    .line 66
    .line 67
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    check-cast v1, Landroid/view/View;

    .line 71
    .line 72
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    instance-of p1, p0, LS1/I;

    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    if-eqz p1, :cond_0

    .line 80
    .line 81
    check-cast p0, LS1/I;

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    move-object p0, v0

    .line 85
    :goto_0
    if-eqz p0, :cond_1

    .line 86
    .line 87
    invoke-interface {p0}, LS1/I;->getWindow()Landroid/view/Window;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    move-object p0, v0

    .line 93
    :goto_1
    if-eqz p0, :cond_2

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-eqz p1, :cond_2

    .line 100
    .line 101
    iget p1, p1, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    .line 102
    .line 103
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    :cond_2
    if-eqz p0, :cond_3

    .line 108
    .line 109
    const/16 p1, 0x30

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 112
    .line 113
    .line 114
    :cond_3
    new-instance p1, Lcom/apple/android/music/ui/modal/K0;

    .line 115
    .line 116
    invoke-direct {p1, v0, p0}, Lcom/apple/android/music/ui/modal/K0;-><init>(Ljava/lang/Integer;Landroid/view/Window;)V

    .line 117
    .line 118
    .line 119
    return-object p1

    .line 120
    :pswitch_4
    check-cast p1, Ldb/g;

    .line 121
    .line 122
    const-string p0, "person"

    .line 123
    .line 124
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->c:I

    .line 128
    .line 129
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->toggleFollow(Ldb/g;)V

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_5
    check-cast p1, LG7/a$a;

    .line 142
    .line 143
    iget-object p0, p1, LG7/a$a;->a:Ljava/lang/String;

    .line 144
    .line 145
    new-instance p0, Lcom/google/gson/Gson;

    .line 146
    .line 147
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 148
    .line 149
    .line 150
    iget-object p1, p1, LG7/a$a;->b:Ljava/lang/String;

    .line 151
    .line 152
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 153
    .line 154
    invoke-virtual {p0, p1, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->getCustomizedThankYouPageURL()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    if-eqz p0, :cond_4

    .line 165
    .line 166
    check-cast v1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 167
    .line 168
    invoke-virtual {v1}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->postRedeemCodeDetails()V

    .line 173
    .line 174
    .line 175
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :pswitch_6
    check-cast v1, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 179
    .line 180
    check-cast p1, Ljava/lang/Integer;

    .line 181
    .line 182
    invoke-static {v1, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->c(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    return-object p0

    .line 187
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 190
    .line 191
    .line 192
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 193
    .line 194
    check-cast v1, Lz0/t0;

    .line 195
    .line 196
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0

    .line 202
    :pswitch_8
    check-cast p1, Ljava/lang/Throwable;

    .line 203
    .line 204
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 205
    .line 206
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 207
    .line 208
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->onBackPressed()Z

    .line 209
    .line 210
    .line 211
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object p0

    .line 214
    :pswitch_9
    check-cast v1, Ljava/lang/String;

    .line 215
    .line 216
    check-cast p1, Lo5/a;

    .line 217
    .line 218
    const-string p0, "_connection"

    .line 219
    .line 220
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const-string p0, "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?"

    .line 224
    .line 225
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    :try_start_0
    invoke-interface {p0, v0, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 233
    .line 234
    .line 235
    invoke-static {p1}, LD0/n;->g(Lo5/a;)I

    .line 236
    .line 237
    .line 238
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 239
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 240
    .line 241
    .line 242
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    return-object p0

    .line 247
    :catchall_0
    move-exception p1

    .line 248
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 249
    .line 250
    .line 251
    throw p1

    .line 252
    :pswitch_a
    check-cast p1, LO1/c;

    .line 253
    .line 254
    const-string p0, "$this$offset"

    .line 255
    .line 256
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    check-cast v1, LO/p;

    .line 260
    .line 261
    invoke-virtual {v1}, LO/p;->e()F

    .line 262
    .line 263
    .line 264
    move-result p0

    .line 265
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 266
    .line 267
    .line 268
    move-result p0

    .line 269
    int-to-long p0, p0

    .line 270
    const/16 v0, 0x20

    .line 271
    .line 272
    shl-long/2addr p0, v0

    .line 273
    const/4 v0, 0x0

    .line 274
    int-to-long v0, v0

    .line 275
    const-wide v2, 0xffffffffL

    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    and-long/2addr v0, v2

    .line 281
    or-long/2addr p0, v0

    .line 282
    new-instance v0, LO1/j;

    .line 283
    .line 284
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 285
    .line 286
    .line 287
    return-object v0

    .line 288
    :pswitch_b
    check-cast p1, Ljava/lang/Boolean;

    .line 289
    .line 290
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 291
    .line 292
    .line 293
    check-cast v1, Lcom/apple/android/music/settings2/model/b$b;

    .line 294
    .line 295
    check-cast v1, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 296
    .line 297
    iget-object p0, v1, Lcom/apple/android/music/settings2/model/b$b$e;->f:Loi/l;

    .line 298
    .line 299
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 303
    .line 304
    return-object p0

    .line 305
    :pswitch_c
    check-cast p1, LO4/G;

    .line 306
    .line 307
    const-string p0, "destination"

    .line 308
    .line 309
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    check-cast v1, LR4/m;

    .line 313
    .line 314
    iget-object p0, v1, LR4/m;->l:Ljava/util/LinkedHashMap;

    .line 315
    .line 316
    iget-object p1, p1, LO4/G;->b:LR4/o;

    .line 317
    .line 318
    iget p1, p1, LR4/o;->e:I

    .line 319
    .line 320
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result p0

    .line 328
    xor-int/2addr p0, v0

    .line 329
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    return-object p0

    .line 334
    nop

    .line 335
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
