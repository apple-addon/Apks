.class public Lcom/apple/android/music/M0;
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

.field public L:Landroidx/lifecycle/MutableLiveData;

.field public M:Ljava/lang/String;

.field public Q:Z

.field public T:Ljava/lang/String;

.field public U:Ljava/lang/String;

.field public V:Ljava/lang/String;

.field public W:Ljava/lang/String;

.field public X:Ljava/lang/String;

.field public Y:Ljava/lang/String;

.field public Z:Z

.field public a0:Ljava/lang/Integer;

.field public b0:Z

.field public c0:Z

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

.field public k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

.field public l:LH6/b;

.field public x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

.field public y:Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;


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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/M0;->M(Lcom/airbnb/epoxy/l$a;)V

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
    iget-object v0, p0, Lcom/apple/android/music/M0;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;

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
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V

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
    iget-object v0, p0, Lcom/apple/android/music/M0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/M0;->M(Lcom/airbnb/epoxy/l$a;)V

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_f

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    const/16 v1, 0xbf

    .line 14
    .line 15
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_e

    .line 20
    .line 21
    const/16 v0, 0x50

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_d

    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->Q:Z

    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/16 v1, 0xd1

    .line 38
    .line 39
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_c

    .line 44
    .line 45
    const/16 v0, 0x48

    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_b

    .line 54
    .line 55
    const/16 v0, 0x1a

    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_a

    .line 64
    .line 65
    const/16 v0, 0x1cc

    .line 66
    .line 67
    iget-object v1, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_9

    .line 74
    .line 75
    const/16 v0, 0x1b9

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_8

    .line 84
    .line 85
    const/16 v0, 0x1a8

    .line 86
    .line 87
    iget-object v1, p0, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_7

    .line 94
    .line 95
    const/16 v0, 0x6c

    .line 96
    .line 97
    iget-object v1, p0, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->Z:Z

    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/16 v1, 0xdf

    .line 112
    .line 113
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    const/16 v0, 0x83

    .line 120
    .line 121
    iget-object v1, p0, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 122
    .line 123
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_4

    .line 128
    .line 129
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->b0:Z

    .line 130
    .line 131
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const/16 v1, 0xde

    .line 136
    .line 137
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_3

    .line 142
    .line 143
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->c0:Z

    .line 144
    .line 145
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const/16 v1, 0xec

    .line 150
    .line 151
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_2

    .line 156
    .line 157
    const/16 v0, 0x1c6

    .line 158
    .line 159
    iget-object v1, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_1

    .line 166
    .line 167
    const/16 v0, 0x29

    .line 168
    .line 169
    iget-object p0, p0, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 170
    .line 171
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    if-eqz p0, :cond_0

    .line 176
    .line 177
    return-void

    .line 178
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 179
    .line 180
    const-string p1, "The attribute badgeProfileAttributesList was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 181
    .line 182
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p0

    .line 186
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 187
    .line 188
    const-string p1, "The attribute upcomingTime was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 189
    .line 190
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p0

    .line 194
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 195
    .line 196
    const-string p1, "The attribute isLive was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 197
    .line 198
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    throw p0

    .line 202
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 203
    .line 204
    const-string p1, "The attribute isExplanationVisible was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 205
    .line 206
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw p0

    .line 210
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 211
    .line 212
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 213
    .line 214
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw p0

    .line 218
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 219
    .line 220
    const-string p1, "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 221
    .line 222
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw p0

    .line 226
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 227
    .line 228
    const-string p1, "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 229
    .line 230
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw p0

    .line 234
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 235
    .line 236
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 237
    .line 238
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw p0

    .line 242
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 243
    .line 244
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 245
    .line 246
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 251
    .line 252
    const-string p1, "The attribute videoAssetUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 253
    .line 254
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw p0

    .line 258
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 259
    .line 260
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 261
    .line 262
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw p0

    .line 266
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 267
    .line 268
    const-string p1, "The attribute cardBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 269
    .line 270
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw p0

    .line 274
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 275
    .line 276
    const-string p1, "The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 277
    .line 278
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw p0

    .line 282
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 283
    .line 284
    const-string p1, "The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 285
    .line 286
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    throw p0

    .line 290
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 291
    .line 292
    const-string p1, "The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 293
    .line 294
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw p0

    .line 298
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 299
    .line 300
    const-string p1, "The attribute explanation was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 301
    .line 302
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/M0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/M0;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/M0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0x88

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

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
    iget-object v0, p1, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    const/16 v1, 0xbf

    .line 55
    .line 56
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object v1, p1, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    :goto_2
    const/16 v0, 0x50

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->Q:Z

    .line 84
    .line 85
    iget-boolean v1, p1, Lcom/apple/android/music/M0;->Q:Z

    .line 86
    .line 87
    if-eq v0, v1, :cond_7

    .line 88
    .line 89
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const/16 v1, 0xd1

    .line 94
    .line 95
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    iget-object v1, p1, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_9

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_8
    iget-object v0, p1, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v0, :cond_9

    .line 114
    .line 115
    :goto_3
    const/16 v0, 0x48

    .line 116
    .line 117
    iget-object v1, p0, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 123
    .line 124
    if-eqz v0, :cond_a

    .line 125
    .line 126
    iget-object v1, p1, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_b

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_a
    iget-object v0, p1, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v0, :cond_b

    .line 138
    .line 139
    :goto_4
    const/16 v0, 0x1a

    .line 140
    .line 141
    iget-object v1, p0, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    :cond_b
    iget-object v0, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 147
    .line 148
    if-eqz v0, :cond_c

    .line 149
    .line 150
    iget-object v1, p1, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_d

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_c
    iget-object v0, p1, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 160
    .line 161
    if-eqz v0, :cond_d

    .line 162
    .line 163
    :goto_5
    const/16 v0, 0x1cc

    .line 164
    .line 165
    iget-object v1, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 171
    .line 172
    if-eqz v0, :cond_e

    .line 173
    .line 174
    iget-object v1, p1, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-nez v0, :cond_f

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_e
    iget-object v0, p1, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz v0, :cond_f

    .line 186
    .line 187
    :goto_6
    const/16 v0, 0x1b9

    .line 188
    .line 189
    iget-object v1, p0, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    :cond_f
    iget-object v0, p0, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 195
    .line 196
    if-eqz v0, :cond_10

    .line 197
    .line 198
    iget-object v1, p1, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 208
    .line 209
    if-eqz v0, :cond_11

    .line 210
    .line 211
    :goto_7
    const/16 v0, 0x1a8

    .line 212
    .line 213
    iget-object v1, p0, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    :cond_11
    iget-object v0, p0, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 219
    .line 220
    if-eqz v0, :cond_12

    .line 221
    .line 222
    iget-object v1, p1, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 232
    .line 233
    if-eqz v0, :cond_13

    .line 234
    .line 235
    :goto_8
    const/16 v0, 0x6c

    .line 236
    .line 237
    iget-object v1, p0, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    :cond_13
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->Z:Z

    .line 243
    .line 244
    iget-boolean v1, p1, Lcom/apple/android/music/M0;->Z:Z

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
    const/16 v1, 0xdf

    .line 253
    .line 254
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 258
    .line 259
    if-eqz v0, :cond_15

    .line 260
    .line 261
    iget-object v1, p1, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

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
    iget-object v0, p1, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 271
    .line 272
    if-eqz v0, :cond_16

    .line 273
    .line 274
    :goto_9
    const/16 v0, 0x83

    .line 275
    .line 276
    iget-object v1, p0, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 277
    .line 278
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    :cond_16
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->b0:Z

    .line 282
    .line 283
    iget-boolean v1, p1, Lcom/apple/android/music/M0;->b0:Z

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
    const/16 v1, 0xde

    .line 292
    .line 293
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    :cond_17
    iget-boolean v0, p0, Lcom/apple/android/music/M0;->c0:Z

    .line 297
    .line 298
    iget-boolean v1, p1, Lcom/apple/android/music/M0;->c0:Z

    .line 299
    .line 300
    if-eq v0, v1, :cond_18

    .line 301
    .line 302
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    const/16 v1, 0xec

    .line 307
    .line 308
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    :cond_18
    iget-object v0, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 312
    .line 313
    if-eqz v0, :cond_19

    .line 314
    .line 315
    iget-object v1, p1, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    if-nez v0, :cond_1a

    .line 322
    .line 323
    goto :goto_a

    .line 324
    :cond_19
    iget-object v0, p1, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 325
    .line 326
    if-eqz v0, :cond_1a

    .line 327
    .line 328
    :goto_a
    const/16 v0, 0x1c6

    .line 329
    .line 330
    iget-object v1, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 331
    .line 332
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    :cond_1a
    iget-object v0, p0, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 336
    .line 337
    iget-object p1, p1, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 338
    .line 339
    if-eqz v0, :cond_1b

    .line 340
    .line 341
    invoke-interface {v0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    if-nez p1, :cond_1c

    .line 346
    .line 347
    goto :goto_b

    .line 348
    :cond_1b
    if-eqz p1, :cond_1c

    .line 349
    .line 350
    :goto_b
    const/16 p1, 0x29

    .line 351
    .line 352
    iget-object p0, p0, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 353
    .line 354
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    :cond_1c
    return-void
.end method

.method public final M(Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/M0;->l:LH6/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p0, p1}, LH6/b;->d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V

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
    iget-object v0, p0, Lcom/apple/android/music/M0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    instance-of v1, p1, Lcom/apple/android/music/M0;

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
    check-cast p1, Lcom/apple/android/music/M0;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/M0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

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
    iget-object v3, p1, Lcom/apple/android/music/M0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->l:LH6/b;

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
    iget-object v3, p1, Lcom/apple/android/music/M0;->l:LH6/b;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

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
    iget-object v3, p1, Lcom/apple/android/music/M0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;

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
    iget-object v3, p1, Lcom/apple/android/music/M0;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 96
    .line 97
    if-eqz v1, :cond_f

    .line 98
    .line 99
    iget-object v3, p1, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    iget-object v1, p1, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v1, :cond_10

    .line 112
    .line 113
    goto/16 :goto_8

    .line 114
    .line 115
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

    .line 116
    .line 117
    if-eqz v1, :cond_11

    .line 118
    .line 119
    iget-object v3, p1, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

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
    iget-object v1, p1, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

    .line 130
    .line 131
    if-eqz v1, :cond_12

    .line 132
    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v1, :cond_13

    .line 138
    .line 139
    iget-object v3, p1, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

    .line 150
    .line 151
    if-eqz v1, :cond_14

    .line 152
    .line 153
    goto/16 :goto_8

    .line 154
    .line 155
    :cond_14
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->Q:Z

    .line 156
    .line 157
    iget-boolean v3, p1, Lcom/apple/android/music/M0;->Q:Z

    .line 158
    .line 159
    if-eq v1, v3, :cond_15

    .line 160
    .line 161
    goto/16 :goto_8

    .line 162
    .line 163
    :cond_15
    iget-object v1, p0, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 164
    .line 165
    if-eqz v1, :cond_16

    .line 166
    .line 167
    iget-object v3, p1, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-nez v1, :cond_17

    .line 174
    .line 175
    goto/16 :goto_8

    .line 176
    .line 177
    :cond_16
    iget-object v1, p1, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 178
    .line 179
    if-eqz v1, :cond_17

    .line 180
    .line 181
    goto/16 :goto_8

    .line 182
    .line 183
    :cond_17
    iget-object v1, p0, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz v1, :cond_18

    .line 186
    .line 187
    iget-object v3, p1, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_19

    .line 194
    .line 195
    goto/16 :goto_8

    .line 196
    .line 197
    :cond_18
    iget-object v1, p1, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 198
    .line 199
    if-eqz v1, :cond_19

    .line 200
    .line 201
    goto/16 :goto_8

    .line 202
    .line 203
    :cond_19
    iget-object v1, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 204
    .line 205
    if-eqz v1, :cond_1a

    .line 206
    .line 207
    iget-object v3, p1, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-nez v1, :cond_1b

    .line 214
    .line 215
    goto/16 :goto_8

    .line 216
    .line 217
    :cond_1a
    iget-object v1, p1, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 218
    .line 219
    if-eqz v1, :cond_1b

    .line 220
    .line 221
    goto/16 :goto_8

    .line 222
    .line 223
    :cond_1b
    iget-object v1, p0, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 224
    .line 225
    if-eqz v1, :cond_1c

    .line 226
    .line 227
    iget-object v3, p1, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 228
    .line 229
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-nez v1, :cond_1d

    .line 234
    .line 235
    goto/16 :goto_8

    .line 236
    .line 237
    :cond_1c
    iget-object v1, p1, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 238
    .line 239
    if-eqz v1, :cond_1d

    .line 240
    .line 241
    goto/16 :goto_8

    .line 242
    .line 243
    :cond_1d
    iget-object v1, p0, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 244
    .line 245
    if-eqz v1, :cond_1e

    .line 246
    .line 247
    iget-object v3, p1, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-nez v1, :cond_1f

    .line 254
    .line 255
    goto/16 :goto_8

    .line 256
    .line 257
    :cond_1e
    iget-object v1, p1, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 258
    .line 259
    if-eqz v1, :cond_1f

    .line 260
    .line 261
    goto/16 :goto_8

    .line 262
    .line 263
    :cond_1f
    iget-object v1, p0, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 264
    .line 265
    if-eqz v1, :cond_20

    .line 266
    .line 267
    iget-object v3, p1, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-nez v1, :cond_21

    .line 274
    .line 275
    goto :goto_8

    .line 276
    :cond_20
    iget-object v1, p1, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 277
    .line 278
    if-eqz v1, :cond_21

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_21
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->Z:Z

    .line 282
    .line 283
    iget-boolean v3, p1, Lcom/apple/android/music/M0;->Z:Z

    .line 284
    .line 285
    if-eq v1, v3, :cond_22

    .line 286
    .line 287
    goto :goto_8

    .line 288
    :cond_22
    iget-object v1, p0, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 289
    .line 290
    if-eqz v1, :cond_23

    .line 291
    .line 292
    iget-object v3, p1, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 293
    .line 294
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-nez v1, :cond_24

    .line 299
    .line 300
    goto :goto_8

    .line 301
    :cond_23
    iget-object v1, p1, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 302
    .line 303
    if-eqz v1, :cond_24

    .line 304
    .line 305
    goto :goto_8

    .line 306
    :cond_24
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->b0:Z

    .line 307
    .line 308
    iget-boolean v3, p1, Lcom/apple/android/music/M0;->b0:Z

    .line 309
    .line 310
    if-eq v1, v3, :cond_25

    .line 311
    .line 312
    goto :goto_8

    .line 313
    :cond_25
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->c0:Z

    .line 314
    .line 315
    iget-boolean v3, p1, Lcom/apple/android/music/M0;->c0:Z

    .line 316
    .line 317
    if-eq v1, v3, :cond_26

    .line 318
    .line 319
    goto :goto_8

    .line 320
    :cond_26
    iget-object v1, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 321
    .line 322
    if-eqz v1, :cond_27

    .line 323
    .line 324
    iget-object v3, p1, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 325
    .line 326
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    if-nez v1, :cond_28

    .line 331
    .line 332
    goto :goto_8

    .line 333
    :cond_27
    iget-object v1, p1, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 334
    .line 335
    if-eqz v1, :cond_28

    .line 336
    .line 337
    goto :goto_8

    .line 338
    :cond_28
    iget-object p0, p0, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 339
    .line 340
    if-eqz p0, :cond_29

    .line 341
    .line 342
    iget-object p1, p1, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 343
    .line 344
    invoke-interface {p0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result p0

    .line 348
    if-nez p0, :cond_2a

    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_29
    iget-object p0, p1, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 352
    .line 353
    if-eqz p0, :cond_2a

    .line 354
    .line 355
    :goto_8
    return v2

    .line 356
    :cond_2a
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
    iget-object v1, p0, Lcom/apple/android/music/M0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->l:LH6/b;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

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
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->Q:Z

    .line 88
    .line 89
    add-int/2addr v0, v1

    .line 90
    mul-int/lit8 v0, v0, 0x1f

    .line 91
    .line 92
    iget-object v1, p0, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 93
    .line 94
    if-eqz v1, :cond_7

    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    goto :goto_7

    .line 101
    :cond_7
    move v1, v3

    .line 102
    :goto_7
    add-int/2addr v0, v1

    .line 103
    mul-int/lit8 v0, v0, 0x1f

    .line 104
    .line 105
    iget-object v1, p0, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    goto :goto_8

    .line 114
    :cond_8
    move v1, v3

    .line 115
    :goto_8
    add-int/2addr v0, v1

    .line 116
    mul-int/lit8 v0, v0, 0x1f

    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 119
    .line 120
    if-eqz v1, :cond_9

    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    goto :goto_9

    .line 127
    :cond_9
    move v1, v3

    .line 128
    :goto_9
    add-int/2addr v0, v1

    .line 129
    mul-int/lit8 v0, v0, 0x1f

    .line 130
    .line 131
    iget-object v1, p0, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v1, :cond_a

    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    goto :goto_a

    .line 140
    :cond_a
    move v1, v3

    .line 141
    :goto_a
    add-int/2addr v0, v1

    .line 142
    mul-int/lit8 v0, v0, 0x1f

    .line 143
    .line 144
    iget-object v1, p0, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v1, :cond_b

    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    goto :goto_b

    .line 153
    :cond_b
    move v1, v3

    .line 154
    :goto_b
    add-int/2addr v0, v1

    .line 155
    mul-int/lit8 v0, v0, 0x1f

    .line 156
    .line 157
    iget-object v1, p0, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 158
    .line 159
    if-eqz v1, :cond_c

    .line 160
    .line 161
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    goto :goto_c

    .line 166
    :cond_c
    move v1, v3

    .line 167
    :goto_c
    add-int/2addr v0, v1

    .line 168
    mul-int/lit8 v0, v0, 0x1f

    .line 169
    .line 170
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->Z:Z

    .line 171
    .line 172
    add-int/2addr v0, v1

    .line 173
    mul-int/lit8 v0, v0, 0x1f

    .line 174
    .line 175
    iget-object v1, p0, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 176
    .line 177
    if-eqz v1, :cond_d

    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    goto :goto_d

    .line 184
    :cond_d
    move v1, v3

    .line 185
    :goto_d
    add-int/2addr v0, v1

    .line 186
    mul-int/lit8 v0, v0, 0x1f

    .line 187
    .line 188
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->b0:Z

    .line 189
    .line 190
    add-int/2addr v0, v1

    .line 191
    mul-int/lit8 v0, v0, 0x1f

    .line 192
    .line 193
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->c0:Z

    .line 194
    .line 195
    add-int/2addr v0, v1

    .line 196
    mul-int/lit8 v0, v0, 0x1f

    .line 197
    .line 198
    iget-object v1, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 199
    .line 200
    if-eqz v1, :cond_e

    .line 201
    .line 202
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    goto :goto_e

    .line 207
    :cond_e
    move v1, v3

    .line 208
    :goto_e
    add-int/2addr v0, v1

    .line 209
    mul-int/lit8 v0, v0, 0x1f

    .line 210
    .line 211
    iget-object p0, p0, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 212
    .line 213
    if-eqz p0, :cond_f

    .line 214
    .line 215
    invoke-interface {p0}, Ljava/util/List;->hashCode()I

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    :cond_f
    add-int/2addr v0, v3

    .line 220
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d04b5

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
    const-string v1, "PowerSwooshContainerABindingModel_{explanation="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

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
    iget-object v1, p0, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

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
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->Q:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", cardBGColor="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", artworkBGColor="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", videoAssetUrl="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", title="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", subtitle="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", description="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", isExplicit="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->Z:Z

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", entityType="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", isExplanationVisible="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->b0:Z

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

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
    iget-boolean v1, p0, Lcom/apple/android/music/M0;->c0:Z

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", upcomingTime="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v1, p0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", badgeProfileAttributesList="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-object v1, p0, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v1, "}"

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

.method public final w(FFIILjava/lang/Object;)V
    .locals 7

    .line 1
    move-object v2, p5

    .line 2
    check-cast v2, Lcom/airbnb/epoxy/l$a;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/M0;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;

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
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;->a(Lcom/airbnb/epoxy/l;Lcom/airbnb/epoxy/l$a;FFII)V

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
    iget-object v0, p0, Lcom/apple/android/music/M0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
