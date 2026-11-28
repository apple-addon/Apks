.class public final Lea/a;
.super Landroidx/recyclerview/widget/v;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/v<",
        "Lfa/a;",
        "Lga/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final e:Landroid/content/Context;

.field public final f:Landroidx/lifecycle/C;

.field public final g:Lcom/apple/android/music/player/e1;

.field public final h:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

.field public final i:Landroid/view/LayoutInflater;

.field public final j:Lcom/apple/android/music/player/E0;

.field public k:Z

.field public l:Ljava/util/ArrayList;

.field public m:I

.field public n:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/player/e1;Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;)V
    .locals 1

    .line 1
    const-string v0, "viewController"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerActivityViewModel"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lea/c;->a:Lea/c;

    .line 12
    .line 13
    invoke-direct {p0, v0}, Landroidx/recyclerview/widget/v;-><init>(Landroidx/recyclerview/widget/m$e;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lea/a;->e:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p2, p0, Lea/a;->f:Landroidx/lifecycle/C;

    .line 19
    .line 20
    iput-object p3, p0, Lea/a;->g:Lcom/apple/android/music/player/e1;

    .line 21
    .line 22
    iput-object p4, p0, Lea/a;->h:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 23
    .line 24
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lea/a;->i:Landroid/view/LayoutInflater;

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/player/E0;

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-direct {p1, p2, p3}, Lcom/apple/android/music/player/E0;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/player/e1;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lea/a;->j:Lcom/apple/android/music/player/E0;

    .line 37
    .line 38
    new-instance p1, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final A(IIZ)V
    .locals 5

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p3, :cond_5

    .line 4
    .line 5
    if-ne p1, p2, :cond_0

    .line 6
    .line 7
    goto/16 :goto_3

    .line 8
    .line 9
    :cond_0
    if-ltz p1, :cond_d

    .line 10
    .line 11
    iget-object p3, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-lt p1, p3, :cond_1

    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_1
    if-ltz p2, :cond_d

    .line 22
    .line 23
    iget-object p3, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    if-lt p2, p3, :cond_2

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_2
    if-ge p1, p2, :cond_3

    .line 34
    .line 35
    iget-object p3, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 36
    .line 37
    add-int/lit8 v1, p2, 0x1

    .line 38
    .line 39
    invoke-virtual {p3, p1, v1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    invoke-static {p3, v0}, Ljava/util/Collections;->rotate(Ljava/util/List;I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget-object p3, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 48
    .line 49
    add-int/lit8 v0, p1, 0x1

    .line 50
    .line 51
    invoke-virtual {p3, p2, v0}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-static {p3, v1}, Ljava/util/Collections;->rotate(Ljava/util/List;I)V

    .line 56
    .line 57
    .line 58
    :goto_0
    iget-object p3, p0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 59
    .line 60
    invoke-virtual {p3, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->c(II)V

    .line 61
    .line 62
    .line 63
    const-string p3, "accessibility"

    .line 64
    .line 65
    iget-object v0, p0, Lea/a;->e:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v0, p3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    const-string v1, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    .line 72
    .line 73
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast p3, Landroid/view/accessibility/AccessibilityManager;

    .line 77
    .line 78
    iget-object p0, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Lfa/a;

    .line 85
    .line 86
    invoke-virtual {p3}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_d

    .line 91
    .line 92
    instance-of v1, p0, Lfa/e;

    .line 93
    .line 94
    if-eqz v1, :cond_d

    .line 95
    .line 96
    invoke-virtual {p3}, Landroid/view/accessibility/AccessibilityManager;->interrupt()V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Landroid/view/accessibility/AccessibilityEvent;->obtain()Landroid/view/accessibility/AccessibilityEvent;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const/16 v2, 0x4000

    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroid/view/accessibility/AccessibilityEvent;->setEventType(I)V

    .line 106
    .line 107
    .line 108
    check-cast p0, Lfa/e;

    .line 109
    .line 110
    iget-object p0, p0, Lfa/e;->b:Lz3/w;

    .line 111
    .line 112
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 113
    .line 114
    iget-object p0, p0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 115
    .line 116
    if-ge p1, p2, :cond_4

    .line 117
    .line 118
    const p1, 0x7f140187

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    goto :goto_1

    .line 126
    :cond_4
    const p1, 0x7f140267

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    :goto_1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    new-instance v0, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string p1, " "

    .line 149
    .line 150
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-interface {p2, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    invoke-virtual {p3, v1}, Landroid/view/accessibility/AccessibilityManager;->sendAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_5
    invoke-virtual {p0, p1}, Lea/a;->z(I)I

    .line 168
    .line 169
    .line 170
    move-result p3

    .line 171
    sub-int/2addr p1, p3

    .line 172
    invoke-virtual {p0, p2}, Lea/a;->z(I)I

    .line 173
    .line 174
    .line 175
    move-result p3

    .line 176
    sub-int/2addr p2, p3

    .line 177
    iget-object p0, p0, Lea/a;->g:Lcom/apple/android/music/player/e1;

    .line 178
    .line 179
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->W:Landroidx/recyclerview/widget/p;

    .line 184
    .line 185
    check-cast p0, Lcom/apple/android/music/player/b;

    .line 186
    .line 187
    iget-object p0, p0, Lcom/apple/android/music/player/b;->C:Lcom/apple/android/music/player/z0;

    .line 188
    .line 189
    if-eqz p3, :cond_d

    .line 190
    .line 191
    iget-boolean p0, p0, Lcom/apple/android/music/player/z0;->H:Z

    .line 192
    .line 193
    if-eqz p0, :cond_6

    .line 194
    .line 195
    goto/16 :goto_3

    .line 196
    .line 197
    :cond_6
    invoke-virtual {p3}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {p0}, Lz3/M;->o()I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-gt v2, v1, :cond_7

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_7
    if-ne p1, v0, :cond_8

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_8
    invoke-virtual {p0}, Lz3/M;->o()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-le p1, v0, :cond_9

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_9
    invoke-virtual {p3}, LJ4/B;->Z()I

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    add-int/2addr v0, v1

    .line 223
    new-instance v2, Lz3/M$d;

    .line 224
    .line 225
    invoke-direct {v2}, Lz3/M$d;-><init>()V

    .line 226
    .line 227
    .line 228
    add-int/2addr p1, v0

    .line 229
    const-wide/16 v3, 0x0

    .line 230
    .line 231
    invoke-virtual {p0, p1, v2, v3, v4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    iget-object p1, p1, Lz3/M$d;->c:Lz3/w;

    .line 236
    .line 237
    add-int/2addr v0, p2

    .line 238
    invoke-virtual {p0, v0, v2, v3, v4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    iget-object v2, v2, Lz3/M$d;->c:Lz3/w;

    .line 243
    .line 244
    if-nez p2, :cond_a

    .line 245
    .line 246
    const/4 v1, 0x2

    .line 247
    goto :goto_2

    .line 248
    :cond_a
    if-lez p2, :cond_c

    .line 249
    .line 250
    invoke-virtual {p0}, Lz3/M;->o()I

    .line 251
    .line 252
    .line 253
    move-result p2

    .line 254
    if-ge v0, p2, :cond_c

    .line 255
    .line 256
    :goto_2
    iget-object p0, p1, Lz3/w;->d:Lz3/y;

    .line 257
    .line 258
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 259
    .line 260
    iget-object p1, v2, Lz3/w;->d:Lz3/y;

    .line 261
    .line 262
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 263
    .line 264
    if-eqz p0, :cond_d

    .line 265
    .line 266
    if-nez p1, :cond_b

    .line 267
    .line 268
    goto :goto_3

    .line 269
    :cond_b
    new-instance p2, Landroid/os/Bundle;

    .line 270
    .line 271
    const/4 v0, 0x3

    .line 272
    invoke-direct {p2, v0}, Landroid/os/Bundle;-><init>(I)V

    .line 273
    .line 274
    .line 275
    const-string v0, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 276
    .line 277
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 278
    .line 279
    .line 280
    move-result-wide v2

    .line 281
    const-string p0, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID"

    .line 282
    .line 283
    invoke-virtual {p2, p0, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 284
    .line 285
    .line 286
    const-string p0, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID_TARGET"

    .line 287
    .line 288
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 289
    .line 290
    .line 291
    move-result-wide v2

    .line 292
    invoke-virtual {p2, p0, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 293
    .line 294
    .line 295
    const-string p0, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_MOVE_TARGET_TYPE"

    .line 296
    .line 297
    invoke-virtual {p2, p0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 298
    .line 299
    .line 300
    new-instance p0, LJ4/r4;

    .line 301
    .line 302
    const-string p1, "com.apple.android.music.playback.command.MOVE_QUEUE_ITEM"

    .line 303
    .line 304
    invoke-direct {p0, p1, p2}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p3, p0, p2}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :cond_c
    invoke-virtual {p0}, Lz3/M;->o()I

    .line 312
    .line 313
    .line 314
    :cond_d
    :goto_3
    return-void
.end method

.method public final f(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lfa/a;

    .line 6
    .line 7
    iget p0, p0, Lfa/a;->a:I

    .line 8
    .line 9
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lga/h;

    .line 6
    .line 7
    move/from16 v2, p2

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lfa/a;

    .line 14
    .line 15
    instance-of v3, v1, Lga/e;

    .line 16
    .line 17
    const-string v4, "controller"

    .line 18
    .line 19
    iget-object v5, v0, Lea/a;->g:Lcom/apple/android/music/player/e1;

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    check-cast v1, Lga/e;

    .line 24
    .line 25
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, v1, Lga/e;->u:Lq8/D6;

    .line 29
    .line 30
    invoke-virtual {v0, v5}, Lq8/D6;->o0(Lcom/apple/android/music/player/e1;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    instance-of v3, v1, Lga/g;

    .line 35
    .line 36
    const v6, 0x7f0a091c

    .line 37
    .line 38
    .line 39
    const-string v7, "lifecycleOwner"

    .line 40
    .line 41
    iget-object v8, v0, Lea/a;->f:Landroidx/lifecycle/C;

    .line 42
    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    instance-of v3, v2, Lfa/d;

    .line 46
    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    check-cast v1, Lga/g;

    .line 50
    .line 51
    check-cast v2, Lfa/d;

    .line 52
    .line 53
    const-string v0, "playerHistoryQueueItem"

    .line 54
    .line 55
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, v1, Lga/g;->v:Lq8/dd;

    .line 65
    .line 66
    iget-object v2, v2, Lfa/d;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Lq8/dd;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, v0, Lq8/dd;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 72
    .line 73
    invoke-virtual {v0, v6, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    new-instance v3, Lga/f;

    .line 77
    .line 78
    invoke-direct {v3, v5, v2, v1, v8}, Lga/f;-><init>(Lcom/apple/android/music/player/e1;Lcom/apple/android/music/model/CollectionItemView;Lga/g;Landroidx/lifecycle/C;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    instance-of v3, v1, Lga/l;

    .line 86
    .line 87
    if-eqz v3, :cond_2

    .line 88
    .line 89
    check-cast v1, Lga/l;

    .line 90
    .line 91
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, v1, Lga/l;->u:Lq8/F6;

    .line 95
    .line 96
    invoke-virtual {v0, v5}, Lq8/F6;->o0(Lcom/apple/android/music/player/e1;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_2
    instance-of v3, v1, Lga/a;

    .line 101
    .line 102
    if-eqz v3, :cond_3

    .line 103
    .line 104
    check-cast v1, Lga/a;

    .line 105
    .line 106
    const-string v0, "viewController"

    .line 107
    .line 108
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, v1, Lga/a;->u:Lq8/d1;

    .line 112
    .line 113
    invoke-virtual {v0, v5}, Lq8/d1;->o0(Lcom/apple/android/music/player/e1;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_3
    instance-of v3, v1, Lga/i;

    .line 118
    .line 119
    const-string v9, "item"

    .line 120
    .line 121
    if-eqz v3, :cond_4

    .line 122
    .line 123
    instance-of v3, v2, Lfa/f;

    .line 124
    .line 125
    if-eqz v3, :cond_4

    .line 126
    .line 127
    check-cast v1, Lga/i;

    .line 128
    .line 129
    check-cast v2, Lfa/f;

    .line 130
    .line 131
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, v1, Lga/i;->u:Lq8/Ca;

    .line 138
    .line 139
    invoke-virtual {v0, v8}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 140
    .line 141
    .line 142
    iget-object v1, v2, Lfa/f;->b:Landroidx/lifecycle/H;

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Lq8/Ca;->o0(Landroidx/lifecycle/H;)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_4
    instance-of v3, v1, Lga/c;

    .line 149
    .line 150
    if-eqz v3, :cond_5

    .line 151
    .line 152
    instance-of v3, v2, Lfa/b;

    .line 153
    .line 154
    if-eqz v3, :cond_5

    .line 155
    .line 156
    check-cast v1, Lga/c;

    .line 157
    .line 158
    check-cast v2, Lfa/b;

    .line 159
    .line 160
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, v1, Lga/c;->u:Lq8/H6;

    .line 167
    .line 168
    invoke-virtual {v0, v8}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 169
    .line 170
    .line 171
    iget-object v1, v2, Lfa/b;->c:Landroidx/lifecycle/H;

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Lq8/H6;->o0(Landroidx/lifecycle/H;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_5
    instance-of v3, v1, Lga/p;

    .line 178
    .line 179
    const-string v11, "android.media.IS_EXPLICIT"

    .line 180
    .line 181
    const/4 v12, -0x1

    .line 182
    const-string v13, "com.apple.android.music.playback.metadata.ARTWORK_BACKGROUND_COLOR"

    .line 183
    .line 184
    const v14, 0x7f06002e

    .line 185
    .line 186
    .line 187
    const-string v15, "com.apple.android.music.playback.metadata.COLLECTION_PERSISTENT_ID"

    .line 188
    .line 189
    const-string v6, "playerQueueItem"

    .line 190
    .line 191
    const/4 v10, 0x1

    .line 192
    if-eqz v3, :cond_c

    .line 193
    .line 194
    instance-of v3, v2, Lfa/e;

    .line 195
    .line 196
    if-eqz v3, :cond_c

    .line 197
    .line 198
    check-cast v1, Lga/p;

    .line 199
    .line 200
    check-cast v2, Lfa/e;

    .line 201
    .line 202
    iget-boolean v0, v0, Lea/a;->k:Z

    .line 203
    .line 204
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    iget-object v2, v2, Lfa/e;->b:Lz3/w;

    .line 214
    .line 215
    iget-object v3, v2, Lz3/w;->d:Lz3/y;

    .line 216
    .line 217
    iget-object v4, v3, Lz3/y;->n:Landroid/net/Uri;

    .line 218
    .line 219
    if-eqz v4, :cond_6

    .line 220
    .line 221
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    goto :goto_0

    .line 226
    :cond_6
    const/4 v4, 0x0

    .line 227
    :goto_0
    iget-object v3, v3, Lz3/y;->J:Landroid/os/Bundle;

    .line 228
    .line 229
    if-eqz v3, :cond_7

    .line 230
    .line 231
    invoke-virtual {v3, v15}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 232
    .line 233
    .line 234
    move-result v6

    .line 235
    if-ne v6, v10, :cond_7

    .line 236
    .line 237
    invoke-virtual {v3, v15}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 238
    .line 239
    .line 240
    move-result-wide v6

    .line 241
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 246
    .line 247
    .line 248
    move-result-wide v16

    .line 249
    invoke-static/range {v16 .. v17}, Li7/a;->i(J)Z

    .line 250
    .line 251
    .line 252
    move-result v7

    .line 253
    if-eqz v7, :cond_7

    .line 254
    .line 255
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 256
    .line 257
    .line 258
    move-result-wide v6

    .line 259
    invoke-static {v6, v7}, Li7/a;->f(J)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    :cond_7
    iget-object v6, v1, Lga/p;->u:Landroid/content/Context;

    .line 264
    .line 265
    if-eqz v3, :cond_8

    .line 266
    .line 267
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    invoke-virtual {v7, v14}, Landroid/content/res/Resources;->getColor(I)I

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    invoke-virtual {v3, v13, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    goto :goto_1

    .line 284
    :cond_8
    const/4 v7, 0x0

    .line 285
    :goto_1
    if-nez v7, :cond_9

    .line 286
    .line 287
    goto :goto_2

    .line 288
    :cond_9
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 289
    .line 290
    .line 291
    move-result v9

    .line 292
    if-ne v9, v12, :cond_a

    .line 293
    .line 294
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    invoke-virtual {v6, v14}, Landroid/content/res/Resources;->getColor(I)I

    .line 299
    .line 300
    .line 301
    move-result v6

    .line 302
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 303
    .line 304
    .line 305
    move-result-object v7

    .line 306
    :cond_a
    :goto_2
    iget-object v6, v1, Lga/p;->v:Lq8/Dd;

    .line 307
    .line 308
    invoke-virtual {v6, v2}, Lq8/Dd;->s0(Lz3/w;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v6, v4}, Lq8/Dd;->setArtworkUrl(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    int-to-long v12, v4

    .line 322
    invoke-static {v12, v13}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    invoke-virtual {v6, v4}, Lq8/Dd;->setArtworkBGColor(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v6, v5}, Lq8/Dd;->p0(Lcom/apple/android/music/player/e1;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v6, v0}, Lq8/Dd;->setEditable(Z)V

    .line 333
    .line 334
    .line 335
    if-eqz v3, :cond_b

    .line 336
    .line 337
    const/4 v0, 0x0

    .line 338
    invoke-virtual {v3, v11, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 339
    .line 340
    .line 341
    move-result v3

    .line 342
    if-ne v3, v10, :cond_b

    .line 343
    .line 344
    goto :goto_3

    .line 345
    :cond_b
    const/4 v10, 0x0

    .line 346
    :goto_3
    invoke-virtual {v6, v10}, Lq8/Dd;->q0(Z)V

    .line 347
    .line 348
    .line 349
    invoke-static {v8}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 354
    .line 355
    new-instance v4, Lga/o;

    .line 356
    .line 357
    const/4 v7, 0x0

    .line 358
    invoke-direct {v4, v2, v1, v7}, Lga/o;-><init>(Lz3/w;Lga/p;Lkotlin/coroutines/Continuation;)V

    .line 359
    .line 360
    .line 361
    const/4 v8, 0x2

    .line 362
    invoke-static {v0, v3, v7, v4, v8}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 363
    .line 364
    .line 365
    iget-object v0, v6, Lq8/Dd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 366
    .line 367
    const v3, 0x7f0a091c

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0, v3, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    new-instance v1, Lga/n;

    .line 374
    .line 375
    invoke-direct {v1, v5, v2}, Lga/n;-><init>(Lcom/apple/android/music/player/e1;Lz3/w;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 379
    .line 380
    .line 381
    return-void

    .line 382
    :cond_c
    instance-of v3, v1, Lga/k;

    .line 383
    .line 384
    if-eqz v3, :cond_13

    .line 385
    .line 386
    instance-of v3, v2, Lfa/e;

    .line 387
    .line 388
    if-eqz v3, :cond_13

    .line 389
    .line 390
    check-cast v1, Lga/k;

    .line 391
    .line 392
    check-cast v2, Lfa/e;

    .line 393
    .line 394
    iget-boolean v0, v0, Lea/a;->k:Z

    .line 395
    .line 396
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    iget-object v2, v2, Lfa/e;->b:Lz3/w;

    .line 403
    .line 404
    iget-object v3, v2, Lz3/w;->d:Lz3/y;

    .line 405
    .line 406
    iget-object v4, v3, Lz3/y;->n:Landroid/net/Uri;

    .line 407
    .line 408
    if-eqz v4, :cond_d

    .line 409
    .line 410
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v7

    .line 414
    goto :goto_4

    .line 415
    :cond_d
    const/4 v7, 0x0

    .line 416
    :goto_4
    iget-object v3, v3, Lz3/y;->J:Landroid/os/Bundle;

    .line 417
    .line 418
    if-eqz v3, :cond_e

    .line 419
    .line 420
    invoke-virtual {v3, v15}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 421
    .line 422
    .line 423
    move-result v4

    .line 424
    if-ne v4, v10, :cond_e

    .line 425
    .line 426
    invoke-virtual {v3, v15}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 427
    .line 428
    .line 429
    move-result-wide v8

    .line 430
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 435
    .line 436
    .line 437
    move-result-wide v8

    .line 438
    invoke-static {v8, v9}, Li7/a;->i(J)Z

    .line 439
    .line 440
    .line 441
    move-result v6

    .line 442
    if-eqz v6, :cond_e

    .line 443
    .line 444
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 445
    .line 446
    .line 447
    move-result-wide v6

    .line 448
    invoke-static {v6, v7}, Li7/a;->f(J)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v7

    .line 452
    :cond_e
    iget-object v4, v1, Lga/k;->u:Landroid/content/Context;

    .line 453
    .line 454
    if-eqz v3, :cond_f

    .line 455
    .line 456
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 457
    .line 458
    .line 459
    move-result-object v6

    .line 460
    invoke-virtual {v6, v14}, Landroid/content/res/Resources;->getColor(I)I

    .line 461
    .line 462
    .line 463
    move-result v6

    .line 464
    invoke-virtual {v3, v13, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 465
    .line 466
    .line 467
    move-result v6

    .line 468
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 469
    .line 470
    .line 471
    move-result-object v6

    .line 472
    goto :goto_5

    .line 473
    :cond_f
    const/4 v6, 0x0

    .line 474
    :goto_5
    if-nez v6, :cond_10

    .line 475
    .line 476
    goto :goto_6

    .line 477
    :cond_10
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 478
    .line 479
    .line 480
    move-result v8

    .line 481
    if-ne v8, v12, :cond_11

    .line 482
    .line 483
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 484
    .line 485
    .line 486
    move-result-object v4

    .line 487
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getColor(I)I

    .line 488
    .line 489
    .line 490
    move-result v4

    .line 491
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 492
    .line 493
    .line 494
    move-result-object v6

    .line 495
    :cond_11
    :goto_6
    iget-object v4, v1, Lga/k;->v:Lq8/Bd;

    .line 496
    .line 497
    invoke-virtual {v4, v2}, Lq8/Bd;->q0(Lz3/w;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v4, v7}, Lq8/Bd;->setArtworkUrl(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 504
    .line 505
    .line 506
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 507
    .line 508
    .line 509
    move-result v6

    .line 510
    int-to-long v6, v6

    .line 511
    invoke-static {v6, v7}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    invoke-virtual {v4, v6}, Lq8/Bd;->setArtworkBGColor(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v4, v5}, Lq8/Bd;->o0(Lcom/apple/android/music/player/e1;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v4, v0}, Lq8/Bd;->setEditable(Z)V

    .line 522
    .line 523
    .line 524
    const/4 v0, 0x0

    .line 525
    if-eqz v3, :cond_12

    .line 526
    .line 527
    invoke-virtual {v3, v11, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    if-ne v3, v10, :cond_12

    .line 532
    .line 533
    goto :goto_7

    .line 534
    :cond_12
    move v10, v0

    .line 535
    :goto_7
    invoke-virtual {v4, v10}, Lq8/Bd;->p0(Z)V

    .line 536
    .line 537
    .line 538
    iget-object v0, v4, Lq8/Bd;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 539
    .line 540
    const v3, 0x7f0a091c

    .line 541
    .line 542
    .line 543
    invoke-virtual {v0, v3, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    new-instance v1, Lga/j;

    .line 547
    .line 548
    invoke-direct {v1, v5, v2}, Lga/j;-><init>(Lcom/apple/android/music/player/e1;Lz3/w;)V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 552
    .line 553
    .line 554
    return-void

    .line 555
    :cond_13
    const/4 v0, 0x0

    .line 556
    instance-of v3, v1, Lga/d;

    .line 557
    .line 558
    if-eqz v3, :cond_1a

    .line 559
    .line 560
    check-cast v1, Lga/d;

    .line 561
    .line 562
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    iget-object v2, v5, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 566
    .line 567
    if-eqz v2, :cond_14

    .line 568
    .line 569
    iget v3, v2, Lcom/apple/android/music/player/Y0;->H:I

    .line 570
    .line 571
    if-eqz v3, :cond_14

    .line 572
    .line 573
    move v3, v10

    .line 574
    goto :goto_8

    .line 575
    :cond_14
    move v3, v0

    .line 576
    :goto_8
    if-eqz v2, :cond_15

    .line 577
    .line 578
    iget-boolean v4, v2, Lcom/apple/android/music/player/Y0;->a:Z

    .line 579
    .line 580
    if-eqz v4, :cond_15

    .line 581
    .line 582
    move v4, v10

    .line 583
    goto :goto_9

    .line 584
    :cond_15
    move v4, v0

    .line 585
    :goto_9
    if-eqz v2, :cond_16

    .line 586
    .line 587
    iget-boolean v5, v2, Lcom/apple/android/music/player/Y0;->Q:Z

    .line 588
    .line 589
    if-nez v5, :cond_16

    .line 590
    .line 591
    move v5, v10

    .line 592
    goto :goto_a

    .line 593
    :cond_16
    move v5, v0

    .line 594
    :goto_a
    if-eqz v2, :cond_17

    .line 595
    .line 596
    iget v2, v2, Lcom/apple/android/music/player/Y0;->L:I

    .line 597
    .line 598
    if-eq v2, v10, :cond_17

    .line 599
    .line 600
    move v2, v10

    .line 601
    goto :goto_b

    .line 602
    :cond_17
    move v2, v0

    .line 603
    :goto_b
    if-nez v4, :cond_19

    .line 604
    .line 605
    if-nez v3, :cond_19

    .line 606
    .line 607
    if-nez v2, :cond_19

    .line 608
    .line 609
    if-eqz v5, :cond_18

    .line 610
    .line 611
    goto :goto_c

    .line 612
    :cond_18
    move v10, v0

    .line 613
    :cond_19
    :goto_c
    iget-object v0, v1, Lga/d;->u:Lq8/B3;

    .line 614
    .line 615
    invoke-virtual {v0, v10}, Lq8/B3;->o0(Z)V

    .line 616
    .line 617
    .line 618
    return-void

    .line 619
    :cond_1a
    instance-of v0, v1, Lga/m;

    .line 620
    .line 621
    if-eqz v0, :cond_1b

    .line 622
    .line 623
    instance-of v0, v2, Lfa/g;

    .line 624
    .line 625
    if-eqz v0, :cond_1b

    .line 626
    .line 627
    check-cast v1, Lga/m;

    .line 628
    .line 629
    check-cast v2, Lfa/g;

    .line 630
    .line 631
    invoke-static {v2, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    iget-object v0, v1, Lga/m;->u:Lq8/Sb;

    .line 638
    .line 639
    invoke-virtual {v0, v8}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 640
    .line 641
    .line 642
    iget-object v1, v2, Lfa/g;->b:Landroidx/lifecycle/H;

    .line 643
    .line 644
    invoke-virtual {v0, v1}, Lq8/Sb;->o0(Landroidx/lifecycle/H;)V

    .line 645
    .line 646
    .line 647
    :cond_1b
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 5

    .line 1
    iget-object v0, p0, Lea/a;->e:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lea/a;->j:Lcom/apple/android/music/player/E0;

    .line 4
    .line 5
    const-string v2, "inflate(...)"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lea/a;->i:Landroid/view/LayoutInflater;

    .line 9
    .line 10
    packed-switch p2, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    :pswitch_0
    new-instance p0, Ljava/lang/Exception;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :pswitch_1
    const p0, 0x7f0d052e

    .line 20
    .line 21
    .line 22
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    check-cast p0, Lq8/Sb;

    .line 30
    .line 31
    new-instance p1, Lga/m;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lga/m;-><init>(Lq8/Sb;)V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :pswitch_2
    const p0, 0x7f0d0494

    .line 38
    .line 39
    .line 40
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p0, Lq8/Ca;

    .line 48
    .line 49
    new-instance p1, Lga/i;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lga/i;-><init>(Lq8/Ca;)V

    .line 52
    .line 53
    .line 54
    return-object p1

    .line 55
    :pswitch_3
    const p0, 0x7f0d0215

    .line 56
    .line 57
    .line 58
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast p0, Lq8/B3;

    .line 66
    .line 67
    new-instance p1, Lga/d;

    .line 68
    .line 69
    invoke-direct {p1, p0}, Lga/d;-><init>(Lq8/B3;)V

    .line 70
    .line 71
    .line 72
    return-object p1

    .line 73
    :pswitch_4
    const p0, 0x7f0d03b3

    .line 74
    .line 75
    .line 76
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast p0, Lq8/B6;

    .line 84
    .line 85
    new-instance p1, Lga/b;

    .line 86
    .line 87
    invoke-direct {p1, p0}, Lga/h;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 88
    .line 89
    .line 90
    return-object p1

    .line 91
    :pswitch_5
    const p0, 0x7f0d03b6

    .line 92
    .line 93
    .line 94
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    check-cast p0, Lq8/H6;

    .line 102
    .line 103
    new-instance p1, Lga/c;

    .line 104
    .line 105
    invoke-direct {p1, p0}, Lga/c;-><init>(Lq8/H6;)V

    .line 106
    .line 107
    .line 108
    return-object p1

    .line 109
    :pswitch_6
    const p0, 0x7f0d0157

    .line 110
    .line 111
    .line 112
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    check-cast p0, Lq8/d1;

    .line 120
    .line 121
    new-instance p1, Lga/a;

    .line 122
    .line 123
    invoke-direct {p1, p0}, Lga/a;-><init>(Lq8/d1;)V

    .line 124
    .line 125
    .line 126
    return-object p1

    .line 127
    :pswitch_7
    iget-object p0, p0, Lea/a;->h:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->getSharePlayConnected()Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_0

    .line 134
    .line 135
    const p0, 0x7f0d0747

    .line 136
    .line 137
    .line 138
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    check-cast p0, Lq8/Dd;

    .line 146
    .line 147
    new-instance p1, Lga/p;

    .line 148
    .line 149
    invoke-direct {p1, v0, p0}, Lga/p;-><init>(Landroid/content/Context;Lq8/Dd;)V

    .line 150
    .line 151
    .line 152
    return-object p1

    .line 153
    :cond_0
    const p0, 0x7f0d0746

    .line 154
    .line 155
    .line 156
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    check-cast p0, Lq8/Bd;

    .line 164
    .line 165
    new-instance p1, Lga/k;

    .line 166
    .line 167
    invoke-direct {p1, v0, p0, p2}, Lga/k;-><init>(Landroid/content/Context;Lq8/Bd;I)V

    .line 168
    .line 169
    .line 170
    return-object p1

    .line 171
    :pswitch_8
    const p0, 0x7f0d03b5

    .line 172
    .line 173
    .line 174
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    check-cast p0, Lq8/F6;

    .line 182
    .line 183
    new-instance p1, Lga/l;

    .line 184
    .line 185
    invoke-direct {p1, p0}, Lga/l;-><init>(Lq8/F6;)V

    .line 186
    .line 187
    .line 188
    return-object p1

    .line 189
    :pswitch_9
    const p0, 0x7f0d073c

    .line 190
    .line 191
    .line 192
    invoke-static {v4, p0, p1, v3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    check-cast p0, Lq8/dd;

    .line 200
    .line 201
    new-instance p1, Lga/g;

    .line 202
    .line 203
    invoke-direct {p1, v0, p0}, Lga/g;-><init>(Landroid/content/Context;Lq8/dd;)V

    .line 204
    .line 205
    .line 206
    return-object p1

    .line 207
    :pswitch_a
    sget-object p0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 208
    .line 209
    const p2, 0x7f0d03b4

    .line 210
    .line 211
    .line 212
    invoke-static {v4, p2, p1, v3, p0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    check-cast p0, Lq8/D6;

    .line 220
    .line 221
    new-instance p1, Lga/e;

    .line 222
    .line 223
    invoke-direct {p1, p0}, Lga/e;-><init>(Lq8/D6;)V

    .line 224
    .line 225
    .line 226
    return-object p1

    .line 227
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_7
        :pswitch_4
        :pswitch_7
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final x(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lfa/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 4
    .line 5
    :cond_0
    check-cast p1, Ljava/util/Collection;

    .line 6
    .line 7
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    move v1, v0

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    add-int/lit8 v4, v1, 0x1

    .line 31
    .line 32
    if-ltz v1, :cond_2

    .line 33
    .line 34
    check-cast v2, Lfa/a;

    .line 35
    .line 36
    instance-of v2, v2, Lfa/e;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    iput v1, p0, Lea/a;->m:I

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v1, v4

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {}, Lbi/o;->z()V

    .line 46
    .line 47
    .line 48
    throw v3

    .line 49
    :cond_3
    :goto_1
    iget-object p1, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_6

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    add-int/lit8 v2, v0, 0x1

    .line 66
    .line 67
    if-ltz v0, :cond_5

    .line 68
    .line 69
    check-cast v1, Lfa/a;

    .line 70
    .line 71
    instance-of v4, v1, Lfa/c;

    .line 72
    .line 73
    if-eqz v4, :cond_4

    .line 74
    .line 75
    iget v1, v1, Lfa/a;->a:I

    .line 76
    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    iput v0, p0, Lea/a;->n:I

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    move v0, v2

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    invoke-static {}, Lbi/o;->z()V

    .line 85
    .line 86
    .line 87
    throw v3

    .line 88
    :cond_6
    :goto_3
    iget-object p1, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/v;->x(Ljava/util/List;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public final y(I)Ljava/lang/Integer;
    .locals 2

    .line 1
    if-ltz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Lfa/d;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lfa/a;

    .line 17
    .line 18
    instance-of v0, p0, Lfa/c;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    check-cast p0, Lfa/c;

    .line 23
    .line 24
    iget p0, p0, Lfa/c;->b:I

    .line 25
    .line 26
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string v0, "position ("

    .line 34
    .line 35
    const-string v1, ") is not a header"

    .line 36
    .line 37
    invoke-static {p1, v0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 46
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final z(I)I
    .locals 5

    .line 1
    iget-object p0, p0, Lea/a;->l:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_3

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    add-int/lit8 v4, v1, 0x1

    .line 21
    .line 22
    if-ltz v1, :cond_2

    .line 23
    .line 24
    check-cast v3, Lfa/a;

    .line 25
    .line 26
    instance-of v3, v3, Lfa/e;

    .line 27
    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    :cond_0
    if-ne v1, p1, :cond_1

    .line 33
    .line 34
    return v2

    .line 35
    :cond_1
    move v1, v4

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {}, Lbi/o;->z()V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    throw p0

    .line 42
    :cond_3
    return v0
.end method
