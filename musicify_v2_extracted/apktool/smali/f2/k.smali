.class public final Lf2/k;
.super Lf2/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/k$a;
    }
.end annotation


# instance fields
.field public e:Ljava/lang/String;

.field public f:I

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:I

.field public j:I

.field public k:Landroid/view/View;

.field public l:F

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:F

.field public q:F

.field public r:Z

.field public s:I

.field public t:I

.field public u:I

.field public v:Landroid/graphics/RectF;

.field public w:Landroid/graphics/RectF;

.field public x:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lf2/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lf2/k;->e:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    iput v1, p0, Lf2/k;->f:I

    .line 9
    .line 10
    iput-object v0, p0, Lf2/k;->g:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, p0, Lf2/k;->h:Ljava/lang/String;

    .line 13
    .line 14
    iput v1, p0, Lf2/k;->i:I

    .line 15
    .line 16
    iput v1, p0, Lf2/k;->j:I

    .line 17
    .line 18
    iput-object v0, p0, Lf2/k;->k:Landroid/view/View;

    .line 19
    .line 20
    const v0, 0x3dcccccd    # 0.1f

    .line 21
    .line 22
    .line 23
    iput v0, p0, Lf2/k;->l:F

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lf2/k;->m:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lf2/k;->n:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lf2/k;->o:Z

    .line 31
    .line 32
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 33
    .line 34
    iput v0, p0, Lf2/k;->p:F

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput-boolean v0, p0, Lf2/k;->r:Z

    .line 38
    .line 39
    iput v1, p0, Lf2/k;->s:I

    .line 40
    .line 41
    iput v1, p0, Lf2/k;->t:I

    .line 42
    .line 43
    iput v1, p0, Lf2/k;->u:I

    .line 44
    .line 45
    new-instance v0, Landroid/graphics/RectF;

    .line 46
    .line 47
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lf2/k;->v:Landroid/graphics/RectF;

    .line 51
    .line 52
    new-instance v0, Landroid/graphics/RectF;

    .line 53
    .line 54
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object v0, p0, Lf2/k;->w:Landroid/graphics/RectF;

    .line 58
    .line 59
    new-instance v0, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lf2/k;->x:Ljava/util/HashMap;

    .line 65
    .line 66
    new-instance v0, Ljava/util/HashMap;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lf2/d;->d:Ljava/util/HashMap;

    .line 72
    .line 73
    return-void
.end method

.method public static i(Landroid/graphics/RectF;Landroid/view/View;Z)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    iput v0, p0, Landroid/graphics/RectF;->top:F

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    int-to-float v0, v0

    .line 13
    iput v0, p0, Landroid/graphics/RectF;->bottom:F

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    int-to-float v0, v0

    .line 20
    iput v0, p0, Landroid/graphics/RectF;->left:F

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-float v0, v0

    .line 27
    iput v0, p0, Landroid/graphics/RectF;->right:F

    .line 28
    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, p0}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Le2/d;",
            ">;)V"
        }
    .end annotation

    const/4 p0, 0x0

    throw p0
.end method

