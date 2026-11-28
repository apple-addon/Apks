.class public final Landroidx/fragment/app/х;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final B:Lׅ/p01;

.field public final А:Landroidx/fragment/app/B;

.field public final В:Lׅ/g7;

.field public х:I


# direct methods
.method public constructor <init>(Lׅ/g7;Lׅ/p01;Landroidx/fragment/app/B;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/х;->A:Z

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Landroidx/fragment/app/х;->х:I

    .line 4
    iput-object p1, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 5
    iput-object p2, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 6
    iput-object p3, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    return-void
.end method

.method public constructor <init>(Lׅ/g7;Lׅ/p01;Landroidx/fragment/app/B;Landroid/os/Bundle;)V
    .locals 2

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 41
    iput-boolean v0, p0, Landroidx/fragment/app/х;->A:Z

    const/4 v1, -0x1

    .line 42
    iput v1, p0, Landroidx/fragment/app/х;->х:I

    .line 43
    iput-object p1, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 44
    iput-object p2, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 45
    iput-object p3, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    const/4 p1, 0x0

    .line 46
    iput-object p1, p3, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;

    .line 47
    iput-object p1, p3, Landroidx/fragment/app/B;->о:Landroid/os/Bundle;

    .line 48
    iput v0, p3, Landroidx/fragment/app/B;->M0:I

    .line 49
    iput-boolean v0, p3, Landroidx/fragment/app/B;->I0:Z

    .line 50
    iput-boolean v0, p3, Landroidx/fragment/app/B;->E0:Z

    .line 51
    iget-object p2, p3, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    if-eqz p2, :cond_0

    iget-object p2, p2, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p2, p1

    :goto_0
    iput-object p2, p3, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 52
    iput-object p1, p3, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 53
    iput-object p4, p3, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 54
    const-string p1, "arguments"

    invoke-virtual {p4, p1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    iput-object p1, p3, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Lׅ/g7;Lׅ/p01;Ljava/lang/ClassLoader;Lׅ/m60;Landroid/os/Bundle;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Landroidx/fragment/app/х;->A:Z

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Landroidx/fragment/app/х;->х:I

    .line 10
    iput-object p1, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 11
    iput-object p2, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 12
    const-string p1, "state"

    invoke-virtual {p5, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/FragmentState;

    .line 13
    iget-object p2, p1, Landroidx/fragment/app/FragmentState;->B:Ljava/lang/String;

    .line 14
    iget-object p4, p4, Lׅ/m60;->В:Landroidx/fragment/app/A;

    .line 15
    iget-object p4, p4, Landroidx/fragment/app/A;->C:Lׅ/e60;

    .line 16
    iget-object p4, p4, Lׅ/e60;->d:Lׅ/f60;

    const/4 v0, 0x0

    .line 17
    invoke-static {p4, p2, v0}, Landroidx/fragment/app/B;->instantiate(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/fragment/app/B;

    move-result-object p2

    .line 18
    iget-object p4, p1, Landroidx/fragment/app/FragmentState;->A:Ljava/lang/String;

    iput-object p4, p2, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 19
    iget-boolean p4, p1, Landroidx/fragment/app/FragmentState;->X:Z

    iput-boolean p4, p2, Landroidx/fragment/app/B;->H0:Z

    .line 20
    iget-boolean p4, p1, Landroidx/fragment/app/FragmentState;->x:Z

    iput-boolean p4, p2, Landroidx/fragment/app/B;->J0:Z

    const/4 p4, 0x1

    .line 21
    iput-boolean p4, p2, Landroidx/fragment/app/B;->K0:Z

    .line 22
    iget p4, p1, Landroidx/fragment/app/FragmentState;->y:I

    iput p4, p2, Landroidx/fragment/app/B;->R0:I

    .line 23
    iget p4, p1, Landroidx/fragment/app/FragmentState;->K:I

    iput p4, p2, Landroidx/fragment/app/B;->S0:I

    .line 24
    iget-object p4, p1, Landroidx/fragment/app/FragmentState;->H:Ljava/lang/String;

    iput-object p4, p2, Landroidx/fragment/app/B;->T0:Ljava/lang/String;

    .line 25
    iget-boolean p4, p1, Landroidx/fragment/app/FragmentState;->Р:Z

    iput-boolean p4, p2, Landroidx/fragment/app/B;->W0:Z

    .line 26
    iget-boolean p4, p1, Landroidx/fragment/app/FragmentState;->P:Z

    iput-boolean p4, p2, Landroidx/fragment/app/B;->F0:Z

    .line 27
    iget-boolean p4, p1, Landroidx/fragment/app/FragmentState;->р:Z

    iput-boolean p4, p2, Landroidx/fragment/app/B;->V0:Z

    .line 28
    iget-boolean p4, p1, Landroidx/fragment/app/FragmentState;->p:Z

    iput-boolean p4, p2, Landroidx/fragment/app/B;->U0:Z

    .line 29
    invoke-static {}, Lׅ/sj0;->values()[Lׅ/sj0;

    move-result-object p4

    iget v0, p1, Landroidx/fragment/app/FragmentState;->О:I

    aget-object p4, p4, v0

    iput-object p4, p2, Landroidx/fragment/app/B;->l1:Lׅ/sj0;

    .line 30
    iget-object p4, p1, Landroidx/fragment/app/FragmentState;->O:Ljava/lang/String;

    iput-object p4, p2, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 31
    iget p4, p1, Landroidx/fragment/app/FragmentState;->о:I

    iput p4, p2, Landroidx/fragment/app/B;->C0:I

    .line 32
    iget-boolean p1, p1, Landroidx/fragment/app/FragmentState;->o:Z

    iput-boolean p1, p2, Landroidx/fragment/app/B;->e1:Z

    .line 33
    iput-object p2, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 34
    iput-object p5, p2, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 35
    const-string p1, "arguments"

    invoke-virtual {p5, p1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 36
    invoke-virtual {p1, p3}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 37
    :cond_0
    invoke-virtual {p2, p1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    const/4 p1, 0x2

    .line 38
    invoke-static {p1}, Landroidx/fragment/app/A;->l(I)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 39
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "Instantiated fragment "

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "FragmentManager"

    invoke-static {p2, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-void
.end method


# virtual methods
.method public final A()I
    .locals 12

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget v0, v0, Landroidx/fragment/app/B;->Р:I

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    iget v1, p0, Landroidx/fragment/app/х;->х:I

    .line 11
    .line 12
    iget-object v2, v0, Landroidx/fragment/app/B;->l1:Lׅ/sj0;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x5

    .line 20
    const/4 v5, -0x1

    .line 21
    const/4 v6, 0x3

    .line 22
    const/4 v7, 0x4

    .line 23
    const/4 v8, 0x2

    .line 24
    const/4 v9, 0x1

    .line 25
    if-eq v2, v9, :cond_3

    .line 26
    .line 27
    if-eq v2, v8, :cond_2

    .line 28
    .line 29
    if-eq v2, v6, :cond_1

    .line 30
    .line 31
    if-eq v2, v7, :cond_4

    .line 32
    .line 33
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {v1, v9}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    :cond_4
    :goto_0
    iget-boolean v2, v0, Landroidx/fragment/app/B;->H0:Z

    .line 53
    .line 54
    if-eqz v2, :cond_7

    .line 55
    .line 56
    iget-boolean v2, v0, Landroidx/fragment/app/B;->I0:Z

    .line 57
    .line 58
    if-eqz v2, :cond_5

    .line 59
    .line 60
    iget v1, p0, Landroidx/fragment/app/х;->х:I

    .line 61
    .line 62
    invoke-static {v1, v8}, Ljava/lang/Math;->max(II)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iget-object v2, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 67
    .line 68
    if-eqz v2, :cond_7

    .line 69
    .line 70
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-nez v2, :cond_7

    .line 75
    .line 76
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    goto :goto_1

    .line 81
    :cond_5
    iget v2, p0, Landroidx/fragment/app/х;->х:I

    .line 82
    .line 83
    if-ge v2, v7, :cond_6

    .line 84
    .line 85
    iget v2, v0, Landroidx/fragment/app/B;->Р:I

    .line 86
    .line 87
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    goto :goto_1

    .line 92
    :cond_6
    invoke-static {v1, v9}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    :cond_7
    :goto_1
    iget-boolean v2, v0, Landroidx/fragment/app/B;->J0:Z

    .line 97
    .line 98
    if-eqz v2, :cond_8

    .line 99
    .line 100
    iget-object v2, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 101
    .line 102
    if-nez v2, :cond_8

    .line 103
    .line 104
    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    :cond_8
    iget-boolean v2, v0, Landroidx/fragment/app/B;->E0:Z

    .line 109
    .line 110
    if-nez v2, :cond_9

    .line 111
    .line 112
    invoke-static {v1, v9}, Ljava/lang/Math;->min(II)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    :cond_9
    iget-object v2, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 117
    .line 118
    if-eqz v2, :cond_d

    .line 119
    .line 120
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getParentFragmentManager()Landroidx/fragment/app/A;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    invoke-static {v2, v10}, Lׅ/ts;->у(Landroid/view/ViewGroup;Landroidx/fragment/app/A;)Lׅ/ts;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v2, v0}, Lׅ/ts;->X(Landroidx/fragment/app/B;)Lׅ/gw1;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    if-eqz v10, :cond_a

    .line 133
    .line 134
    iget v10, v10, Lׅ/gw1;->B:I

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_a
    const/4 v10, 0x0

    .line 138
    :goto_2
    invoke-virtual {v2, v0}, Lׅ/ts;->x(Landroidx/fragment/app/B;)Lׅ/gw1;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    if-eqz v2, :cond_b

    .line 143
    .line 144
    iget v3, v2, Lׅ/gw1;->B:I

    .line 145
    .line 146
    :cond_b
    if-nez v10, :cond_c

    .line 147
    .line 148
    const/4 v2, -0x1

    .line 149
    goto :goto_3

    .line 150
    :cond_c
    sget-object v2, Lׅ/iw1;->В:[I

    .line 151
    .line 152
    invoke-static {v10}, Lׅ/hw1;->d(I)I

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    aget v2, v2, v11

    .line 157
    .line 158
    :goto_3
    if-eq v2, v5, :cond_d

    .line 159
    .line 160
    if-eq v2, v9, :cond_d

    .line 161
    .line 162
    move v3, v10

    .line 163
    :cond_d
    if-ne v3, v8, :cond_e

    .line 164
    .line 165
    const/4 v2, 0x6

    .line 166
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    goto :goto_4

    .line 171
    :cond_e
    if-ne v3, v6, :cond_f

    .line 172
    .line 173
    invoke-static {v1, v6}, Ljava/lang/Math;->max(II)I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    goto :goto_4

    .line 178
    :cond_f
    iget-boolean v2, v0, Landroidx/fragment/app/B;->F0:Z

    .line 179
    .line 180
    if-eqz v2, :cond_11

    .line 181
    .line 182
    invoke-virtual {v0}, Landroidx/fragment/app/B;->x()Z

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    if-eqz v2, :cond_10

    .line 187
    .line 188
    invoke-static {v1, v9}, Ljava/lang/Math;->min(II)I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    goto :goto_4

    .line 193
    :cond_10
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    :cond_11
    :goto_4
    iget-boolean v2, v0, Landroidx/fragment/app/B;->d1:Z

    .line 198
    .line 199
    if-eqz v2, :cond_12

    .line 200
    .line 201
    iget v2, v0, Landroidx/fragment/app/B;->Р:I

    .line 202
    .line 203
    if-ge v2, v4, :cond_12

    .line 204
    .line 205
    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    :cond_12
    iget-boolean v2, v0, Landroidx/fragment/app/B;->G0:Z

    .line 210
    .line 211
    if-eqz v2, :cond_13

    .line 212
    .line 213
    invoke-static {v1, v6}, Ljava/lang/Math;->max(II)I

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    :cond_13
    invoke-static {v8}, Landroidx/fragment/app/A;->l(I)Z

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-eqz v2, :cond_14

    .line 222
    .line 223
    new-instance v2, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    const-string v3, "computeExpectedState() of "

    .line 226
    .line 227
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string v3, " for "

    .line 234
    .line 235
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    const-string v2, "FragmentManager"

    .line 246
    .line 247
    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 248
    .line 249
    .line 250
    :cond_14
    return v1
.end method

.method public final B()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 4
    .line 5
    :goto_0
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    const v3, 0x7f0d0492

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    instance-of v4, v3, Landroidx/fragment/app/B;

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    check-cast v3, Landroidx/fragment/app/B;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-object v3, v2

    .line 23
    :goto_1
    if-eqz v3, :cond_1

    .line 24
    .line 25
    move-object v2, v3

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    instance-of v3, v1, Landroid/view/View;

    .line 32
    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    check-cast v1, Landroid/view/View;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move-object v1, v2

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    :goto_2
    iget-object v1, v0, Landroidx/fragment/app/B;->Q0:Landroidx/fragment/app/B;

    .line 41
    .line 42
    if-eqz v2, :cond_4

    .line 43
    .line 44
    invoke-virtual {v2, v1}, Landroidx/fragment/app/B;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_4

    .line 49
    .line 50
    iget v1, v0, Landroidx/fragment/app/B;->S0:I

    .line 51
    .line 52
    sget-object v3, Lׅ/a70;->В:Lׅ/z60;

    .line 53
    .line 54
    new-instance v3, Lׅ/x60;

    .line 55
    .line 56
    new-instance v4, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v5, "Attempting to nest fragment "

    .line 59
    .line 60
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v5, " within the view of parent fragment "

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v2, " via container with ID "

    .line 75
    .line 76
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v2, " without using parent\'s childFragmentManager"

    .line 80
    .line 81
    invoke-static {v1, v2, v4}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-direct {v3, v0, v1}, Lׅ/p82;-><init>(Landroidx/fragment/app/B;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v3}, Lׅ/a70;->B(Lׅ/p82;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v0}, Lׅ/a70;->В(Landroidx/fragment/app/B;)Lׅ/z60;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    :cond_4
    iget-object v1, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 99
    .line 100
    iget-object v1, v1, Lׅ/p01;->A:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v1, Ljava/util/ArrayList;

    .line 103
    .line 104
    iget-object v2, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 105
    .line 106
    const/4 v3, -0x1

    .line 107
    if-nez v2, :cond_5

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_5
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    add-int/lit8 v5, v4, -0x1

    .line 115
    .line 116
    :goto_3
    if-ltz v5, :cond_7

    .line 117
    .line 118
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    check-cast v6, Landroidx/fragment/app/B;

    .line 123
    .line 124
    iget-object v7, v6, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 125
    .line 126
    if-ne v7, v2, :cond_6

    .line 127
    .line 128
    iget-object v6, v6, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 129
    .line 130
    if-eqz v6, :cond_6

    .line 131
    .line 132
    invoke-virtual {v2, v6}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    add-int/lit8 v3, v1, 0x1

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_6
    add-int/lit8 v5, v5, -0x1

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_7
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-ge v4, v5, :cond_9

    .line 149
    .line 150
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    check-cast v5, Landroidx/fragment/app/B;

    .line 155
    .line 156
    iget-object v6, v5, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 157
    .line 158
    if-ne v6, v2, :cond_8

    .line 159
    .line 160
    iget-object v5, v5, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 161
    .line 162
    if-eqz v5, :cond_8

    .line 163
    .line 164
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    goto :goto_5

    .line 169
    :cond_8
    goto :goto_4

    .line 170
    :cond_9
    :goto_5
    iget-object v1, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 171
    .line 172
    iget-object v0, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 173
    .line 174
    invoke-virtual {v1, v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 175
    .line 176
    .line 177
    return-void
.end method

.method public final H()V
    .locals 7

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const-string v1, "FragmentManager"

    .line 7
    .line 8
    iget-object v2, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v3, "moveto RESUMED: "

    .line 15
    .line 16
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, v2, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    move-object v0, v3

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, v0, Lׅ/b60;->p:Landroid/view/View;

    .line 37
    .line 38
    :goto_0
    if-eqz v0, :cond_5

    .line 39
    .line 40
    iget-object v4, v2, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 41
    .line 42
    if-ne v0, v4, :cond_2

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    :goto_1
    if-eqz v4, :cond_5

    .line 50
    .line 51
    iget-object v5, v2, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 52
    .line 53
    if-ne v4, v5, :cond_4

    .line 54
    .line 55
    :goto_2
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    const/4 v5, 0x2

    .line 60
    invoke-static {v5}, Landroidx/fragment/app/A;->l(I)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_5

    .line 65
    .line 66
    new-instance v5, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    const-string v6, "requestFocus: Restoring focused view "

    .line 69
    .line 70
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v0, " "

    .line 77
    .line 78
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    if-eqz v4, :cond_3

    .line 82
    .line 83
    const-string v0, "succeeded"

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    const-string v0, "failed"

    .line 87
    .line 88
    :goto_3
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v0, " on Fragment "

    .line 92
    .line 93
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v0, " resulting in focused view "

    .line 100
    .line 101
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-object v0, v2, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_4
    invoke-interface {v4}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    goto :goto_1

    .line 126
    :cond_5
    :goto_4
    invoke-virtual {v2}, Landroidx/fragment/app/B;->А()Lׅ/b60;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iput-object v3, v0, Lׅ/b60;->p:Landroid/view/View;

    .line 131
    .line 132
    iget-object v0, v2, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 133
    .line 134
    invoke-virtual {v0}, Landroidx/fragment/app/A;->s()V

    .line 135
    .line 136
    .line 137
    iget-object v0, v2, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 138
    .line 139
    const/4 v1, 0x1

    .line 140
    invoke-virtual {v0, v1}, Landroidx/fragment/app/A;->с(Z)Z

    .line 141
    .line 142
    .line 143
    const/4 v0, 0x7

    .line 144
    iput v0, v2, Landroidx/fragment/app/B;->Р:I

    .line 145
    .line 146
    const/4 v1, 0x0

    .line 147
    iput-boolean v1, v2, Landroidx/fragment/app/B;->a1:Z

    .line 148
    .line 149
    invoke-virtual {v2}, Landroidx/fragment/app/B;->onResume()V

    .line 150
    .line 151
    .line 152
    iget-boolean v4, v2, Landroidx/fragment/app/B;->a1:Z

    .line 153
    .line 154
    if-eqz v4, :cond_7

    .line 155
    .line 156
    iget-object v4, v2, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 157
    .line 158
    sget-object v5, Lׅ/rj0;->ON_RESUME:Lׅ/rj0;

    .line 159
    .line 160
    invoke-virtual {v4, v5}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 161
    .line 162
    .line 163
    iget-object v4, v2, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 164
    .line 165
    if-eqz v4, :cond_6

    .line 166
    .line 167
    iget-object v4, v2, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 168
    .line 169
    iget-object v4, v4, Lׅ/p70;->x:Lׅ/bk0;

    .line 170
    .line 171
    invoke-virtual {v4, v5}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 172
    .line 173
    .line 174
    :cond_6
    iget-object v4, v2, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 175
    .line 176
    iput-boolean v1, v4, Landroidx/fragment/app/A;->i:Z

    .line 177
    .line 178
    iput-boolean v1, v4, Landroidx/fragment/app/A;->j:Z

    .line 179
    .line 180
    iget-object v5, v4, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 181
    .line 182
    iput-boolean v1, v5, Lׅ/u60;->X:Z

    .line 183
    .line 184
    invoke-virtual {v4, v0}, Landroidx/fragment/app/A;->о(I)V

    .line 185
    .line 186
    .line 187
    iget-object v0, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 188
    .line 189
    invoke-virtual {v0, v2, v1}, Lׅ/g7;->Р(Landroidx/fragment/app/B;Z)V

    .line 190
    .line 191
    .line 192
    iget-object v0, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 193
    .line 194
    iget-object v1, v2, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v0, v1, v3}, Lׅ/p01;->с(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 197
    .line 198
    .line 199
    iput-object v3, v2, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 200
    .line 201
    iput-object v3, v2, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;

    .line 202
    .line 203
    iput-object v3, v2, Landroidx/fragment/app/B;->о:Landroid/os/Bundle;

    .line 204
    .line 205
    return-void

    .line 206
    :cond_7
    new-instance v0, Lׅ/jy1;

    .line 207
    .line 208
    const-string v1, "Fragment "

    .line 209
    .line 210
    const-string v3, " did not call through to super.onResume()"

    .line 211
    .line 212
    invoke-static {v1, v2, v3}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v0
.end method

.method public final K()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "movefrom RESUMED: "

    .line 13
    .line 14
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "FragmentManager"

    .line 25
    .line 26
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    invoke-virtual {v0, v2}, Landroidx/fragment/app/A;->о(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, v1, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v0, v1, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 40
    .line 41
    sget-object v2, Lׅ/rj0;->ON_PAUSE:Lׅ/rj0;

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Lׅ/p70;->В(Lׅ/rj0;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v0, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 47
    .line 48
    sget-object v2, Lׅ/rj0;->ON_PAUSE:Lׅ/rj0;

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 51
    .line 52
    .line 53
    const/4 v0, 0x6

    .line 54
    iput v0, v1, Landroidx/fragment/app/B;->Р:I

    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    iput-boolean v0, v1, Landroidx/fragment/app/B;->a1:Z

    .line 58
    .line 59
    iget-object v0, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-virtual {v0, v1, v2}, Lׅ/g7;->K(Landroidx/fragment/app/B;Z)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final P()V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "moveto STARTED: "

    .line 13
    .line 14
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "FragmentManager"

    .line 25
    .line 26
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/fragment/app/A;->s()V

    .line 32
    .line 33
    .line 34
    iget-object v0, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-virtual {v0, v2}, Landroidx/fragment/app/A;->с(Z)Z

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x5

    .line 41
    iput v0, v1, Landroidx/fragment/app/B;->Р:I

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    iput-boolean v2, v1, Landroidx/fragment/app/B;->a1:Z

    .line 45
    .line 46
    invoke-virtual {v1}, Landroidx/fragment/app/B;->onStart()V

    .line 47
    .line 48
    .line 49
    iget-boolean v3, v1, Landroidx/fragment/app/B;->a1:Z

    .line 50
    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    iget-object v3, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 54
    .line 55
    sget-object v4, Lׅ/rj0;->ON_START:Lׅ/rj0;

    .line 56
    .line 57
    invoke-virtual {v3, v4}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 58
    .line 59
    .line 60
    iget-object v3, v1, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 61
    .line 62
    if-eqz v3, :cond_1

    .line 63
    .line 64
    iget-object v3, v1, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 65
    .line 66
    iget-object v3, v3, Lׅ/p70;->x:Lׅ/bk0;

    .line 67
    .line 68
    invoke-virtual {v3, v4}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    iget-object v3, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 72
    .line 73
    iput-boolean v2, v3, Landroidx/fragment/app/A;->i:Z

    .line 74
    .line 75
    iput-boolean v2, v3, Landroidx/fragment/app/A;->j:Z

    .line 76
    .line 77
    iget-object v4, v3, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 78
    .line 79
    iput-boolean v2, v4, Lׅ/u60;->X:Z

    .line 80
    .line 81
    invoke-virtual {v3, v0}, Landroidx/fragment/app/A;->о(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 85
    .line 86
    invoke-virtual {v0, v1, v2}, Lׅ/g7;->р(Landroidx/fragment/app/B;Z)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_2
    new-instance v0, Lׅ/jy1;

    .line 91
    .line 92
    const-string v2, "Fragment "

    .line 93
    .line 94
    const-string v3, " did not call through to super.onStart()"

    .line 95
    .line 96
    invoke-static {v2, v1, v3}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v0
.end method

.method public final X()V
    .locals 9

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "movefrom CREATED: "

    .line 13
    .line 14
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "FragmentManager"

    .line 25
    .line 26
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-boolean v0, v1, Landroidx/fragment/app/B;->F0:Z

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Landroidx/fragment/app/B;->x()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    :goto_0
    const/4 v4, 0x0

    .line 45
    iget-object v5, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v6, v1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v5, v6, v4}, Lׅ/p01;->с(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    :cond_2
    if-nez v0, :cond_7

    .line 55
    .line 56
    iget-object v6, v5, Lׅ/p01;->y:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v6, Lׅ/u60;

    .line 59
    .line 60
    iget-object v7, v6, Lׅ/u60;->B:Ljava/util/HashMap;

    .line 61
    .line 62
    iget-object v8, v1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v7, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    if-nez v7, :cond_3

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    iget-boolean v7, v6, Lׅ/u60;->х:Z

    .line 72
    .line 73
    if-eqz v7, :cond_4

    .line 74
    .line 75
    iget-boolean v6, v6, Lׅ/u60;->Х:Z

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    :goto_1
    const/4 v6, 0x1

    .line 79
    :goto_2
    if-eqz v6, :cond_5

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_5
    iget-object v0, v1, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 83
    .line 84
    if-eqz v0, :cond_6

    .line 85
    .line 86
    invoke-virtual {v5, v0}, Lׅ/p01;->X(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    iget-boolean v2, v0, Landroidx/fragment/app/B;->W0:Z

    .line 93
    .line 94
    if-eqz v2, :cond_6

    .line 95
    .line 96
    iput-object v0, v1, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 97
    .line 98
    :cond_6
    iput v3, v1, Landroidx/fragment/app/B;->Р:I

    .line 99
    .line 100
    return-void

    .line 101
    :cond_7
    :goto_3
    iget-object v6, v1, Landroidx/fragment/app/B;->O0:Lׅ/e60;

    .line 102
    .line 103
    if-eqz v6, :cond_8

    .line 104
    .line 105
    const/4 v7, 0x1

    .line 106
    goto :goto_4

    .line 107
    :cond_8
    const/4 v7, 0x0

    .line 108
    :goto_4
    if-eqz v7, :cond_9

    .line 109
    .line 110
    iget-object v2, v5, Lׅ/p01;->y:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v2, Lׅ/u60;

    .line 113
    .line 114
    iget-boolean v2, v2, Lׅ/u60;->Х:Z

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_9
    iget-object v6, v6, Lׅ/e60;->d:Lׅ/f60;

    .line 118
    .line 119
    invoke-static {v6}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-eqz v7, :cond_a

    .line 124
    .line 125
    invoke-virtual {v6}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    xor-int/2addr v2, v6

    .line 130
    :cond_a
    :goto_5
    if-eqz v0, :cond_b

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_b
    if-eqz v2, :cond_c

    .line 134
    .line 135
    :goto_6
    iget-object v0, v5, Lׅ/p01;->y:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v0, Lׅ/u60;

    .line 138
    .line 139
    invoke-virtual {v0, v1, v3}, Lׅ/u60;->B(Landroidx/fragment/app/B;Z)V

    .line 140
    .line 141
    .line 142
    :cond_c
    iget-object v0, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 143
    .line 144
    invoke-virtual {v0}, Landroidx/fragment/app/A;->K()V

    .line 145
    .line 146
    .line 147
    iget-object v0, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 148
    .line 149
    sget-object v2, Lׅ/rj0;->ON_DESTROY:Lׅ/rj0;

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 152
    .line 153
    .line 154
    iput v3, v1, Landroidx/fragment/app/B;->Р:I

    .line 155
    .line 156
    iput-boolean v3, v1, Landroidx/fragment/app/B;->a1:Z

    .line 157
    .line 158
    iput-boolean v3, v1, Landroidx/fragment/app/B;->k1:Z

    .line 159
    .line 160
    invoke-virtual {v1}, Landroidx/fragment/app/B;->onDestroy()V

    .line 161
    .line 162
    .line 163
    iget-boolean v0, v1, Landroidx/fragment/app/B;->a1:Z

    .line 164
    .line 165
    if-eqz v0, :cond_10

    .line 166
    .line 167
    iget-object v0, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 168
    .line 169
    invoke-virtual {v0, v1, v3}, Lׅ/g7;->у(Landroidx/fragment/app/B;Z)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5}, Lׅ/p01;->у()Ljava/util/ArrayList;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    :cond_d
    :goto_7
    if-ge v3, v2, :cond_e

    .line 181
    .line 182
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    add-int/lit8 v3, v3, 0x1

    .line 187
    .line 188
    check-cast v6, Landroidx/fragment/app/х;

    .line 189
    .line 190
    if-eqz v6, :cond_d

    .line 191
    .line 192
    iget-object v6, v6, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 193
    .line 194
    iget-object v7, v1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 195
    .line 196
    iget-object v8, v6, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    if-eqz v7, :cond_d

    .line 203
    .line 204
    iput-object v1, v6, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 205
    .line 206
    iput-object v4, v6, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 207
    .line 208
    goto :goto_7

    .line 209
    :cond_e
    iget-object v0, v1, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 210
    .line 211
    if-eqz v0, :cond_f

    .line 212
    .line 213
    invoke-virtual {v5, v0}, Lׅ/p01;->X(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    iput-object v0, v1, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 218
    .line 219
    :cond_f
    invoke-virtual {v5, p0}, Lׅ/p01;->O(Landroidx/fragment/app/х;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :cond_10
    new-instance v0, Lׅ/jy1;

    .line 224
    .line 225
    const-string v2, "Fragment "

    .line 226
    .line 227
    const-string v3, " did not call through to super.onDestroy()"

    .line 228
    .line 229
    invoke-static {v2, v1, v3}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw v0
.end method

.method public final x()V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v1}, Landroidx/fragment/app/A;->l(I)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "movefrom CREATE_VIEW: "

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "FragmentManager"

    .line 25
    .line 26
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v1, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    iget-object v2, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v1, v0, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-virtual {v1, v2}, Landroidx/fragment/app/A;->о(I)V

    .line 44
    .line 45
    .line 46
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    iget-object v1, v0, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 51
    .line 52
    invoke-virtual {v1}, Lׅ/p70;->B()V

    .line 53
    .line 54
    .line 55
    iget-object v1, v1, Lׅ/p70;->x:Lׅ/bk0;

    .line 56
    .line 57
    iget-object v1, v1, Lׅ/bk0;->А:Lׅ/sj0;

    .line 58
    .line 59
    sget-object v3, Lׅ/sj0;->X:Lׅ/sj0;

    .line 60
    .line 61
    invoke-virtual {v1, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-ltz v1, :cond_2

    .line 66
    .line 67
    iget-object v1, v0, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 68
    .line 69
    sget-object v3, Lׅ/rj0;->ON_DESTROY:Lׅ/rj0;

    .line 70
    .line 71
    invoke-virtual {v1, v3}, Lׅ/p70;->В(Lׅ/rj0;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    iput v2, v0, Landroidx/fragment/app/B;->Р:I

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    iput-boolean v1, v0, Landroidx/fragment/app/B;->a1:Z

    .line 78
    .line 79
    invoke-virtual {v0}, Landroidx/fragment/app/B;->onDestroyView()V

    .line 80
    .line 81
    .line 82
    iget-boolean v3, v0, Landroidx/fragment/app/B;->a1:Z

    .line 83
    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    invoke-static {v0}, Lׅ/dm0;->В(Lׅ/zj0;)Lׅ/fm0;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    iget-object v3, v3, Lׅ/fm0;->B:Lׅ/em0;

    .line 91
    .line 92
    iget-object v3, v3, Lׅ/em0;->B:Lׅ/ew1;

    .line 93
    .line 94
    iget v4, v3, Lׅ/ew1;->X:I

    .line 95
    .line 96
    if-gtz v4, :cond_3

    .line 97
    .line 98
    iput-boolean v1, v0, Landroidx/fragment/app/B;->L0:Z

    .line 99
    .line 100
    iget-object v3, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 101
    .line 102
    invoke-virtual {v3, v0, v1}, Lׅ/g7;->O(Landroidx/fragment/app/B;Z)V

    .line 103
    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    iput-object v3, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 107
    .line 108
    iput-object v3, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 109
    .line 110
    iput-object v3, v0, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 111
    .line 112
    iget-object v4, v0, Landroidx/fragment/app/B;->o1:Lׅ/qv0;

    .line 113
    .line 114
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    const-string v5, "setValue"

    .line 118
    .line 119
    invoke-static {v5}, Lׅ/bm0;->В(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget v5, v4, Lׅ/bm0;->X:I

    .line 123
    .line 124
    add-int/2addr v5, v2

    .line 125
    iput v5, v4, Lׅ/bm0;->X:I

    .line 126
    .line 127
    iput-object v3, v4, Lׅ/bm0;->х:Ljava/lang/Object;

    .line 128
    .line 129
    invoke-virtual {v4, v3}, Lׅ/bm0;->А(Lׅ/am0;)V

    .line 130
    .line 131
    .line 132
    iput-boolean v1, v0, Landroidx/fragment/app/B;->I0:Z

    .line 133
    .line 134
    return-void

    .line 135
    :cond_3
    iget-object v0, v3, Lׅ/ew1;->A:[Ljava/lang/Object;

    .line 136
    .line 137
    aget-object v0, v0, v1

    .line 138
    .line 139
    invoke-static {v0}, Lׅ/hw1;->x(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    throw v0

    .line 144
    :cond_4
    new-instance v1, Lׅ/jy1;

    .line 145
    .line 146
    const-string v2, "Fragment "

    .line 147
    .line 148
    const-string v3, " did not call through to super.onDestroyView()"

    .line 149
    .line 150
    invoke-static {v2, v0, v3}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-direct {v1, v0}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw v1
.end method

.method public final y()V
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const-string v2, "FragmentManager"

    .line 7
    .line 8
    iget-object v3, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v4, "movefrom ATTACHED: "

    .line 15
    .line 16
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    const/4 v1, -0x1

    .line 30
    iput v1, v3, Landroidx/fragment/app/B;->Р:I

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    iput-boolean v4, v3, Landroidx/fragment/app/B;->a1:Z

    .line 34
    .line 35
    invoke-virtual {v3}, Landroidx/fragment/app/B;->onDetach()V

    .line 36
    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    iput-object v5, v3, Landroidx/fragment/app/B;->j1:Landroid/view/LayoutInflater;

    .line 40
    .line 41
    iget-boolean v6, v3, Landroidx/fragment/app/B;->a1:Z

    .line 42
    .line 43
    if-eqz v6, :cond_7

    .line 44
    .line 45
    iget-object v6, v3, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 46
    .line 47
    iget-boolean v7, v6, Landroidx/fragment/app/A;->k:Z

    .line 48
    .line 49
    if-nez v7, :cond_1

    .line 50
    .line 51
    invoke-virtual {v6}, Landroidx/fragment/app/A;->K()V

    .line 52
    .line 53
    .line 54
    new-instance v6, Lׅ/s60;

    .line 55
    .line 56
    invoke-direct {v6}, Landroidx/fragment/app/A;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v6, v3, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 60
    .line 61
    :cond_1
    iget-object v6, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 62
    .line 63
    invoke-virtual {v6, v3, v4}, Lׅ/g7;->К(Landroidx/fragment/app/B;Z)V

    .line 64
    .line 65
    .line 66
    iput v1, v3, Landroidx/fragment/app/B;->Р:I

    .line 67
    .line 68
    iput-object v5, v3, Landroidx/fragment/app/B;->O0:Lׅ/e60;

    .line 69
    .line 70
    iput-object v5, v3, Landroidx/fragment/app/B;->Q0:Landroidx/fragment/app/B;

    .line 71
    .line 72
    iput-object v5, v3, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 73
    .line 74
    iget-boolean v1, v3, Landroidx/fragment/app/B;->F0:Z

    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v3}, Landroidx/fragment/app/B;->x()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_2

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    iget-object v1, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 86
    .line 87
    iget-object v1, v1, Lׅ/p01;->y:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v1, Lׅ/u60;

    .line 90
    .line 91
    iget-object v4, v1, Lׅ/u60;->B:Ljava/util/HashMap;

    .line 92
    .line 93
    iget-object v5, v3, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-nez v4, :cond_3

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    iget-boolean v4, v1, Lׅ/u60;->х:Z

    .line 103
    .line 104
    if-eqz v4, :cond_4

    .line 105
    .line 106
    iget-boolean v1, v1, Lׅ/u60;->Х:Z

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    :goto_0
    const/4 v1, 0x1

    .line 110
    :goto_1
    if-eqz v1, :cond_6

    .line 111
    .line 112
    :goto_2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    new-instance v0, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    const-string v1, "initState called for fragment: "

    .line 121
    .line 122
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 133
    .line 134
    .line 135
    :cond_5
    invoke-virtual {v3}, Landroidx/fragment/app/B;->X()V

    .line 136
    .line 137
    .line 138
    :cond_6
    return-void

    .line 139
    :cond_7
    new-instance v0, Lׅ/jy1;

    .line 140
    .line 141
    const-string v1, "Fragment "

    .line 142
    .line 143
    const-string v2, " did not call through to super.onDetach()"

    .line 144
    .line 145
    invoke-static {v1, v3, v2}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v0
.end method

.method public final А()V
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "moveto ATTACHED: "

    .line 13
    .line 14
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "FragmentManager"

    .line 25
    .line 26
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const-string v3, " that does not belong to this FragmentManager!"

    .line 33
    .line 34
    const-string v4, " declared target fragment "

    .line 35
    .line 36
    iget-object v5, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 37
    .line 38
    const-string v6, "Fragment "

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget-object v0, v0, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v5, v5, Lׅ/p01;->X:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v5, Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v5, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroidx/fragment/app/х;

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    iget-object v3, v1, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 57
    .line 58
    iget-object v3, v3, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 59
    .line 60
    iput-object v3, v1, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v2, v1, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 63
    .line 64
    move-object v2, v0

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    new-instance v2, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    iget-object v1, v1, Landroidx/fragment/app/B;->A0:Landroidx/fragment/app/B;

    .line 80
    .line 81
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v0

    .line 95
    :cond_2
    iget-object v0, v1, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 96
    .line 97
    if-eqz v0, :cond_4

    .line 98
    .line 99
    iget-object v2, v5, Lׅ/p01;->X:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Ljava/util/HashMap;

    .line 102
    .line 103
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    move-object v2, v0

    .line 108
    check-cast v2, Landroidx/fragment/app/х;

    .line 109
    .line 110
    if-eqz v2, :cond_3

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 114
    .line 115
    new-instance v2, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    iget-object v1, v1, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {v2, v1, v3}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v0

    .line 136
    :cond_4
    :goto_0
    if-eqz v2, :cond_5

    .line 137
    .line 138
    invoke-virtual {v2}, Landroidx/fragment/app/х;->К()V

    .line 139
    .line 140
    .line 141
    :cond_5
    iget-object v0, v1, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 142
    .line 143
    iget-object v2, v0, Landroidx/fragment/app/A;->C:Lׅ/e60;

    .line 144
    .line 145
    iput-object v2, v1, Landroidx/fragment/app/B;->O0:Lׅ/e60;

    .line 146
    .line 147
    iget-object v0, v0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 148
    .line 149
    iput-object v0, v1, Landroidx/fragment/app/B;->Q0:Landroidx/fragment/app/B;

    .line 150
    .line 151
    iget-object v0, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 152
    .line 153
    const/4 v2, 0x0

    .line 154
    invoke-virtual {v0, v1, v2}, Lׅ/g7;->Н(Landroidx/fragment/app/B;Z)V

    .line 155
    .line 156
    .line 157
    iget-object v3, v1, Landroidx/fragment/app/B;->t1:Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    const/4 v5, 0x0

    .line 164
    :goto_1
    if-ge v5, v4, :cond_6

    .line 165
    .line 166
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    add-int/lit8 v5, v5, 0x1

    .line 171
    .line 172
    check-cast v7, Lׅ/c60;

    .line 173
    .line 174
    invoke-virtual {v7}, Lׅ/c60;->В()V

    .line 175
    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_6
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 179
    .line 180
    .line 181
    iget-object v3, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 182
    .line 183
    iget-object v4, v1, Landroidx/fragment/app/B;->O0:Lׅ/e60;

    .line 184
    .line 185
    invoke-virtual {v1}, Landroidx/fragment/app/B;->B()Lׅ/mr;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    invoke-virtual {v3, v4, v5, v1}, Landroidx/fragment/app/A;->B(Lׅ/e60;Lׅ/mr;Landroidx/fragment/app/B;)V

    .line 190
    .line 191
    .line 192
    iput v2, v1, Landroidx/fragment/app/B;->Р:I

    .line 193
    .line 194
    iput-boolean v2, v1, Landroidx/fragment/app/B;->a1:Z

    .line 195
    .line 196
    iget-object v3, v1, Landroidx/fragment/app/B;->O0:Lׅ/e60;

    .line 197
    .line 198
    iget-object v3, v3, Lׅ/e60;->d:Lׅ/f60;

    .line 199
    .line 200
    invoke-virtual {v1, v3}, Landroidx/fragment/app/B;->onAttach(Landroid/content/Context;)V

    .line 201
    .line 202
    .line 203
    iget-boolean v3, v1, Landroidx/fragment/app/B;->a1:Z

    .line 204
    .line 205
    if-eqz v3, :cond_8

    .line 206
    .line 207
    iget-object v3, v1, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 208
    .line 209
    iget-object v3, v3, Landroidx/fragment/app/A;->P:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 210
    .line 211
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    if-eqz v4, :cond_7

    .line 220
    .line 221
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    check-cast v4, Lׅ/v60;

    .line 226
    .line 227
    invoke-interface {v4, v1}, Lׅ/v60;->В(Landroidx/fragment/app/B;)V

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_7
    iget-object v3, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 232
    .line 233
    iput-boolean v2, v3, Landroidx/fragment/app/A;->i:Z

    .line 234
    .line 235
    iput-boolean v2, v3, Landroidx/fragment/app/A;->j:Z

    .line 236
    .line 237
    iget-object v4, v3, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 238
    .line 239
    iput-boolean v2, v4, Lׅ/u60;->X:Z

    .line 240
    .line 241
    invoke-virtual {v3, v2}, Landroidx/fragment/app/A;->о(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v1, v2}, Lׅ/g7;->x(Landroidx/fragment/app/B;Z)V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :cond_8
    new-instance v0, Lׅ/jy1;

    .line 249
    .line 250
    const-string v2, " did not call through to super.onAttach()"

    .line 251
    .line 252
    invoke-static {v6, v1, v2}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw v0
.end method

.method public final В()V
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const-string v2, "FragmentManager"

    .line 7
    .line 8
    iget-object v3, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v4, "moveto ACTIVITY_CREATED: "

    .line 15
    .line 16
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v1, v3, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 30
    .line 31
    const-string v4, "savedInstanceState"

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move-object v1, v5

    .line 42
    :goto_0
    iget-object v6, v3, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 43
    .line 44
    invoke-virtual {v6}, Landroidx/fragment/app/A;->s()V

    .line 45
    .line 46
    .line 47
    iput v0, v3, Landroidx/fragment/app/B;->Р:I

    .line 48
    .line 49
    const/4 v6, 0x0

    .line 50
    iput-boolean v6, v3, Landroidx/fragment/app/B;->a1:Z

    .line 51
    .line 52
    invoke-virtual {v3, v1}, Landroidx/fragment/app/B;->onActivityCreated(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    iget-boolean v1, v3, Landroidx/fragment/app/B;->a1:Z

    .line 56
    .line 57
    const-string v7, "Fragment "

    .line 58
    .line 59
    if-eqz v1, :cond_7

    .line 60
    .line 61
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    new-instance v0, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v1, "moveto RESTORE_VIEW_STATE: "

    .line 70
    .line 71
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    :cond_2
    iget-object v0, v3, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 85
    .line 86
    if-eqz v0, :cond_6

    .line 87
    .line 88
    iget-object v0, v3, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 89
    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    invoke-virtual {v0, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    move-object v0, v5

    .line 98
    :goto_1
    iget-object v1, v3, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;

    .line 99
    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    iget-object v2, v3, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {v2, v1}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 105
    .line 106
    .line 107
    iput-object v5, v3, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;

    .line 108
    .line 109
    :cond_4
    iput-boolean v6, v3, Landroidx/fragment/app/B;->a1:Z

    .line 110
    .line 111
    invoke-virtual {v3, v0}, Landroidx/fragment/app/B;->onViewStateRestored(Landroid/os/Bundle;)V

    .line 112
    .line 113
    .line 114
    iget-boolean v0, v3, Landroidx/fragment/app/B;->a1:Z

    .line 115
    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    iget-object v0, v3, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 119
    .line 120
    if-eqz v0, :cond_6

    .line 121
    .line 122
    iget-object v0, v3, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 123
    .line 124
    sget-object v1, Lׅ/rj0;->ON_CREATE:Lׅ/rj0;

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Lׅ/p70;->В(Lׅ/rj0;)V

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_5
    new-instance v0, Lׅ/jy1;

    .line 131
    .line 132
    const-string v1, " did not call through to super.onViewStateRestored()"

    .line 133
    .line 134
    invoke-static {v7, v3, v1}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw v0

    .line 142
    :cond_6
    :goto_2
    iput-object v5, v3, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 143
    .line 144
    iget-object v0, v3, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 145
    .line 146
    iput-boolean v6, v0, Landroidx/fragment/app/A;->i:Z

    .line 147
    .line 148
    iput-boolean v6, v0, Landroidx/fragment/app/A;->j:Z

    .line 149
    .line 150
    iget-object v1, v0, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 151
    .line 152
    iput-boolean v6, v1, Lׅ/u60;->X:Z

    .line 153
    .line 154
    const/4 v1, 0x4

    .line 155
    invoke-virtual {v0, v1}, Landroidx/fragment/app/A;->о(I)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 159
    .line 160
    invoke-virtual {v0, v3, v6}, Lׅ/g7;->X(Landroidx/fragment/app/B;Z)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_7
    new-instance v0, Lׅ/jy1;

    .line 165
    .line 166
    const-string v1, " did not call through to super.onActivityCreated()"

    .line 167
    .line 168
    invoke-static {v7, v3, v1}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw v0
.end method

.method public final К()V
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->B:Lׅ/p01;

    .line 2
    .line 3
    iget-boolean v1, p0, Landroidx/fragment/app/х;->A:Z

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const-string v3, "FragmentManager"

    .line 7
    .line 8
    iget-object v4, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v1, "Ignoring re-entrant call to moveToExpectedState() for "

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v3, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void

    .line 36
    :cond_1
    const/4 v1, 0x1

    .line 37
    const/4 v5, 0x0

    .line 38
    :try_start_0
    iput-boolean v1, p0, Landroidx/fragment/app/х;->A:Z

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/х;->A()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    iget v8, v4, Landroidx/fragment/app/B;->Р:I

    .line 46
    .line 47
    const/4 v9, 0x3

    .line 48
    if-eq v7, v8, :cond_c

    .line 49
    .line 50
    if-le v7, v8, :cond_7

    .line 51
    .line 52
    add-int/lit8 v8, v8, 0x1

    .line 53
    .line 54
    packed-switch v8, :pswitch_data_0

    .line 55
    .line 56
    .line 57
    goto/16 :goto_2

    .line 58
    .line 59
    :pswitch_0
    invoke-virtual {p0}, Landroidx/fragment/app/х;->H()V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_2

    .line 63
    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :pswitch_1
    const/4 v6, 0x6

    .line 68
    iput v6, v4, Landroidx/fragment/app/B;->Р:I

    .line 69
    .line 70
    goto/16 :goto_2

    .line 71
    .line 72
    :pswitch_2
    invoke-virtual {p0}, Landroidx/fragment/app/х;->P()V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :pswitch_3
    iget-object v6, v4, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 78
    .line 79
    const/4 v7, 0x4

    .line 80
    if-eqz v6, :cond_6

    .line 81
    .line 82
    iget-object v6, v4, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 83
    .line 84
    if-eqz v6, :cond_6

    .line 85
    .line 86
    invoke-virtual {v4}, Landroidx/fragment/app/B;->getParentFragmentManager()Landroidx/fragment/app/A;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-static {v6, v8}, Lׅ/ts;->у(Landroid/view/ViewGroup;Landroidx/fragment/app/A;)Lׅ/ts;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    iget-object v8, v4, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 95
    .line 96
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    if-eqz v8, :cond_4

    .line 101
    .line 102
    if-eq v8, v7, :cond_3

    .line 103
    .line 104
    const/16 v10, 0x8

    .line 105
    .line 106
    if-ne v8, v10, :cond_2

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 110
    .line 111
    new-instance v1, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    const-string v2, "Unknown visibility "

    .line 114
    .line 115
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw v0

    .line 129
    :cond_3
    const/4 v9, 0x4

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    const/4 v9, 0x2

    .line 132
    :goto_1
    const-string v8, "finalState"

    .line 133
    .line 134
    invoke-static {v9, v8}, Lׅ/hw1;->c(ILjava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    if-eqz v8, :cond_5

    .line 142
    .line 143
    new-instance v8, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    const-string v10, "SpecialEffectsController: Enqueuing add operation for fragment "

    .line 146
    .line 147
    invoke-direct {v8, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    invoke-static {v3, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    :cond_5
    invoke-virtual {v6, v9, v2, p0}, Lׅ/ts;->A(IILandroidx/fragment/app/х;)V

    .line 161
    .line 162
    .line 163
    :cond_6
    iput v7, v4, Landroidx/fragment/app/B;->Р:I

    .line 164
    .line 165
    goto/16 :goto_2

    .line 166
    .line 167
    :pswitch_4
    invoke-virtual {p0}, Landroidx/fragment/app/х;->В()V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_2

    .line 171
    .line 172
    :pswitch_5
    invoke-virtual {p0}, Landroidx/fragment/app/х;->у()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Landroidx/fragment/app/х;->Х()V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_2

    .line 179
    .line 180
    :pswitch_6
    invoke-virtual {p0}, Landroidx/fragment/app/х;->х()V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_2

    .line 184
    .line 185
    :pswitch_7
    invoke-virtual {p0}, Landroidx/fragment/app/х;->А()V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_2

    .line 189
    .line 190
    :cond_7
    add-int/lit8 v8, v8, -0x1

    .line 191
    .line 192
    packed-switch v8, :pswitch_data_1

    .line 193
    .line 194
    .line 195
    goto/16 :goto_2

    .line 196
    .line 197
    :pswitch_8
    invoke-virtual {p0}, Landroidx/fragment/app/х;->K()V

    .line 198
    .line 199
    .line 200
    goto/16 :goto_2

    .line 201
    .line 202
    :pswitch_9
    const/4 v6, 0x5

    .line 203
    iput v6, v4, Landroidx/fragment/app/B;->Р:I

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :pswitch_a
    invoke-virtual {p0}, Landroidx/fragment/app/х;->р()V

    .line 207
    .line 208
    .line 209
    goto :goto_2

    .line 210
    :pswitch_b
    invoke-static {v9}, Landroidx/fragment/app/A;->l(I)Z

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    if-eqz v6, :cond_8

    .line 215
    .line 216
    new-instance v6, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    const-string v7, "movefrom ACTIVITY_CREATED: "

    .line 222
    .line 223
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    invoke-static {v3, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    :cond_8
    iget-object v6, v4, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 237
    .line 238
    if-eqz v6, :cond_9

    .line 239
    .line 240
    iget-object v6, v4, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;

    .line 241
    .line 242
    if-nez v6, :cond_9

    .line 243
    .line 244
    invoke-virtual {p0}, Landroidx/fragment/app/х;->Р()V

    .line 245
    .line 246
    .line 247
    :cond_9
    iget-object v6, v4, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 248
    .line 249
    if-eqz v6, :cond_b

    .line 250
    .line 251
    iget-object v6, v4, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 252
    .line 253
    if-eqz v6, :cond_b

    .line 254
    .line 255
    invoke-virtual {v4}, Landroidx/fragment/app/B;->getParentFragmentManager()Landroidx/fragment/app/A;

    .line 256
    .line 257
    .line 258
    move-result-object v7

    .line 259
    invoke-static {v6, v7}, Lׅ/ts;->у(Landroid/view/ViewGroup;Landroidx/fragment/app/A;)Lׅ/ts;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 264
    .line 265
    .line 266
    move-result v7

    .line 267
    if-eqz v7, :cond_a

    .line 268
    .line 269
    new-instance v7, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    const-string v8, "SpecialEffectsController: Enqueuing remove operation for fragment "

    .line 272
    .line 273
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    invoke-static {v3, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 284
    .line 285
    .line 286
    :cond_a
    invoke-virtual {v6, v1, v9, p0}, Lׅ/ts;->A(IILandroidx/fragment/app/х;)V

    .line 287
    .line 288
    .line 289
    :cond_b
    iput v9, v4, Landroidx/fragment/app/B;->Р:I

    .line 290
    .line 291
    goto :goto_2

    .line 292
    :pswitch_c
    iput-boolean v5, v4, Landroidx/fragment/app/B;->I0:Z

    .line 293
    .line 294
    iput v2, v4, Landroidx/fragment/app/B;->Р:I

    .line 295
    .line 296
    goto :goto_2

    .line 297
    :pswitch_d
    invoke-virtual {p0}, Landroidx/fragment/app/х;->x()V

    .line 298
    .line 299
    .line 300
    iput v1, v4, Landroidx/fragment/app/B;->Р:I

    .line 301
    .line 302
    goto :goto_2

    .line 303
    :pswitch_e
    invoke-virtual {p0}, Landroidx/fragment/app/х;->X()V

    .line 304
    .line 305
    .line 306
    goto :goto_2

    .line 307
    :pswitch_f
    invoke-virtual {p0}, Landroidx/fragment/app/х;->y()V

    .line 308
    .line 309
    .line 310
    :goto_2
    const/4 v6, 0x1

    .line 311
    goto/16 :goto_0

    .line 312
    .line 313
    :cond_c
    if-nez v6, :cond_f

    .line 314
    .line 315
    const/4 v6, -0x1

    .line 316
    if-ne v8, v6, :cond_f

    .line 317
    .line 318
    iget-boolean v6, v4, Landroidx/fragment/app/B;->F0:Z

    .line 319
    .line 320
    if-eqz v6, :cond_f

    .line 321
    .line 322
    invoke-virtual {v4}, Landroidx/fragment/app/B;->x()Z

    .line 323
    .line 324
    .line 325
    move-result v6

    .line 326
    if-nez v6, :cond_f

    .line 327
    .line 328
    invoke-static {v9}, Landroidx/fragment/app/A;->l(I)Z

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    if-eqz v6, :cond_d

    .line 333
    .line 334
    new-instance v6, Ljava/lang/StringBuilder;

    .line 335
    .line 336
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 337
    .line 338
    .line 339
    const-string v7, "Cleaning up state of never attached fragment: "

    .line 340
    .line 341
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    invoke-static {v3, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 352
    .line 353
    .line 354
    :cond_d
    iget-object v6, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 355
    .line 356
    check-cast v6, Lׅ/u60;

    .line 357
    .line 358
    invoke-virtual {v6, v4, v1}, Lׅ/u60;->B(Landroidx/fragment/app/B;Z)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v0, p0}, Lׅ/p01;->O(Landroidx/fragment/app/х;)V

    .line 362
    .line 363
    .line 364
    invoke-static {v9}, Landroidx/fragment/app/A;->l(I)Z

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    if-eqz v0, :cond_e

    .line 369
    .line 370
    new-instance v0, Ljava/lang/StringBuilder;

    .line 371
    .line 372
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 373
    .line 374
    .line 375
    const-string v6, "initState called for fragment: "

    .line 376
    .line 377
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 388
    .line 389
    .line 390
    :cond_e
    invoke-virtual {v4}, Landroidx/fragment/app/B;->X()V

    .line 391
    .line 392
    .line 393
    :cond_f
    iget-boolean v0, v4, Landroidx/fragment/app/B;->i1:Z

    .line 394
    .line 395
    if-eqz v0, :cond_15

    .line 396
    .line 397
    iget-object v0, v4, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 398
    .line 399
    if-eqz v0, :cond_13

    .line 400
    .line 401
    iget-object v0, v4, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 402
    .line 403
    if-eqz v0, :cond_13

    .line 404
    .line 405
    invoke-virtual {v4}, Landroidx/fragment/app/B;->getParentFragmentManager()Landroidx/fragment/app/A;

    .line 406
    .line 407
    .line 408
    move-result-object v6

    .line 409
    invoke-static {v0, v6}, Lׅ/ts;->у(Landroid/view/ViewGroup;Landroidx/fragment/app/A;)Lׅ/ts;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    iget-boolean v6, v4, Landroidx/fragment/app/B;->U0:Z

    .line 414
    .line 415
    if-eqz v6, :cond_11

    .line 416
    .line 417
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 418
    .line 419
    .line 420
    move-result v2

    .line 421
    if-eqz v2, :cond_10

    .line 422
    .line 423
    new-instance v2, Ljava/lang/StringBuilder;

    .line 424
    .line 425
    const-string v6, "SpecialEffectsController: Enqueuing hide operation for fragment "

    .line 426
    .line 427
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v2

    .line 437
    invoke-static {v3, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 438
    .line 439
    .line 440
    :cond_10
    invoke-virtual {v0, v9, v1, p0}, Lׅ/ts;->A(IILandroidx/fragment/app/х;)V

    .line 441
    .line 442
    .line 443
    goto :goto_3

    .line 444
    :cond_11
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 445
    .line 446
    .line 447
    move-result v6

    .line 448
    if-eqz v6, :cond_12

    .line 449
    .line 450
    new-instance v6, Ljava/lang/StringBuilder;

    .line 451
    .line 452
    const-string v7, "SpecialEffectsController: Enqueuing show operation for fragment "

    .line 453
    .line 454
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v6

    .line 464
    invoke-static {v3, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 465
    .line 466
    .line 467
    :cond_12
    invoke-virtual {v0, v2, v1, p0}, Lׅ/ts;->A(IILandroidx/fragment/app/х;)V

    .line 468
    .line 469
    .line 470
    :cond_13
    :goto_3
    iget-object v0, v4, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 471
    .line 472
    if-eqz v0, :cond_14

    .line 473
    .line 474
    iget-boolean v2, v4, Landroidx/fragment/app/B;->E0:Z

    .line 475
    .line 476
    if-eqz v2, :cond_14

    .line 477
    .line 478
    invoke-static {v4}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/B;)Z

    .line 479
    .line 480
    .line 481
    move-result v2

    .line 482
    if-eqz v2, :cond_14

    .line 483
    .line 484
    iput-boolean v1, v0, Landroidx/fragment/app/A;->h:Z

    .line 485
    .line 486
    :cond_14
    iput-boolean v5, v4, Landroidx/fragment/app/B;->i1:Z

    .line 487
    .line 488
    iget-object v0, v4, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 489
    .line 490
    invoke-virtual {v0}, Landroidx/fragment/app/A;->Р()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 491
    .line 492
    .line 493
    :cond_15
    iput-boolean v5, p0, Landroidx/fragment/app/х;->A:Z

    .line 494
    .line 495
    return-void

    .line 496
    :goto_4
    iput-boolean v5, p0, Landroidx/fragment/app/х;->A:Z

    .line 497
    .line 498
    throw v0

    .line 499
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    :pswitch_data_1
    .packed-switch -0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method

.method public final Н(Ljava/lang/ClassLoader;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 12
    .line 13
    const-string v1, "savedInstanceState"

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    iget-object p1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 22
    .line 23
    new-instance v2, Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :try_start_0
    iget-object p1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 32
    .line 33
    const-string v1, "viewState"

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, v0, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;
    :try_end_0
    .catch Landroid/os/BadParcelableException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    iget-object p1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 42
    .line 43
    const-string v1, "viewRegistryState"

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, v0, Landroidx/fragment/app/B;->о:Landroid/os/Bundle;

    .line 50
    .line 51
    iget-object p1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 52
    .line 53
    const-string v1, "state"

    .line 54
    .line 55
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroidx/fragment/app/FragmentState;

    .line 60
    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    iget-object v1, p1, Landroidx/fragment/app/FragmentState;->O:Ljava/lang/String;

    .line 64
    .line 65
    iput-object v1, v0, Landroidx/fragment/app/B;->B0:Ljava/lang/String;

    .line 66
    .line 67
    iget v1, p1, Landroidx/fragment/app/FragmentState;->о:I

    .line 68
    .line 69
    iput v1, v0, Landroidx/fragment/app/B;->C0:I

    .line 70
    .line 71
    iget-object v1, v0, Landroidx/fragment/app/B;->С:Ljava/lang/Boolean;

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    iput-boolean p1, v0, Landroidx/fragment/app/B;->e1:Z

    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    iput-object p1, v0, Landroidx/fragment/app/B;->С:Ljava/lang/Boolean;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    iget-boolean p1, p1, Landroidx/fragment/app/FragmentState;->o:Z

    .line 86
    .line 87
    iput-boolean p1, v0, Landroidx/fragment/app/B;->e1:Z

    .line 88
    .line 89
    :cond_3
    :goto_0
    iget-boolean p1, v0, Landroidx/fragment/app/B;->e1:Z

    .line 90
    .line 91
    if-nez p1, :cond_4

    .line 92
    .line 93
    const/4 p1, 0x1

    .line 94
    iput-boolean p1, v0, Landroidx/fragment/app/B;->d1:Z

    .line 95
    .line 96
    :cond_4
    :goto_1
    return-void

    .line 97
    :catch_0
    move-exception p1

    .line 98
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 99
    .line 100
    new-instance v2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    const-string v3, "Failed to restore view hierarchy state for fragment "

    .line 103
    .line 104
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-direct {v1, v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    throw v1
.end method

.method public final Р()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x2

    .line 9
    invoke-static {v1}, Landroidx/fragment/app/A;->l(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v2, "Saving view state for fragment "

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, " with view "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "FragmentManager"

    .line 40
    .line 41
    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    :cond_1
    new-instance v1, Landroid/util/SparseArray;

    .line 45
    .line 46
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-object v2, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-lez v2, :cond_2

    .line 59
    .line 60
    iput-object v1, v0, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;

    .line 61
    .line 62
    :cond_2
    new-instance v1, Landroid/os/Bundle;

    .line 63
    .line 64
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 65
    .line 66
    .line 67
    iget-object v2, v0, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 68
    .line 69
    iget-object v2, v2, Lׅ/p70;->y:Lׅ/ka1;

    .line 70
    .line 71
    invoke-virtual {v2, v1}, Lׅ/ka1;->H(Landroid/os/Bundle;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_3

    .line 79
    .line 80
    iput-object v1, v0, Landroidx/fragment/app/B;->о:Landroid/os/Bundle;

    .line 81
    .line 82
    :cond_3
    :goto_0
    return-void
.end method

.method public final Х()V
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/fragment/app/B;->H0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x3

    .line 9
    invoke-static {v1}, Landroidx/fragment/app/A;->l(I)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const-string v3, "FragmentManager"

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v4, "moveto CREATE_VIEW: "

    .line 20
    .line 21
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v2, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 35
    .line 36
    const-string v4, "savedInstanceState"

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object v2, v5

    .line 47
    :goto_0
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->onGetLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    iput-object v6, v0, Landroidx/fragment/app/B;->j1:Landroid/view/LayoutInflater;

    .line 52
    .line 53
    iget-object v7, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 54
    .line 55
    if-eqz v7, :cond_3

    .line 56
    .line 57
    goto/16 :goto_2

    .line 58
    .line 59
    :cond_3
    iget v7, v0, Landroidx/fragment/app/B;->S0:I

    .line 60
    .line 61
    if-eqz v7, :cond_7

    .line 62
    .line 63
    const/4 v8, -0x1

    .line 64
    if-eq v7, v8, :cond_6

    .line 65
    .line 66
    iget-object v8, v0, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 67
    .line 68
    iget-object v8, v8, Landroidx/fragment/app/A;->С:Lׅ/mr;

    .line 69
    .line 70
    invoke-virtual {v8, v7}, Lׅ/mr;->t(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    check-cast v7, Landroid/view/ViewGroup;

    .line 75
    .line 76
    if-nez v7, :cond_5

    .line 77
    .line 78
    iget-boolean v8, v0, Landroidx/fragment/app/B;->K0:Z

    .line 79
    .line 80
    if-nez v8, :cond_8

    .line 81
    .line 82
    iget-boolean v8, v0, Landroidx/fragment/app/B;->J0:Z

    .line 83
    .line 84
    if-eqz v8, :cond_4

    .line 85
    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_4
    :try_start_0
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget v2, v0, Landroidx/fragment/app/B;->S0:I

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    goto :goto_1

    .line 99
    :catch_0
    const-string v1, "unknown"

    .line 100
    .line 101
    :goto_1
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 102
    .line 103
    new-instance v3, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    const-string v4, "No view found for id 0x"

    .line 106
    .line 107
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget v4, v0, Landroidx/fragment/app/B;->S0:I

    .line 111
    .line 112
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v4, " ("

    .line 120
    .line 121
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v1, ") for fragment "

    .line 128
    .line 129
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v2

    .line 143
    :cond_5
    instance-of v8, v7, Landroidx/fragment/app/FragmentContainerView;

    .line 144
    .line 145
    if-nez v8, :cond_8

    .line 146
    .line 147
    sget-object v8, Lׅ/a70;->В:Lׅ/z60;

    .line 148
    .line 149
    new-instance v8, Lׅ/x60;

    .line 150
    .line 151
    new-instance v9, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    const-string v10, "Attempting to add fragment "

    .line 154
    .line 155
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v10, " to container "

    .line 162
    .line 163
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v10, " which is not a FragmentContainerView"

    .line 170
    .line 171
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    invoke-direct {v8, v0, v9}, Lׅ/p82;-><init>(Landroidx/fragment/app/B;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-static {v8}, Lׅ/a70;->B(Lׅ/p82;)V

    .line 182
    .line 183
    .line 184
    invoke-static {v0}, Lׅ/a70;->В(Landroidx/fragment/app/B;)Lׅ/z60;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_6
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 193
    .line 194
    const-string v2, "Cannot create fragment "

    .line 195
    .line 196
    const-string v3, " for a container view with no id"

    .line 197
    .line 198
    invoke-static {v2, v0, v3}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw v1

    .line 206
    :cond_7
    move-object v7, v5

    .line 207
    :cond_8
    :goto_2
    iput-object v7, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 208
    .line 209
    invoke-virtual {v0, v6, v7, v2}, Landroidx/fragment/app/B;->y(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 210
    .line 211
    .line 212
    iget-object v2, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 213
    .line 214
    const/4 v6, 0x2

    .line 215
    if-eqz v2, :cond_f

    .line 216
    .line 217
    invoke-static {v1}, Landroidx/fragment/app/A;->l(I)Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_9

    .line 222
    .line 223
    new-instance v1, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    const-string v2, "moveto VIEW_CREATED: "

    .line 226
    .line 227
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-static {v3, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    :cond_9
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 241
    .line 242
    const/4 v2, 0x0

    .line 243
    invoke-virtual {v1, v2}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 244
    .line 245
    .line 246
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 247
    .line 248
    const v8, 0x7f0d0492

    .line 249
    .line 250
    .line 251
    invoke-virtual {v1, v8, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    if-eqz v7, :cond_a

    .line 255
    .line 256
    invoke-virtual {p0}, Landroidx/fragment/app/х;->B()V

    .line 257
    .line 258
    .line 259
    :cond_a
    iget-boolean v1, v0, Landroidx/fragment/app/B;->U0:Z

    .line 260
    .line 261
    if-eqz v1, :cond_b

    .line 262
    .line 263
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 264
    .line 265
    const/16 v7, 0x8

    .line 266
    .line 267
    invoke-virtual {v1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 268
    .line 269
    .line 270
    :cond_b
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 271
    .line 272
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_c

    .line 277
    .line 278
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 279
    .line 280
    sget-object v7, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 281
    .line 282
    invoke-static {v1}, Lׅ/y62;->А(Landroid/view/View;)V

    .line 283
    .line 284
    .line 285
    goto :goto_3

    .line 286
    :cond_c
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 287
    .line 288
    new-instance v7, Lׅ/y60;

    .line 289
    .line 290
    invoke-direct {v7, v2, v1}, Lׅ/y60;-><init>(ILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1, v7}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 294
    .line 295
    .line 296
    :goto_3
    iget-object v1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 297
    .line 298
    if-eqz v1, :cond_d

    .line 299
    .line 300
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    :cond_d
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 305
    .line 306
    invoke-virtual {v0, v1, v5}, Landroidx/fragment/app/B;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 307
    .line 308
    .line 309
    iget-object v1, v0, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 310
    .line 311
    invoke-virtual {v1, v6}, Landroidx/fragment/app/A;->о(I)V

    .line 312
    .line 313
    .line 314
    iget-object v1, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 315
    .line 316
    iget-object v4, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 317
    .line 318
    invoke-virtual {v1, v0, v4, v2}, Lׅ/g7;->О(Landroidx/fragment/app/B;Landroid/view/View;Z)V

    .line 319
    .line 320
    .line 321
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 322
    .line 323
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    iget-object v2, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 328
    .line 329
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 330
    .line 331
    .line 332
    move-result v2

    .line 333
    invoke-virtual {v0}, Landroidx/fragment/app/B;->А()Lׅ/b60;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    iput v2, v4, Lׅ/b60;->р:F

    .line 338
    .line 339
    iget-object v2, v0, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 340
    .line 341
    if-eqz v2, :cond_f

    .line 342
    .line 343
    if-nez v1, :cond_f

    .line 344
    .line 345
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 346
    .line 347
    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    if-eqz v1, :cond_e

    .line 352
    .line 353
    invoke-virtual {v0}, Landroidx/fragment/app/B;->А()Lׅ/b60;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    iput-object v1, v2, Lׅ/b60;->p:Landroid/view/View;

    .line 358
    .line 359
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-eqz v2, :cond_e

    .line 364
    .line 365
    new-instance v2, Ljava/lang/StringBuilder;

    .line 366
    .line 367
    const-string v4, "requestFocus: Saved focused view "

    .line 368
    .line 369
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    const-string v1, " for Fragment "

    .line 376
    .line 377
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-static {v3, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 388
    .line 389
    .line 390
    :cond_e
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 391
    .line 392
    const/4 v2, 0x0

    .line 393
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 394
    .line 395
    .line 396
    :cond_f
    iput v6, v0, Landroidx/fragment/app/B;->Р:I

    .line 397
    .line 398
    return-void
.end method

.method public final р()V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "movefrom STARTED: "

    .line 13
    .line 14
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "FragmentManager"

    .line 25
    .line 26
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    iput-boolean v2, v0, Landroidx/fragment/app/A;->j:Z

    .line 33
    .line 34
    iget-object v3, v0, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 35
    .line 36
    iput-boolean v2, v3, Lׅ/u60;->X:Z

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    invoke-virtual {v0, v2}, Landroidx/fragment/app/A;->о(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, v1, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    iget-object v0, v1, Landroidx/fragment/app/B;->n1:Lׅ/p70;

    .line 47
    .line 48
    sget-object v3, Lׅ/rj0;->ON_STOP:Lׅ/rj0;

    .line 49
    .line 50
    invoke-virtual {v0, v3}, Lׅ/p70;->В(Lׅ/rj0;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v0, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 54
    .line 55
    sget-object v3, Lׅ/rj0;->ON_STOP:Lׅ/rj0;

    .line 56
    .line 57
    invoke-virtual {v0, v3}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 58
    .line 59
    .line 60
    iput v2, v1, Landroidx/fragment/app/B;->Р:I

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    iput-boolean v0, v1, Landroidx/fragment/app/B;->a1:Z

    .line 64
    .line 65
    invoke-virtual {v1}, Landroidx/fragment/app/B;->onStop()V

    .line 66
    .line 67
    .line 68
    iget-boolean v2, v1, Landroidx/fragment/app/B;->a1:Z

    .line 69
    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    iget-object v2, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 73
    .line 74
    invoke-virtual {v2, v1, v0}, Lׅ/g7;->p(Landroidx/fragment/app/B;Z)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    new-instance v0, Lׅ/jy1;

    .line 79
    .line 80
    const-string v2, "Fragment "

    .line 81
    .line 82
    const-string v3, " did not call through to super.onStop()"

    .line 83
    .line 84
    invoke-static {v2, v1, v3}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v0
.end method

.method public final у()V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/fragment/app/B;->H0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_4

    .line 6
    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/B;->I0:Z

    .line 8
    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    iget-boolean v1, v0, Landroidx/fragment/app/B;->L0:Z

    .line 12
    .line 13
    if-nez v1, :cond_4

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-static {v1}, Landroidx/fragment/app/A;->l(I)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v2, "moveto CREATE_VIEW: "

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "FragmentManager"

    .line 37
    .line 38
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object v1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 42
    .line 43
    const-string v2, "savedInstanceState"

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object v1, v3

    .line 54
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->onGetLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    iput-object v4, v0, Landroidx/fragment/app/B;->j1:Landroid/view/LayoutInflater;

    .line 59
    .line 60
    invoke-virtual {v0, v4, v3, v1}, Landroidx/fragment/app/B;->y(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 64
    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    invoke-virtual {v1, v4}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 69
    .line 70
    .line 71
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 72
    .line 73
    const v5, 0x7f0d0492

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v5, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-boolean v1, v0, Landroidx/fragment/app/B;->U0:Z

    .line 80
    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 84
    .line 85
    const/16 v5, 0x8

    .line 86
    .line 87
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    :cond_2
    iget-object v1, v0, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 91
    .line 92
    if-eqz v1, :cond_3

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    :cond_3
    iget-object v1, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 99
    .line 100
    invoke-virtual {v0, v1, v3}, Landroidx/fragment/app/B;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 101
    .line 102
    .line 103
    iget-object v1, v0, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 104
    .line 105
    const/4 v2, 0x2

    .line 106
    invoke-virtual {v1, v2}, Landroidx/fragment/app/A;->о(I)V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 110
    .line 111
    iget-object v3, v0, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 112
    .line 113
    invoke-virtual {v1, v0, v3, v4}, Lׅ/g7;->О(Landroidx/fragment/app/B;Landroid/view/View;Z)V

    .line 114
    .line 115
    .line 116
    iput v2, v0, Landroidx/fragment/app/B;->Р:I

    .line 117
    .line 118
    :cond_4
    return-void
.end method

.method public final х()V
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "moveto CREATED: "

    .line 13
    .line 14
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "FragmentManager"

    .line 25
    .line 26
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const-string v2, "savedInstanceState"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    :goto_0
    iget-boolean v2, v1, Landroidx/fragment/app/B;->k1:Z

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    const/4 v4, 0x0

    .line 45
    if-nez v2, :cond_3

    .line 46
    .line 47
    iget-object v2, p0, Landroidx/fragment/app/х;->В:Lׅ/g7;

    .line 48
    .line 49
    invoke-virtual {v2, v1, v4}, Lׅ/g7;->H(Landroidx/fragment/app/B;Z)V

    .line 50
    .line 51
    .line 52
    iget-object v5, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 53
    .line 54
    invoke-virtual {v5}, Landroidx/fragment/app/A;->s()V

    .line 55
    .line 56
    .line 57
    iput v3, v1, Landroidx/fragment/app/B;->Р:I

    .line 58
    .line 59
    iput-boolean v4, v1, Landroidx/fragment/app/B;->a1:Z

    .line 60
    .line 61
    iget-object v5, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 62
    .line 63
    new-instance v6, Lׅ/oa1;

    .line 64
    .line 65
    const/4 v7, 0x2

    .line 66
    invoke-direct {v6, v7, v1}, Lׅ/oa1;-><init>(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5, v6}, Lׅ/bk0;->В(Lׅ/yj0;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v0}, Landroidx/fragment/app/B;->onCreate(Landroid/os/Bundle;)V

    .line 73
    .line 74
    .line 75
    iput-boolean v3, v1, Landroidx/fragment/app/B;->k1:Z

    .line 76
    .line 77
    iget-boolean v0, v1, Landroidx/fragment/app/B;->a1:Z

    .line 78
    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    iget-object v0, v1, Landroidx/fragment/app/B;->m1:Lׅ/bk0;

    .line 82
    .line 83
    sget-object v3, Lׅ/rj0;->ON_CREATE:Lׅ/rj0;

    .line 84
    .line 85
    invoke-virtual {v0, v3}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v1, v4}, Lׅ/g7;->y(Landroidx/fragment/app/B;Z)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_2
    new-instance v0, Lׅ/jy1;

    .line 93
    .line 94
    const-string v2, "Fragment "

    .line 95
    .line 96
    const-string v3, " did not call through to super.onCreate()"

    .line 97
    .line 98
    invoke-static {v2, v1, v3}, Lׅ/hw1;->K(Ljava/lang/String;Landroidx/fragment/app/B;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v0

    .line 106
    :cond_3
    iput v3, v1, Landroidx/fragment/app/B;->Р:I

    .line 107
    .line 108
    iget-object v0, v1, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 109
    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    const-string v2, "childFragmentManager"

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-eqz v0, :cond_4

    .line 119
    .line 120
    iget-object v2, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 121
    .line 122
    invoke-virtual {v2, v0}, Landroidx/fragment/app/A;->F(Landroid/os/Bundle;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, v1, Landroidx/fragment/app/B;->P0:Lׅ/s60;

    .line 126
    .line 127
    iput-boolean v4, v0, Landroidx/fragment/app/A;->i:Z

    .line 128
    .line 129
    iput-boolean v4, v0, Landroidx/fragment/app/A;->j:Z

    .line 130
    .line 131
    iget-object v1, v0, Landroidx/fragment/app/A;->r:Lׅ/u60;

    .line 132
    .line 133
    iput-boolean v4, v1, Lׅ/u60;->X:Z

    .line 134
    .line 135
    invoke-virtual {v0, v3}, Landroidx/fragment/app/A;->о(I)V

    .line 136
    .line 137
    .line 138
    :cond_4
    return-void
.end method
