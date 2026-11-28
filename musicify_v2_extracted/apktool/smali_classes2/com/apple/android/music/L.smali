.class public Lcom/apple/android/music/L;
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
.field public H:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public L:Landroidx/lifecycle/MutableLiveData;

.field public M:Ljava/lang/String;

.field public Q:Ljava/lang/Integer;

.field public T:Ljava/lang/String;

.field public U:Ljava/lang/String;

.field public V:Ljava/lang/String;

.field public W:Ljava/lang/String;

.field public X:Ljava/lang/Integer;

.field public Y:Ljava/lang/Boolean;

.field public Z:Z

.field public a0:Z

.field public b0:Z

.field public c0:Ljava/lang/Integer;

.field public d0:Ljava/lang/Integer;

.field public e0:Z

.field public f0:Ljava/lang/Integer;

.field public g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

.field public k:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/L;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/airbnb/epoxy/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/g0<",
            "Lcom/apple/android/music/L;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public x:Lcom/airbnb/epoxy/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/i0<",
            "Lcom/apple/android/music/L;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public y:Lcom/airbnb/epoxy/h0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/h0<",
            "Lcom/apple/android/music/L;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field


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
.method public final bridge synthetic A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/L;->M(Lcom/airbnb/epoxy/l$a;)V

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
    iget-object v0, p0, Lcom/apple/android/music/L;->y:Lcom/airbnb/epoxy/h0;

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
    invoke-interface/range {v0 .. v6}, Lcom/airbnb/epoxy/h0;->a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V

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
    iget-object v0, p0, Lcom/apple/android/music/L;->x:Lcom/airbnb/epoxy/i0;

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

