.class public final Lׅ/f2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/et0;


# instance fields
.field public A:Landroid/content/Context;

.field public final B:Landroid/content/Context;

.field public H:Lׅ/e2;

.field public final K:I

.field public final O:Landroid/util/SparseBooleanArray;

.field public P:Z

.field public X:Lׅ/ts0;

.field public p:I

.field public final x:Landroid/view/LayoutInflater;

.field public final y:I

.field public О:I

.field public Р:Z

.field public р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/f2;->B:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lׅ/f2;->x:Landroid/view/LayoutInflater;

    .line 11
    .line 12
    const p1, 0x7f040006

    .line 13
    .line 14
    .line 15
    iput p1, p0, Lׅ/f2;->y:I

    .line 16
    .line 17
    const p1, 0x7f040005

    .line 18
    .line 19
    .line 20
    iput p1, p0, Lׅ/f2;->K:I

    .line 21
    .line 22
    new-instance p1, Landroid/util/SparseBooleanArray;

    .line 23
    .line 24
    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/f2;->O:Landroid/util/SparseBooleanArray;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    throw v0
.end method

.method public final B(Lׅ/hy1;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lׅ/ts0;->hasVisibleItems()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    :goto_0
    iget-object p1, p1, Lׅ/hy1;->e:Lׅ/ts0;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/f2;->X:Lׅ/ts0;

    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    check-cast p1, Lׅ/hy1;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    return v1
.end method

.method public final А(Landroid/content/Context;Lׅ/ts0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lׅ/f2;->A:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lׅ/f2;->X:Lׅ/ts0;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iget-boolean v0, p0, Lׅ/f2;->P:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lׅ/f2;->Р:Z

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    div-int/2addr v0, v1

    .line 31
    iput v0, p0, Lׅ/f2;->р:I

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget v0, p1, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 42
    .line 43
    iget v2, p1, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 44
    .line 45
    iget p1, p1, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 46
    .line 47
    const/16 v3, 0x258

    .line 48
    .line 49
    if-gt p1, v3, :cond_6

    .line 50
    .line 51
    if-gt v0, v3, :cond_6

    .line 52
    .line 53
    const/16 p1, 0x2d0

    .line 54
    .line 55
    const/16 v3, 0x3c0

    .line 56
    .line 57
    if-le v0, v3, :cond_1

    .line 58
    .line 59
    if-gt v2, p1, :cond_6

    .line 60
    .line 61
    :cond_1
    if-le v0, p1, :cond_2

    .line 62
    .line 63
    if-le v2, v3, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/16 p1, 0x1f4

    .line 67
    .line 68
    if-ge v0, p1, :cond_5

    .line 69
    .line 70
    const/16 p1, 0x1e0

    .line 71
    .line 72
    const/16 v3, 0x280

    .line 73
    .line 74
    if-le v0, v3, :cond_3

    .line 75
    .line 76
    if-gt v2, p1, :cond_5

    .line 77
    .line 78
    :cond_3
    if-le v0, p1, :cond_4

    .line 79
    .line 80
    if-le v2, v3, :cond_4

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    const/16 p1, 0x168

    .line 84
    .line 85
    if-lt v0, p1, :cond_7

    .line 86
    .line 87
    const/4 v1, 0x3

    .line 88
    goto :goto_2

    .line 89
    :cond_5
    :goto_0
    const/4 v1, 0x4

    .line 90
    goto :goto_2

    .line 91
    :cond_6
    :goto_1
    const/4 v1, 0x5

    .line 92
    :cond_7
    :goto_2
    iput v1, p0, Lׅ/f2;->О:I

    .line 93
    .line 94
    iget p1, p0, Lׅ/f2;->р:I

    .line 95
    .line 96
    iget-boolean v0, p0, Lׅ/f2;->Р:Z

    .line 97
    .line 98
    if-eqz v0, :cond_9

    .line 99
    .line 100
    iget-object v0, p0, Lׅ/f2;->H:Lׅ/e2;

    .line 101
    .line 102
    if-nez v0, :cond_8

    .line 103
    .line 104
    new-instance v0, Lׅ/e2;

    .line 105
    .line 106
    iget-object v1, p0, Lׅ/f2;->B:Landroid/content/Context;

    .line 107
    .line 108
    invoke-direct {v0, p0, v1}, Lׅ/e2;-><init>(Lׅ/f2;Landroid/content/Context;)V

    .line 109
    .line 110
    .line 111
    iput-object v0, p0, Lׅ/f2;->H:Lׅ/e2;

    .line 112
    .line 113
    const/4 v0, 0x0

    .line 114
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iget-object v1, p0, Lׅ/f2;->H:Lׅ/e2;

    .line 119
    .line 120
    invoke-virtual {v1, v0, v0}, Landroid/view/View;->measure(II)V

    .line 121
    .line 122
    .line 123
    :cond_8
    iget-object v0, p0, Lׅ/f2;->H:Lׅ/e2;

    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    sub-int/2addr p1, v0

    .line 130
    goto :goto_3

    .line 131
    :cond_9
    const/4 v0, 0x0

    .line 132
    iput-object v0, p0, Lׅ/f2;->H:Lׅ/e2;

    .line 133
    .line 134
    :goto_3
    iput p1, p0, Lׅ/f2;->p:I

    .line 135
    .line 136
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 141
    .line 142
    return-void
.end method

.method public final В(Lׅ/ts0;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Х(Lׅ/ys0;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lׅ/ys0;->getActionView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lׅ/ys0;->B()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    .line 20
    .line 21
    throw v1

    .line 22
    :cond_0
    iget-object p1, p0, Lׅ/f2;->x:Landroid/view/LayoutInflater;

    .line 23
    .line 24
    iget v0, p0, Lׅ/f2;->K:I

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    new-instance p1, Ljava/lang/ClassCastException;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p1
.end method

.method public final х()Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/f2;->X:Lׅ/ts0;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/ts0;->K()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    iget v5, v0, Lׅ/f2;->О:I

    .line 20
    .line 21
    iget v6, v0, Lׅ/f2;->p:I

    .line 22
    .line 23
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 24
    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v9, 0x0

    .line 29
    const/4 v10, 0x0

    .line 30
    :goto_1
    const/4 v11, 0x2

    .line 31
    const/4 v12, 0x1

    .line 32
    if-ge v7, v4, :cond_3

    .line 33
    .line 34
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v13

    .line 38
    check-cast v13, Lׅ/ys0;

    .line 39
    .line 40
    iget v13, v13, Lׅ/ys0;->g:I

    .line 41
    .line 42
    and-int/lit8 v14, v13, 0x2

    .line 43
    .line 44
    if-ne v14, v11, :cond_1

    .line 45
    .line 46
    add-int/lit8 v9, v9, 0x1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    and-int/lit8 v11, v13, 0x1

    .line 50
    .line 51
    if-ne v11, v12, :cond_2

    .line 52
    .line 53
    add-int/lit8 v10, v10, 0x1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/4 v8, 0x1

    .line 57
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    iget-boolean v7, v0, Lׅ/f2;->Р:Z

    .line 61
    .line 62
    if-eqz v7, :cond_5

    .line 63
    .line 64
    if-nez v8, :cond_4

    .line 65
    .line 66
    add-int/2addr v10, v9

    .line 67
    if-le v10, v5, :cond_5

    .line 68
    .line 69
    :cond_4
    add-int/lit8 v5, v5, -0x1

    .line 70
    .line 71
    :cond_5
    sub-int/2addr v5, v9

    .line 72
    iget-object v7, v0, Lׅ/f2;->O:Landroid/util/SparseBooleanArray;

    .line 73
    .line 74
    invoke-virtual {v7}, Landroid/util/SparseBooleanArray;->clear()V

    .line 75
    .line 76
    .line 77
    const/4 v8, 0x0

    .line 78
    :goto_3
    if-ge v8, v4, :cond_10

    .line 79
    .line 80
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    check-cast v9, Lׅ/ys0;

    .line 85
    .line 86
    iget v10, v9, Lׅ/ys0;->g:I

    .line 87
    .line 88
    and-int/lit8 v13, v10, 0x2

    .line 89
    .line 90
    if-eq v13, v11, :cond_f

    .line 91
    .line 92
    and-int/lit8 v10, v10, 0x1

    .line 93
    .line 94
    if-ne v10, v12, :cond_e

    .line 95
    .line 96
    iget v10, v9, Lׅ/ys0;->A:I

    .line 97
    .line 98
    invoke-virtual {v7, v10}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    if-gtz v5, :cond_6

    .line 103
    .line 104
    if-eqz v13, :cond_7

    .line 105
    .line 106
    :cond_6
    if-lez v6, :cond_7

    .line 107
    .line 108
    const/4 v14, 0x1

    .line 109
    goto :goto_4

    .line 110
    :cond_7
    const/4 v14, 0x0

    .line 111
    :goto_4
    if-nez v14, :cond_d

    .line 112
    .line 113
    if-eqz v14, :cond_8

    .line 114
    .line 115
    if-eqz v10, :cond_8

    .line 116
    .line 117
    invoke-virtual {v7, v10, v12}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 118
    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_8
    if-eqz v13, :cond_b

    .line 122
    .line 123
    invoke-virtual {v7, v10, v3}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 124
    .line 125
    .line 126
    const/4 v13, 0x0

    .line 127
    :goto_5
    if-ge v13, v8, :cond_b

    .line 128
    .line 129
    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v15

    .line 133
    check-cast v15, Lׅ/ys0;

    .line 134
    .line 135
    const/16 v16, 0x0

    .line 136
    .line 137
    iget v2, v15, Lׅ/ys0;->A:I

    .line 138
    .line 139
    if-ne v2, v10, :cond_a

    .line 140
    .line 141
    iget v2, v15, Lׅ/ys0;->f:I

    .line 142
    .line 143
    const/16 v11, 0x20

    .line 144
    .line 145
    and-int/2addr v2, v11

    .line 146
    if-ne v2, v11, :cond_9

    .line 147
    .line 148
    add-int/lit8 v5, v5, 0x1

    .line 149
    .line 150
    :cond_9
    invoke-virtual {v15, v3}, Lׅ/ys0;->А(Z)V

    .line 151
    .line 152
    .line 153
    :cond_a
    add-int/lit8 v13, v13, 0x1

    .line 154
    .line 155
    const/4 v11, 0x2

    .line 156
    goto :goto_5

    .line 157
    :cond_b
    :goto_6
    const/16 v16, 0x0

    .line 158
    .line 159
    if-eqz v14, :cond_c

    .line 160
    .line 161
    add-int/lit8 v5, v5, -0x1

    .line 162
    .line 163
    :cond_c
    invoke-virtual {v9, v14}, Lׅ/ys0;->А(Z)V

    .line 164
    .line 165
    .line 166
    goto :goto_7

    .line 167
    :cond_d
    const/16 v16, 0x0

    .line 168
    .line 169
    invoke-virtual {v0, v9}, Lׅ/f2;->Х(Lׅ/ys0;)V

    .line 170
    .line 171
    .line 172
    throw v16

    .line 173
    :cond_e
    const/16 v16, 0x0

    .line 174
    .line 175
    invoke-virtual {v9, v3}, Lׅ/ys0;->А(Z)V

    .line 176
    .line 177
    .line 178
    :goto_7
    add-int/lit8 v8, v8, 0x1

    .line 179
    .line 180
    const/4 v11, 0x2

    .line 181
    goto :goto_3

    .line 182
    :cond_f
    const/16 v16, 0x0

    .line 183
    .line 184
    invoke-virtual {v0, v9}, Lׅ/f2;->Х(Lׅ/ys0;)V

    .line 185
    .line 186
    .line 187
    throw v16

    .line 188
    :cond_10
    return v12
.end method
