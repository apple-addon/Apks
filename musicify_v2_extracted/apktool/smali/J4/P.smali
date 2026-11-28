.class public final synthetic LJ4/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LC3/w$a;
.implements LJ4/z1$a;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/P;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/P;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public e(LJ4/r;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/P;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/P;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Landroid/view/Surface;

    .line 10
    .line 11
    invoke-interface {p1, v0, p2, p0}, LJ4/r;->V(LJ4/q;ILandroid/view/Surface;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public f(LJ4/e1;)V
    .locals 11

    .line 1
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_5

    .line 8
    .line 9
    :cond_0
    iget-object v0, p1, LJ4/e1;->x:Lz3/F$a;

    .line 10
    .line 11
    iget-object v1, p0, LJ4/P;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Lz3/F$a;

    .line 14
    .line 15
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v2, p1, LJ4/e1;->w:LJ4/s4;

    .line 20
    .line 21
    iget-object p0, p0, LJ4/P;->a:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v6, p0

    .line 24
    check-cast v6, LJ4/s4;

    .line 25
    .line 26
    invoke-static {v2, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_1
    iput-object v6, p1, LJ4/e1;->w:LJ4/s4;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    const/4 v9, 0x1

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    iput-object v1, p1, LJ4/e1;->x:Lz3/F$a;

    .line 43
    .line 44
    iget-object v0, p1, LJ4/e1;->z:Lz3/F$a;

    .line 45
    .line 46
    iget-object v3, p1, LJ4/e1;->y:Lz3/F$a;

    .line 47
    .line 48
    invoke-virtual {p1, v1, v3}, LJ4/e1;->e(Lz3/F$a;Lz3/F$a;)Lz3/F$a;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iput-object v1, p1, LJ4/e1;->z:Lz3/F$a;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lz3/F$a;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    xor-int/2addr v0, v9

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move v0, v2

    .line 61
    :goto_0
    if-eqz p0, :cond_4

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move v1, v2

    .line 67
    move v3, v1

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    :goto_1
    iget-object v1, p1, LJ4/e1;->u:LUf/l0;

    .line 70
    .line 71
    iget-object v10, p1, LJ4/e1;->v:LUf/l0;

    .line 72
    .line 73
    iget-object v3, p1, LJ4/e1;->t:LUf/E;

    .line 74
    .line 75
    iget-object v4, p1, LJ4/e1;->s:LUf/E;

    .line 76
    .line 77
    iget-object v5, p1, LJ4/e1;->z:Lz3/F$a;

    .line 78
    .line 79
    iget-object v7, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-static {v3, v4, v6, v5, v7}, LJ4/e1;->L0(Ljava/util/List;Ljava/util/List;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    iput-object v3, p1, LJ4/e1;->u:LUf/l0;

    .line 86
    .line 87
    iget-object v4, p1, LJ4/e1;->s:LUf/E;

    .line 88
    .line 89
    iget-object v5, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 90
    .line 91
    iget-object v7, p1, LJ4/e1;->z:Lz3/F$a;

    .line 92
    .line 93
    invoke-virtual {p1}, LJ4/e1;->x0()I

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    invoke-static/range {v3 .. v8}, LJ4/e1;->K0(LUf/l0;Ljava/util/List;Landroid/os/Bundle;LJ4/s4;Lz3/F$a;I)LUf/l0;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    iput-object v3, p1, LJ4/e1;->v:LUf/l0;

    .line 102
    .line 103
    iget-object v3, p1, LJ4/e1;->u:LUf/l0;

    .line 104
    .line 105
    invoke-virtual {v3, v1}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    xor-int/2addr v1, v9

    .line 110
    iget-object v3, p1, LJ4/e1;->v:LUf/l0;

    .line 111
    .line 112
    invoke-virtual {v3, v10}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    xor-int/2addr v3, v9

    .line 117
    :goto_2
    if-eqz v0, :cond_5

    .line 118
    .line 119
    new-instance v0, LJ4/K;

    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    invoke-direct {v0, p1, v4}, LJ4/K;-><init>(Ljava/lang/Object;I)V

    .line 123
    .line 124
    .line 125
    iget-object v4, p1, LJ4/e1;->i:LC3/w;

    .line 126
    .line 127
    const/16 v5, 0xd

    .line 128
    .line 129
    invoke-virtual {v4, v5, v0}, LC3/w;->f(ILC3/w$a;)V

    .line 130
    .line 131
    .line 132
    :cond_5
    if-nez p0, :cond_7

    .line 133
    .line 134
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    iget-object v4, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 146
    .line 147
    invoke-virtual {v4}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    if-ne v0, v4, :cond_6

    .line 152
    .line 153
    move v0, v9

    .line 154
    goto :goto_3

    .line 155
    :cond_6
    move v0, v2

    .line 156
    :goto_3
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 157
    .line 158
    .line 159
    iget-object p0, p0, LJ4/B;->d:LJ4/B$a;

    .line 160
    .line 161
    invoke-interface {p0}, LJ4/B$a;->y()V

    .line 162
    .line 163
    .line 164
    :cond_7
    if-eqz v3, :cond_9

    .line 165
    .line 166
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    iget-object v3, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 178
    .line 179
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    if-ne v0, v3, :cond_8

    .line 184
    .line 185
    move v0, v9

    .line 186
    goto :goto_4

    .line 187
    :cond_8
    move v0, v2

    .line 188
    :goto_4
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 189
    .line 190
    .line 191
    iget-object p0, p0, LJ4/B;->d:LJ4/B$a;

    .line 192
    .line 193
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    :cond_9
    if-eqz v1, :cond_b

    .line 197
    .line 198
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iget-object v0, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 210
    .line 211
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    if-ne p1, v0, :cond_a

    .line 216
    .line 217
    move v2, v9

    .line 218
    :cond_a
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 219
    .line 220
    .line 221
    iget-object p0, p0, LJ4/B;->d:LJ4/B$a;

    .line 222
    .line 223
    invoke-interface {p0}, LJ4/B$a;->j()V

    .line 224
    .line 225
    .line 226
    :cond_b
    :goto_5
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/P;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/P;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    iget-object v1, v0, LJ4/m4;->d:Lz3/F$d;

    .line 16
    .line 17
    iget-object v0, v0, LJ4/m4;->e:Lz3/F$d;

    .line 18
    .line 19
    invoke-interface {p1, v1, v0, p0}, Lz3/F$c;->onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/v0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, LJ4/P;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/P;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->f(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
