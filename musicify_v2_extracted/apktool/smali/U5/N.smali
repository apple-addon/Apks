.class public final synthetic LU5/N;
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
    iput p2, p0, LU5/N;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/N;->b:Ljava/lang/Object;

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
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-wide v2, 0xffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    iget-object v4, p0, LU5/N;->b:Ljava/lang/Object;

    .line 9
    .line 10
    iget p0, p0, LU5/N;->a:I

    .line 11
    .line 12
    packed-switch p0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast p1, LS0/f;

    .line 16
    .line 17
    const-string p0, "$this$drawWithCache"

    .line 18
    .line 19
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p1, LS0/f;->a:LS0/b;

    .line 23
    .line 24
    invoke-interface {p0}, LS0/b;->c()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    const/16 p0, 0x20

    .line 29
    .line 30
    shr-long/2addr v0, p0

    .line 31
    long-to-int v0, v0

    .line 32
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-object v1, p1, LS0/f;->a:LS0/b;

    .line 41
    .line 42
    invoke-interface {v1}, LS0/b;->c()J

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    and-long/2addr v5, v2

    .line 47
    long-to-int v1, v5

    .line 48
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    int-to-long v5, v0

    .line 57
    shl-long/2addr v5, p0

    .line 58
    int-to-long v0, v1

    .line 59
    and-long/2addr v0, v2

    .line 60
    or-long/2addr v0, v5

    .line 61
    new-instance p0, Lv7/n;

    .line 62
    .line 63
    check-cast v4, LY0/e;

    .line 64
    .line 65
    invoke-direct {p0, v4, v0, v1}, Lv7/n;-><init>(LY0/e;J)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p0}, LS0/f;->d(Loi/l;)Llh/f;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :pswitch_0
    check-cast p1, LV0/M;

    .line 74
    .line 75
    check-cast v4, Lu0/m;

    .line 76
    .line 77
    iget-object p0, v4, Lu0/m;->e:Lz0/z0;

    .line 78
    .line 79
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    invoke-interface {p1}, LV0/M;->c()J

    .line 84
    .line 85
    .line 86
    move-result-wide v0

    .line 87
    and-long/2addr v0, v2

    .line 88
    long-to-int v0, v0

    .line 89
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    sub-float/2addr p0, v0

    .line 94
    invoke-interface {p1, p0}, LV0/M;->F(F)V

    .line 95
    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 101
    .line 102
    sget p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 103
    .line 104
    check-cast v4, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 105
    .line 106
    if-eqz p1, :cond_0

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getId()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    const/4 v0, -0x1

    .line 113
    if-ne p0, v0, :cond_0

    .line 114
    .line 115
    invoke-virtual {v4}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getAvailableTrack(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    :cond_0
    invoke-virtual {v4, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->W(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 130
    .line 131
    check-cast v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 132
    .line 133
    iput-object v1, v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->L:LNj/J0;

    .line 134
    .line 135
    if-nez p1, :cond_1

    .line 136
    .line 137
    new-instance p0, Landroid/os/Handler;

    .line 138
    .line 139
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 144
    .line 145
    .line 146
    new-instance p1, LX3/x;

    .line 147
    .line 148
    const/4 v0, 0x2

    .line 149
    invoke-direct {p1, v4, v0}, LX3/x;-><init>(Ljava/lang/Object;I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 153
    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    return-object p0

    .line 162
    :pswitch_3
    check-cast p1, Lm1/A;

    .line 163
    .line 164
    check-cast v4, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 165
    .line 166
    iget-object p0, v4, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 167
    .line 168
    if-eqz p0, :cond_4

    .line 169
    .line 170
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-eqz v0, :cond_3

    .line 175
    .line 176
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-nez v0, :cond_3

    .line 181
    .line 182
    iget-object p0, v4, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 183
    .line 184
    if-eqz p0, :cond_2

    .line 185
    .line 186
    iget-object p0, p0, Lq8/s8;->g0:Lq8/T0;

    .line 187
    .line 188
    if-eqz p0, :cond_2

    .line 189
    .line 190
    iget-object p0, p0, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 191
    .line 192
    if-eqz p0, :cond_2

    .line 193
    .line 194
    iget-object v0, v4, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 195
    .line 196
    invoke-virtual {v4, p0, v0, v1, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V

    .line 197
    .line 198
    .line 199
    :cond_2
    invoke-static {}, Lja/Y;->w()V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_3
    new-instance v0, Lcom/apple/android/music/library/fragments/m;

    .line 204
    .line 205
    invoke-direct {v0, v4, p1}, Lcom/apple/android/music/library/fragments/m;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Lm1/A;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 209
    .line 210
    .line 211
    :cond_4
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object p0

    .line 214
    :pswitch_4
    check-cast v4, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 215
    .line 216
    check-cast p1, Lcom/apple/android/music/viewmodel/h;

    .line 217
    .line 218
    invoke-static {v4, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->o1(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/viewmodel/h;)Lkotlin/Unit;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    return-object p0

    .line 223
    :pswitch_5
    check-cast p1, LJ9/a;

    .line 224
    .line 225
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 226
    .line 227
    const/16 p0, 0x39

    .line 228
    .line 229
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 230
    .line 231
    invoke-virtual {v4, p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
    .line 236
    return-object p0

    .line 237
    :pswitch_6
    check-cast v4, LL0/n;

    .line 238
    .line 239
    if-eqz v4, :cond_5

    .line 240
    .line 241
    invoke-interface {v4, p1}, LL0/n;->a(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    :cond_5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    return-object p0

    .line 250
    :pswitch_7
    check-cast v4, Ljava/lang/String;

    .line 251
    .line 252
    check-cast p1, Lo5/a;

    .line 253
    .line 254
    const-string p0, "_connection"

    .line 255
    .line 256
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    const-string p0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)"

    .line 260
    .line 261
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    :try_start_0
    invoke-interface {p0, v0, v4}, Lo5/c;->J(ILjava/lang/String;)V

    .line 266
    .line 267
    .line 268
    new-instance p1, Ljava/util/ArrayList;

    .line 269
    .line 270
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 271
    .line 272
    .line 273
    :goto_2
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_6

    .line 278
    .line 279
    const/4 v0, 0x0

    .line 280
    invoke-interface {p0, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 285
    .line 286
    .line 287
    goto :goto_2

    .line 288
    :catchall_0
    move-exception p1

    .line 289
    goto :goto_3

    .line 290
    :cond_6
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 291
    .line 292
    .line 293
    return-object p1

    .line 294
    :goto_3
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 295
    .line 296
    .line 297
    throw p1

    .line 298
    nop

    .line 299
    :pswitch_data_0
    .packed-switch 0x0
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
