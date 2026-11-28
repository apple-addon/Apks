.class public final Lcom/apple/android/music/F0;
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

.field public M:Ljava/lang/Float;

.field public Q:Ljava/lang/Float;

.field public T:Ljava/lang/Boolean;

.field public U:Ljava/lang/Integer;

.field public V:Ljava/lang/Integer;

.field public W:Lcom/airbnb/epoxy/q0;

.field public k:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/F0;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public l:LJ4/N;

.field public x:Lcom/airbnb/epoxy/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/i0<",
            "Lcom/apple/android/music/F0;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public y:Landroid/text/SpannableString;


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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/F0;->M(Lcom/airbnb/epoxy/l$a;)V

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
    iget-object v0, p0, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/F0;->M(Lcom/airbnb/epoxy/l$a;)V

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
    iget-object v1, p0, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_8

    .line 10
    .line 11
    const/16 v0, 0x1a8

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_7

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/apple/android/music/F0;->L:Z

    .line 22
    .line 23
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/16 v1, 0xcf

    .line 28
    .line 29
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_6

    .line 34
    .line 35
    const/16 v0, 0xb5

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_5

    .line 44
    .line 45
    const/16 v0, 0x1be

    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    const/16 v0, 0xd3

    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    const/16 v0, 0x1a

    .line 66
    .line 67
    iget-object v1, p0, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    const/16 v0, 0x26

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_1

    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 86
    .line 87
    const/16 v0, 0x138

    .line 88
    .line 89
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_0

    .line 94
    .line 95
    return-void

    .line 96
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 97
    .line 98
    const-string p1, "The attribute onHeaderClickListener was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 99
    .line 100
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p0

    .line 104
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    const-string p1, "The attribute backgroundColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 107
    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 113
    .line 114
    const-string p1, "The attribute artworkBGColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 115
    .line 116
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p0

    .line 120
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 121
    .line 122
    const-string p1, "The attribute isDarkArtwork was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 123
    .line 124
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0

    .line 128
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 129
    .line 130
    const-string p1, "The attribute topPadding was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 131
    .line 132
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw p0

    .line 136
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 137
    .line 138
    const-string p1, "The attribute horizontalMarginOverride was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 139
    .line 140
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p0

    .line 144
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    const-string p1, "The attribute isBottomMarginBare was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 147
    .line 148
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    const-string p1, "The attribute subtitle was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 155
    .line 156
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 161
    .line 162
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 163
    .line 164
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/F0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/F0;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/F0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/text/SpannableString;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0x1b9

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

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
    iget-object v0, p1, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :goto_1
    const/16 v0, 0x1a8

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_4
    iget-boolean v0, p0, Lcom/apple/android/music/F0;->L:Z

    .line 60
    .line 61
    iget-boolean v1, p1, Lcom/apple/android/music/F0;->L:Z

    .line 62
    .line 63
    if-eq v0, v1, :cond_5

    .line 64
    .line 65
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const/16 v1, 0xcf

    .line 70
    .line 71
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 75
    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    iget-object v1, p1, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/Float;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_7

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_6
    iget-object v0, p1, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 88
    .line 89
    if-eqz v0, :cond_7

    .line 90
    .line 91
    :goto_2
    const/16 v0, 0xb5

    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 94
    .line 95
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 99
    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    iget-object v1, p1, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/Float;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 112
    .line 113
    if-eqz v0, :cond_9

    .line 114
    .line 115
    :goto_3
    const/16 v0, 0x1be

    .line 116
    .line 117
    iget-object v1, p0, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 118
    .line 119
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 123
    .line 124
    if-eqz v0, :cond_a

    .line 125
    .line 126
    iget-object v1, p1, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 136
    .line 137
    if-eqz v0, :cond_b

    .line 138
    .line 139
    :goto_4
    const/16 v0, 0xd3

    .line 140
    .line 141
    iget-object v1, p0, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 142
    .line 143
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    :cond_b
    iget-object v0, p0, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 147
    .line 148
    if-eqz v0, :cond_c

    .line 149
    .line 150
    iget-object v1, p1, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 160
    .line 161
    if-eqz v0, :cond_d

    .line 162
    .line 163
    :goto_5
    const/16 v0, 0x1a

    .line 164
    .line 165
    iget-object v1, p0, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 166
    .line 167
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 171
    .line 172
    if-eqz v0, :cond_e

    .line 173
    .line 174
    iget-object v1, p1, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p1, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 184
    .line 185
    if-eqz v0, :cond_f

    .line 186
    .line 187
    :goto_6
    const/16 v0, 0x26

    .line 188
    .line 189
    iget-object v1, p0, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 190
    .line 191
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    :cond_f
    iget-object p0, p0, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 195
    .line 196
    const/4 v0, 0x0

    .line 197
    const/4 v1, 0x1

    .line 198
    if-nez p0, :cond_10

    .line 199
    .line 200
    move v2, v1

    .line 201
    goto :goto_7

    .line 202
    :cond_10
    move v2, v0

    .line 203
    :goto_7
    iget-object p1, p1, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 204
    .line 205
    if-nez p1, :cond_11

    .line 206
    .line 207
    move v0, v1

    .line 208
    :cond_11
    if-eq v2, v0, :cond_12

    .line 209
    .line 210
    const/16 p1, 0x138

    .line 211
    .line 212
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    :cond_12
    return-void
