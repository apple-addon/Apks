.class public final synthetic LO4/A;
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
    iput p2, p0, LO4/A;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO4/A;->b:Ljava/lang/Object;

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
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LO4/A;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LO4/A;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lz1/t;

    .line 11
    .line 12
    iget-object p0, v2, Lz1/t;->e:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v2, v1

    .line 27
    check-cast v2, Lz1/v;

    .line 28
    .line 29
    iget-object v2, v2, Lz1/v;->a:LH1/d;

    .line 30
    .line 31
    iget-object v2, v2, LH1/d;->i:LA1/q;

    .line 32
    .line 33
    invoke-virtual {v2}, LA1/q;->c()F

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-static {p0}, Lbi/o;->s(Ljava/util/List;)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-gt v0, v3, :cond_2

    .line 42
    .line 43
    move v4, v0

    .line 44
    :goto_0
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    move-object v6, v5

    .line 49
    check-cast v6, Lz1/v;

    .line 50
    .line 51
    iget-object v6, v6, Lz1/v;->a:LH1/d;

    .line 52
    .line 53
    iget-object v6, v6, LH1/d;->i:LA1/q;

    .line 54
    .line 55
    invoke-virtual {v6}, LA1/q;->c()F

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-static {v2, v6}, Ljava/lang/Float;->compare(FF)I

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-gez v7, :cond_1

    .line 64
    .line 65
    move-object v1, v5

    .line 66
    move v2, v6

    .line 67
    :cond_1
    if-eq v4, v3, :cond_2

    .line 68
    .line 69
    add-int/2addr v4, v0

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    :goto_1
    check-cast v1, Lz1/v;

    .line 72
    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    iget-object p0, v1, Lz1/v;->a:LH1/d;

    .line 76
    .line 77
    iget-object p0, p0, LH1/d;->i:LA1/q;

    .line 78
    .line 79
    invoke-virtual {p0}, LA1/q;->c()F

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    const/4 p0, 0x0

    .line 85
    :goto_2
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :pswitch_0
    check-cast v2, Lu0/m;

    .line 91
    .line 92
    invoke-virtual {v2}, Lu0/m;->a()F

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    iget-object v0, v2, Lu0/m;->g:Lz0/z0;

    .line 97
    .line 98
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    div-float/2addr p0, v0

    .line 103
    const/high16 v0, 0x3f800000    # 1.0f

    .line 104
    .line 105
    cmpl-float p0, p0, v0

    .line 106
    .line 107
    if-ltz p0, :cond_4

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_4
    const v0, 0x3e99999a    # 0.3f

    .line 111
    .line 112
    .line 113
    :goto_3
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :pswitch_1
    new-instance p0, Lp9/h;

    .line 119
    .line 120
    check-cast v2, Lcom/apple/android/music/mediaapi/cache/MediaApiCache_Impl;

    .line 121
    .line 122
    invoke-direct {p0, v2}, Lp9/h;-><init>(Landroidx/room/w;)V

    .line 123
    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_2
    sget p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->d:I

    .line 127
    .line 128
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 129
    .line 130
    const v0, 0x7f0a09c7

    .line 131
    .line 132
    .line 133
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 134
    .line 135
    .line 136
    check-cast v2, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 137
    .line 138
    invoke-virtual {v2, p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 139
    .line 140
    .line 141
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0

    .line 144
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 145
    .line 146
    check-cast v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 147
    .line 148
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    const v0, 0x7f0a0087

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v0, v1, v1, v1}, LO4/w;->e(ILandroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    instance-of v0, p0, Lcom/apple/android/music/common/MainActivity;

    .line 163
    .line 164
    if-eqz v0, :cond_5

    .line 165
    .line 166
    move-object v1, p0

    .line 167
    check-cast v1, Lcom/apple/android/music/common/MainActivity;

    .line 168
    .line 169
    :cond_5
    if-eqz v1, :cond_6

    .line 170
    .line 171
    invoke-virtual {v1}, Lcom/apple/android/music/common/MainActivity;->n1()V

    .line 172
    .line 173
    .line 174
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0

    .line 177
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 178
    .line 179
    iput-object v1, v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 180
    .line 181
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isResumed()Z

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    const/4 v1, 0x3

    .line 186
    if-eqz p0, :cond_7

    .line 187
    .line 188
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isHidden()Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-nez p0, :cond_7

    .line 193
    .line 194
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_7

    .line 199
    .line 200
    iget-object p0, v2, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 201
    .line 202
    if-eqz p0, :cond_8

    .line 203
    .line 204
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    if-eqz p0, :cond_8

    .line 209
    .line 210
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n2()V

    .line 211
    .line 212
    .line 213
    iget-object p0, v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 214
    .line 215
    iget-object v0, v2, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 216
    .line 217
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->loadLyrics(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 218
    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_7
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isResumed()Z

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isHidden()Z

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 228
    .line 229
    .line 230
    iput-boolean v0, v2, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->i1:Z

    .line 231
    .line 232
    invoke-virtual {v2}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o2()V

    .line 233
    .line 234
    .line 235
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 236
    .line 237
    return-object p0

    .line 238
    :pswitch_5
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 239
    .line 240
    invoke-static {}, LF9/o;->t()Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 245
    .line 246
    if-eqz p0, :cond_9

    .line 247
    .line 248
    invoke-virtual {v2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->F()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 252
    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_9
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->Z0()V

    .line 256
    .line 257
    .line 258
    :goto_5
    invoke-interface {v2}, Lcom/apple/android/music/library2/J;->u()V

    .line 259
    .line 260
    .line 261
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    .line 263
    return-object p0

    .line 264
    :pswitch_6
    check-cast v2, LW/r0;

    .line 265
    .line 266
    iget-object p0, v2, LW/r0;->M:LW/o0;

    .line 267
    .line 268
    invoke-interface {p0}, LW/o0;->f()F

    .line 269
    .line 270
    .line 271
    move-result p0

    .line 272
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    return-object p0

    .line 277
    :pswitch_7
    check-cast v2, LI/c;

    .line 278
    .line 279
    invoke-virtual {v2}, LI/c;->d()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    check-cast p0, Ljava/lang/Number;

    .line 284
    .line 285
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 286
    .line 287
    .line 288
    move-result p0

    .line 289
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    return-object p0

    .line 294
    :pswitch_8
    check-cast v2, LO4/E;

    .line 295
    .line 296
    iget-object p0, v2, LO4/E;->j:Ljava/lang/Object;

    .line 297
    .line 298
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    check-cast p0, Lkotlin/Pair;

    .line 303
    .line 304
    if-eqz p0, :cond_a

    .line 305
    .line 306
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    check-cast p0, Ljava/util/List;

    .line 311
    .line 312
    if-nez p0, :cond_b

    .line 313
    .line 314
    :cond_a
    new-instance p0, Ljava/util/ArrayList;

    .line 315
    .line 316
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 317
    .line 318
    .line 319
    :cond_b
    return-object p0

    .line 320
    nop

    .line 321
    :pswitch_data_0
    .packed-switch 0x0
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
