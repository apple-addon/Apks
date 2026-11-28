.class public Lׅ/do1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/yn1;


# static fields
.field public static j:Ljava/lang/reflect/Method;


# instance fields
.field public A:F

.field public B:I

.field public C:Lׅ/oy;

.field public H:Lׅ/X;

.field public K:Lׅ/К;

.field public final O:Lׅ/oy;

.field public final P:Landroid/view/ViewGroup;

.field public X:I

.field public a:Z

.field public final b:Z

.field public c:Landroid/util/SparseIntArray;

.field public d:Z

.field public final e:Z

.field public f:I

.field public g:Z

.field public h:Z

.field public i:Z

.field public o:Lׅ/oy;

.field public p:Lׅ/sm0;

.field public x:I

.field public y:Z

.field public final О:Lׅ/oy;

.field public Р:Lׅ/ao1;

.field public С:Lׅ/oy;

.field public о:Lׅ/oy;

.field public р:Lׅ/sm0;

.field public final с:[I


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/do1;->B:I

    .line 6
    .line 7
    new-instance v1, Lׅ/oy;

    .line 8
    .line 9
    const-class v2, Lׅ/zn1;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const/16 v4, 0x10

    .line 13
    .line 14
    invoke-direct {v1, v3, v4, v2}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lׅ/do1;->О:Lׅ/oy;

    .line 18
    .line 19
    new-instance v1, Lׅ/oy;

    .line 20
    .line 21
    const-class v2, Lׅ/ex1;

    .line 22
    .line 23
    invoke-direct {v1, v3, v4, v2}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lׅ/do1;->O:Lׅ/oy;

    .line 27
    .line 28
    iput-object p1, p0, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 29
    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v1, Lׅ/wa1;->t0:[I

    .line 37
    .line 38
    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, v0, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    iput-boolean p2, p0, Lׅ/do1;->b:Z

    .line 47
    .line 48
    const/4 v1, 0x2

    .line 49
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput-boolean v0, p0, Lׅ/do1;->e:Z

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 56
    .line 57
    .line 58
    move v0, p2

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iput-boolean v0, p0, Lׅ/do1;->b:Z

    .line 61
    .line 62
    :goto_0
    if-eqz v0, :cond_1

    .line 63
    .line 64
    const/4 p1, 0x4

    .line 65
    new-array p1, p1, [I

    .line 66
    .line 67
    iput-object p1, p0, Lׅ/do1;->с:[I

    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public static C(ILandroid/view/ViewGroup;Lׅ/oy;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_4

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast v3, Lׅ/zn1;

    .line 19
    .line 20
    iget v4, v3, Lׅ/zn1;->A:I

    .line 21
    .line 22
    const/high16 v5, 0x1000000

    .line 23
    .line 24
    and-int/2addr v4, v5

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    invoke-virtual {p2, v3}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 31
    .line 32
    if-eqz v3, :cond_3

    .line 33
    .line 34
    instance-of v3, v2, Lׅ/on1;

    .line 35
    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    instance-of v3, v2, Lׅ/l01;

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    check-cast v2, Landroid/view/ViewGroup;

    .line 44
    .line 45
    invoke-static {p0, v2, p2}, Lׅ/do1;->C(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move-object v3, v2

    .line 50
    check-cast v3, Lׅ/l01;

    .line 51
    .line 52
    invoke-interface {v3}, Lׅ/l01;->W()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_3

    .line 57
    .line 58
    check-cast v2, Landroid/view/ViewGroup;

    .line 59
    .line 60
    invoke-static {p0, v2, p2}, Lׅ/do1;->C(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    return-void
.end method

.method public static K(Lׅ/zn1;Landroid/view/View;Lׅ/zn1;)Lׅ/zn1;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/zn1;->о:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_11

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    move-object p2, p1

    .line 14
    check-cast p2, Lׅ/zn1;

    .line 15
    .line 16
    :goto_0
    if-eqz p2, :cond_10

    .line 17
    .line 18
    iget p1, p2, Lׅ/zn1;->A:I

    .line 19
    .line 20
    iget v0, p0, Lׅ/zn1;->A:I

    .line 21
    .line 22
    and-int/lit16 v1, v0, 0x100

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    and-int/lit16 v1, p1, 0x100

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget v1, p2, Lׅ/zn1;->K:F

    .line 31
    .line 32
    iput v1, p0, Lׅ/zn1;->K:F

    .line 33
    .line 34
    or-int/lit16 v0, v0, 0x100

    .line 35
    .line 36
    :cond_1
    and-int/lit16 v1, v0, 0x200

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    and-int/lit16 v1, p1, 0x200

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    and-int/lit8 v1, p1, 0x7

    .line 45
    .line 46
    and-int/lit8 v0, v0, -0x8

    .line 47
    .line 48
    or-int/2addr v0, v1

    .line 49
    or-int/lit16 v0, v0, 0x200

    .line 50
    .line 51
    iget v1, p2, Lׅ/zn1;->B:F

    .line 52
    .line 53
    iput v1, p0, Lׅ/zn1;->B:F

    .line 54
    .line 55
    :cond_2
    and-int/lit16 v1, v0, 0x400

    .line 56
    .line 57
    if-nez v1, :cond_3

    .line 58
    .line 59
    and-int/lit16 v1, p1, 0x400

    .line 60
    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    iget v1, p2, Lׅ/zn1;->Р:F

    .line 64
    .line 65
    iput v1, p0, Lׅ/zn1;->Р:F

    .line 66
    .line 67
    or-int/lit16 v0, v0, 0x400

    .line 68
    .line 69
    :cond_3
    and-int/lit16 v1, v0, 0x800

    .line 70
    .line 71
    if-nez v1, :cond_4

    .line 72
    .line 73
    and-int/lit16 v1, p1, 0x800

    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    iget-object v1, p2, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 78
    .line 79
    iput-object v1, p0, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 80
    .line 81
    or-int/lit16 v0, v0, 0x800

    .line 82
    .line 83
    :cond_4
    and-int/lit16 v1, v0, 0x1000

    .line 84
    .line 85
    if-nez v1, :cond_5

    .line 86
    .line 87
    and-int/lit16 v1, p1, 0x1000

    .line 88
    .line 89
    if-eqz v1, :cond_5

    .line 90
    .line 91
    const v1, -0x1000001

    .line 92
    .line 93
    .line 94
    and-int/2addr v0, v1

    .line 95
    const/high16 v1, 0x1000000

    .line 96
    .line 97
    and-int/2addr v1, p1

    .line 98
    or-int/2addr v0, v1

    .line 99
    or-int/lit16 v0, v0, 0x1000

    .line 100
    .line 101
    :cond_5
    const/high16 v1, 0x2000000

    .line 102
    .line 103
    and-int v2, v0, v1

    .line 104
    .line 105
    if-eqz v2, :cond_6

    .line 106
    .line 107
    and-int/2addr v1, p1

    .line 108
    if-nez v1, :cond_6

    .line 109
    .line 110
    const v1, -0x2000001

    .line 111
    .line 112
    .line 113
    and-int/2addr v0, v1

    .line 114
    iget v1, p2, Lׅ/zn1;->X:I

    .line 115
    .line 116
    iput v1, p0, Lׅ/zn1;->X:I

    .line 117
    .line 118
    :cond_6
    iget-object v1, p2, Lׅ/zn1;->С:Lׅ/zn1;

    .line 119
    .line 120
    const/4 v2, 0x0

    .line 121
    const/4 v3, 0x1

    .line 122
    if-ne v1, p2, :cond_7

    .line 123
    .line 124
    const/4 v1, 0x1

    .line 125
    goto :goto_1

    .line 126
    :cond_7
    const/4 v1, 0x0

    .line 127
    :goto_1
    iget-object v4, p0, Lׅ/zn1;->С:Lׅ/zn1;

    .line 128
    .line 129
    if-ne p0, v4, :cond_8

    .line 130
    .line 131
    const/4 v2, 0x1

    .line 132
    :cond_8
    if-eqz v1, :cond_9

    .line 133
    .line 134
    if-eqz v2, :cond_a

    .line 135
    .line 136
    :cond_9
    and-int/lit16 v1, v0, 0x2000

    .line 137
    .line 138
    if-nez v1, :cond_c

    .line 139
    .line 140
    and-int/lit16 v1, p1, 0x2000

    .line 141
    .line 142
    if-eqz v1, :cond_c

    .line 143
    .line 144
    :cond_a
    and-int/lit16 v1, v0, 0x2000

    .line 145
    .line 146
    if-nez v1, :cond_b

    .line 147
    .line 148
    const v1, -0x4000001

    .line 149
    .line 150
    .line 151
    and-int/2addr v0, v1

    .line 152
    const/high16 v1, 0x4000000

    .line 153
    .line 154
    and-int v3, p1, v1

    .line 155
    .line 156
    or-int/2addr v0, v3

    .line 157
    if-nez v2, :cond_b

    .line 158
    .line 159
    or-int/2addr v0, v1

    .line 160
    :cond_b
    or-int/lit16 v0, v0, 0x2000

    .line 161
    .line 162
    iget-object v1, p2, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 163
    .line 164
    iput-object v1, p0, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 165
    .line 166
    :cond_c
    and-int/lit16 v1, v0, 0x4000

    .line 167
    .line 168
    if-nez v1, :cond_d

    .line 169
    .line 170
    and-int/lit16 v1, p1, 0x4000

    .line 171
    .line 172
    if-eqz v1, :cond_d

    .line 173
    .line 174
    const v1, -0x8000001

    .line 175
    .line 176
    .line 177
    and-int/2addr v0, v1

    .line 178
    const/high16 v1, 0x8000000

    .line 179
    .line 180
    and-int/2addr v1, p1

    .line 181
    or-int/2addr v0, v1

    .line 182
    or-int/lit16 v0, v0, 0x4000

    .line 183
    .line 184
    :cond_d
    const v1, 0x8000

    .line 185
    .line 186
    .line 187
    and-int v2, v0, v1

    .line 188
    .line 189
    if-nez v2, :cond_e

    .line 190
    .line 191
    and-int v2, p1, v1

    .line 192
    .line 193
    if-eqz v2, :cond_e

    .line 194
    .line 195
    iget v2, p2, Lׅ/zn1;->C:F

    .line 196
    .line 197
    iput v2, p0, Lׅ/zn1;->C:F

    .line 198
    .line 199
    or-int/2addr v0, v1

    .line 200
    :cond_e
    and-int/lit8 v1, v0, 0x40

    .line 201
    .line 202
    if-nez v1, :cond_f

    .line 203
    .line 204
    and-int/lit8 v1, p1, 0x40

    .line 205
    .line 206
    if-eqz v1, :cond_f

    .line 207
    .line 208
    const v1, -0x10000001

    .line 209
    .line 210
    .line 211
    and-int/2addr v0, v1

    .line 212
    const/high16 v1, 0x10000000

    .line 213
    .line 214
    and-int/2addr v1, p1

    .line 215
    or-int/2addr v0, v1

    .line 216
    const v1, -0x20000001

    .line 217
    .line 218
    .line 219
    and-int/2addr v0, v1

    .line 220
    const/high16 v1, 0x20000000

    .line 221
    .line 222
    and-int/2addr p1, v1

    .line 223
    or-int/2addr p1, v0

    .line 224
    or-int/lit8 v0, p1, 0x40

    .line 225
    .line 226
    :cond_f
    iput v0, p0, Lׅ/zn1;->A:I

    .line 227
    .line 228
    :cond_10
    return-object p2

    .line 229
    :cond_11
    const/4 p0, 0x0

    .line 230
    return-object p0
.end method

.method public static P(ZLׅ/ex1;)V
    .locals 11

    .line 1
    iget-object v0, p1, Lׅ/ex1;->B:Landroid/view/View;

    .line 2
    .line 3
    iget v1, p1, Lׅ/ex1;->A:I

    .line 4
    .line 5
    const v2, 0xff000

    .line 6
    .line 7
    .line 8
    and-int v3, v1, v2

    .line 9
    .line 10
    iget-object v4, p1, Lׅ/ex1;->b:Lׅ/ex1;

    .line 11
    .line 12
    const/high16 v5, 0x10000

    .line 13
    .line 14
    const v6, 0x8000

    .line 15
    .line 16
    .line 17
    const/high16 v7, 0x80000

    .line 18
    .line 19
    const/high16 v8, 0x40000

    .line 20
    .line 21
    const/high16 v9, 0x20000

    .line 22
    .line 23
    if-eq v4, p1, :cond_8

    .line 24
    .line 25
    iget v10, v4, Lׅ/ex1;->A:I

    .line 26
    .line 27
    and-int/2addr v2, v10

    .line 28
    not-int v2, v2

    .line 29
    and-int/2addr v2, v3

    .line 30
    and-int/lit16 v10, v2, 0x1000

    .line 31
    .line 32
    if-eqz v10, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    iput v10, v4, Lׅ/ex1;->X:F

    .line 39
    .line 40
    :cond_0
    and-int/lit16 v10, v2, 0x2000

    .line 41
    .line 42
    if-eqz v10, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    iput v10, v4, Lׅ/ex1;->x:F

    .line 49
    .line 50
    :cond_1
    and-int/lit16 v10, v2, 0x4000

    .line 51
    .line 52
    if-eqz v10, :cond_2

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/view/View;->getScaleY()F

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    iput v10, v4, Lׅ/ex1;->y:F

    .line 59
    .line 60
    :cond_2
    and-int v10, v2, v9

    .line 61
    .line 62
    if-eqz v10, :cond_3

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/view/View;->getRotation()F

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    iput v10, v4, Lׅ/ex1;->P:F

    .line 69
    .line 70
    :cond_3
    and-int v10, v2, v8

    .line 71
    .line 72
    if-eqz v10, :cond_4

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/view/View;->getRotationX()F

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    iput v10, v4, Lׅ/ex1;->р:F

    .line 79
    .line 80
    :cond_4
    and-int v10, v2, v7

    .line 81
    .line 82
    if-eqz v10, :cond_5

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/view/View;->getRotationY()F

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    iput v10, v4, Lׅ/ex1;->p:F

    .line 89
    .line 90
    :cond_5
    and-int v10, v2, v6

    .line 91
    .line 92
    if-eqz v10, :cond_6

    .line 93
    .line 94
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    iput v10, v4, Lׅ/ex1;->K:F

    .line 99
    .line 100
    :cond_6
    and-int/2addr v2, v5

    .line 101
    if-eqz v2, :cond_7

    .line 102
    .line 103
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    iput v2, v4, Lׅ/ex1;->H:F

    .line 108
    .line 109
    :cond_7
    iget v2, v4, Lׅ/ex1;->A:I

    .line 110
    .line 111
    or-int/2addr v2, v3

    .line 112
    iput v2, v4, Lׅ/ex1;->A:I

    .line 113
    .line 114
    :cond_8
    if-eqz p0, :cond_10

    .line 115
    .line 116
    and-int/lit16 p0, v1, 0x1000

    .line 117
    .line 118
    if-eqz p0, :cond_9

    .line 119
    .line 120
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    iput p0, p1, Lׅ/ex1;->О:F

    .line 125
    .line 126
    :cond_9
    and-int/lit16 p0, v1, 0x2000

    .line 127
    .line 128
    if-eqz p0, :cond_a

    .line 129
    .line 130
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    iput p0, p1, Lׅ/ex1;->O:F

    .line 135
    .line 136
    :cond_a
    and-int/lit16 p0, v1, 0x4000

    .line 137
    .line 138
    if-eqz p0, :cond_b

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/view/View;->getScaleY()F

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    iput p0, p1, Lׅ/ex1;->о:F

    .line 145
    .line 146
    :cond_b
    and-int p0, v1, v9

    .line 147
    .line 148
    if-eqz p0, :cond_c

    .line 149
    .line 150
    invoke-virtual {v0}, Landroid/view/View;->getRotation()F

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    iput p0, p1, Lׅ/ex1;->С:F

    .line 155
    .line 156
    :cond_c
    and-int p0, v1, v8

    .line 157
    .line 158
    if-eqz p0, :cond_d

    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/view/View;->getRotationX()F

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    iput p0, p1, Lׅ/ex1;->c:F

    .line 165
    .line 166
    :cond_d
    and-int p0, v1, v7

    .line 167
    .line 168
    if-eqz p0, :cond_e

    .line 169
    .line 170
    invoke-virtual {v0}, Landroid/view/View;->getRotationY()F

    .line 171
    .line 172
    .line 173
    move-result p0

    .line 174
    iput p0, p1, Lׅ/ex1;->с:F

    .line 175
    .line 176
    :cond_e
    and-int p0, v1, v6

    .line 177
    .line 178
    if-eqz p0, :cond_f

    .line 179
    .line 180
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    iput p0, p1, Lׅ/ex1;->o:F

    .line 185
    .line 186
    :cond_f
    and-int p0, v1, v5

    .line 187
    .line 188
    if-eqz p0, :cond_10

    .line 189
    .line 190
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    iput p0, p1, Lׅ/ex1;->C:F

    .line 195
    .line 196
    :cond_10
    const p0, 0x7f0d0135

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    check-cast p0, Lׅ/co1;

    .line 204
    .line 205
    if-eqz p0, :cond_11

    .line 206
    .line 207
    iput-object p1, p0, Lׅ/co1;->В:Lׅ/ex1;

    .line 208
    .line 209
    iput-object p0, p1, Lׅ/ex1;->d:Lׅ/co1;

    .line 210
    .line 211
    :cond_11
    return-void
.end method

.method public static c(Landroid/view/View;Z)Lׅ/zn1;
    .locals 2

    .line 1
    new-instance v0, Lׅ/zn1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lׅ/zn1;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iput v1, v0, Lׅ/zn1;->X:I

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iput-object v1, v0, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iput v1, v0, Lׅ/zn1;->K:F

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getScaleX()F

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iput v1, v0, Lׅ/zn1;->Р:F

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getElevation()F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iput v1, v0, Lׅ/zn1;->C:F

    .line 35
    .line 36
    const v1, 0x8f01

    .line 37
    .line 38
    .line 39
    iput v1, v0, Lׅ/zn1;->A:I

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    invoke-static {p0}, Lׅ/do1;->h(Landroid/view/View;)Lׅ/co1;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iput-object v0, p0, Lׅ/co1;->B:Lׅ/zn1;

    .line 48
    .line 49
    iput-object p0, v0, Lׅ/zn1;->c:Lׅ/co1;

    .line 50
    .line 51
    :cond_0
    return-object v0
.end method

.method public static e(Landroid/view/ViewGroup;II)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, " parent="

    .line 6
    .line 7
    const-string v2, "SceneViewGroupHelper"

    .line 8
    .line 9
    if-lez v0, :cond_4

    .line 10
    .line 11
    const/4 v3, -0x1

    .line 12
    if-ne p2, v3, :cond_0

    .line 13
    .line 14
    add-int/lit8 v0, v0, -0x1

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 22
    .line 23
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    :goto_0
    if-ne p1, v3, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-ne v0, p1, :cond_2

    .line 35
    .line 36
    :goto_1
    return-object p2

    .line 37
    :cond_2
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    return-object p2

    .line 44
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v3, "failed to attach SceneParams - view is null for forId="

    .line 47
    .line 48
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    return-object p2

    .line 76
    :cond_4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v0, "failed to attach SceneParams - no views, forId="

    .line 79
    .line 80
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    goto :goto_2

    .line 94
    :cond_5
    const/4 p1, 0x0

    .line 95
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :goto_2
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-static {v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    const/4 p0, 0x0

    .line 116
    return-object p0
.end method

.method public static h(Landroid/view/View;)Lׅ/co1;
    .locals 2

    .line 1
    const v0, 0x7f0d0135

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Lׅ/co1;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lׅ/co1;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v1
.end method

.method public static i(Lׅ/zn1;)F
    .locals 1

    .line 1
    iget-object p0, p0, Lׅ/zn1;->c:Lׅ/co1;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lׅ/co1;->В:Lׅ/ex1;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lׅ/ex1;->A:I

    .line 10
    .line 11
    and-int/lit16 v0, v0, 0x1000

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget p0, p0, Lׅ/ex1;->X:F

    .line 16
    .line 17
    return p0

    .line 18
    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 19
    .line 20
    return p0
.end method

.method public static k(Lׅ/bo1;I)Lׅ/ex1;
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lׅ/bo1;->А:Lׅ/ex1;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    move-object v2, v1

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget v3, p0, Lׅ/bo1;->B:I

    .line 11
    .line 12
    if-ge v0, v3, :cond_3

    .line 13
    .line 14
    iget-object v3, p0, Lׅ/bo1;->В:[Lׅ/ex1;

    .line 15
    .line 16
    aget-object v3, v3, v0

    .line 17
    .line 18
    iget v4, v3, Lׅ/ex1;->e:I

    .line 19
    .line 20
    if-ne v4, p1, :cond_1

    .line 21
    .line 22
    return-object v3

    .line 23
    :cond_1
    and-int/2addr v4, p1

    .line 24
    if-le v4, v1, :cond_2

    .line 25
    .line 26
    move-object v2, v3

    .line 27
    move v1, v4

    .line 28
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_3
    return-object v2
.end method

.method public static m(Landroid/view/View;IIIIZ)V
    .locals 10

    .line 1
    if-nez p5, :cond_4

    .line 2
    .line 3
    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v0, 0x16

    .line 6
    .line 7
    if-lt p5, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/view/View;->setLeftTopRightBottom(IIII)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object v0, Lׅ/do1;->j:Ljava/lang/reflect/Method;

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    const/4 v2, 0x2

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x4

    .line 19
    const/4 v5, 0x1

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    const-string v0, "setLeftTopRightBottom"

    .line 23
    .line 24
    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 25
    .line 26
    const/16 v7, 0x1d

    .line 27
    .line 28
    const-class v8, Landroid/view/View;

    .line 29
    .line 30
    if-ge p5, v7, :cond_1

    .line 31
    .line 32
    :try_start_0
    const-string p5, "setFrame"

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception p5

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object p5, v0

    .line 38
    :goto_0
    new-array v9, v4, [Ljava/lang/Class;

    .line 39
    .line 40
    aput-object v6, v9, v3

    .line 41
    .line 42
    aput-object v6, v9, v5

    .line 43
    .line 44
    aput-object v6, v9, v2

    .line 45
    .line 46
    aput-object v6, v9, v1

    .line 47
    .line 48
    invoke-virtual {v8, p5, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 49
    .line 50
    .line 51
    move-result-object p5

    .line 52
    sput-object p5, Lׅ/do1;->j:Ljava/lang/reflect/Method;

    .line 53
    .line 54
    invoke-virtual {p5, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    move-object v0, p5

    .line 58
    goto :goto_2

    .line 59
    :goto_1
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 60
    .line 61
    if-ge v9, v7, :cond_2

    .line 62
    .line 63
    :try_start_1
    new-array p5, v4, [Ljava/lang/Class;

    .line 64
    .line 65
    aput-object v6, p5, v3

    .line 66
    .line 67
    aput-object v6, p5, v5

    .line 68
    .line 69
    aput-object v6, p5, v2

    .line 70
    .line 71
    aput-object v6, p5, v1

    .line 72
    .line 73
    invoke-virtual {v8, v0, p5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lׅ/do1;->j:Ljava/lang/reflect/Method;

    .line 78
    .line 79
    invoke-virtual {v0, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :catch_1
    move-exception p0

    .line 84
    new-instance p1, Ljava/lang/RuntimeException;

    .line 85
    .line 86
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    throw p1

    .line 90
    :cond_2
    new-instance p0, Ljava/lang/RuntimeException;

    .line 91
    .line 92
    invoke-direct {p0, p5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    throw p0

    .line 96
    :cond_3
    :goto_2
    :try_start_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object p4

    .line 112
    new-array p5, v4, [Ljava/lang/Object;

    .line 113
    .line 114
    aput-object p1, p5, v3

    .line 115
    .line 116
    aput-object p2, p5, v5

    .line 117
    .line 118
    aput-object p3, p5, v2

    .line 119
    .line 120
    aput-object p4, p5, v1

    .line 121
    .line 122
    invoke-virtual {v0, p0, p5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :catch_2
    move-exception p0

    .line 127
    new-instance p1, Ljava/lang/RuntimeException;

    .line 128
    .line 129
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    throw p1

    .line 133
    :cond_4
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/view/View;->layout(IIII)V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public static n(Lׅ/oy;I)V
    .locals 3

    .line 1
    iget-object p0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, [Lׅ/zn1;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-ge v0, p1, :cond_1

    .line 7
    .line 8
    aget-object v1, p0, v0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v2, v1, Lׅ/zn1;->c:Lׅ/co1;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iput-object v1, v2, Lׅ/co1;->B:Lׅ/zn1;

    .line 17
    .line 18
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method

.method public static o(ILandroid/view/ViewGroup;Lׅ/oy;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_5

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const v3, 0x7f0d0134

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    check-cast v3, Lׅ/bo1;

    .line 22
    .line 23
    invoke-static {v3, p0}, Lׅ/do1;->k(Lׅ/bo1;I)Lׅ/ex1;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-virtual {p2, v3}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const v3, 0x7f0d0135

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lׅ/co1;

    .line 41
    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    iget-object v3, v3, Lׅ/co1;->В:Lׅ/ex1;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    iget v4, v3, Lׅ/ex1;->e:I

    .line 49
    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    iget-object v3, v3, Lׅ/ex1;->b:Lׅ/ex1;

    .line 53
    .line 54
    invoke-virtual {p2, v3}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_1
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 58
    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    instance-of v3, v2, Lׅ/on1;

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    instance-of v3, v2, Lׅ/l01;

    .line 67
    .line 68
    if-nez v3, :cond_3

    .line 69
    .line 70
    check-cast v2, Landroid/view/ViewGroup;

    .line 71
    .line 72
    invoke-static {p0, v2, p2}, Lׅ/do1;->o(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move-object v3, v2

    .line 77
    check-cast v3, Lׅ/l01;

    .line 78
    .line 79
    invoke-interface {v3}, Lׅ/l01;->W()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_4

    .line 84
    .line 85
    check-cast v2, Landroid/view/ViewGroup;

    .line 86
    .line 87
    invoke-static {p0, v2, p2}, Lׅ/do1;->o(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    return-void
.end method

.method public static А(Lׅ/zn1;IIZLandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/zn1;->O:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq p1, v1, :cond_11

    .line 5
    .line 6
    if-nez p4, :cond_3

    .line 7
    .line 8
    iget v2, p0, Lׅ/zn1;->A:I

    .line 9
    .line 10
    and-int/lit16 v2, v2, 0x800

    .line 11
    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroid/view/ViewGroup;

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    new-instance p1, Ljava/lang/RuntimeException;

    .line 23
    .line 24
    new-instance p2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string p3, "no parent for tag="

    .line 27
    .line 28
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string p0, " captured.view="

    .line 35
    .line 36
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p0, " "

    .line 43
    .line 44
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    if-eqz p5, :cond_0

    .line 48
    .line 49
    invoke-interface {p5}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const-string p0, "no attrs"

    .line 55
    .line 56
    :goto_0
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_1
    instance-of v4, v2, Lׅ/n90;

    .line 68
    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    check-cast v2, Lׅ/n90;

    .line 72
    .line 73
    check-cast v2, Lcom/auris/widget/base/FastLayout;

    .line 74
    .line 75
    new-instance v4, Lׅ/r40;

    .line 76
    .line 77
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-direct {v4, v2, p5, p6, p7}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 82
    .line 83
    .line 84
    move-object v2, v4

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-virtual {v2, p5}, Landroid/view/ViewGroup;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    move-object v2, p4

    .line 92
    :goto_1
    if-nez p2, :cond_4

    .line 93
    .line 94
    const p2, 0x7f0d0133

    .line 95
    .line 96
    .line 97
    :cond_4
    if-nez p1, :cond_5

    .line 98
    .line 99
    move p1, p2

    .line 100
    :cond_5
    if-eqz v2, :cond_6

    .line 101
    .line 102
    iput-object v2, p0, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 103
    .line 104
    :cond_6
    if-eq p2, p1, :cond_8

    .line 105
    .line 106
    invoke-virtual {v0, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Lׅ/zn1;

    .line 111
    .line 112
    invoke-virtual {v0, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    if-nez v1, :cond_7

    .line 116
    .line 117
    invoke-static {v0, p3}, Lׅ/do1;->c(Landroid/view/View;Z)Lׅ/zn1;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, p2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_7
    iput-object v1, p0, Lׅ/zn1;->С:Lׅ/zn1;

    .line 125
    .line 126
    invoke-static {p0, v0, v1}, Lׅ/do1;->K(Lׅ/zn1;Landroid/view/View;Lׅ/zn1;)Lׅ/zn1;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    move-object v7, v1

    .line 131
    move-object v1, p0

    .line 132
    move-object p0, v7

    .line 133
    :goto_2
    move-object v7, v2

    .line 134
    goto :goto_5

    .line 135
    :cond_8
    invoke-virtual {v0, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Lׅ/zn1;

    .line 140
    .line 141
    iget v4, p0, Lׅ/zn1;->A:I

    .line 142
    .line 143
    and-int/lit16 v7, v4, 0x200

    .line 144
    .line 145
    if-eqz v7, :cond_9

    .line 146
    .line 147
    const/high16 v7, -0x80000000

    .line 148
    .line 149
    or-int/2addr v4, v7

    .line 150
    iput v4, p0, Lׅ/zn1;->A:I

    .line 151
    .line 152
    :cond_9
    if-eqz v2, :cond_a

    .line 153
    .line 154
    invoke-static {p0, v0, v2}, Lׅ/do1;->K(Lׅ/zn1;Landroid/view/View;Lׅ/zn1;)Lׅ/zn1;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    iget v4, p0, Lׅ/zn1;->A:I

    .line 159
    .line 160
    iput v4, v2, Lׅ/zn1;->A:I

    .line 161
    .line 162
    iget v4, p0, Lׅ/zn1;->X:I

    .line 163
    .line 164
    iput v4, v2, Lׅ/zn1;->X:I

    .line 165
    .line 166
    iget v4, p0, Lׅ/zn1;->K:F

    .line 167
    .line 168
    iput v4, v2, Lׅ/zn1;->K:F

    .line 169
    .line 170
    iget v4, p0, Lׅ/zn1;->Р:F

    .line 171
    .line 172
    iput v4, v2, Lׅ/zn1;->Р:F

    .line 173
    .line 174
    iget v4, p0, Lׅ/zn1;->B:F

    .line 175
    .line 176
    iput v4, v2, Lׅ/zn1;->B:F

    .line 177
    .line 178
    iget-object v4, p0, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 179
    .line 180
    iput-object v4, v2, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 181
    .line 182
    iget v4, p0, Lׅ/zn1;->о:I

    .line 183
    .line 184
    iput v4, v2, Lׅ/zn1;->о:I

    .line 185
    .line 186
    iget p0, p0, Lׅ/zn1;->C:F

    .line 187
    .line 188
    iput p0, v2, Lׅ/zn1;->C:F

    .line 189
    .line 190
    move-object p0, v2

    .line 191
    :goto_3
    move-object v2, v1

    .line 192
    goto :goto_4

    .line 193
    :cond_a
    invoke-virtual {v0, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    if-eqz p3, :cond_b

    .line 197
    .line 198
    invoke-static {v0}, Lׅ/do1;->h(Landroid/view/View;)Lׅ/co1;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    iput-object p0, v2, Lׅ/co1;->B:Lׅ/zn1;

    .line 203
    .line 204
    iput-object v2, p0, Lׅ/zn1;->c:Lׅ/co1;

    .line 205
    .line 206
    :cond_b
    iget v2, p0, Lׅ/zn1;->о:I

    .line 207
    .line 208
    const/4 v4, 0x0

    .line 209
    if-eq v2, v1, :cond_d

    .line 210
    .line 211
    if-nez v2, :cond_c

    .line 212
    .line 213
    invoke-static {v0, p3}, Lׅ/do1;->c(Landroid/view/View;Z)Lׅ/zn1;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    :cond_c
    invoke-static {p0, v0, v4}, Lׅ/do1;->K(Lׅ/zn1;Landroid/view/View;Lׅ/zn1;)Lׅ/zn1;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    goto :goto_3

    .line 222
    :cond_d
    move-object v2, v4

    .line 223
    :goto_4
    iput-object p0, p0, Lׅ/zn1;->С:Lׅ/zn1;

    .line 224
    .line 225
    if-eqz p3, :cond_e

    .line 226
    .line 227
    invoke-static {v0}, Lׅ/do1;->h(Landroid/view/View;)Lׅ/co1;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    iput-object v1, p0, Lׅ/zn1;->c:Lׅ/co1;

    .line 232
    .line 233
    iput-object p0, v1, Lׅ/co1;->B:Lׅ/zn1;

    .line 234
    .line 235
    :cond_e
    move-object v1, p0

    .line 236
    goto :goto_2

    .line 237
    :goto_5
    if-eqz p3, :cond_f

    .line 238
    .line 239
    iget-object p0, p0, Lׅ/zn1;->c:Lׅ/co1;

    .line 240
    .line 241
    iput-object p0, v1, Lׅ/zn1;->c:Lׅ/co1;

    .line 242
    .line 243
    :cond_f
    iget p0, v1, Lׅ/zn1;->A:I

    .line 244
    .line 245
    const/high16 p3, 0x4000000

    .line 246
    .line 247
    and-int/2addr p0, p3

    .line 248
    if-eqz p0, :cond_10

    .line 249
    .line 250
    instance-of p0, v0, Lׅ/rn1;

    .line 251
    .line 252
    if-eqz p0, :cond_10

    .line 253
    .line 254
    check-cast v0, Lׅ/rn1;

    .line 255
    .line 256
    move v2, p1

    .line 257
    move v6, p2

    .line 258
    move-object v3, p5

    .line 259
    move v4, p6

    .line 260
    move v5, p7

    .line 261
    invoke-interface/range {v0 .. v7}, Lׅ/rn1;->k0(Lׅ/zn1;ILandroid/util/AttributeSet;IIILׅ/zn1;)V

    .line 262
    .line 263
    .line 264
    :cond_10
    return-void

    .line 265
    :cond_11
    new-instance p0, Ljava/lang/RuntimeException;

    .line 266
    .line 267
    const-string p1, "Bad/missing SceneParams scene=0"

    .line 268
    .line 269
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw p0
.end method

.method public static С(Lׅ/oy;I)V
    .locals 5

    .line 1
    iget-object p0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, [Lׅ/zn1;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-ge v0, p1, :cond_3

    .line 7
    .line 8
    aget-object v1, p0, v0

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/zn1;->O:Landroid/view/View;

    .line 11
    .line 12
    iget-object v3, v1, Lׅ/zn1;->С:Lׅ/zn1;

    .line 13
    .line 14
    iget-object v4, v3, Lׅ/zn1;->O:Landroid/view/View;

    .line 15
    .line 16
    if-ne v4, v2, :cond_2

    .line 17
    .line 18
    iget v2, v3, Lׅ/zn1;->A:I

    .line 19
    .line 20
    const/high16 v4, -0x80000000

    .line 21
    .line 22
    and-int/2addr v4, v2

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    and-int/lit8 v2, v2, -0x8

    .line 26
    .line 27
    iget v4, v1, Lׅ/zn1;->A:I

    .line 28
    .line 29
    and-int/lit8 v4, v4, 0x7

    .line 30
    .line 31
    or-int/2addr v2, v4

    .line 32
    iget v4, v1, Lׅ/zn1;->B:F

    .line 33
    .line 34
    iput v4, v3, Lׅ/zn1;->B:F

    .line 35
    .line 36
    :cond_0
    and-int/lit16 v4, v2, 0x2000

    .line 37
    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    const v4, -0x4000001

    .line 41
    .line 42
    .line 43
    and-int/2addr v2, v4

    .line 44
    iget v1, v1, Lׅ/zn1;->A:I

    .line 45
    .line 46
    const/high16 v4, 0x4000000

    .line 47
    .line 48
    and-int/2addr v1, v4

    .line 49
    or-int/2addr v2, v1

    .line 50
    :cond_1
    iput v2, v3, Lׅ/zn1;->A:I

    .line 51
    .line 52
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    return-void
.end method


# virtual methods
.method public final A(Lׅ/ex1;[I)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, v0}, Lׅ/do1;->s([IZ)I

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    if-eqz p2, :cond_2

    .line 7
    .line 8
    iget-object v1, p1, Lׅ/ex1;->B:Landroid/view/View;

    .line 9
    .line 10
    iput p2, p1, Lׅ/ex1;->e:I

    .line 11
    .line 12
    const p2, 0x7f0d0134

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lׅ/bo1;

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    new-instance v2, Lׅ/ex1;

    .line 24
    .line 25
    invoke-direct {v2, v1}, Lׅ/ex1;-><init>(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    new-instance v3, Lׅ/bo1;

    .line 29
    .line 30
    invoke-direct {v3, v2}, Lׅ/bo1;-><init>(Lׅ/ex1;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p2, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v1}, Lׅ/do1;->h(Landroid/view/View;)Lׅ/co1;

    .line 37
    .line 38
    .line 39
    move-object p2, v2

    .line 40
    move-object v2, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object p2, v2, Lׅ/bo1;->А:Lׅ/ex1;

    .line 43
    .line 44
    :goto_0
    iget v1, v2, Lׅ/bo1;->B:I

    .line 45
    .line 46
    iget-object v3, v2, Lׅ/bo1;->В:[Lׅ/ex1;

    .line 47
    .line 48
    array-length v4, v3

    .line 49
    if-ne v1, v4, :cond_1

    .line 50
    .line 51
    array-length v1, v3

    .line 52
    mul-int/lit8 v1, v1, 0x2

    .line 53
    .line 54
    new-array v1, v1, [Lׅ/ex1;

    .line 55
    .line 56
    array-length v4, v3

    .line 57
    invoke-static {v3, v0, v1, v0, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 58
    .line 59
    .line 60
    iput-object v1, v2, Lׅ/bo1;->В:[Lׅ/ex1;

    .line 61
    .line 62
    :cond_1
    iget-object v0, v2, Lׅ/bo1;->В:[Lׅ/ex1;

    .line 63
    .line 64
    iget v1, v2, Lׅ/bo1;->B:I

    .line 65
    .line 66
    aput-object p1, v0, v1

    .line 67
    .line 68
    add-int/lit8 v1, v1, 0x1

    .line 69
    .line 70
    iput v1, v2, Lׅ/bo1;->B:I

    .line 71
    .line 72
    iput-object p2, p1, Lׅ/ex1;->b:Lׅ/ex1;

    .line 73
    .line 74
    const/4 p2, 0x0

    .line 75
    iput-object p2, p1, Lׅ/ex1;->f:[I

    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 79
    .line 80
    new-instance v0, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v1, "Bad/missing stateAnims for SceneParams="

    .line 83
    .line 84
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p2
.end method

.method public final B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V
    .locals 8

    .line 1
    iget-boolean v3, p0, Lׅ/do1;->b:Z

    .line 2
    .line 3
    move-object v0, p1

    .line 4
    move v1, p2

    .line 5
    move v2, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move v6, p6

    .line 9
    move v7, p7

    .line 10
    invoke-static/range {v0 .. v7}, Lׅ/do1;->А(Lׅ/zn1;IIZLandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final H(ILׅ/oy;Z)V
    .locals 9

    .line 1
    iget v0, p2, Lׅ/oy;->A:I

    .line 2
    .line 3
    iget-object p2, p2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p2, [Lׅ/zn1;

    .line 6
    .line 7
    iget v1, p0, Lׅ/do1;->x:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v0, :cond_2

    .line 12
    .line 13
    aget-object v4, p2, v3

    .line 14
    .line 15
    if-eqz v4, :cond_1

    .line 16
    .line 17
    iget-object v5, v4, Lׅ/zn1;->O:Landroid/view/View;

    .line 18
    .line 19
    iget v6, v4, Lׅ/zn1;->A:I

    .line 20
    .line 21
    const/high16 v7, 0x20000

    .line 22
    .line 23
    and-int/2addr v7, v6

    .line 24
    if-eqz v7, :cond_0

    .line 25
    .line 26
    invoke-static {v4}, Lׅ/do1;->i(Lׅ/zn1;)F

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    iget v8, v4, Lׅ/zn1;->K:F

    .line 31
    .line 32
    mul-float v7, v7, v8

    .line 33
    .line 34
    invoke-virtual {v5, v7}, Landroid/view/View;->setAlpha(F)V

    .line 35
    .line 36
    .line 37
    iget v7, v4, Lׅ/zn1;->A:I

    .line 38
    .line 39
    const/high16 v8, 0x2000000

    .line 40
    .line 41
    and-int/2addr v7, v8

    .line 42
    if-nez v7, :cond_0

    .line 43
    .line 44
    iget v7, v4, Lׅ/zn1;->X:I

    .line 45
    .line 46
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    :cond_0
    const/high16 v7, 0x40000

    .line 50
    .line 51
    and-int/2addr v6, v7

    .line 52
    if-eqz v6, :cond_1

    .line 53
    .line 54
    iget v4, v4, Lׅ/zn1;->Р:F

    .line 55
    .line 56
    invoke-virtual {v5, v4}, Landroid/view/View;->setScaleX(F)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5, v4}, Landroid/view/View;->setScaleY(F)V

    .line 60
    .line 61
    .line 62
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    if-eqz p3, :cond_5

    .line 66
    .line 67
    iget-object p2, p0, Lׅ/do1;->р:Lׅ/sm0;

    .line 68
    .line 69
    if-eqz p2, :cond_5

    .line 70
    .line 71
    iget-object p3, p2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p3, [Lׅ/qn1;

    .line 74
    .line 75
    iget v0, p2, Lׅ/oy;->A:I

    .line 76
    .line 77
    :goto_1
    if-ge v2, v0, :cond_4

    .line 78
    .line 79
    aget-object v3, p3, v2

    .line 80
    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    const/4 v4, 0x1

    .line 84
    invoke-interface {v3, p0, v4, p1, v1}, Lׅ/qn1;->В(Lׅ/do1;ZII)V

    .line 85
    .line 86
    .line 87
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-virtual {p2}, Lׅ/sm0;->y()V

    .line 91
    .line 92
    .line 93
    :cond_5
    return-void
.end method

.method public final I(Landroid/view/View;Lׅ/aa1;Landroid/util/AttributeSet;I)V
    .locals 9

    .line 1
    instance-of p1, p2, Lׅ/zn1;

    .line 2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    move-object v1, p2

    .line 6
    check-cast v1, Lׅ/zn1;

    .line 7
    .line 8
    iget-object p1, v1, Lׅ/zn1;->a:[I

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    iput-object p2, v1, Lׅ/zn1;->a:[I

    .line 12
    .line 13
    if-eqz p1, :cond_4

    .line 14
    .line 15
    array-length p2, p1

    .line 16
    if-eqz p2, :cond_4

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    aget v2, p1, p2

    .line 20
    .line 21
    const/4 v8, -0x1

    .line 22
    aput v8, p1, p2

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    move-object v0, p0

    .line 28
    move-object v5, p3

    .line 29
    move v6, p4

    .line 30
    invoke-virtual/range {v0 .. v7}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 31
    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    :goto_0
    array-length p3, p1

    .line 35
    if-ge p2, p3, :cond_3

    .line 36
    .line 37
    aget p3, p1, p2

    .line 38
    .line 39
    if-eq p3, v8, :cond_3

    .line 40
    .line 41
    if-eq p3, v8, :cond_2

    .line 42
    .line 43
    iget-object p4, v1, Lׅ/zn1;->O:Landroid/view/View;

    .line 44
    .line 45
    const v2, 0x7f0d0133

    .line 46
    .line 47
    .line 48
    if-nez p3, :cond_0

    .line 49
    .line 50
    const p3, 0x7f0d0133

    .line 51
    .line 52
    .line 53
    :cond_0
    if-eq v2, p3, :cond_1

    .line 54
    .line 55
    invoke-virtual {p4, p3, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    aput v8, p1, p2

    .line 59
    .line 60
    add-int/lit8 p2, p2, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 64
    .line 65
    const-string p2, "Bad/missing SceneParams scene=0"

    .line 66
    .line 67
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :cond_3
    return-void

    .line 72
    :cond_4
    move-object v0, p0

    .line 73
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    invoke-virtual {v1}, Lׅ/zn1;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p1

    .line 83
    :cond_5
    move-object v0, p0

    .line 84
    instance-of p1, p2, Lׅ/ex1;

    .line 85
    .line 86
    if-eqz p1, :cond_6

    .line 87
    .line 88
    check-cast p2, Lׅ/ex1;

    .line 89
    .line 90
    iget-object p1, p2, Lׅ/ex1;->f:[I

    .line 91
    .line 92
    invoke-virtual {p0, p2, p1}, Lׅ/do1;->A(Lׅ/ex1;[I)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_6
    new-instance p1, Ljava/lang/RuntimeException;

    .line 97
    .line 98
    new-instance p3, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string p4, "bad child="

    .line 101
    .line 102
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p1
.end method

.method public final O(ZLׅ/oy;IZZZ)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/do1;->X:I

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v2, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, [Lׅ/zn1;

    .line 10
    .line 11
    move/from16 v4, p3

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    :goto_0
    if-ge v5, v4, :cond_1a

    .line 15
    .line 16
    aget-object v6, v2, v5

    .line 17
    .line 18
    iget-object v7, v6, Lׅ/zn1;->O:Landroid/view/View;

    .line 19
    .line 20
    iget-object v8, v6, Lׅ/zn1;->P:Landroid/graphics/Rect;

    .line 21
    .line 22
    iget v9, v6, Lׅ/zn1;->A:I

    .line 23
    .line 24
    const v10, -0x850001

    .line 25
    .line 26
    .line 27
    and-int/2addr v10, v9

    .line 28
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 29
    .line 30
    .line 31
    move-result v11

    .line 32
    iget v12, v6, Lׅ/zn1;->A:I

    .line 33
    .line 34
    const/high16 v13, 0x2000000

    .line 35
    .line 36
    and-int/2addr v12, v13

    .line 37
    if-nez v12, :cond_0

    .line 38
    .line 39
    iget v12, v6, Lׅ/zn1;->X:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iput v11, v6, Lׅ/zn1;->X:I

    .line 43
    .line 44
    move v12, v11

    .line 45
    :goto_1
    const/high16 v13, 0x10000000

    .line 46
    .line 47
    const/16 v14, 0x8

    .line 48
    .line 49
    if-ne v11, v14, :cond_4

    .line 50
    .line 51
    if-ne v12, v14, :cond_1

    .line 52
    .line 53
    and-int v15, v9, v13

    .line 54
    .line 55
    if-eqz v15, :cond_2

    .line 56
    .line 57
    :cond_1
    const/high16 v15, 0x20000000

    .line 58
    .line 59
    and-int/2addr v15, v9

    .line 60
    if-eqz v15, :cond_4

    .line 61
    .line 62
    :cond_2
    iput v11, v6, Lׅ/zn1;->x:I

    .line 63
    .line 64
    if-eqz p6, :cond_3

    .line 65
    .line 66
    const/4 v6, 0x0

    .line 67
    aput-object v6, v2, v5

    .line 68
    .line 69
    :cond_3
    move/from16 v8, p5

    .line 70
    .line 71
    goto/16 :goto_a

    .line 72
    .line 73
    :cond_4
    const/high16 v15, 0x8000000

    .line 74
    .line 75
    and-int v16, v9, v15

    .line 76
    .line 77
    if-nez v16, :cond_5

    .line 78
    .line 79
    const/16 v16, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    const/16 v16, 0x0

    .line 83
    .line 84
    :goto_2
    if-eqz p4, :cond_8

    .line 85
    .line 86
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    iput-object v3, v6, Lׅ/zn1;->О:Landroid/view/ViewGroup$LayoutParams;

    .line 91
    .line 92
    if-eq v11, v14, :cond_8

    .line 93
    .line 94
    invoke-virtual {v7}, Landroid/view/View;->isLaidOut()Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-nez v3, :cond_9

    .line 99
    .line 100
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-nez v3, :cond_9

    .line 105
    .line 106
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eqz v3, :cond_6

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_6
    if-eqz v16, :cond_9

    .line 114
    .line 115
    and-int v3, v9, v13

    .line 116
    .line 117
    if-eqz v3, :cond_7

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_7
    const/16 v11, 0x8

    .line 121
    .line 122
    :cond_8
    const/high16 v17, 0x8000000

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_9
    :goto_3
    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    invoke-virtual {v7}, Landroid/view/View;->getRight()I

    .line 134
    .line 135
    .line 136
    move-result v13

    .line 137
    const/high16 v17, 0x8000000

    .line 138
    .line 139
    invoke-virtual {v7}, Landroid/view/View;->getBottom()I

    .line 140
    .line 141
    .line 142
    move-result v15

    .line 143
    invoke-virtual {v8, v3, v9, v13, v15}, Landroid/graphics/Rect;->set(IIII)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v7}, Landroid/view/View;->getTranslationX()F

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    const/high16 v9, 0x3f000000    # 0.5f

    .line 151
    .line 152
    add-float/2addr v3, v9

    .line 153
    float-to-int v3, v3

    .line 154
    invoke-virtual {v7}, Landroid/view/View;->getTranslationY()F

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    add-float/2addr v13, v9

    .line 159
    float-to-int v9, v13

    .line 160
    invoke-virtual {v8, v3, v9}, Landroid/graphics/Rect;->offset(II)V

    .line 161
    .line 162
    .line 163
    :goto_4
    if-eqz p6, :cond_c

    .line 164
    .line 165
    instance-of v3, v7, Lׅ/un1;

    .line 166
    .line 167
    if-eqz v3, :cond_c

    .line 168
    .line 169
    instance-of v3, v7, Lׅ/tn1;

    .line 170
    .line 171
    if-eqz v3, :cond_a

    .line 172
    .line 173
    const/high16 v3, 0x200000

    .line 174
    .line 175
    or-int/2addr v10, v3

    .line 176
    :cond_a
    instance-of v3, v7, Lׅ/wn1;

    .line 177
    .line 178
    if-eqz v3, :cond_b

    .line 179
    .line 180
    const/high16 v3, 0x400000

    .line 181
    .line 182
    or-int/2addr v3, v10

    .line 183
    move v10, v3

    .line 184
    :cond_b
    move-object v3, v7

    .line 185
    check-cast v3, Lׅ/un1;

    .line 186
    .line 187
    move/from16 v8, p5

    .line 188
    .line 189
    invoke-interface {v3, v6, v1, v8}, Lׅ/un1;->H0(Lׅ/zn1;IZ)V

    .line 190
    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_c
    move/from16 v8, p5

    .line 194
    .line 195
    :goto_5
    if-eqz p1, :cond_19

    .line 196
    .line 197
    iput v11, v6, Lׅ/zn1;->x:I

    .line 198
    .line 199
    const/4 v3, 0x0

    .line 200
    if-eqz v16, :cond_e

    .line 201
    .line 202
    if-eqz v11, :cond_d

    .line 203
    .line 204
    iput v3, v6, Lׅ/zn1;->y:F

    .line 205
    .line 206
    goto :goto_6

    .line 207
    :cond_d
    invoke-virtual {v7}, Landroid/view/View;->getAlpha()F

    .line 208
    .line 209
    .line 210
    move-result v9

    .line 211
    iput v9, v6, Lׅ/zn1;->y:F

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_e
    iget v9, v6, Lׅ/zn1;->K:F

    .line 215
    .line 216
    iput v9, v6, Lׅ/zn1;->y:F

    .line 217
    .line 218
    invoke-virtual {v7, v9}, Landroid/view/View;->setAlpha(F)V

    .line 219
    .line 220
    .line 221
    :goto_6
    if-ne v11, v12, :cond_f

    .line 222
    .line 223
    iget v9, v6, Lׅ/zn1;->y:F

    .line 224
    .line 225
    iget v13, v6, Lׅ/zn1;->K:F

    .line 226
    .line 227
    cmpl-float v9, v9, v13

    .line 228
    .line 229
    if-eqz v9, :cond_10

    .line 230
    .line 231
    :cond_f
    if-eqz v11, :cond_11

    .line 232
    .line 233
    if-nez v12, :cond_10

    .line 234
    .line 235
    goto :goto_7

    .line 236
    :cond_10
    const v9, -0x20001

    .line 237
    .line 238
    .line 239
    and-int/2addr v9, v10

    .line 240
    goto :goto_8

    .line 241
    :cond_11
    :goto_7
    const/high16 v9, 0x20000

    .line 242
    .line 243
    or-int/2addr v9, v10

    .line 244
    if-eqz v12, :cond_12

    .line 245
    .line 246
    and-int v10, v9, v17

    .line 247
    .line 248
    if-nez v10, :cond_12

    .line 249
    .line 250
    iput v3, v6, Lׅ/zn1;->K:F

    .line 251
    .line 252
    :cond_12
    :goto_8
    invoke-virtual {v7}, Landroid/view/View;->getScaleX()F

    .line 253
    .line 254
    .line 255
    move-result v10

    .line 256
    iget v13, v6, Lׅ/zn1;->Р:F

    .line 257
    .line 258
    cmpl-float v13, v10, v13

    .line 259
    .line 260
    if-eqz v13, :cond_13

    .line 261
    .line 262
    const/high16 v13, 0x40000

    .line 263
    .line 264
    or-int/2addr v9, v13

    .line 265
    iput v10, v6, Lׅ/zn1;->H:F

    .line 266
    .line 267
    :cond_13
    const v10, 0x8000

    .line 268
    .line 269
    .line 270
    and-int/2addr v10, v9

    .line 271
    if-eqz v10, :cond_14

    .line 272
    .line 273
    invoke-virtual {v7}, Landroid/view/View;->getElevation()F

    .line 274
    .line 275
    .line 276
    move-result v10

    .line 277
    iget v13, v6, Lׅ/zn1;->C:F

    .line 278
    .line 279
    cmpl-float v15, v10, v13

    .line 280
    .line 281
    if-eqz v15, :cond_14

    .line 282
    .line 283
    const/high16 v15, 0x800000

    .line 284
    .line 285
    or-int/2addr v9, v15

    .line 286
    iput v10, v6, Lׅ/zn1;->o:F

    .line 287
    .line 288
    invoke-virtual {v7, v13}, Landroid/view/View;->setElevation(F)V

    .line 289
    .line 290
    .line 291
    :cond_14
    move v10, v9

    .line 292
    if-eq v12, v14, :cond_15

    .line 293
    .line 294
    if-ne v11, v14, :cond_15

    .line 295
    .line 296
    invoke-virtual {v7, v12}, Landroid/view/View;->setVisibility(I)V

    .line 297
    .line 298
    .line 299
    goto :goto_9

    .line 300
    :cond_15
    if-ne v12, v14, :cond_16

    .line 301
    .line 302
    if-eq v11, v14, :cond_16

    .line 303
    .line 304
    invoke-virtual {v7, v14}, Landroid/view/View;->setVisibility(I)V

    .line 305
    .line 306
    .line 307
    :cond_16
    :goto_9
    and-int/lit8 v9, v10, 0x7

    .line 308
    .line 309
    const/4 v11, 0x4

    .line 310
    if-eq v9, v11, :cond_19

    .line 311
    .line 312
    iget-object v9, v6, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 313
    .line 314
    if-eqz v9, :cond_17

    .line 315
    .line 316
    invoke-virtual {v7, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 317
    .line 318
    .line 319
    :cond_17
    iget-object v9, v6, Lׅ/zn1;->c:Lׅ/co1;

    .line 320
    .line 321
    iget-boolean v11, v0, Lׅ/do1;->b:Z

    .line 322
    .line 323
    if-eqz v11, :cond_18

    .line 324
    .line 325
    if-eqz v9, :cond_18

    .line 326
    .line 327
    iget-object v9, v9, Lׅ/co1;->В:Lׅ/ex1;

    .line 328
    .line 329
    if-nez v9, :cond_19

    .line 330
    .line 331
    :cond_18
    invoke-virtual {v7, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v7, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 335
    .line 336
    .line 337
    :cond_19
    iput v10, v6, Lׅ/zn1;->A:I

    .line 338
    .line 339
    :goto_a
    add-int/lit8 v5, v5, 0x1

    .line 340
    .line 341
    goto/16 :goto_0

    .line 342
    .line 343
    :cond_1a
    return-void
.end method

.method public final W()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/do1;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public final W0(Landroid/view/View;ILandroid/view/View;Lkotlin/jvm/functions/Function1;)Lׅ/zn1;
    .locals 8

    .line 1
    new-instance v0, Lׅ/zn1;

    .line 2
    .line 3
    const/4 v3, -0x1

    .line 4
    const/4 v4, 0x0

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v1, p1

    .line 8
    move v5, p2

    .line 9
    move-object v2, p3

    .line 10
    invoke-direct/range {v0 .. v7}, Lׅ/zn1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, v1, v0, p1, v5}, Lׅ/do1;->I(Landroid/view/View;Lׅ/aa1;Landroid/util/AttributeSet;I)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final X(IFZLׅ/sn1;)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    cmpg-float v0, p2, v0

    .line 5
    .line 6
    if-gtz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lׅ/do1;->f(I)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    iget p1, p0, Lׅ/do1;->X:I

    .line 17
    .line 18
    invoke-interface {p4, p1, v2, v2}, Lׅ/sn1;->F(IZZ)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return v1

    .line 22
    :cond_1
    move-object v3, p0

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v7, -0x1

    .line 25
    const/4 v8, -0x1

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v3, p0

    .line 29
    move v4, p1

    .line 30
    move v9, p3

    .line 31
    invoke-virtual/range {v3 .. v9}, Lׅ/do1;->p(IZZIIZ)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-ne p1, v1, :cond_3

    .line 36
    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v4, 0x1

    .line 40
    const/4 v5, 0x0

    .line 41
    move-object v3, p0

    .line 42
    move v6, p2

    .line 43
    move-object v9, p4

    .line 44
    invoke-virtual/range {v3 .. v9}, Lׅ/do1;->у(ZFFIFLׅ/sn1;)V

    .line 45
    .line 46
    .line 47
    return v1

    .line 48
    :cond_3
    move-object v3, p0

    .line 49
    move-object v9, p4

    .line 50
    if-eqz v9, :cond_4

    .line 51
    .line 52
    iget p1, v3, Lׅ/do1;->X:I

    .line 53
    .line 54
    invoke-interface {v9, p1, v2, v2}, Lׅ/sn1;->F(IZZ)V

    .line 55
    .line 56
    .line 57
    :cond_4
    :goto_0
    return v2
.end method

.method public final a()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/do1;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/do1;->С:Lׅ/oy;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget v2, v0, Lׅ/oy;->A:I

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, [Lׅ/ex1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-ge v3, v2, :cond_2

    .line 19
    .line 20
    aget-object v4, v0, v3

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v4}, Lׅ/do1;->с(Lׅ/ex1;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v0, p0, Lׅ/do1;->O:Lׅ/oy;

    .line 31
    .line 32
    invoke-virtual {v0}, Lׅ/oy;->clear()V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lׅ/do1;->С:Lׅ/oy;

    .line 36
    .line 37
    :cond_3
    iget-object v0, p0, Lׅ/do1;->H:Lׅ/X;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    iput-object v1, p0, Lׅ/do1;->H:Lׅ/X;

    .line 42
    .line 43
    iget-object v0, v0, Lׅ/X;->A:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lׅ/yn1;

    .line 46
    .line 47
    sget v2, Lcom/auris/audioplayer/preference/BuyPrefBase;->v:I

    .line 48
    .line 49
    const v2, 0x3ee66666    # 0.45f

    .line 50
    .line 51
    .line 52
    check-cast v0, Lׅ/do1;

    .line 53
    .line 54
    invoke-virtual {v0, v1, v2, v1}, Lׅ/do1;->y([IFLׅ/X;)V

    .line 55
    .line 56
    .line 57
    :cond_4
    :goto_1
    return-void
.end method

.method public final b(ZZ)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-nez p1, :cond_2

    .line 8
    .line 9
    iget v4, v0, Lׅ/do1;->B:I

    .line 10
    .line 11
    if-ne v4, v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-nez v4, :cond_1

    .line 15
    .line 16
    return v2

    .line 17
    :cond_1
    const/16 v16, 0x1

    .line 18
    .line 19
    goto/16 :goto_7

    .line 20
    .line 21
    :cond_2
    :goto_0
    const/4 v4, 0x2

    .line 22
    iput v4, v0, Lׅ/do1;->B:I

    .line 23
    .line 24
    iput-boolean v1, v0, Lׅ/do1;->y:Z

    .line 25
    .line 26
    iget-object v4, v0, Lׅ/do1;->C:Lׅ/oy;

    .line 27
    .line 28
    iget v5, v4, Lׅ/oy;->A:I

    .line 29
    .line 30
    iget-object v4, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v4, [Lׅ/zn1;

    .line 33
    .line 34
    xor-int/lit8 v6, v1, 0x1

    .line 35
    .line 36
    iget v7, v0, Lׅ/do1;->X:I

    .line 37
    .line 38
    iget v8, v0, Lׅ/do1;->x:I

    .line 39
    .line 40
    const/4 v9, 0x0

    .line 41
    :goto_1
    if-ge v9, v5, :cond_11

    .line 42
    .line 43
    aget-object v10, v4, v9

    .line 44
    .line 45
    if-eqz v10, :cond_f

    .line 46
    .line 47
    iget-object v11, v10, Lׅ/zn1;->р:Landroid/graphics/Rect;

    .line 48
    .line 49
    iget-object v12, v10, Lׅ/zn1;->P:Landroid/graphics/Rect;

    .line 50
    .line 51
    iget-object v13, v10, Lׅ/zn1;->O:Landroid/view/View;

    .line 52
    .line 53
    iget v14, v10, Lׅ/zn1;->A:I

    .line 54
    .line 55
    and-int/lit8 v15, v14, 0x7

    .line 56
    .line 57
    const/16 v16, 0x1

    .line 58
    .line 59
    instance-of v3, v13, Lׅ/vn1;

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    move-object v3, v13

    .line 64
    check-cast v3, Lׅ/vn1;

    .line 65
    .line 66
    check-cast v3, Lcom/auris/widget/base/FastTextView;

    .line 67
    .line 68
    invoke-virtual {v3, v6}, Lcom/auris/widget/base/FastTextView;->l(Z)V

    .line 69
    .line 70
    .line 71
    :cond_3
    const/high16 v3, 0x80000

    .line 72
    .line 73
    and-int/2addr v3, v14

    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    invoke-virtual {v13, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v13, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 81
    .line 82
    .line 83
    :cond_4
    iget-boolean v3, v0, Lׅ/do1;->b:Z

    .line 84
    .line 85
    const/high16 v17, 0x40000

    .line 86
    .line 87
    const/high16 v18, 0x20000

    .line 88
    .line 89
    const/4 v2, 0x4

    .line 90
    move/from16 p1, v3

    .line 91
    .line 92
    const/high16 v3, 0x40000000    # 2.0f

    .line 93
    .line 94
    if-eqz v1, :cond_a

    .line 95
    .line 96
    if-eq v15, v2, :cond_6

    .line 97
    .line 98
    iget-object v2, v10, Lׅ/zn1;->О:Landroid/view/ViewGroup$LayoutParams;

    .line 99
    .line 100
    if-eqz v2, :cond_5

    .line 101
    .line 102
    invoke-virtual {v13, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    invoke-virtual {v12}, Landroid/graphics/Rect;->width()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    invoke-virtual {v12}, Landroid/graphics/Rect;->height()I

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    invoke-static {v2, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    invoke-static {v11, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    invoke-virtual {v13, v2, v3}, Landroid/view/View;->measure(II)V

    .line 122
    .line 123
    .line 124
    iget v2, v12, Landroid/graphics/Rect;->left:I

    .line 125
    .line 126
    iget v3, v12, Landroid/graphics/Rect;->top:I

    .line 127
    .line 128
    iget v11, v12, Landroid/graphics/Rect;->right:I

    .line 129
    .line 130
    iget v12, v12, Landroid/graphics/Rect;->bottom:I

    .line 131
    .line 132
    invoke-virtual {v13, v2, v3, v11, v12}, Landroid/view/View;->layout(IIII)V

    .line 133
    .line 134
    .line 135
    :cond_6
    and-int v2, v14, v18

    .line 136
    .line 137
    if-eqz v2, :cond_8

    .line 138
    .line 139
    invoke-static {v10}, Lׅ/do1;->i(Lׅ/zn1;)F

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    iget v3, v10, Lׅ/zn1;->y:F

    .line 144
    .line 145
    mul-float v2, v2, v3

    .line 146
    .line 147
    invoke-virtual {v13, v2}, Landroid/view/View;->setAlpha(F)V

    .line 148
    .line 149
    .line 150
    iget v2, v10, Lׅ/zn1;->x:I

    .line 151
    .line 152
    const/16 v3, 0x8

    .line 153
    .line 154
    if-eq v2, v3, :cond_7

    .line 155
    .line 156
    iget-object v3, v10, Lׅ/zn1;->c:Lׅ/co1;

    .line 157
    .line 158
    if-eqz p1, :cond_7

    .line 159
    .line 160
    if-eqz v3, :cond_7

    .line 161
    .line 162
    iget-object v3, v3, Lׅ/co1;->В:Lׅ/ex1;

    .line 163
    .line 164
    if-eqz v3, :cond_7

    .line 165
    .line 166
    iget v3, v3, Lׅ/ex1;->A:I

    .line 167
    .line 168
    and-int/lit16 v3, v3, 0x1000

    .line 169
    .line 170
    if-eqz v3, :cond_7

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_7
    invoke-virtual {v13, v2}, Landroid/view/View;->setVisibility(I)V

    .line 174
    .line 175
    .line 176
    :cond_8
    :goto_2
    and-int v2, v14, v17

    .line 177
    .line 178
    if-eqz v2, :cond_9

    .line 179
    .line 180
    iget v2, v10, Lׅ/zn1;->H:F

    .line 181
    .line 182
    invoke-virtual {v13, v2}, Landroid/view/View;->setScaleX(F)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v13, v2}, Landroid/view/View;->setScaleY(F)V

    .line 186
    .line 187
    .line 188
    :cond_9
    const/high16 v2, 0x800000

    .line 189
    .line 190
    and-int/2addr v2, v14

    .line 191
    if-eqz v2, :cond_e

    .line 192
    .line 193
    iget v2, v10, Lׅ/zn1;->o:F

    .line 194
    .line 195
    invoke-virtual {v13, v2}, Landroid/view/View;->setElevation(F)V

    .line 196
    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_a
    if-eq v15, v2, :cond_b

    .line 200
    .line 201
    invoke-virtual {v11}, Landroid/graphics/Rect;->width()I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    .line 206
    .line 207
    .line 208
    move-result v12

    .line 209
    invoke-static {v2, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    invoke-static {v12, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    invoke-virtual {v13, v2, v3}, Landroid/view/View;->measure(II)V

    .line 218
    .line 219
    .line 220
    iget v2, v11, Landroid/graphics/Rect;->left:I

    .line 221
    .line 222
    iget v3, v11, Landroid/graphics/Rect;->top:I

    .line 223
    .line 224
    iget v12, v11, Landroid/graphics/Rect;->right:I

    .line 225
    .line 226
    iget v11, v11, Landroid/graphics/Rect;->bottom:I

    .line 227
    .line 228
    invoke-virtual {v13, v2, v3, v12, v11}, Landroid/view/View;->layout(IIII)V

    .line 229
    .line 230
    .line 231
    :cond_b
    and-int v2, v14, v18

    .line 232
    .line 233
    if-eqz v2, :cond_d

    .line 234
    .line 235
    invoke-static {v10}, Lׅ/do1;->i(Lׅ/zn1;)F

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    iget v3, v10, Lׅ/zn1;->K:F

    .line 240
    .line 241
    mul-float v2, v2, v3

    .line 242
    .line 243
    invoke-virtual {v13, v2}, Landroid/view/View;->setAlpha(F)V

    .line 244
    .line 245
    .line 246
    iget v2, v10, Lׅ/zn1;->X:I

    .line 247
    .line 248
    if-eqz v2, :cond_d

    .line 249
    .line 250
    const/high16 v3, 0x2000000

    .line 251
    .line 252
    and-int/2addr v3, v14

    .line 253
    if-nez v3, :cond_d

    .line 254
    .line 255
    iget-object v3, v10, Lׅ/zn1;->c:Lׅ/co1;

    .line 256
    .line 257
    if-eqz p1, :cond_c

    .line 258
    .line 259
    if-eqz v3, :cond_c

    .line 260
    .line 261
    iget-object v3, v3, Lׅ/co1;->В:Lׅ/ex1;

    .line 262
    .line 263
    if-eqz v3, :cond_c

    .line 264
    .line 265
    iget v3, v3, Lׅ/ex1;->A:I

    .line 266
    .line 267
    and-int/lit16 v3, v3, 0x1000

    .line 268
    .line 269
    if-eqz v3, :cond_c

    .line 270
    .line 271
    goto :goto_3

    .line 272
    :cond_c
    invoke-virtual {v13, v2}, Landroid/view/View;->setVisibility(I)V

    .line 273
    .line 274
    .line 275
    :cond_d
    :goto_3
    and-int v2, v14, v17

    .line 276
    .line 277
    if-eqz v2, :cond_e

    .line 278
    .line 279
    iget v2, v10, Lׅ/zn1;->Р:F

    .line 280
    .line 281
    invoke-virtual {v13, v2}, Landroid/view/View;->setScaleX(F)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v13, v2}, Landroid/view/View;->setScaleY(F)V

    .line 285
    .line 286
    .line 287
    :cond_e
    :goto_4
    instance-of v2, v13, Lׅ/un1;

    .line 288
    .line 289
    if-eqz v2, :cond_10

    .line 290
    .line 291
    check-cast v13, Lׅ/un1;

    .line 292
    .line 293
    invoke-interface {v13, v10, v6, v7, v8}, Lׅ/un1;->N(Lׅ/zn1;ZII)V

    .line 294
    .line 295
    .line 296
    goto :goto_5

    .line 297
    :cond_f
    const/16 v16, 0x1

    .line 298
    .line 299
    :cond_10
    :goto_5
    add-int/lit8 v9, v9, 0x1

    .line 300
    .line 301
    const/4 v2, 0x0

    .line 302
    const/4 v3, 0x1

    .line 303
    goto/16 :goto_1

    .line 304
    .line 305
    :cond_11
    const/16 v16, 0x1

    .line 306
    .line 307
    iget-object v2, v0, Lׅ/do1;->р:Lׅ/sm0;

    .line 308
    .line 309
    if-eqz v2, :cond_14

    .line 310
    .line 311
    iget-object v3, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v3, [Lׅ/qn1;

    .line 314
    .line 315
    iget v4, v2, Lׅ/oy;->A:I

    .line 316
    .line 317
    const/4 v5, 0x0

    .line 318
    :goto_6
    if-ge v5, v4, :cond_13

    .line 319
    .line 320
    aget-object v9, v3, v5

    .line 321
    .line 322
    if-eqz v9, :cond_12

    .line 323
    .line 324
    invoke-interface {v9, v0, v6, v7, v8}, Lׅ/qn1;->В(Lׅ/do1;ZII)V

    .line 325
    .line 326
    .line 327
    :cond_12
    add-int/lit8 v5, v5, 0x1

    .line 328
    .line 329
    goto :goto_6

    .line 330
    :cond_13
    invoke-virtual {v2}, Lׅ/sm0;->y()V

    .line 331
    .line 332
    .line 333
    :cond_14
    :goto_7
    invoke-virtual {v0, v1}, Lׅ/do1;->d(Z)V

    .line 334
    .line 335
    .line 336
    iget-boolean v1, v0, Lׅ/do1;->g:Z

    .line 337
    .line 338
    if-eqz v1, :cond_16

    .line 339
    .line 340
    iget-boolean v1, v0, Lׅ/do1;->h:Z

    .line 341
    .line 342
    if-nez v1, :cond_15

    .line 343
    .line 344
    iget-object v1, v0, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 345
    .line 346
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 347
    .line 348
    .line 349
    :cond_15
    const/4 v1, 0x0

    .line 350
    iput-boolean v1, v0, Lׅ/do1;->g:Z

    .line 351
    .line 352
    :cond_16
    return v16
.end method

.method public final d(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/do1;->C:Lׅ/oy;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/do1;->B:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lׅ/do1;->A:F

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/do1;->Р:Lׅ/ao1;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1}, Lׅ/h5;->A()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget-object v2, v1, Lׅ/ao1;->P:Lׅ/sn1;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget v3, p0, Lׅ/do1;->X:I

    .line 25
    .line 26
    iget-boolean v4, p0, Lׅ/do1;->y:Z

    .line 27
    .line 28
    const/4 v5, 0x1

    .line 29
    invoke-interface {v2, v3, v4, v5}, Lׅ/sn1;->F(IZZ)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {v1}, Lׅ/ao1;->B()Lׅ/h5;

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object v1, p0, Lׅ/do1;->О:Lׅ/oy;

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iput-boolean v0, p0, Lׅ/do1;->y:Z

    .line 40
    .line 41
    iget p1, p0, Lׅ/do1;->x:I

    .line 42
    .line 43
    iput p1, p0, Lׅ/do1;->X:I

    .line 44
    .line 45
    iget-object v2, p0, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 46
    .line 47
    invoke-virtual {p0, p1, v2, v1}, Lׅ/do1;->о(ILandroid/view/ViewGroup;Lׅ/oy;)Lׅ/oy;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-boolean v2, p0, Lׅ/do1;->b:Z

    .line 52
    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget v2, p1, Lׅ/oy;->A:I

    .line 56
    .line 57
    invoke-static {p1, v2}, Lׅ/do1;->n(Lׅ/oy;I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iput-boolean v0, p0, Lׅ/do1;->a:Z

    .line 61
    .line 62
    invoke-virtual {v1}, Lׅ/oy;->clear()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final f(I)Z
    .locals 7

    .line 1
    const/4 v5, -0x1

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, -0x1

    .line 6
    move-object v0, p0

    .line 7
    move v1, p1

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->p(IZZIIZ)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x1

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final g(Landroid/view/ViewGroup;IZLׅ/oy;)Z
    .locals 10

    .line 1
    move-object v1, p4

    .line 2
    const/4 v7, 0x1

    .line 3
    const/4 v8, 0x0

    .line 4
    if-nez p3, :cond_1

    .line 5
    .line 6
    iget v2, p0, Lׅ/do1;->X:I

    .line 7
    .line 8
    if-eq p2, v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v2, 0x0

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 14
    :goto_1
    if-nez v2, :cond_3

    .line 15
    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_2
    const/4 v1, 0x0

    .line 20
    goto/16 :goto_8

    .line 21
    .line 22
    :cond_3
    :goto_2
    iget-object v3, p0, Lׅ/do1;->o:Lׅ/oy;

    .line 23
    .line 24
    if-nez v3, :cond_4

    .line 25
    .line 26
    new-instance v3, Lׅ/oy;

    .line 27
    .line 28
    const/16 v4, 0x10

    .line 29
    .line 30
    const-class v5, Lׅ/zn1;

    .line 31
    .line 32
    invoke-direct {v3, v7, v4, v5}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 33
    .line 34
    .line 35
    iput-object v3, p0, Lׅ/do1;->o:Lׅ/oy;

    .line 36
    .line 37
    :cond_4
    if-eqz v2, :cond_5

    .line 38
    .line 39
    invoke-virtual {p0, p2, p1, v3}, Lׅ/do1;->о(ILandroid/view/ViewGroup;Lׅ/oy;)Lׅ/oy;

    .line 40
    .line 41
    .line 42
    goto :goto_5

    .line 43
    :cond_5
    invoke-virtual {v3}, Lׅ/oy;->clear()V

    .line 44
    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    :goto_3
    iget v4, v1, Lׅ/oy;->A:I

    .line 48
    .line 49
    if-ge v2, v4, :cond_a

    .line 50
    .line 51
    iget-object v4, v1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v4, [Landroid/view/View;

    .line 54
    .line 55
    aget-object v4, v4, v2

    .line 56
    .line 57
    invoke-virtual {v4, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-eqz v5, :cond_6

    .line 62
    .line 63
    check-cast v5, Lׅ/zn1;

    .line 64
    .line 65
    iget v6, v5, Lׅ/zn1;->A:I

    .line 66
    .line 67
    const/high16 v9, 0x1000000

    .line 68
    .line 69
    and-int/2addr v6, v9

    .line 70
    if-nez v6, :cond_6

    .line 71
    .line 72
    invoke-virtual {v3, v5}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_6
    instance-of v5, v4, Landroid/view/ViewGroup;

    .line 76
    .line 77
    if-eqz v5, :cond_9

    .line 78
    .line 79
    instance-of v5, v4, Lׅ/on1;

    .line 80
    .line 81
    if-eqz v5, :cond_7

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_7
    instance-of v5, v4, Lׅ/l01;

    .line 85
    .line 86
    if-nez v5, :cond_8

    .line 87
    .line 88
    check-cast v4, Landroid/view/ViewGroup;

    .line 89
    .line 90
    invoke-static {p2, v4, v3}, Lׅ/do1;->C(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_8
    move-object v5, v4

    .line 95
    check-cast v5, Lׅ/l01;

    .line 96
    .line 97
    invoke-interface {v5}, Lׅ/l01;->W()Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-nez v5, :cond_9

    .line 102
    .line 103
    check-cast v4, Landroid/view/ViewGroup;

    .line 104
    .line 105
    invoke-static {p2, v4, v3}, Lׅ/do1;->C(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 106
    .line 107
    .line 108
    :cond_9
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_a
    :goto_5
    const/4 v1, 0x0

    .line 112
    :goto_6
    iget v2, v3, Lׅ/oy;->A:I

    .line 113
    .line 114
    if-ge v1, v2, :cond_c

    .line 115
    .line 116
    iget-object v2, v3, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v2, [Lׅ/zn1;

    .line 119
    .line 120
    aget-object v2, v2, v1

    .line 121
    .line 122
    if-eqz v2, :cond_b

    .line 123
    .line 124
    iget-object v4, v2, Lׅ/zn1;->O:Landroid/view/View;

    .line 125
    .line 126
    instance-of v5, v4, Lׅ/un1;

    .line 127
    .line 128
    if-eqz v5, :cond_b

    .line 129
    .line 130
    move-object v5, v4

    .line 131
    check-cast v5, Lׅ/un1;

    .line 132
    .line 133
    invoke-interface {v5, v2, p2, v7}, Lׅ/un1;->H0(Lׅ/zn1;IZ)V

    .line 134
    .line 135
    .line 136
    instance-of v2, v4, Lׅ/vn1;

    .line 137
    .line 138
    if-eqz v2, :cond_b

    .line 139
    .line 140
    check-cast v4, Lׅ/vn1;

    .line 141
    .line 142
    check-cast v4, Lcom/auris/widget/base/FastTextView;

    .line 143
    .line 144
    invoke-virtual {v4, v7}, Lcom/auris/widget/base/FastTextView;->l(Z)V

    .line 145
    .line 146
    .line 147
    :cond_b
    add-int/lit8 v1, v1, 0x1

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_c
    iget v9, p0, Lׅ/do1;->B:I

    .line 151
    .line 152
    const/4 v1, 0x2

    .line 153
    iput v1, p0, Lׅ/do1;->B:I

    .line 154
    .line 155
    if-eqz p2, :cond_d

    .line 156
    .line 157
    const v1, 0x7f0d0133

    .line 158
    .line 159
    .line 160
    if-eq p2, v1, :cond_d

    .line 161
    .line 162
    invoke-static {v3, v2}, Lׅ/do1;->С(Lׅ/oy;I)V

    .line 163
    .line 164
    .line 165
    :cond_d
    const/4 v5, 0x1

    .line 166
    const/4 v6, 0x0

    .line 167
    const/4 v1, 0x1

    .line 168
    const/4 v4, 0x0

    .line 169
    move-object v0, v3

    .line 170
    move v3, v2

    .line 171
    move-object v2, v0

    .line 172
    move-object v0, p0

    .line 173
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->O(ZLׅ/oy;IZZZ)V

    .line 174
    .line 175
    .line 176
    iget-boolean v1, p0, Lׅ/do1;->b:Z

    .line 177
    .line 178
    if-eqz v1, :cond_e

    .line 179
    .line 180
    invoke-static {v2, v3}, Lׅ/do1;->n(Lׅ/oy;I)V

    .line 181
    .line 182
    .line 183
    :cond_e
    invoke-virtual {p1}, Landroid/view/View;->forceLayout()V

    .line 184
    .line 185
    .line 186
    const/4 v1, -0x1

    .line 187
    invoke-virtual {p0, p1, v1, v1}, Lׅ/do1;->Р(Landroid/view/ViewGroup;II)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p2, v2, v8}, Lׅ/do1;->H(ILׅ/oy;Z)V

    .line 191
    .line 192
    .line 193
    iput v9, p0, Lׅ/do1;->B:I

    .line 194
    .line 195
    const/4 v1, 0x0

    .line 196
    :goto_7
    iget v3, v2, Lׅ/oy;->A:I

    .line 197
    .line 198
    if-ge v1, v3, :cond_10

    .line 199
    .line 200
    iget-object v3, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v3, [Lׅ/zn1;

    .line 203
    .line 204
    aget-object v3, v3, v1

    .line 205
    .line 206
    if-eqz v3, :cond_f

    .line 207
    .line 208
    iget-object v4, v3, Lׅ/zn1;->O:Landroid/view/View;

    .line 209
    .line 210
    instance-of v5, v4, Lׅ/un1;

    .line 211
    .line 212
    if-eqz v5, :cond_f

    .line 213
    .line 214
    check-cast v4, Lׅ/un1;

    .line 215
    .line 216
    invoke-interface {v4, v3, v7, p2, v8}, Lׅ/un1;->N(Lׅ/zn1;ZII)V

    .line 217
    .line 218
    .line 219
    :cond_f
    add-int/lit8 v1, v1, 0x1

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_10
    invoke-virtual {v2}, Lׅ/oy;->clear()V

    .line 223
    .line 224
    .line 225
    const/4 v1, 0x1

    .line 226
    :goto_8
    iget-object v2, p0, Lׅ/do1;->с:[I

    .line 227
    .line 228
    invoke-virtual {p0, v2, v7, p1}, Lׅ/do1;->О([IZLandroid/view/ViewGroup;)V

    .line 229
    .line 230
    .line 231
    iget-object v2, p0, Lׅ/do1;->о:Lׅ/oy;

    .line 232
    .line 233
    if-eqz v2, :cond_14

    .line 234
    .line 235
    iget v3, v2, Lׅ/oy;->A:I

    .line 236
    .line 237
    iget-object v4, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v4, [Lׅ/ex1;

    .line 240
    .line 241
    const/4 v5, 0x0

    .line 242
    :goto_9
    if-ge v5, v3, :cond_12

    .line 243
    .line 244
    aget-object v6, v4, v5

    .line 245
    .line 246
    if-eqz v6, :cond_11

    .line 247
    .line 248
    invoke-virtual {p0, v6}, Lׅ/do1;->с(Lׅ/ex1;)V

    .line 249
    .line 250
    .line 251
    :cond_11
    add-int/lit8 v5, v5, 0x1

    .line 252
    .line 253
    goto :goto_9

    .line 254
    :cond_12
    invoke-virtual {v2}, Lׅ/oy;->clear()V

    .line 255
    .line 256
    .line 257
    if-ne v1, v7, :cond_13

    .line 258
    .line 259
    return v7

    .line 260
    :cond_13
    return v8

    .line 261
    :cond_14
    new-instance v1, Ljava/lang/AssertionError;

    .line 262
    .line 263
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 264
    .line 265
    .line 266
    throw v1
.end method

.method public final j(Lׅ/ex1;)F
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/ex1;->d:Lׅ/co1;

    .line 2
    .line 3
    iget v1, p1, Lׅ/ex1;->e:I

    .line 4
    .line 5
    if-eqz v1, :cond_5

    .line 6
    .line 7
    iget v1, p1, Lׅ/ex1;->A:I

    .line 8
    .line 9
    and-int/lit16 v1, v1, 0x1000

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/co1;->B:Lׅ/zn1;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-boolean v1, p0, Lׅ/do1;->y:Z

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget v0, v0, Lׅ/zn1;->y:F

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget v0, v0, Lׅ/zn1;->K:F

    .line 27
    .line 28
    :goto_0
    iget p1, p1, Lׅ/ex1;->X:F

    .line 29
    .line 30
    mul-float p1, p1, v0

    .line 31
    .line 32
    return p1

    .line 33
    :cond_1
    iget p1, p1, Lׅ/ex1;->X:F

    .line 34
    .line 35
    return p1

    .line 36
    :cond_2
    if-eqz v0, :cond_4

    .line 37
    .line 38
    iget-object p1, v0, Lׅ/co1;->B:Lׅ/zn1;

    .line 39
    .line 40
    if-eqz p1, :cond_4

    .line 41
    .line 42
    iget-boolean v0, p0, Lׅ/do1;->y:Z

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    iget p1, p1, Lׅ/zn1;->y:F

    .line 47
    .line 48
    return p1

    .line 49
    :cond_3
    iget p1, p1, Lׅ/zn1;->K:F

    .line 50
    .line 51
    return p1

    .line 52
    :cond_4
    const/high16 p1, 0x3f800000    # 1.0f

    .line 53
    .line 54
    return p1

    .line 55
    :cond_5
    if-eqz v0, :cond_7

    .line 56
    .line 57
    iget-object v0, v0, Lׅ/co1;->B:Lׅ/zn1;

    .line 58
    .line 59
    if-eqz v0, :cond_7

    .line 60
    .line 61
    iget-boolean p1, p0, Lׅ/do1;->y:Z

    .line 62
    .line 63
    if-eqz p1, :cond_6

    .line 64
    .line 65
    iget p1, v0, Lׅ/zn1;->y:F

    .line 66
    .line 67
    return p1

    .line 68
    :cond_6
    iget p1, v0, Lׅ/zn1;->K:F

    .line 69
    .line 70
    return p1

    .line 71
    :cond_7
    iget p1, p1, Lׅ/ex1;->X:F

    .line 72
    .line 73
    return p1
.end method

.method public final l(Lׅ/qn1;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/do1;->р:Lׅ/sm0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p1, v1}, Lׅ/sm0;->X(Ljava/lang/Object;Z)Z

    .line 7
    .line 8
    .line 9
    :cond_0
    instance-of v0, p1, Lׅ/my1;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    check-cast p1, Lׅ/my1;

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/do1;->p:Lׅ/sm0;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0, p1, v1}, Lׅ/sm0;->X(Ljava/lang/Object;Z)Z

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final p(IZZIIZ)I
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v7, p1

    .line 4
    .line 5
    move/from16 v1, p3

    .line 6
    .line 7
    move/from16 v8, p4

    .line 8
    .line 9
    move/from16 v9, p5

    .line 10
    .line 11
    iget v2, v0, Lׅ/do1;->X:I

    .line 12
    .line 13
    const/4 v10, 0x0

    .line 14
    if-ne v2, v7, :cond_0

    .line 15
    .line 16
    iget v3, v0, Lׅ/do1;->B:I

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    if-nez p6, :cond_0

    .line 21
    .line 22
    goto/16 :goto_a

    .line 23
    .line 24
    :cond_0
    iget-boolean v3, v0, Lׅ/do1;->d:Z

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    goto/16 :goto_a

    .line 29
    .line 30
    :cond_1
    const/4 v11, 0x1

    .line 31
    if-ne v7, v2, :cond_3

    .line 32
    .line 33
    if-eqz p6, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v2, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_3
    :goto_0
    const/4 v2, 0x1

    .line 39
    :goto_1
    iget-boolean v3, v0, Lׅ/do1;->a:Z

    .line 40
    .line 41
    iget v4, v0, Lׅ/do1;->B:I

    .line 42
    .line 43
    iget-object v5, v0, Lׅ/do1;->О:Lׅ/oy;

    .line 44
    .line 45
    const/4 v12, 0x0

    .line 46
    if-eqz v4, :cond_b

    .line 47
    .line 48
    if-eqz v3, :cond_4

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    const/4 v3, 0x1

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    if-eqz v1, :cond_5

    .line 55
    .line 56
    if-eqz v2, :cond_5

    .line 57
    .line 58
    goto/16 :goto_a

    .line 59
    .line 60
    :cond_5
    const/4 v3, 0x0

    .line 61
    :goto_2
    if-eqz v2, :cond_6

    .line 62
    .line 63
    iput v12, v0, Lׅ/do1;->A:F

    .line 64
    .line 65
    :cond_6
    if-eqz p2, :cond_7

    .line 66
    .line 67
    if-eqz v2, :cond_8

    .line 68
    .line 69
    :cond_7
    invoke-virtual {v0, v7, v5, v2}, Lׅ/do1;->Н(ILׅ/oy;Z)V

    .line 70
    .line 71
    .line 72
    :cond_8
    iget-object v4, v0, Lׅ/do1;->Р:Lׅ/ao1;

    .line 73
    .line 74
    if-eqz v4, :cond_c

    .line 75
    .line 76
    invoke-virtual {v4}, Lׅ/h5;->A()Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_c

    .line 81
    .line 82
    iget-object v6, v4, Lׅ/ao1;->P:Lׅ/sn1;

    .line 83
    .line 84
    if-eqz v6, :cond_a

    .line 85
    .line 86
    if-nez v2, :cond_9

    .line 87
    .line 88
    if-eqz p2, :cond_9

    .line 89
    .line 90
    invoke-interface {v6, v7, v10, v11}, Lׅ/sn1;->F(IZZ)V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_9
    iget v13, v0, Lׅ/do1;->x:I

    .line 95
    .line 96
    invoke-interface {v6, v13, v2, v10}, Lׅ/sn1;->F(IZZ)V

    .line 97
    .line 98
    .line 99
    :cond_a
    :goto_3
    invoke-virtual {v4}, Lׅ/ao1;->B()Lׅ/h5;

    .line 100
    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_b
    const/4 v3, 0x0

    .line 104
    :cond_c
    :goto_4
    iget-object v4, v0, Lׅ/do1;->р:Lׅ/sm0;

    .line 105
    .line 106
    if-eqz v4, :cond_e

    .line 107
    .line 108
    iget-object v6, v4, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v6, [Lׅ/qn1;

    .line 111
    .line 112
    iget v4, v4, Lׅ/oy;->A:I

    .line 113
    .line 114
    const/4 v13, 0x0

    .line 115
    :goto_5
    if-ge v13, v4, :cond_e

    .line 116
    .line 117
    aget-object v14, v6, v13

    .line 118
    .line 119
    if-eqz v14, :cond_d

    .line 120
    .line 121
    invoke-interface {v14, v0, v7}, Lׅ/qn1;->B(Lׅ/do1;I)V

    .line 122
    .line 123
    .line 124
    :cond_d
    add-int/lit8 v13, v13, 0x1

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_e
    iget-object v13, v0, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 128
    .line 129
    invoke-virtual {v0, v7, v13, v5}, Lׅ/do1;->о(ILandroid/view/ViewGroup;Lׅ/oy;)Lׅ/oy;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    iput-boolean v10, v0, Lׅ/do1;->y:Z

    .line 134
    .line 135
    move v5, v3

    .line 136
    iget v3, v4, Lׅ/oy;->A:I

    .line 137
    .line 138
    iput-boolean v1, v0, Lׅ/do1;->a:Z

    .line 139
    .line 140
    iput-object v4, v0, Lׅ/do1;->C:Lׅ/oy;

    .line 141
    .line 142
    if-eqz v2, :cond_f

    .line 143
    .line 144
    iget v1, v0, Lׅ/do1;->X:I

    .line 145
    .line 146
    iput v1, v0, Lׅ/do1;->x:I

    .line 147
    .line 148
    :cond_f
    iput v7, v0, Lׅ/do1;->X:I

    .line 149
    .line 150
    if-nez p2, :cond_10

    .line 151
    .line 152
    if-eqz v2, :cond_10

    .line 153
    .line 154
    const/4 v1, 0x1

    .line 155
    goto :goto_6

    .line 156
    :cond_10
    const/4 v1, 0x0

    .line 157
    :goto_6
    const/4 v6, 0x2

    .line 158
    iput v6, v0, Lׅ/do1;->B:I

    .line 159
    .line 160
    if-nez v5, :cond_11

    .line 161
    .line 162
    if-eqz v7, :cond_11

    .line 163
    .line 164
    const v5, 0x7f0d0133

    .line 165
    .line 166
    .line 167
    if-eq v7, v5, :cond_11

    .line 168
    .line 169
    invoke-static {v4, v3}, Lׅ/do1;->С(Lׅ/oy;I)V

    .line 170
    .line 171
    .line 172
    :cond_11
    iput-boolean v11, v0, Lׅ/do1;->d:Z

    .line 173
    .line 174
    if-nez v2, :cond_13

    .line 175
    .line 176
    if-eqz v1, :cond_12

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_12
    move v1, v2

    .line 180
    move-object v2, v4

    .line 181
    goto :goto_8

    .line 182
    :cond_13
    :goto_7
    const/4 v6, 0x1

    .line 183
    move-object v5, v4

    .line 184
    move v4, v1

    .line 185
    move v1, v2

    .line 186
    move-object v2, v5

    .line 187
    move/from16 v5, p2

    .line 188
    .line 189
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->O(ZLׅ/oy;IZZZ)V

    .line 190
    .line 191
    .line 192
    :goto_8
    iget-boolean v4, v0, Lׅ/do1;->b:Z

    .line 193
    .line 194
    if-eqz v4, :cond_14

    .line 195
    .line 196
    invoke-static {v2, v3}, Lׅ/do1;->n(Lׅ/oy;I)V

    .line 197
    .line 198
    .line 199
    :cond_14
    if-eqz p2, :cond_16

    .line 200
    .line 201
    if-eqz v1, :cond_15

    .line 202
    .line 203
    invoke-virtual {v0, v7, v2, v11}, Lׅ/do1;->Н(ILׅ/oy;Z)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v13}, Landroid/view/View;->forceLayout()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v13, v8, v9}, Lׅ/do1;->Р(Landroid/view/ViewGroup;II)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v7, v2, v11}, Lׅ/do1;->H(ILׅ/oy;Z)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v10}, Lׅ/do1;->d(Z)V

    .line 216
    .line 217
    .line 218
    goto :goto_9

    .line 219
    :cond_15
    invoke-virtual {v0, v11, v10}, Lׅ/do1;->b(ZZ)Z

    .line 220
    .line 221
    .line 222
    :goto_9
    iput-boolean v10, v0, Lׅ/do1;->d:Z

    .line 223
    .line 224
    return v11

    .line 225
    :cond_16
    invoke-virtual {v13}, Landroid/view/View;->isLaidOut()Z

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    if-nez v3, :cond_17

    .line 230
    .line 231
    invoke-virtual {v13}, Landroid/view/View;->getWidth()I

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    if-gez v3, :cond_17

    .line 236
    .line 237
    invoke-virtual {v13}, Landroid/view/View;->getHeight()I

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    if-gez v3, :cond_17

    .line 242
    .line 243
    :goto_a
    return v10

    .line 244
    :cond_17
    if-eqz v1, :cond_2a

    .line 245
    .line 246
    const/4 v1, -0x1

    .line 247
    if-eq v8, v1, :cond_18

    .line 248
    .line 249
    const/4 v1, 0x1

    .line 250
    goto :goto_b

    .line 251
    :cond_18
    const/4 v1, 0x0

    .line 252
    :goto_b
    iput-boolean v1, v0, Lׅ/do1;->h:Z

    .line 253
    .line 254
    if-eqz v1, :cond_19

    .line 255
    .line 256
    invoke-virtual {v13}, Landroid/view/View;->getLeft()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    invoke-virtual {v13}, Landroid/view/View;->getTop()I

    .line 261
    .line 262
    .line 263
    move-result v5

    .line 264
    invoke-virtual {v13}, Landroid/view/View;->getRight()I

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    invoke-virtual {v13}, Landroid/view/View;->getBottom()I

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    goto :goto_c

    .line 273
    :cond_19
    const/4 v3, 0x0

    .line 274
    const/4 v5, 0x0

    .line 275
    const/4 v6, 0x0

    .line 276
    const/4 v7, 0x0

    .line 277
    :goto_c
    iget-object v14, v0, Lׅ/do1;->C:Lׅ/oy;

    .line 278
    .line 279
    invoke-virtual {v13}, Landroid/view/View;->forceLayout()V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, v13, v8, v9}, Lׅ/do1;->Р(Landroid/view/ViewGroup;II)V

    .line 283
    .line 284
    .line 285
    iget v8, v14, Lׅ/oy;->A:I

    .line 286
    .line 287
    iget-object v9, v14, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v9, [Lׅ/zn1;

    .line 290
    .line 291
    const/4 v14, 0x0

    .line 292
    :goto_d
    if-ge v14, v8, :cond_21

    .line 293
    .line 294
    const/16 v16, 0x0

    .line 295
    .line 296
    aget-object v12, v9, v14

    .line 297
    .line 298
    if-eqz v12, :cond_20

    .line 299
    .line 300
    iget-object v11, v12, Lׅ/zn1;->P:Landroid/graphics/Rect;

    .line 301
    .line 302
    iget-object v10, v12, Lׅ/zn1;->р:Landroid/graphics/Rect;

    .line 303
    .line 304
    iget-object v15, v12, Lׅ/zn1;->O:Landroid/view/View;

    .line 305
    .line 306
    move/from16 v17, v1

    .line 307
    .line 308
    iget v1, v12, Lׅ/zn1;->A:I

    .line 309
    .line 310
    const/high16 v18, 0x2000000

    .line 311
    .line 312
    and-int v1, v1, v18

    .line 313
    .line 314
    if-eqz v1, :cond_1a

    .line 315
    .line 316
    iget v1, v12, Lׅ/zn1;->x:I

    .line 317
    .line 318
    iput v1, v12, Lׅ/zn1;->X:I

    .line 319
    .line 320
    move/from16 p2, v3

    .line 321
    .line 322
    move v3, v1

    .line 323
    :goto_e
    move/from16 v18, v4

    .line 324
    .line 325
    const/16 v4, 0x8

    .line 326
    .line 327
    goto :goto_f

    .line 328
    :cond_1a
    iget v1, v12, Lׅ/zn1;->X:I

    .line 329
    .line 330
    move/from16 v18, v1

    .line 331
    .line 332
    iget v1, v12, Lׅ/zn1;->x:I

    .line 333
    .line 334
    move/from16 p2, v3

    .line 335
    .line 336
    move v3, v1

    .line 337
    move/from16 v1, v18

    .line 338
    .line 339
    goto :goto_e

    .line 340
    :goto_f
    if-ne v1, v4, :cond_1b

    .line 341
    .line 342
    if-eq v3, v4, :cond_1b

    .line 343
    .line 344
    invoke-virtual {v10, v11}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 345
    .line 346
    .line 347
    move/from16 p3, v1

    .line 348
    .line 349
    move/from16 p6, v5

    .line 350
    .line 351
    move/from16 v19, v6

    .line 352
    .line 353
    goto :goto_10

    .line 354
    :cond_1b
    invoke-virtual {v15}, Landroid/view/View;->getLeft()I

    .line 355
    .line 356
    .line 357
    move-result v4

    .line 358
    move/from16 p3, v1

    .line 359
    .line 360
    invoke-virtual {v15}, Landroid/view/View;->getTop()I

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    move/from16 p6, v5

    .line 365
    .line 366
    invoke-virtual {v15}, Landroid/view/View;->getRight()I

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    move/from16 v19, v6

    .line 371
    .line 372
    invoke-virtual {v15}, Landroid/view/View;->getBottom()I

    .line 373
    .line 374
    .line 375
    move-result v6

    .line 376
    invoke-virtual {v10, v4, v1, v5, v6}, Landroid/graphics/Rect;->set(IIII)V

    .line 377
    .line 378
    .line 379
    :goto_10
    if-eqz p3, :cond_1c

    .line 380
    .line 381
    if-eqz v3, :cond_1c

    .line 382
    .line 383
    :goto_11
    const/16 v4, 0x8

    .line 384
    .line 385
    goto :goto_12

    .line 386
    :cond_1c
    const/4 v1, 0x0

    .line 387
    invoke-virtual {v15, v1}, Landroid/view/View;->setVisibility(I)V

    .line 388
    .line 389
    .line 390
    goto :goto_11

    .line 391
    :goto_12
    if-ne v3, v4, :cond_1d

    .line 392
    .line 393
    invoke-virtual {v11, v10}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 394
    .line 395
    .line 396
    :cond_1d
    iget-object v1, v12, Lׅ/zn1;->c:Lׅ/co1;

    .line 397
    .line 398
    if-eqz v18, :cond_1e

    .line 399
    .line 400
    if-eqz v1, :cond_1e

    .line 401
    .line 402
    iget-object v1, v1, Lׅ/co1;->В:Lׅ/ex1;

    .line 403
    .line 404
    if-nez v1, :cond_1f

    .line 405
    .line 406
    :cond_1e
    invoke-virtual {v10}, Landroid/graphics/Rect;->height()I

    .line 407
    .line 408
    .line 409
    move-result v1

    .line 410
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    .line 411
    .line 412
    .line 413
    move-result v3

    .line 414
    if-ne v1, v3, :cond_1f

    .line 415
    .line 416
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    invoke-virtual {v11}, Landroid/graphics/Rect;->width()I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    if-ne v1, v3, :cond_1f

    .line 425
    .line 426
    iget v1, v12, Lׅ/zn1;->A:I

    .line 427
    .line 428
    const/high16 v3, 0x180000

    .line 429
    .line 430
    or-int/2addr v1, v3

    .line 431
    iput v1, v12, Lׅ/zn1;->A:I

    .line 432
    .line 433
    goto :goto_13

    .line 434
    :cond_1f
    iget v1, v12, Lׅ/zn1;->A:I

    .line 435
    .line 436
    const v3, -0x80001

    .line 437
    .line 438
    .line 439
    and-int/2addr v1, v3

    .line 440
    iput v1, v12, Lׅ/zn1;->A:I

    .line 441
    .line 442
    goto :goto_13

    .line 443
    :cond_20
    move/from16 v17, v1

    .line 444
    .line 445
    move/from16 p2, v3

    .line 446
    .line 447
    move/from16 v18, v4

    .line 448
    .line 449
    move/from16 p6, v5

    .line 450
    .line 451
    move/from16 v19, v6

    .line 452
    .line 453
    :goto_13
    add-int/lit8 v14, v14, 0x1

    .line 454
    .line 455
    move/from16 v3, p2

    .line 456
    .line 457
    move/from16 v5, p6

    .line 458
    .line 459
    move/from16 v1, v17

    .line 460
    .line 461
    move/from16 v4, v18

    .line 462
    .line 463
    move/from16 v6, v19

    .line 464
    .line 465
    const/4 v10, 0x0

    .line 466
    const/4 v11, 0x1

    .line 467
    const/4 v12, 0x0

    .line 468
    goto/16 :goto_d

    .line 469
    .line 470
    :cond_21
    move/from16 v17, v1

    .line 471
    .line 472
    move/from16 p2, v3

    .line 473
    .line 474
    move/from16 p6, v5

    .line 475
    .line 476
    move/from16 v19, v6

    .line 477
    .line 478
    const/16 v16, 0x0

    .line 479
    .line 480
    iget v1, v2, Lׅ/oy;->A:I

    .line 481
    .line 482
    iget-object v2, v2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 483
    .line 484
    check-cast v2, [Lׅ/zn1;

    .line 485
    .line 486
    const/4 v3, 0x0

    .line 487
    :goto_14
    if-ge v3, v1, :cond_27

    .line 488
    .line 489
    aget-object v4, v2, v3

    .line 490
    .line 491
    if-eqz v4, :cond_25

    .line 492
    .line 493
    iget-object v5, v4, Lׅ/zn1;->P:Landroid/graphics/Rect;

    .line 494
    .line 495
    iget-object v6, v4, Lׅ/zn1;->O:Landroid/view/View;

    .line 496
    .line 497
    iget v8, v4, Lׅ/zn1;->A:I

    .line 498
    .line 499
    and-int/lit8 v9, v8, 0x7

    .line 500
    .line 501
    const/4 v10, 0x4

    .line 502
    if-eq v9, v10, :cond_24

    .line 503
    .line 504
    const/4 v10, 0x1

    .line 505
    if-eq v9, v10, :cond_22

    .line 506
    .line 507
    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    .line 508
    .line 509
    .line 510
    move-result v9

    .line 511
    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    .line 512
    .line 513
    .line 514
    move-result v10

    .line 515
    const/high16 v11, 0x40000000    # 2.0f

    .line 516
    .line 517
    invoke-static {v9, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 518
    .line 519
    .line 520
    move-result v9

    .line 521
    invoke-static {v10, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 522
    .line 523
    .line 524
    move-result v10

    .line 525
    invoke-virtual {v6, v9, v10}, Landroid/view/View;->measure(II)V

    .line 526
    .line 527
    .line 528
    const/16 v25, 0x1

    .line 529
    .line 530
    goto :goto_15

    .line 531
    :cond_22
    const/16 v25, 0x0

    .line 532
    .line 533
    :goto_15
    iget v9, v4, Lׅ/zn1;->x:I

    .line 534
    .line 535
    const/16 v10, 0x8

    .line 536
    .line 537
    if-eq v9, v10, :cond_23

    .line 538
    .line 539
    iget v9, v5, Landroid/graphics/Rect;->left:I

    .line 540
    .line 541
    iget v11, v5, Landroid/graphics/Rect;->top:I

    .line 542
    .line 543
    iget v12, v5, Landroid/graphics/Rect;->right:I

    .line 544
    .line 545
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    .line 546
    .line 547
    move/from16 v24, v5

    .line 548
    .line 549
    move-object/from16 v20, v6

    .line 550
    .line 551
    move/from16 v21, v9

    .line 552
    .line 553
    move/from16 v22, v11

    .line 554
    .line 555
    move/from16 v23, v12

    .line 556
    .line 557
    invoke-static/range {v20 .. v25}, Lׅ/do1;->m(Landroid/view/View;IIIIZ)V

    .line 558
    .line 559
    .line 560
    move-object/from16 v5, v20

    .line 561
    .line 562
    goto :goto_16

    .line 563
    :cond_23
    move-object v5, v6

    .line 564
    goto :goto_16

    .line 565
    :cond_24
    move-object v5, v6

    .line 566
    const/16 v10, 0x8

    .line 567
    .line 568
    :goto_16
    const/high16 v6, 0x20000

    .line 569
    .line 570
    and-int/2addr v6, v8

    .line 571
    if-eqz v6, :cond_26

    .line 572
    .line 573
    const/high16 v6, 0x8000000

    .line 574
    .line 575
    and-int/2addr v6, v8

    .line 576
    if-nez v6, :cond_26

    .line 577
    .line 578
    iget v4, v4, Lׅ/zn1;->y:F

    .line 579
    .line 580
    invoke-virtual {v5, v4}, Landroid/view/View;->setAlpha(F)V

    .line 581
    .line 582
    .line 583
    goto :goto_17

    .line 584
    :cond_25
    const/16 v10, 0x8

    .line 585
    .line 586
    :cond_26
    :goto_17
    add-int/lit8 v3, v3, 0x1

    .line 587
    .line 588
    goto :goto_14

    .line 589
    :cond_27
    if-eqz v17, :cond_28

    .line 590
    .line 591
    const/4 v1, 0x0

    .line 592
    move/from16 p3, p6

    .line 593
    .line 594
    move/from16 p5, v7

    .line 595
    .line 596
    move-object/from16 p1, v13

    .line 597
    .line 598
    move/from16 p4, v19

    .line 599
    .line 600
    const/16 p6, 0x0

    .line 601
    .line 602
    invoke-static/range {p1 .. p6}, Lׅ/do1;->m(Landroid/view/View;IIIIZ)V

    .line 603
    .line 604
    .line 605
    if-eqz v17, :cond_29

    .line 606
    .line 607
    :cond_28
    :goto_18
    const/4 v10, 0x1

    .line 608
    goto :goto_19

    .line 609
    :cond_29
    new-instance v1, Ljava/lang/AssertionError;

    .line 610
    .line 611
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 612
    .line 613
    .line 614
    throw v1

    .line 615
    :cond_2a
    const/16 v16, 0x0

    .line 616
    .line 617
    goto :goto_18

    .line 618
    :goto_19
    iput v10, v0, Lׅ/do1;->B:I

    .line 619
    .line 620
    const/4 v1, 0x0

    .line 621
    iput-boolean v1, v0, Lׅ/do1;->d:Z

    .line 622
    .line 623
    iget v2, v0, Lׅ/do1;->A:F

    .line 624
    .line 625
    cmpl-float v3, v2, v16

    .line 626
    .line 627
    if-eqz v3, :cond_2b

    .line 628
    .line 629
    const/4 v3, 0x0

    .line 630
    invoke-virtual {v0, v2, v10, v1, v3}, Lׅ/do1;->r(FZIF)V

    .line 631
    .line 632
    .line 633
    :cond_2b
    return v10
.end method

.method public final q(FLׅ/ex1;)V
    .locals 4

    .line 1
    iget-object v0, p2, Lׅ/ex1;->B:Landroid/view/View;

    .line 2
    .line 3
    iget v1, p2, Lׅ/ex1;->A:I

    .line 4
    .line 5
    and-int/lit16 v2, v1, 0x1000

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p2}, Lׅ/do1;->j(Lׅ/ex1;)F

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget v3, p2, Lׅ/ex1;->О:F

    .line 14
    .line 15
    sub-float/2addr v2, v3

    .line 16
    mul-float v2, v2, p1

    .line 17
    .line 18
    add-float/2addr v2, v3

    .line 19
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 20
    .line 21
    .line 22
    :cond_0
    and-int/lit16 v2, v1, 0x2000

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget v2, p2, Lׅ/ex1;->O:F

    .line 27
    .line 28
    iget v3, p2, Lׅ/ex1;->x:F

    .line 29
    .line 30
    sub-float/2addr v3, v2

    .line 31
    mul-float v3, v3, p1

    .line 32
    .line 33
    add-float/2addr v3, v2

    .line 34
    invoke-virtual {v0, v3}, Landroid/view/View;->setScaleX(F)V

    .line 35
    .line 36
    .line 37
    :cond_1
    and-int/lit16 v2, v1, 0x4000

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    iget v2, p2, Lׅ/ex1;->о:F

    .line 42
    .line 43
    iget v3, p2, Lׅ/ex1;->y:F

    .line 44
    .line 45
    sub-float/2addr v3, v2

    .line 46
    mul-float v3, v3, p1

    .line 47
    .line 48
    add-float/2addr v3, v2

    .line 49
    invoke-virtual {v0, v3}, Landroid/view/View;->setScaleY(F)V

    .line 50
    .line 51
    .line 52
    :cond_2
    const/high16 v2, 0x20000

    .line 53
    .line 54
    and-int/2addr v2, v1

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iget v2, p2, Lׅ/ex1;->С:F

    .line 58
    .line 59
    iget v3, p2, Lׅ/ex1;->P:F

    .line 60
    .line 61
    sub-float/2addr v3, v2

    .line 62
    mul-float v3, v3, p1

    .line 63
    .line 64
    add-float/2addr v3, v2

    .line 65
    invoke-virtual {v0, v3}, Landroid/view/View;->setRotation(F)V

    .line 66
    .line 67
    .line 68
    :cond_3
    const/high16 v2, 0x40000

    .line 69
    .line 70
    and-int/2addr v2, v1

    .line 71
    if-eqz v2, :cond_4

    .line 72
    .line 73
    iget v2, p2, Lׅ/ex1;->c:F

    .line 74
    .line 75
    iget v3, p2, Lׅ/ex1;->р:F

    .line 76
    .line 77
    sub-float/2addr v3, v2

    .line 78
    mul-float v3, v3, p1

    .line 79
    .line 80
    add-float/2addr v3, v2

    .line 81
    invoke-virtual {v0, v3}, Landroid/view/View;->setRotationX(F)V

    .line 82
    .line 83
    .line 84
    :cond_4
    const/high16 v2, 0x80000

    .line 85
    .line 86
    and-int/2addr v2, v1

    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    iget v2, p2, Lׅ/ex1;->с:F

    .line 90
    .line 91
    iget v3, p2, Lׅ/ex1;->p:F

    .line 92
    .line 93
    sub-float/2addr v3, v2

    .line 94
    mul-float v3, v3, p1

    .line 95
    .line 96
    add-float/2addr v3, v2

    .line 97
    invoke-virtual {v0, v3}, Landroid/view/View;->setRotationY(F)V

    .line 98
    .line 99
    .line 100
    :cond_5
    const v2, 0x8000

    .line 101
    .line 102
    .line 103
    and-int/2addr v2, v1

    .line 104
    if-eqz v2, :cond_6

    .line 105
    .line 106
    iget v2, p2, Lׅ/ex1;->o:F

    .line 107
    .line 108
    iget v3, p2, Lׅ/ex1;->K:F

    .line 109
    .line 110
    sub-float/2addr v3, v2

    .line 111
    mul-float v3, v3, p1

    .line 112
    .line 113
    add-float/2addr v3, v2

    .line 114
    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 115
    .line 116
    .line 117
    :cond_6
    const/high16 v2, 0x10000

    .line 118
    .line 119
    and-int/2addr v2, v1

    .line 120
    if-eqz v2, :cond_7

    .line 121
    .line 122
    iget v2, p2, Lׅ/ex1;->C:F

    .line 123
    .line 124
    iget v3, p2, Lׅ/ex1;->H:F

    .line 125
    .line 126
    sub-float/2addr v3, v2

    .line 127
    mul-float v3, v3, p1

    .line 128
    .line 129
    add-float/2addr v3, v2

    .line 130
    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 131
    .line 132
    .line 133
    :cond_7
    const/high16 v2, 0x100000

    .line 134
    .line 135
    and-int/2addr v1, v2

    .line 136
    if-eqz v1, :cond_8

    .line 137
    .line 138
    iget p2, p2, Lׅ/ex1;->Р:F

    .line 139
    .line 140
    const/4 v1, 0x0

    .line 141
    sub-float/2addr p2, v1

    .line 142
    mul-float p2, p2, p1

    .line 143
    .line 144
    add-float/2addr p2, v1

    .line 145
    invoke-virtual {v0, p2}, Landroid/view/View;->setTranslationZ(F)V

    .line 146
    .line 147
    .line 148
    :cond_8
    return-void
.end method

.method public final r(FZIF)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    iget v2, v0, Lׅ/do1;->B:I

    .line 7
    .line 8
    if-eq v2, v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_8

    .line 11
    .line 12
    :cond_0
    const/4 v2, 0x2

    .line 13
    const/high16 v3, 0x3f800000    # 1.0f

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz p3, :cond_4

    .line 17
    .line 18
    cmpl-float v5, p1, v3

    .line 19
    .line 20
    if-lez v5, :cond_2

    .line 21
    .line 22
    and-int/lit8 v1, p3, 0x1

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    add-float v1, p4, v3

    .line 27
    .line 28
    cmpl-float v3, p1, v1

    .line 29
    .line 30
    if-lez v3, :cond_6

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    cmpg-float v1, p1, v4

    .line 37
    .line 38
    if-gez v1, :cond_6

    .line 39
    .line 40
    and-int/lit8 v1, p3, 0x2

    .line 41
    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    sub-float v1, v4, p4

    .line 45
    .line 46
    cmpg-float v3, p1, v1

    .line 47
    .line 48
    if-gez v3, :cond_6

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_3
    :goto_1
    const/4 v1, 0x0

    .line 52
    goto :goto_2

    .line 53
    :cond_4
    cmpl-float v1, p1, v3

    .line 54
    .line 55
    if-lez v1, :cond_5

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_5
    cmpg-float v1, p1, v4

    .line 59
    .line 60
    if-gez v1, :cond_6

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_6
    move/from16 v1, p1

    .line 64
    .line 65
    :goto_2
    if-nez p2, :cond_7

    .line 66
    .line 67
    iget v3, v0, Lׅ/do1;->A:F

    .line 68
    .line 69
    cmpl-float v3, v3, v1

    .line 70
    .line 71
    if-eqz v3, :cond_17

    .line 72
    .line 73
    :cond_7
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_8

    .line 78
    .line 79
    goto/16 :goto_8

    .line 80
    .line 81
    :cond_8
    iput v1, v0, Lׅ/do1;->A:F

    .line 82
    .line 83
    iget-object v3, v0, Lׅ/do1;->C:Lׅ/oy;

    .line 84
    .line 85
    iget v5, v3, Lׅ/oy;->A:I

    .line 86
    .line 87
    iget-object v3, v3, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v3, [Lׅ/zn1;

    .line 90
    .line 91
    const/4 v7, 0x0

    .line 92
    :goto_3
    if-ge v7, v5, :cond_15

    .line 93
    .line 94
    aget-object v8, v3, v7

    .line 95
    .line 96
    if-eqz v8, :cond_13

    .line 97
    .line 98
    iget-object v9, v8, Lׅ/zn1;->O:Landroid/view/View;

    .line 99
    .line 100
    iget-object v10, v8, Lׅ/zn1;->р:Landroid/graphics/Rect;

    .line 101
    .line 102
    iget-object v11, v8, Lׅ/zn1;->P:Landroid/graphics/Rect;

    .line 103
    .line 104
    iget v12, v10, Landroid/graphics/Rect;->left:I

    .line 105
    .line 106
    iget v13, v11, Landroid/graphics/Rect;->left:I

    .line 107
    .line 108
    sub-int/2addr v12, v13

    .line 109
    iget v14, v10, Landroid/graphics/Rect;->top:I

    .line 110
    .line 111
    iget v15, v11, Landroid/graphics/Rect;->top:I

    .line 112
    .line 113
    sub-int/2addr v14, v15

    .line 114
    int-to-float v12, v12

    .line 115
    mul-float v12, v12, v1

    .line 116
    .line 117
    int-to-float v14, v14

    .line 118
    mul-float v14, v14, v1

    .line 119
    .line 120
    iget v15, v10, Landroid/graphics/Rect;->right:I

    .line 121
    .line 122
    iget v6, v11, Landroid/graphics/Rect;->right:I

    .line 123
    .line 124
    sub-int/2addr v15, v6

    .line 125
    iget v6, v10, Landroid/graphics/Rect;->bottom:I

    .line 126
    .line 127
    iget v4, v11, Landroid/graphics/Rect;->bottom:I

    .line 128
    .line 129
    sub-int/2addr v6, v4

    .line 130
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    add-int/2addr v4, v13

    .line 135
    iget v12, v11, Landroid/graphics/Rect;->top:I

    .line 136
    .line 137
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 138
    .line 139
    .line 140
    move-result v13

    .line 141
    add-int/2addr v13, v12

    .line 142
    iget v12, v11, Landroid/graphics/Rect;->right:I

    .line 143
    .line 144
    int-to-float v14, v15

    .line 145
    mul-float v14, v14, v1

    .line 146
    .line 147
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 148
    .line 149
    .line 150
    move-result v14

    .line 151
    add-int/2addr v12, v14

    .line 152
    iget v11, v11, Landroid/graphics/Rect;->bottom:I

    .line 153
    .line 154
    int-to-float v6, v6

    .line 155
    mul-float v6, v6, v1

    .line 156
    .line 157
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    add-int/2addr v6, v11

    .line 162
    iget v15, v8, Lׅ/zn1;->A:I

    .line 163
    .line 164
    const/high16 v11, 0x20000

    .line 165
    .line 166
    and-int/2addr v11, v15

    .line 167
    if-eqz v11, :cond_9

    .line 168
    .line 169
    const/high16 v11, 0x8000000

    .line 170
    .line 171
    and-int/2addr v11, v15

    .line 172
    if-nez v11, :cond_9

    .line 173
    .line 174
    invoke-static {v8}, Lׅ/do1;->i(Lׅ/zn1;)F

    .line 175
    .line 176
    .line 177
    move-result v11

    .line 178
    iget v14, v8, Lׅ/zn1;->K:F

    .line 179
    .line 180
    mul-float v11, v11, v14

    .line 181
    .line 182
    iget v14, v8, Lׅ/zn1;->y:F

    .line 183
    .line 184
    sub-float/2addr v11, v14

    .line 185
    mul-float v11, v11, v1

    .line 186
    .line 187
    add-float/2addr v11, v14

    .line 188
    invoke-virtual {v9, v11}, Landroid/view/View;->setAlpha(F)V

    .line 189
    .line 190
    .line 191
    :cond_9
    const/high16 v11, 0x40000

    .line 192
    .line 193
    and-int/2addr v11, v15

    .line 194
    if-eqz v11, :cond_a

    .line 195
    .line 196
    iget v11, v8, Lׅ/zn1;->H:F

    .line 197
    .line 198
    iget v14, v8, Lׅ/zn1;->Р:F

    .line 199
    .line 200
    sub-float/2addr v14, v11

    .line 201
    mul-float v14, v14, v1

    .line 202
    .line 203
    add-float/2addr v14, v11

    .line 204
    invoke-virtual {v9, v14}, Landroid/view/View;->setScaleX(F)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v9, v14}, Landroid/view/View;->setScaleY(F)V

    .line 208
    .line 209
    .line 210
    :cond_a
    and-int/lit8 v11, v15, 0x7

    .line 211
    .line 212
    const/high16 p2, 0x80000

    .line 213
    .line 214
    const/high16 v14, 0x40000000    # 2.0f

    .line 215
    .line 216
    if-ne v11, v2, :cond_c

    .line 217
    .line 218
    sub-int v10, v12, v4

    .line 219
    .line 220
    sub-int v11, v6, v13

    .line 221
    .line 222
    invoke-static {v10, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 223
    .line 224
    .line 225
    move-result v10

    .line 226
    invoke-static {v11, v14}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 227
    .line 228
    .line 229
    move-result v11

    .line 230
    invoke-virtual {v9, v10, v11}, Landroid/view/View;->measure(II)V

    .line 231
    .line 232
    .line 233
    and-int v10, v15, p2

    .line 234
    .line 235
    if-eqz v10, :cond_b

    .line 236
    .line 237
    const/4 v10, 0x0

    .line 238
    invoke-virtual {v9, v10}, Landroid/view/View;->setTranslationX(F)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v9, v10}, Landroid/view/View;->setTranslationY(F)V

    .line 242
    .line 243
    .line 244
    :cond_b
    const/4 v14, 0x1

    .line 245
    move v10, v4

    .line 246
    move v11, v13

    .line 247
    move v13, v6

    .line 248
    invoke-static/range {v9 .. v14}, Lׅ/do1;->m(Landroid/view/View;IIIIZ)V

    .line 249
    .line 250
    .line 251
    const/4 v2, 0x0

    .line 252
    goto/16 :goto_5

    .line 253
    .line 254
    :cond_c
    const/4 v2, 0x3

    .line 255
    if-ne v11, v2, :cond_f

    .line 256
    .line 257
    const/high16 v2, 0x10000

    .line 258
    .line 259
    and-int v16, v15, v2

    .line 260
    .line 261
    if-nez v16, :cond_f

    .line 262
    .line 263
    const/high16 p3, 0x10000

    .line 264
    .line 265
    iget v2, v8, Lׅ/zn1;->B:F

    .line 266
    .line 267
    cmpl-float v2, v1, v2

    .line 268
    .line 269
    if-ltz v2, :cond_f

    .line 270
    .line 271
    const/high16 v2, 0x400000

    .line 272
    .line 273
    and-int/2addr v2, v15

    .line 274
    if-eqz v2, :cond_d

    .line 275
    .line 276
    move-object v2, v9

    .line 277
    check-cast v2, Lׅ/wn1;

    .line 278
    .line 279
    check-cast v2, Lcom/auris/widget/base/MarqueeFastTextView;

    .line 280
    .line 281
    iget-object v11, v2, Lcom/auris/widget/base/FastTextView;->p0:Lׅ/a50;

    .line 282
    .line 283
    if-eqz v11, :cond_d

    .line 284
    .line 285
    iget v14, v2, Lcom/auris/widget/base/FastTextView;->x:I

    .line 286
    .line 287
    iget v11, v11, Lׅ/a50;->H:I

    .line 288
    .line 289
    if-eq v14, v11, :cond_d

    .line 290
    .line 291
    iput v11, v2, Lcom/auris/widget/base/FastTextView;->x:I

    .line 292
    .line 293
    invoke-virtual {v2}, Lcom/auris/widget/base/FastTextView;->forceLayout()V

    .line 294
    .line 295
    .line 296
    :cond_d
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    invoke-virtual {v10}, Landroid/graphics/Rect;->height()I

    .line 301
    .line 302
    .line 303
    move-result v10

    .line 304
    const/high16 v11, 0x40000000    # 2.0f

    .line 305
    .line 306
    invoke-static {v2, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    invoke-static {v10, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 311
    .line 312
    .line 313
    move-result v10

    .line 314
    invoke-virtual {v9, v2, v10}, Landroid/view/View;->measure(II)V

    .line 315
    .line 316
    .line 317
    iget v2, v8, Lׅ/zn1;->A:I

    .line 318
    .line 319
    or-int v2, v2, p3

    .line 320
    .line 321
    iput v2, v8, Lׅ/zn1;->A:I

    .line 322
    .line 323
    and-int v2, v15, p2

    .line 324
    .line 325
    if-eqz v2, :cond_e

    .line 326
    .line 327
    const/4 v2, 0x0

    .line 328
    invoke-virtual {v9, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v9, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 332
    .line 333
    .line 334
    goto :goto_4

    .line 335
    :cond_e
    const/4 v2, 0x0

    .line 336
    :goto_4
    const/4 v14, 0x1

    .line 337
    move v10, v4

    .line 338
    move v11, v13

    .line 339
    move v13, v6

    .line 340
    invoke-static/range {v9 .. v14}, Lׅ/do1;->m(Landroid/view/View;IIIIZ)V

    .line 341
    .line 342
    .line 343
    goto :goto_5

    .line 344
    :cond_f
    move v10, v4

    .line 345
    const/4 v2, 0x0

    .line 346
    const/4 v4, 0x4

    .line 347
    if-eq v11, v4, :cond_12

    .line 348
    .line 349
    and-int v4, v15, p2

    .line 350
    .line 351
    if-eqz v4, :cond_11

    .line 352
    .line 353
    const/high16 v4, 0x100000

    .line 354
    .line 355
    and-int/2addr v4, v15

    .line 356
    if-eqz v4, :cond_10

    .line 357
    .line 358
    const/4 v14, 0x0

    .line 359
    move v11, v13

    .line 360
    move v13, v6

    .line 361
    invoke-static/range {v9 .. v14}, Lׅ/do1;->m(Landroid/view/View;IIIIZ)V

    .line 362
    .line 363
    .line 364
    iget v4, v8, Lׅ/zn1;->A:I

    .line 365
    .line 366
    const v6, -0x100001

    .line 367
    .line 368
    .line 369
    and-int/2addr v4, v6

    .line 370
    iput v4, v8, Lׅ/zn1;->A:I

    .line 371
    .line 372
    goto :goto_5

    .line 373
    :cond_10
    move v11, v13

    .line 374
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    sub-int v4, v10, v4

    .line 379
    .line 380
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 381
    .line 382
    .line 383
    move-result v6

    .line 384
    sub-int v13, v11, v6

    .line 385
    .line 386
    int-to-float v4, v4

    .line 387
    invoke-virtual {v9, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 388
    .line 389
    .line 390
    int-to-float v4, v13

    .line 391
    invoke-virtual {v9, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 392
    .line 393
    .line 394
    goto :goto_5

    .line 395
    :cond_11
    move v11, v13

    .line 396
    move v13, v6

    .line 397
    const/4 v14, 0x0

    .line 398
    invoke-static/range {v9 .. v14}, Lׅ/do1;->m(Landroid/view/View;IIIIZ)V

    .line 399
    .line 400
    .line 401
    :cond_12
    :goto_5
    const/high16 v4, 0x200000

    .line 402
    .line 403
    and-int/2addr v4, v15

    .line 404
    if-eqz v4, :cond_14

    .line 405
    .line 406
    check-cast v9, Lׅ/tn1;

    .line 407
    .line 408
    invoke-interface {v9, v8, v1}, Lׅ/tn1;->V0(Lׅ/zn1;F)V

    .line 409
    .line 410
    .line 411
    goto :goto_6

    .line 412
    :cond_13
    const/4 v2, 0x0

    .line 413
    :cond_14
    :goto_6
    add-int/lit8 v7, v7, 0x1

    .line 414
    .line 415
    const/4 v2, 0x2

    .line 416
    const/4 v4, 0x0

    .line 417
    goto/16 :goto_3

    .line 418
    .line 419
    :cond_15
    iget-object v1, v0, Lׅ/do1;->p:Lׅ/sm0;

    .line 420
    .line 421
    if-eqz v1, :cond_17

    .line 422
    .line 423
    iget-object v2, v1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 424
    .line 425
    check-cast v2, [Lׅ/my1;

    .line 426
    .line 427
    iget v1, v1, Lׅ/oy;->A:I

    .line 428
    .line 429
    const/4 v6, 0x0

    .line 430
    :goto_7
    if-ge v6, v1, :cond_17

    .line 431
    .line 432
    aget-object v3, v2, v6

    .line 433
    .line 434
    if-eqz v3, :cond_16

    .line 435
    .line 436
    iget-object v3, v3, Lׅ/my1;->B:Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 437
    .line 438
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    .line 439
    .line 440
    .line 441
    :cond_16
    add-int/lit8 v6, v6, 0x1

    .line 442
    .line 443
    goto :goto_7

    .line 444
    :cond_17
    :goto_8
    return-void
.end method

.method public final s([IZ)I
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_8

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_3

    .line 8
    :cond_0
    iget-object v1, p0, Lׅ/do1;->c:Landroid/util/SparseIntArray;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    new-instance v1, Landroid/util/SparseIntArray;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/util/SparseIntArray;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lׅ/do1;->c:Landroid/util/SparseIntArray;

    .line 18
    .line 19
    :cond_1
    array-length v2, p1

    .line 20
    const/4 v3, 0x4

    .line 21
    if-le v2, v3, :cond_2

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    :cond_2
    const/4 v3, 0x0

    .line 25
    :goto_0
    if-ge v0, v2, :cond_7

    .line 26
    .line 27
    aget v4, p1, v0

    .line 28
    .line 29
    if-eqz v4, :cond_5

    .line 30
    .line 31
    const/4 v5, -0x1

    .line 32
    invoke-virtual {v1, v4, v5}, Landroid/util/SparseIntArray;->get(II)I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-ne v6, v5, :cond_4

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/util/SparseIntArray;->size()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/16 v5, 0x20

    .line 43
    .line 44
    if-lt v6, v5, :cond_3

    .line 45
    .line 46
    const-string p1, "SceneViewGroupHelper"

    .line 47
    .line 48
    const-string p2, "too many unique stateAnim states (max=32)"

    .line 49
    .line 50
    invoke-static {p1, p2}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return v3

    .line 54
    :cond_3
    invoke-virtual {v1, v4, v6}, Landroid/util/SparseIntArray;->put(II)V

    .line 55
    .line 56
    .line 57
    :cond_4
    const/4 v4, 0x1

    .line 58
    shl-int/2addr v4, v6

    .line 59
    or-int/2addr v3, v4

    .line 60
    goto :goto_1

    .line 61
    :cond_5
    if-eqz p2, :cond_6

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_6
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_7
    :goto_2
    return v3

    .line 68
    :cond_8
    :goto_3
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " scene="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget v3, p0, Lׅ/do1;->X:I

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    const-string v2, "<zero scene>"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v4, -0x1

    .line 32
    if-ne v3, v4, :cond_1

    .line 33
    .line 34
    const-string v2, "<bad -1 scene>"

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {v2, v3}, Lcom/auris/utils/AUtils;->h(Landroid/content/Context;I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, " state="

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget v2, p0, Lׅ/do1;->B:I

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, " ratio="

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget v2, p0, Lׅ/do1;->A:F

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, " vg="

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    return-object v0
.end method

.method public final x(IFII)Z
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    cmpg-float v0, p2, v0

    .line 4
    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lׅ/do1;->f(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    move-object v2, p0

    .line 18
    move v3, p1

    .line 19
    move v6, p3

    .line 20
    move v7, p4

    .line 21
    invoke-virtual/range {v2 .. v8}, Lׅ/do1;->p(IZZIIZ)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ne p1, v1, :cond_1

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v3, 0x1

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    move-object v2, p0

    .line 33
    move v5, p2

    .line 34
    invoke-virtual/range {v2 .. v8}, Lׅ/do1;->у(ZFFIFLׅ/sn1;)V

    .line 35
    .line 36
    .line 37
    return v1

    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public final y([IFLׅ/X;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/do1;->b:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string p2, "animToStateAnim !mSupportsStateAnims mViewGroup="

    .line 9
    .line 10
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string p2, "SceneViewGroupHelper"

    .line 23
    .line 24
    invoke-static {p2, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p0, p1, v0, v1}, Lׅ/do1;->О([IZLandroid/view/ViewGroup;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lׅ/do1;->K:Lׅ/К;

    .line 33
    .line 34
    const/high16 v0, 0x3f800000    # 1.0f

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    new-instance p1, Lׅ/К;

    .line 39
    .line 40
    const/4 v1, 0x6

    .line 41
    invoke-direct {p1, v1, p0}, Lׅ/К;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lׅ/do1;->K:Lׅ/К;

    .line 45
    .line 46
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 47
    .line 48
    invoke-direct {v1, v0}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 49
    .line 50
    .line 51
    iput-object v1, p1, Lׅ/h5;->B:Landroid/animation/TimeInterpolator;

    .line 52
    .line 53
    const-wide v1, 0x3f1a36e2eb1c432dL    # 1.0E-4

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v1, v2}, Lׅ/h5;->х(D)V

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-virtual {p1}, Lׅ/К;->B()Lׅ/h5;

    .line 62
    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    cmpg-float v1, p2, v1

    .line 66
    .line 67
    if-gtz v1, :cond_2

    .line 68
    .line 69
    const/high16 p2, 0x3f800000    # 1.0f

    .line 70
    .line 71
    :cond_2
    iput-object p3, p0, Lׅ/do1;->H:Lׅ/X;

    .line 72
    .line 73
    const/high16 p3, 0x447a0000    # 1000.0f

    .line 74
    .line 75
    mul-float p2, p2, p3

    .line 76
    .line 77
    const/high16 p3, 0x3f000000    # 0.5f

    .line 78
    .line 79
    add-float/2addr p2, p3

    .line 80
    float-to-int p2, p2

    .line 81
    int-to-long p2, p2

    .line 82
    invoke-virtual {p1, p2, p3}, Lׅ/h5;->X(J)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final В(Lׅ/qn1;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/do1;->р:Lׅ/sm0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lׅ/sm0;

    .line 8
    .line 9
    const-class v3, Lׅ/qn1;

    .line 10
    .line 11
    invoke-direct {v0, v2, v1, v3}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/do1;->р:Lׅ/sm0;

    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    instance-of v0, p1, Lׅ/my1;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    check-cast p1, Lׅ/my1;

    .line 24
    .line 25
    iget-object v0, p0, Lׅ/do1;->p:Lׅ/sm0;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    new-instance v0, Lׅ/sm0;

    .line 30
    .line 31
    const-class v3, Lׅ/my1;

    .line 32
    .line 33
    invoke-direct {v0, v2, v1, v3}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lׅ/do1;->p:Lׅ/sm0;

    .line 37
    .line 38
    :cond_1
    invoke-virtual {v0, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final К(Landroid/view/View;[IF)Z
    .locals 7

    .line 1
    const v0, 0x7f0d0134

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lׅ/bo1;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto :goto_3

    .line 15
    :cond_0
    check-cast v0, Lׅ/bo1;

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/do1;->С:Lׅ/oy;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    iget v4, v1, Lׅ/oy;->A:I

    .line 22
    .line 23
    iget-object v5, v1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v5, [Lׅ/ex1;

    .line 26
    .line 27
    sub-int/2addr v4, v3

    .line 28
    :goto_0
    if-ltz v4, :cond_2

    .line 29
    .line 30
    aget-object v6, v5, v4

    .line 31
    .line 32
    iget-object v6, v6, Lׅ/ex1;->B:Landroid/view/View;

    .line 33
    .line 34
    if-ne v6, p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Lׅ/oy;->х(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    add-int/lit8 v4, v4, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    :goto_1
    invoke-virtual {p0, p2, v3}, Lׅ/do1;->s([IZ)I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    invoke-static {v0, p2}, Lׅ/do1;->k(Lׅ/bo1;I)Lׅ/ex1;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    if-eqz p2, :cond_6

    .line 52
    .line 53
    iget-object v1, v0, Lׅ/bo1;->х:Lׅ/ex1;

    .line 54
    .line 55
    iget-object v2, v0, Lׅ/bo1;->А:Lׅ/ex1;

    .line 56
    .line 57
    if-ne p2, v2, :cond_3

    .line 58
    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    iget v1, v1, Lׅ/ex1;->a:I

    .line 62
    .line 63
    iput v1, p2, Lׅ/ex1;->a:I

    .line 64
    .line 65
    :cond_3
    iget-object v1, v0, Lׅ/bo1;->A:Lׅ/o61;

    .line 66
    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    invoke-virtual {v1}, Lׅ/h5;->B()Lׅ/h5;

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    new-instance v1, Lׅ/o61;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Lׅ/o61;-><init>(Lׅ/do1;)V

    .line 76
    .line 77
    .line 78
    iput-object v1, v0, Lׅ/bo1;->A:Lׅ/o61;

    .line 79
    .line 80
    :goto_2
    iput-object p2, v0, Lׅ/bo1;->х:Lׅ/ex1;

    .line 81
    .line 82
    iput-object p2, v1, Lׅ/o61;->р:Ljava/lang/Object;

    .line 83
    .line 84
    invoke-static {v3, p2}, Lׅ/do1;->P(ZLׅ/ex1;)V

    .line 85
    .line 86
    .line 87
    instance-of p2, p1, Lׅ/xn1;

    .line 88
    .line 89
    if-eqz p2, :cond_5

    .line 90
    .line 91
    check-cast p1, Lׅ/xn1;

    .line 92
    .line 93
    :cond_5
    move-object v2, v0

    .line 94
    :cond_6
    :goto_3
    if-eqz v2, :cond_9

    .line 95
    .line 96
    iget-object p1, v2, Lׅ/bo1;->A:Lׅ/o61;

    .line 97
    .line 98
    if-eqz p1, :cond_9

    .line 99
    .line 100
    iget-object p2, p1, Lׅ/o61;->р:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast p2, Lׅ/ex1;

    .line 103
    .line 104
    if-eqz p2, :cond_9

    .line 105
    .line 106
    iget p2, p2, Lׅ/ex1;->a:I

    .line 107
    .line 108
    if-gtz p2, :cond_8

    .line 109
    .line 110
    const/4 p2, 0x0

    .line 111
    cmpg-float p2, p3, p2

    .line 112
    .line 113
    if-gtz p2, :cond_7

    .line 114
    .line 115
    const/high16 p3, 0x3f800000    # 1.0f

    .line 116
    .line 117
    :cond_7
    const/high16 p2, 0x447a0000    # 1000.0f

    .line 118
    .line 119
    mul-float p3, p3, p2

    .line 120
    .line 121
    float-to-int p2, p3

    .line 122
    :cond_8
    int-to-long p2, p2

    .line 123
    invoke-virtual {p1, p2, p3}, Lׅ/h5;->X(J)V

    .line 124
    .line 125
    .line 126
    return v3

    .line 127
    :cond_9
    const/4 p1, 0x0

    .line 128
    return p1
.end method

.method public final Н(ILׅ/oy;Z)V
    .locals 7

    .line 1
    iget v0, p2, Lׅ/oy;->A:I

    .line 2
    .line 3
    iget-object p2, p2, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p2, [Lׅ/zn1;

    .line 6
    .line 7
    iget v1, p0, Lׅ/do1;->x:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_2

    .line 11
    .line 12
    aget-object v3, p2, v2

    .line 13
    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    iget-object v4, v3, Lׅ/zn1;->O:Landroid/view/View;

    .line 17
    .line 18
    instance-of v5, v4, Lׅ/un1;

    .line 19
    .line 20
    if-eqz v5, :cond_1

    .line 21
    .line 22
    move-object v5, v4

    .line 23
    check-cast v5, Lׅ/un1;

    .line 24
    .line 25
    instance-of v6, v4, Lׅ/vn1;

    .line 26
    .line 27
    if-eqz v6, :cond_0

    .line 28
    .line 29
    check-cast v4, Lׅ/vn1;

    .line 30
    .line 31
    check-cast v4, Lcom/auris/widget/base/FastTextView;

    .line 32
    .line 33
    invoke-virtual {v4, p3}, Lcom/auris/widget/base/FastTextView;->l(Z)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-interface {v5, v3, p3, p1, v1}, Lׅ/un1;->N(Lׅ/zn1;ZII)V

    .line 37
    .line 38
    .line 39
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-void
.end method

.method public final О([IZLandroid/view/ViewGroup;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p3, :cond_3

    .line 4
    .line 5
    iget-object p3, p0, Lׅ/do1;->с:[I

    .line 6
    .line 7
    if-eqz p3, :cond_2

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    array-length v2, p3

    .line 12
    array-length v3, p1

    .line 13
    if-le v2, v3, :cond_0

    .line 14
    .line 15
    array-length v2, p1

    .line 16
    :cond_0
    invoke-static {p1, v0, p3, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 17
    .line 18
    .line 19
    :goto_0
    array-length v3, p3

    .line 20
    if-ge v2, v3, :cond_2

    .line 21
    .line 22
    aput v0, p3, v2

    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p3, v0}, Ljava/util/Arrays;->fill([II)V

    .line 28
    .line 29
    .line 30
    :cond_2
    iget-object p3, p0, Lׅ/do1;->O:Lׅ/oy;

    .line 31
    .line 32
    iput-object p3, p0, Lׅ/do1;->С:Lׅ/oy;

    .line 33
    .line 34
    iget-object v2, p0, Lׅ/do1;->P:Landroid/view/ViewGroup;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    if-eqz p2, :cond_9

    .line 38
    .line 39
    iget-object v2, p0, Lׅ/do1;->о:Lׅ/oy;

    .line 40
    .line 41
    if-nez v2, :cond_4

    .line 42
    .line 43
    new-instance v2, Lׅ/oy;

    .line 44
    .line 45
    const/16 v3, 0x10

    .line 46
    .line 47
    const-class v4, Lׅ/ex1;

    .line 48
    .line 49
    invoke-direct {v2, v1, v3, v4}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    iput-object v2, p0, Lׅ/do1;->о:Lׅ/oy;

    .line 53
    .line 54
    :cond_4
    move-object v5, v2

    .line 55
    move-object v2, p3

    .line 56
    move-object p3, v5

    .line 57
    :goto_1
    invoke-virtual {p3}, Lׅ/oy;->clear()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p1, v1}, Lׅ/do1;->s([IZ)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    invoke-static {p1, v2, p3}, Lׅ/do1;->o(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 65
    .line 66
    .line 67
    iget p1, p3, Lׅ/oy;->A:I

    .line 68
    .line 69
    if-nez p1, :cond_5

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_5
    iget-object v2, p0, Lׅ/do1;->K:Lׅ/К;

    .line 73
    .line 74
    if-eqz v2, :cond_6

    .line 75
    .line 76
    invoke-virtual {v2}, Lׅ/К;->B()Lׅ/h5;

    .line 77
    .line 78
    .line 79
    :cond_6
    xor-int/2addr p2, v1

    .line 80
    iget-object p3, p3, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p3, [Lׅ/ex1;

    .line 83
    .line 84
    :goto_2
    if-ge v0, p1, :cond_8

    .line 85
    .line 86
    aget-object v1, p3, v0

    .line 87
    .line 88
    if-eqz v1, :cond_7

    .line 89
    .line 90
    invoke-static {p2, v1}, Lׅ/do1;->P(ZLׅ/ex1;)V

    .line 91
    .line 92
    .line 93
    :cond_7
    add-int/lit8 v0, v0, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_8
    :goto_3
    return-void

    .line 97
    :cond_9
    new-instance p1, Ljava/lang/RuntimeException;

    .line 98
    .line 99
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 100
    .line 101
    .line 102
    throw p1
.end method

.method public Р(Landroid/view/ViewGroup;II)V
    .locals 5

    .line 1
    const/4 v0, -0x1

    .line 2
    const/high16 v1, 0x40000000    # 2.0f

    .line 3
    .line 4
    if-eq p2, v0, :cond_0

    .line 5
    .line 6
    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {p3, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->measure(II)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0, v0, p2, p3}, Landroid/view/ViewGroup;->layout(IIII)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-nez p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-nez p2, :cond_1

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    sub-int v3, v0, p2

    .line 58
    .line 59
    invoke-static {v3, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    sub-int v4, v2, p3

    .line 64
    .line 65
    invoke-static {v4, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {p1, v3, v1}, Landroid/view/View;->measure(II)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p2, p3, v0, v2}, Landroid/view/ViewGroup;->layout(IIII)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final Х(ZFLׅ/sn1;)V
    .locals 7

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move v3, p2

    .line 7
    move-object v6, p3

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->х(ZFFIFLׅ/sn1;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public о(ILandroid/view/ViewGroup;Lׅ/oy;)Lׅ/oy;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f0d0133

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p3}, Lׅ/oy;->clear()V

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2, p3}, Lׅ/do1;->C(ILandroid/view/ViewGroup;Lׅ/oy;)V

    .line 10
    .line 11
    .line 12
    return-object p3
.end method

.method public final р(IZ)Z
    .locals 7

    .line 1
    const/4 v5, -0x1

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v4, -0x1

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move v3, p2

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->p(IZZIIZ)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 p2, 0x1

    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    return p2

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final с(Lׅ/ex1;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lׅ/ex1;->B:Landroid/view/View;

    .line 2
    .line 3
    iget v1, p1, Lׅ/ex1;->A:I

    .line 4
    .line 5
    and-int/lit16 v2, v1, 0x1000

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lׅ/do1;->j(Lׅ/ex1;)F

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 14
    .line 15
    .line 16
    :cond_0
    and-int/lit16 v2, v1, 0x2000

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    iget v2, p1, Lׅ/ex1;->x:F

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleX(F)V

    .line 23
    .line 24
    .line 25
    :cond_1
    and-int/lit16 v2, v1, 0x4000

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget v2, p1, Lׅ/ex1;->y:F

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleY(F)V

    .line 32
    .line 33
    .line 34
    :cond_2
    const/high16 v2, 0x20000

    .line 35
    .line 36
    and-int/2addr v2, v1

    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    iget v2, p1, Lׅ/ex1;->P:F

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Landroid/view/View;->setRotation(F)V

    .line 42
    .line 43
    .line 44
    :cond_3
    const/high16 v2, 0x40000

    .line 45
    .line 46
    and-int/2addr v2, v1

    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    iget v2, p1, Lׅ/ex1;->р:F

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Landroid/view/View;->setRotationX(F)V

    .line 52
    .line 53
    .line 54
    :cond_4
    const/high16 v2, 0x80000

    .line 55
    .line 56
    and-int/2addr v2, v1

    .line 57
    if-eqz v2, :cond_5

    .line 58
    .line 59
    iget v2, p1, Lׅ/ex1;->p:F

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Landroid/view/View;->setRotationY(F)V

    .line 62
    .line 63
    .line 64
    :cond_5
    const v2, 0x8000

    .line 65
    .line 66
    .line 67
    and-int/2addr v2, v1

    .line 68
    if-eqz v2, :cond_6

    .line 69
    .line 70
    iget v2, p1, Lׅ/ex1;->K:F

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 73
    .line 74
    .line 75
    :cond_6
    const/high16 v2, 0x10000

    .line 76
    .line 77
    and-int/2addr v2, v1

    .line 78
    if-eqz v2, :cond_7

    .line 79
    .line 80
    iget v2, p1, Lׅ/ex1;->H:F

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 83
    .line 84
    .line 85
    :cond_7
    const/high16 v2, 0x100000

    .line 86
    .line 87
    and-int/2addr v1, v2

    .line 88
    if-eqz v1, :cond_8

    .line 89
    .line 90
    iget v1, p1, Lׅ/ex1;->Р:F

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationZ(F)V

    .line 93
    .line 94
    .line 95
    :cond_8
    iget v1, p1, Lׅ/ex1;->e:I

    .line 96
    .line 97
    if-nez v1, :cond_9

    .line 98
    .line 99
    const/4 v2, 0x0

    .line 100
    iput v2, p1, Lׅ/ex1;->A:I

    .line 101
    .line 102
    :cond_9
    iget-object v2, p1, Lׅ/ex1;->d:Lׅ/co1;

    .line 103
    .line 104
    if-nez v1, :cond_a

    .line 105
    .line 106
    if-eqz v2, :cond_a

    .line 107
    .line 108
    iget-object v1, v2, Lׅ/co1;->В:Lׅ/ex1;

    .line 109
    .line 110
    if-ne v1, p1, :cond_a

    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    iput-object v1, v2, Lׅ/co1;->В:Lׅ/ex1;

    .line 114
    .line 115
    iput-object v1, p1, Lׅ/ex1;->d:Lׅ/co1;

    .line 116
    .line 117
    :cond_a
    instance-of p1, v0, Lׅ/xn1;

    .line 118
    .line 119
    if-eqz p1, :cond_b

    .line 120
    .line 121
    check-cast v0, Lׅ/xn1;

    .line 122
    .line 123
    check-cast v0, Lcom/auris/widget/list/ListIndexerPopupView;

    .line 124
    .line 125
    iget p1, v0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 126
    .line 127
    if-nez p1, :cond_b

    .line 128
    .line 129
    const/4 p1, 0x4

    .line 130
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    :cond_b
    return-void
.end method

.method public final у(ZFFIFLׅ/sn1;)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/do1;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_5

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/do1;->Р:Lׅ/ao1;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lׅ/ao1;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lׅ/ao1;-><init>(Lׅ/do1;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/do1;->Р:Lׅ/ao1;

    .line 17
    .line 18
    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    .line 19
    .line 20
    const/high16 v3, 0x40000000    # 2.0f

    .line 21
    .line 22
    invoke-direct {v2, v3}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v0, Lׅ/h5;->B:Landroid/animation/TimeInterpolator;

    .line 26
    .line 27
    const-wide v2, 0x3f1a36e2eb1c432dL    # 1.0E-4

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v2, v3}, Lׅ/h5;->х(D)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iput v1, v0, Lׅ/ao1;->р:I

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    iput v1, v0, Lׅ/ao1;->p:F

    .line 39
    .line 40
    invoke-virtual {v0}, Lׅ/ao1;->B()Lׅ/h5;

    .line 41
    .line 42
    .line 43
    xor-int/lit8 v2, p1, 0x1

    .line 44
    .line 45
    iput-boolean v2, p0, Lׅ/do1;->y:Z

    .line 46
    .line 47
    const/high16 v2, 0x41200000    # 10.0f

    .line 48
    .line 49
    cmpl-float v3, p2, v2

    .line 50
    .line 51
    if-lez v3, :cond_1

    .line 52
    .line 53
    const/high16 p2, 0x41200000    # 10.0f

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    cmpg-float v2, p2, v1

    .line 57
    .line 58
    if-gez v2, :cond_2

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    :cond_2
    :goto_0
    const/high16 v2, 0x3f800000    # 1.0f

    .line 62
    .line 63
    cmpg-float v3, p3, v1

    .line 64
    .line 65
    if-gtz v3, :cond_3

    .line 66
    .line 67
    const/high16 p3, 0x3f800000    # 1.0f

    .line 68
    .line 69
    :cond_3
    div-float p3, v2, p3

    .line 70
    .line 71
    add-float/2addr p3, p2

    .line 72
    div-float p2, v2, p3

    .line 73
    .line 74
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    iput-object p6, v0, Lׅ/ao1;->P:Lׅ/sn1;

    .line 79
    .line 80
    iput p4, v0, Lׅ/ao1;->р:I

    .line 81
    .line 82
    iput p5, v0, Lׅ/ao1;->p:F

    .line 83
    .line 84
    iget p3, p0, Lׅ/do1;->A:F

    .line 85
    .line 86
    iput p3, v0, Lׅ/ao1;->О:F

    .line 87
    .line 88
    if-eqz p1, :cond_4

    .line 89
    .line 90
    const/high16 v1, 0x3f800000    # 1.0f

    .line 91
    .line 92
    :cond_4
    iput v1, v0, Lׅ/ao1;->O:F

    .line 93
    .line 94
    iput-boolean p1, v0, Lׅ/ao1;->о:Z

    .line 95
    .line 96
    const/high16 p1, 0x447a0000    # 1000.0f

    .line 97
    .line 98
    mul-float p2, p2, p1

    .line 99
    .line 100
    const/high16 p1, 0x3f000000    # 0.5f

    .line 101
    .line 102
    add-float/2addr p2, p1

    .line 103
    float-to-long p1, p2

    .line 104
    invoke-virtual {v0, p1, p2}, Lׅ/h5;->X(J)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_5
    if-eqz p6, :cond_6

    .line 109
    .line 110
    iget p2, p0, Lׅ/do1;->X:I

    .line 111
    .line 112
    xor-int/2addr p1, v2

    .line 113
    invoke-interface {p6, p2, p1, v1}, Lׅ/sn1;->F(IZZ)V

    .line 114
    .line 115
    .line 116
    :cond_6
    return-void
.end method

.method public final х(ZFFIFLׅ/sn1;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p3, v0

    .line 3
    .line 4
    if-gtz v0, :cond_1

    .line 5
    .line 6
    xor-int/lit8 p1, p1, 0x1

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p0, p2, p1}, Lׅ/do1;->b(ZZ)Z

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    if-eqz p6, :cond_0

    .line 16
    .line 17
    iget p3, p0, Lׅ/do1;->X:I

    .line 18
    .line 19
    invoke-interface {p6, p3, p1, p2}, Lׅ/sn1;->F(IZZ)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    move-object v0, p0

    .line 24
    move v1, p1

    .line 25
    move v2, p2

    .line 26
    move v3, p3

    .line 27
    move v4, p4

    .line 28
    move v5, p5

    .line 29
    move-object v6, p6

    .line 30
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->у(ZFFIFLׅ/sn1;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
