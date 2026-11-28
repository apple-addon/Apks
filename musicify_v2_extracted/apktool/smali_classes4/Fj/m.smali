.class public final synthetic LFj/m;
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
    iput p2, p0, LFj/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LFj/m;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    const/4 v1, 0x0

    .line 2
    iget-object v2, p0, LFj/m;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LFj/m;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v2, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 10
    .line 11
    invoke-static {v2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->b(Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;)Landroidx/paging/T$d;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :pswitch_0
    check-cast v2, Lz0/U0;

    .line 17
    .line 18
    invoke-virtual {v2}, Lz0/U0;->H()V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_1
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 25
    .line 26
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 27
    .line 28
    invoke-virtual {v2}, LYb/f;->dismissAlertDialog()V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_2
    check-cast v2, Lq5/e;

    .line 35
    .line 36
    iget-object p0, v2, Lq5/e;->b:Ljava/lang/String;

    .line 37
    .line 38
    if-eqz p0, :cond_0

    .line 39
    .line 40
    iget-boolean p0, v2, Lq5/e;->d:Z

    .line 41
    .line 42
    if-eqz p0, :cond_0

    .line 43
    .line 44
    new-instance p0, Ljava/io/File;

    .line 45
    .line 46
    iget-object v0, v2, Lq5/e;->a:Landroid/content/Context;

    .line 47
    .line 48
    const-string v1, "context"

    .line 49
    .line 50
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "getNoBackupFilesDir(...)"

    .line 58
    .line 59
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, v2, Lq5/e;->b:Ljava/lang/String;

    .line 63
    .line 64
    invoke-direct {p0, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v3, Lq5/e$b;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    new-instance v6, Lq5/e$a;

    .line 74
    .line 75
    invoke-direct {v6}, Lq5/e$a;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object v7, v2, Lq5/e;->c:Lp5/c$a;

    .line 79
    .line 80
    iget-boolean v8, v2, Lq5/e;->e:Z

    .line 81
    .line 82
    iget-object v4, v2, Lq5/e;->a:Landroid/content/Context;

    .line 83
    .line 84
    invoke-direct/range {v3 .. v8}, Lq5/e$b;-><init>(Landroid/content/Context;Ljava/lang/String;Lq5/e$a;Lp5/c$a;Z)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    new-instance v4, Lq5/e$b;

    .line 89
    .line 90
    new-instance v7, Lq5/e$a;

    .line 91
    .line 92
    invoke-direct {v7}, Lq5/e$a;-><init>()V

    .line 93
    .line 94
    .line 95
    iget-object v6, v2, Lq5/e;->b:Ljava/lang/String;

    .line 96
    .line 97
    iget-boolean v9, v2, Lq5/e;->e:Z

    .line 98
    .line 99
    iget-object v5, v2, Lq5/e;->a:Landroid/content/Context;

    .line 100
    .line 101
    iget-object v8, v2, Lq5/e;->c:Lp5/c$a;

    .line 102
    .line 103
    invoke-direct/range {v4 .. v9}, Lq5/e$b;-><init>(Landroid/content/Context;Ljava/lang/String;Lq5/e$a;Lp5/c$a;Z)V

    .line 104
    .line 105
    .line 106
    move-object v3, v4

    .line 107
    :goto_0
    iget-boolean p0, v2, Lq5/e;->g:Z

    .line 108
    .line 109
    invoke-virtual {v3, p0}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    .line 110
    .line 111
    .line 112
    return-object v3

    .line 113
    :pswitch_3
    check-cast v2, Loi/a;

    .line 114
    .line 115
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_4
    sget p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->d:I

    .line 122
    .line 123
    check-cast v2, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 124
    .line 125
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    sget v0, Lm7/f;->k:I

    .line 130
    .line 131
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const v2, 0x7f060094

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v2}, Landroid/content/Context;->getColor(I)I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    sget-object v0, Lm7/c;->g:Lm7/c$a;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    invoke-static {v5, v1}, Lm7/c$a;->b(ILcom/apple/android/music/mediaapi/models/internals/Artwork;)Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    new-instance v3, Lm7/f;

    .line 152
    .line 153
    const/4 v8, 0x0

    .line 154
    move v6, v5

    .line 155
    move v7, v5

    .line 156
    invoke-direct/range {v3 .. v8}, Lm7/f;-><init>(ZIIII)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v3}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->propagate(Lm7/c;)V

    .line 160
    .line 161
    .line 162
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0

    .line 165
    :pswitch_5
    check-cast v2, Lcom/apple/android/music/ui/modal/Z;

    .line 166
    .line 167
    iget-object p0, v2, Lcom/apple/android/music/ui/modal/Z;->d:Loi/a;

    .line 168
    .line 169
    if-eqz p0, :cond_1

    .line 170
    .line 171
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0

    .line 177
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 178
    .line 179
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/c;->dismiss()V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0

    .line 185
    :pswitch_7
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 186
    .line 187
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-virtual {p0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    const-string v0, "itfe"

    .line 196
    .line 197
    const-wide/16 v3, -0x1

    .line 198
    .line 199
    invoke-interface {p0, v0, v3, v4}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->getCookieForUser(Ljava/lang/String;J)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 203
    goto :goto_1

    .line 204
    :catchall_0
    move-exception v0

    .line 205
    move-object p0, v0

    .line 206
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    :goto_1
    instance-of v0, p0, Lai/q$a;

    .line 211
    .line 212
    if-eqz v0, :cond_2

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_2
    move-object v1, p0

    .line 216
    :goto_2
    check-cast v1, Ljava/lang/String;

    .line 217
    .line 218
    if-nez v1, :cond_3

    .line 219
    .line 220
    const-string v1, ""

    .line 221
    .line 222
    :cond_3
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 223
    .line 224
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    sget-object v0, LSa/H;->INTERNAL_FEATURES:LSa/H;

    .line 229
    .line 230
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->showTextInputDialog(LSa/H;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p0

    .line 236
    :pswitch_8
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 237
    .line 238
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 239
    .line 240
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    iget-object v6, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 245
    .line 246
    const/4 v7, 0x0

    .line 247
    const v4, 0x7f0a09c2

    .line 248
    .line 249
    .line 250
    const/4 v5, 0x0

    .line 251
    const/16 v8, 0xa

    .line 252
    .line 253
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 254
    .line 255
    .line 256
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 257
    .line 258
    return-object p0

    .line 259
    :pswitch_9
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 260
    .line 261
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->c(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)Landroidx/lifecycle/H;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    return-object p0

    .line 266
    :pswitch_a
    check-cast v2, Ljava/lang/Iterable;

    .line 267
    .line 268
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    return-object p0

    .line 273
    :pswitch_b
    check-cast v2, Lz1/c;

    .line 274
    .line 275
    return-object v2

    .line 276
    :pswitch_c
    check-cast v2, LYb/f;

    .line 277
    .line 278
    invoke-virtual {v2}, LYb/f;->dismissAlertDialog()V

    .line 279
    .line 280
    .line 281
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 282
    .line 283
    return-object p0

    .line 284
    :pswitch_d
    check-cast v2, LU/L;

    .line 285
    .line 286
    invoke-virtual {v2}, LU/L;->j()LU/w;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    invoke-interface {p0}, LU/w;->k()I

    .line 291
    .line 292
    .line 293
    move-result p0

    .line 294
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    return-object p0

    .line 299
    :pswitch_e
    new-instance p0, LU5/u;

    .line 300
    .line 301
    check-cast v2, Landroidx/work/impl/WorkDatabase_Impl;

    .line 302
    .line 303
    invoke-direct {p0, v2}, LU5/u;-><init>(Landroidx/room/w;)V

    .line 304
    .line 305
    .line 306
    return-object p0

    .line 307
    :pswitch_f
    check-cast v2, LK/Z;

    .line 308
    .line 309
    iget-object p0, v2, LK/Z;->o0:Loi/a;

    .line 310
    .line 311
    if-eqz p0, :cond_4

    .line 312
    .line 313
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    :cond_4
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 317
    .line 318
    return-object p0

    .line 319
    :pswitch_10
    return-object v2

    .line 320
    nop

    .line 321
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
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
