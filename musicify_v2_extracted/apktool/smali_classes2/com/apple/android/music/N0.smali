.class public Lcom/apple/android/music/N0;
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

.field public M:Ljava/lang/String;

.field public Q:Ljava/lang/String;

.field public T:Ljava/lang/String;

.field public U:Ljava/lang/String;

.field public V:Z

.field public W:Ljava/lang/Integer;

.field public X:Ljava/lang/Integer;

.field public Y:Z

.field public Z:Z

.field public a0:Ljava/lang/String;

.field public b0:Ljava/lang/Boolean;

.field public c0:Ljava/lang/Integer;

.field public d0:Ljava/lang/String;

.field public e0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

.field public l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

.field public x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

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

.method public final G(FFIILcom/airbnb/epoxy/u;)V
    .locals 7

    .line 1
    move-object v2, p5

    .line 2
    check-cast v2, Lcom/airbnb/epoxy/l$a;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/N0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v1, p0

    .line 9
    move v3, p1

    .line 10
    move v4, p2

    .line 11
    move v5, p3

    .line 12
    move v6, p4

    .line 13
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final H(ILcom/airbnb/epoxy/u;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/N0;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    .locals 2

    .line 1
    const/16 v0, 0x88

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_12

    .line 10
    .line 11
    const/16 v0, 0xbe

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_11

    .line 20
    .line 21
    const/16 v0, 0x1a

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_10

    .line 30
    .line 31
    const/16 v0, 0x1cc

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_f

    .line 40
    .line 41
    const/16 v0, 0x19c

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_e

    .line 49
    .line 50
    const/16 v0, 0x19b

    .line 51
    .line 52
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_d

    .line 57
    .line 58
    const/16 v0, 0x1b9

    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_c

    .line 67
    .line 68
    const/16 v0, 0x1a8

    .line 69
    .line 70
    iget-object v1, p0, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_b

    .line 77
    .line 78
    const/16 v0, 0x6c

    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_a

    .line 87
    .line 88
    iget-boolean v0, p0, Lcom/apple/android/music/N0;->V:Z

    .line 89
    .line 90
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const/16 v1, 0xdf

    .line 95
    .line 96
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_9

    .line 101
    .line 102
    const/16 v0, 0x1b0

    .line 103
    .line 104
    iget-object v1, p0, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 105
    .line 106
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_8

    .line 111
    .line 112
    const/16 v0, 0x83

    .line 113
    .line 114
    iget-object v1, p0, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_7

    .line 121
    .line 122
    iget-boolean v0, p0, Lcom/apple/android/music/N0;->Y:Z

    .line 123
    .line 124
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const/16 v1, 0xde

    .line 129
    .line 130
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_6

    .line 135
    .line 136
    iget-boolean v0, p0, Lcom/apple/android/music/N0;->Z:Z

    .line 137
    .line 138
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    const/16 v1, 0x71

    .line 143
    .line 144
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    const/16 v0, 0x99

    .line 151
    .line 152
    iget-object v1, p0, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_4

    .line 159
    .line 160
    const/16 v0, 0xec

    .line 161
    .line 162
    iget-object v1, p0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_3

    .line 169
    .line 170
    const/16 v0, 0x143

    .line 171
    .line 172
    iget-object v1, p0, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 173
    .line 174
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_2

    .line 179
    .line 180
    const/16 v0, 0x1c6

    .line 181
    .line 182
    iget-object v1, p0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_1

    .line 189
    .line 190
    const/16 v0, 0x29

    .line 191
    .line 192
    iget-object p0, p0, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 193
    .line 194
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_0

    .line 199
    .line 200
    return-void

    .line 201
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 202
    .line 203
    const-string p1, "The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 204
    .line 205
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p0

    .line 209
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 210
    .line 211
    const-string p1, "The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 212
    .line 213
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p0

    .line 217
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 218
    .line 219
    const-string p1, "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 220
    .line 221
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw p0

    .line 225
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 226
    .line 227
    const-string p1, "The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 228
    .line 229
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    throw p0

    .line 233
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 234
    .line 235
    const-string p1, "The attribute gradientColorOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 236
    .line 237
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw p0

    .line 241
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 242
    .line 243
    const-string p1, "The attribute displayLegibilityGradient was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 244
    .line 245
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw p0

    .line 249
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 250
    .line 251
    const-string p1, "The attribute isExplanationVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 252
    .line 253
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    throw p0

    .line 257
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 258
    .line 259
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 260
    .line 261
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    throw p0

    .line 265
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 266
    .line 267
    const-string p1, "The attribute textColorOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 268
    .line 269
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw p0

    .line 273
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 274
    .line 275
    const-string p1, "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 276
    .line 277
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    throw p0

    .line 281
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 282
    .line 283
    const-string p1, "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 284
    .line 285
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    throw p0

    .line 289
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 290
    .line 291
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 292
    .line 293
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw p0

    .line 297
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 298
    .line 299
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 300
    .line 301
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw p0

    .line 305
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 306
    .line 307
    const-string p1, "The attribute spotlightSubtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 308
    .line 309
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw p0

    .line 313
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 314
    .line 315
    const-string p1, "The attribute spotlightTitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 316
    .line 317
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw p0

    .line 321
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 322
    .line 323
    const-string p1, "The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 324
    .line 325
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw p0

    .line 329
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 330
    .line 331
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 332
    .line 333
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    throw p0

    .line 337
    :cond_11
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 338
    .line 339
    const-string p1, "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 340
    .line 341
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    throw p0

    .line 345
    :cond_12
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 346
    .line 347
    const-string p1, "The attribute explanation was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 348
    .line 349
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/N0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/N0;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/N0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0x88

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/16 v0, 0xbe

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object v1, p1, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    :goto_2
    const/16 v0, 0x1a

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    iget-object v1, p1, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v0, :cond_8

    .line 99
    .line 100
    :goto_3
    const/16 v0, 0x1cc

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v0, :cond_9

    .line 110
    .line 111
    iget-object v1, p1, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 121
    .line 122
    if-eqz v0, :cond_a

    .line 123
    .line 124
    :goto_4
    const/16 v0, 0x1b9

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v0, :cond_b

    .line 134
    .line 135
    iget-object v1, p1, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v0, :cond_c

    .line 147
    .line 148
    :goto_5
    const/16 v0, 0x1a8

    .line 149
    .line 150
    iget-object v1, p0, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v0, :cond_d

    .line 158
    .line 159
    iget-object v1, p1, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_e

    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_d
    iget-object v0, p1, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 169
    .line 170
    if-eqz v0, :cond_e

    .line 171
    .line 172
    :goto_6
    const/16 v0, 0x6c

    .line 173
    .line 174
    iget-object v1, p0, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    :cond_e
    iget-boolean v0, p0, Lcom/apple/android/music/N0;->V:Z

    .line 180
    .line 181
    iget-boolean v1, p1, Lcom/apple/android/music/N0;->V:Z

    .line 182
    .line 183
    if-eq v0, v1, :cond_f

    .line 184
    .line 185
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    const/16 v1, 0xdf

    .line 190
    .line 191
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    :cond_f
    iget-object v0, p0, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 195
    .line 196
    if-eqz v0, :cond_10

    .line 197
    .line 198
    iget-object v1, p1, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-nez v0, :cond_11

    .line 205
    .line 206
    goto :goto_7

    .line 207
    :cond_10
    iget-object v0, p1, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 208
    .line 209
    if-eqz v0, :cond_11

    .line 210
    .line 211
    :goto_7
    const/16 v0, 0x1b0

    .line 212
    .line 213
    iget-object v1, p0, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 214
    .line 215
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    :cond_11
    iget-object v0, p0, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 219
    .line 220
    if-eqz v0, :cond_12

    .line 221
    .line 222
    iget-object v1, p1, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-nez v0, :cond_13

    .line 229
    .line 230
    goto :goto_8

    .line 231
    :cond_12
    iget-object v0, p1, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 232
    .line 233
    if-eqz v0, :cond_13

    .line 234
    .line 235
    :goto_8
    const/16 v0, 0x83

    .line 236
    .line 237
    iget-object v1, p0, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 238
    .line 239
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    :cond_13
    iget-boolean v0, p0, Lcom/apple/android/music/N0;->Y:Z

    .line 243
    .line 244
    iget-boolean v1, p1, Lcom/apple/android/music/N0;->Y:Z

    .line 245
    .line 246
    if-eq v0, v1, :cond_14

    .line 247
    .line 248
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    const/16 v1, 0xde

    .line 253
    .line 254
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    :cond_14
    iget-boolean v0, p0, Lcom/apple/android/music/N0;->Z:Z

    .line 258
    .line 259
    iget-boolean v1, p1, Lcom/apple/android/music/N0;->Z:Z

    .line 260
    .line 261
    if-eq v0, v1, :cond_15

    .line 262
    .line 263
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    const/16 v1, 0x71

    .line 268
    .line 269
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    :cond_15
    iget-object v0, p0, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 273
    .line 274
    if-eqz v0, :cond_16

    .line 275
    .line 276
    iget-object v1, p1, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 277
    .line 278
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    if-nez v0, :cond_17

    .line 283
    .line 284
    goto :goto_9

    .line 285
    :cond_16
    iget-object v0, p1, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 286
    .line 287
    if-eqz v0, :cond_17

    .line 288
    .line 289
    :goto_9
    const/16 v0, 0x99

    .line 290
    .line 291
    iget-object v1, p0, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 292
    .line 293
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    :cond_17
    iget-object v0, p0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 297
    .line 298
    if-eqz v0, :cond_18

    .line 299
    .line 300
    iget-object v1, p1, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 301
    .line 302
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    if-nez v0, :cond_19

    .line 307
    .line 308
    goto :goto_a

    .line 309
    :cond_18
    iget-object v0, p1, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 310
    .line 311
    if-eqz v0, :cond_19

    .line 312
    .line 313
    :goto_a
    const/16 v0, 0xec

    .line 314
    .line 315
    iget-object v1, p0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 316
    .line 317
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    :cond_19
    iget-object v0, p0, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 321
    .line 322
    if-eqz v0, :cond_1a

    .line 323
    .line 324
    iget-object v1, p1, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 325
    .line 326
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-nez v0, :cond_1b

    .line 331
    .line 332
    goto :goto_b

    .line 333
    :cond_1a
    iget-object v0, p1, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 334
    .line 335
    if-eqz v0, :cond_1b

    .line 336
    .line 337
    :goto_b
    const/16 v0, 0x143

    .line 338
    .line 339
    iget-object v1, p0, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 340
    .line 341
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    :cond_1b
    iget-object v0, p0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 345
    .line 346
    if-eqz v0, :cond_1c

    .line 347
    .line 348
    iget-object v1, p1, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 349
    .line 350
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-nez v0, :cond_1d

    .line 355
    .line 356
    goto :goto_c

    .line 357
    :cond_1c
    iget-object v0, p1, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 358
    .line 359
    if-eqz v0, :cond_1d

    .line 360
    .line 361
    :goto_c
    const/16 v0, 0x1c6

    .line 362
    .line 363
    iget-object v1, p0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 364
    .line 365
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    :cond_1d
    iget-object v0, p0, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 369
    .line 370
    iget-object p1, p1, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 371
    .line 372
    if-eqz v0, :cond_1e

    .line 373
    .line 374
    invoke-interface {v0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result p1

    .line 378
    if-nez p1, :cond_1f

    .line 379
    .line 380
    goto :goto_d

    .line 381
    :cond_1e
    if-eqz p1, :cond_1f

    .line 382
    .line 383
    :goto_d
    const/16 p1, 0x29

    .line 384
    .line 385
    iget-object p0, p0, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 386
    .line 387
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    :cond_1f
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/N0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_7

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/N0;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_6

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
    goto/16 :goto_6

    .line 20
    .line 21
    :cond_2
    check-cast p1, Lcom/apple/android/music/N0;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/N0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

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
    iget-object v3, p1, Lcom/apple/android/music/N0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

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
    goto/16 :goto_6

    .line 40
    .line 41
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/N0;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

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
    iget-object v3, p1, Lcom/apple/android/music/N0;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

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
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/N0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

    .line 60
    .line 61
    if-nez v1, :cond_9

    .line 62
    .line 63
    move v1, v0

    .line 64
    goto :goto_4

    .line 65
    :cond_9
    move v1, v2

    .line 66
    :goto_4
    iget-object v3, p1, Lcom/apple/android/music/N0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

    .line 67
    .line 68
    if-nez v3, :cond_a

    .line 69
    .line 70
    move v3, v0

    .line 71
    goto :goto_5

    .line 72
    :cond_a
    move v3, v2

    .line 73
    :goto_5
    if-eq v1, v3, :cond_b

    .line 74
    .line 75
    goto/16 :goto_6

    .line 76
    .line 77
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v1, :cond_c

    .line 80
    .line 81
    iget-object v3, p1, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_d

    .line 88
    .line 89
    goto/16 :goto_6

    .line 90
    .line 91
    :cond_c
    iget-object v1, p1, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz v1, :cond_d

    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_d
    iget-object v1, p0, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 98
    .line 99
    if-eqz v1, :cond_e

    .line 100
    .line 101
    iget-object v3, p1, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-nez v1, :cond_f

    .line 108
    .line 109
    goto/16 :goto_6

    .line 110
    .line 111
    :cond_e
    iget-object v1, p1, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v1, :cond_f

    .line 114
    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_f
    iget-object v1, p0, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 118
    .line 119
    if-eqz v1, :cond_10

    .line 120
    .line 121
    iget-object v3, p1, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_11

    .line 128
    .line 129
    goto/16 :goto_6

    .line 130
    .line 131
    :cond_10
    iget-object v1, p1, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v1, :cond_11

    .line 134
    .line 135
    goto/16 :goto_6

    .line 136
    .line 137
    :cond_11
    iget-object v1, p0, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 138
    .line 139
    if-eqz v1, :cond_12

    .line 140
    .line 141
    iget-object v3, p1, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-nez v1, :cond_13

    .line 148
    .line 149
    goto/16 :goto_6

    .line 150
    .line 151
    :cond_12
    iget-object v1, p1, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 152
    .line 153
    if-eqz v1, :cond_13

    .line 154
    .line 155
    goto/16 :goto_6

    .line 156
    .line 157
    :cond_13
    iget-object v1, p0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 158
    .line 159
    if-eqz v1, :cond_14

    .line 160
    .line 161
    iget-object v3, p1, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-nez v1, :cond_15

    .line 168
    .line 169
    goto/16 :goto_6

    .line 170
    .line 171
    :cond_14
    iget-object v1, p1, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 172
    .line 173
    if-eqz v1, :cond_15

    .line 174
    .line 175
    goto/16 :goto_6

    .line 176
    .line 177
    :cond_15
    iget-object v1, p0, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 178
    .line 179
    if-eqz v1, :cond_16

    .line 180
    .line 181
    iget-object v3, p1, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-nez v1, :cond_17

    .line 188
    .line 189
    goto/16 :goto_6

    .line 190
    .line 191
    :cond_16
    iget-object v1, p1, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 192
    .line 193
    if-eqz v1, :cond_17

    .line 194
    .line 195
    goto/16 :goto_6

    .line 196
    .line 197
    :cond_17
    iget-object v1, p0, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 198
    .line 199
    if-eqz v1, :cond_18

    .line 200
    .line 201
    iget-object v3, p1, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 202
    .line 203
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-nez v1, :cond_19

    .line 208
    .line 209
    goto/16 :goto_6

    .line 210
    .line 211
    :cond_18
    iget-object v1, p1, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 212
    .line 213
    if-eqz v1, :cond_19

    .line 214
    .line 215
    goto/16 :goto_6

    .line 216
    .line 217
    :cond_19
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->V:Z

    .line 218
    .line 219
    iget-boolean v3, p1, Lcom/apple/android/music/N0;->V:Z

    .line 220
    .line 221
    if-eq v1, v3, :cond_1a

    .line 222
    .line 223
    goto/16 :goto_6

    .line 224
    .line 225
    :cond_1a
    iget-object v1, p0, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 226
    .line 227
    if-eqz v1, :cond_1b

    .line 228
    .line 229
    iget-object v3, p1, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 230
    .line 231
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-nez v1, :cond_1c

    .line 236
    .line 237
    goto/16 :goto_6

    .line 238
    .line 239
    :cond_1b
    iget-object v1, p1, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 240
    .line 241
    if-eqz v1, :cond_1c

    .line 242
    .line 243
    goto/16 :goto_6

    .line 244
    .line 245
    :cond_1c
    iget-object v1, p0, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 246
    .line 247
    if-eqz v1, :cond_1d

    .line 248
    .line 249
    iget-object v3, p1, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 250
    .line 251
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-nez v1, :cond_1e

    .line 256
    .line 257
    goto/16 :goto_6

    .line 258
    .line 259
    :cond_1d
    iget-object v1, p1, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 260
    .line 261
    if-eqz v1, :cond_1e

    .line 262
    .line 263
    goto/16 :goto_6

    .line 264
    .line 265
    :cond_1e
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->Y:Z

    .line 266
    .line 267
    iget-boolean v3, p1, Lcom/apple/android/music/N0;->Y:Z

    .line 268
    .line 269
    if-eq v1, v3, :cond_1f

    .line 270
    .line 271
    goto/16 :goto_6

    .line 272
    .line 273
    :cond_1f
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->Z:Z

    .line 274
    .line 275
    iget-boolean v3, p1, Lcom/apple/android/music/N0;->Z:Z

    .line 276
    .line 277
    if-eq v1, v3, :cond_20

    .line 278
    .line 279
    goto :goto_6

    .line 280
    :cond_20
    iget-object v1, p0, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 281
    .line 282
    if-eqz v1, :cond_21

    .line 283
    .line 284
    iget-object v3, p1, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 285
    .line 286
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-nez v1, :cond_22

    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_21
    iget-object v1, p1, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 294
    .line 295
    if-eqz v1, :cond_22

    .line 296
    .line 297
    goto :goto_6

    .line 298
    :cond_22
    iget-object v1, p0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 299
    .line 300
    if-eqz v1, :cond_23

    .line 301
    .line 302
    iget-object v3, p1, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 303
    .line 304
    invoke-virtual {v1, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    if-nez v1, :cond_24

    .line 309
    .line 310
    goto :goto_6

    .line 311
    :cond_23
    iget-object v1, p1, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 312
    .line 313
    if-eqz v1, :cond_24

    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_24
    iget-object v1, p0, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 317
    .line 318
    if-eqz v1, :cond_25

    .line 319
    .line 320
    iget-object v3, p1, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 321
    .line 322
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    if-nez v1, :cond_26

    .line 327
    .line 328
    goto :goto_6

    .line 329
    :cond_25
    iget-object v1, p1, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 330
    .line 331
    if-eqz v1, :cond_26

    .line 332
    .line 333
    goto :goto_6

    .line 334
    :cond_26
    iget-object v1, p0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 335
    .line 336
    if-eqz v1, :cond_27

    .line 337
    .line 338
    iget-object v3, p1, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-nez v1, :cond_28

    .line 345
    .line 346
    goto :goto_6

    .line 347
    :cond_27
    iget-object v1, p1, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 348
    .line 349
    if-eqz v1, :cond_28

    .line 350
    .line 351
    goto :goto_6

    .line 352
    :cond_28
    iget-object p0, p0, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 353
    .line 354
    if-eqz p0, :cond_29

    .line 355
    .line 356
    iget-object p1, p1, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 357
    .line 358
    invoke-interface {p0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result p0

    .line 362
    if-nez p0, :cond_2a

    .line 363
    .line 364
    goto :goto_6

    .line 365
    :cond_29
    iget-object p0, p1, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 366
    .line 367
    if-eqz p0, :cond_2a

    .line 368
    .line 369
    :goto_6
    return v2

    .line 370
    :cond_2a
    :goto_7
    return v0
.end method

.method public final hashCode()I
    .locals 4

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
    iget-object v1, p0, Lcom/apple/android/music/N0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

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
    iget-object v1, p0, Lcom/apple/android/music/N0;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    move v1, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, v3

    .line 26
    :goto_1
    add-int/2addr v0, v1

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/N0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move v2, v3

    .line 35
    :goto_2
    add-int/2addr v0, v2

    .line 36
    mul-int/lit8 v0, v0, 0x1f

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    move v1, v3

    .line 48
    :goto_3
    add-int/2addr v0, v1

    .line 49
    mul-int/lit8 v0, v0, 0x1f

    .line 50
    .line 51
    iget-object v1, p0, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    goto :goto_4

    .line 60
    :cond_4
    move v1, v3

    .line 61
    :goto_4
    add-int/2addr v0, v1

    .line 62
    mul-int/lit8 v0, v0, 0x1f

    .line 63
    .line 64
    iget-object v1, p0, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 65
    .line 66
    if-eqz v1, :cond_5

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    goto :goto_5

    .line 73
    :cond_5
    move v1, v3

    .line 74
    :goto_5
    add-int/2addr v0, v1

    .line 75
    mul-int/lit8 v0, v0, 0x1f

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    goto :goto_6

    .line 86
    :cond_6
    move v1, v3

    .line 87
    :goto_6
    add-int/2addr v0, v1

    .line 88
    mul-int/lit16 v0, v0, 0x745f

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 91
    .line 92
    if-eqz v1, :cond_7

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    goto :goto_7

    .line 99
    :cond_7
    move v1, v3

    .line 100
    :goto_7
    add-int/2addr v0, v1

    .line 101
    mul-int/lit8 v0, v0, 0x1f

    .line 102
    .line 103
    iget-object v1, p0, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 104
    .line 105
    if-eqz v1, :cond_8

    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    goto :goto_8

    .line 112
    :cond_8
    move v1, v3

    .line 113
    :goto_8
    add-int/2addr v0, v1

    .line 114
    mul-int/lit8 v0, v0, 0x1f

    .line 115
    .line 116
    iget-object v1, p0, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 117
    .line 118
    if-eqz v1, :cond_9

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    goto :goto_9

    .line 125
    :cond_9
    move v1, v3

    .line 126
    :goto_9
    add-int/2addr v0, v1

    .line 127
    mul-int/lit8 v0, v0, 0x1f

    .line 128
    .line 129
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->V:Z

    .line 130
    .line 131
    add-int/2addr v0, v1

    .line 132
    mul-int/lit8 v0, v0, 0x1f

    .line 133
    .line 134
    iget-object v1, p0, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 135
    .line 136
    if-eqz v1, :cond_a

    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    goto :goto_a

    .line 143
    :cond_a
    move v1, v3

    .line 144
    :goto_a
    add-int/2addr v0, v1

    .line 145
    mul-int/lit8 v0, v0, 0x1f

    .line 146
    .line 147
    iget-object v1, p0, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 148
    .line 149
    if-eqz v1, :cond_b

    .line 150
    .line 151
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    goto :goto_b

    .line 156
    :cond_b
    move v1, v3

    .line 157
    :goto_b
    add-int/2addr v0, v1

    .line 158
    mul-int/lit8 v0, v0, 0x1f

    .line 159
    .line 160
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->Y:Z

    .line 161
    .line 162
    add-int/2addr v0, v1

    .line 163
    mul-int/lit8 v0, v0, 0x1f

    .line 164
    .line 165
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->Z:Z

    .line 166
    .line 167
    add-int/2addr v0, v1

    .line 168
    mul-int/lit8 v0, v0, 0x1f

    .line 169
    .line 170
    iget-object v1, p0, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 171
    .line 172
    if-eqz v1, :cond_c

    .line 173
    .line 174
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    goto :goto_c

    .line 179
    :cond_c
    move v1, v3

    .line 180
    :goto_c
    add-int/2addr v0, v1

    .line 181
    mul-int/lit8 v0, v0, 0x1f

    .line 182
    .line 183
    iget-object v1, p0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 184
    .line 185
    if-eqz v1, :cond_d

    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/lang/Boolean;->hashCode()I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    goto :goto_d

    .line 192
    :cond_d
    move v1, v3

    .line 193
    :goto_d
    add-int/2addr v0, v1

    .line 194
    mul-int/lit8 v0, v0, 0x1f

    .line 195
    .line 196
    iget-object v1, p0, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 197
    .line 198
    if-eqz v1, :cond_e

    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    goto :goto_e

    .line 205
    :cond_e
    move v1, v3

    .line 206
    :goto_e
    add-int/2addr v0, v1

    .line 207
    mul-int/lit8 v0, v0, 0x1f

    .line 208
    .line 209
    iget-object v1, p0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 210
    .line 211
    if-eqz v1, :cond_f

    .line 212
    .line 213
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    goto :goto_f

    .line 218
    :cond_f
    move v1, v3

    .line 219
    :goto_f
    add-int/2addr v0, v1

    .line 220
    mul-int/lit8 v0, v0, 0x1f

    .line 221
    .line 222
    iget-object p0, p0, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 223
    .line 224
    if-eqz p0, :cond_10

    .line 225
    .line 226
    invoke-interface {p0}, Ljava/util/List;->hashCode()I

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    :cond_10
    add-int/2addr v0, v3

    .line 231
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d04b6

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
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "PowerSwooshContainerBBindingModel_{explanation="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", imageUrl="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", artworkBGColor="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", videoAssetUrl="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", spotlightTitle=null, spotlightSubtitle=null, title="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    iget-object v1, p0, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", description="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", isExplicit="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->V:Z

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", textColorOverride="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", entityType="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", isExplanationVisible="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->Y:Z

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", displayLegibilityGradient="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-boolean v1, p0, Lcom/apple/android/music/N0;->Z:Z

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", gradientColorOverride="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", isLive="

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v1, p0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", placeholderId="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v1, p0, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", upcomingTime="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-object v1, p0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v1, ", badgeProfileAttributesList="

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v1, "}"

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    return-object p0
.end method

.method public final w(FFIILjava/lang/Object;)V
    .locals 7

    .line 1
    move-object v2, p5

    .line 2
    check-cast v2, Lcom/airbnb/epoxy/l$a;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/N0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v1, p0

    .line 9
    move v3, p1

    .line 10
    move v4, p2

    .line 11
    move v5, p3

    .line 12
    move v6, p4

    .line 13
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;->a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final x(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/N0;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