.method public final bridge synthetic I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/L;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K(Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    const/16 v0, 0xbf

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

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
    const/16 v0, 0x1a2

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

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
    const/16 v0, 0x1cc

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/L;->M:Ljava/lang/String;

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
    const/16 v0, 0x83

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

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
    const/16 v0, 0x1b9

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_e

    .line 50
    .line 51
    const/16 v0, 0x1a8

    .line 52
    .line 53
    iget-object v1, p0, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_d

    .line 60
    .line 61
    const/16 v0, 0x6c

    .line 62
    .line 63
    iget-object v1, p0, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_c

    .line 70
    .line 71
    const/16 v0, 0x131

    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_b

    .line 80
    .line 81
    const/16 v0, 0x20

    .line 82
    .line 83
    iget-object v1, p0, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 84
    .line 85
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_a

    .line 90
    .line 91
    const/16 v0, 0xcd

    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_9

    .line 100
    .line 101
    iget-boolean v0, p0, Lcom/apple/android/music/L;->Z:Z

    .line 102
    .line 103
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const/16 v1, 0xfc

    .line 108
    .line 109
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_8

    .line 114
    .line 115
    iget-boolean v0, p0, Lcom/apple/android/music/L;->a0:Z

    .line 116
    .line 117
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const/16 v1, 0xd3

    .line 122
    .line 123
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_7

    .line 128
    .line 129
    iget-boolean v0, p0, Lcom/apple/android/music/L;->b0:Z

    .line 130
    .line 131
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const/16 v1, 0x1ba

    .line 136
    .line 137
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_6

    .line 142
    .line 143
    const/16 v0, 0x8c

    .line 144
    .line 145
    const/4 v1, 0x0

    .line 146
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_5

    .line 151
    .line 152
    const/16 v0, 0x1a

    .line 153
    .line 154
    iget-object v1, p0, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 155
    .line 156
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_4

    .line 161
    .line 162
    const/16 v0, 0x8b

    .line 163
    .line 164
    iget-object v1, p0, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 165
    .line 166
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_3

    .line 171
    .line 172
    iget-boolean v0, p0, Lcom/apple/android/music/L;->e0:Z

    .line 173
    .line 174
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const/16 v1, 0xe0

    .line 179
    .line 180
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_2

    .line 185
    .line 186
    const/16 v0, 0x143

    .line 187
    .line 188
    iget-object v1, p0, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 189
    .line 190
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_1

    .line 195
    .line 196
    const/4 v0, 0x7

    .line 197
    iget-object p0, p0, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 198
    .line 199
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    if-eqz p0, :cond_0

    .line 204
    .line 205
    return-void

    .line 206
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 207
    .line 208
    const-string p1, "The attribute actionButtonState was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 209
    .line 210
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw p0

    .line 214
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 215
    .line 216
    const-string p1, "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 217
    .line 218
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p0

    .line 222
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 223
    .line 224
    const-string p1, "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 225
    .line 226
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p0

    .line 230
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 231
    .line 232
    const-string p1, "The attribute extendGradientColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 233
    .line 234
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p0

    .line 238
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 239
    .line 240
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 241
    .line 242
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw p0

    .line 246
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 247
    .line 248
    const-string p1, "The attribute extendGradientHeightPercent was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 249
    .line 250
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw p0

    .line 254
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 255
    .line 256
    const-string p1, "The attribute titleExistsInImage was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 257
    .line 258
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    throw p0

    .line 262
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 263
    .line 264
    const-string p1, "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 265
    .line 266
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw p0

    .line 270
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 271
    .line 272
    const-string p1, "The attribute isSelectAllChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 273
    .line 274
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw p0

    .line 278
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 279
    .line 280
    const-string p1, "The attribute isAddMusicMode was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 281
    .line 282
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw p0

    .line 286
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 287
    .line 288
    const-string p1, "The attribute audioTraits was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 289
    .line 290
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw p0

    .line 294
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 295
    .line 296
    const-string p1, "The attribute notes was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 297
    .line 298
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw p0

    .line 302
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 303
    .line 304
    const-string p1, "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 305
    .line 306
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw p0

    .line 310
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 311
    .line 312
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 313
    .line 314
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    throw p0

    .line 318
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 319
    .line 320
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 321
    .line 322
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    throw p0

    .line 326
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 327
    .line 328
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 329
    .line 330
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    throw p0

    .line 334
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 335
    .line 336
    const-string p1, "The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 337
    .line 338
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    throw p0

    .line 342
    :cond_11
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 343
    .line 344
    const-string p1, "The attribute statusBarHeight was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 345
    .line 346
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw p0

    .line 350
    :cond_12
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 351
    .line 352
    const-string p1, "The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 353
    .line 354
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/L;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/L;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/L;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0xbf

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/16 v0, 0x1a2

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 55
    .line 56
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object v1, p1, Lcom/apple/android/music/L;->M:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    :goto_2
    const/16 v0, 0x1cc

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    iget-object v1, p1, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 97
    .line 98
    if-eqz v0, :cond_8

    .line 99
    .line 100
    :goto_3
    const/16 v0, 0x83

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 103
    .line 104
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v0, :cond_9

    .line 110
    .line 111
    iget-object v1, p1, Lcom/apple/android/music/L;->T:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 121
    .line 122
    if-eqz v0, :cond_a

    .line 123
    .line 124
    :goto_4
    const/16 v0, 0x1b9

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v0, :cond_b

    .line 134
    .line 135
    iget-object v1, p1, Lcom/apple/android/music/L;->U:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v0, :cond_c

    .line 147
    .line 148
    :goto_5
    const/16 v0, 0x1a8

    .line 149
    .line 150
    iget-object v1, p0, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v0, :cond_d

    .line 158
    .line 159
    iget-object v1, p1, Lcom/apple/android/music/L;->V:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 169
    .line 170
    if-eqz v0, :cond_e

    .line 171
    .line 172
    :goto_6
    const/16 v0, 0x6c

    .line 173
    .line 174
    iget-object v1, p0, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 180
    .line 181
    if-eqz v0, :cond_f

    .line 182
    .line 183
    iget-object v1, p1, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_10

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_f
    iget-object v0, p1, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 193
    .line 194
    if-eqz v0, :cond_10

    .line 195
    .line 196
    :goto_7
    const/16 v0, 0x131

    .line 197
    .line 198
    iget-object v1, p0, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 204
    .line 205
    if-eqz v0, :cond_11

    .line 206
    .line 207
    iget-object v1, p1, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 208
    .line 209
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-nez v0, :cond_12

    .line 214
    .line 215
    goto :goto_8

    .line 216
    :cond_11
    iget-object v0, p1, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 217
    .line 218
    if-eqz v0, :cond_12

    .line 219
    .line 220
    :goto_8
    const/16 v0, 0x20

    .line 221
    .line 222
    iget-object v1, p0, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 223
    .line 224
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 228
    .line 229
    if-eqz v0, :cond_13

    .line 230
    .line 231
    iget-object v1, p1, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 232
    .line 233
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-nez v0, :cond_14

    .line 238
    .line 239
    goto :goto_9

    .line 240
    :cond_13
    iget-object v0, p1, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 241
    .line 242
    if-eqz v0, :cond_14

    .line 243
    .line 244
    :goto_9
    const/16 v0, 0xcd

    .line 245
    .line 246
    iget-object v1, p0, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 247
    .line 248
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    :cond_14
    iget-boolean v0, p0, Lcom/apple/android/music/L;->Z:Z

    .line 252
    .line 253
    iget-boolean v1, p1, Lcom/apple/android/music/L;->Z:Z

    .line 254
    .line 255
    if-eq v0, v1, :cond_15

    .line 256
    .line 257
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    const/16 v1, 0xfc

    .line 262
    .line 263
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    :cond_15
    iget-boolean v0, p0, Lcom/apple/android/music/L;->a0:Z

    .line 267
    .line 268
    iget-boolean v1, p1, Lcom/apple/android/music/L;->a0:Z

    .line 269
    .line 270
    if-eq v0, v1, :cond_16

    .line 271
    .line 272
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    const/16 v1, 0xd3

    .line 277
    .line 278
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    :cond_16
    iget-boolean v0, p0, Lcom/apple/android/music/L;->b0:Z

    .line 282
    .line 283
    iget-boolean v1, p1, Lcom/apple/android/music/L;->b0:Z

    .line 284
    .line 285
    if-eq v0, v1, :cond_17

    .line 286
    .line 287
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    const/16 v1, 0x1ba

    .line 292
    .line 293
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    :cond_17
    iget-object v0, p0, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 297
    .line 298
    if-eqz v0, :cond_18

    .line 299
    .line 300
    iget-object v1, p1, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 301
    .line 302
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 310
    .line 311
    if-eqz v0, :cond_19

    .line 312
    .line 313
    :goto_a
    const/16 v0, 0x1a

    .line 314
    .line 315
    iget-object v1, p0, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 316
    .line 317
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    :cond_19
    iget-object v0, p0, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 321
    .line 322
    if-eqz v0, :cond_1a

    .line 323
    .line 324
    iget-object v1, p1, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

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
    iget-object v0, p1, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 334
    .line 335
    if-eqz v0, :cond_1b

    .line 336
    .line 337
    :goto_b
    const/16 v0, 0x8b

    .line 338
    .line 339
    iget-object v1, p0, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 340
    .line 341
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    :cond_1b
    iget-boolean v0, p0, Lcom/apple/android/music/L;->e0:Z

    .line 345
    .line 346
    iget-boolean v1, p1, Lcom/apple/android/music/L;->e0:Z

    .line 347
    .line 348
    if-eq v0, v1, :cond_1c

    .line 349
    .line 350
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    const/16 v1, 0xe0

    .line 355
    .line 356
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    :cond_1c
    iget-object v0, p0, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 360
    .line 361
    if-eqz v0, :cond_1d

    .line 362
    .line 363
    iget-object v1, p1, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 364
    .line 365
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_1e

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_1d
    iget-object v0, p1, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 373
    .line 374
    if-eqz v0, :cond_1e

    .line 375
    .line 376
    :goto_c
    const/16 v0, 0x143

    .line 377
    .line 378
    iget-object v1, p0, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 379
    .line 380
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    :cond_1e
    iget-object v0, p0, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 384
    .line 385
    iget-object p1, p1, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 386
    .line 387
    if-eqz v0, :cond_1f

    .line 388
    .line 389
    invoke-virtual {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->equals(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result p1

    .line 393
    if-nez p1, :cond_20

    .line 394
    .line 395
    goto :goto_d

    .line 396
    :cond_1f
    if-eqz p1, :cond_20

    .line 397
    .line 398
    :goto_d
    const/4 p1, 0x7

    .line 399
    iget-object p0, p0, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 400
    .line 401
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    :cond_20
    return-void
.end method

.method public final M(Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/L;->l:Lcom/airbnb/epoxy/g0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p0, p1}, Lcom/airbnb/epoxy/g0;->d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/L;->k:Lcom/airbnb/epoxy/b0;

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_9

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/L;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_8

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
    goto/16 :goto_8

    .line 20
    .line 21
    :cond_2
    check-cast p1, Lcom/apple/android/music/L;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/L;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v3, p1, Lcom/apple/android/music/L;->k:Lcom/airbnb/epoxy/b0;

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
    goto/16 :goto_8

    .line 40
    .line 41
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/L;->l:Lcom/airbnb/epoxy/g0;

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
    iget-object v3, p1, Lcom/apple/android/music/L;->l:Lcom/airbnb/epoxy/g0;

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
    goto/16 :goto_8

    .line 58
    .line 59
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/L;->x:Lcom/airbnb/epoxy/i0;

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
    iget-object v3, p1, Lcom/apple/android/music/L;->x:Lcom/airbnb/epoxy/i0;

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
    goto/16 :goto_8

    .line 76
    .line 77
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/L;->y:Lcom/airbnb/epoxy/h0;

    .line 78
    .line 79
    if-nez v1, :cond_c

    .line 80
    .line 81
    move v1, v0

    .line 82
    goto :goto_6

    .line 83
    :cond_c
    move v1, v2

    .line 84
    :goto_6
    iget-object v3, p1, Lcom/apple/android/music/L;->y:Lcom/airbnb/epoxy/h0;

    .line 85
    .line 86
    if-nez v3, :cond_d

    .line 87
    .line 88
    move v3, v0

    .line 89
    goto :goto_7

    .line 90
    :cond_d
    move v3, v2

    .line 91
    :goto_7
    if-eq v1, v3, :cond_e

    .line 92
    .line 93
    goto/16 :goto_8

    .line 94
    .line 95
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 96
    .line 97
    if-eqz v1, :cond_f

    .line 98
    .line 99
    iget-object v3, p1, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 100
    .line 101
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-nez v1, :cond_10

    .line 106
    .line 107
    goto/16 :goto_8

    .line 108
    .line 109
    :cond_f
    iget-object v1, p1, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 110
    .line 111
    if-eqz v1, :cond_10

    .line 112
    .line 113
    goto/16 :goto_8

    .line 114
    .line 115
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 116
    .line 117
    if-eqz v1, :cond_11

    .line 118
    .line 119
    iget-object v3, p1, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_12

    .line 126
    .line 127
    goto/16 :goto_8

    .line 128
    .line 129
    :cond_11
    iget-object v1, p1, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 130
    .line 131
    if-eqz v1, :cond_12

    .line 132
    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v1, :cond_13

    .line 138
    .line 139
    iget-object v3, p1, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_14

    .line 146
    .line 147
    goto/16 :goto_8

    .line 148
    .line 149
    :cond_13
    iget-object v1, p1, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 150
    .line 151
    if-eqz v1, :cond_14

    .line 152
    .line 153
    goto/16 :goto_8

    .line 154
    .line 155
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 156
    .line 157
    if-eqz v1, :cond_15

    .line 158
    .line 159
    iget-object v3, p1, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 160
    .line 161
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-nez v1, :cond_16

    .line 166
    .line 167
    goto/16 :goto_8

    .line 168
    .line 169
    :cond_15
    iget-object v1, p1, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 170
    .line 171
    if-eqz v1, :cond_16

    .line 172
    .line 173
    goto/16 :goto_8

    .line 174
    .line 175
    :cond_16
    iget-object v1, p0, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 176
    .line 177
    if-eqz v1, :cond_17

    .line 178
    .line 179
    iget-object v3, p1, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-nez v1, :cond_18

    .line 186
    .line 187
    goto/16 :goto_8

    .line 188
    .line 189
    :cond_17
    iget-object v1, p1, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 190
    .line 191
    if-eqz v1, :cond_18

    .line 192
    .line 193
    goto/16 :goto_8

    .line 194
    .line 195
    :cond_18
    iget-object v1, p0, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 196
    .line 197
    if-eqz v1, :cond_19

    .line 198
    .line 199
    iget-object v3, p1, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-nez v1, :cond_1a

    .line 206
    .line 207
    goto/16 :goto_8

    .line 208
    .line 209
    :cond_19
    iget-object v1, p1, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 210
    .line 211
    if-eqz v1, :cond_1a

    .line 212
    .line 213
    goto/16 :goto_8

    .line 214
    .line 215
    :cond_1a
    iget-object v1, p0, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 216
    .line 217
    if-eqz v1, :cond_1b

    .line 218
    .line 219
    iget-object v3, p1, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-nez v1, :cond_1c

    .line 226
    .line 227
    goto/16 :goto_8

    .line 228
    .line 229
    :cond_1b
    iget-object v1, p1, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 230
    .line 231
    if-eqz v1, :cond_1c

    .line 232
    .line 233
    goto/16 :goto_8

    .line 234
    .line 235
    :cond_1c
    iget-object v1, p0, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 236
    .line 237
    if-eqz v1, :cond_1d

    .line 238
    .line 239
    iget-object v3, p1, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-nez v1, :cond_1e

    .line 246
    .line 247
    goto/16 :goto_8

    .line 248
    .line 249
    :cond_1d
    iget-object v1, p1, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 250
    .line 251
    if-eqz v1, :cond_1e

    .line 252
    .line 253
    goto/16 :goto_8

    .line 254
    .line 255
    :cond_1e
    iget-object v1, p0, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 256
    .line 257
    if-eqz v1, :cond_1f

    .line 258
    .line 259
    iget-object v3, p1, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 260
    .line 261
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    if-nez v1, :cond_20

    .line 266
    .line 267
    goto/16 :goto_8

    .line 268
    .line 269
    :cond_1f
    iget-object v1, p1, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 270
    .line 271
    if-eqz v1, :cond_20

    .line 272
    .line 273
    goto/16 :goto_8

    .line 274
    .line 275
    :cond_20
    iget-object v1, p0, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 276
    .line 277
    if-eqz v1, :cond_21

    .line 278
    .line 279
    iget-object v3, p1, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 280
    .line 281
    invoke-virtual {v1, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-nez v1, :cond_22

    .line 286
    .line 287
    goto/16 :goto_8

    .line 288
    .line 289
    :cond_21
    iget-object v1, p1, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 290
    .line 291
    if-eqz v1, :cond_22

    .line 292
    .line 293
    goto/16 :goto_8

    .line 294
    .line 295
    :cond_22
    iget-boolean v1, p0, Lcom/apple/android/music/L;->Z:Z

    .line 296
    .line 297
    iget-boolean v3, p1, Lcom/apple/android/music/L;->Z:Z

    .line 298
    .line 299
    if-eq v1, v3, :cond_23

    .line 300
    .line 301
    goto/16 :goto_8

    .line 302
    .line 303
    :cond_23
    iget-boolean v1, p0, Lcom/apple/android/music/L;->a0:Z

    .line 304
    .line 305
    iget-boolean v3, p1, Lcom/apple/android/music/L;->a0:Z

    .line 306
    .line 307
    if-eq v1, v3, :cond_24

    .line 308
    .line 309
    goto :goto_8

    .line 310
    :cond_24
    iget-boolean v1, p0, Lcom/apple/android/music/L;->b0:Z

    .line 311
    .line 312
    iget-boolean v3, p1, Lcom/apple/android/music/L;->b0:Z

    .line 313
    .line 314
    if-eq v1, v3, :cond_25

    .line 315
    .line 316
    goto :goto_8

    .line 317
    :cond_25
    iget-object v1, p0, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 318
    .line 319
    if-eqz v1, :cond_26

    .line 320
    .line 321
    iget-object v3, p1, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 322
    .line 323
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-nez v1, :cond_27

    .line 328
    .line 329
    goto :goto_8

    .line 330
    :cond_26
    iget-object v1, p1, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 331
    .line 332
    if-eqz v1, :cond_27

    .line 333
    .line 334
    goto :goto_8

    .line 335
    :cond_27
    iget-object v1, p0, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 336
    .line 337
    if-eqz v1, :cond_28

    .line 338
    .line 339
    iget-object v3, p1, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 340
    .line 341
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    if-nez v1, :cond_29

    .line 346
    .line 347
    goto :goto_8

    .line 348
    :cond_28
    iget-object v1, p1, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 349
    .line 350
    if-eqz v1, :cond_29

    .line 351
    .line 352
    goto :goto_8

    .line 353
    :cond_29
    iget-boolean v1, p0, Lcom/apple/android/music/L;->e0:Z

    .line 354
    .line 355
    iget-boolean v3, p1, Lcom/apple/android/music/L;->e0:Z

    .line 356
    .line 357
    if-eq v1, v3, :cond_2a

    .line 358
    .line 359
    goto :goto_8

    .line 360
    :cond_2a
    iget-object v1, p0, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 361
    .line 362
    if-eqz v1, :cond_2b

    .line 363
    .line 364
    iget-object v3, p1, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 365
    .line 366
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-nez v1, :cond_2c

    .line 371
    .line 372
    goto :goto_8

    .line 373
    :cond_2b
    iget-object v1, p1, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 374
    .line 375
    if-eqz v1, :cond_2c

    .line 376
    .line 377
    goto :goto_8

    .line 378
    :cond_2c
    iget-object p0, p0, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 379
    .line 380
    if-eqz p0, :cond_2d

    .line 381
    .line 382
    iget-object p1, p1, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 383
    .line 384
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->equals(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result p0

    .line 388
    if-nez p0, :cond_2e

    .line 389
    .line 390
    goto :goto_8

    .line 391
    :cond_2d
    iget-object p0, p1, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 392
    .line 393
    if-eqz p0, :cond_2e

    .line 394
    .line 395
    :goto_8
    return v2

    .line 396
    :cond_2e
    :goto_9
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
    iget-object v1, p0, Lcom/apple/android/music/L;->k:Lcom/airbnb/epoxy/b0;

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
    mul-int/lit8 v0, v0, 0x1f

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/L;->l:Lcom/airbnb/epoxy/g0;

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
    iget-object v1, p0, Lcom/apple/android/music/L;->x:Lcom/airbnb/epoxy/i0;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    move v1, v2

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move v1, v3

    .line 36
    :goto_2
    add-int/2addr v0, v1

    .line 37
    mul-int/lit8 v0, v0, 0x1f

    .line 38
    .line 39
    iget-object v1, p0, Lcom/apple/android/music/L;->y:Lcom/airbnb/epoxy/h0;

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_3
    move v2, v3

    .line 45
    :goto_3
    add-int/2addr v0, v2

    .line 46
    mul-int/lit8 v0, v0, 0x1f

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 49
    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    move v1, v3

    .line 58
    :goto_4
    add-int/2addr v0, v1

    .line 59
    mul-int/lit8 v0, v0, 0x1f

    .line 60
    .line 61
    iget-object v1, p0, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    goto :goto_5

    .line 70
    :cond_5
    move v1, v3

    .line 71
    :goto_5
    add-int/2addr v0, v1

    .line 72
    mul-int/lit8 v0, v0, 0x1f

    .line 73
    .line 74
    iget-object v1, p0, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz v1, :cond_6

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    goto :goto_6

    .line 83
    :cond_6
    move v1, v3

    .line 84
    :goto_6
    add-int/2addr v0, v1

    .line 85
    mul-int/lit8 v0, v0, 0x1f

    .line 86
    .line 87
    iget-object v1, p0, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 88
    .line 89
    if-eqz v1, :cond_7

    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    goto :goto_7

    .line 96
    :cond_7
    move v1, v3

    .line 97
    :goto_7
    add-int/2addr v0, v1

    .line 98
    mul-int/lit8 v0, v0, 0x1f

    .line 99
    .line 100
    iget-object v1, p0, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 101
    .line 102
    if-eqz v1, :cond_8

    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    goto :goto_8

    .line 109
    :cond_8
    move v1, v3

    .line 110
    :goto_8
    add-int/2addr v0, v1

    .line 111
    mul-int/lit8 v0, v0, 0x1f

    .line 112
    .line 113
    iget-object v1, p0, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v1, :cond_9

    .line 116
    .line 117
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    goto :goto_9

    .line 122
    :cond_9
    move v1, v3

    .line 123
    :goto_9
    add-int/2addr v0, v1

    .line 124
    mul-int/lit8 v0, v0, 0x1f

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 127
    .line 128
    if-eqz v1, :cond_a

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    goto :goto_a

    .line 135
    :cond_a
    move v1, v3

    .line 136
    :goto_a
    add-int/2addr v0, v1

    .line 137
    mul-int/lit8 v0, v0, 0x1f

    .line 138
    .line 139
    iget-object v1, p0, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 140
    .line 141
    if-eqz v1, :cond_b

    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    goto :goto_b

    .line 148
    :cond_b
    move v1, v3

    .line 149
    :goto_b
    add-int/2addr v0, v1

    .line 150
    mul-int/lit8 v0, v0, 0x1f

    .line 151
    .line 152
    iget-object v1, p0, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 153
    .line 154
    if-eqz v1, :cond_c

    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    goto :goto_c

    .line 161
    :cond_c
    move v1, v3

    .line 162
    :goto_c
    add-int/2addr v0, v1

    .line 163
    mul-int/lit8 v0, v0, 0x1f

    .line 164
    .line 165
    iget-object v1, p0, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 166
    .line 167
    if-eqz v1, :cond_d

    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/lang/Boolean;->hashCode()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    goto :goto_d

    .line 174
    :cond_d
    move v1, v3

    .line 175
    :goto_d
    add-int/2addr v0, v1

    .line 176
    mul-int/lit8 v0, v0, 0x1f

    .line 177
    .line 178
    iget-boolean v1, p0, Lcom/apple/android/music/L;->Z:Z

    .line 179
    .line 180
    add-int/2addr v0, v1

    .line 181
    mul-int/lit8 v0, v0, 0x1f

    .line 182
    .line 183
    iget-boolean v1, p0, Lcom/apple/android/music/L;->a0:Z

    .line 184
    .line 185
    add-int/2addr v0, v1

    .line 186
    mul-int/lit8 v0, v0, 0x1f

    .line 187
    .line 188
    iget-boolean v1, p0, Lcom/apple/android/music/L;->b0:Z

    .line 189
    .line 190
    add-int/2addr v0, v1

    .line 191
    mul-int/lit16 v0, v0, 0x3c1

    .line 192
    .line 193
    iget-object v1, p0, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 194
    .line 195
    if-eqz v1, :cond_e

    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    goto :goto_e

    .line 202
    :cond_e
    move v1, v3

    .line 203
    :goto_e
    add-int/2addr v0, v1

    .line 204
    mul-int/lit8 v0, v0, 0x1f

    .line 205
    .line 206
    iget-object v1, p0, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 207
    .line 208
    if-eqz v1, :cond_f

    .line 209
    .line 210
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    goto :goto_f

    .line 215
    :cond_f
    move v1, v3

    .line 216
    :goto_f
    add-int/2addr v0, v1

    .line 217
    mul-int/lit8 v0, v0, 0x1f

    .line 218
    .line 219
    iget-boolean v1, p0, Lcom/apple/android/music/L;->e0:Z

    .line 220
    .line 221
    add-int/2addr v0, v1

    .line 222
    mul-int/lit8 v0, v0, 0x1f

    .line 223
    .line 224
    iget-object v1, p0, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 225
    .line 226
    if-eqz v1, :cond_10

    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    goto :goto_10

    .line 233
    :cond_10
    move v1, v3

    .line 234
    :goto_10
    add-int/2addr v0, v1

    .line 235
    mul-int/lit8 v0, v0, 0x1f

    .line 236
    .line 237
    iget-object p0, p0, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 238
    .line 239
    if-eqz p0, :cond_11

    .line 240
    .line 241
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->hashCode()I

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    :cond_11
    add-int/2addr v0, v3

    .line 246
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d021b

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
    const-string v1, "CollectionPageUberHeaderBindingModel_{imageUrls="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", statusBarHeight="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", videoAssetUrl="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", entityType="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", title="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/L;->T:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/L;->U:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", notes="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", audioTraits="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", isAddMusicMode="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", isSelectAllChecked="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-boolean v1, p0, Lcom/apple/android/music/L;->Z:Z

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", isDarkArtwork="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-boolean v1, p0, Lcom/apple/android/music/L;->a0:Z

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", titleExistsInImage="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-boolean v1, p0, Lcom/apple/android/music/L;->b0:Z

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", extendGradientHeightPercent=null, artworkBGColor="

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v1, p0, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", extendGradientColor="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v1, p0, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", isFavorite="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-boolean v1, p0, Lcom/apple/android/music/L;->e0:Z

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v1, ", placeholderId="

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v1, ", actionButtonState="

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    iget-object v1, p0, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v1, "}"

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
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
    iget-object v0, p0, Lcom/apple/android/music/L;->y:Lcom/airbnb/epoxy/h0;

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
    invoke-interface/range {v0 .. v6}, Lcom/airbnb/epoxy/h0;->a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V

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
    iget-object v0, p0, Lcom/apple/android/music/L;->x:Lcom/airbnb/epoxy/i0;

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
