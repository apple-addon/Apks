.class public final Lcom/apple/android/music/l0;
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

.field public L:Z

.field public M:Ljava/lang/String;

.field public Q:Ljava/lang/Integer;

.field public T:Lcom/apple/android/music/i0;

.field public U:Ljava/lang/String;

.field public V:Ljava/lang/Integer;

.field public W:Ljava/lang/String;

.field public X:Ljava/lang/String;

.field public Y:Ljava/lang/Integer;

.field public Z:Ljava/lang/String;

.field public a0:Ljava/lang/Integer;

.field public b0:Ljava/lang/Integer;

.field public c0:Z

.field public d0:Ljava/util/List;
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

.field public k:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/l0;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/apple/android/music/radio2/RadioEpoxyController$g;

.field public x:I

.field public y:Landroidx/lifecycle/MutableLiveData;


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
    iget-object v0, p0, Lcom/apple/android/music/l0;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController$g;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    iget v0, p0, Lcom/apple/android/music/l0;->x:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x150

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_10

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 16
    .line 17
    const/16 v1, 0xbf

    .line 18
    .line 19
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_f

    .line 24
    .line 25
    const/16 v0, 0x50

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_e

    .line 34
    .line 35
    iget-boolean v0, p0, Lcom/apple/android/music/l0;->L:Z

    .line 36
    .line 37
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/16 v1, 0xd1

    .line 42
    .line 43
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_d

    .line 48
    .line 49
    const/16 v0, 0x1a

    .line 50
    .line 51
    iget-object v1, p0, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_c

    .line 58
    .line 59
    const/16 v0, 0x143

    .line 60
    .line 61
    iget-object v1, p0, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_b

    .line 68
    .line 69
    const/16 v0, 0x1c

    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 72
    .line 73
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_a

    .line 78
    .line 79
    const/16 v0, 0x44

    .line 80
    .line 81
    iget-object v1, p0, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_9

    .line 88
    .line 89
    const/16 v0, 0x47

    .line 90
    .line 91
    iget-object v1, p0, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_8

    .line 98
    .line 99
    const/16 v0, 0x1b9

    .line 100
    .line 101
    iget-object v1, p0, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_7

    .line 108
    .line 109
    const/16 v0, 0x1a8

    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_6

    .line 118
    .line 119
    const/16 v0, 0x1ab

    .line 120
    .line 121
    iget-object v1, p0, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 122
    .line 123
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_5

    .line 128
    .line 129
    const/16 v0, 0x187

    .line 130
    .line 131
    iget-object v1, p0, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_4

    .line 138
    .line 139
    const/16 v0, 0x188

    .line 140
    .line 141
    iget-object v1, p0, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 142
    .line 143
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_3

    .line 148
    .line 149
    const/16 v0, 0x83

    .line 150
    .line 151
    iget-object v1, p0, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 152
    .line 153
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_2

    .line 158
    .line 159
    iget-boolean v0, p0, Lcom/apple/android/music/l0;->c0:Z

    .line 160
    .line 161
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    const/16 v1, 0xdf

    .line 166
    .line 167
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_1

    .line 172
    .line 173
    const/16 v0, 0x29

    .line 174
    .line 175
    iget-object p0, p0, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

    .line 176
    .line 177
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    if-eqz p0, :cond_0

    .line 182
    .line 183
    return-void

    .line 184
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    const-string p1, "The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 187
    .line 188
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p0

    .line 192
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 193
    .line 194
    const-string p1, "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 195
    .line 196
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw p0

    .line 200
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 201
    .line 202
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 203
    .line 204
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p0

    .line 208
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 209
    .line 210
    const-string p1, "The attribute showProviderVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 211
    .line 212
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 217
    .line 218
    const-string p1, "The attribute showProviderName was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 219
    .line 220
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw p0

    .line 224
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 225
    .line 226
    const-string p1, "The attribute subtitleVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 227
    .line 228
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw p0

    .line 232
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 233
    .line 234
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 235
    .line 236
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    throw p0

    .line 240
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 241
    .line 242
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 243
    .line 244
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw p0

    .line 248
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 249
    .line 250
    const-string p1, "The attribute captionVisibility was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 251
    .line 252
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw p0

    .line 256
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 257
    .line 258
    const-string p1, "The attribute caption was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 259
    .line 260
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw p0

    .line 264
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 265
    .line 266
    const-string p1, "The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 267
    .line 268
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw p0

    .line 272
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 273
    .line 274
    const-string p1, "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 275
    .line 276
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw p0

    .line 280
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 281
    .line 282
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 283
    .line 284
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    throw p0

    .line 288
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 289
    .line 290
    const-string p1, "The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 291
    .line 292
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    throw p0

    .line 296
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 297
    .line 298
    const-string p1, "The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 299
    .line 300
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    throw p0

    .line 304
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 305
    .line 306
    const-string p1, "The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 307
    .line 308
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw p0

    .line 312
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 313
    .line 314
    const-string p1, "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 315
    .line 316
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/l0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/l0;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/l0;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/l0;->x:I

    .line 12
    .line 13
    iget v1, p1, Lcom/apple/android/music/l0;->x:I

    .line 14
    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/16 v1, 0x150

    .line 22
    .line 23
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v1, p1, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget-object v0, p1, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    const/16 v1, 0xbf

    .line 46
    .line 47
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    iget-object v1, p1, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_5

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    iget-object v0, p1, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    :goto_1
    const/16 v0, 0x50

    .line 68
    .line 69
    iget-object v1, p0, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    :cond_5
    iget-boolean v0, p0, Lcom/apple/android/music/l0;->L:Z

    .line 75
    .line 76
    iget-boolean v1, p1, Lcom/apple/android/music/l0;->L:Z

    .line 77
    .line 78
    if-eq v0, v1, :cond_6

    .line 79
    .line 80
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const/16 v1, 0xd1

    .line 85
    .line 86
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 90
    .line 91
    if-eqz v0, :cond_7

    .line 92
    .line 93
    iget-object v1, p1, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_8

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_7
    iget-object v0, p1, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 103
    .line 104
    if-eqz v0, :cond_8

    .line 105
    .line 106
    :goto_2
    const/16 v0, 0x1a

    .line 107
    .line 108
    iget-object v1, p0, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 114
    .line 115
    if-eqz v0, :cond_9

    .line 116
    .line 117
    iget-object v1, p1, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_a

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_9
    iget-object v0, p1, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 127
    .line 128
    if-eqz v0, :cond_a

    .line 129
    .line 130
    :goto_3
    const/16 v0, 0x143

    .line 131
    .line 132
    iget-object v1, p0, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 133
    .line 134
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 138
    .line 139
    if-eqz v0, :cond_b

    .line 140
    .line 141
    iget-object v1, p1, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 142
    .line 143
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-nez v0, :cond_c

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_b
    iget-object v0, p1, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 151
    .line 152
    if-eqz v0, :cond_c

    .line 153
    .line 154
    :goto_4
    const/16 v0, 0x1c

    .line 155
    .line 156
    iget-object v1, p0, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 157
    .line 158
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 162
    .line 163
    if-eqz v0, :cond_d

    .line 164
    .line 165
    iget-object v1, p1, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-nez v0, :cond_e

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_d
    iget-object v0, p1, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 175
    .line 176
    if-eqz v0, :cond_e

    .line 177
    .line 178
    :goto_5
    const/16 v0, 0x44

    .line 179
    .line 180
    iget-object v1, p0, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 186
    .line 187
    if-eqz v0, :cond_f

    .line 188
    .line 189
    iget-object v1, p1, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_10

    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_f
    iget-object v0, p1, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 199
    .line 200
    if-eqz v0, :cond_10

    .line 201
    .line 202
    :goto_6
    const/16 v0, 0x47

    .line 203
    .line 204
    iget-object v1, p0, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 205
    .line 206
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 210
    .line 211
    if-eqz v0, :cond_11

    .line 212
    .line 213
    iget-object v1, p1, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-nez v0, :cond_12

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_11
    iget-object v0, p1, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 223
    .line 224
    if-eqz v0, :cond_12

    .line 225
    .line 226
    :goto_7
    const/16 v0, 0x1b9

    .line 227
    .line 228
    iget-object v1, p0, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 229
    .line 230
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 234
    .line 235
    if-eqz v0, :cond_13

    .line 236
    .line 237
    iget-object v1, p1, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-nez v0, :cond_14

    .line 244
    .line 245
    goto :goto_8

    .line 246
    :cond_13
    iget-object v0, p1, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 247
    .line 248
    if-eqz v0, :cond_14

    .line 249
    .line 250
    :goto_8
    const/16 v0, 0x1a8

    .line 251
    .line 252
    iget-object v1, p0, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 253
    .line 254
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 258
    .line 259
    if-eqz v0, :cond_15

    .line 260
    .line 261
    iget-object v1, p1, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 262
    .line 263
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-nez v0, :cond_16

    .line 268
    .line 269
    goto :goto_9

    .line 270
    :cond_15
    iget-object v0, p1, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 271
    .line 272
    if-eqz v0, :cond_16

    .line 273
    .line 274
    :goto_9
    const/16 v0, 0x1ab

    .line 275
    .line 276
    iget-object v1, p0, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 277
    .line 278
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    :cond_16
    iget-object v0, p0, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 282
    .line 283
    if-eqz v0, :cond_17

    .line 284
    .line 285
    iget-object v1, p1, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-nez v0, :cond_18

    .line 292
    .line 293
    goto :goto_a

    .line 294
    :cond_17
    iget-object v0, p1, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 295
    .line 296
    if-eqz v0, :cond_18

    .line 297
    .line 298
    :goto_a
    const/16 v0, 0x187

    .line 299
    .line 300
    iget-object v1, p0, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    :cond_18
    iget-object v0, p0, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 306
    .line 307
    if-eqz v0, :cond_19

    .line 308
    .line 309
    iget-object v1, p1, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 310
    .line 311
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-nez v0, :cond_1a

    .line 316
    .line 317
    goto :goto_b

    .line 318
    :cond_19
    iget-object v0, p1, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 319
    .line 320
    if-eqz v0, :cond_1a

    .line 321
    .line 322
    :goto_b
    const/16 v0, 0x188

    .line 323
    .line 324
    iget-object v1, p0, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 325
    .line 326
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    :cond_1a
    iget-object v0, p0, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 330
    .line 331
    if-eqz v0, :cond_1b

    .line 332
    .line 333
    iget-object v1, p1, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 334
    .line 335
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-nez v0, :cond_1c

    .line 340
    .line 341
    goto :goto_c

    .line 342
    :cond_1b
    iget-object v0, p1, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 343
    .line 344
    if-eqz v0, :cond_1c

    .line 345
    .line 346
    :goto_c
    const/16 v0, 0x83

    .line 347
    .line 348
    iget-object v1, p0, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 349
    .line 350
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    :cond_1c
    iget-boolean v0, p0, Lcom/apple/android/music/l0;->c0:Z

    .line 354
    .line 355
    iget-boolean v1, p1, Lcom/apple/android/music/l0;->c0:Z

    .line 356
    .line 357
    if-eq v0, v1, :cond_1d

    .line 358
    .line 359
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    const/16 v1, 0xdf

    .line 364
    .line 365
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    :cond_1d
    iget-object v0, p0, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

    .line 369
    .line 370
    iget-object p1, p1, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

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
    iget-object p0, p0, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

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
    iget-object v0, p0, Lcom/apple/android/music/l0;->k:Lcom/airbnb/epoxy/b0;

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
    goto/16 :goto_5

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/l0;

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
    check-cast p1, Lcom/apple/android/music/l0;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/l0;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v3, p1, Lcom/apple/android/music/l0;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v1, p0, Lcom/apple/android/music/l0;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$g;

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
    iget-object v3, p1, Lcom/apple/android/music/l0;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$g;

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
    iget v1, p0, Lcom/apple/android/music/l0;->x:I

    .line 60
    .line 61
    iget v3, p1, Lcom/apple/android/music/l0;->x:I

    .line 62
    .line 63
    if-eq v1, v3, :cond_9

    .line 64
    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 68
    .line 69
    if-eqz v1, :cond_a

    .line 70
    .line 71
    iget-object v3, p1, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 72
    .line 73
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_b

    .line 78
    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_a
    iget-object v1, p1, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    if-eqz v1, :cond_b

    .line 84
    .line 85
    goto/16 :goto_4

    .line 86
    .line 87
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 88
    .line 89
    if-eqz v1, :cond_c

    .line 90
    .line 91
    iget-object v3, p1, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_d

    .line 98
    .line 99
    goto/16 :goto_4

    .line 100
    .line 101
    :cond_c
    iget-object v1, p1, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 102
    .line 103
    if-eqz v1, :cond_d

    .line 104
    .line 105
    goto/16 :goto_4

    .line 106
    .line 107
    :cond_d
    iget-boolean v1, p0, Lcom/apple/android/music/l0;->L:Z

    .line 108
    .line 109
    iget-boolean v3, p1, Lcom/apple/android/music/l0;->L:Z

    .line 110
    .line 111
    if-eq v1, v3, :cond_e

    .line 112
    .line 113
    goto/16 :goto_4

    .line 114
    .line 115
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v1, :cond_f

    .line 118
    .line 119
    iget-object v3, p1, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_10

    .line 126
    .line 127
    goto/16 :goto_4

    .line 128
    .line 129
    :cond_f
    iget-object v1, p1, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v1, :cond_10

    .line 132
    .line 133
    goto/16 :goto_4

    .line 134
    .line 135
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 136
    .line 137
    if-eqz v1, :cond_11

    .line 138
    .line 139
    iget-object v3, p1, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 140
    .line 141
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_12

    .line 146
    .line 147
    goto/16 :goto_4

    .line 148
    .line 149
    :cond_11
    iget-object v1, p1, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 150
    .line 151
    if-eqz v1, :cond_12

    .line 152
    .line 153
    goto/16 :goto_4

    .line 154
    .line 155
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 156
    .line 157
    if-eqz v1, :cond_13

    .line 158
    .line 159
    iget-object v3, p1, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 160
    .line 161
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-nez v1, :cond_14

    .line 166
    .line 167
    goto/16 :goto_4

    .line 168
    .line 169
    :cond_13
    iget-object v1, p1, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 170
    .line 171
    if-eqz v1, :cond_14

    .line 172
    .line 173
    goto/16 :goto_4

    .line 174
    .line 175
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 176
    .line 177
    if-eqz v1, :cond_15

    .line 178
    .line 179
    iget-object v3, p1, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-nez v1, :cond_16

    .line 186
    .line 187
    goto/16 :goto_4

    .line 188
    .line 189
    :cond_15
    iget-object v1, p1, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 190
    .line 191
    if-eqz v1, :cond_16

    .line 192
    .line 193
    goto/16 :goto_4

    .line 194
    .line 195
    :cond_16
    iget-object v1, p0, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 196
    .line 197
    if-eqz v1, :cond_17

    .line 198
    .line 199
    iget-object v3, p1, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 200
    .line 201
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-nez v1, :cond_18

    .line 206
    .line 207
    goto/16 :goto_4

    .line 208
    .line 209
    :cond_17
    iget-object v1, p1, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 210
    .line 211
    if-eqz v1, :cond_18

    .line 212
    .line 213
    goto/16 :goto_4

    .line 214
    .line 215
    :cond_18
    iget-object v1, p0, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 216
    .line 217
    if-eqz v1, :cond_19

    .line 218
    .line 219
    iget-object v3, p1, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-nez v1, :cond_1a

    .line 226
    .line 227
    goto/16 :goto_4

    .line 228
    .line 229
    :cond_19
    iget-object v1, p1, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 230
    .line 231
    if-eqz v1, :cond_1a

    .line 232
    .line 233
    goto/16 :goto_4

    .line 234
    .line 235
    :cond_1a
    iget-object v1, p0, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 236
    .line 237
    if-eqz v1, :cond_1b

    .line 238
    .line 239
    iget-object v3, p1, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-nez v1, :cond_1c

    .line 246
    .line 247
    goto/16 :goto_4

    .line 248
    .line 249
    :cond_1b
    iget-object v1, p1, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 250
    .line 251
    if-eqz v1, :cond_1c

    .line 252
    .line 253
    goto/16 :goto_4

    .line 254
    .line 255
    :cond_1c
    iget-object v1, p0, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 256
    .line 257
    if-eqz v1, :cond_1d

    .line 258
    .line 259
    iget-object v3, p1, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 260
    .line 261
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    if-nez v1, :cond_1e

    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_1d
    iget-object v1, p1, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 269
    .line 270
    if-eqz v1, :cond_1e

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_1e
    iget-object v1, p0, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 274
    .line 275
    if-eqz v1, :cond_1f

    .line 276
    .line 277
    iget-object v3, p1, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 278
    .line 279
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-nez v1, :cond_20

    .line 284
    .line 285
    goto :goto_4

    .line 286
    :cond_1f
    iget-object v1, p1, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 287
    .line 288
    if-eqz v1, :cond_20

    .line 289
    .line 290
    goto :goto_4

    .line 291
    :cond_20
    iget-object v1, p0, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 292
    .line 293
    if-eqz v1, :cond_21

    .line 294
    .line 295
    iget-object v3, p1, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 296
    .line 297
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    if-nez v1, :cond_22

    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_21
    iget-object v1, p1, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 305
    .line 306
    if-eqz v1, :cond_22

    .line 307
    .line 308
    goto :goto_4

    .line 309
    :cond_22
    iget-object v1, p0, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 310
    .line 311
    if-eqz v1, :cond_23

    .line 312
    .line 313
    iget-object v3, p1, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 314
    .line 315
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-nez v1, :cond_24

    .line 320
    .line 321
    goto :goto_4

    .line 322
    :cond_23
    iget-object v1, p1, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 323
    .line 324
    if-eqz v1, :cond_24

    .line 325
    .line 326
    goto :goto_4

    .line 327
    :cond_24
    iget-boolean v1, p0, Lcom/apple/android/music/l0;->c0:Z

    .line 328
    .line 329
    iget-boolean v3, p1, Lcom/apple/android/music/l0;->c0:Z

    .line 330
    .line 331
    if-eq v1, v3, :cond_25

    .line 332
    .line 333
    goto :goto_4

    .line 334
    :cond_25
    iget-object p0, p0, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

    .line 335
    .line 336
    if-eqz p0, :cond_26

    .line 337
    .line 338
    iget-object p1, p1, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

    .line 339
    .line 340
    invoke-interface {p0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result p0

    .line 344
    if-nez p0, :cond_27

    .line 345
    .line 346
    goto :goto_4

    .line 347
    :cond_26
    iget-object p0, p1, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

    .line 348
    .line 349
    if-eqz p0, :cond_27

    .line 350
    .line 351
    :goto_4
    return v2

    .line 352
    :cond_27
    :goto_5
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
    iget-object v1, p0, Lcom/apple/android/music/l0;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v1, p0, Lcom/apple/android/music/l0;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$g;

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
    iget v1, p0, Lcom/apple/android/music/l0;->x:I

    .line 29
    .line 30
    add-int/2addr v0, v1

    .line 31
    mul-int/lit8 v0, v0, 0x1f

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move v1, v3

    .line 43
    :goto_2
    add-int/2addr v0, v1

    .line 44
    mul-int/lit8 v0, v0, 0x1f

    .line 45
    .line 46
    iget-object v1, p0, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    move v1, v3

    .line 56
    :goto_3
    add-int/2addr v0, v1

    .line 57
    mul-int/lit8 v0, v0, 0x1f

    .line 58
    .line 59
    iget-boolean v1, p0, Lcom/apple/android/music/l0;->L:Z

    .line 60
    .line 61
    add-int/2addr v0, v1

    .line 62
    mul-int/lit8 v0, v0, 0x1f

    .line 63
    .line 64
    iget-object v1, p0, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 65
    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    move v1, v3

    .line 74
    :goto_4
    add-int/2addr v0, v1

    .line 75
    mul-int/lit8 v0, v0, 0x1f

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 78
    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    goto :goto_5

    .line 86
    :cond_5
    move v1, v3

    .line 87
    :goto_5
    add-int/2addr v0, v1

    .line 88
    mul-int/lit8 v0, v0, 0x1f

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 91
    .line 92
    if-eqz v1, :cond_6

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    goto :goto_6

    .line 99
    :cond_6
    move v1, v3

    .line 100
    :goto_6
    add-int/2addr v0, v1

    .line 101
    mul-int/lit8 v0, v0, 0x1f

    .line 102
    .line 103
    iget-object v1, p0, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 104
    .line 105
    if-eqz v1, :cond_7

    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    goto :goto_7

    .line 112
    :cond_7
    move v1, v3

    .line 113
    :goto_7
    add-int/2addr v0, v1

    .line 114
    mul-int/lit8 v0, v0, 0x1f

    .line 115
    .line 116
    iget-object v1, p0, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 117
    .line 118
    if-eqz v1, :cond_8

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    goto :goto_8

    .line 125
    :cond_8
    move v1, v3

    .line 126
    :goto_8
    add-int/2addr v0, v1

    .line 127
    mul-int/lit8 v0, v0, 0x1f

    .line 128
    .line 129
    iget-object v1, p0, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v1, :cond_9

    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    goto :goto_9

    .line 138
    :cond_9
    move v1, v3

    .line 139
    :goto_9
    add-int/2addr v0, v1

    .line 140
    mul-int/lit8 v0, v0, 0x1f

    .line 141
    .line 142
    iget-object v1, p0, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 143
    .line 144
    if-eqz v1, :cond_a

    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    goto :goto_a

    .line 151
    :cond_a
    move v1, v3

    .line 152
    :goto_a
    add-int/2addr v0, v1

    .line 153
    mul-int/lit8 v0, v0, 0x1f

    .line 154
    .line 155
    iget-object v1, p0, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 156
    .line 157
    if-eqz v1, :cond_b

    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    goto :goto_b

    .line 164
    :cond_b
    move v1, v3

    .line 165
    :goto_b
    add-int/2addr v0, v1

    .line 166
    mul-int/lit8 v0, v0, 0x1f

    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 169
    .line 170
    if-eqz v1, :cond_c

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    goto :goto_c

    .line 177
    :cond_c
    move v1, v3

    .line 178
    :goto_c
    add-int/2addr v0, v1

    .line 179
    mul-int/lit8 v0, v0, 0x1f

    .line 180
    .line 181
    iget-object v1, p0, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 182
    .line 183
    if-eqz v1, :cond_d

    .line 184
    .line 185
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    goto :goto_d

    .line 190
    :cond_d
    move v1, v3

    .line 191
    :goto_d
    add-int/2addr v0, v1

    .line 192
    mul-int/lit8 v0, v0, 0x1f

    .line 193
    .line 194
    iget-object v1, p0, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 195
    .line 196
    if-eqz v1, :cond_e

    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    goto :goto_e

    .line 203
    :cond_e
    move v1, v3

    .line 204
    :goto_e
    add-int/2addr v0, v1

    .line 205
    mul-int/lit8 v0, v0, 0x1f

    .line 206
    .line 207
    iget-boolean v1, p0, Lcom/apple/android/music/l0;->c0:Z

    .line 208
    .line 209
    add-int/2addr v0, v1

    .line 210
    mul-int/lit8 v0, v0, 0x1f

    .line 211
    .line 212
    iget-object p0, p0, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

    .line 213
    .line 214
    if-eqz p0, :cond_f

    .line 215
    .line 216
    invoke-interface {p0}, Ljava/util/List;->hashCode()I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    :cond_f
    add-int/2addr v0, v3

    .line 221
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d03e2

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
    const-string v1, "LargeListD2StationParamBasicTypesBindingModel_{position="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/apple/android/music/l0;->x:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", imageUrls="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", cloudLibraryId="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", isCloudIdUniversal="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/l0;->L:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", artworkBGColor="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", placeholderId="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", artworkShapeType="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", caption="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", captionVisibility="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", title="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", subtitle="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", subtitleVisibility="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", showProviderName="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", showProviderVisibility="

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v1, p0, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", entityType="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v1, p0, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", isExplicit="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-boolean v1, p0, Lcom/apple/android/music/l0;->c0:Z

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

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
    iget-object v1, p0, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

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
    iget-object v0, p0, Lcom/apple/android/music/l0;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController$g;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
