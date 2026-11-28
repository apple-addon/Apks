.class public final synthetic LF7/m;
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
    iput p2, p0, LF7/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/m;->b:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LF7/m;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LF7/m;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lz0/q0;

    .line 10
    .line 11
    invoke-interface {v1}, Lz0/q0;->a()F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :pswitch_0
    check-cast v1, Lp0/p0;

    .line 21
    .line 22
    iget-object p0, v1, Lp0/p0;->g:Loi/a;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_1
    check-cast v1, Lob/b;

    .line 33
    .line 34
    iget-object p0, v1, Lob/b;->a:Lcom/apple/android/music/foothill/impl/b;

    .line 35
    .line 36
    sget-object p0, LS8/e;->Daemon:LS8/e;

    .line 37
    .line 38
    const-string v0, "type"

    .line 39
    .line 40
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Lorg/bytedeco/javacpp/IntPointer;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    filled-new-array {v1}, [I

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-direct {v0, v2}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 51
    .line 52
    .line 53
    new-instance v2, Lorg/bytedeco/javacpp/IntPointer;

    .line 54
    .line 55
    filled-new-array {v1}, [I

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 60
    .line 61
    .line 62
    new-instance v3, Lorg/bytedeco/javacpp/IntPointer;

    .line 63
    .line 64
    filled-new-array {v1}, [I

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {v3, v1}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 69
    .line 70
    .line 71
    sget-object v1, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 72
    .line 73
    invoke-virtual {p0}, LS8/e;->a()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-virtual {v1, p0, v0, v2, v3}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIGetVersion(ILorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    invoke-static {p0}, LH1/a;->n(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 91
    .line 92
    .line 93
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :pswitch_2
    check-cast v1, Lo0/q;

    .line 97
    .line 98
    iput-object v0, v1, Lo0/q;->b0:Lo0/q$a;

    .line 99
    .line 100
    invoke-static {v1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 105
    .line 106
    .line 107
    invoke-static {v1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 112
    .line 113
    .line 114
    invoke-static {v1}, Lo1/s;->a(Lo1/r;)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 118
    .line 119
    return-object p0

    .line 120
    :pswitch_3
    check-cast v1, Lla/d;

    .line 121
    .line 122
    iget-object p0, v1, Lla/d;->l:LO/l;

    .line 123
    .line 124
    invoke-virtual {p0}, LO/l;->invoke()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0

    .line 130
    :pswitch_4
    sget p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->g:I

    .line 131
    .line 132
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 133
    .line 134
    const v0, 0x7f0a09c7

    .line 135
    .line 136
    .line 137
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 138
    .line 139
    .line 140
    check-cast v1, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 141
    .line 142
    invoke-virtual {v1, p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 143
    .line 144
    .line 145
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0

    .line 148
    :pswitch_5
    check-cast v1, Loi/a;

    .line 149
    .line 150
    invoke-static {v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;->j(Loi/a;)Lkotlin/Unit;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    return-object p0

    .line 155
    :pswitch_6
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 156
    .line 157
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 158
    .line 159
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    const/4 v4, 0x0

    .line 164
    const/16 v7, 0xe

    .line 165
    .line 166
    const v3, 0x7f0a0a07

    .line 167
    .line 168
    .line 169
    const/4 v5, 0x0

    .line 170
    const/4 v6, 0x0

    .line 171
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 172
    .line 173
    .line 174
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0

    .line 177
    :pswitch_7
    sget p0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->b:I

    .line 178
    .line 179
    check-cast v1, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;

    .line 180
    .line 181
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    const/4 v0, 0x0

    .line 186
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->setEditMode(Z)V

    .line 187
    .line 188
    .line 189
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :pswitch_8
    check-cast v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 193
    .line 194
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->r(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lkotlin/Unit;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :pswitch_9
    check-cast v1, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;

    .line 200
    .line 201
    invoke-static {v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;->c(Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;)Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    return-object p0

    .line 206
    :pswitch_a
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 207
    .line 208
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 209
    .line 210
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->I1()V

    .line 211
    .line 212
    .line 213
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object p0

    .line 216
    :pswitch_b
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 217
    .line 218
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 219
    .line 220
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getFirstTrackArtwork()Lz0/t0;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    check-cast p0, Ljava/lang/String;

    .line 233
    .line 234
    return-object p0

    .line 235
    :pswitch_c
    check-cast v1, Ldb/b;

    .line 236
    .line 237
    iget-object p0, v1, Ldb/b;->b:Ljava/lang/String;

    .line 238
    .line 239
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    return-object p0

    .line 244
    :pswitch_d
    check-cast v1, Loi/l;

    .line 245
    .line 246
    if-eqz v1, :cond_1

    .line 247
    .line 248
    sget-object p0, LSb/P1;->Start:LSb/P1;

    .line 249
    .line 250
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    return-object p0

    .line 256
    :pswitch_e
    check-cast v1, LO/a1;

    .line 257
    .line 258
    iget-object p0, v1, LO/a1;->r0:LT0/I;

    .line 259
    .line 260
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    iget-boolean v1, v1, LO0/i$c;->H:Z

    .line 265
    .line 266
    if-nez v1, :cond_2

    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_2
    invoke-interface {p0}, LT0/I;->H()LT0/G;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    check-cast v1, LT0/H;

    .line 274
    .line 275
    invoke-virtual {v1}, LT0/H;->e()Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    if-nez v2, :cond_3

    .line 280
    .line 281
    goto :goto_0

    .line 282
    :cond_3
    invoke-virtual {v1}, LT0/H;->a()Z

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    if-eqz v1, :cond_4

    .line 287
    .line 288
    check-cast p0, LT0/J;

    .line 289
    .line 290
    invoke-virtual {p0, v0}, LT0/J;->u2(Lm1/A;)LU0/d;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    goto :goto_0

    .line 295
    :cond_4
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-interface {v1}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-interface {v1}, LT0/r;->f()LT0/J;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    if-eqz v1, :cond_5

    .line 308
    .line 309
    invoke-static {p0}, Lo1/k;->f(Lo1/j;)Lo1/d0;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    invoke-virtual {v1, p0}, LT0/J;->u2(Lm1/A;)LU0/d;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    :cond_5
    :goto_0
    return-object v0

    .line 318
    :pswitch_f
    check-cast v1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 319
    .line 320
    invoke-static {v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->m(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/j0;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    return-object p0

    .line 325
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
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
