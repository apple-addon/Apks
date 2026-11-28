.class public final Lf2/f;
.super Lf2/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/f$a;
    }
.end annotation


# instance fields
.field public e:I

.field public f:I

.field public g:Ljava/lang/String;

.field public h:F

.field public i:F

.field public j:F

.field public k:F

.field public l:I

.field public m:F

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:F

.field public w:F


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lf2/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lf2/f;->e:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lf2/f;->f:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Lf2/f;->g:Ljava/lang/String;

    .line 12
    .line 13
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 14
    .line 15
    iput v1, p0, Lf2/f;->h:F

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    iput v2, p0, Lf2/f;->i:F

    .line 19
    .line 20
    iput v2, p0, Lf2/f;->j:F

    .line 21
    .line 22
    iput v1, p0, Lf2/f;->k:F

    .line 23
    .line 24
    iput v0, p0, Lf2/f;->l:I

    .line 25
    .line 26
    iput v1, p0, Lf2/f;->m:F

    .line 27
    .line 28
    iput v1, p0, Lf2/f;->n:F

    .line 29
    .line 30
    iput v1, p0, Lf2/f;->o:F

    .line 31
    .line 32
    iput v1, p0, Lf2/f;->p:F

    .line 33
    .line 34
    iput v1, p0, Lf2/f;->q:F

    .line 35
    .line 36
    iput v1, p0, Lf2/f;->r:F

    .line 37
    .line 38
    iput v1, p0, Lf2/f;->s:F

    .line 39
    .line 40
    iput v1, p0, Lf2/f;->t:F

    .line 41
    .line 42
    iput v1, p0, Lf2/f;->u:F

    .line 43
    .line 44
    iput v1, p0, Lf2/f;->v:F

    .line 45
    .line 46
    iput v1, p0, Lf2/f;->w:F

    .line 47
    .line 48
    new-instance v0, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lf2/d;->d:Ljava/util/HashMap;

    .line 54
    .line 55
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
    new-instance v0, Lf2/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lf2/f;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {v0, p0}, Lf2/d;->c(Lf2/d;)Lf2/d;

    .line 7
    .line 8
    .line 9
    iget v1, p0, Lf2/f;->e:I

    .line 10
    .line 11
    iput v1, v0, Lf2/f;->e:I

    .line 12
    .line 13
    iget v1, p0, Lf2/f;->f:I

    .line 14
    .line 15
    iput v1, v0, Lf2/f;->f:I

    .line 16
    .line 17
    iget-object v1, p0, Lf2/f;->g:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v1, v0, Lf2/f;->g:Ljava/lang/String;

    .line 20
    .line 21
    iget v1, p0, Lf2/f;->h:F

    .line 22
    .line 23
    iput v1, v0, Lf2/f;->h:F

    .line 24
    .line 25
    iget v1, p0, Lf2/f;->i:F

    .line 26
    .line 27
    iput v1, v0, Lf2/f;->i:F

    .line 28
    .line 29
    iget v1, p0, Lf2/f;->j:F

    .line 30
    .line 31
    iput v1, v0, Lf2/f;->j:F

    .line 32
    .line 33
    iget v1, p0, Lf2/f;->k:F

    .line 34
    .line 35
    iput v1, v0, Lf2/f;->k:F

    .line 36
    .line 37
    iget v1, p0, Lf2/f;->l:I

    .line 38
    .line 39
    iput v1, v0, Lf2/f;->l:I

    .line 40
    .line 41
    iget v1, p0, Lf2/f;->m:F

    .line 42
    .line 43
    iput v1, v0, Lf2/f;->m:F

    .line 44
    .line 45
    iget v1, p0, Lf2/f;->n:F

    .line 46
    .line 47
    iput v1, v0, Lf2/f;->n:F

    .line 48
    .line 49
    iget v1, p0, Lf2/f;->o:F

    .line 50
    .line 51
    iput v1, v0, Lf2/f;->o:F

    .line 52
    .line 53
    iget v1, p0, Lf2/f;->p:F

    .line 54
    .line 55
    iput v1, v0, Lf2/f;->p:F

    .line 56
    .line 57
    iget v1, p0, Lf2/f;->q:F

    .line 58
    .line 59
    iput v1, v0, Lf2/f;->q:F

    .line 60
    .line 61
    iget v1, p0, Lf2/f;->r:F

    .line 62
    .line 63
    iput v1, v0, Lf2/f;->r:F

    .line 64
    .line 65
    iget v1, p0, Lf2/f;->s:F

    .line 66
    .line 67
    iput v1, v0, Lf2/f;->s:F

    .line 68
    .line 69
    iget v1, p0, Lf2/f;->t:F

    .line 70
    .line 71
    iput v1, v0, Lf2/f;->t:F

    .line 72
    .line 73
    iget v1, p0, Lf2/f;->u:F

    .line 74
    .line 75
    iput v1, v0, Lf2/f;->u:F

    .line 76
    .line 77
    iget v1, p0, Lf2/f;->v:F

    .line 78
    .line 79
    iput v1, v0, Lf2/f;->v:F

    .line 80
    .line 81
    iget p0, p0, Lf2/f;->w:F

    .line 82
    .line 83
    iput p0, v0, Lf2/f;->w:F

    .line 84
    .line 85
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
    invoke-virtual {p0}, Lf2/f;->b()Lf2/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final d(Ljava/util/HashSet;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lf2/f;->m:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "alpha"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v0, p0, Lf2/f;->n:F

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const-string v0, "elevation"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    :cond_1
    iget v0, p0, Lf2/f;->o:F

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    const-string v0, "rotation"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_2
    iget v0, p0, Lf2/f;->q:F

    .line 41
    .line 42
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    const-string v0, "rotationX"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_3
    iget v0, p0, Lf2/f;->r:F

    .line 54
    .line 55
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    const-string v0, "rotationY"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :cond_4
    iget v0, p0, Lf2/f;->s:F

    .line 67
    .line 68
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_5

    .line 73
    .line 74
    const-string v0, "scaleX"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    :cond_5
    iget v0, p0, Lf2/f;->t:F

    .line 80
    .line 81
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_6

    .line 86
    .line 87
    const-string v0, "scaleY"

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    :cond_6
    iget v0, p0, Lf2/f;->p:F

    .line 93
    .line 94
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_7

    .line 99
    .line 100
    const-string v0, "transitionPathRotate"

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    :cond_7
    iget v0, p0, Lf2/f;->u:F

    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_8

    .line 112
    .line 113
    const-string v0, "translationX"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_8
    iget v0, p0, Lf2/f;->v:F

    .line 119
    .line 120
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_9

    .line 125
    .line 126
    const-string v0, "translationY"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_9
    iget v0, p0, Lf2/f;->w:F

    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_a

    .line 138
    .line 139
    const-string v0, "translationZ"

    .line 140
    .line 141
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    :cond_a
    iget-object v0, p0, Lf2/d;->d:Ljava/util/HashMap;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-lez v0, :cond_b

    .line 151
    .line 152
    iget-object p0, p0, Lf2/d;->d:Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-eqz v0, :cond_b

    .line 167
    .line 168
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Ljava/lang/String;

    .line 173
    .line 174
    new-instance v1, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v2, "CUSTOM,"

    .line 177
    .line 178
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_b
    return-void
.end method

.method public final e(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    sget-object v0, Lg2/d;->h:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lf2/f$a;->a:Landroid/util/SparseIntArray;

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
    if-ge v0, p2, :cond_5

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    sget-object v2, Lf2/f$a;->a:Landroid/util/SparseIntArray;

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->get(I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x3

    .line 27
    packed-switch v3, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->get(I)I

    .line 34
    .line 35
    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :pswitch_0
    iget v2, p0, Lf2/f;->j:F

    .line 39
    .line 40
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/high16 v2, 0x43b40000    # 360.0f

    .line 45
    .line 46
    div-float/2addr v1, v2

    .line 47
    iput v1, p0, Lf2/f;->j:F

    .line 48
    .line 49
    goto/16 :goto_1

    .line 50
    .line 51
    :pswitch_1
    iget v2, p0, Lf2/f;->k:F

    .line 52
    .line 53
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    iput v1, p0, Lf2/f;->k:F

    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :pswitch_2
    iget v2, p0, Lf2/f;->w:F

    .line 62
    .line 63
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    iput v1, p0, Lf2/f;->w:F

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :pswitch_3
    iget v2, p0, Lf2/f;->v:F

    .line 72
    .line 73
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    iput v1, p0, Lf2/f;->v:F

    .line 78
    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :pswitch_4
    iget v2, p0, Lf2/f;->u:F

    .line 82
    .line 83
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    iput v1, p0, Lf2/f;->u:F

    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :pswitch_5
    iget v2, p0, Lf2/f;->t:F

    .line 92
    .line 93
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    iput v1, p0, Lf2/f;->t:F

    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :pswitch_6
    iget v2, p0, Lf2/f;->s:F

    .line 102
    .line 103
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    iput v1, p0, Lf2/f;->s:F

    .line 108
    .line 109
    goto/16 :goto_1

    .line 110
    .line 111
    :pswitch_7
    iget v2, p0, Lf2/f;->p:F

    .line 112
    .line 113
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    iput v1, p0, Lf2/f;->p:F

    .line 118
    .line 119
    goto/16 :goto_1

    .line 120
    .line 121
    :pswitch_8
    iget v2, p0, Lf2/f;->r:F

    .line 122
    .line 123
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    iput v1, p0, Lf2/f;->r:F

    .line 128
    .line 129
    goto/16 :goto_1

    .line 130
    .line 131
    :pswitch_9
    iget v2, p0, Lf2/f;->q:F

    .line 132
    .line 133
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    iput v1, p0, Lf2/f;->q:F

    .line 138
    .line 139
    goto/16 :goto_1

    .line 140
    .line 141
    :pswitch_a
    iget v2, p0, Lf2/f;->o:F

    .line 142
    .line 143
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    iput v1, p0, Lf2/f;->o:F

    .line 148
    .line 149
    goto/16 :goto_1

    .line 150
    .line 151
    :pswitch_b
    iget v2, p0, Lf2/f;->n:F

    .line 152
    .line 153
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    iput v1, p0, Lf2/f;->n:F

    .line 158
    .line 159
    goto/16 :goto_1

    .line 160
    .line 161
    :pswitch_c
    iget v2, p0, Lf2/f;->m:F

    .line 162
    .line 163
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    iput v1, p0, Lf2/f;->m:F

    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :pswitch_d
    iget v2, p0, Lf2/f;->l:I

    .line 172
    .line 173
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    iput v1, p0, Lf2/f;->l:I

    .line 178
    .line 179
    goto/16 :goto_1

    .line 180
    .line 181
    :pswitch_e
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    iget v2, v2, Landroid/util/TypedValue;->type:I

    .line 186
    .line 187
    const/4 v3, 0x5

    .line 188
    if-ne v2, v3, :cond_0

    .line 189
    .line 190
    iget v2, p0, Lf2/f;->i:F

    .line 191
    .line 192
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    iput v1, p0, Lf2/f;->i:F

    .line 197
    .line 198
    goto/16 :goto_1

    .line 199
    .line 200
    :cond_0
    iget v2, p0, Lf2/f;->i:F

    .line 201
    .line 202
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    iput v1, p0, Lf2/f;->i:F

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :pswitch_f
    iget v2, p0, Lf2/f;->h:F

    .line 210
    .line 211
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    iput v1, p0, Lf2/f;->h:F

    .line 216
    .line 217
    goto :goto_1

    .line 218
    :pswitch_10
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    iget v2, v2, Landroid/util/TypedValue;->type:I

    .line 223
    .line 224
    if-ne v2, v4, :cond_1

    .line 225
    .line 226
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    iput-object v1, p0, Lf2/f;->g:Ljava/lang/String;

    .line 231
    .line 232
    const/4 v1, 0x7

    .line 233
    iput v1, p0, Lf2/f;->f:I

    .line 234
    .line 235
    goto :goto_1

    .line 236
    :cond_1
    iget v2, p0, Lf2/f;->f:I

    .line 237
    .line 238
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    iput v1, p0, Lf2/f;->f:I

    .line 243
    .line 244
    goto :goto_1

    .line 245
    :pswitch_11
    iget v2, p0, Lf2/f;->e:I

    .line 246
    .line 247
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    iput v1, p0, Lf2/f;->e:I

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :pswitch_12
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    goto :goto_1

    .line 258
    :pswitch_13
    iget v2, p0, Lf2/d;->a:I

    .line 259
    .line 260
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    iput v1, p0, Lf2/d;->a:I

    .line 265
    .line 266
    goto :goto_1

    .line 267
    :pswitch_14
    sget-boolean v2, Lf2/q;->i1:Z

    .line 268
    .line 269
    if-eqz v2, :cond_2

    .line 270
    .line 271
    iget v2, p0, Lf2/d;->b:I

    .line 272
    .line 273
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    iput v2, p0, Lf2/d;->b:I

    .line 278
    .line 279
    const/4 v3, -0x1

    .line 280
    if-ne v2, v3, :cond_4

    .line 281
    .line 282
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    iput-object v1, p0, Lf2/d;->c:Ljava/lang/String;

    .line 287
    .line 288
    goto :goto_1

    .line 289
    :cond_2
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    iget v2, v2, Landroid/util/TypedValue;->type:I

    .line 294
    .line 295
    if-ne v2, v4, :cond_3

    .line 296
    .line 297
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    iput-object v1, p0, Lf2/d;->c:Ljava/lang/String;

    .line 302
    .line 303
    goto :goto_1

    .line 304
    :cond_3
    iget v2, p0, Lf2/d;->b:I

    .line 305
    .line 306
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    iput v1, p0, Lf2/d;->b:I

    .line 311
    .line 312
    :cond_4
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 313
    .line 314
    goto/16 :goto_0

    .line 315
    .line 316
    :cond_5
    return-void

    .line 317
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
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
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/util/HashMap;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Le2/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    const/4 v3, -0x1

    .line 7
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-eqz v5, :cond_16

    .line 20
    .line 21
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    check-cast v5, Ljava/lang/String;

    .line 26
    .line 27
    const-string v6, "CUSTOM"

    .line 28
    .line 29
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_4

    .line 34
    .line 35
    invoke-virtual {v5, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    iget-object v7, v0, Lf2/d;->d:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Landroidx/constraintlayout/widget/a;

    .line 46
    .line 47
    if-eqz v6, :cond_0

    .line 48
    .line 49
    sget-object v7, Landroidx/constraintlayout/widget/a$b;->FLOAT_TYPE:Landroidx/constraintlayout/widget/a$b;

    .line 50
    .line 51
    iget-object v8, v6, Landroidx/constraintlayout/widget/a;->c:Landroidx/constraintlayout/widget/a$b;

    .line 52
    .line 53
    if-eq v8, v7, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Le2/c;

    .line 61
    .line 62
    if-nez v5, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    iget v12, v0, Lf2/d;->a:I

    .line 66
    .line 67
    iget v13, v0, Lf2/f;->f:I

    .line 68
    .line 69
    iget-object v14, v0, Lf2/f;->g:Ljava/lang/String;

    .line 70
    .line 71
    iget v15, v0, Lf2/f;->l:I

    .line 72
    .line 73
    iget v8, v0, Lf2/f;->h:F

    .line 74
    .line 75
    iget v9, v0, Lf2/f;->i:F

    .line 76
    .line 77
    iget v10, v0, Lf2/f;->j:F

    .line 78
    .line 79
    invoke-virtual {v6}, Landroidx/constraintlayout/widget/a;->a()F

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    iget-object v7, v5, LX1/e;->f:Ljava/util/ArrayList;

    .line 84
    .line 85
    move-object/from16 v16, v7

    .line 86
    .line 87
    new-instance v7, LX1/e$b;

    .line 88
    .line 89
    move-object/from16 v2, v16

    .line 90
    .line 91
    invoke-direct/range {v7 .. v12}, LX1/e$b;-><init>(FFFFI)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    if-eq v15, v3, :cond_3

    .line 98
    .line 99
    iput v15, v5, LX1/e;->e:I

    .line 100
    .line 101
    :cond_3
    iput v13, v5, LX1/e;->c:I

    .line 102
    .line 103
    invoke-virtual {v5, v6}, LX1/e;->b(Landroidx/constraintlayout/widget/a;)V

    .line 104
    .line 105
    .line 106
    iput-object v14, v5, LX1/e;->d:Ljava/lang/String;

    .line 107
    .line 108
    :goto_1
    const/4 v2, 0x7

    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    sparse-switch v2, :sswitch_data_0

    .line 115
    .line 116
    .line 117
    :goto_2
    move v2, v3

    .line 118
    goto/16 :goto_3

    .line 119
    .line 120
    :sswitch_0
    const-string v2, "wavePhase"

    .line 121
    .line 122
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-nez v2, :cond_5

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_5
    const/16 v2, 0xd

    .line 130
    .line 131
    goto/16 :goto_3

    .line 132
    .line 133
    :sswitch_1
    const-string v2, "waveOffset"

    .line 134
    .line 135
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-nez v2, :cond_6

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_6
    const/16 v2, 0xc

    .line 143
    .line 144
    goto/16 :goto_3

    .line 145
    .line 146
    :sswitch_2
    const-string v2, "alpha"

    .line 147
    .line 148
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-nez v2, :cond_7

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_7
    const/16 v2, 0xb

    .line 156
    .line 157
    goto/16 :goto_3

    .line 158
    .line 159
    :sswitch_3
    const-string v2, "transitionPathRotate"

    .line 160
    .line 161
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-nez v2, :cond_8

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_8
    const/16 v2, 0xa

    .line 169
    .line 170
    goto/16 :goto_3

    .line 171
    .line 172
    :sswitch_4
    const-string v2, "elevation"

    .line 173
    .line 174
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-nez v2, :cond_9

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_9
    const/16 v2, 0x9

    .line 182
    .line 183
    goto/16 :goto_3

    .line 184
    .line 185
    :sswitch_5
    const-string v2, "rotation"

    .line 186
    .line 187
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-nez v2, :cond_a

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_a
    const/16 v2, 0x8

    .line 195
    .line 196
    goto/16 :goto_3

    .line 197
    .line 198
    :sswitch_6
    const-string v2, "scaleY"

    .line 199
    .line 200
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-nez v2, :cond_b

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_b
    const/4 v2, 0x7

    .line 208
    goto :goto_3

    .line 209
    :sswitch_7
    const-string v2, "scaleX"

    .line 210
    .line 211
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-nez v2, :cond_c

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_c
    const/4 v2, 0x6

    .line 219
    goto :goto_3

    .line 220
    :sswitch_8
    const-string v2, "progress"

    .line 221
    .line 222
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-nez v2, :cond_d

    .line 227
    .line 228
    goto :goto_2

    .line 229
    :cond_d
    const/4 v2, 0x5

    .line 230
    goto :goto_3

    .line 231
    :sswitch_9
    const-string v2, "translationZ"

    .line 232
    .line 233
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-nez v2, :cond_e

    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_e
    const/4 v2, 0x4

    .line 241
    goto :goto_3

    .line 242
    :sswitch_a
    const-string v2, "translationY"

    .line 243
    .line 244
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-nez v2, :cond_f

    .line 249
    .line 250
    goto/16 :goto_2

    .line 251
    .line 252
    :cond_f
    const/4 v2, 0x3

    .line 253
    goto :goto_3

    .line 254
    :sswitch_b
    const-string v2, "translationX"

    .line 255
    .line 256
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-nez v2, :cond_10

    .line 261
    .line 262
    goto/16 :goto_2

    .line 263
    .line 264
    :cond_10
    const/4 v2, 0x2

    .line 265
    goto :goto_3

    .line 266
    :sswitch_c
    const-string v2, "rotationY"

    .line 267
    .line 268
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-nez v2, :cond_11

    .line 273
    .line 274
    goto/16 :goto_2

    .line 275
    .line 276
    :cond_11
    const/4 v2, 0x1

    .line 277
    goto :goto_3

    .line 278
    :sswitch_d
    const-string v2, "rotationX"

    .line 279
    .line 280
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    if-nez v2, :cond_12

    .line 285
    .line 286
    goto/16 :goto_2

    .line 287
    .line 288
    :cond_12
    const/4 v2, 0x0

    .line 289
    :goto_3
    packed-switch v2, :pswitch_data_0

    .line 290
    .line 291
    .line 292
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 293
    .line 294
    .line 295
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 296
    .line 297
    :goto_4
    move v10, v2

    .line 298
    goto :goto_5

    .line 299
    :pswitch_0
    iget v2, v0, Lf2/f;->j:F

    .line 300
    .line 301
    goto :goto_4

    .line 302
    :pswitch_1
    iget v2, v0, Lf2/f;->i:F

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :pswitch_2
    iget v2, v0, Lf2/f;->m:F

    .line 306
    .line 307
    goto :goto_4

    .line 308
    :pswitch_3
    iget v2, v0, Lf2/f;->p:F

    .line 309
    .line 310
    goto :goto_4

    .line 311
    :pswitch_4
    iget v2, v0, Lf2/f;->n:F

    .line 312
    .line 313
    goto :goto_4

    .line 314
    :pswitch_5
    iget v2, v0, Lf2/f;->o:F

    .line 315
    .line 316
    goto :goto_4

    .line 317
    :pswitch_6
    iget v2, v0, Lf2/f;->t:F

    .line 318
    .line 319
    goto :goto_4

    .line 320
    :pswitch_7
    iget v2, v0, Lf2/f;->s:F

    .line 321
    .line 322
    goto :goto_4

    .line 323
    :pswitch_8
    iget v2, v0, Lf2/f;->k:F

    .line 324
    .line 325
    goto :goto_4

    .line 326
    :pswitch_9
    iget v2, v0, Lf2/f;->w:F

    .line 327
    .line 328
    goto :goto_4

    .line 329
    :pswitch_a
    iget v2, v0, Lf2/f;->v:F

    .line 330
    .line 331
    goto :goto_4

    .line 332
    :pswitch_b
    iget v2, v0, Lf2/f;->u:F

    .line 333
    .line 334
    goto :goto_4

    .line 335
    :pswitch_c
    iget v2, v0, Lf2/f;->r:F

    .line 336
    .line 337
    goto :goto_4

    .line 338
    :pswitch_d
    iget v2, v0, Lf2/f;->q:F

    .line 339
    .line 340
    goto :goto_4

    .line 341
    :goto_5
    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    if-eqz v2, :cond_13

    .line 346
    .line 347
    goto/16 :goto_1

    .line 348
    .line 349
    :cond_13
    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    check-cast v2, Le2/c;

    .line 354
    .line 355
    if-nez v2, :cond_14

    .line 356
    .line 357
    goto/16 :goto_1

    .line 358
    .line 359
    :cond_14
    iget v11, v0, Lf2/d;->a:I

    .line 360
    .line 361
    iget v5, v0, Lf2/f;->f:I

    .line 362
    .line 363
    iget-object v12, v0, Lf2/f;->g:Ljava/lang/String;

    .line 364
    .line 365
    iget v13, v0, Lf2/f;->l:I

    .line 366
    .line 367
    iget v7, v0, Lf2/f;->h:F

    .line 368
    .line 369
    iget v8, v0, Lf2/f;->i:F

    .line 370
    .line 371
    iget v9, v0, Lf2/f;->j:F

    .line 372
    .line 373
    iget-object v14, v2, LX1/e;->f:Ljava/util/ArrayList;

    .line 374
    .line 375
    new-instance v6, LX1/e$b;

    .line 376
    .line 377
    invoke-direct/range {v6 .. v11}, LX1/e$b;-><init>(FFFFI)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    if-eq v13, v3, :cond_15

    .line 384
    .line 385
    iput v13, v2, LX1/e;->e:I

    .line 386
    .line 387
    :cond_15
    iput v5, v2, LX1/e;->c:I

    .line 388
    .line 389
    iput-object v12, v2, LX1/e;->d:Ljava/lang/String;

    .line 390
    .line 391
    goto/16 :goto_1

    .line 392
    .line 393
    :cond_16
    return-void

    .line 394
    nop

    .line 395
    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_d
        -0x4a771f65 -> :sswitch_c
        -0x490b9c39 -> :sswitch_b
        -0x490b9c38 -> :sswitch_a
        -0x490b9c37 -> :sswitch_9
        -0x3bab3dd3 -> :sswitch_8
        -0x3621dfb2 -> :sswitch_7
        -0x3621dfb1 -> :sswitch_6
        -0x266f082 -> :sswitch_5
        -0x42d1a3 -> :sswitch_4
        0x2382115 -> :sswitch_3
        0x589b15e -> :sswitch_2
        0x94e04ec -> :sswitch_1
        0x5b327a02 -> :sswitch_0
    .end sparse-switch

    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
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
        :pswitch_0
    .end packed-switch
.end method
