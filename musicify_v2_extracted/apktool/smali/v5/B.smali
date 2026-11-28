.class public abstract Lv5/B;
.super Lv5/p;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv5/B$c;,
        Lv5/B$b;,
        Lv5/B$a;
    }
.end annotation


# static fields
.field public static final f0:[Ljava/lang/String;


# instance fields
.field public e0:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "android:visibility:visibility"

    .line 2
    .line 3
    const-string v1, "android:visibility:parent"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lv5/B;->f0:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lv5/p;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    iput v0, p0, Lv5/B;->e0:I

    .line 6
    .line 7
    return-void
.end method

.method public static K(Lv5/v;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv5/v;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lv5/v;->a:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "android:visibility:visibility"

    .line 14
    .line 15
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lv5/v;->b:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "android:visibility:parent"

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    new-array v0, v0, [I

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 33
    .line 34
    .line 35
    const-string p0, "android:visibility:screenLocation"

    .line 36
    .line 37
    invoke-virtual {v1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static M(Lv5/v;Lv5/v;)Lv5/B$c;
    .locals 8

    .line 1
    new-instance v0, Lv5/B$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lv5/B$c;->a:Z

    .line 8
    .line 9
    iput-boolean v1, v0, Lv5/B$c;->b:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, -0x1

    .line 13
    const-string v4, "android:visibility:parent"

    .line 14
    .line 15
    const-string v5, "android:visibility:visibility"

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iget-object v6, p0, Lv5/v;->a:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    if-eqz v7, :cond_0

    .line 26
    .line 27
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    check-cast v7, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    iput v7, v0, Lv5/B$c;->c:I

    .line 38
    .line 39
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Landroid/view/ViewGroup;

    .line 44
    .line 45
    iput-object v6, v0, Lv5/B$c;->e:Landroid/view/ViewGroup;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iput v3, v0, Lv5/B$c;->c:I

    .line 49
    .line 50
    iput-object v2, v0, Lv5/B$c;->e:Landroid/view/ViewGroup;

    .line 51
    .line 52
    :goto_0
    if-eqz p1, :cond_1

    .line 53
    .line 54
    iget-object v6, p1, Lv5/v;->a:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_1

    .line 61
    .line 62
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iput v2, v0, Lv5/B$c;->d:I

    .line 73
    .line 74
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Landroid/view/ViewGroup;

    .line 79
    .line 80
    iput-object v2, v0, Lv5/B$c;->f:Landroid/view/ViewGroup;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    iput v3, v0, Lv5/B$c;->d:I

    .line 84
    .line 85
    iput-object v2, v0, Lv5/B$c;->f:Landroid/view/ViewGroup;

    .line 86
    .line 87
    :goto_1
    const/4 v2, 0x1

    .line 88
    if-eqz p0, :cond_6

    .line 89
    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    iget p0, v0, Lv5/B$c;->c:I

    .line 93
    .line 94
    iget p1, v0, Lv5/B$c;->d:I

    .line 95
    .line 96
    if-ne p0, p1, :cond_2

    .line 97
    .line 98
    iget-object v3, v0, Lv5/B$c;->e:Landroid/view/ViewGroup;

    .line 99
    .line 100
    iget-object v4, v0, Lv5/B$c;->f:Landroid/view/ViewGroup;

    .line 101
    .line 102
    if-ne v3, v4, :cond_2

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    if-eq p0, p1, :cond_4

    .line 106
    .line 107
    if-nez p0, :cond_3

    .line 108
    .line 109
    iput-boolean v1, v0, Lv5/B$c;->b:Z

    .line 110
    .line 111
    iput-boolean v2, v0, Lv5/B$c;->a:Z

    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_3
    if-nez p1, :cond_8

    .line 115
    .line 116
    iput-boolean v2, v0, Lv5/B$c;->b:Z

    .line 117
    .line 118
    iput-boolean v2, v0, Lv5/B$c;->a:Z

    .line 119
    .line 120
    return-object v0

    .line 121
    :cond_4
    iget-object p0, v0, Lv5/B$c;->f:Landroid/view/ViewGroup;

    .line 122
    .line 123
    if-nez p0, :cond_5

    .line 124
    .line 125
    iput-boolean v1, v0, Lv5/B$c;->b:Z

    .line 126
    .line 127
    iput-boolean v2, v0, Lv5/B$c;->a:Z

    .line 128
    .line 129
    return-object v0

    .line 130
    :cond_5
    iget-object p0, v0, Lv5/B$c;->e:Landroid/view/ViewGroup;

    .line 131
    .line 132
    if-nez p0, :cond_8

    .line 133
    .line 134
    iput-boolean v2, v0, Lv5/B$c;->b:Z

    .line 135
    .line 136
    iput-boolean v2, v0, Lv5/B$c;->a:Z

    .line 137
    .line 138
    return-object v0

    .line 139
    :cond_6
    if-nez p0, :cond_7

    .line 140
    .line 141
    iget p0, v0, Lv5/B$c;->d:I

    .line 142
    .line 143
    if-nez p0, :cond_7

    .line 144
    .line 145
    iput-boolean v2, v0, Lv5/B$c;->b:Z

    .line 146
    .line 147
    iput-boolean v2, v0, Lv5/B$c;->a:Z

    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_7
    if-nez p1, :cond_8

    .line 151
    .line 152
    iget p0, v0, Lv5/B$c;->c:I

    .line 153
    .line 154
    if-nez p0, :cond_8

    .line 155
    .line 156
    iput-boolean v1, v0, Lv5/B$c;->b:Z

    .line 157
    .line 158
    iput-boolean v2, v0, Lv5/B$c;->a:Z

    .line 159
    .line 160
    :cond_8
    :goto_2
    return-object v0
.end method


# virtual methods
.method public final e(Lv5/v;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lv5/B;->K(Lv5/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final l(Landroid/view/ViewGroup;Lv5/v;Lv5/v;)Landroid/animation/Animator;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-static/range {p2 .. p3}, Lv5/B;->M(Lv5/v;Lv5/v;)Lv5/B$c;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget-boolean v5, v4, Lv5/B$c;->a:Z

    .line 14
    .line 15
    if-eqz v5, :cond_0

    .line 16
    .line 17
    iget-object v5, v4, Lv5/B$c;->e:Landroid/view/ViewGroup;

    .line 18
    .line 19
    if-nez v5, :cond_1

    .line 20
    .line 21
    iget-object v5, v4, Lv5/B$c;->f:Landroid/view/ViewGroup;

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    const/16 v16, 0x0

    .line 27
    .line 28
    goto/16 :goto_d

    .line 29
    .line 30
    :cond_1
    :goto_1
    iget-boolean v5, v4, Lv5/B$c;->b:Z

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/high16 v8, 0x3f800000    # 1.0f

    .line 34
    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v10, 0x1

    .line 37
    if-eqz v5, :cond_4

    .line 38
    .line 39
    iget v1, v0, Lv5/B;->e0:I

    .line 40
    .line 41
    and-int/2addr v1, v10

    .line 42
    if-ne v1, v10, :cond_0

    .line 43
    .line 44
    if-nez v3, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object v1, v3, Lv5/v;->b:Landroid/view/View;

    .line 48
    .line 49
    if-nez v2, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Landroid/view/View;

    .line 56
    .line 57
    invoke-virtual {v0, v3, v9}, Lv5/p;->o(Landroid/view/View;Z)Lv5/v;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v0, v3, v9}, Lv5/p;->s(Landroid/view/View;Z)Lv5/v;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v4, v3}, Lv5/B;->M(Lv5/v;Lv5/v;)Lv5/B$c;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-boolean v3, v3, Lv5/B$c;->a:Z

    .line 70
    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    check-cast v0, Lv5/f;

    .line 75
    .line 76
    sget-object v3, Lv5/x;->a:Lv5/x$a;

    .line 77
    .line 78
    invoke-static {v2, v7}, Lv5/f;->O(Lv5/v;F)F

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-virtual {v0, v1, v2, v8}, Lv5/f;->N(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :cond_4
    iget v4, v4, Lv5/B$c;->d:I

    .line 88
    .line 89
    iget v5, v0, Lv5/B;->e0:I

    .line 90
    .line 91
    const/4 v11, 0x2

    .line 92
    and-int/2addr v5, v11

    .line 93
    if-eq v5, v11, :cond_5

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_5
    if-nez v2, :cond_6

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_6
    if-eqz v3, :cond_7

    .line 100
    .line 101
    iget-object v5, v3, Lv5/v;->b:Landroid/view/View;

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_7
    const/4 v5, 0x0

    .line 105
    :goto_2
    iget-object v12, v2, Lv5/v;->b:Landroid/view/View;

    .line 106
    .line 107
    const v13, 0x7f0a0963

    .line 108
    .line 109
    .line 110
    invoke-virtual {v12, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    check-cast v14, Landroid/view/View;

    .line 115
    .line 116
    if-eqz v14, :cond_8

    .line 117
    .line 118
    move/from16 v22, v4

    .line 119
    .line 120
    move/from16 v17, v9

    .line 121
    .line 122
    move v9, v10

    .line 123
    move/from16 v18, v9

    .line 124
    .line 125
    const/4 v6, 0x0

    .line 126
    const/16 v16, 0x0

    .line 127
    .line 128
    goto/16 :goto_c

    .line 129
    .line 130
    :cond_8
    if-eqz v5, :cond_c

    .line 131
    .line 132
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 133
    .line 134
    .line 135
    move-result-object v14

    .line 136
    if-nez v14, :cond_9

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_9
    const/4 v14, 0x4

    .line 140
    if-ne v4, v14, :cond_a

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_a
    if-ne v12, v5, :cond_b

    .line 144
    .line 145
    :goto_3
    move-object v14, v5

    .line 146
    move v15, v9

    .line 147
    const/4 v5, 0x0

    .line 148
    goto :goto_6

    .line 149
    :cond_b
    move v15, v10

    .line 150
    const/4 v5, 0x0

    .line 151
    :goto_4
    const/4 v14, 0x0

    .line 152
    goto :goto_6

    .line 153
    :cond_c
    :goto_5
    if-eqz v5, :cond_b

    .line 154
    .line 155
    move v15, v9

    .line 156
    goto :goto_4

    .line 157
    :goto_6
    if-eqz v15, :cond_14

    .line 158
    .line 159
    invoke-virtual {v12}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    if-nez v15, :cond_d

    .line 164
    .line 165
    move/from16 v22, v4

    .line 166
    .line 167
    move/from16 v17, v9

    .line 168
    .line 169
    move/from16 v18, v10

    .line 170
    .line 171
    move-object v6, v14

    .line 172
    const/16 v16, 0x0

    .line 173
    .line 174
    move-object v14, v12

    .line 175
    goto/16 :goto_c

    .line 176
    .line 177
    :cond_d
    invoke-virtual {v12}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 178
    .line 179
    .line 180
    move-result-object v15

    .line 181
    instance-of v15, v15, Landroid/view/View;

    .line 182
    .line 183
    if-eqz v15, :cond_14

    .line 184
    .line 185
    invoke-virtual {v12}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 186
    .line 187
    .line 188
    move-result-object v15

    .line 189
    check-cast v15, Landroid/view/View;

    .line 190
    .line 191
    const/16 v16, 0x0

    .line 192
    .line 193
    invoke-virtual {v0, v15, v10}, Lv5/p;->s(Landroid/view/View;Z)Lv5/v;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    move/from16 v17, v9

    .line 198
    .line 199
    invoke-virtual {v0, v15, v10}, Lv5/p;->o(Landroid/view/View;Z)Lv5/v;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    invoke-static {v6, v9}, Lv5/B;->M(Lv5/v;Lv5/v;)Lv5/B$c;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    iget-boolean v6, v6, Lv5/B$c;->a:Z

    .line 208
    .line 209
    if-nez v6, :cond_13

    .line 210
    .line 211
    new-instance v5, Landroid/graphics/Matrix;

    .line 212
    .line 213
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v15}, Landroid/view/View;->getScrollX()I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    neg-int v6, v6

    .line 221
    int-to-float v6, v6

    .line 222
    invoke-virtual {v15}, Landroid/view/View;->getScrollY()I

    .line 223
    .line 224
    .line 225
    move-result v9

    .line 226
    neg-int v9, v9

    .line 227
    int-to-float v9, v9

    .line 228
    invoke-virtual {v5, v6, v9}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 229
    .line 230
    .line 231
    sget-object v6, Lv5/x;->a:Lv5/x$a;

    .line 232
    .line 233
    invoke-virtual {v12, v5}, Landroid/view/View;->transformMatrixToGlobal(Landroid/graphics/Matrix;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1, v5}, Landroid/view/View;->transformMatrixToLocal(Landroid/graphics/Matrix;)V

    .line 237
    .line 238
    .line 239
    new-instance v6, Landroid/graphics/RectF;

    .line 240
    .line 241
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 242
    .line 243
    .line 244
    move-result v9

    .line 245
    int-to-float v9, v9

    .line 246
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 247
    .line 248
    .line 249
    move-result v15

    .line 250
    int-to-float v15, v15

    .line 251
    invoke-direct {v6, v7, v7, v9, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v5, v6}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 255
    .line 256
    .line 257
    iget v9, v6, Landroid/graphics/RectF;->left:F

    .line 258
    .line 259
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 260
    .line 261
    .line 262
    move-result v9

    .line 263
    iget v15, v6, Landroid/graphics/RectF;->top:F

    .line 264
    .line 265
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 266
    .line 267
    .line 268
    move-result v15

    .line 269
    move/from16 v18, v10

    .line 270
    .line 271
    iget v10, v6, Landroid/graphics/RectF;->right:F

    .line 272
    .line 273
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 274
    .line 275
    .line 276
    move-result v10

    .line 277
    iget v13, v6, Landroid/graphics/RectF;->bottom:F

    .line 278
    .line 279
    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    .line 280
    .line 281
    .line 282
    move-result v13

    .line 283
    new-instance v7, Landroid/widget/ImageView;

    .line 284
    .line 285
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 286
    .line 287
    .line 288
    move-result-object v11

    .line 289
    invoke-direct {v7, v11}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 290
    .line 291
    .line 292
    sget-object v11, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    .line 293
    .line 294
    invoke-virtual {v7, v11}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v12}, Landroid/view/View;->isAttachedToWindow()Z

    .line 298
    .line 299
    .line 300
    move-result v11

    .line 301
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 302
    .line 303
    .line 304
    move-result v19

    .line 305
    if-nez v11, :cond_f

    .line 306
    .line 307
    if-nez v19, :cond_e

    .line 308
    .line 309
    move/from16 v22, v4

    .line 310
    .line 311
    move-object/from16 v21, v14

    .line 312
    .line 313
    move-object/from16 v0, v16

    .line 314
    .line 315
    goto/16 :goto_9

    .line 316
    .line 317
    :cond_e
    invoke-virtual {v12}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 318
    .line 319
    .line 320
    move-result-object v19

    .line 321
    move-object/from16 v8, v19

    .line 322
    .line 323
    check-cast v8, Landroid/view/ViewGroup;

    .line 324
    .line 325
    invoke-virtual {v8, v12}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 326
    .line 327
    .line 328
    move-result v19

    .line 329
    invoke-static {v1, v12}, Lx2/E;->a(Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 330
    .line 331
    .line 332
    move/from16 v23, v19

    .line 333
    .line 334
    move/from16 v19, v11

    .line 335
    .line 336
    move/from16 v11, v23

    .line 337
    .line 338
    goto :goto_7

    .line 339
    :cond_f
    move/from16 v19, v11

    .line 340
    .line 341
    move-object/from16 v8, v16

    .line 342
    .line 343
    move/from16 v11, v17

    .line 344
    .line 345
    :goto_7
    invoke-virtual {v6}, Landroid/graphics/RectF;->width()F

    .line 346
    .line 347
    .line 348
    move-result v20

    .line 349
    move-object/from16 v21, v14

    .line 350
    .line 351
    invoke-static/range {v20 .. v20}, Ljava/lang/Math;->round(F)I

    .line 352
    .line 353
    .line 354
    move-result v14

    .line 355
    invoke-virtual {v6}, Landroid/graphics/RectF;->height()F

    .line 356
    .line 357
    .line 358
    move-result v20

    .line 359
    move/from16 v22, v4

    .line 360
    .line 361
    invoke-static/range {v20 .. v20}, Ljava/lang/Math;->round(F)I

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    if-lez v14, :cond_10

    .line 366
    .line 367
    if-lez v4, :cond_10

    .line 368
    .line 369
    mul-int v0, v14, v4

    .line 370
    .line 371
    int-to-float v0, v0

    .line 372
    const/high16 v20, 0x49800000    # 1048576.0f

    .line 373
    .line 374
    div-float v0, v20, v0

    .line 375
    .line 376
    const/high16 v3, 0x3f800000    # 1.0f

    .line 377
    .line 378
    invoke-static {v3, v0}, Ljava/lang/Math;->min(FF)F

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    int-to-float v3, v14

    .line 383
    mul-float/2addr v3, v0

    .line 384
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    int-to-float v4, v4

    .line 389
    mul-float/2addr v4, v0

    .line 390
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    iget v14, v6, Landroid/graphics/RectF;->left:F

    .line 395
    .line 396
    neg-float v14, v14

    .line 397
    iget v6, v6, Landroid/graphics/RectF;->top:F

    .line 398
    .line 399
    neg-float v6, v6

    .line 400
    invoke-virtual {v5, v14, v6}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 401
    .line 402
    .line 403
    invoke-virtual {v5, v0, v0}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 404
    .line 405
    .line 406
    new-instance v0, Landroid/graphics/Picture;

    .line 407
    .line 408
    invoke-direct {v0}, Landroid/graphics/Picture;-><init>()V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v0, v3, v4}, Landroid/graphics/Picture;->beginRecording(II)Landroid/graphics/Canvas;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    invoke-virtual {v3, v5}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v12, v3}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v0}, Landroid/graphics/Picture;->endRecording()V

    .line 422
    .line 423
    .line 424
    invoke-static {v0}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    goto :goto_8

    .line 429
    :cond_10
    move-object/from16 v0, v16

    .line 430
    .line 431
    :goto_8
    if-nez v19, :cond_11

    .line 432
    .line 433
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    invoke-virtual {v3, v12}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v8, v12, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 441
    .line 442
    .line 443
    :cond_11
    :goto_9
    if-eqz v0, :cond_12

    .line 444
    .line 445
    invoke-virtual {v7, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 446
    .line 447
    .line 448
    :cond_12
    sub-int v0, v10, v9

    .line 449
    .line 450
    const/high16 v3, 0x40000000    # 2.0f

    .line 451
    .line 452
    invoke-static {v0, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    sub-int v4, v13, v15

    .line 457
    .line 458
    invoke-static {v4, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 459
    .line 460
    .line 461
    move-result v3

    .line 462
    invoke-virtual {v7, v0, v3}, Landroid/view/View;->measure(II)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v7, v9, v15, v10, v13}, Landroid/view/View;->layout(IIII)V

    .line 466
    .line 467
    .line 468
    move-object v14, v7

    .line 469
    :goto_a
    move/from16 v9, v17

    .line 470
    .line 471
    move-object/from16 v6, v21

    .line 472
    .line 473
    goto :goto_c

    .line 474
    :cond_13
    move/from16 v22, v4

    .line 475
    .line 476
    move/from16 v18, v10

    .line 477
    .line 478
    move-object/from16 v21, v14

    .line 479
    .line 480
    invoke-virtual {v15}, Landroid/view/View;->getId()I

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    invoke-virtual {v15}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    if-nez v3, :cond_15

    .line 489
    .line 490
    const/4 v3, -0x1

    .line 491
    if-eq v0, v3, :cond_15

    .line 492
    .line 493
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 494
    .line 495
    .line 496
    goto :goto_b

    .line 497
    :cond_14
    move/from16 v22, v4

    .line 498
    .line 499
    move/from16 v17, v9

    .line 500
    .line 501
    move/from16 v18, v10

    .line 502
    .line 503
    move-object/from16 v21, v14

    .line 504
    .line 505
    const/16 v16, 0x0

    .line 506
    .line 507
    :cond_15
    :goto_b
    move-object v14, v5

    .line 508
    goto :goto_a

    .line 509
    :goto_c
    if-eqz v14, :cond_1a

    .line 510
    .line 511
    if-nez v9, :cond_16

    .line 512
    .line 513
    iget-object v0, v2, Lv5/v;->a:Ljava/util/HashMap;

    .line 514
    .line 515
    const-string v3, "android:visibility:screenLocation"

    .line 516
    .line 517
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    check-cast v0, [I

    .line 522
    .line 523
    aget v3, v0, v17

    .line 524
    .line 525
    aget v0, v0, v18

    .line 526
    .line 527
    const/4 v4, 0x2

    .line 528
    new-array v4, v4, [I

    .line 529
    .line 530
    invoke-virtual {v1, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 531
    .line 532
    .line 533
    aget v5, v4, v17

    .line 534
    .line 535
    sub-int/2addr v3, v5

    .line 536
    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    .line 537
    .line 538
    .line 539
    move-result v5

    .line 540
    sub-int/2addr v3, v5

    .line 541
    invoke-virtual {v14, v3}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 542
    .line 543
    .line 544
    aget v3, v4, v18

    .line 545
    .line 546
    sub-int/2addr v0, v3

    .line 547
    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    .line 548
    .line 549
    .line 550
    move-result v3

    .line 551
    sub-int/2addr v0, v3

    .line 552
    invoke-virtual {v14, v0}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 553
    .line 554
    .line 555
    invoke-static {v1, v14}, Lx2/E;->a(Landroid/view/ViewGroup;Landroid/view/View;)V

    .line 556
    .line 557
    .line 558
    :cond_16
    move-object/from16 v0, p0

    .line 559
    .line 560
    check-cast v0, Lv5/f;

    .line 561
    .line 562
    sget-object v3, Lv5/x;->a:Lv5/x$a;

    .line 563
    .line 564
    const/high16 v3, 0x3f800000    # 1.0f

    .line 565
    .line 566
    invoke-static {v2, v3}, Lv5/f;->O(Lv5/v;F)F

    .line 567
    .line 568
    .line 569
    move-result v2

    .line 570
    const/4 v4, 0x0

    .line 571
    invoke-virtual {v0, v14, v2, v4}, Lv5/f;->N(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    if-nez v0, :cond_17

    .line 576
    .line 577
    move-object/from16 v4, p3

    .line 578
    .line 579
    invoke-static {v4, v3}, Lv5/f;->O(Lv5/v;F)F

    .line 580
    .line 581
    .line 582
    move-result v2

    .line 583
    invoke-virtual {v14, v2}, Landroid/view/View;->setTransitionAlpha(F)V

    .line 584
    .line 585
    .line 586
    :cond_17
    if-nez v9, :cond_19

    .line 587
    .line 588
    if-nez v0, :cond_18

    .line 589
    .line 590
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    invoke-virtual {v1, v14}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 595
    .line 596
    .line 597
    return-object v0

    .line 598
    :cond_18
    const v2, 0x7f0a0963

    .line 599
    .line 600
    .line 601
    invoke-virtual {v12, v2, v14}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 602
    .line 603
    .line 604
    new-instance v2, Lv5/B$b;

    .line 605
    .line 606
    move-object/from16 v3, p0

    .line 607
    .line 608
    invoke-direct {v2, v3, v1, v14, v12}, Lv5/B$b;-><init>(Lv5/B;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V

    .line 609
    .line 610
    .line 611
    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v3}, Lv5/p;->p()Lv5/p;

    .line 618
    .line 619
    .line 620
    move-result-object v1

    .line 621
    invoke-virtual {v1, v2}, Lv5/p;->a(Lv5/p$d;)V

    .line 622
    .line 623
    .line 624
    :cond_19
    return-object v0

    .line 625
    :cond_1a
    move-object/from16 v3, p0

    .line 626
    .line 627
    move-object/from16 v4, p3

    .line 628
    .line 629
    if-eqz v6, :cond_1d

    .line 630
    .line 631
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 632
    .line 633
    .line 634
    move-result v0

    .line 635
    sget-object v1, Lv5/x;->a:Lv5/x$a;

    .line 636
    .line 637
    move/from16 v1, v17

    .line 638
    .line 639
    invoke-virtual {v6, v1}, Landroid/view/View;->setTransitionVisibility(I)V

    .line 640
    .line 641
    .line 642
    move-object v1, v3

    .line 643
    check-cast v1, Lv5/f;

    .line 644
    .line 645
    const/high16 v5, 0x3f800000    # 1.0f

    .line 646
    .line 647
    invoke-static {v2, v5}, Lv5/f;->O(Lv5/v;F)F

    .line 648
    .line 649
    .line 650
    move-result v2

    .line 651
    const/4 v7, 0x0

    .line 652
    invoke-virtual {v1, v6, v2, v7}, Lv5/f;->N(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 653
    .line 654
    .line 655
    move-result-object v1

    .line 656
    if-nez v1, :cond_1b

    .line 657
    .line 658
    invoke-static {v4, v5}, Lv5/f;->O(Lv5/v;F)F

    .line 659
    .line 660
    .line 661
    move-result v2

    .line 662
    invoke-virtual {v6, v2}, Landroid/view/View;->setTransitionAlpha(F)V

    .line 663
    .line 664
    .line 665
    :cond_1b
    if-eqz v1, :cond_1c

    .line 666
    .line 667
    new-instance v0, Lv5/B$a;

    .line 668
    .line 669
    move/from16 v2, v22

    .line 670
    .line 671
    invoke-direct {v0, v6, v2}, Lv5/B$a;-><init>(Landroid/view/View;I)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 675
    .line 676
    .line 677
    invoke-virtual {v3}, Lv5/p;->p()Lv5/p;

    .line 678
    .line 679
    .line 680
    move-result-object v2

    .line 681
    invoke-virtual {v2, v0}, Lv5/p;->a(Lv5/p$d;)V

    .line 682
    .line 683
    .line 684
    return-object v1

    .line 685
    :cond_1c
    invoke-virtual {v6, v0}, Landroid/view/View;->setTransitionVisibility(I)V

    .line 686
    .line 687
    .line 688
    return-object v1

    .line 689
    :cond_1d
    :goto_d
    return-object v16
.end method

.method public final r()[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lv5/B;->f0:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t(Lv5/v;Lv5/v;)Z
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object p0, p2, Lv5/v;->a:Ljava/util/HashMap;

    .line 11
    .line 12
    const-string v0, "android:visibility:visibility"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    iget-object v1, p1, Lv5/v;->a:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eq p0, v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p1, p2}, Lv5/B;->M(Lv5/v;Lv5/v;)Lv5/B$c;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iget-boolean p1, p0, Lv5/B$c;->a:Z

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    iget p1, p0, Lv5/B$c;->c:I

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget p0, p0, Lv5/B$c;->d:I

    .line 40
    .line 41
    if-nez p0, :cond_3

    .line 42
    .line 43
    :cond_2
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 46
    return p0
.end method
