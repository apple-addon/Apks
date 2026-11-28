.class public final Lcom/apple/android/music/y1;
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

.field public L:Ljava/lang/Integer;

.field public M:Lcom/apple/android/music/i0;

.field public Q:Ljava/lang/String;

.field public T:Ljava/lang/String;

.field public U:Ljava/lang/String;

.field public V:Ljava/lang/Integer;

.field public W:F

.field public X:Z

.field public Y:Z

.field public Z:Ljava/lang/String;

.field public a0:Ljava/lang/String;

.field public k:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/y1;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;

.field public x:Lcom/airbnb/epoxy/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/i0<",
            "Lcom/apple/android/music/y1;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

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
.method public final bridge synthetic A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/y1;->M(Lcom/airbnb/epoxy/l$a;)V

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
    iget-object v0, p0, Lcom/apple/android/music/y1;->x:Lcom/airbnb/epoxy/i0;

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/y1;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K(Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    const/16 v0, 0xbe

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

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
    const/16 v0, 0x1a

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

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
    const/16 v0, 0x143

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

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
    const/16 v0, 0x1c

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 34
    .line 35
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_9

    .line 40
    .line 41
    const/16 v0, 0x1b9

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_8

    .line 50
    .line 51
    const/16 v0, 0x1a8

    .line 52
    .line 53
    iget-object v1, p0, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_7

    .line 60
    .line 61
    const/16 v0, 0x6c

    .line 62
    .line 63
    iget-object v1, p0, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    const/16 v0, 0x83

    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_5

    .line 80
    .line 81
    iget v0, p0, Lcom/apple/android/music/y1;->W:F

    .line 82
    .line 83
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/16 v1, 0xba

    .line 88
    .line 89
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    iget-boolean v0, p0, Lcom/apple/android/music/y1;->X:Z

    .line 96
    .line 97
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const/16 v1, 0xdf

    .line 102
    .line 103
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    iget-boolean v0, p0, Lcom/apple/android/music/y1;->Y:Z

    .line 110
    .line 111
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const/16 v1, 0xe0

    .line 116
    .line 117
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_2

    .line 122
    .line 123
    const/16 v0, 0x127

    .line 124
    .line 125
    iget-object v1, p0, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_1

    .line 132
    .line 133
    const/16 v0, 0x67

    .line 134
    .line 135
    iget-object p0, p0, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    if-eqz p0, :cond_0

    .line 142
    .line 143
    return-void

    .line 144
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    const-string p1, "The attribute day was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 147
    .line 148
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    const-string p1, "The attribute month was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 155
    .line 156
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 161
    .line 162
    const-string p1, "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 163
    .line 164
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p0

    .line 168
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 169
    .line 170
    const-string p1, "The attribute isExplicit was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 171
    .line 172
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p0

    .line 176
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 177
    .line 178
    const-string p1, "The attribute imageAspectRatio was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 179
    .line 180
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p0

    .line 184
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 187
    .line 188
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p0

    .line 192
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 193
    .line 194
    const-string p1, "The attribute description was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 195
    .line 196
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw p0

    .line 200
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 201
    .line 202
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 203
    .line 204
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p0

    .line 208
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 209
    .line 210
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 211
    .line 212
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 217
    .line 218
    const-string p1, "The attribute artworkShapeType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 219
    .line 220
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw p0

    .line 224
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 225
    .line 226
    const-string p1, "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 227
    .line 228
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw p0

    .line 232
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 233
    .line 234
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 235
    .line 236
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    throw p0

    .line 240
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 241
    .line 242
    const-string p1, "The attribute imageUrl was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 243
    .line 244
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/y1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/y1;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/y1;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0xbe

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/16 v0, 0x1a

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object v1, p1, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    :goto_2
    const/16 v0, 0x143

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    iget-object v1, p1, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 97
    .line 98
    if-eqz v0, :cond_8

    .line 99
    .line 100
    :goto_3
    const/16 v0, 0x1c

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 103
    .line 104
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v0, :cond_9

    .line 110
    .line 111
    iget-object v1, p1, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 121
    .line 122
    if-eqz v0, :cond_a

    .line 123
    .line 124
    :goto_4
    const/16 v0, 0x1b9

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz v0, :cond_b

    .line 134
    .line 135
    iget-object v1, p1, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v0, :cond_c

    .line 147
    .line 148
    :goto_5
    const/16 v0, 0x1a8

    .line 149
    .line 150
    iget-object v1, p0, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v0, :cond_d

    .line 158
    .line 159
    iget-object v1, p1, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 169
    .line 170
    if-eqz v0, :cond_e

    .line 171
    .line 172
    :goto_6
    const/16 v0, 0x6c

    .line 173
    .line 174
    iget-object v1, p0, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 180
    .line 181
    if-eqz v0, :cond_f

    .line 182
    .line 183
    iget-object v1, p1, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 193
    .line 194
    if-eqz v0, :cond_10

    .line 195
    .line 196
    :goto_7
    const/16 v0, 0x83

    .line 197
    .line 198
    iget-object v1, p0, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 199
    .line 200
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    :cond_10
    iget v0, p1, Lcom/apple/android/music/y1;->W:F

    .line 204
    .line 205
    iget v1, p0, Lcom/apple/android/music/y1;->W:F

    .line 206
    .line 207
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_11

    .line 212
    .line 213
    iget v0, p0, Lcom/apple/android/music/y1;->W:F

    .line 214
    .line 215
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    const/16 v1, 0xba

    .line 220
    .line 221
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    :cond_11
    iget-boolean v0, p0, Lcom/apple/android/music/y1;->X:Z

    .line 225
    .line 226
    iget-boolean v1, p1, Lcom/apple/android/music/y1;->X:Z

    .line 227
    .line 228
    if-eq v0, v1, :cond_12

    .line 229
    .line 230
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    const/16 v1, 0xdf

    .line 235
    .line 236
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    :cond_12
    iget-boolean v0, p0, Lcom/apple/android/music/y1;->Y:Z

    .line 240
    .line 241
    iget-boolean v1, p1, Lcom/apple/android/music/y1;->Y:Z

    .line 242
    .line 243
    if-eq v0, v1, :cond_13

    .line 244
    .line 245
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    const/16 v1, 0xe0

    .line 250
    .line 251
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    :cond_13
    iget-object v0, p0, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 255
    .line 256
    if-eqz v0, :cond_14

    .line 257
    .line 258
    iget-object v1, p1, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 259
    .line 260
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-nez v0, :cond_15

    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_14
    iget-object v0, p1, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 268
    .line 269
    if-eqz v0, :cond_15

    .line 270
    .line 271
    :goto_8
    const/16 v0, 0x127

    .line 272
    .line 273
    iget-object v1, p0, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    :cond_15
    iget-object v0, p0, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 279
    .line 280
    iget-object p1, p1, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 281
    .line 282
    if-eqz v0, :cond_16

    .line 283
    .line 284
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result p1

    .line 288
    if-nez p1, :cond_17

    .line 289
    .line 290
    goto :goto_9

    .line 291
    :cond_16
    if-eqz p1, :cond_17

    .line 292
    .line 293
    :goto_9
    const/16 p1, 0x67

    .line 294
    .line 295
    iget-object p0, p0, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 296
    .line 297
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    :cond_17
    return-void
.end method

.method public final M(Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/y1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;->d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V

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
    iget-object v0, p0, Lcom/apple/android/music/y1;->k:Lcom/airbnb/epoxy/b0;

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
    goto/16 :goto_7

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/y1;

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
    check-cast p1, Lcom/apple/android/music/y1;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/y1;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v3, p1, Lcom/apple/android/music/y1;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;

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
    iget-object v3, p1, Lcom/apple/android/music/y1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->x:Lcom/airbnb/epoxy/i0;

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
    iget-object v3, p1, Lcom/apple/android/music/y1;->x:Lcom/airbnb/epoxy/i0;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v1, :cond_c

    .line 80
    .line 81
    iget-object v3, p1, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz v1, :cond_d

    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_d
    iget-object v1, p0, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 98
    .line 99
    if-eqz v1, :cond_e

    .line 100
    .line 101
    iget-object v3, p1, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v1, :cond_f

    .line 114
    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_f
    iget-object v1, p0, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 118
    .line 119
    if-eqz v1, :cond_10

    .line 120
    .line 121
    iget-object v3, p1, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 122
    .line 123
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v1, p1, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 132
    .line 133
    if-eqz v1, :cond_11

    .line 134
    .line 135
    goto/16 :goto_6

    .line 136
    .line 137
    :cond_11
    iget-object v1, p0, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 138
    .line 139
    if-eqz v1, :cond_12

    .line 140
    .line 141
    iget-object v3, p1, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 142
    .line 143
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v1, p1, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 152
    .line 153
    if-eqz v1, :cond_13

    .line 154
    .line 155
    goto/16 :goto_6

    .line 156
    .line 157
    :cond_13
    iget-object v1, p0, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 158
    .line 159
    if-eqz v1, :cond_14

    .line 160
    .line 161
    iget-object v3, p1, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 172
    .line 173
    if-eqz v1, :cond_15

    .line 174
    .line 175
    goto/16 :goto_6

    .line 176
    .line 177
    :cond_15
    iget-object v1, p0, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 178
    .line 179
    if-eqz v1, :cond_16

    .line 180
    .line 181
    iget-object v3, p1, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 192
    .line 193
    if-eqz v1, :cond_17

    .line 194
    .line 195
    goto/16 :goto_6

    .line 196
    .line 197
    :cond_17
    iget-object v1, p0, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 198
    .line 199
    if-eqz v1, :cond_18

    .line 200
    .line 201
    iget-object v3, p1, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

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
    goto :goto_6

    .line 210
    :cond_18
    iget-object v1, p1, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 211
    .line 212
    if-eqz v1, :cond_19

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_19
    iget-object v1, p0, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 216
    .line 217
    if-eqz v1, :cond_1a

    .line 218
    .line 219
    iget-object v3, p1, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 220
    .line 221
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-nez v1, :cond_1b

    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_1a
    iget-object v1, p1, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 229
    .line 230
    if-eqz v1, :cond_1b

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_1b
    iget v1, p1, Lcom/apple/android/music/y1;->W:F

    .line 234
    .line 235
    iget v3, p0, Lcom/apple/android/music/y1;->W:F

    .line 236
    .line 237
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_1c

    .line 242
    .line 243
    goto :goto_6

    .line 244
    :cond_1c
    iget-boolean v1, p0, Lcom/apple/android/music/y1;->X:Z

    .line 245
    .line 246
    iget-boolean v3, p1, Lcom/apple/android/music/y1;->X:Z

    .line 247
    .line 248
    if-eq v1, v3, :cond_1d

    .line 249
    .line 250
    goto :goto_6

    .line 251
    :cond_1d
    iget-boolean v1, p0, Lcom/apple/android/music/y1;->Y:Z

    .line 252
    .line 253
    iget-boolean v3, p1, Lcom/apple/android/music/y1;->Y:Z

    .line 254
    .line 255
    if-eq v1, v3, :cond_1e

    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_1e
    iget-object v1, p0, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 259
    .line 260
    if-eqz v1, :cond_1f

    .line 261
    .line 262
    iget-object v3, p1, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    if-nez v1, :cond_20

    .line 269
    .line 270
    goto :goto_6

    .line 271
    :cond_1f
    iget-object v1, p1, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 272
    .line 273
    if-eqz v1, :cond_20

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_20
    iget-object p0, p0, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 277
    .line 278
    if-eqz p0, :cond_21

    .line 279
    .line 280
    iget-object p1, p1, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 281
    .line 282
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result p0

    .line 286
    if-nez p0, :cond_22

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_21
    iget-object p0, p1, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 290
    .line 291
    if-eqz p0, :cond_22

    .line 292
    .line 293
    :goto_6
    return v2

    .line 294
    :cond_22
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
    iget-object v1, p0, Lcom/apple/android/music/y1;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->x:Lcom/airbnb/epoxy/i0;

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
    mul-int/lit16 v0, v0, 0x3c1

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 65
    .line 66
    if-eqz v1, :cond_5

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 78
    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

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
    mul-int/lit8 v0, v0, 0x1f

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 130
    .line 131
    if-eqz v1, :cond_a

    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    goto :goto_a

    .line 138
    :cond_a
    move v1, v3

    .line 139
    :goto_a
    add-int/2addr v0, v1

    .line 140
    mul-int/lit8 v0, v0, 0x1f

    .line 141
    .line 142
    iget v1, p0, Lcom/apple/android/music/y1;->W:F

    .line 143
    .line 144
    const/4 v2, 0x0

    .line 145
    cmpl-float v2, v1, v2

    .line 146
    .line 147
    if-eqz v2, :cond_b

    .line 148
    .line 149
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    goto :goto_b

    .line 154
    :cond_b
    move v1, v3

    .line 155
    :goto_b
    add-int/2addr v0, v1

    .line 156
    mul-int/lit8 v0, v0, 0x1f

    .line 157
    .line 158
    iget-boolean v1, p0, Lcom/apple/android/music/y1;->X:Z

    .line 159
    .line 160
    add-int/2addr v0, v1

    .line 161
    mul-int/lit8 v0, v0, 0x1f

    .line 162
    .line 163
    iget-boolean v1, p0, Lcom/apple/android/music/y1;->Y:Z

    .line 164
    .line 165
    add-int/2addr v0, v1

    .line 166
    mul-int/lit8 v0, v0, 0x1f

    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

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
    iget-object p0, p0, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 182
    .line 183
    if-eqz p0, :cond_d

    .line 184
    .line 185
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    :cond_d
    add-int/2addr v0, v3

    .line 190
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d0773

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
    const-string v1, "SwipingGridBStandardBindingModel_{imageUrl="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", placeholderId="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", artworkShapeType="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", entityType="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", imageAspectRatio="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lcom/apple/android/music/y1;->W:F

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", isExplicit="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-boolean v1, p0, Lcom/apple/android/music/y1;->X:Z

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", isFavorite="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-boolean v1, p0, Lcom/apple/android/music/y1;->Y:Z

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", month="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", day="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, "}"

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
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
    iget-object v0, p0, Lcom/apple/android/music/y1;->x:Lcom/airbnb/epoxy/i0;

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
