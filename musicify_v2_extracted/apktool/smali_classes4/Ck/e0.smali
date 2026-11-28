.class public final synthetic LCk/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LCk/e0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/e0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, ""

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    iget-object v4, p0, LCk/e0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LCk/e0;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v4, Loi/l;

    .line 14
    .line 15
    invoke-interface {v4, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_0
    sget p0, Lcom/apple/android/music/radio3/RadioFragment;->c:I

    .line 22
    .line 23
    new-instance p0, Loa/f;

    .line 24
    .line 25
    new-instance v0, LI/Q;

    .line 26
    .line 27
    check-cast v4, Lcom/apple/android/music/radio3/RadioFragment;

    .line 28
    .line 29
    const/16 v1, 0xd

    .line 30
    .line 31
    invoke-direct {v0, v4, v1}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, v0}, Loa/f;-><init>(Loi/a;)V

    .line 35
    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast v4, Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 39
    .line 40
    invoke-static {v4, v3}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_2
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 47
    .line 48
    check-cast v4, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 49
    .line 50
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-nez p0, :cond_0

    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {v4}, Lcom/apple/android/music/profiles2/ArtistFragment;->u1()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-nez v0, :cond_1

    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iget-object v1, v4, Lcom/apple/android/music/profiles2/ArtistFragment;->a:Lai/t;

    .line 69
    .line 70
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lk7/d;

    .line 75
    .line 76
    sget-object v2, Lk7/c;->BUTTON:Lk7/c;

    .line 77
    .line 78
    invoke-interface {v1, p0, v0, v2}, Lk7/d;->e(Landroid/content/Context;Ljava/lang/String;Lk7/c;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    :goto_0
    return-object p0

    .line 84
    :pswitch_3
    check-cast v4, Ll0/b1;

    .line 85
    .line 86
    invoke-virtual {v4}, LO0/i$c;->f2()LNj/G;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    new-instance v0, Ll0/b1$b;

    .line 91
    .line 92
    invoke-direct {v0, v4, v3}, Ll0/b1$b;-><init>(Ll0/b1;Lkotlin/coroutines/Continuation;)V

    .line 93
    .line 94
    .line 95
    const/4 v1, 0x3

    .line 96
    invoke-static {p0, v3, v3, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 97
    .line 98
    .line 99
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_4
    check-cast v4, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 103
    .line 104
    invoke-virtual {v4}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 109
    .line 110
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 111
    .line 112
    const-string v2, "GetGDPRDetailsLink"

    .line 113
    .line 114
    invoke-static {p0, v0, v1, v2, v3}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 115
    .line 116
    .line 117
    new-instance p0, Landroid/content/Intent;

    .line 118
    .line 119
    invoke-virtual {v4}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const-class v1, Lcom/apple/android/music/common/activity/StaticHtmlActivity;

    .line 124
    .line 125
    invoke-direct {p0, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 126
    .line 127
    .line 128
    const v0, 0x7f140002

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const v1, 0x7f140005

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 143
    .line 144
    .line 145
    const-string v0, "startEnterTransition"

    .line 146
    .line 147
    const v1, 0x7f01000c

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 151
    .line 152
    .line 153
    const-string v0, "startExitTransition"

    .line 154
    .line 155
    const v1, 0x7f01000e

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 159
    .line 160
    .line 161
    const-string v0, "finishEnterTransition"

    .line 162
    .line 163
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 164
    .line 165
    .line 166
    const-string v0, "finishExitTransition"

    .line 167
    .line 168
    const v1, 0x7f01000d

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4, p0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V

    .line 175
    .line 176
    .line 177
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :pswitch_5
    check-cast v4, Lz0/t0;

    .line 181
    .line 182
    sget p0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 183
    .line 184
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-interface {v4, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :pswitch_6
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 193
    .line 194
    check-cast v4, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 195
    .line 196
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    sget-object v0, LSa/H;->JINGLE_IP:LSa/H;

    .line 201
    .line 202
    sget-object v1, Lja/B;->a:Lja/B;

    .line 203
    .line 204
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    sget-object v3, Lja/B;->m:LO2/e$a;

    .line 209
    .line 210
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    check-cast v1, Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->showTextInputDialog(LSa/H;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    .line 221
    return-object p0

    .line 222
    :pswitch_7
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 223
    .line 224
    check-cast v4, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 225
    .line 226
    invoke-virtual {v4}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePullToRefreshState(Z)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    if-eqz v2, :cond_2

    .line 242
    .line 243
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 244
    .line 245
    iget-object v3, v2, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 246
    .line 247
    :cond_2
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 251
    .line 252
    if-eq v3, v2, :cond_4

    .line 253
    .line 254
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 255
    .line 256
    if-ne v3, v2, :cond_3

    .line 257
    .line 258
    goto :goto_1

    .line 259
    :cond_3
    move v1, v0

    .line 260
    :cond_4
    :goto_1
    if-eqz p0, :cond_5

    .line 261
    .line 262
    if-eqz v1, :cond_5

    .line 263
    .line 264
    invoke-virtual {v4}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->E1()V

    .line 265
    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_5
    invoke-virtual {v4}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePullToRefreshState(Z)V

    .line 273
    .line 274
    .line 275
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    return-object p0

    .line 278
    :pswitch_8
    check-cast v4, Lb0/T1;

    .line 279
    .line 280
    if-eqz v4, :cond_6

    .line 281
    .line 282
    new-instance p0, LK/k1;

    .line 283
    .line 284
    invoke-direct {p0, v4, v1}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p0}, LK/k1;->invoke()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    check-cast p0, Ljava/lang/Boolean;

    .line 292
    .line 293
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    :cond_6
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    return-object p0

    .line 302
    :pswitch_9
    check-cast v4, Loi/a;

    .line 303
    .line 304
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 308
    .line 309
    return-object p0

    .line 310
    :pswitch_a
    new-instance p0, LQ8/a;

    .line 311
    .line 312
    check-cast v4, LP8/a;

    .line 313
    .line 314
    iget-object v0, v4, LP8/a;->a:Lg7/d;

    .line 315
    .line 316
    iget-object v1, v4, LP8/a;->b:Lee/j;

    .line 317
    .line 318
    invoke-direct {p0, v0, v1}, LQ8/a;-><init>(Lg7/d;Lee/j;)V

    .line 319
    .line 320
    .line 321
    return-object p0

    .line 322
    :pswitch_b
    check-cast v4, LO/p;

    .line 323
    .line 324
    invoke-virtual {v4}, LO/p;->c()LO/Y;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    iget-object v0, v4, LO/p;->i:Lz0/M;

    .line 329
    .line 330
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    new-instance v1, Lkotlin/Pair;

    .line 335
    .line 336
    invoke-direct {v1, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    return-object v1

    .line 340
    :pswitch_c
    check-cast v4, LU/L;

    .line 341
    .line 342
    invoke-virtual {v4}, LU/L;->j()LU/w;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    invoke-interface {p0}, LU/w;->a()LO/D0;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    return-object p0

    .line 351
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
