.class public final Lcom/apple/android/music/u1;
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

.field public M:Z

.field public Q:Ljava/lang/String;

.field public T:F

.field public U:Ljava/lang/String;

.field public V:I

.field public W:Lcom/apple/android/music/i0;

.field public k:LX8/T;

.field public l:LX8/U;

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
    iget-object v0, p0, Lcom/apple/android/music/u1;->l:LX8/U;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, LX8/U;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    const/16 v0, 0x1b9

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_c

    .line 10
    .line 11
    const/16 v0, 0x1a8

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_b

    .line 20
    .line 21
    const/16 v0, 0x6c

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_a

    .line 30
    .line 31
    const/16 v0, 0x45

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_9

    .line 39
    .line 40
    const/16 v0, 0x46

    .line 41
    .line 42
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_8

    .line 47
    .line 48
    iget-boolean v0, p0, Lcom/apple/android/music/u1;->L:Z

    .line 49
    .line 50
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/16 v1, 0xdf

    .line 55
    .line 56
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_7

    .line 61
    .line 62
    iget-boolean v0, p0, Lcom/apple/android/music/u1;->M:Z

    .line 63
    .line 64
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const/16 v1, 0xe0

    .line 69
    .line 70
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const/16 v1, 0x5d

    .line 82
    .line 83
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    const/16 v0, 0xbe

    .line 90
    .line 91
    iget-object v1, p0, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_4

    .line 98
    .line 99
    iget v0, p0, Lcom/apple/android/music/u1;->T:F

    .line 100
    .line 101
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const/16 v1, 0xba

    .line 106
    .line 107
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_3

    .line 112
    .line 113
    const/16 v0, 0x1a

    .line 114
    .line 115
    iget-object v1, p0, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_2

    .line 122
    .line 123
    iget v0, p0, Lcom/apple/android/music/u1;->V:I

    .line 124
    .line 125
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const/16 v1, 0x83

    .line 130
    .line 131
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_1

    .line 136
    .line 137
    const/16 v0, 0x1c

    .line 138
    .line 139
    iget-object p0, p0, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 140
    .line 141
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    if-eqz p0, :cond_0

    .line 146
    .line 147
    return-void

    .line 148
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 149
    .line 150
    const-string p1, "The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 151
    .line 152
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw p0

    .line 156
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 157
    .line 158
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 159
    .line 160
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p0

    .line 164
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 165
    .line 166
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 167
    .line 168
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p0

    .line 172
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 173
    .line 174
    const-string p1, "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 175
    .line 176
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw p0

    .line 180
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 181
    .line 182
    const-string p1, "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 183
    .line 184
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw p0

    .line 188
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 189
    .line 190
    const-string p1, "The attribute contentType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 191
    .line 192
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p0

    .line 196
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 197
    .line 198
    const-string p1, "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 199
    .line 200
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw p0

    .line 204
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 205
    .line 206
    const-string p1, "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 207
    .line 208
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw p0

    .line 212
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 213
    .line 214
    const-string p1, "The attribute caption2 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 215
    .line 216
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw p0

    .line 220
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 221
    .line 222
    const-string p1, "The attribute caption1 was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 223
    .line 224
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw p0

    .line 228
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 229
    .line 230
    const-string p1, "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 231
    .line 232
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p0

    .line 236
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 237
    .line 238
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 239
    .line 240
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    throw p0

    .line 244
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 245
    .line 246
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 247
    .line 248
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/u1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/u1;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/u1;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0x1b9

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/16 v0, 0x1a8

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object v1, p1, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    :goto_2
    const/16 v0, 0x6c

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-boolean v0, p0, Lcom/apple/android/music/u1;->L:Z

    .line 84
    .line 85
    iget-boolean v1, p1, Lcom/apple/android/music/u1;->L:Z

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
    const/16 v1, 0xdf

    .line 94
    .line 95
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    :cond_7
    iget-boolean v0, p0, Lcom/apple/android/music/u1;->M:Z

    .line 99
    .line 100
    iget-boolean v1, p1, Lcom/apple/android/music/u1;->M:Z

    .line 101
    .line 102
    if-eq v0, v1, :cond_8

    .line 103
    .line 104
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const/16 v1, 0xe0

    .line 109
    .line 110
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v0, :cond_9

    .line 116
    .line 117
    iget-object v1, p1, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 127
    .line 128
    if-eqz v0, :cond_a

    .line 129
    .line 130
    :goto_3
    const/16 v0, 0xbe

    .line 131
    .line 132
    iget-object v1, p0, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    :cond_a
    iget v0, p1, Lcom/apple/android/music/u1;->T:F

    .line 138
    .line 139
    iget v1, p0, Lcom/apple/android/music/u1;->T:F

    .line 140
    .line 141
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_b

    .line 146
    .line 147
    iget v0, p0, Lcom/apple/android/music/u1;->T:F

    .line 148
    .line 149
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    const/16 v1, 0xba

    .line 154
    .line 155
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    :cond_b
    iget-object v0, p0, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 159
    .line 160
    if-eqz v0, :cond_c

    .line 161
    .line 162
    iget-object v1, p1, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_d

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_c
    iget-object v0, p1, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 172
    .line 173
    if-eqz v0, :cond_d

    .line 174
    .line 175
    :goto_4
    const/16 v0, 0x1a

    .line 176
    .line 177
    iget-object v1, p0, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    :cond_d
    iget v0, p0, Lcom/apple/android/music/u1;->V:I

    .line 183
    .line 184
    iget v1, p1, Lcom/apple/android/music/u1;->V:I

    .line 185
    .line 186
    if-eq v0, v1, :cond_e

    .line 187
    .line 188
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    const/16 v1, 0x83

    .line 193
    .line 194
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 198
    .line 199
    iget-object p1, p1, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 200
    .line 201
    if-eqz v0, :cond_f

    .line 202
    .line 203
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    if-nez p1, :cond_10

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_f
    if-eqz p1, :cond_10

    .line 211
    .line 212
    :goto_5
    const/16 p1, 0x1c

    .line 213
    .line 214
    iget-object p0, p0, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 215
    .line 216
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    :cond_10
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/u1;->k:LX8/T;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, LX8/T;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    instance-of v1, p1, Lcom/apple/android/music/u1;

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
    check-cast p1, Lcom/apple/android/music/u1;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/u1;->k:LX8/T;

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
    iget-object v3, p1, Lcom/apple/android/music/u1;->k:LX8/T;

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
    iget-object v1, p0, Lcom/apple/android/music/u1;->l:LX8/U;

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
    iget-object v3, p1, Lcom/apple/android/music/u1;->l:LX8/U;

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
    iget-object v1, p0, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v1, :cond_9

    .line 62
    .line 63
    iget-object v3, p1, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v1, :cond_a

    .line 76
    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v1, :cond_b

    .line 82
    .line 83
    iget-object v3, p1, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v1, :cond_c

    .line 96
    .line 97
    goto/16 :goto_4

    .line 98
    .line 99
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 100
    .line 101
    if-eqz v1, :cond_d

    .line 102
    .line 103
    iget-object v3, p1, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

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
    goto :goto_4

    .line 112
    :cond_d
    iget-object v1, p1, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 113
    .line 114
    if-eqz v1, :cond_e

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_e
    iget-boolean v1, p0, Lcom/apple/android/music/u1;->L:Z

    .line 118
    .line 119
    iget-boolean v3, p1, Lcom/apple/android/music/u1;->L:Z

    .line 120
    .line 121
    if-eq v1, v3, :cond_f

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_f
    iget-boolean v1, p0, Lcom/apple/android/music/u1;->M:Z

    .line 125
    .line 126
    iget-boolean v3, p1, Lcom/apple/android/music/u1;->M:Z

    .line 127
    .line 128
    if-eq v1, v3, :cond_10

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v1, :cond_11

    .line 134
    .line 135
    iget-object v3, p1, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-nez v1, :cond_12

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_11
    iget-object v1, p1, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v1, :cond_12

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_12
    iget v1, p1, Lcom/apple/android/music/u1;->T:F

    .line 150
    .line 151
    iget v3, p0, Lcom/apple/android/music/u1;->T:F

    .line 152
    .line 153
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_13

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_13
    iget-object v1, p0, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 161
    .line 162
    if-eqz v1, :cond_14

    .line 163
    .line 164
    iget-object v3, p1, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 165
    .line 166
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-nez v1, :cond_15

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_14
    iget-object v1, p1, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 174
    .line 175
    if-eqz v1, :cond_15

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_15
    iget v1, p0, Lcom/apple/android/music/u1;->V:I

    .line 179
    .line 180
    iget v3, p1, Lcom/apple/android/music/u1;->V:I

    .line 181
    .line 182
    if-eq v1, v3, :cond_16

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_16
    iget-object p0, p0, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 186
    .line 187
    if-eqz p0, :cond_17

    .line 188
    .line 189
    iget-object p1, p1, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 190
    .line 191
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    if-nez p0, :cond_18

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_17
    iget-object p0, p1, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 199
    .line 200
    if-eqz p0, :cond_18

    .line 201
    .line 202
    :goto_4
    return v2

    .line 203
    :cond_18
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
    iget-object v1, p0, Lcom/apple/android/music/u1;->k:LX8/T;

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
    iget-object v1, p0, Lcom/apple/android/music/u1;->l:LX8/U;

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
    iget-object v1, p0, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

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
    mul-int/lit8 v0, v0, 0x1f

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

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
    mul-int/lit16 v0, v0, 0x745f

    .line 66
    .line 67
    iget-boolean v1, p0, Lcom/apple/android/music/u1;->L:Z

    .line 68
    .line 69
    add-int/2addr v0, v1

    .line 70
    mul-int/lit8 v0, v0, 0x1f

    .line 71
    .line 72
    iget-boolean v1, p0, Lcom/apple/android/music/u1;->M:Z

    .line 73
    .line 74
    add-int/2addr v0, v1

    .line 75
    mul-int/lit16 v0, v0, 0x3c1

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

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
    iget v1, p0, Lcom/apple/android/music/u1;->T:F

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    cmpl-float v2, v1, v2

    .line 94
    .line 95
    if-eqz v2, :cond_6

    .line 96
    .line 97
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    goto :goto_6

    .line 102
    :cond_6
    move v1, v3

    .line 103
    :goto_6
    add-int/2addr v0, v1

    .line 104
    mul-int/lit8 v0, v0, 0x1f

    .line 105
    .line 106
    iget-object v1, p0, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 107
    .line 108
    if-eqz v1, :cond_7

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    goto :goto_7

    .line 115
    :cond_7
    move v1, v3

    .line 116
    :goto_7
    add-int/2addr v0, v1

    .line 117
    mul-int/lit8 v0, v0, 0x1f

    .line 118
    .line 119
    iget v1, p0, Lcom/apple/android/music/u1;->V:I

    .line 120
    .line 121
    add-int/2addr v0, v1

    .line 122
    mul-int/lit8 v0, v0, 0x1f

    .line 123
    .line 124
    iget-object p0, p0, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 125
    .line 126
    if-eqz p0, :cond_8

    .line 127
    .line 128
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    :cond_8
    add-int/2addr v0, v3

    .line 133
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d076f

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
    const-string v1, "SwipingGridACBindingModel_{title="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", subtitle="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", description="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", caption1=null, caption2=null, isExplicit="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/u1;->L:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", isFavorite="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lcom/apple/android/music/u1;->M:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", contentType=0, imageUrl="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", imageAspectRatio="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget v1, p0, Lcom/apple/android/music/u1;->T:F

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", artworkBGColor="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", entityType="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lcom/apple/android/music/u1;->V:I

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", artworkShapeType="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, "}"

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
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
    iget-object v0, p0, Lcom/apple/android/music/u1;->l:LX8/U;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, LX8/U;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