.method public final b()Lf2/d;
    .locals 2

    .line 1
    new-instance v0, Lf2/k;

    .line 2
    .line 3
    invoke-direct {v0}, Lf2/k;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {v0, p0}, Lf2/d;->c(Lf2/d;)Lf2/d;

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lf2/k;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v1, v0, Lf2/k;->e:Ljava/lang/String;

    .line 12
    .line 13
    iget v1, p0, Lf2/k;->f:I

    .line 14
    .line 15
    iput v1, v0, Lf2/k;->f:I

    .line 16
    .line 17
    iget-object v1, p0, Lf2/k;->g:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v1, v0, Lf2/k;->g:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v1, p0, Lf2/k;->h:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v1, v0, Lf2/k;->h:Ljava/lang/String;

    .line 24
    .line 25
    iget v1, p0, Lf2/k;->i:I

    .line 26
    .line 27
    iput v1, v0, Lf2/k;->i:I

    .line 28
    .line 29
    iget v1, p0, Lf2/k;->j:I

    .line 30
    .line 31
    iput v1, v0, Lf2/k;->j:I

    .line 32
    .line 33
    iget-object v1, p0, Lf2/k;->k:Landroid/view/View;

    .line 34
    .line 35
    iput-object v1, v0, Lf2/k;->k:Landroid/view/View;

    .line 36
    .line 37
    iget v1, p0, Lf2/k;->l:F

    .line 38
    .line 39
    iput v1, v0, Lf2/k;->l:F

    .line 40
    .line 41
    iget-boolean v1, p0, Lf2/k;->m:Z

    .line 42
    .line 43
    iput-boolean v1, v0, Lf2/k;->m:Z

    .line 44
    .line 45
    iget-boolean v1, p0, Lf2/k;->n:Z

    .line 46
    .line 47
    iput-boolean v1, v0, Lf2/k;->n:Z

    .line 48
    .line 49
    iget-boolean v1, p0, Lf2/k;->o:Z

    .line 50
    .line 51
    iput-boolean v1, v0, Lf2/k;->o:Z

    .line 52
    .line 53
    iget v1, p0, Lf2/k;->p:F

    .line 54
    .line 55
    iput v1, v0, Lf2/k;->p:F

    .line 56
    .line 57
    iget v1, p0, Lf2/k;->q:F

    .line 58
    .line 59
    iput v1, v0, Lf2/k;->q:F

    .line 60
    .line 61
    iget-boolean v1, p0, Lf2/k;->r:Z

    .line 62
    .line 63
    iput-boolean v1, v0, Lf2/k;->r:Z

    .line 64
    .line 65
    iget-object v1, p0, Lf2/k;->v:Landroid/graphics/RectF;

    .line 66
    .line 67
    iput-object v1, v0, Lf2/k;->v:Landroid/graphics/RectF;

    .line 68
    .line 69
    iget-object v1, p0, Lf2/k;->w:Landroid/graphics/RectF;

    .line 70
    .line 71
    iput-object v1, v0, Lf2/k;->w:Landroid/graphics/RectF;

    .line 72
    .line 73
    iget-object p0, p0, Lf2/k;->x:Ljava/util/HashMap;

    .line 74
    .line 75
    iput-object p0, v0, Lf2/k;->x:Ljava/util/HashMap;

    .line 76
    .line 77
    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lf2/k;->b()Lf2/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final d(Ljava/util/HashSet;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final e(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    sget-object v0, Lg2/d;->k:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lf2/k$a;->a:Landroid/util/SparseIntArray;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-ge v0, p2, :cond_3

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    sget-object v2, Lf2/k$a;->a:Landroid/util/SparseIntArray;

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->get(I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    packed-switch v3, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    :pswitch_0
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->get(I)I

    .line 33
    .line 34
    .line 35
    goto/16 :goto_1

    .line 36
    .line 37
    :pswitch_1
    iget v2, p0, Lf2/k;->t:I

    .line 38
    .line 39
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iput v1, p0, Lf2/k;->t:I

    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :pswitch_2
    iget v2, p0, Lf2/k;->s:I

    .line 48
    .line 49
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iput v1, p0, Lf2/k;->s:I

    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :pswitch_3
    iget v2, p0, Lf2/k;->u:I

    .line 58
    .line 59
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iput v1, p0, Lf2/k;->u:I

    .line 64
    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :pswitch_4
    iget v2, p0, Lf2/k;->f:I

    .line 68
    .line 69
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    iput v1, p0, Lf2/k;->f:I

    .line 74
    .line 75
    goto/16 :goto_1

    .line 76
    .line 77
    :pswitch_5
    iget-boolean v2, p0, Lf2/k;->r:Z

    .line 78
    .line 79
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    iput-boolean v1, p0, Lf2/k;->r:Z

    .line 84
    .line 85
    goto/16 :goto_1

    .line 86
    .line 87
    :pswitch_6
    iget v2, p0, Lf2/k;->j:I

    .line 88
    .line 89
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    iput v1, p0, Lf2/k;->j:I

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :pswitch_7
    iget v2, p0, Lf2/d;->a:I

    .line 97
    .line 98
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    iput v1, p0, Lf2/d;->a:I

    .line 103
    .line 104
    int-to-float v1, v1

    .line 105
    const/high16 v2, 0x3f000000    # 0.5f

    .line 106
    .line 107
    add-float/2addr v1, v2

    .line 108
    const/high16 v2, 0x42c80000    # 100.0f

    .line 109
    .line 110
    div-float/2addr v1, v2

    .line 111
    iput v1, p0, Lf2/k;->p:F

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :pswitch_8
    sget-boolean v2, Lf2/q;->i1:Z

    .line 115
    .line 116
    if-eqz v2, :cond_0

    .line 117
    .line 118
    iget v2, p0, Lf2/d;->b:I

    .line 119
    .line 120
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    iput v2, p0, Lf2/d;->b:I

    .line 125
    .line 126
    const/4 v3, -0x1

    .line 127
    if-ne v2, v3, :cond_2

    .line 128
    .line 129
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    iput-object v1, p0, Lf2/d;->c:Ljava/lang/String;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_0
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    iget v2, v2, Landroid/util/TypedValue;->type:I

    .line 141
    .line 142
    const/4 v3, 0x3

    .line 143
    if-ne v2, v3, :cond_1

    .line 144
    .line 145
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iput-object v1, p0, Lf2/d;->c:Ljava/lang/String;

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_1
    iget v2, p0, Lf2/d;->b:I

    .line 153
    .line 154
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    iput v1, p0, Lf2/d;->b:I

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :pswitch_9
    iget v2, p0, Lf2/k;->i:I

    .line 162
    .line 163
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    iput v1, p0, Lf2/k;->i:I

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :pswitch_a
    iget v2, p0, Lf2/k;->l:F

    .line 171
    .line 172
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    iput v1, p0, Lf2/k;->l:F

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :pswitch_b
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    iput-object v1, p0, Lf2/k;->e:Ljava/lang/String;

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :pswitch_c
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    iput-object v1, p0, Lf2/k;->h:Ljava/lang/String;

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :pswitch_d
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    iput-object v1, p0, Lf2/k;->g:Ljava/lang/String;

    .line 198
    .line 199
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :cond_3
    return-void

    .line 204
    nop

    .line 205
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_d
        :pswitch_c
        :pswitch_0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final g(Landroid/view/View;F)V
    .locals 10

    .line 1
    iget v0, p0, Lf2/k;->j:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, -0x1

    .line 6
    if-eq v0, v3, :cond_6

    .line 7
    .line 8
    iget-object v0, p0, Lf2/k;->k:Landroid/view/View;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/view/ViewGroup;

    .line 17
    .line 18
    iget v4, p0, Lf2/k;->j:I

    .line 19
    .line 20
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lf2/k;->k:Landroid/view/View;

    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Lf2/k;->v:Landroid/graphics/RectF;

    .line 27
    .line 28
    iget-object v4, p0, Lf2/k;->k:Landroid/view/View;

    .line 29
    .line 30
    iget-boolean v5, p0, Lf2/k;->r:Z

    .line 31
    .line 32
    invoke-static {v0, v4, v5}, Lf2/k;->i(Landroid/graphics/RectF;Landroid/view/View;Z)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lf2/k;->w:Landroid/graphics/RectF;

    .line 36
    .line 37
    iget-boolean v4, p0, Lf2/k;->r:Z

    .line 38
    .line 39
    invoke-static {v0, p1, v4}, Lf2/k;->i(Landroid/graphics/RectF;Landroid/view/View;Z)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lf2/k;->v:Landroid/graphics/RectF;

    .line 43
    .line 44
    iget-object v4, p0, Lf2/k;->w:Landroid/graphics/RectF;

    .line 45
    .line 46
    invoke-virtual {v0, v4}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-boolean v0, p0, Lf2/k;->m:Z

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    iput-boolean v2, p0, Lf2/k;->m:Z

    .line 57
    .line 58
    move v0, v1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move v0, v2

    .line 61
    :goto_0
    iget-boolean v4, p0, Lf2/k;->o:Z

    .line 62
    .line 63
    if-eqz v4, :cond_2

    .line 64
    .line 65
    iput-boolean v2, p0, Lf2/k;->o:Z

    .line 66
    .line 67
    move v4, v1

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move v4, v2

    .line 70
    :goto_1
    iput-boolean v1, p0, Lf2/k;->n:Z

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_3
    iget-boolean v0, p0, Lf2/k;->m:Z

    .line 74
    .line 75
    if-nez v0, :cond_4

    .line 76
    .line 77
    iput-boolean v1, p0, Lf2/k;->m:Z

    .line 78
    .line 79
    move v0, v1

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move v0, v2

    .line 82
    :goto_2
    iget-boolean v4, p0, Lf2/k;->n:Z

    .line 83
    .line 84
    if-eqz v4, :cond_5

    .line 85
    .line 86
    iput-boolean v2, p0, Lf2/k;->n:Z

    .line 87
    .line 88
    move v4, v1

    .line 89
    goto :goto_3

    .line 90
    :cond_5
    move v4, v2

    .line 91
    :goto_3
    iput-boolean v1, p0, Lf2/k;->o:Z

    .line 92
    .line 93
    move v9, v4

    .line 94
    move v4, v2

    .line 95
    move v2, v9

    .line 96
    :goto_4
    move v1, v4

    .line 97
    goto/16 :goto_8

    .line 98
    .line 99
    :cond_6
    iget-boolean v0, p0, Lf2/k;->m:Z

    .line 100
    .line 101
    const/4 v4, 0x0

    .line 102
    if-eqz v0, :cond_7

    .line 103
    .line 104
    iget v0, p0, Lf2/k;->p:F

    .line 105
    .line 106
    sub-float v5, p2, v0

    .line 107
    .line 108
    iget v6, p0, Lf2/k;->q:F

    .line 109
    .line 110
    sub-float/2addr v6, v0

    .line 111
    mul-float/2addr v6, v5

    .line 112
    cmpg-float v0, v6, v4

    .line 113
    .line 114
    if-gez v0, :cond_8

    .line 115
    .line 116
    iput-boolean v2, p0, Lf2/k;->m:Z

    .line 117
    .line 118
    move v0, v1

    .line 119
    goto :goto_5

    .line 120
    :cond_7
    iget v0, p0, Lf2/k;->p:F

    .line 121
    .line 122
    sub-float v0, p2, v0

    .line 123
    .line 124
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    iget v5, p0, Lf2/k;->l:F

    .line 129
    .line 130
    cmpl-float v0, v0, v5

    .line 131
    .line 132
    if-lez v0, :cond_8

    .line 133
    .line 134
    iput-boolean v1, p0, Lf2/k;->m:Z

    .line 135
    .line 136
    :cond_8
    move v0, v2

    .line 137
    :goto_5
    iget-boolean v5, p0, Lf2/k;->n:Z

    .line 138
    .line 139
    if-eqz v5, :cond_9

    .line 140
    .line 141
    iget v5, p0, Lf2/k;->p:F

    .line 142
    .line 143
    sub-float v6, p2, v5

    .line 144
    .line 145
    iget v7, p0, Lf2/k;->q:F

    .line 146
    .line 147
    sub-float/2addr v7, v5

    .line 148
    mul-float/2addr v7, v6

    .line 149
    cmpg-float v5, v7, v4

    .line 150
    .line 151
    if-gez v5, :cond_a

    .line 152
    .line 153
    cmpg-float v5, v6, v4

    .line 154
    .line 155
    if-gez v5, :cond_a

    .line 156
    .line 157
    iput-boolean v2, p0, Lf2/k;->n:Z

    .line 158
    .line 159
    move v5, v1

    .line 160
    goto :goto_6

    .line 161
    :cond_9
    iget v5, p0, Lf2/k;->p:F

    .line 162
    .line 163
    sub-float v5, p2, v5

    .line 164
    .line 165
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    iget v6, p0, Lf2/k;->l:F

    .line 170
    .line 171
    cmpl-float v5, v5, v6

    .line 172
    .line 173
    if-lez v5, :cond_a

    .line 174
    .line 175
    iput-boolean v1, p0, Lf2/k;->n:Z

    .line 176
    .line 177
    :cond_a
    move v5, v2

    .line 178
    :goto_6
    iget-boolean v6, p0, Lf2/k;->o:Z

    .line 179
    .line 180
    if-eqz v6, :cond_b

    .line 181
    .line 182
    iget v6, p0, Lf2/k;->p:F

    .line 183
    .line 184
    sub-float v7, p2, v6

    .line 185
    .line 186
    iget v8, p0, Lf2/k;->q:F

    .line 187
    .line 188
    sub-float/2addr v8, v6

    .line 189
    mul-float/2addr v8, v7

    .line 190
    cmpg-float v6, v8, v4

    .line 191
    .line 192
    if-gez v6, :cond_c

    .line 193
    .line 194
    cmpl-float v4, v7, v4

    .line 195
    .line 196
    if-lez v4, :cond_c

    .line 197
    .line 198
    iput-boolean v2, p0, Lf2/k;->o:Z

    .line 199
    .line 200
    :goto_7
    move v2, v5

    .line 201
    goto :goto_8

    .line 202
    :cond_b
    iget v4, p0, Lf2/k;->p:F

    .line 203
    .line 204
    sub-float v4, p2, v4

    .line 205
    .line 206
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    iget v6, p0, Lf2/k;->l:F

    .line 211
    .line 212
    cmpl-float v4, v4, v6

    .line 213
    .line 214
    if-lez v4, :cond_c

    .line 215
    .line 216
    iput-boolean v1, p0, Lf2/k;->o:Z

    .line 217
    .line 218
    :cond_c
    move v1, v2

    .line 219
    goto :goto_7

    .line 220
    :goto_8
    iput p2, p0, Lf2/k;->q:F

    .line 221
    .line 222
    if-nez v2, :cond_d

    .line 223
    .line 224
    if-nez v0, :cond_d

    .line 225
    .line 226
    if-eqz v1, :cond_e

    .line 227
    .line 228
    :cond_d
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    check-cast p2, Lf2/q;

    .line 233
    .line 234
    iget-object v4, p2, Lf2/q;->q0:Lf2/q$i;

    .line 235
    .line 236
    iget-object p2, p2, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 237
    .line 238
    if-eqz p2, :cond_e

    .line 239
    .line 240
    invoke-virtual {p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    :goto_9
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    if-eqz v4, :cond_e

    .line 249
    .line 250
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    check-cast v4, Lf2/q$i;

    .line 255
    .line 256
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 257
    .line 258
    .line 259
    goto :goto_9

    .line 260
    :cond_e
    iget p2, p0, Lf2/k;->f:I

    .line 261
    .line 262
    if-ne p2, v3, :cond_f

    .line 263
    .line 264
    move-object p2, p1

    .line 265
    goto :goto_a

    .line 266
    :cond_f
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    check-cast p2, Lf2/q;

    .line 271
    .line 272
    iget v4, p0, Lf2/k;->f:I

    .line 273
    .line 274
    invoke-virtual {p2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 275
    .line 276
    .line 277
    move-result-object p2

    .line 278
    :goto_a
    if-eqz v2, :cond_11

    .line 279
    .line 280
    iget-object v2, p0, Lf2/k;->g:Ljava/lang/String;

    .line 281
    .line 282
    if-eqz v2, :cond_10

    .line 283
    .line 284
    invoke-virtual {p0, p2, v2}, Lf2/k;->h(Landroid/view/View;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    :cond_10
    iget v2, p0, Lf2/k;->s:I

    .line 288
    .line 289
    if-eq v2, v3, :cond_11

    .line 290
    .line 291
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    check-cast v2, Lf2/q;

    .line 296
    .line 297
    iget v4, p0, Lf2/k;->s:I

    .line 298
    .line 299
    filled-new-array {p2}, [Landroid/view/View;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-virtual {v2, v4, v5}, Lf2/q;->I(I[Landroid/view/View;)V

    .line 304
    .line 305
    .line 306
    :cond_11
    if-eqz v1, :cond_13

    .line 307
    .line 308
    iget-object v1, p0, Lf2/k;->h:Ljava/lang/String;

    .line 309
    .line 310
    if-eqz v1, :cond_12

    .line 311
    .line 312
    invoke-virtual {p0, p2, v1}, Lf2/k;->h(Landroid/view/View;Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    :cond_12
    iget v1, p0, Lf2/k;->t:I

    .line 316
    .line 317
    if-eq v1, v3, :cond_13

    .line 318
    .line 319
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    check-cast v1, Lf2/q;

    .line 324
    .line 325
    iget v2, p0, Lf2/k;->t:I

    .line 326
    .line 327
    filled-new-array {p2}, [Landroid/view/View;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    invoke-virtual {v1, v2, v4}, Lf2/q;->I(I[Landroid/view/View;)V

    .line 332
    .line 333
    .line 334
    :cond_13
    if-eqz v0, :cond_15

    .line 335
    .line 336
    iget-object v0, p0, Lf2/k;->e:Ljava/lang/String;

    .line 337
    .line 338
    if-eqz v0, :cond_14

    .line 339
    .line 340
    invoke-virtual {p0, p2, v0}, Lf2/k;->h(Landroid/view/View;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    :cond_14
    iget v0, p0, Lf2/k;->u:I

    .line 344
    .line 345
    if-eq v0, v3, :cond_15

    .line 346
    .line 347
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    check-cast p1, Lf2/q;

    .line 352
    .line 353
    iget p0, p0, Lf2/k;->u:I

    .line 354
    .line 355
    filled-new-array {p2}, [Landroid/view/View;

    .line 356
    .line 357
    .line 358
    move-result-object p2

    .line 359
    invoke-virtual {p1, p0, p2}, Lf2/q;->I(I[Landroid/view/View;)V

    .line 360
    .line 361
    .line 362
    :cond_15
    return-void
.end method

.method public final h(Landroid/view/View;Ljava/lang/String;)V
    .locals 8

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto/16 :goto_5

    .line 4
    .line 5
    :cond_0
    const-string v0, "."

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_6

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v2, 0x1

    .line 19
    if-ne v0, v2, :cond_1

    .line 20
    .line 21
    move v1, v2

    .line 22
    :cond_1
    if-nez v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p2, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    :cond_2
    iget-object v0, p0, Lf2/d;->d:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :cond_3
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_a

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/lang/String;

    .line 55
    .line 56
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 57
    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-nez v1, :cond_4

    .line 63
    .line 64
    invoke-virtual {v3, p2}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_3

    .line 69
    .line 70
    :cond_4
    iget-object v3, p0, Lf2/d;->d:Ljava/util/HashMap;

    .line 71
    .line 72
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Landroidx/constraintlayout/widget/a;

    .line 77
    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    iget-boolean v4, v2, Landroidx/constraintlayout/widget/a;->a:Z

    .line 85
    .line 86
    iget-object v5, v2, Landroidx/constraintlayout/widget/a;->b:Ljava/lang/String;

    .line 87
    .line 88
    if-nez v4, :cond_5

    .line 89
    .line 90
    const-string v4, "set"

    .line 91
    .line 92
    invoke-static {v4, v5}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    :cond_5
    :try_start_0
    sget-object v4, Landroidx/constraintlayout/widget/a$a;->a:[I

    .line 97
    .line 98
    iget-object v6, v2, Landroidx/constraintlayout/widget/a;->c:Landroidx/constraintlayout/widget/a$b;

    .line 99
    .line 100
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    aget v4, v4, v6
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 107
    .line 108
    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 109
    .line 110
    packed-switch v4, :pswitch_data_0

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :pswitch_0
    :try_start_1
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget v2, v2, Landroidx/constraintlayout/widget/a;->e:F

    .line 123
    .line 124
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v3, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :catch_0
    move-exception v2

    .line 137
    goto/16 :goto_1

    .line 138
    .line 139
    :catch_1
    move-exception v2

    .line 140
    goto/16 :goto_2

    .line 141
    .line 142
    :catch_2
    move-exception v2

    .line 143
    goto/16 :goto_3

    .line 144
    .line 145
    :pswitch_1
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    iget v2, v2, Landroidx/constraintlayout/widget/a;->e:F

    .line 154
    .line 155
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v3, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    goto :goto_0

    .line 167
    :pswitch_2
    const-class v4, Landroid/graphics/drawable/Drawable;

    .line 168
    .line 169
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    .line 178
    .line 179
    invoke-direct {v4}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 180
    .line 181
    .line 182
    iget v2, v2, Landroidx/constraintlayout/widget/a;->h:I

    .line 183
    .line 184
    invoke-virtual {v4, v2}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 185
    .line 186
    .line 187
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v3, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    goto/16 :goto_0

    .line 195
    .line 196
    :pswitch_3
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    iget v2, v2, Landroidx/constraintlayout/widget/a;->h:I

    .line 205
    .line 206
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-virtual {v3, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    goto/16 :goto_0

    .line 218
    .line 219
    :pswitch_4
    const-class v4, Ljava/lang/CharSequence;

    .line 220
    .line 221
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    iget-object v2, v2, Landroidx/constraintlayout/widget/a;->f:Ljava/lang/String;

    .line 230
    .line 231
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v3, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :pswitch_5
    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 241
    .line 242
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    iget-boolean v2, v2, Landroidx/constraintlayout/widget/a;->g:Z

    .line 251
    .line 252
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-virtual {v3, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    goto/16 :goto_0

    .line 264
    .line 265
    :pswitch_6
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {v3, v5, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    iget v2, v2, Landroidx/constraintlayout/widget/a;->d:I

    .line 274
    .line 275
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-virtual {v3, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0

    .line 284
    .line 285
    .line 286
    goto/16 :goto_0

    .line 287
    .line 288
    :goto_1
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 289
    .line 290
    .line 291
    goto/16 :goto_0

    .line 292
    .line 293
    :goto_2
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_0

    .line 297
    .line 298
    :goto_3
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    goto/16 :goto_0

    .line 302
    .line 303
    :cond_6
    iget-object v0, p0, Lf2/k;->x:Ljava/util/HashMap;

    .line 304
    .line 305
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    const/4 v2, 0x0

    .line 310
    if-eqz v0, :cond_7

    .line 311
    .line 312
    iget-object v0, p0, Lf2/k;->x:Ljava/util/HashMap;

    .line 313
    .line 314
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    check-cast v0, Ljava/lang/reflect/Method;

    .line 319
    .line 320
    if-nez v0, :cond_8

    .line 321
    .line 322
    goto :goto_5

    .line 323
    :cond_7
    move-object v0, v2

    .line 324
    :cond_8
    if-nez v0, :cond_9

    .line 325
    .line 326
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    new-array v3, v1, [Ljava/lang/Class;

    .line 331
    .line 332
    invoke-virtual {v0, p2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    iget-object v3, p0, Lf2/k;->x:Ljava/util/HashMap;

    .line 337
    .line 338
    invoke-virtual {v3, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_3

    .line 339
    .line 340
    .line 341
    goto :goto_4

    .line 342
    :catch_3
    iget-object p0, p0, Lf2/k;->x:Ljava/util/HashMap;

    .line 343
    .line 344
    invoke-virtual {p0, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    invoke-static {p1}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    return-void

    .line 354
    :cond_9
    :goto_4
    :try_start_3
    new-array p0, v1, [Ljava/lang/Object;

    .line 355
    .line 356
    invoke-virtual {v0, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    .line 357
    .line 358
    .line 359
    return-void

    .line 360
    :catch_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 361
    .line 362
    .line 363
    invoke-static {p1}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    :cond_a
    :goto_5
    return-void

    .line 367
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_6
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