.end method

.method public final M(Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/F0;->l:LJ4/N;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p0, p1}, LJ4/N;->d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final N(Z)Lcom/apple/android/music/F0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/F0;->L:Z

    .line 5
    .line 6
    return-object p0
.end method

.method public final O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 5
    .line 6
    return-object p0
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/F0;->k:Lcom/airbnb/epoxy/b0;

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
    instance-of v1, p1, Lcom/apple/android/music/F0;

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
    check-cast p1, Lcom/apple/android/music/F0;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/F0;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v3, p1, Lcom/apple/android/music/F0;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v1, p0, Lcom/apple/android/music/F0;->l:LJ4/N;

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
    iget-object v3, p1, Lcom/apple/android/music/F0;->l:LJ4/N;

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
    iget-object v1, p0, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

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
    iget-object v3, p1, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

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
    iget-object v1, p0, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 78
    .line 79
    if-eqz v1, :cond_c

    .line 80
    .line 81
    iget-object v3, p1, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Landroid/text/SpannableString;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_d

    .line 88
    .line 89
    goto/16 :goto_8

    .line 90
    .line 91
    :cond_c
    iget-object v1, p1, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 92
    .line 93
    if-eqz v1, :cond_d

    .line 94
    .line 95
    goto/16 :goto_8

    .line 96
    .line 97
    :cond_d
    iget-object v1, p0, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 98
    .line 99
    if-eqz v1, :cond_e

    .line 100
    .line 101
    iget-object v3, p1, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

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
    goto/16 :goto_8

    .line 110
    .line 111
    :cond_e
    iget-object v1, p1, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v1, :cond_f

    .line 114
    .line 115
    goto/16 :goto_8

    .line 116
    .line 117
    :cond_f
    iget-boolean v1, p0, Lcom/apple/android/music/F0;->L:Z

    .line 118
    .line 119
    iget-boolean v3, p1, Lcom/apple/android/music/F0;->L:Z

    .line 120
    .line 121
    if-eq v1, v3, :cond_10

    .line 122
    .line 123
    goto/16 :goto_8

    .line 124
    .line 125
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 126
    .line 127
    if-eqz v1, :cond_11

    .line 128
    .line 129
    iget-object v3, p1, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 130
    .line 131
    invoke-virtual {v1, v3}, Ljava/lang/Float;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_12

    .line 136
    .line 137
    goto/16 :goto_8

    .line 138
    .line 139
    :cond_11
    iget-object v1, p1, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 140
    .line 141
    if-eqz v1, :cond_12

    .line 142
    .line 143
    goto/16 :goto_8

    .line 144
    .line 145
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 146
    .line 147
    if-eqz v1, :cond_13

    .line 148
    .line 149
    iget-object v3, p1, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 150
    .line 151
    invoke-virtual {v1, v3}, Ljava/lang/Float;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-nez v1, :cond_14

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_13
    iget-object v1, p1, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 159
    .line 160
    if-eqz v1, :cond_14

    .line 161
    .line 162
    goto :goto_8

    .line 163
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 164
    .line 165
    if-eqz v1, :cond_15

    .line 166
    .line 167
    iget-object v3, p1, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 168
    .line 169
    invoke-virtual {v1, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    if-nez v1, :cond_16

    .line 174
    .line 175
    goto :goto_8

    .line 176
    :cond_15
    iget-object v1, p1, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 177
    .line 178
    if-eqz v1, :cond_16

    .line 179
    .line 180
    goto :goto_8

    .line 181
    :cond_16
    iget-object v1, p0, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 182
    .line 183
    if-eqz v1, :cond_17

    .line 184
    .line 185
    iget-object v3, p1, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 186
    .line 187
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-nez v1, :cond_18

    .line 192
    .line 193
    goto :goto_8

    .line 194
    :cond_17
    iget-object v1, p1, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 195
    .line 196
    if-eqz v1, :cond_18

    .line 197
    .line 198
    goto :goto_8

    .line 199
    :cond_18
    iget-object v1, p0, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 200
    .line 201
    if-eqz v1, :cond_19

    .line 202
    .line 203
    iget-object v3, p1, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 204
    .line 205
    invoke-virtual {v1, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    if-nez v1, :cond_1a

    .line 210
    .line 211
    goto :goto_8

    .line 212
    :cond_19
    iget-object v1, p1, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 213
    .line 214
    if-eqz v1, :cond_1a

    .line 215
    .line 216
    goto :goto_8

    .line 217
    :cond_1a
    iget-object p0, p0, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 218
    .line 219
    if-nez p0, :cond_1b

    .line 220
    .line 221
    move p0, v0

    .line 222
    goto :goto_6

    .line 223
    :cond_1b
    move p0, v2

    .line 224
    :goto_6
    iget-object p1, p1, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 225
    .line 226
    if-nez p1, :cond_1c

    .line 227
    .line 228
    move p1, v0

    .line 229
    goto :goto_7

    .line 230
    :cond_1c
    move p1, v2

    .line 231
    :goto_7
    if-eq p0, p1, :cond_1d

    .line 232
    .line 233
    :goto_8
    return v2

    .line 234
    :cond_1d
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
    iget-object v1, p0, Lcom/apple/android/music/F0;->k:Lcom/airbnb/epoxy/b0;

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
    iget-object v1, p0, Lcom/apple/android/music/F0;->l:LJ4/N;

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
    iget-object v1, p0, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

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
    mul-int/lit16 v0, v0, 0x3c1

    .line 38
    .line 39
    iget-object v1, p0, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/text/SpannableString;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    move v1, v3

    .line 49
    :goto_3
    add-int/2addr v0, v1

    .line 50
    mul-int/lit8 v0, v0, 0x1f

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    goto :goto_4

    .line 61
    :cond_4
    move v1, v3

    .line 62
    :goto_4
    add-int/2addr v0, v1

    .line 63
    mul-int/lit8 v0, v0, 0x1f

    .line 64
    .line 65
    iget-boolean v1, p0, Lcom/apple/android/music/F0;->L:Z

    .line 66
    .line 67
    add-int/2addr v0, v1

    .line 68
    mul-int/lit8 v0, v0, 0x1f

    .line 69
    .line 70
    iget-object v1, p0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 71
    .line 72
    if-eqz v1, :cond_5

    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Float;->hashCode()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    goto :goto_5

    .line 79
    :cond_5
    move v1, v3

    .line 80
    :goto_5
    add-int/2addr v0, v1

    .line 81
    mul-int/lit8 v0, v0, 0x1f

    .line 82
    .line 83
    iget-object v1, p0, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 84
    .line 85
    if-eqz v1, :cond_6

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/Float;->hashCode()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    goto :goto_6

    .line 92
    :cond_6
    move v1, v3

    .line 93
    :goto_6
    add-int/2addr v0, v1

    .line 94
    mul-int/lit8 v0, v0, 0x1f

    .line 95
    .line 96
    iget-object v1, p0, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 97
    .line 98
    if-eqz v1, :cond_7

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Boolean;->hashCode()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    goto :goto_7

    .line 105
    :cond_7
    move v1, v3

    .line 106
    :goto_7
    add-int/2addr v0, v1

    .line 107
    mul-int/lit8 v0, v0, 0x1f

    .line 108
    .line 109
    iget-object v1, p0, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 110
    .line 111
    if-eqz v1, :cond_8

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    goto :goto_8

    .line 118
    :cond_8
    move v1, v3

    .line 119
    :goto_8
    add-int/2addr v0, v1

    .line 120
    mul-int/lit8 v0, v0, 0x1f

    .line 121
    .line 122
    iget-object v1, p0, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 123
    .line 124
    if-eqz v1, :cond_9

    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/Integer;->hashCode()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    goto :goto_9

    .line 131
    :cond_9
    move v1, v3

    .line 132
    :goto_9
    add-int/2addr v0, v1

    .line 133
    mul-int/lit8 v0, v0, 0x1f

    .line 134
    .line 135
    iget-object p0, p0, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 136
    .line 137
    if-eqz p0, :cond_a

    .line 138
    .line 139
    goto :goto_a

    .line 140
    :cond_a
    move v2, v3

    .line 141
    :goto_a
    add-int/2addr v0, v2

    .line 142
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d047e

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
    const-string v1, "NewRowLinkedHeaderBindingModel_{title="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
    iget-object v1, p0, Lcom/apple/android/music/F0;->H:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", isBottomMarginBare="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lcom/apple/android/music/F0;->L:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", horizontalMarginOverride="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", topPadding="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", isDarkArtwork="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", artworkBGColor="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", backgroundColor="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", onHeaderClickListener="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, "}"

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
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
    iget-object v0, p0, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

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
