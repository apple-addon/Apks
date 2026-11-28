.class public final Lcom/apple/android/music/s1;
.super Lcom/airbnb/epoxy/l;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/N;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/l;",
        "Lcom/airbnb/epoxy/N<",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public H:Ljava/lang/String;

.field public L:Ljava/lang/String;

.field public M:Ljava/lang/Integer;

.field public Q:Ljava/lang/String;

.field public T:I

.field public U:F

.field public V:I

.field public W:Ljava/lang/Boolean;

.field public X:J

.field public Y:Z

.field public Z:Z

.field public a0:Z

.field public b0:Z

.field public c0:Z

.field public k:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/s1;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/airbnb/epoxy/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/i0<",
            "Lcom/apple/android/music/s1;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/l;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic G(FFIILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p5, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    return-void
.end method

.method public final H(ILcom/airbnb/epoxy/u;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p2, p1}, Lcom/airbnb/epoxy/i0;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K(Landroidx/databinding/ViewDataBinding;)V
    .locals 3

    .line 1
    const/16 v0, 0xbe

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_13

    .line 10
    .line 11
    const/16 v0, 0x1a

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_12

    .line 20
    .line 21
    const/16 v0, 0x143

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_11

    .line 29
    .line 30
    const/16 v0, 0x1c

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_10

    .line 37
    .line 38
    const/16 v0, 0x44

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p1, v0, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_f

    .line 47
    .line 48
    const/16 v0, 0x1b9

    .line 49
    .line 50
    iget-object v2, p0, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p1, v0, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_e

    .line 57
    .line 58
    const/16 v0, 0x150

    .line 59
    .line 60
    iget-object v2, p0, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {p1, v0, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_d

    .line 67
    .line 68
    const/16 v0, 0x1a8

    .line 69
    .line 70
    iget-object v2, p0, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, v0, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_c

    .line 77
    .line 78
    const/16 v0, 0x92

    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_b

    .line 85
    .line 86
    iget v0, p0, Lcom/apple/android/music/s1;->T:I

    .line 87
    .line 88
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const/16 v1, 0x83

    .line 93
    .line 94
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_a

    .line 99
    .line 100
    iget v0, p0, Lcom/apple/android/music/s1;->U:F

    .line 101
    .line 102
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const/16 v1, 0xba

    .line 107
    .line 108
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_9

    .line 113
    .line 114
    iget v0, p0, Lcom/apple/android/music/s1;->V:I

    .line 115
    .line 116
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const/16 v1, 0x38

    .line 121
    .line 122
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_8

    .line 127
    .line 128
    const/16 v0, 0xfd

    .line 129
    .line 130
    iget-object v1, p0, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    iget-wide v0, p0, Lcom/apple/android/music/s1;->X:J

    .line 139
    .line 140
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const/16 v1, 0x140

    .line 145
    .line 146
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_6

    .line 151
    .line 152
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->Y:Z

    .line 153
    .line 154
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const/16 v1, 0xab

    .line 159
    .line 160
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_5

    .line 165
    .line 166
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->Z:Z

    .line 167
    .line 168
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    const/16 v1, 0xcd

    .line 173
    .line 174
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_4

    .line 179
    .line 180
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->a0:Z

    .line 181
    .line 182
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const/16 v1, 0xe0

    .line 187
    .line 188
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_3

    .line 193
    .line 194
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->b0:Z

    .line 195
    .line 196
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    const/16 v1, 0xdf

    .line 201
    .line 202
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-eqz v0, :cond_2

    .line 207
    .line 208
    iget-boolean p0, p0, Lcom/apple/android/music/s1;->c0:Z

    .line 209
    .line 210
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    const/16 v0, 0xe4

    .line 215
    .line 216
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result p0

    .line 220
    if-eqz p0, :cond_1

    .line 221
    .line 222
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 223
    .line 224
    const/16 v0, 0xf0

    .line 225
    .line 226
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result p0

    .line 230
    if-eqz p0, :cond_0

    .line 231
    .line 232
    return-void

    .line 233
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 234
    .line 235
    const-string p1, "The attribute isNowPlaying was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 236
    .line 237
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw p0

    .line 241
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 242
    .line 243
    const-string p1, "The attribute isGreyedOut was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 244
    .line 245
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw p0

    .line 249
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 250
    .line 251
    const-string p1, "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 252
    .line 253
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    throw p0

    .line 257
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 258
    .line 259
    const-string p1, "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 260
    .line 261
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    throw p0

    .line 265
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 266
    .line 267
    const-string p1, "The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 268
    .line 269
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw p0

    .line 273
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 274
    .line 275
    const-string p1, "The attribute hideEndMargin was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 276
    .line 277
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    throw p0

    .line 281
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 282
    .line 283
    const-string p1, "The attribute persistentId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 284
    .line 285
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    throw p0

    .line 289
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 290
    .line 291
    const-string p1, "The attribute isSelected was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 292
    .line 293
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw p0

    .line 297
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 298
    .line 299
    const-string p1, "The attribute buttonDownloadState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 300
    .line 301
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw p0

    .line 305
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 306
    .line 307
    const-string p1, "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 308
    .line 309
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw p0

    .line 313
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 314
    .line 315
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 316
    .line 317
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw p0

    .line 321
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 322
    .line 323
    const-string p1, "The attribute footnote was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 324
    .line 325
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw p0

    .line 329
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 330
    .line 331
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 332
    .line 333
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    throw p0

    .line 337
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 338
    .line 339
    const-string p1, "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 340
    .line 341
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    throw p0

    .line 345
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 346
    .line 347
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 348
    .line 349
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw p0

    .line 353
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 354
    .line 355
    const-string p1, "The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 356
    .line 357
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    throw p0

    .line 361
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 362
    .line 363
    const-string p1, "The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 364
    .line 365
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    throw p0

    .line 369
    :cond_11
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 370
    .line 371
    const-string p1, "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 372
    .line 373
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    throw p0

    .line 377
    :cond_12
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 378
    .line 379
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 380
    .line 381
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    throw p0

    .line 385
    :cond_13
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 386
    .line 387
    const-string p1, "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 388
    .line 389
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/s1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/s1;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/s1;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p1, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0xbe

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_4

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    iget-object v0, p1, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/16 v0, 0x1a

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object v1, p1, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_6

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_5
    iget-object v0, p1, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    :goto_2
    const/16 v0, 0x44

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    iget-object v1, p1, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_8

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_7
    iget-object v0, p1, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v0, :cond_8

    .line 99
    .line 100
    :goto_3
    const/16 v0, 0x1b9

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 108
    .line 109
    if-eqz v0, :cond_9

    .line 110
    .line 111
    iget-object v1, p1, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_a

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_9
    iget-object v0, p1, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 121
    .line 122
    if-eqz v0, :cond_a

    .line 123
    .line 124
    :goto_4
    const/16 v0, 0x150

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v0, :cond_b

    .line 134
    .line 135
    iget-object v1, p1, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_c

    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_b
    iget-object v0, p1, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v0, :cond_c

    .line 147
    .line 148
    :goto_5
    const/16 v0, 0x1a8

    .line 149
    .line 150
    iget-object v1, p0, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    :cond_c
    iget v0, p0, Lcom/apple/android/music/s1;->T:I

    .line 156
    .line 157
    iget v1, p1, Lcom/apple/android/music/s1;->T:I

    .line 158
    .line 159
    if-eq v0, v1, :cond_d

    .line 160
    .line 161
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    const/16 v1, 0x83

    .line 166
    .line 167
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    :cond_d
    iget v0, p1, Lcom/apple/android/music/s1;->U:F

    .line 171
    .line 172
    iget v1, p0, Lcom/apple/android/music/s1;->U:F

    .line 173
    .line 174
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_e

    .line 179
    .line 180
    iget v0, p0, Lcom/apple/android/music/s1;->U:F

    .line 181
    .line 182
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const/16 v1, 0xba

    .line 187
    .line 188
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    :cond_e
    iget v0, p0, Lcom/apple/android/music/s1;->V:I

    .line 192
    .line 193
    iget v1, p1, Lcom/apple/android/music/s1;->V:I

    .line 194
    .line 195
    if-eq v0, v1, :cond_f

    .line 196
    .line 197
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    const/16 v1, 0x38

    .line 202
    .line 203
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    :cond_f
    iget-object v0, p0, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 207
    .line 208
    if-eqz v0, :cond_10

    .line 209
    .line 210
    iget-object v1, p1, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-nez v0, :cond_11

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_10
    iget-object v0, p1, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 220
    .line 221
    if-eqz v0, :cond_11

    .line 222
    .line 223
    :goto_6
    const/16 v0, 0xfd

    .line 224
    .line 225
    iget-object v1, p0, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 226
    .line 227
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    :cond_11
    iget-wide v0, p0, Lcom/apple/android/music/s1;->X:J

    .line 231
    .line 232
    iget-wide v2, p1, Lcom/apple/android/music/s1;->X:J

    .line 233
    .line 234
    cmp-long v2, v0, v2

    .line 235
    .line 236
    if-eqz v2, :cond_12

    .line 237
    .line 238
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    const/16 v1, 0x140

    .line 243
    .line 244
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    :cond_12
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->Y:Z

    .line 248
    .line 249
    iget-boolean v1, p1, Lcom/apple/android/music/s1;->Y:Z

    .line 250
    .line 251
    if-eq v0, v1, :cond_13

    .line 252
    .line 253
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    const/16 v1, 0xab

    .line 258
    .line 259
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    :cond_13
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->Z:Z

    .line 263
    .line 264
    iget-boolean v1, p1, Lcom/apple/android/music/s1;->Z:Z

    .line 265
    .line 266
    if-eq v0, v1, :cond_14

    .line 267
    .line 268
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    const/16 v1, 0xcd

    .line 273
    .line 274
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    :cond_14
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->a0:Z

    .line 278
    .line 279
    iget-boolean v1, p1, Lcom/apple/android/music/s1;->a0:Z

    .line 280
    .line 281
    if-eq v0, v1, :cond_15

    .line 282
    .line 283
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    const/16 v1, 0xe0

    .line 288
    .line 289
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    :cond_15
    iget-boolean v0, p0, Lcom/apple/android/music/s1;->b0:Z

    .line 293
    .line 294
    iget-boolean v1, p1, Lcom/apple/android/music/s1;->b0:Z

    .line 295
    .line 296
    if-eq v0, v1, :cond_16

    .line 297
    .line 298
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    const/16 v1, 0xdf

    .line 303
    .line 304
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    :cond_16
    iget-boolean p0, p0, Lcom/apple/android/music/s1;->c0:Z

    .line 308
    .line 309
    iget-boolean p1, p1, Lcom/apple/android/music/s1;->c0:Z

    .line 310
    .line 311
    if-eq p0, p1, :cond_17

    .line 312
    .line 313
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    const/16 p1, 0xe4

    .line 318
    .line 319
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    :cond_17
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p2, p1}, Lcom/airbnb/epoxy/b0;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const-string p2, "The model was changed during the bind call."

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    const-string p2, "The model was changed between being added to the controller and being bound."

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_5

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/s1;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :cond_2
    check-cast p1, Lcom/apple/android/music/s1;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    move v1, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_3
    move v1, v2

    .line 30
    :goto_0
    iget-object v3, p1, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 31
    .line 32
    if-nez v3, :cond_4

    .line 33
    .line 34
    move v3, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_4
    move v3, v2

    .line 37
    :goto_1
    if-eq v1, v3, :cond_5

    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 42
    .line 43
    if-nez v1, :cond_6

    .line 44
    .line 45
    move v1, v0

    .line 46
    goto :goto_2

    .line 47
    :cond_6
    move v1, v2

    .line 48
    :goto_2
    iget-object v3, p1, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 49
    .line 50
    if-nez v3, :cond_7

    .line 51
    .line 52
    move v3, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_7
    move v3, v2

    .line 55
    :goto_3
    if-eq v1, v3, :cond_8

    .line 56
    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v1, :cond_9

    .line 62
    .line 63
    iget-object v3, p1, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_a

    .line 70
    .line 71
    goto/16 :goto_4

    .line 72
    .line 73
    :cond_9
    iget-object v1, p1, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v1, :cond_a

    .line 76
    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v1, :cond_b

    .line 82
    .line 83
    iget-object v3, p1, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_c

    .line 90
    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_b
    iget-object v1, p1, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v1, :cond_c

    .line 96
    .line 97
    goto/16 :goto_4

    .line 98
    .line 99
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 100
    .line 101
    if-eqz v1, :cond_d

    .line 102
    .line 103
    iget-object v3, p1, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_e

    .line 110
    .line 111
    goto/16 :goto_4

    .line 112
    .line 113
    :cond_d
    iget-object v1, p1, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v1, :cond_e

    .line 116
    .line 117
    goto/16 :goto_4

    .line 118
    .line 119
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 120
    .line 121
    if-eqz v1, :cond_f

    .line 122
    .line 123
    iget-object v3, p1, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_10

    .line 130
    .line 131
    goto/16 :goto_4

    .line 132
    .line 133
    :cond_f
    iget-object v1, p1, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 134
    .line 135
    if-eqz v1, :cond_10

    .line 136
    .line 137
    goto/16 :goto_4

    .line 138
    .line 139
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 140
    .line 141
    if-eqz v1, :cond_11

    .line 142
    .line 143
    iget-object v3, p1, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-nez v1, :cond_12

    .line 150
    .line 151
    goto/16 :goto_4

    .line 152
    .line 153
    :cond_11
    iget-object v1, p1, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 154
    .line 155
    if-eqz v1, :cond_12

    .line 156
    .line 157
    goto/16 :goto_4

    .line 158
    .line 159
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 160
    .line 161
    if-eqz v1, :cond_13

    .line 162
    .line 163
    iget-object v3, p1, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-nez v1, :cond_14

    .line 170
    .line 171
    goto/16 :goto_4

    .line 172
    .line 173
    :cond_13
    iget-object v1, p1, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 174
    .line 175
    if-eqz v1, :cond_14

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_14
    iget v1, p0, Lcom/apple/android/music/s1;->T:I

    .line 179
    .line 180
    iget v3, p1, Lcom/apple/android/music/s1;->T:I

    .line 181
    .line 182
    if-eq v1, v3, :cond_15

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_15
    iget v1, p1, Lcom/apple/android/music/s1;->U:F

    .line 186
    .line 187
    iget v3, p0, Lcom/apple/android/music/s1;->U:F

    .line 188
    .line 189
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_16

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_16
    iget v1, p0, Lcom/apple/android/music/s1;->V:I

    .line 197
    .line 198
    iget v3, p1, Lcom/apple/android/music/s1;->V:I

    .line 199
    .line 200
    if-eq v1, v3, :cond_17

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_17
    iget-object v1, p0, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 204
    .line 205
    if-eqz v1, :cond_18

    .line 206
    .line 207
    iget-object v3, p1, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 208
    .line 209
    invoke-virtual {v1, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-nez v1, :cond_19

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_18
    iget-object v1, p1, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 217
    .line 218
    if-eqz v1, :cond_19

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_19
    iget-wide v3, p0, Lcom/apple/android/music/s1;->X:J

    .line 222
    .line 223
    iget-wide v5, p1, Lcom/apple/android/music/s1;->X:J

    .line 224
    .line 225
    cmp-long v1, v3, v5

    .line 226
    .line 227
    if-eqz v1, :cond_1a

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_1a
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->Y:Z

    .line 231
    .line 232
    iget-boolean v3, p1, Lcom/apple/android/music/s1;->Y:Z

    .line 233
    .line 234
    if-eq v1, v3, :cond_1b

    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_1b
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->Z:Z

    .line 238
    .line 239
    iget-boolean v3, p1, Lcom/apple/android/music/s1;->Z:Z

    .line 240
    .line 241
    if-eq v1, v3, :cond_1c

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_1c
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->a0:Z

    .line 245
    .line 246
    iget-boolean v3, p1, Lcom/apple/android/music/s1;->a0:Z

    .line 247
    .line 248
    if-eq v1, v3, :cond_1d

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_1d
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->b0:Z

    .line 252
    .line 253
    iget-boolean v3, p1, Lcom/apple/android/music/s1;->b0:Z

    .line 254
    .line 255
    if-eq v1, v3, :cond_1e

    .line 256
    .line 257
    goto :goto_4

    .line 258
    :cond_1e
    iget-boolean p0, p0, Lcom/apple/android/music/s1;->c0:Z

    .line 259
    .line 260
    iget-boolean p1, p1, Lcom/apple/android/music/s1;->c0:Z

    .line 261
    .line 262
    if-eq p0, p1, :cond_1f

    .line 263
    .line 264
    :goto_4
    return v2

    .line 265
    :cond_1f
    :goto_5
    return v0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    move v1, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v3

    .line 16
    :goto_0
    add-int/2addr v0, v1

    .line 17
    mul-int/lit16 v0, v0, 0x3c1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v2, v3

    .line 25
    :goto_1
    add-int/2addr v0, v2

    .line 26
    mul-int/lit16 v0, v0, 0x3c1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move v1, v3

    .line 38
    :goto_2
    add-int/2addr v0, v1

    .line 39
    mul-int/lit8 v0, v0, 0x1f

    .line 40
    .line 41
    iget-object v1, p0, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    move v1, v3

    .line 51
    :goto_3
    add-int/2addr v0, v1

    .line 52
    mul-int/lit16 v0, v0, 0x745f

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v1, :cond_4

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    move v1, v3

    .line 64
    :goto_4
    add-int/2addr v0, v1

    .line 65
    mul-int/lit8 v0, v0, 0x1f

    .line 66
    .line 67
    iget-object v1, p0, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v1, :cond_5

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    goto :goto_5

    .line 76
    :cond_5
    move v1, v3

    .line 77
    :goto_5
    add-int/2addr v0, v1

    .line 78
    mul-int/lit8 v0, v0, 0x1f

    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 81
    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    goto :goto_6

    .line 89
    :cond_6
    move v1, v3

    .line 90
    :goto_6
    add-int/2addr v0, v1

    .line 91
    mul-int/lit8 v0, v0, 0x1f

    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v1, :cond_7

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    goto :goto_7

    .line 102
    :cond_7
    move v1, v3

    .line 103
    :goto_7
    add-int/2addr v0, v1

    .line 104
    mul-int/lit16 v0, v0, 0x3c1

    .line 105
    .line 106
    iget v1, p0, Lcom/apple/android/music/s1;->T:I

    .line 107
    .line 108
    add-int/2addr v0, v1

    .line 109
    mul-int/lit8 v0, v0, 0x1f

    .line 110
    .line 111
    iget v1, p0, Lcom/apple/android/music/s1;->U:F

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    cmpl-float v2, v1, v2

    .line 115
    .line 116
    if-eqz v2, :cond_8

    .line 117
    .line 118
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    goto :goto_8

    .line 123
    :cond_8
    move v1, v3

    .line 124
    :goto_8
    add-int/2addr v0, v1

    .line 125
    mul-int/lit8 v0, v0, 0x1f

    .line 126
    .line 127
    iget v1, p0, Lcom/apple/android/music/s1;->V:I

    .line 128
    .line 129
    add-int/2addr v0, v1

    .line 130
    mul-int/lit8 v0, v0, 0x1f

    .line 131
    .line 132
    iget-object v1, p0, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 133
    .line 134
    if-eqz v1, :cond_9

    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/Boolean;->hashCode()I

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    :cond_9
    add-int/2addr v0, v3

    .line 141
    mul-int/lit8 v0, v0, 0x1f

    .line 142
    .line 143
    iget-wide v1, p0, Lcom/apple/android/music/s1;->X:J

    .line 144
    .line 145
    const/16 v3, 0x20

    .line 146
    .line 147
    ushr-long v3, v1, v3

    .line 148
    .line 149
    xor-long/2addr v1, v3

    .line 150
    long-to-int v1, v1

    .line 151
    add-int/2addr v0, v1

    .line 152
    mul-int/lit8 v0, v0, 0x1f

    .line 153
    .line 154
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->Y:Z

    .line 155
    .line 156
    add-int/2addr v0, v1

    .line 157
    mul-int/lit8 v0, v0, 0x1f

    .line 158
    .line 159
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->Z:Z

    .line 160
    .line 161
    add-int/2addr v0, v1

    .line 162
    mul-int/lit8 v0, v0, 0x1f

    .line 163
    .line 164
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->a0:Z

    .line 165
    .line 166
    add-int/2addr v0, v1

    .line 167
    mul-int/lit8 v0, v0, 0x1f

    .line 168
    .line 169
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->b0:Z

    .line 170
    .line 171
    add-int/2addr v0, v1

    .line 172
    mul-int/lit8 v0, v0, 0x1f

    .line 173
    .line 174
    iget-boolean p0, p0, Lcom/apple/android/music/s1;->c0:Z

    .line 175
    .line 176
    add-int/2addr v0, p0

    .line 177
    mul-int/lit8 v0, v0, 0x1f

    .line 178
    .line 179
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d0768

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final o(J)Lcom/airbnb/epoxy/w;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SwipingChartListA2BindingModel_{imageUrl="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", artworkBGColor="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", placeholderId=null, artworkShapeType=null, caption="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", title="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", position="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", subtitle="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", footnote=null, entityType="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget v1, p0, Lcom/apple/android/music/s1;->T:I

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", imageAspectRatio="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget v1, p0, Lcom/apple/android/music/s1;->U:F

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", buttonDownloadState="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lcom/apple/android/music/s1;->V:I

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", isSelected="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", persistentId="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-wide v1, p0, Lcom/apple/android/music/s1;->X:J

    .line 109
    .line 110
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", hideEndMargin="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->Y:Z

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", isAddMusicMode="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->Z:Z

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", isFavorite="

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->a0:Z

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", isExplicit="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->b0:Z

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", isGreyedOut="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-boolean v1, p0, Lcom/apple/android/music/s1;->c0:Z

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v1, ", isNowPlaying=false}"

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0
.end method

.method public final bridge synthetic w(FFIILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p5, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    return-void
.end method

.method public final x(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p2, p1}, Lcom/airbnb/epoxy/i0;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
