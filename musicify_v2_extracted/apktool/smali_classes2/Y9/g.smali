.class public final synthetic LY9/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LY9/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LY9/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LY9/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LY9/g;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LY9/g;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LY9/g;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LU/E;

    .line 13
    .line 14
    const-string p0, "$this$LazyColumn"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, Lk8/Z;

    .line 20
    .line 21
    check-cast v3, Lz0/t0;

    .line 22
    .line 23
    check-cast v2, Lw0/p1;

    .line 24
    .line 25
    invoke-direct {p0, v3, v2}, Lk8/Z;-><init>(Lz0/t0;Lw0/p1;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, LH0/h;

    .line 29
    .line 30
    const v3, 0x58f97441

    .line 31
    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    invoke-direct {v0, v3, p0, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x3

    .line 38
    invoke-static {p1, v1, v0, p0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lk8/a0;

    .line 42
    .line 43
    invoke-direct {v0, v2}, Lk8/a0;-><init>(Lw0/p1;)V

    .line 44
    .line 45
    .line 46
    new-instance v2, LH0/h;

    .line 47
    .line 48
    const v3, 0x3d63b0f8

    .line 49
    .line 50
    .line 51
    invoke-direct {v2, v3, v0, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1, v1, v2, p0}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_0
    check-cast p1, Ldb/c;

    .line 61
    .line 62
    const-string p0, "request"

    .line 63
    .line 64
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    check-cast v3, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 68
    .line 69
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast v2, Lz0/t0;

    .line 74
    .line 75
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Landroid/net/Uri;

    .line 80
    .line 81
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->saveEditProfile(Ldb/c;Landroid/net/Uri;)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_1
    check-cast p1, Ljava/lang/String;

    .line 88
    .line 89
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 90
    .line 91
    const-string p0, "MORE_EMOJIS_ICON"

    .line 92
    .line 93
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    check-cast v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 98
    .line 99
    check-cast v2, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 100
    .line 101
    if-eqz p0, :cond_1

    .line 102
    .line 103
    iget-object p0, v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->r0:Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 104
    .line 105
    if-eqz p0, :cond_0

    .line 106
    .line 107
    iput-object v1, p0, Lcom/apple/android/music/common/views/EmojiKeyboard;->c:Lcom/apple/android/music/player/fragment/A0;

    .line 108
    .line 109
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-string v0, "getChildFragmentManager(...)"

    .line 118
    .line 119
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->showEmojiKeyboard(Landroidx/fragment/app/G;)Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    new-instance p1, Lcom/apple/android/music/player/fragment/A0;

    .line 127
    .line 128
    invoke-direct {p1, v3}, Lcom/apple/android/music/player/fragment/A0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 129
    .line 130
    .line 131
    iput-object p1, p0, Lcom/apple/android/music/common/views/EmojiKeyboard;->c:Lcom/apple/android/music/player/fragment/A0;

    .line 132
    .line 133
    iput-object p0, v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->r0:Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 134
    .line 135
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    new-instance v0, Lcom/apple/android/music/library2/j;

    .line 144
    .line 145
    invoke-direct {v0, v3, v2}, Lcom/apple/android/music/library2/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    const-string v1, "result_emojikeyboard"

    .line 149
    .line 150
    invoke-virtual {p0, v1, p1, v0}, Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_1
    invoke-virtual {v3, v2, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->W1(Lcom/apple/android/music/player/viewmodel/EmojiBar;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0

    .line 160
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 161
    .line 162
    check-cast v2, Landroidx/lifecycle/d0;

    .line 163
    .line 164
    invoke-virtual {v2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    check-cast p0, Ljava/lang/Integer;

    .line 179
    .line 180
    if-eqz p0, :cond_2

    .line 181
    .line 182
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    goto :goto_1

    .line 187
    :cond_2
    move p0, v0

    .line 188
    :goto_1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    add-int/2addr p1, p0

    .line 196
    invoke-virtual {v2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 201
    .line 202
    invoke-virtual {p0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    check-cast p0, Ljava/lang/Integer;

    .line 211
    .line 212
    if-eqz p0, :cond_3

    .line 213
    .line 214
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    :cond_3
    add-int/2addr p1, v0

    .line 219
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    check-cast v3, Landroidx/lifecycle/MediatorLiveData;

    .line 224
    .line 225
    invoke-static {v3, p0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 229
    .line 230
    return-object p0

    .line 231
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 232
    .line 233
    if-nez p1, :cond_4

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 237
    .line 238
    .line 239
    move-result p0

    .line 240
    const/16 p1, 0x8

    .line 241
    .line 242
    if-ne p0, p1, :cond_6

    .line 243
    .line 244
    check-cast v3, Lcom/apple/android/music/common/I;

    .line 245
    .line 246
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    if-eqz p0, :cond_5

    .line 251
    .line 252
    const-string p1, "position"

    .line 253
    .line 254
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 255
    .line 256
    .line 257
    move-result p0

    .line 258
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 266
    .line 267
    .line 268
    move-result p0

    .line 269
    check-cast v2, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;

    .line 270
    .line 271
    invoke-virtual {v3, p0, v2}, Lcom/apple/android/music/common/I;->e1(ILcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;)V

    .line 272
    .line 273
    .line 274
    :cond_6
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 275
    .line 276
    return-object p0

    .line 277
    :pswitch_4
    check-cast p1, Ljava/lang/String;

    .line 278
    .line 279
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 280
    .line 281
    if-eqz p1, :cond_8

    .line 282
    .line 283
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 284
    .line 285
    .line 286
    move-result p0

    .line 287
    if-nez p0, :cond_7

    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_7
    const-string p0, "\""

    .line 291
    .line 292
    invoke-static {p1, p0, v0}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 293
    .line 294
    .line 295
    move-result p0

    .line 296
    if-eqz p0, :cond_8

    .line 297
    .line 298
    check-cast v3, Lq8/q4;

    .line 299
    .line 300
    new-instance p0, LJ4/u1;

    .line 301
    .line 302
    check-cast v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 303
    .line 304
    invoke-direct {p0, v2, v3, p1}, LJ4/u1;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lq8/q4;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    iget-object p1, v3, Lq8/q4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 308
    .line 309
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 310
    .line 311
    .line 312
    :cond_8
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 313
    .line 314
    return-object p0

    .line 315
    :pswitch_5
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 316
    .line 317
    const-string p0, "listener"

    .line 318
    .line 319
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    check-cast v3, LY9/f;

    .line 323
    .line 324
    check-cast v2, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 325
    .line 326
    invoke-interface {p1, v3, v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V

    .line 327
    .line 328
    .line 329
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 330
    .line 331
    return-object p0

    .line 332
    nop

    .line 333
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
