.class public final synthetic LCk/i0;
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
    iput p2, p0, LCk/i0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/i0;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v3, p0, LCk/i0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LCk/i0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, LU/E;

    .line 12
    .line 13
    const-string p0, "$this$LazyColumnBottomSheet"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v3, Ljava/util/List;

    .line 19
    .line 20
    move-object p0, v3

    .line 21
    check-cast p0, Ljava/util/Collection;

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    new-instance v1, LU5/e;

    .line 34
    .line 35
    const/4 v4, 0x7

    .line 36
    invoke-direct {v1, v3, v4}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/ui/modal/E;

    .line 40
    .line 41
    invoke-direct {v4, v3}, Lcom/apple/android/music/ui/modal/E;-><init>(Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, LH0/h;

    .line 45
    .line 46
    const v5, -0x692736c4

    .line 47
    .line 48
    .line 49
    invoke-direct {v3, v5, v4, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, p0, v1, v3, v0}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 53
    .line 54
    .line 55
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    sget p1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 65
    .line 66
    if-eqz p0, :cond_1

    .line 67
    .line 68
    sget-object p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->LOWHIGH:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    sget-object p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->DISABLED:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 72
    .line 73
    :goto_0
    check-cast v3, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 74
    .line 75
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->settFlavorModeSelected(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, v3, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->b:Lz0/C0;

    .line 83
    .line 84
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_1
    check-cast p1, Le/t;

    .line 91
    .line 92
    sget p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->e:I

    .line 93
    .line 94
    const-string p0, "$this$addCallback"

    .line 95
    .line 96
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    new-instance v4, Lcom/apple/android/music/ui/modal/V;

    .line 100
    .line 101
    check-cast v3, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 102
    .line 103
    const p0, 0x7f140533

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    new-instance p0, Lcom/apple/android/music/ui/modal/V$b;

    .line 111
    .line 112
    const p1, 0x7f1408c0

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    const-string v0, "getString(...)"

    .line 120
    .line 121
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const/4 v2, 0x6

    .line 125
    const/4 v5, 0x0

    .line 126
    invoke-direct {p0, p1, v5, v2}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 127
    .line 128
    .line 129
    new-instance p1, Lcom/apple/android/music/ui/modal/V$b;

    .line 130
    .line 131
    const v2, 0x7f1408c1

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    new-instance v0, LN5/P;

    .line 142
    .line 143
    invoke-direct {v0, v3, v1}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    invoke-direct {p1, v2, v0, v1}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 147
    .line 148
    .line 149
    filled-new-array {p0, p1}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    const/4 v8, 0x0

    .line 158
    const/16 v9, 0x39

    .line 159
    .line 160
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3, v4}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 164
    .line 165
    .line 166
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0

    .line 169
    :pswitch_2
    check-cast p1, Lo5/c;

    .line 170
    .line 171
    const-string p0, "it"

    .line 172
    .line 173
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    check-cast v3, Landroidx/room/B;

    .line 177
    .line 178
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    iget p0, v3, Landroidx/room/B;->g:I

    .line 182
    .line 183
    if-gt v2, p0, :cond_9

    .line 184
    .line 185
    move v4, v2

    .line 186
    :goto_1
    iget-object v5, v3, Landroidx/room/B;->f:[I

    .line 187
    .line 188
    aget v5, v5, v4

    .line 189
    .line 190
    if-eq v5, v2, :cond_8

    .line 191
    .line 192
    if-eq v5, v1, :cond_7

    .line 193
    .line 194
    const/4 v6, 0x3

    .line 195
    if-eq v5, v6, :cond_6

    .line 196
    .line 197
    const-string v6, "Required value was null."

    .line 198
    .line 199
    if-eq v5, v0, :cond_4

    .line 200
    .line 201
    const/4 v7, 0x5

    .line 202
    if-eq v5, v7, :cond_2

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_2
    iget-object v5, v3, Landroidx/room/B;->e:[[B

    .line 206
    .line 207
    aget-object v5, v5, v4

    .line 208
    .line 209
    if-eqz v5, :cond_3

    .line 210
    .line 211
    invoke-interface {p1, v4, v5}, Lo5/c;->A(I[B)V

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 216
    .line 217
    invoke-direct {p0, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw p0

    .line 221
    :cond_4
    iget-object v5, v3, Landroidx/room/B;->d:[Ljava/lang/String;

    .line 222
    .line 223
    aget-object v5, v5, v4

    .line 224
    .line 225
    if-eqz v5, :cond_5

    .line 226
    .line 227
    invoke-interface {p1, v4, v5}, Lo5/c;->J(ILjava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 232
    .line 233
    invoke-direct {p0, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw p0

    .line 237
    :cond_6
    iget-object v5, v3, Landroidx/room/B;->c:[D

    .line 238
    .line 239
    aget-wide v5, v5, v4

    .line 240
    .line 241
    invoke-interface {p1, v4, v5, v6}, Lo5/c;->f(ID)V

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_7
    iget-object v5, v3, Landroidx/room/B;->b:[J

    .line 246
    .line 247
    aget-wide v5, v5, v4

    .line 248
    .line 249
    invoke-interface {p1, v4, v5, v6}, Lo5/c;->y(IJ)V

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_8
    invoke-interface {p1, v4}, Lo5/c;->B(I)V

    .line 254
    .line 255
    .line 256
    :goto_2
    if-eq v4, p0, :cond_9

    .line 257
    .line 258
    add-int/2addr v4, v2

    .line 259
    goto :goto_1

    .line 260
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 261
    .line 262
    return-object p0

    .line 263
    :pswitch_3
    check-cast p1, Lw1/L;

    .line 264
    .line 265
    const-string p0, "$this$semantics"

    .line 266
    .line 267
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    check-cast v3, Ljava/lang/String;

    .line 271
    .line 272
    invoke-static {v3, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 273
    .line 274
    .line 275
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 276
    .line 277
    return-object p0

    .line 278
    :pswitch_4
    check-cast p1, LV0/M;

    .line 279
    .line 280
    const-string p0, "$this$graphicsLayer"

    .line 281
    .line 282
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    check-cast v3, LCk/r0;

    .line 286
    .line 287
    invoke-virtual {v3}, LCk/K;->e()J

    .line 288
    .line 289
    .line 290
    move-result-wide v0

    .line 291
    const-wide v2, 0xffffffffL

    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    and-long/2addr v0, v2

    .line 297
    long-to-int p0, v0

    .line 298
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 299
    .line 300
    .line 301
    move-result p0

    .line 302
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 303
    .line 304
    .line 305
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 306
    .line 307
    return-object p0

    .line 308
    nop

    .line 309
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
