.class public final Lcom/maxmpz/widget/player/В;
.super Lׅ/c4;
.source "_"

# interfaces
.implements Lׅ/t51;
.implements Lׅ/w51;
.implements Lׅ/u51;
.implements Lׅ/z51;


# instance fields
.field public C:Z

.field public O:[Lcom/maxmpz/dsp/data/Band;

.field public final synthetic a:Lcom/maxmpz/widget/player/EqKnobsList;

.field public c:Z

.field public o:Z

.field public p:Z

.field public О:Z

.field public С:I

.field public о:Z

.field public р:Z

.field public final с:Lׅ/Н;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/EqKnobsList;Landroid/content/Context;Lׅ/u62;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lׅ/c4;-><init>(Landroid/content/Context;Lׅ/u62;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/Н;

    .line 7
    .line 8
    const/16 p2, 0x1a

    .line 9
    .line 10
    invoke-direct {p1, p2, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/maxmpz/widget/player/В;->с:Lׅ/Н;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/В;->O:[Lcom/maxmpz/dsp/data/Band;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/В;->о:Z

    .line 6
    .line 7
    iget-boolean v2, p0, Lcom/maxmpz/widget/player/В;->o:Z

    .line 8
    .line 9
    iget-boolean v3, p0, Lcom/maxmpz/widget/player/В;->C:Z

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/maxmpz/widget/player/В;->c([Lcom/maxmpz/dsp/data/Band;ZZZ)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/maxmpz/widget/player/В;->O:[Lcom/maxmpz/dsp/data/Band;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/В;->C:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/В;->o:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/В;->о:Z

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final B([J)V
    .locals 7

    .line 1
    array-length v0, p1

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    goto :goto_2

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 8
    .line 9
    const-wide/16 v1, -0x1

    .line 10
    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    array-length v3, p1

    .line 14
    const/4 v4, 0x0

    .line 15
    :goto_0
    if-ge v4, v3, :cond_2

    .line 16
    .line 17
    aget-wide v5, p1, v4

    .line 18
    .line 19
    long-to-int v6, v5

    .line 20
    add-int/lit8 v6, v6, -0x1

    .line 21
    .line 22
    if-ltz v6, :cond_1

    .line 23
    .line 24
    array-length v5, v0

    .line 25
    if-ge v6, v5, :cond_1

    .line 26
    .line 27
    aget-object v5, v0, v6

    .line 28
    .line 29
    iget v5, v5, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 30
    .line 31
    int-to-long v5, v5

    .line 32
    aput-wide v5, p1, v4

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    aput-wide v1, p1, v4

    .line 36
    .line 37
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :goto_2
    return-void

    .line 41
    :cond_3
    invoke-static {p1, v1, v2}, Ljava/util/Arrays;->fill([JJ)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final P()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/a61;->P()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/maxmpz/widget/player/В;->O:[Lcom/maxmpz/dsp/data/Band;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/В;->C:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/В;->o:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/В;->о:Z

    .line 13
    .line 14
    return-void
.end method

.method public final X(I)I
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    array-length p1, p1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public final c([Lcom/maxmpz/dsp/data/Band;ZZZ)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/a61;->y()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_f

    .line 12
    .line 13
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/В;->р:Z

    .line 14
    .line 15
    iput-boolean p3, p0, Lcom/maxmpz/widget/player/В;->p:Z

    .line 16
    .line 17
    iget-object p2, v0, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 18
    .line 19
    const/4 p3, 0x0

    .line 20
    const/4 v10, 0x1

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-eqz p2, :cond_1

    .line 27
    .line 28
    array-length p2, p2

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 p2, 0x0

    .line 31
    :goto_1
    iput-object p1, v0, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    array-length v4, p1

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/4 v4, 0x0

    .line 38
    :goto_2
    add-int/lit8 v5, v4, 0x1

    .line 39
    .line 40
    if-eqz p1, :cond_4

    .line 41
    .line 42
    array-length v6, p1

    .line 43
    if-eqz v6, :cond_3

    .line 44
    .line 45
    aget-object p1, p1, p3

    .line 46
    .line 47
    iget-boolean p1, p1, Lcom/maxmpz/dsp/data/Band;->х:Z

    .line 48
    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    :cond_3
    const/4 p1, 0x1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/4 p1, 0x0

    .line 54
    :goto_3
    iput-boolean p1, v0, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 55
    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    add-int/lit8 v5, v4, 0x2

    .line 59
    .line 60
    :cond_5
    invoke-virtual {p0, v5}, Lׅ/a61;->p(I)V

    .line 61
    .line 62
    .line 63
    if-nez p4, :cond_6

    .line 64
    .line 65
    if-eqz v3, :cond_6

    .line 66
    .line 67
    iget-boolean p1, v0, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 68
    .line 69
    if-eqz p1, :cond_6

    .line 70
    .line 71
    if-le v4, p2, :cond_6

    .line 72
    .line 73
    const/4 p1, 0x1

    .line 74
    goto :goto_4

    .line 75
    :cond_6
    const/4 p1, 0x0

    .line 76
    :goto_4
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    instance-of v3, p2, Lׅ/sz;

    .line 81
    .line 82
    if-eqz v3, :cond_8

    .line 83
    .line 84
    if-eqz p1, :cond_7

    .line 85
    .line 86
    check-cast p2, Lׅ/sz;

    .line 87
    .line 88
    iget v3, v0, Lcom/maxmpz/widget/player/EqKnobsList;->q:I

    .line 89
    .line 90
    iput v3, p2, Lׅ/sz;->v:I

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_7
    check-cast p2, Lׅ/sz;

    .line 94
    .line 95
    const v3, 0x7fffffff

    .line 96
    .line 97
    .line 98
    iput v3, p2, Lׅ/sz;->v:I

    .line 99
    .line 100
    :cond_8
    :goto_5
    iget-object p2, v0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    .line 101
    .line 102
    iget-object p2, p2, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 103
    .line 104
    iget-boolean p2, p2, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 105
    .line 106
    if-eqz p2, :cond_9

    .line 107
    .line 108
    const p2, 0x7f0d044a

    .line 109
    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_9
    const p2, 0x7f0d000a

    .line 113
    .line 114
    .line 115
    :goto_6
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    sub-int/2addr v3, v5

    .line 124
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    sub-int/2addr v3, v5

    .line 129
    invoke-virtual {v0, p2, v3}, Lcom/maxmpz/widget/player/EqKnobsList;->p0(II)I

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    iput p2, v0, Lcom/maxmpz/widget/player/EqKnobsList;->D:I

    .line 134
    .line 135
    if-lez v4, :cond_a

    .line 136
    .line 137
    if-eqz p1, :cond_a

    .line 138
    .line 139
    if-nez p4, :cond_a

    .line 140
    .line 141
    const/4 p1, 0x1

    .line 142
    goto :goto_7

    .line 143
    :cond_a
    const/4 p1, 0x0

    .line 144
    :goto_7
    iget p2, p0, Lcom/maxmpz/widget/player/В;->С:I

    .line 145
    .line 146
    add-int/2addr p2, v10

    .line 147
    iput p2, p0, Lcom/maxmpz/widget/player/В;->С:I

    .line 148
    .line 149
    if-nez p1, :cond_b

    .line 150
    .line 151
    if-eqz p4, :cond_b

    .line 152
    .line 153
    if-le p2, v10, :cond_b

    .line 154
    .line 155
    const/4 p2, 0x1

    .line 156
    goto :goto_8

    .line 157
    :cond_b
    const/4 p2, 0x0

    .line 158
    :goto_8
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/В;->c:Z

    .line 159
    .line 160
    invoke-virtual {p0}, Lׅ/a61;->К()V

    .line 161
    .line 162
    .line 163
    if-eqz p1, :cond_c

    .line 164
    .line 165
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/EqKnobsList;->l0()Lׅ/k32;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    new-instance v3, Lcom/maxmpz/widget/player/EqKnobsList$NewDataLoadedTrans;

    .line 170
    .line 171
    invoke-direct {v3, v0}, Lcom/maxmpz/widget/player/EqKnobsList$NewDataLoadedTrans;-><init>(Lcom/maxmpz/widget/player/EqKnobsList;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    const-class v2, Lcom/maxmpz/widget/player/EqKnobsList$NewDataLoadedTrans;

    .line 178
    .line 179
    const/4 v5, -0x1

    .line 180
    const/4 v6, -0x1

    .line 181
    const/4 v7, 0x0

    .line 182
    const/4 v8, 0x1

    .line 183
    const/4 v9, 0x0

    .line 184
    invoke-virtual/range {v1 .. v9}, Lׅ/l32;->X(Ljava/lang/Class;Lׅ/x22;Lׅ/k32;IIZZLׅ/f32;)Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_d

    .line 189
    .line 190
    const/high16 p1, 0x3e800000    # 0.25f

    .line 191
    .line 192
    invoke-virtual {v1, v10, v10, p3, p1}, Lׅ/l32;->A(ZZZF)V

    .line 193
    .line 194
    .line 195
    goto :goto_9

    .line 196
    :cond_c
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    if-eqz p4, :cond_d

    .line 201
    .line 202
    invoke-virtual {v0, p3}, Lcom/maxmpz/widget/list/PowerList;->A(I)V

    .line 203
    .line 204
    .line 205
    const-wide/16 p2, 0x0

    .line 206
    .line 207
    invoke-virtual {p1, p2, p3, p2, p3}, Lׅ/aj0;->b(DD)V

    .line 208
    .line 209
    .line 210
    :cond_d
    :goto_9
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/В;->c:Z

    .line 211
    .line 212
    if-eqz p1, :cond_e

    .line 213
    .line 214
    iget-object p1, p0, Lcom/maxmpz/widget/player/В;->с:Lׅ/Н;

    .line 215
    .line 216
    const-wide/16 p2, 0x30

    .line 217
    .line 218
    invoke-virtual {v0, p1, p2, p3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 219
    .line 220
    .line 221
    :cond_e
    return-void

    .line 222
    :cond_f
    iput-object p1, p0, Lcom/maxmpz/widget/player/В;->O:[Lcom/maxmpz/dsp/data/Band;

    .line 223
    .line 224
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/В;->о:Z

    .line 225
    .line 226
    iput-boolean p3, p0, Lcom/maxmpz/widget/player/В;->o:Z

    .line 227
    .line 228
    iput-boolean p4, p0, Lcom/maxmpz/widget/player/В;->C:Z

    .line 229
    .line 230
    return-void
.end method

.method public final o(I)I
    .locals 3

    .line 1
    const/4 v0, -0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const p1, 0x7f04006d

    .line 5
    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    const/16 v0, -0x3e9

    .line 9
    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    const p1, 0x7f0d0455

    .line 13
    .line 14
    .line 15
    return p1

    .line 16
    :cond_1
    if-nez p1, :cond_2

    .line 17
    .line 18
    const p1, 0x7f0d0449

    .line 19
    .line 20
    .line 21
    return p1

    .line 22
    :cond_2
    iget v0, p0, Lׅ/a61;->x:I

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    iget-object v2, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 26
    .line 27
    if-lt v0, v1, :cond_3

    .line 28
    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    if-ne p1, v0, :cond_3

    .line 32
    .line 33
    iget-boolean v0, v2, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    const p1, 0x7f0d0454

    .line 38
    .line 39
    .line 40
    return p1

    .line 41
    :cond_3
    if-lez p1, :cond_5

    .line 42
    .line 43
    iget-boolean p1, v2, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 44
    .line 45
    if-eqz p1, :cond_4

    .line 46
    .line 47
    const p1, 0x7f0d044a

    .line 48
    .line 49
    .line 50
    return p1

    .line 51
    :cond_4
    const p1, 0x7f0d000a

    .line 52
    .line 53
    .line 54
    return p1

    .line 55
    :cond_5
    invoke-super {p0, p1}, Lׅ/c4;->o(I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1
.end method

.method public final x([IZ)I
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    aput v1, p1, v1

    .line 6
    .line 7
    array-length v0, p1

    .line 8
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    aput v1, p1, v0

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    array-length v2, v0

    .line 19
    const/4 v3, 0x0

    .line 20
    :cond_1
    :goto_0
    if-ge v3, v2, :cond_2

    .line 21
    .line 22
    array-length v4, p1

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    if-le v4, v3, :cond_1

    .line 26
    .line 27
    aput p2, p1, v3

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    if-eqz p2, :cond_3

    .line 31
    .line 32
    array-length p1, v0

    .line 33
    return p1

    .line 34
    :cond_3
    return v1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 8

    .line 1
    iget-boolean v5, p0, Lcom/maxmpz/widget/player/В;->c:Z

    .line 2
    .line 3
    const/4 p1, -0x4

    .line 4
    if-ne p4, p1, :cond_0

    .line 5
    .line 6
    goto/16 :goto_0

    .line 7
    .line 8
    :cond_0
    const p1, 0x7f0d0454

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-ne p3, p1, :cond_2

    .line 13
    .line 14
    const-string p1, "null cannot be cast to non-null type com.maxmpz.widget.player.EqKnobsList.ControlsFastLayout"

    .line 15
    .line 16
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p2, Lׅ/rz;

    .line 20
    .line 21
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-boolean p3, p0, Lcom/maxmpz/widget/player/В;->р:Z

    .line 26
    .line 27
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-boolean p3, p0, Lcom/maxmpz/widget/player/В;->р:Z

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    iget p3, p0, Lׅ/a61;->x:I

    .line 40
    .line 41
    const/4 p4, 0x2

    .line 42
    if-le p3, p4, :cond_1

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    :cond_1
    invoke-virtual {p2, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    const p1, 0x7f0d0455

    .line 50
    .line 51
    .line 52
    if-ne p3, p1, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    if-nez p4, :cond_4

    .line 56
    .line 57
    const-string p1, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 58
    .line 59
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 63
    .line 64
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.player.DSPPreampLinearKnob"

    .line 69
    .line 70
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    check-cast p1, Lׅ/tq;

    .line 74
    .line 75
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/В;->р:Z

    .line 76
    .line 77
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 78
    .line 79
    .line 80
    iget-object p2, p1, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    .line 81
    .line 82
    sget-object p3, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 83
    .line 84
    if-eq p2, p3, :cond_5

    .line 85
    .line 86
    invoke-virtual {p1, p2, v5}, Lcom/maxmpz/widget/player/DSPLinearKnob;->w(Lcom/maxmpz/widget/StateBus;Z)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_4
    iget-object p1, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 91
    .line 92
    iget-object p3, p1, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 93
    .line 94
    if-eqz p3, :cond_5

    .line 95
    .line 96
    add-int/lit8 v3, p4, -0x1

    .line 97
    .line 98
    array-length v0, p3

    .line 99
    if-ge v3, v0, :cond_5

    .line 100
    .line 101
    aget-object v2, p3, v3

    .line 102
    .line 103
    iget v0, p1, Lcom/maxmpz/widget/player/EqKnobsList;->q:I

    .line 104
    .line 105
    iget v1, v2, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 106
    .line 107
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    iput v0, p1, Lcom/maxmpz/widget/player/EqKnobsList;->q:I

    .line 112
    .line 113
    instance-of v0, p2, Lׅ/oz;

    .line 114
    .line 115
    if-eqz v0, :cond_5

    .line 116
    .line 117
    move-object v0, p2

    .line 118
    check-cast v0, Lׅ/oz;

    .line 119
    .line 120
    array-length v4, p3

    .line 121
    iget-object p1, p1, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 122
    .line 123
    invoke-interface {p1}, Lcom/maxmpz/widget/MsgBus;->getId()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    iget-boolean v7, p0, Lcom/maxmpz/widget/player/В;->p:Z

    .line 128
    .line 129
    move v1, p4

    .line 130
    invoke-interface/range {v0 .. v7}, Lׅ/oz;->С(ILcom/maxmpz/dsp/data/Band;IIZIZ)V

    .line 131
    .line 132
    .line 133
    :cond_5
    :goto_0
    return-void
.end method

.method public final С(Z)Lׅ/rz;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, Lׅ/rz;

    .line 7
    .line 8
    const/4 v7, 0x0

    .line 9
    const v1, 0x7f01077d

    .line 10
    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    invoke-direct {v0, v2, v7, v1, v8}, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 14
    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const v1, 0x7f01077f

    .line 19
    .line 20
    .line 21
    const v4, 0x7f01077f

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const v1, 0x7f01077e

    .line 26
    .line 27
    .line 28
    const v4, 0x7f01077e

    .line 29
    .line 30
    .line 31
    :goto_0
    new-instance v1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-direct/range {v1 .. v6}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    .line 37
    .line 38
    .line 39
    const v3, 0x7f080038

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 43
    .line 44
    .line 45
    iget-object v3, v1, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 46
    .line 47
    const v5, 0x7f0d0036

    .line 48
    .line 49
    .line 50
    iput v5, v3, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 51
    .line 52
    const v5, 0x7f0d0476

    .line 53
    .line 54
    .line 55
    iput v5, v3, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 56
    .line 57
    new-instance v3, Lׅ/f30;

    .line 58
    .line 59
    invoke-direct {v3, v2, v7, v4, v8}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 60
    .line 61
    .line 62
    const/4 v9, -0x1

    .line 63
    invoke-virtual {v0, v1, v9, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 64
    .line 65
    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    new-instance v1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 69
    .line 70
    const/4 v5, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v3, 0x0

    .line 73
    const v4, 0x7f010780

    .line 74
    .line 75
    .line 76
    invoke-direct/range {v1 .. v6}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    .line 77
    .line 78
    .line 79
    const p1, 0x7f0d0461

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, p1}, Landroid/view/View;->setId(I)V

    .line 83
    .line 84
    .line 85
    const p1, 0x7f08093f

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    iget-object v4, v1, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 98
    .line 99
    iput v3, v4, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 100
    .line 101
    const v3, 0x7f0d0171

    .line 102
    .line 103
    .line 104
    iput v3, v4, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 105
    .line 106
    new-instance v3, Lׅ/f30;

    .line 107
    .line 108
    const v4, 0x7f010780

    .line 109
    .line 110
    .line 111
    invoke-direct {v3, v2, v7, v4, v8}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1, v9, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 115
    .line 116
    .line 117
    sget-object v1, Lׅ/p20;->H1:Lׅ/fn0;

    .line 118
    .line 119
    iget-wide v3, v1, Lׅ/gn0;->B:J

    .line 120
    .line 121
    const v1, 0x240c8400

    .line 122
    .line 123
    .line 124
    int-to-long v5, v1

    .line 125
    add-long/2addr v3, v5

    .line 126
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 127
    .line 128
    .line 129
    move-result-wide v5

    .line 130
    cmp-long v1, v3, v5

    .line 131
    .line 132
    if-lez v1, :cond_1

    .line 133
    .line 134
    new-instance v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 135
    .line 136
    const v3, 0x7f010792

    .line 137
    .line 138
    .line 139
    invoke-direct {v1, v2, v7, v3, v8}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    const v4, 0x7f0803a7

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    new-instance v4, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    const-string v5, ""

    .line 156
    .line 157
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    new-instance p1, Lׅ/f30;

    .line 171
    .line 172
    invoke-direct {p1, v2, v7, v3, v8}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v1, v9, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 176
    .line 177
    .line 178
    :cond_1
    return-object v0
.end method

.method public final Х(ILׅ/s51;)V
    .locals 2

    .line 1
    iget-object v0, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget p2, p2, Lׅ/s51;->А:I

    .line 8
    .line 9
    const v1, 0x7f0d0454

    .line 10
    .line 11
    .line 12
    if-eq p2, v1, :cond_0

    .line 13
    .line 14
    if-lez p1, :cond_0

    .line 15
    .line 16
    iget-object p2, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 17
    .line 18
    iget-object p2, p2, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    add-int/lit8 p1, p1, -0x1

    .line 23
    .line 24
    array-length v1, p2

    .line 25
    if-ge p1, v1, :cond_0

    .line 26
    .line 27
    aget-object p1, p2, p1

    .line 28
    .line 29
    instance-of p2, v0, Lׅ/oz;

    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    check-cast v0, Lׅ/oz;

    .line 34
    .line 35
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/В;->О:Z

    .line 36
    .line 37
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/В;->p:Z

    .line 38
    .line 39
    invoke-interface {v0, p1, p2, v1}, Lׅ/oz;->р(Lcom/maxmpz/dsp/data/Band;ZZ)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final о(I)Landroid/view/View;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f0d0449

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-ne p1, v1, :cond_0

    .line 11
    .line 12
    new-instance p1, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;

    .line 13
    .line 14
    const v1, 0x7f010425

    .line 15
    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-direct {p1, v0, v4, v1, v3}, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lׅ/tq;

    .line 22
    .line 23
    const v5, 0x7f010427

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v0, v4, v5}, Lcom/maxmpz/widget/player/DSPLinearKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 27
    .line 28
    .line 29
    sget-object v6, Lׅ/q20;->S:Lׅ/pt1;

    .line 30
    .line 31
    iget v6, v6, Lׅ/zf0;->А:I

    .line 32
    .line 33
    const/high16 v7, -0x3e400000    # -24.0f

    .line 34
    .line 35
    const/high16 v8, 0x41c00000    # 24.0f

    .line 36
    .line 37
    invoke-virtual {v1, v7, v8, v6}, Lcom/maxmpz/widget/player/LinearKnob;->q(FFI)V

    .line 38
    .line 39
    .line 40
    const v6, 0x7f080533

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-virtual {v1, v6}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const v6, 0x7f0d0105

    .line 51
    .line 52
    .line 53
    iput v6, v1, Lcom/maxmpz/widget/player/DSPLinearKnob;->A0:I

    .line 54
    .line 55
    const v6, 0x7f0d00f3

    .line 56
    .line 57
    .line 58
    iput v6, v1, Lcom/maxmpz/widget/player/DSPLinearKnob;->z0:I

    .line 59
    .line 60
    iput-boolean v2, v1, Lcom/maxmpz/widget/player/DSPLinearKnob;->B0:Z

    .line 61
    .line 62
    const/high16 v2, 0x3f000000    # 0.5f

    .line 63
    .line 64
    invoke-virtual {v1, v2, v3, v3, v3}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 65
    .line 66
    .line 67
    iget-object v2, p0, Lcom/maxmpz/widget/player/В;->a:Lcom/maxmpz/widget/player/EqKnobsList;

    .line 68
    .line 69
    iget-object v2, v2, Lcom/maxmpz/widget/player/EqKnobsList;->v:Lcom/maxmpz/widget/StateBus;

    .line 70
    .line 71
    iput-object v2, v1, Lcom/maxmpz/widget/player/DSPLinearKnob;->w0:Lcom/maxmpz/widget/StateBus;

    .line 72
    .line 73
    new-instance v2, Lׅ/f30;

    .line 74
    .line 75
    invoke-direct {v2, v0, v4, v5, v3}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_0
    const v1, 0x7f0d000a

    .line 83
    .line 84
    .line 85
    if-ne p1, v1, :cond_1

    .line 86
    .line 87
    new-instance p1, Lׅ/tz;

    .line 88
    .line 89
    const v1, 0x7f010426

    .line 90
    .line 91
    .line 92
    invoke-direct {p1, v0, v1}, Lׅ/tz;-><init>(Landroid/content/Context;I)V

    .line 93
    .line 94
    .line 95
    return-object p1

    .line 96
    :cond_1
    const v1, 0x7f0d044a

    .line 97
    .line 98
    .line 99
    if-ne p1, v1, :cond_2

    .line 100
    .line 101
    new-instance p1, Lׅ/qz;

    .line 102
    .line 103
    invoke-direct {p1, v0}, Lׅ/qz;-><init>(Landroid/content/Context;)V

    .line 104
    .line 105
    .line 106
    return-object p1

    .line 107
    :cond_2
    const v0, 0x7f0d0454

    .line 108
    .line 109
    .line 110
    if-ne p1, v0, :cond_3

    .line 111
    .line 112
    invoke-virtual {p0, v3}, Lcom/maxmpz/widget/player/В;->С(Z)Lׅ/rz;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :cond_3
    const v0, 0x7f0d0455

    .line 118
    .line 119
    .line 120
    if-ne p1, v0, :cond_4

    .line 121
    .line 122
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/player/В;->С(Z)Lׅ/rz;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    return-object p1

    .line 127
    :cond_4
    invoke-super {p0, p1}, Lׅ/c4;->о(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    return-object p1
.end method
