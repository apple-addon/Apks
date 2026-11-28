.class public final Lf2/h;
.super Lf2/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/h$a;
    }
.end annotation


# instance fields
.field public f:Ljava/lang/String;

.field public g:I

.field public h:I

.field public i:F

.field public j:F

.field public k:F

.field public l:F

.field public m:F

.field public n:F

.field public o:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lf2/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lf2/i;->e:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lf2/h;->f:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    iput v0, p0, Lf2/h;->g:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lf2/h;->h:I

    .line 15
    .line 16
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 17
    .line 18
    iput v1, p0, Lf2/h;->i:F

    .line 19
    .line 20
    iput v1, p0, Lf2/h;->j:F

    .line 21
    .line 22
    iput v1, p0, Lf2/h;->k:F

    .line 23
    .line 24
    iput v1, p0, Lf2/h;->l:F

    .line 25
    .line 26
    iput v1, p0, Lf2/h;->m:F

    .line 27
    .line 28
    iput v1, p0, Lf2/h;->n:F

    .line 29
    .line 30
    iput v0, p0, Lf2/h;->o:I

    .line 31
    .line 32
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
    new-instance v0, Lf2/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lf2/h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {v0, p0}, Lf2/d;->c(Lf2/d;)Lf2/d;

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lf2/h;->f:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v1, v0, Lf2/h;->f:Ljava/lang/String;

    .line 12
    .line 13
    iget v1, p0, Lf2/h;->g:I

    .line 14
    .line 15
    iput v1, v0, Lf2/h;->g:I

    .line 16
    .line 17
    iget v1, p0, Lf2/h;->h:I

    .line 18
    .line 19
    iput v1, v0, Lf2/h;->h:I

    .line 20
    .line 21
    iget v1, p0, Lf2/h;->i:F

    .line 22
    .line 23
    iput v1, v0, Lf2/h;->i:F

    .line 24
    .line 25
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 26
    .line 27
    iput v1, v0, Lf2/h;->j:F

    .line 28
    .line 29
    iget v1, p0, Lf2/h;->k:F

    .line 30
    .line 31
    iput v1, v0, Lf2/h;->k:F

    .line 32
    .line 33
    iget v1, p0, Lf2/h;->l:F

    .line 34
    .line 35
    iput v1, v0, Lf2/h;->l:F

    .line 36
    .line 37
    iget v1, p0, Lf2/h;->m:F

    .line 38
    .line 39
    iput v1, v0, Lf2/h;->m:F

    .line 40
    .line 41
    iget p0, p0, Lf2/h;->n:F

    .line 42
    .line 43
    iput p0, v0, Lf2/h;->n:F

    .line 44
    .line 45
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
    invoke-virtual {p0}, Lf2/h;->b()Lf2/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final e(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    sget-object v0, Lg2/d;->i:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lf2/h$a;->a:Landroid/util/SparseIntArray;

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
    move v1, v0

    .line 15
    :goto_0
    if-ge v1, p2, :cond_4

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sget-object v3, Lf2/h$a;->a:Landroid/util/SparseIntArray;

    .line 22
    .line 23
    invoke-virtual {v3, v2}, Landroid/util/SparseIntArray;->get(I)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const/4 v5, 0x3

    .line 28
    packed-switch v4, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v2}, Landroid/util/SparseIntArray;->get(I)I

    .line 35
    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :pswitch_0
    iget v3, p0, Lf2/h;->j:F

    .line 40
    .line 41
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    iput v2, p0, Lf2/h;->j:F

    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :pswitch_1
    iget v3, p0, Lf2/h;->i:F

    .line 50
    .line 51
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    iput v2, p0, Lf2/h;->i:F

    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :pswitch_2
    iget v3, p0, Lf2/h;->g:I

    .line 60
    .line 61
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    iput v2, p0, Lf2/h;->g:I

    .line 66
    .line 67
    goto/16 :goto_1

    .line 68
    .line 69
    :pswitch_3
    iget v3, p0, Lf2/h;->o:I

    .line 70
    .line 71
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    iput v2, p0, Lf2/h;->o:I

    .line 76
    .line 77
    goto/16 :goto_1

    .line 78
    .line 79
    :pswitch_4
    iget v3, p0, Lf2/h;->j:F

    .line 80
    .line 81
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    iput v2, p0, Lf2/h;->i:F

    .line 86
    .line 87
    iput v2, p0, Lf2/h;->j:F

    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :pswitch_5
    iget v3, p0, Lf2/h;->l:F

    .line 92
    .line 93
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    iput v2, p0, Lf2/h;->l:F

    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :pswitch_6
    iget v3, p0, Lf2/h;->k:F

    .line 102
    .line 103
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    iput v2, p0, Lf2/h;->k:F

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :pswitch_7
    iget v3, p0, Lf2/h;->h:I

    .line 111
    .line 112
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    iput v2, p0, Lf2/h;->h:I

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :pswitch_8
    iget v3, p0, Lf2/i;->e:I

    .line 120
    .line 121
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    iput v2, p0, Lf2/i;->e:I

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :pswitch_9
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    iget v3, v3, Landroid/util/TypedValue;->type:I

    .line 133
    .line 134
    if-ne v3, v5, :cond_0

    .line 135
    .line 136
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    iput-object v2, p0, Lf2/h;->f:Ljava/lang/String;

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_0
    sget-object v3, LX1/c;->c:[Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    aget-object v2, v3, v2

    .line 150
    .line 151
    iput-object v2, p0, Lf2/h;->f:Ljava/lang/String;

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :pswitch_a
    iget v3, p0, Lf2/d;->a:I

    .line 155
    .line 156
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    iput v2, p0, Lf2/d;->a:I

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :pswitch_b
    sget-boolean v3, Lf2/q;->i1:Z

    .line 164
    .line 165
    if-eqz v3, :cond_1

    .line 166
    .line 167
    iget v3, p0, Lf2/d;->b:I

    .line 168
    .line 169
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    iput v3, p0, Lf2/d;->b:I

    .line 174
    .line 175
    const/4 v4, -0x1

    .line 176
    if-ne v3, v4, :cond_3

    .line 177
    .line 178
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    iput-object v2, p0, Lf2/d;->c:Ljava/lang/String;

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_1
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    iget v3, v3, Landroid/util/TypedValue;->type:I

    .line 190
    .line 191
    if-ne v3, v5, :cond_2

    .line 192
    .line 193
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    iput-object v2, p0, Lf2/d;->c:Ljava/lang/String;

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_2
    iget v3, p0, Lf2/d;->b:I

    .line 201
    .line 202
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    iput v2, p0, Lf2/d;->b:I

    .line 207
    .line 208
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 209
    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :cond_4
    return-void

    .line 213
    :pswitch_data_0
    .packed-switch 0x1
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
