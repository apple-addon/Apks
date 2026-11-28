.class public final LIa/a;
.super Lcom/airbnb/epoxy/C;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/C<",
        "Lcom/airbnb/epoxy/w;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic h:LIa/c;

.field public final synthetic j:LIa/b$a;


# direct methods
.method public constructor <init>(LIa/b$a;LIa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LIa/a;->j:LIa/b$a;

    .line 2
    .line 3
    iput-object p2, p0, LIa/a;->h:LIa/c;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    const-class p2, Lcom/airbnb/epoxy/w;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lcom/airbnb/epoxy/C;-><init>(Lcom/airbnb/epoxy/r;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final D(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 1

    .line 1
    iget-object p0, p0, LIa/a;->h:LIa/c;

    .line 2
    .line 3
    sget-object p3, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    const/4 p3, 0x1

    .line 6
    iput-boolean p3, p0, LIa/c;->c:Z

    .line 7
    .line 8
    invoke-static {p4}, LIa/d$a;->a(Lcom/airbnb/epoxy/w;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    iget-object p0, p0, LIa/c;->d:LHa/a;

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-ne p2, v0, :cond_4

    .line 16
    .line 17
    if-eqz p4, :cond_0

    .line 18
    .line 19
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p2, 0x0

    .line 25
    :goto_0
    if-eqz p2, :cond_3

    .line 26
    .line 27
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-nez p2, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    if-eqz p2, :cond_2

    .line 45
    .line 46
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-ne p2, p3, :cond_2

    .line 51
    .line 52
    if-eqz p0, :cond_7

    .line 53
    .line 54
    invoke-interface {p0, p4, p1}, LHa/a;->onDeleteFromLibraryItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    if-eqz p2, :cond_7

    .line 63
    .line 64
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    if-ne p2, p3, :cond_7

    .line 69
    .line 70
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    if-eqz p2, :cond_7

    .line 75
    .line 76
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-nez p2, :cond_7

    .line 81
    .line 82
    if-eqz p0, :cond_7

    .line 83
    .line 84
    invoke-interface {p0, p4, p1}, LHa/a;->onDownloadItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    :goto_1
    if-eqz p0, :cond_7

    .line 89
    .line 90
    invoke-interface {p0, p4, p1}, LHa/a;->onAddToLibraryItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    sget-object p2, Lia/a;->f:LJ4/x;

    .line 95
    .line 96
    if-eqz p2, :cond_5

    .line 97
    .line 98
    invoke-virtual {p2}, LJ4/B;->g()Landroid/os/Bundle;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    const-string p3, "getSessionExtras(...)"

    .line 103
    .line 104
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    const-string p3, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 108
    .line 109
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    const/4 p2, 0x0

    .line 115
    :goto_2
    if-eqz p2, :cond_6

    .line 116
    .line 117
    if-eqz p0, :cond_7

    .line 118
    .line 119
    invoke-interface {p0, p4, p1}, LHa/a;->onAddToQueueItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_6
    if-eqz p0, :cond_7

    .line 124
    .line 125
    invoke-interface {p0, p4, p1}, LHa/a;->onPlayNextItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 126
    .line 127
    .line 128
    :cond_7
    return-void
.end method

.method public final E(Lcom/airbnb/epoxy/w;Landroid/view/View;FLandroid/graphics/Canvas;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Landroid/view/View;",
            "F",
            "Landroid/graphics/Canvas;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LIa/a;->h:LIa/c;

    .line 2
    .line 3
    sget-object v0, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v2, "getSessionExtras(...)"

    .line 15
    .line 16
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v2, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v1

    .line 27
    :goto_0
    iget-boolean v2, p0, LIa/c;->c:Z

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    goto/16 :goto_10

    .line 32
    .line 33
    :cond_1
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/high16 v3, 0x3f800000    # 1.0f

    .line 38
    .line 39
    cmpg-float v2, v2, v3

    .line 40
    .line 41
    iget-object v3, p0, LIa/c;->a:Landroid/graphics/drawable/ColorDrawable;

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x1

    .line 45
    if-nez v2, :cond_3

    .line 46
    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    invoke-virtual {v3, v2, v6, v7, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 66
    .line 67
    .line 68
    :cond_2
    iput-boolean v5, p0, LIa/c;->c:Z

    .line 69
    .line 70
    goto/16 :goto_5

    .line 71
    .line 72
    :cond_3
    iput-boolean v1, p0, LIa/c;->c:Z

    .line 73
    .line 74
    cmpg-float v2, p3, v4

    .line 75
    .line 76
    const-string v6, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"

    .line 77
    .line 78
    if-gez v2, :cond_a

    .line 79
    .line 80
    if-eqz p2, :cond_c

    .line 81
    .line 82
    invoke-static {p1}, LIa/d$a;->a(Lcom/airbnb/epoxy/w;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-nez v2, :cond_4

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    if-eqz v7, :cond_8

    .line 94
    .line 95
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    if-eqz v7, :cond_5

    .line 100
    .line 101
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-nez v7, :cond_5

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    if-eqz v7, :cond_6

    .line 113
    .line 114
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-ne v7, v5, :cond_6

    .line 119
    .line 120
    const v2, 0x7f06041f

    .line 121
    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    if-eqz v7, :cond_7

    .line 129
    .line 130
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-ne v7, v5, :cond_7

    .line 135
    .line 136
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    if-eqz v2, :cond_7

    .line 141
    .line 142
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    if-nez v2, :cond_7

    .line 147
    .line 148
    const v2, 0x7f060420

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_7
    :goto_1
    move v2, v1

    .line 153
    goto :goto_3

    .line 154
    :cond_8
    :goto_2
    const v2, 0x7f06041e

    .line 155
    .line 156
    .line 157
    :goto_3
    if-eqz v2, :cond_9

    .line 158
    .line 159
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-virtual {v6, v2}, Landroid/content/Context;->getColor(I)I

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    invoke-virtual {v3, v2}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 171
    .line 172
    .line 173
    :cond_9
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    int-to-float v6, v6

    .line 182
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 183
    .line 184
    .line 185
    move-result v7

    .line 186
    mul-float/2addr v7, v6

    .line 187
    float-to-int v6, v7

    .line 188
    sub-int/2addr v2, v6

    .line 189
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 194
    .line 195
    .line 196
    move-result v7

    .line 197
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 198
    .line 199
    .line 200
    move-result v8

    .line 201
    invoke-virtual {v3, v2, v6, v7, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 202
    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_a
    if-eqz p2, :cond_c

    .line 206
    .line 207
    if-eqz v0, :cond_b

    .line 208
    .line 209
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    const v7, 0x7f060421

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v7}, Landroid/content/Context;->getColor(I)I

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    goto :goto_4

    .line 221
    :cond_b
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    const v7, 0x7f060422

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2, v7}, Landroid/content/Context;->getColor(I)I

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    :goto_4
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3, v2}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 247
    .line 248
    .line 249
    move-result v7

    .line 250
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 251
    .line 252
    .line 253
    move-result v8

    .line 254
    int-to-float v8, v8

    .line 255
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 256
    .line 257
    .line 258
    move-result v9

    .line 259
    mul-float/2addr v9, v8

    .line 260
    float-to-int v8, v9

    .line 261
    add-int/2addr v7, v8

    .line 262
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    invoke-virtual {v3, v2, v6, v7, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 267
    .line 268
    .line 269
    :cond_c
    :goto_5
    if-eqz p4, :cond_d

    .line 270
    .line 271
    invoke-virtual {v3, p4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 272
    .line 273
    .line 274
    :cond_d
    invoke-static {p1}, LIa/d$a;->a(Lcom/airbnb/epoxy/w;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    cmpg-float v2, p3, v4

    .line 279
    .line 280
    if-gez v2, :cond_12

    .line 281
    .line 282
    const/4 v0, 0x0

    .line 283
    if-eqz p1, :cond_e

    .line 284
    .line 285
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    goto :goto_6

    .line 290
    :cond_e
    move-object v3, v0

    .line 291
    :goto_6
    if-eqz v3, :cond_11

    .line 292
    .line 293
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    if-eqz v3, :cond_f

    .line 298
    .line 299
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    if-nez v3, :cond_f

    .line 304
    .line 305
    goto :goto_7

    .line 306
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    if-eqz v3, :cond_10

    .line 311
    .line 312
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    if-ne v3, v5, :cond_10

    .line 317
    .line 318
    sget-object v0, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 319
    .line 320
    goto :goto_8

    .line 321
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    if-eqz v3, :cond_14

    .line 326
    .line 327
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    if-ne v3, v5, :cond_14

    .line 332
    .line 333
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    if-eqz p1, :cond_14

    .line 338
    .line 339
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 340
    .line 341
    .line 342
    move-result p1

    .line 343
    if-nez p1, :cond_14

    .line 344
    .line 345
    sget-object v0, LIa/d;->c:Landroid/graphics/drawable/Drawable;

    .line 346
    .line 347
    goto :goto_8

    .line 348
    :cond_11
    :goto_7
    sget-object v0, LIa/d;->b:Landroid/graphics/drawable/Drawable;

    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_12
    if-eqz v0, :cond_13

    .line 352
    .line 353
    sget-object v0, LIa/d;->e:Landroid/graphics/drawable/Drawable;

    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_13
    sget-object v0, LIa/d;->d:Landroid/graphics/drawable/Drawable;

    .line 357
    .line 358
    :cond_14
    :goto_8
    if-eqz p2, :cond_15

    .line 359
    .line 360
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 361
    .line 362
    .line 363
    move-result p1

    .line 364
    goto :goto_9

    .line 365
    :cond_15
    move p1, v1

    .line 366
    :goto_9
    if-eqz p2, :cond_16

    .line 367
    .line 368
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 369
    .line 370
    .line 371
    move-result v3

    .line 372
    goto :goto_a

    .line 373
    :cond_16
    move v3, v1

    .line 374
    :goto_a
    sub-int/2addr p1, v3

    .line 375
    if-eqz v0, :cond_17

    .line 376
    .line 377
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    goto :goto_b

    .line 382
    :cond_17
    move v3, v1

    .line 383
    :goto_b
    if-eqz v0, :cond_18

    .line 384
    .line 385
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 386
    .line 387
    .line 388
    move-result v4

    .line 389
    goto :goto_c

    .line 390
    :cond_18
    move v4, v1

    .line 391
    :goto_c
    if-eqz p2, :cond_19

    .line 392
    .line 393
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    goto :goto_d

    .line 398
    :cond_19
    move v5, v1

    .line 399
    :goto_d
    const/4 v6, 0x2

    .line 400
    invoke-static {p1, v4, v6, v5}, LG3/f;->a(IIII)I

    .line 401
    .line 402
    .line 403
    move-result p1

    .line 404
    add-int/2addr v4, p1

    .line 405
    iget p0, p0, LIa/c;->b:I

    .line 406
    .line 407
    if-gez v2, :cond_1d

    .line 408
    .line 409
    if-eqz p2, :cond_1a

    .line 410
    .line 411
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    goto :goto_e

    .line 416
    :cond_1a
    move v2, v1

    .line 417
    :goto_e
    if-eqz p2, :cond_1b

    .line 418
    .line 419
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    :cond_1b
    int-to-float p2, v1

    .line 424
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 425
    .line 426
    .line 427
    move-result p3

    .line 428
    mul-float/2addr p3, p2

    .line 429
    float-to-int p2, p3

    .line 430
    sub-int/2addr v2, p2

    .line 431
    add-int/2addr v2, p0

    .line 432
    add-int/2addr v3, v2

    .line 433
    if-eqz v0, :cond_1c

    .line 434
    .line 435
    invoke-virtual {v0, v2, p1, v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 436
    .line 437
    .line 438
    :cond_1c
    if-eqz p4, :cond_22

    .line 439
    .line 440
    if-eqz v0, :cond_22

    .line 441
    .line 442
    invoke-virtual {v0, p4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 443
    .line 444
    .line 445
    return-void

    .line 446
    :cond_1d
    if-eqz p2, :cond_1e

    .line 447
    .line 448
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    goto :goto_f

    .line 453
    :cond_1e
    move v2, v1

    .line 454
    :goto_f
    if-eqz p2, :cond_1f

    .line 455
    .line 456
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 457
    .line 458
    .line 459
    move-result v1

    .line 460
    :cond_1f
    int-to-float p2, v1

    .line 461
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 462
    .line 463
    .line 464
    move-result p3

    .line 465
    mul-float/2addr p3, p2

    .line 466
    float-to-int p2, p3

    .line 467
    add-int/2addr v2, p2

    .line 468
    sub-int/2addr v2, p0

    .line 469
    sub-int p0, v2, v3

    .line 470
    .line 471
    if-eqz v0, :cond_20

    .line 472
    .line 473
    invoke-virtual {v0, p0, p1, v2, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 474
    .line 475
    .line 476
    :cond_20
    if-eqz v0, :cond_21

    .line 477
    .line 478
    const/4 p0, -0x1

    .line 479
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 480
    .line 481
    .line 482
    :cond_21
    if-eqz p4, :cond_22

    .line 483
    .line 484
    if-eqz v0, :cond_22

    .line 485
    .line 486
    invoke-virtual {v0, p4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 487
    .line 488
    .line 489
    :cond_22
    :goto_10
    return-void
.end method

.method public final F()V
    .locals 0

    .line 1
    return-void
.end method

.method public final G(Lcom/airbnb/epoxy/w;Landroid/view/View;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Landroid/view/View;",
            "I)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LIa/a;->h:LIa/c;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, LIa/c;->c:Z

    .line 5
    .line 6
    return-void
.end method

.method public final h(F)F
    .locals 0

    .line 1
    const/high16 p0, 0x41a00000    # 20.0f

    .line 2
    .line 3
    mul-float/2addr p1, p0

    .line 4
    return p1
.end method

.method public final j(F)F
    .locals 0

    .line 1
    const p0, 0x3c23d70a    # 0.01f

    .line 2
    .line 3
    .line 4
    mul-float/2addr p1, p0

    .line 5
    return p1
.end method

.method public final v(Lcom/airbnb/epoxy/J;)F
    .locals 0

    .line 1
    const p0, 0x3f266666    # 0.65f

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final x(Lcom/airbnb/epoxy/w;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object p0, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-void
.end method

.method public final y(Lcom/airbnb/epoxy/w;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LIa/a;->j:LIa/b$a;

    .line 2
    .line 3
    iget-object v0, v0, LIa/b$a;->a:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/airbnb/epoxy/C;->e:Ljava/lang/Class;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    :goto_0
    const/4 v0, 0x0

    .line 28
    if-eqz p0, :cond_c

    .line 29
    .line 30
    sget-object p0, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    invoke-static {p1}, LIa/d$a;->a(Lcom/airbnb/epoxy/w;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_b

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eq p1, v2, :cond_1

    .line 43
    .line 44
    const/4 v1, 0x2

    .line 45
    if-eq p1, v1, :cond_1

    .line 46
    .line 47
    const/16 v1, 0x1e

    .line 48
    .line 49
    if-eq p1, v1, :cond_1

    .line 50
    .line 51
    const/16 v1, 0x1b

    .line 52
    .line 53
    if-ne p1, v1, :cond_b

    .line 54
    .line 55
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    const-string v4, "subscription"

    .line 72
    .line 73
    invoke-interface {v3, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    move v3, v0

    .line 79
    :goto_1
    const/4 v4, 0x0

    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlayParams()Lcom/apple/android/music/mediaapi/models/internals/PlayParams;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    move-object p1, v4

    .line 88
    :goto_2
    if-eqz p1, :cond_4

    .line 89
    .line 90
    move p1, v2

    .line 91
    goto :goto_3

    .line 92
    :cond_4
    move p1, v0

    .line 93
    :goto_3
    instance-of v5, v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 94
    .line 95
    if-eqz v5, :cond_5

    .line 96
    .line 97
    move-object v4, v1

    .line 98
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 99
    .line 100
    :cond_5
    if-eqz v4, :cond_6

    .line 101
    .line 102
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isAvailable()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    goto :goto_4

    .line 107
    :cond_6
    move v1, v0

    .line 108
    :goto_4
    if-nez v3, :cond_7

    .line 109
    .line 110
    if-nez p1, :cond_7

    .line 111
    .line 112
    if-eqz v1, :cond_b

    .line 113
    .line 114
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_a

    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_8

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-nez p1, :cond_8

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_9

    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-ne p1, v2, :cond_9

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-eqz p1, :cond_b

    .line 151
    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    if-ne p1, v2, :cond_b

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-eqz p0, :cond_b

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    if-nez p0, :cond_b

    .line 169
    .line 170
    :cond_a
    :goto_5
    move p0, v2

    .line 171
    goto :goto_6

    .line 172
    :cond_b
    move p0, v0

    .line 173
    :goto_6
    if-eqz p0, :cond_c

    .line 174
    .line 175
    return v2

    .line 176
    :cond_c
    return v0
.end method

.method public final z()I
    .locals 2

    .line 1
    sget-object p0, Lia/a;->f:LJ4/x;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v1, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p0, v0

    .line 18
    :goto_0
    if-eqz p0, :cond_1

    .line 19
    .line 20
    const/16 p0, 0xc

    .line 21
    .line 22
    :goto_1
    invoke-static {v0, p0}, Landroidx/recyclerview/widget/p$d;->n(II)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_1
    const/4 p0, 0x4

    .line 28
    goto :goto_1
.end method
