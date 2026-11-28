.class public final synthetic LJ4/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, v0, LJ4/c;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget v0, v0, LJ4/c;->a:I

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Landroidx/compose/ui/platform/a;

    .line 13
    .line 14
    iput-boolean v1, v3, Landroidx/compose/ui/platform/a;->d1:Z

    .line 15
    .line 16
    iget-object v0, v3, Landroidx/compose/ui/platform/a;->V0:Landroid/view/MotionEvent;

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/16 v2, 0xa

    .line 26
    .line 27
    if-ne v1, v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {v3, v0}, Landroidx/compose/ui/platform/a;->N(Landroid/view/MotionEvent;)I

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v1, "The ACTION_HOVER_EXIT event was not cleared."

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :pswitch_0
    check-cast v3, Lcom/apple/android/music/player/fragment/Z;

    .line 42
    .line 43
    iget-object v0, v3, Lcom/apple/android/music/player/fragment/Z;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l1:Landroid/widget/PopupWindow;

    .line 46
    .line 47
    new-instance v1, Lcom/apple/android/music/player/fragment/Z$a;

    .line 48
    .line 49
    invoke-direct {v1, v3}, Lcom/apple/android/music/player/fragment/Z$a;-><init>(Lcom/apple/android/music/player/fragment/Z;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_1
    check-cast v3, LQ0/a;

    .line 57
    .line 58
    invoke-virtual {v3}, LQ0/a;->e()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iget-object v4, v3, LQ0/a;->a:Landroidx/compose/ui/platform/a;

    .line 63
    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_1
    const-string v0, "ContentCapture:changeChecker"

    .line 69
    .line 70
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :try_start_0
    invoke-virtual {v4, v2}, Landroidx/compose/ui/platform/a;->x(Z)V

    .line 74
    .line 75
    .line 76
    iget-object v0, v3, LQ0/a;->x:LF/B;

    .line 77
    .line 78
    iget-object v5, v0, LF/k;->b:[I

    .line 79
    .line 80
    iget-object v0, v0, LF/k;->a:[J

    .line 81
    .line 82
    array-length v6, v0

    .line 83
    add-int/lit8 v6, v6, -0x2

    .line 84
    .line 85
    if-ltz v6, :cond_5

    .line 86
    .line 87
    move v7, v1

    .line 88
    :goto_0
    aget-wide v8, v0, v7

    .line 89
    .line 90
    not-long v10, v8

    .line 91
    const/4 v12, 0x7

    .line 92
    shl-long/2addr v10, v12

    .line 93
    and-long/2addr v10, v8

    .line 94
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    and-long/2addr v10, v12

    .line 100
    cmp-long v10, v10, v12

    .line 101
    .line 102
    if-eqz v10, :cond_4

    .line 103
    .line 104
    sub-int v10, v7, v6

    .line 105
    .line 106
    not-int v10, v10

    .line 107
    ushr-int/lit8 v10, v10, 0x1f

    .line 108
    .line 109
    const/16 v11, 0x8

    .line 110
    .line 111
    rsub-int/lit8 v10, v10, 0x8

    .line 112
    .line 113
    move v12, v1

    .line 114
    :goto_1
    if-ge v12, v10, :cond_3

    .line 115
    .line 116
    const-wide/16 v13, 0xff

    .line 117
    .line 118
    and-long/2addr v13, v8

    .line 119
    const-wide/16 v15, 0x80

    .line 120
    .line 121
    cmp-long v13, v13, v15

    .line 122
    .line 123
    if-gez v13, :cond_2

    .line 124
    .line 125
    shl-int/lit8 v13, v7, 0x3

    .line 126
    .line 127
    add-int/2addr v13, v12

    .line 128
    aget v15, v5, v13

    .line 129
    .line 130
    invoke-virtual {v3}, LQ0/a;->d()LF/k;

    .line 131
    .line 132
    .line 133
    move-result-object v13

    .line 134
    invoke-virtual {v13, v15}, LF/k;->a(I)Z

    .line 135
    .line 136
    .line 137
    move-result v13

    .line 138
    if-nez v13, :cond_2

    .line 139
    .line 140
    iget-object v13, v3, LQ0/a;->d:Ljava/util/ArrayList;

    .line 141
    .line 142
    new-instance v14, LQ0/d;

    .line 143
    .line 144
    move/from16 v20, v2

    .line 145
    .line 146
    iget-wide v1, v3, LQ0/a;->l:J

    .line 147
    .line 148
    sget-object v18, LQ0/e;->VIEW_DISAPPEAR:LQ0/e;

    .line 149
    .line 150
    const/16 v19, 0x0

    .line 151
    .line 152
    move-wide/from16 v16, v1

    .line 153
    .line 154
    invoke-direct/range {v14 .. v19}, LQ0/d;-><init>(IJLQ0/e;Ls1/b;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    iget-object v1, v3, LQ0/a;->h:LPj/c;

    .line 161
    .line 162
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    invoke-interface {v1, v2}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_2
    move/from16 v20, v2

    .line 169
    .line 170
    :goto_2
    shr-long/2addr v8, v11

    .line 171
    add-int/lit8 v12, v12, 0x1

    .line 172
    .line 173
    move/from16 v2, v20

    .line 174
    .line 175
    const/4 v1, 0x0

    .line 176
    goto :goto_1

    .line 177
    :cond_3
    move/from16 v20, v2

    .line 178
    .line 179
    if-ne v10, v11, :cond_5

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_4
    move/from16 v20, v2

    .line 183
    .line 184
    :goto_3
    if-eq v7, v6, :cond_5

    .line 185
    .line 186
    add-int/lit8 v7, v7, 0x1

    .line 187
    .line 188
    move/from16 v2, v20

    .line 189
    .line 190
    const/4 v1, 0x0

    .line 191
    goto :goto_0

    .line 192
    :cond_5
    const-string v0, "ContentCapture:sendAppearEvents"

    .line 193
    .line 194
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 195
    .line 196
    .line 197
    :try_start_1
    invoke-virtual {v4}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {v0}, Lw1/B;->a()Lw1/y;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    iget-object v1, v3, LQ0/a;->y:Lp1/X0;

    .line 206
    .line 207
    invoke-virtual {v3, v0, v1}, LQ0/a;->g(Lw1/y;Lp1/X0;)V

    .line 208
    .line 209
    .line 210
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 211
    .line 212
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3}, LQ0/a;->d()LF/k;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-virtual {v3, v0}, LQ0/a;->b(LF/k;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v3}, LQ0/a;->k()V

    .line 223
    .line 224
    .line 225
    const/4 v0, 0x0

    .line 226
    iput-boolean v0, v3, LQ0/a;->H:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 227
    .line 228
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 229
    .line 230
    .line 231
    :goto_4
    return-void

    .line 232
    :catchall_0
    move-exception v0

    .line 233
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 234
    .line 235
    .line 236
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 237
    :catchall_1
    move-exception v0

    .line 238
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 239
    .line 240
    .line 241
    throw v0

    .line 242
    :pswitch_2
    check-cast v3, LJ4/o1;

    .line 243
    .line 244
    iget-boolean v0, v3, LJ4/o1;->k:Z

    .line 245
    .line 246
    if-nez v0, :cond_7

    .line 247
    .line 248
    iget-object v0, v3, LJ4/o1;->i:LK4/x;

    .line 249
    .line 250
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 251
    .line 252
    iget-object v0, v0, LK4/x$b;->e:LK4/A$h;

    .line 253
    .line 254
    invoke-virtual {v0}, LK4/A$h;->a()LK4/b;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    if-eqz v0, :cond_6

    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_6
    invoke-virtual {v3}, LJ4/o1;->s0()V

    .line 262
    .line 263
    .line 264
    :cond_7
    :goto_5
    return-void

    .line 265
    :pswitch_3
    sget-object v0, LJ4/d;->g:Landroid/net/Uri;

    .line 266
    .line 267
    check-cast v3, LJ4/d;

    .line 268
    .line 269
    invoke-virtual {v3}, LJ4/d;->a()V

    .line 270
    .line 271
    .line 272
    return-void

    .line 273
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
