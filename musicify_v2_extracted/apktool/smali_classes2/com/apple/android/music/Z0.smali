.class public final Lcom/apple/android/music/Z0;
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

.field public M:Ljava/lang/Integer;

.field public Q:Ljava/lang/String;

.field public T:Ljava/lang/String;

.field public U:Lcom/airbnb/epoxy/q0;

.field public V:Ljava/lang/Boolean;

.field public W:Z

.field public k:Lo7/t0;

.field public l:Landroidx/lifecycle/MutableLiveData;

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/Integer;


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

.method public final bridge synthetic H(ILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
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
    iget-object v0, p0, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    const/16 v1, 0xbf

    .line 4
    .line 5
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_a

    .line 10
    .line 11
    const/16 v0, 0x1a

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_9

    .line 20
    .line 21
    const/16 v0, 0x143

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_8

    .line 30
    .line 31
    const/16 v0, 0x50

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_7

    .line 40
    .line 41
    iget-boolean v0, p0, Lcom/apple/android/music/Z0;->L:Z

    .line 42
    .line 43
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/16 v1, 0xd1

    .line 48
    .line 49
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_6

    .line 54
    .line 55
    const/16 v0, 0x83

    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 58
    .line 59
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    const/16 v0, 0x1b9

    .line 66
    .line 67
    iget-object v1, p0, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    const/16 v0, 0x1a8

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 86
    .line 87
    const/16 v1, 0x4f

    .line 88
    .line 89
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_2

    .line 94
    .line 95
    const/16 v0, 0x9b

    .line 96
    .line 97
    iget-object v1, p0, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_1

    .line 104
    .line 105
    iget-boolean p0, p0, Lcom/apple/android/music/Z0;->W:Z

    .line 106
    .line 107
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    const/16 v0, 0xe0

    .line 112
    .line 113
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-eqz p0, :cond_0

    .line 118
    .line 119
    return-void

    .line 120
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 121
    .line 122
    const-string p1, "The attribute isFavorite was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 123
    .line 124
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0

    .line 128
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 129
    .line 130
    const-string p1, "The attribute hasCollab was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 131
    .line 132
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw p0

    .line 136
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 137
    .line 138
    const-string p1, "The attribute clickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 139
    .line 140
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p0

    .line 144
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 147
    .line 148
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 155
    .line 156
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 161
    .line 162
    const-string p1, "The attribute entityType was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 163
    .line 164
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p0

    .line 168
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 169
    .line 170
    const-string p1, "The attribute isCloudIdUniversal was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 171
    .line 172
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p0

    .line 176
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 177
    .line 178
    const-string p1, "The attribute cloudLibraryId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 179
    .line 180
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p0

    .line 184
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    const-string p1, "The attribute placeholderId was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 187
    .line 188
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p0

    .line 192
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 193
    .line 194
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 195
    .line 196
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw p0

    .line 200
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 201
    .line 202
    const-string p1, "The attribute imageUrls was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 203
    .line 204
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 5

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/Z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/Z0;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/Z0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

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
    iget-object v0, p1, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    const/16 v1, 0xbf

    .line 31
    .line 32
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/16 v0, 0x1a

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object v1, p1, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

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
    iget-object v0, p1, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    :goto_2
    const/16 v0, 0x143

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    iget-object v1, p1, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v0, :cond_8

    .line 99
    .line 100
    :goto_3
    const/16 v0, 0x50

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_8
    iget-boolean v0, p0, Lcom/apple/android/music/Z0;->L:Z

    .line 108
    .line 109
    iget-boolean v1, p1, Lcom/apple/android/music/Z0;->L:Z

    .line 110
    .line 111
    if-eq v0, v1, :cond_9

    .line 112
    .line 113
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const/16 v1, 0xd1

    .line 118
    .line 119
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 123
    .line 124
    if-eqz v0, :cond_a

    .line 125
    .line 126
    iget-object v1, p1, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 136
    .line 137
    if-eqz v0, :cond_b

    .line 138
    .line 139
    :goto_4
    const/16 v0, 0x83

    .line 140
    .line 141
    iget-object v1, p0, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 142
    .line 143
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    :cond_b
    iget-object v0, p0, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 147
    .line 148
    if-eqz v0, :cond_c

    .line 149
    .line 150
    iget-object v1, p1, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 160
    .line 161
    if-eqz v0, :cond_d

    .line 162
    .line 163
    :goto_5
    const/16 v0, 0x1b9

    .line 164
    .line 165
    iget-object v1, p0, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 171
    .line 172
    if-eqz v0, :cond_e

    .line 173
    .line 174
    iget-object v1, p1, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz v0, :cond_f

    .line 186
    .line 187
    :goto_6
    const/16 v0, 0x1a8

    .line 188
    .line 189
    iget-object v1, p0, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    :cond_f
    iget-object v0, p0, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 195
    .line 196
    const/4 v1, 0x0

    .line 197
    const/4 v2, 0x1

    .line 198
    if-nez v0, :cond_10

    .line 199
    .line 200
    move v3, v2

    .line 201
    goto :goto_7

    .line 202
    :cond_10
    move v3, v1

    .line 203
    :goto_7
    iget-object v4, p1, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 204
    .line 205
    if-nez v4, :cond_11

    .line 206
    .line 207
    move v1, v2

    .line 208
    :cond_11
    if-eq v3, v1, :cond_12

    .line 209
    .line 210
    const/16 v1, 0x4f

    .line 211
    .line 212
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 216
    .line 217
    if-eqz v0, :cond_13

    .line 218
    .line 219
    iget-object v1, p1, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 220
    .line 221
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-nez v0, :cond_14

    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_13
    iget-object v0, p1, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 229
    .line 230
    if-eqz v0, :cond_14

    .line 231
    .line 232
    :goto_8
    const/16 v0, 0x9b

    .line 233
    .line 234
    iget-object v1, p0, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 235
    .line 236
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    :cond_14
    iget-boolean p0, p0, Lcom/apple/android/music/Z0;->W:Z

    .line 240
    .line 241
    iget-boolean p1, p1, Lcom/apple/android/music/Z0;->W:Z

    .line 242
    .line 243
    if-eq p0, p1, :cond_15

    .line 244
    .line 245
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    const/16 p1, 0xe0

    .line 250
    .line 251
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    :cond_15
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/Z0;->k:Lo7/t0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lo7/t0;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    instance-of v1, p1, Lcom/apple/android/music/Z0;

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
    check-cast p1, Lcom/apple/android/music/Z0;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/Z0;->k:Lo7/t0;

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
    iget-object v3, p1, Lcom/apple/android/music/Z0;->k:Lo7/t0;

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
    iget-object v1, p0, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    if-eqz v1, :cond_6

    .line 44
    .line 45
    iget-object v3, p1, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_7

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_6
    iget-object v1, p1, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 56
    .line 57
    if-eqz v1, :cond_7

    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v1, :cond_8

    .line 64
    .line 65
    iget-object v3, p1, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_9

    .line 72
    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :cond_8
    iget-object v1, p1, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 76
    .line 77
    if-eqz v1, :cond_9

    .line 78
    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 82
    .line 83
    if-eqz v1, :cond_a

    .line 84
    .line 85
    iget-object v3, p1, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-nez v1, :cond_b

    .line 92
    .line 93
    goto/16 :goto_4

    .line 94
    .line 95
    :cond_a
    iget-object v1, p1, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 96
    .line 97
    if-eqz v1, :cond_b

    .line 98
    .line 99
    goto/16 :goto_4

    .line 100
    .line 101
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 102
    .line 103
    if-eqz v1, :cond_c

    .line 104
    .line 105
    iget-object v3, p1, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-nez v1, :cond_d

    .line 112
    .line 113
    goto/16 :goto_4

    .line 114
    .line 115
    :cond_c
    iget-object v1, p1, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v1, :cond_d

    .line 118
    .line 119
    goto/16 :goto_4

    .line 120
    .line 121
    :cond_d
    iget-boolean v1, p0, Lcom/apple/android/music/Z0;->L:Z

    .line 122
    .line 123
    iget-boolean v3, p1, Lcom/apple/android/music/Z0;->L:Z

    .line 124
    .line 125
    if-eq v1, v3, :cond_e

    .line 126
    .line 127
    goto/16 :goto_4

    .line 128
    .line 129
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 130
    .line 131
    if-eqz v1, :cond_f

    .line 132
    .line 133
    iget-object v3, p1, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    if-nez v1, :cond_10

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_f
    iget-object v1, p1, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 143
    .line 144
    if-eqz v1, :cond_10

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 148
    .line 149
    if-eqz v1, :cond_11

    .line 150
    .line 151
    iget-object v3, p1, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-nez v1, :cond_12

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_11
    iget-object v1, p1, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 161
    .line 162
    if-eqz v1, :cond_12

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 166
    .line 167
    if-eqz v1, :cond_13

    .line 168
    .line 169
    iget-object v3, p1, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-nez v1, :cond_14

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_13
    iget-object v1, p1, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 179
    .line 180
    if-eqz v1, :cond_14

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 184
    .line 185
    if-nez v1, :cond_15

    .line 186
    .line 187
    move v1, v0

    .line 188
    goto :goto_2

    .line 189
    :cond_15
    move v1, v2

    .line 190
    :goto_2
    iget-object v3, p1, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 191
    .line 192
    if-nez v3, :cond_16

    .line 193
    .line 194
    move v3, v0

    .line 195
    goto :goto_3

    .line 196
    :cond_16
    move v3, v2

    .line 197
    :goto_3
    if-eq v1, v3, :cond_17

    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_17
    iget-object v1, p0, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 201
    .line 202
    if-eqz v1, :cond_18

    .line 203
    .line 204
    iget-object v3, p1, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 205
    .line 206
    invoke-virtual {v1, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    if-nez v1, :cond_19

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_18
    iget-object v1, p1, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 214
    .line 215
    if-eqz v1, :cond_19

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_19
    iget-boolean p0, p0, Lcom/apple/android/music/Z0;->W:Z

    .line 219
    .line 220
    iget-boolean p1, p1, Lcom/apple/android/music/Z0;->W:Z

    .line 221
    .line 222
    if-eq p0, p1, :cond_1a

    .line 223
    .line 224
    :goto_4
    return v2

    .line 225
    :cond_1a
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
    iget-object v1, p0, Lcom/apple/android/music/Z0;->k:Lo7/t0;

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
    const v1, 0xe1781

    .line 18
    .line 19
    .line 20
    mul-int/2addr v0, v1

    .line 21
    iget-object v1, p0, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v1, v3

    .line 31
    :goto_1
    add-int/2addr v0, v1

    .line 32
    mul-int/lit8 v0, v0, 0x1f

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move v1, v3

    .line 44
    :goto_2
    add-int/2addr v0, v1

    .line 45
    mul-int/lit8 v0, v0, 0x1f

    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move v1, v3

    .line 57
    :goto_3
    add-int/2addr v0, v1

    .line 58
    mul-int/lit8 v0, v0, 0x1f

    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 61
    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    move v1, v3

    .line 70
    :goto_4
    add-int/2addr v0, v1

    .line 71
    mul-int/lit8 v0, v0, 0x1f

    .line 72
    .line 73
    iget-boolean v1, p0, Lcom/apple/android/music/Z0;->L:Z

    .line 74
    .line 75
    add-int/2addr v0, v1

    .line 76
    mul-int/lit8 v0, v0, 0x1f

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 79
    .line 80
    if-eqz v1, :cond_5

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    goto :goto_5

    .line 87
    :cond_5
    move v1, v3

    .line 88
    :goto_5
    add-int/2addr v0, v1

    .line 89
    mul-int/lit8 v0, v0, 0x1f

    .line 90
    .line 91
    iget-object v1, p0, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    goto :goto_6

    .line 100
    :cond_6
    move v1, v3

    .line 101
    :goto_6
    add-int/2addr v0, v1

    .line 102
    mul-int/lit8 v0, v0, 0x1f

    .line 103
    .line 104
    iget-object v1, p0, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 105
    .line 106
    if-eqz v1, :cond_7

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    goto :goto_7

    .line 113
    :cond_7
    move v1, v3

    .line 114
    :goto_7
    add-int/2addr v0, v1

    .line 115
    mul-int/lit8 v0, v0, 0x1f

    .line 116
    .line 117
    iget-object v1, p0, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 118
    .line 119
    if-eqz v1, :cond_8

    .line 120
    .line 121
    goto :goto_8

    .line 122
    :cond_8
    move v2, v3

    .line 123
    :goto_8
    add-int/2addr v0, v2

    .line 124
    mul-int/lit8 v0, v0, 0x1f

    .line 125
    .line 126
    iget-object v1, p0, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 127
    .line 128
    if-eqz v1, :cond_9

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/Boolean;->hashCode()I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    :cond_9
    add-int/2addr v0, v3

    .line 135
    mul-int/lit8 v0, v0, 0x1f

    .line 136
    .line 137
    iget-boolean p0, p0, Lcom/apple/android/music/Z0;->W:Z

    .line 138
    .line 139
    add-int/2addr v0, p0

    .line 140
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d071f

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
    const-string v1, "SelectPlaylistListItemBindingModel_{imageUrls="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
    iget-object v1, p0, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", cloudLibraryId="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", isCloudIdUniversal="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lcom/apple/android/music/Z0;->L:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", entityType="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", title="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", subtitle="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", clickListener="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", hasCollab="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
    iget-boolean v1, p0, Lcom/apple/android/music/Z0;->W:Z

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, "}"

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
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

.method public final bridge synthetic x(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    return-void
.end method
