.class public final Lׅ/aq0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final p:Z

.field public static final О:Z


# instance fields
.field public A:I

.field public B:Lׅ/lu1;

.field public H:Z

.field public K:Landroid/graphics/drawable/Drawable;

.field public P:Landroid/graphics/drawable/LayerDrawable;

.field public X:I

.field public x:Landroid/graphics/PorterDuff$Mode;

.field public y:Landroid/content/res/ColorStateList;

.field public А:I

.field public final В:Lcom/google/android/material/button/MaterialButton;

.field public К:Landroid/content/res/ColorStateList;

.field public Н:Z

.field public Р:Z

.field public Х:I

.field public р:I

.field public у:Landroid/content/res/ColorStateList;

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sput-boolean v1, Lׅ/aq0;->p:Z

    .line 5
    .line 6
    const/16 v2, 0x16

    .line 7
    .line 8
    if-gt v0, v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    sput-boolean v1, Lׅ/aq0;->О:Z

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/button/MaterialButton;Lׅ/lu1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lׅ/aq0;->Н:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/aq0;->H:Z

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/aq0;->В:Lcom/google/android/material/button/MaterialButton;

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/aq0;->B:Lׅ/lu1;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 14

    .line 1
    new-instance v0, Lׅ/nq0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/aq0;->B:Lׅ/lu1;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/aq0;->В:Lcom/google/android/material/button/MaterialButton;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Lׅ/nq0;->y(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Lׅ/nq0;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Lׅ/nq0;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget v2, p0, Lׅ/aq0;->X:I

    .line 30
    .line 31
    int-to-float v2, v2

    .line 32
    iget-object v3, p0, Lׅ/aq0;->у:Landroid/content/res/ColorStateList;

    .line 33
    .line 34
    iget-object v4, v0, Lׅ/nq0;->B:Lׅ/mq0;

    .line 35
    .line 36
    iput v2, v4, Lׅ/mq0;->у:F

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/nq0;->invalidateSelf()V

    .line 39
    .line 40
    .line 41
    iget-object v2, v0, Lׅ/nq0;->B:Lׅ/mq0;

    .line 42
    .line 43
    iget-object v4, v2, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    if-eq v4, v3, :cond_1

    .line 46
    .line 47
    iput-object v3, v2, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, v2}, Lׅ/nq0;->onStateChange([I)Z

    .line 54
    .line 55
    .line 56
    :cond_1
    new-instance v2, Lׅ/nq0;

    .line 57
    .line 58
    iget-object v3, p0, Lׅ/aq0;->B:Lׅ/lu1;

    .line 59
    .line 60
    invoke-direct {v2, v3}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 61
    .line 62
    .line 63
    const/4 v3, 0x0

    .line 64
    invoke-virtual {v2, v3}, Lׅ/nq0;->setTint(I)V

    .line 65
    .line 66
    .line 67
    iget v4, p0, Lׅ/aq0;->X:I

    .line 68
    .line 69
    int-to-float v4, v4

    .line 70
    iget-boolean v5, p0, Lׅ/aq0;->Н:Z

    .line 71
    .line 72
    if-eqz v5, :cond_2

    .line 73
    .line 74
    const v5, 0x7f01099b

    .line 75
    .line 76
    .line 77
    invoke-static {v1, v5}, Lׅ/vs;->р(Landroid/view/View;I)I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const/4 v5, 0x0

    .line 83
    :goto_0
    iget-object v6, v2, Lׅ/nq0;->B:Lׅ/mq0;

    .line 84
    .line 85
    iput v4, v6, Lׅ/mq0;->у:F

    .line 86
    .line 87
    invoke-virtual {v2}, Lׅ/nq0;->invalidateSelf()V

    .line 88
    .line 89
    .line 90
    invoke-static {v5}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    iget-object v5, v2, Lׅ/nq0;->B:Lׅ/mq0;

    .line 95
    .line 96
    iget-object v6, v5, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 97
    .line 98
    if-eq v6, v4, :cond_3

    .line 99
    .line 100
    iput-object v4, v5, Lׅ/mq0;->A:Landroid/content/res/ColorStateList;

    .line 101
    .line 102
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v2, v4}, Lׅ/nq0;->onStateChange([I)Z

    .line 107
    .line 108
    .line 109
    :cond_3
    sget-boolean v4, Lׅ/aq0;->p:Z

    .line 110
    .line 111
    const/4 v5, 0x1

    .line 112
    const/4 v6, 0x2

    .line 113
    if-eqz v4, :cond_4

    .line 114
    .line 115
    new-instance v4, Lׅ/nq0;

    .line 116
    .line 117
    iget-object v7, p0, Lׅ/aq0;->B:Lׅ/lu1;

    .line 118
    .line 119
    invoke-direct {v4, v7}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 120
    .line 121
    .line 122
    iput-object v4, p0, Lׅ/aq0;->K:Landroid/graphics/drawable/Drawable;

    .line 123
    .line 124
    const/4 v7, -0x1

    .line 125
    invoke-virtual {v4, v7}, Lׅ/nq0;->setTint(I)V

    .line 126
    .line 127
    .line 128
    new-instance v4, Landroid/graphics/drawable/RippleDrawable;

    .line 129
    .line 130
    iget-object v7, p0, Lׅ/aq0;->К:Landroid/content/res/ColorStateList;

    .line 131
    .line 132
    invoke-static {v7}, Lׅ/mk1;->В(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    new-instance v9, Landroid/graphics/drawable/LayerDrawable;

    .line 137
    .line 138
    new-array v6, v6, [Landroid/graphics/drawable/Drawable;

    .line 139
    .line 140
    aput-object v2, v6, v3

    .line 141
    .line 142
    aput-object v0, v6, v5

    .line 143
    .line 144
    invoke-direct {v9, v6}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 145
    .line 146
    .line 147
    new-instance v8, Landroid/graphics/drawable/InsetDrawable;

    .line 148
    .line 149
    iget v10, p0, Lׅ/aq0;->А:I

    .line 150
    .line 151
    iget v11, p0, Lׅ/aq0;->х:I

    .line 152
    .line 153
    iget v12, p0, Lׅ/aq0;->A:I

    .line 154
    .line 155
    iget v13, p0, Lׅ/aq0;->Х:I

    .line 156
    .line 157
    invoke-direct/range {v8 .. v13}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lׅ/aq0;->K:Landroid/graphics/drawable/Drawable;

    .line 161
    .line 162
    invoke-direct {v4, v7, v8, v0}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 163
    .line 164
    .line 165
    iput-object v4, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_4
    new-instance v4, Lׅ/lk1;

    .line 169
    .line 170
    iget-object v7, p0, Lׅ/aq0;->B:Lׅ/lu1;

    .line 171
    .line 172
    new-instance v8, Lׅ/kk1;

    .line 173
    .line 174
    new-instance v9, Lׅ/nq0;

    .line 175
    .line 176
    invoke-direct {v9, v7}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 177
    .line 178
    .line 179
    invoke-direct {v8}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 180
    .line 181
    .line 182
    iput-object v9, v8, Lׅ/kk1;->В:Lׅ/nq0;

    .line 183
    .line 184
    iput-boolean v3, v8, Lׅ/kk1;->B:Z

    .line 185
    .line 186
    invoke-direct {v4, v8}, Lׅ/lk1;-><init>(Lׅ/kk1;)V

    .line 187
    .line 188
    .line 189
    iput-object v4, p0, Lׅ/aq0;->K:Landroid/graphics/drawable/Drawable;

    .line 190
    .line 191
    iget-object v7, p0, Lׅ/aq0;->К:Landroid/content/res/ColorStateList;

    .line 192
    .line 193
    invoke-static {v7}, Lׅ/mk1;->В(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    invoke-virtual {v4, v7}, Lׅ/lk1;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 198
    .line 199
    .line 200
    new-instance v9, Landroid/graphics/drawable/LayerDrawable;

    .line 201
    .line 202
    iget-object v4, p0, Lׅ/aq0;->K:Landroid/graphics/drawable/Drawable;

    .line 203
    .line 204
    const/4 v7, 0x3

    .line 205
    new-array v7, v7, [Landroid/graphics/drawable/Drawable;

    .line 206
    .line 207
    aput-object v2, v7, v3

    .line 208
    .line 209
    aput-object v0, v7, v5

    .line 210
    .line 211
    aput-object v4, v7, v6

    .line 212
    .line 213
    invoke-direct {v9, v7}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 214
    .line 215
    .line 216
    iput-object v9, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 217
    .line 218
    new-instance v8, Landroid/graphics/drawable/InsetDrawable;

    .line 219
    .line 220
    iget v10, p0, Lׅ/aq0;->А:I

    .line 221
    .line 222
    iget v11, p0, Lׅ/aq0;->х:I

    .line 223
    .line 224
    iget v12, p0, Lׅ/aq0;->A:I

    .line 225
    .line 226
    iget v13, p0, Lׅ/aq0;->Х:I

    .line 227
    .line 228
    invoke-direct/range {v8 .. v13}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 229
    .line 230
    .line 231
    move-object v4, v8

    .line 232
    :goto_1
    invoke-virtual {v1, v4}, Lcom/google/android/material/button/MaterialButton;->Х(Landroid/graphics/drawable/Drawable;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0, v3}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    if-eqz v0, :cond_5

    .line 240
    .line 241
    iget v1, p0, Lׅ/aq0;->р:I

    .line 242
    .line 243
    int-to-float v1, v1

    .line 244
    invoke-virtual {v0, v1}, Lׅ/nq0;->у(F)V

    .line 245
    .line 246
    .line 247
    :cond_5
    return-void
.end method

.method public final B(Z)Lׅ/nq0;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    sget-boolean v0, Lׅ/aq0;->p:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/graphics/drawable/InsetDrawable;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/graphics/drawable/InsetDrawable;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/graphics/drawable/LayerDrawable;

    .line 29
    .line 30
    xor-int/lit8 p1, p1, 0x1

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lׅ/nq0;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_0
    iget-object v0, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 40
    .line 41
    xor-int/lit8 p1, p1, 0x1

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lׅ/nq0;

    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_1
    const/4 p1, 0x0

    .line 51
    return-object p1
.end method

.method public final А(Lׅ/lu1;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lׅ/aq0;->B:Lׅ/lu1;

    .line 2
    .line 3
    sget-boolean v0, Lׅ/aq0;->О:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lׅ/aq0;->H:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/aq0;->В:Lcom/google/android/material/button/MaterialButton;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {p0}, Lׅ/aq0;->A()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p0, v0}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, p1}, Lׅ/nq0;->В(Lׅ/lu1;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    const/4 v0, 0x1

    .line 53
    invoke-virtual {p0, v0}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, p1}, Lׅ/nq0;->В(Lׅ/lu1;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-virtual {p0}, Lׅ/aq0;->В()Lׅ/wu1;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {p0}, Lׅ/aq0;->В()Lׅ/wu1;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v0, p1}, Lׅ/wu1;->В(Lׅ/lu1;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method

.method public final В()Lׅ/wu1;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v2, 0x2

    .line 19
    if-le v0, v2, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lׅ/wu1;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v0, p0, Lׅ/aq0;->P:Landroid/graphics/drawable/LayerDrawable;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lׅ/wu1;

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    return-object v0
.end method
