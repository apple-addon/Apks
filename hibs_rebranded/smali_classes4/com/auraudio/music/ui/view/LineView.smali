.class public Lcom/auraudio/music/ui/view/LineView;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/LineView$a;,
        Lcom/auraudio/music/ui/view/LineView$b;
    }
.end annotation


# static fields
.field public static H:I = 0xc

.field public static final I:I = -0x1

.field public static final K:I = 0x1

.field public static final L:I


# instance fields
.field public final C:I

.field public final D:I

.field public E:I

.field public a:I

.field public b:I

.field public c:Landroid/graphics/Paint;

.field public d:I

.field public e:I

.field public final f:I

.field public g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "[F>;"
        }
    .end annotation
.end field

.field public h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "[F>;"
        }
    .end annotation
.end field

.field public i:Z

.field public j:Z

.field public k:I

.field public l:I

.field public m:Landroid/graphics/Path;

.field public n:Landroid/graphics/Path;

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public q:Z

.field public r:Z

.field public s:Lcom/auraudio/music/ui/view/LineView$a;

.field public t:I

.field public u:I

.field public v:F

.field public w:I

.field public x:I

.field public final y:I

.field public final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/LineView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/view/LineView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p2, 0xf

    .line 4
    iput p2, p0, Lcom/auraudio/music/ui/view/LineView;->d:I

    const/4 p2, 0x3

    .line 5
    iput p2, p0, Lcom/auraudio/music/ui/view/LineView;->f:I

    .line 6
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 7
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    const/4 p3, 0x1

    .line 8
    iput-boolean p3, p0, Lcom/auraudio/music/ui/view/LineView;->i:Z

    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/LineView;->j:Z

    const/16 v1, 0xa

    .line 10
    iput v1, p0, Lcom/auraudio/music/ui/view/LineView;->t:I

    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->u:I

    .line 12
    iput p3, p0, Lcom/auraudio/music/ui/view/LineView;->y:I

    const/4 p3, 0x2

    .line 13
    iput p3, p0, Lcom/auraudio/music/ui/view/LineView;->z:I

    .line 14
    iput p2, p0, Lcom/auraudio/music/ui/view/LineView;->C:I

    const/4 p3, -0x1

    .line 15
    iput p3, p0, Lcom/auraudio/music/ui/view/LineView;->D:I

    .line 16
    iput p2, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 17
    const-string p2, "window"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/WindowManager;

    .line 18
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Display;->getWidth()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/ui/view/LineView;->a:I

    .line 19
    div-int/lit8 p1, p1, 0xc

    iput p1, p0, Lcom/auraudio/music/ui/view/LineView;->e:I

    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/LineView;->i()V

    return-void
.end method


# virtual methods
.method public a(FF)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/LineView;->c(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    new-array v0, v0, [F

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aput p1, v0, v1

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    aput p2, v0, p1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 22
    .line 23
    new-instance p2, Lcom/auraudio/music/ui/view/LineView$b;

    .line 24
    .line 25
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/view/LineView$b;-><init>(Lcom/auraudio/music/ui/view/LineView;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final b(Ljava/util/List;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "LH4/g;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, v0, -0x1

    .line 6
    .line 7
    new-array v2, v0, [F

    .line 8
    .line 9
    new-array v3, v0, [F

    .line 10
    .line 11
    new-array v4, v0, [F

    .line 12
    .line 13
    const/high16 v5, 0x3f000000    # 0.5f

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    aput v5, v2, v6

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    const/4 v7, 0x1

    .line 20
    :goto_0
    const/high16 v8, 0x3f800000    # 1.0f

    .line 21
    .line 22
    if-ge v7, v1, :cond_0

    .line 23
    .line 24
    add-int/lit8 v9, v7, -0x1

    .line 25
    .line 26
    aget v9, v2, v9

    .line 27
    .line 28
    const/high16 v10, 0x40800000    # 4.0f

    .line 29
    .line 30
    sub-float/2addr v10, v9

    .line 31
    div-float/2addr v8, v10

    .line 32
    aput v8, v2, v7

    .line 33
    .line 34
    add-int/lit8 v7, v7, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    add-int/lit8 v0, v0, -0x2

    .line 38
    .line 39
    aget v7, v2, v0

    .line 40
    .line 41
    const/high16 v9, 0x40000000    # 2.0f

    .line 42
    .line 43
    sub-float v7, v9, v7

    .line 44
    .line 45
    div-float/2addr v8, v7

    .line 46
    aput v8, v2, v1

    .line 47
    .line 48
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    check-cast v7, Ljava/lang/Integer;

    .line 53
    .line 54
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    check-cast v8, Ljava/lang/Integer;

    .line 63
    .line 64
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    sub-int/2addr v7, v8

    .line 69
    mul-int/lit8 v7, v7, 0x3

    .line 70
    .line 71
    int-to-float v7, v7

    .line 72
    aget v8, v2, v6

    .line 73
    .line 74
    mul-float v7, v7, v8

    .line 75
    .line 76
    aput v7, v3, v6

    .line 77
    .line 78
    :goto_1
    if-ge v5, v1, :cond_1

    .line 79
    .line 80
    add-int/lit8 v7, v5, 0x1

    .line 81
    .line 82
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    check-cast v8, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    add-int/lit8 v10, v5, -0x1

    .line 93
    .line 94
    invoke-interface {p1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    check-cast v11, Ljava/lang/Integer;

    .line 99
    .line 100
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result v11

    .line 104
    sub-int/2addr v8, v11

    .line 105
    mul-int/lit8 v8, v8, 0x3

    .line 106
    .line 107
    int-to-float v8, v8

    .line 108
    aget v10, v3, v10

    .line 109
    .line 110
    sub-float/2addr v8, v10

    .line 111
    aget v10, v2, v5

    .line 112
    .line 113
    mul-float v8, v8, v10

    .line 114
    .line 115
    aput v8, v3, v5

    .line 116
    .line 117
    move v5, v7

    .line 118
    goto :goto_1

    .line 119
    :cond_1
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    check-cast v5, Ljava/lang/Integer;

    .line 124
    .line 125
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    check-cast v7, Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    sub-int/2addr v5, v7

    .line 140
    mul-int/lit8 v5, v5, 0x3

    .line 141
    .line 142
    int-to-float v5, v5

    .line 143
    aget v7, v3, v0

    .line 144
    .line 145
    sub-float/2addr v5, v7

    .line 146
    aget v7, v2, v1

    .line 147
    .line 148
    mul-float v5, v5, v7

    .line 149
    .line 150
    aput v5, v3, v1

    .line 151
    .line 152
    aput v5, v4, v1

    .line 153
    .line 154
    :goto_2
    if-ltz v0, :cond_2

    .line 155
    .line 156
    aget v5, v3, v0

    .line 157
    .line 158
    aget v7, v2, v0

    .line 159
    .line 160
    add-int/lit8 v8, v0, 0x1

    .line 161
    .line 162
    aget v8, v4, v8

    .line 163
    .line 164
    mul-float v7, v7, v8

    .line 165
    .line 166
    sub-float/2addr v5, v7

    .line 167
    aput v5, v4, v0

    .line 168
    .line 169
    add-int/lit8 v0, v0, -0x1

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_2
    new-instance v0, Ljava/util/LinkedList;

    .line 173
    .line 174
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 175
    .line 176
    .line 177
    :goto_3
    if-ge v6, v1, :cond_3

    .line 178
    .line 179
    new-instance v2, LH4/g;

    .line 180
    .line 181
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    check-cast v3, Ljava/lang/Integer;

    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    int-to-float v3, v3

    .line 192
    aget v5, v4, v6

    .line 193
    .line 194
    add-int/lit8 v7, v6, 0x1

    .line 195
    .line 196
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    check-cast v8, Ljava/lang/Integer;

    .line 201
    .line 202
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v10

    .line 210
    check-cast v10, Ljava/lang/Integer;

    .line 211
    .line 212
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    sub-int/2addr v8, v10

    .line 217
    mul-int/lit8 v8, v8, 0x3

    .line 218
    .line 219
    int-to-float v8, v8

    .line 220
    aget v10, v4, v6

    .line 221
    .line 222
    mul-float v10, v10, v9

    .line 223
    .line 224
    sub-float/2addr v8, v10

    .line 225
    aget v10, v4, v7

    .line 226
    .line 227
    sub-float/2addr v8, v10

    .line 228
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    check-cast v10, Ljava/lang/Integer;

    .line 233
    .line 234
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v11

    .line 242
    check-cast v11, Ljava/lang/Integer;

    .line 243
    .line 244
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 245
    .line 246
    .line 247
    move-result v11

    .line 248
    sub-int/2addr v10, v11

    .line 249
    mul-int/lit8 v10, v10, 0x2

    .line 250
    .line 251
    int-to-float v10, v10

    .line 252
    aget v6, v4, v6

    .line 253
    .line 254
    add-float/2addr v10, v6

    .line 255
    aget v6, v4, v7

    .line 256
    .line 257
    add-float/2addr v10, v6

    .line 258
    invoke-direct {v2, v3, v5, v8, v10}, LH4/g;-><init>(FFFF)V

    .line 259
    .line 260
    .line 261
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move v6, v7

    .line 265
    goto :goto_3

    .line 266
    :cond_3
    return-object v0
.end method

.method public final c(F)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x1

    .line 10
    if-ge v1, v2, :cond_4

    .line 11
    .line 12
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, [F

    .line 19
    .line 20
    aget v2, v2, v0

    .line 21
    .line 22
    sub-float/2addr v2, p1

    .line 23
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/high16 v4, 0x41f00000    # 30.0f

    .line 28
    .line 29
    cmpg-float v2, v2, v4

    .line 30
    .line 31
    if-gtz v2, :cond_0

    .line 32
    .line 33
    iput v1, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 34
    .line 35
    return v0

    .line 36
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, [F

    .line 43
    .line 44
    aget v2, v2, v0

    .line 45
    .line 46
    sub-float/2addr v2, p1

    .line 47
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    iget v4, p0, Lcom/auraudio/music/ui/view/LineView;->e:I

    .line 52
    .line 53
    int-to-float v4, v4

    .line 54
    cmpg-float v2, v2, v4

    .line 55
    .line 56
    if-gez v2, :cond_1

    .line 57
    .line 58
    return v0

    .line 59
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, [F

    .line 66
    .line 67
    aget v2, v2, v3

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    cmpg-float v2, v2, v4

    .line 71
    .line 72
    if-lez v2, :cond_3

    .line 73
    .line 74
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, [F

    .line 81
    .line 82
    aget v2, v2, v3

    .line 83
    .line 84
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->b:I

    .line 85
    .line 86
    int-to-float v3, v3

    .line 87
    cmpl-float v2, v2, v3

    .line 88
    .line 89
    if-ltz v2, :cond_2

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    :goto_1
    return v0

    .line 96
    :cond_4
    return v3
.end method

.method public final d(Landroid/graphics/Canvas;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 8
    .line 9
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 15
    .line 16
    const/high16 v2, 0x40400000    # 3.0f

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->o:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->p:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x1

    .line 40
    if-ge v2, v3, :cond_0

    .line 41
    .line 42
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->o:Ljava/util/List;

    .line 43
    .line 44
    iget-object v5, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    check-cast v5, [F

    .line 51
    .line 52
    aget v5, v5, v0

    .line 53
    .line 54
    float-to-int v5, v5

    .line 55
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->p:Ljava/util/List;

    .line 63
    .line 64
    iget-object v5, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, [F

    .line 71
    .line 72
    aget v5, v5, v4

    .line 73
    .line 74
    float-to-int v5, v5

    .line 75
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, [F

    .line 89
    .line 90
    aget v3, v3, v4

    .line 91
    .line 92
    iput v3, p0, Lcom/auraudio/music/ui/view/LineView;->v:F

    .line 93
    .line 94
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->o:Ljava/util/List;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/view/LineView;->b(Ljava/util/List;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->p:Ljava/util/List;

    .line 104
    .line 105
    invoke-virtual {p0, v3}, Lcom/auraudio/music/ui/view/LineView;->b(Ljava/util/List;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    iget-object v5, p0, Lcom/auraudio/music/ui/view/LineView;->n:Landroid/graphics/Path;

    .line 110
    .line 111
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    check-cast v6, LH4/g;

    .line 116
    .line 117
    const/4 v7, 0x0

    .line 118
    invoke-virtual {v6, v7}, LH4/g;->a(F)F

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    check-cast v8, LH4/g;

    .line 127
    .line 128
    invoke-virtual {v8, v7}, LH4/g;->a(F)F

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 133
    .line 134
    .line 135
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-ge v0, v5, :cond_2

    .line 140
    .line 141
    const/4 v5, 0x1

    .line 142
    :goto_2
    sget v6, Lcom/auraudio/music/ui/view/LineView;->H:I

    .line 143
    .line 144
    if-gt v5, v6, :cond_1

    .line 145
    .line 146
    int-to-float v7, v5

    .line 147
    int-to-float v6, v6

    .line 148
    div-float/2addr v7, v6

    .line 149
    iget-object v6, p0, Lcom/auraudio/music/ui/view/LineView;->n:Landroid/graphics/Path;

    .line 150
    .line 151
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    check-cast v8, LH4/g;

    .line 156
    .line 157
    invoke-virtual {v8, v7}, LH4/g;->a(F)F

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    check-cast v9, LH4/g;

    .line 166
    .line 167
    invoke-virtual {v9, v7}, LH4/g;->a(F)F

    .line 168
    .line 169
    .line 170
    move-result v7

    .line 171
    invoke-virtual {v6, v8, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 172
    .line 173
    .line 174
    add-int/lit8 v5, v5, 0x1

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 183
    .line 184
    .line 185
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->n:Landroid/graphics/Path;

    .line 186
    .line 187
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 188
    .line 189
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public final e(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 10
    .line 11
    const/high16 v1, 0x41e00000    # 28.0f

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/4 v1, -0x1

    .line 19
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 23
    .line 24
    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-ge v2, v3, :cond_1

    .line 38
    .line 39
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, [F

    .line 51
    .line 52
    aget v3, v3, v0

    .line 53
    .line 54
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, [F

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    aget v4, v4, v5

    .line 64
    .line 65
    iget-object v6, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 66
    .line 67
    invoke-virtual {p1, v3, v4, v6}, Landroid/graphics/Canvas;->drawPoint(FFLandroid/graphics/Paint;)V

    .line 68
    .line 69
    .line 70
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 71
    .line 72
    if-ne v3, v1, :cond_0

    .line 73
    .line 74
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 75
    .line 76
    if-eq v3, v1, :cond_0

    .line 77
    .line 78
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 79
    .line 80
    const/16 v4, -0x100

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 83
    .line 84
    .line 85
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 86
    .line 87
    iget v4, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 88
    .line 89
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, [F

    .line 94
    .line 95
    aget v3, v3, v0

    .line 96
    .line 97
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 98
    .line 99
    iget v6, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 100
    .line 101
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    check-cast v4, [F

    .line 106
    .line 107
    aget v4, v4, v5

    .line 108
    .line 109
    iget-object v5, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 110
    .line 111
    invoke-virtual {p1, v3, v4, v5}, Landroid/graphics/Canvas;->drawPoint(FFLandroid/graphics/Paint;)V

    .line 112
    .line 113
    .line 114
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    return-void
.end method

.method public final f(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 11
    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 17
    .line 18
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 24
    .line 25
    const/high16 v1, 0x40400000    # 3.0f

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->m:Landroid/graphics/Path;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, [F

    .line 40
    .line 41
    aget v1, v1, v2

    .line 42
    .line 43
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, [F

    .line 50
    .line 51
    const/4 v4, 0x1

    .line 52
    aget v3, v3, v4

    .line 53
    .line 54
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-ge v0, v1, :cond_0

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->m:Landroid/graphics/Path;

    .line 67
    .line 68
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, [F

    .line 75
    .line 76
    aget v3, v3, v2

    .line 77
    .line 78
    iget-object v5, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, [F

    .line 85
    .line 86
    aget v5, v5, v4

    .line 87
    .line 88
    invoke-virtual {v1, v3, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 89
    .line 90
    .line 91
    add-int/lit8 v0, v0, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->m:Landroid/graphics/Path;

    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 97
    .line 98
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 99
    .line 100
    .line 101
    :cond_1
    return-void
.end method

.method public final g(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 2
    .line 3
    const/high16 v1, 0x41e00000    # 28.0f

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 15
    .line 16
    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    const/4 v2, 0x1

    .line 23
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    sub-int/2addr v3, v0

    .line 30
    if-ge v2, v3, :cond_1

    .line 31
    .line 32
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 33
    .line 34
    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 35
    .line 36
    .line 37
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, [F

    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    aget v3, v3, v4

    .line 47
    .line 48
    iget-object v5, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, [F

    .line 55
    .line 56
    aget v5, v5, v0

    .line 57
    .line 58
    iget-object v6, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 59
    .line 60
    invoke-virtual {p1, v3, v5, v6}, Landroid/graphics/Canvas;->drawPoint(FFLandroid/graphics/Paint;)V

    .line 61
    .line 62
    .line 63
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 64
    .line 65
    if-ne v3, v0, :cond_0

    .line 66
    .line 67
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 68
    .line 69
    if-eq v3, v1, :cond_0

    .line 70
    .line 71
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 72
    .line 73
    const/16 v5, -0x100

    .line 74
    .line 75
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 76
    .line 77
    .line 78
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 79
    .line 80
    iget v5, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 81
    .line 82
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, [F

    .line 87
    .line 88
    aget v3, v3, v4

    .line 89
    .line 90
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 91
    .line 92
    iget v5, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 93
    .line 94
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    check-cast v4, [F

    .line 99
    .line 100
    aget v4, v4, v0

    .line 101
    .line 102
    iget-object v5, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 103
    .line 104
    invoke-virtual {p1, v3, v4, v5}, Landroid/graphics/Canvas;->drawPoint(FFLandroid/graphics/Paint;)V

    .line 105
    .line 106
    .line 107
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_1
    return-void
.end method

.method public getLineIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public getPointList()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "[F>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSingerIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public h(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "LH4/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, LH4/e;

    .line 12
    .line 13
    invoke-virtual {p1}, LH4/e;->b()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final i()V
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Path;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->m:Landroid/graphics/Path;

    .line 14
    .line 15
    new-instance v0, Landroid/graphics/Path;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->n:Landroid/graphics/Path;

    .line 21
    .line 22
    new-instance v0, Ljava/util/LinkedList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->o:Ljava/util/List;

    .line 28
    .line 29
    new-instance v0, Ljava/util/LinkedList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->p:Ljava/util/List;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/LineView;->q:Z

    .line 38
    .line 39
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/LineView;->r:Z

    .line 40
    .line 41
    return-void
.end method

.method public final j(II)Z
    .locals 7

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->n:Landroid/graphics/Path;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v1, v0, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Landroid/graphics/Region;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->n:Landroid/graphics/Path;

    .line 18
    .line 19
    new-instance v3, Landroid/graphics/Region;

    .line 20
    .line 21
    iget v4, v0, Landroid/graphics/RectF;->left:F

    .line 22
    .line 23
    float-to-int v4, v4

    .line 24
    iget v5, v0, Landroid/graphics/RectF;->top:F

    .line 25
    .line 26
    float-to-int v5, v5

    .line 27
    iget v6, v0, Landroid/graphics/RectF;->right:F

    .line 28
    .line 29
    float-to-int v6, v6

    .line 30
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 31
    .line 32
    float-to-int v0, v0

    .line 33
    invoke-direct {v3, v4, v5, v6, v0}, Landroid/graphics/Region;-><init>(IIII)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1, p2}, Landroid/graphics/Region;->contains(II)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1
.end method

.method public k(I)V
    .locals 1

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, -0x1

    .line 9
    iput p1, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x2

    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/lit8 v1, v1, -0x1

    .line 21
    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 25
    .line 26
    if-lez v0, :cond_0

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    const/4 v0, -0x1

    .line 34
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public m()V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "mEdleList.size=="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "currentSignlePtIndex=="

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-lez v0, :cond_0

    .line 58
    .line 59
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 60
    .line 61
    if-lez v0, :cond_0

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    const/4 v0, -0x1

    .line 69
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 72
    .line 73
    .line 74
    :cond_0
    return-void
.end method

.method public n(I)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "index===="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    if-le p1, v0, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 27
    .line 28
    iget v1, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public o()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x2

    .line 18
    div-int/2addr v1, v2

    .line 19
    int-to-float v1, v1

    .line 20
    new-array v3, v2, [F

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    aput v4, v3, v5

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    aput v1, v3, v4

    .line 28
    .line 29
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 33
    .line 34
    iget v1, p0, Lcom/auraudio/music/ui/view/LineView;->a:I

    .line 35
    .line 36
    int-to-float v1, v1

    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    div-int/2addr v3, v2

    .line 42
    int-to-float v3, v3

    .line 43
    new-array v2, v2, [F

    .line 44
    .line 45
    aput v1, v2, v5

    .line 46
    .line 47
    aput v3, v2, v4

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    const/4 v0, -0x1

    .line 53
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v2, p0, Lcom/auraudio/music/ui/view/LineView;->j:Z

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    div-int/2addr v4, v1

    .line 18
    int-to-float v4, v4

    .line 19
    new-array v5, v1, [F

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    aput v6, v5, v0

    .line 23
    .line 24
    aput v4, v5, v3

    .line 25
    .line 26
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 30
    .line 31
    iget v4, p0, Lcom/auraudio/music/ui/view/LineView;->a:I

    .line 32
    .line 33
    int-to-float v4, v4

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    div-int/2addr v5, v1

    .line 39
    int-to-float v5, v5

    .line 40
    new-array v1, v1, [F

    .line 41
    .line 42
    aput v4, v1, v0

    .line 43
    .line 44
    aput v5, v1, v3

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    iput-boolean v3, p0, Lcom/auraudio/music/ui/view/LineView;->j:Z

    .line 50
    .line 51
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/LineView;->g(Landroid/graphics/Canvas;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/LineView;->e(Landroid/graphics/Canvas;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->m:Landroid/graphics/Path;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->n:Landroid/graphics/Path;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-le v0, v3, :cond_1

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/LineView;->d(Landroid/graphics/Canvas;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lcom/auraudio/music/ui/view/LineView;->b:I

    .line 9
    .line 10
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    float-to-int v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    float-to-int v1, v1

    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x1

    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v2, :cond_13

    .line 19
    .line 20
    if-eq v2, v4, :cond_12

    .line 21
    .line 22
    const/4 v6, 0x2

    .line 23
    if-eq v2, v6, :cond_0

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_0
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->x:I

    .line 28
    .line 29
    sub-int v2, v0, v2

    .line 30
    .line 31
    iget v7, p0, Lcom/auraudio/music/ui/view/LineView;->w:I

    .line 32
    .line 33
    sub-int v7, v1, v7

    .line 34
    .line 35
    const/4 v8, -0x1

    .line 36
    if-lez v7, :cond_1

    .line 37
    .line 38
    iput v4, p0, Lcom/auraudio/music/ui/view/LineView;->u:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    if-gez v7, :cond_2

    .line 42
    .line 43
    iput v8, p0, Lcom/auraudio/music/ui/view/LineView;->u:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iput v5, p0, Lcom/auraudio/music/ui/view/LineView;->u:I

    .line 47
    .line 48
    :goto_0
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    const/4 v9, 0x5

    .line 53
    if-le v7, v9, :cond_3

    .line 54
    .line 55
    iput-boolean v5, p0, Lcom/auraudio/music/ui/view/LineView;->i:Z

    .line 56
    .line 57
    :cond_3
    iget v7, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 58
    .line 59
    const/4 v9, 0x3

    .line 60
    if-eq v7, v8, :cond_e

    .line 61
    .line 62
    if-eq v7, v4, :cond_6

    .line 63
    .line 64
    if-eq v7, v6, :cond_4

    .line 65
    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_4
    int-to-float p1, v2

    .line 69
    invoke-virtual {p0, v3, p1}, Lcom/auraudio/music/ui/view/LineView;->r(FF)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 73
    .line 74
    if-eqz p1, :cond_16

    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-le p1, v6, :cond_16

    .line 83
    .line 84
    iget p1, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 85
    .line 86
    if-lez p1, :cond_5

    .line 87
    .line 88
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    sub-int/2addr v2, v4

    .line 95
    if-eq p1, v2, :cond_5

    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 98
    .line 99
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 100
    .line 101
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 102
    .line 103
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, [F

    .line 108
    .line 109
    aget v2, v2, v5

    .line 110
    .line 111
    float-to-int v2, v2

    .line 112
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 113
    .line 114
    iget v5, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 115
    .line 116
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    check-cast v3, [F

    .line 121
    .line 122
    aget v3, v3, v4

    .line 123
    .line 124
    float-to-int v3, v3

    .line 125
    invoke-interface {p1, v2, v3}, Lcom/auraudio/music/ui/view/LineView$a;->a(II)V

    .line 126
    .line 127
    .line 128
    goto/16 :goto_4

    .line 129
    .line 130
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 131
    .line 132
    invoke-interface {p1, v5, v5}, Lcom/auraudio/music/ui/view/LineView$a;->a(II)V

    .line 133
    .line 134
    .line 135
    goto/16 :goto_4

    .line 136
    .line 137
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    add-float/2addr v2, v3

    .line 146
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->t:I

    .line 147
    .line 148
    int-to-float v3, v3

    .line 149
    cmpg-float v2, v2, v3

    .line 150
    .line 151
    if-lez v2, :cond_c

    .line 152
    .line 153
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    add-float/2addr v2, v3

    .line 162
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->b:I

    .line 163
    .line 164
    iget v6, p0, Lcom/auraudio/music/ui/view/LineView;->t:I

    .line 165
    .line 166
    sub-int/2addr v3, v6

    .line 167
    int-to-float v3, v3

    .line 168
    cmpl-float v2, v2, v3

    .line 169
    .line 170
    if-ltz v2, :cond_7

    .line 171
    .line 172
    goto/16 :goto_2

    .line 173
    .line 174
    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->a:I

    .line 179
    .line 180
    iget v6, p0, Lcom/auraudio/music/ui/view/LineView;->t:I

    .line 181
    .line 182
    sub-int/2addr v3, v6

    .line 183
    int-to-float v3, v3

    .line 184
    cmpl-float v2, v2, v3

    .line 185
    .line 186
    if-gtz v2, :cond_b

    .line 187
    .line 188
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->t:I

    .line 193
    .line 194
    int-to-float v3, v3

    .line 195
    cmpg-float v2, v2, v3

    .line 196
    .line 197
    if-gez v2, :cond_8

    .line 198
    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :cond_8
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 202
    .line 203
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 204
    .line 205
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    check-cast v2, [F

    .line 210
    .line 211
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    aput v3, v2, v5

    .line 216
    .line 217
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 218
    .line 219
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 220
    .line 221
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    check-cast v2, [F

    .line 226
    .line 227
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    aput v3, v2, v4

    .line 232
    .line 233
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 234
    .line 235
    if-eqz v2, :cond_9

    .line 236
    .line 237
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    float-to-int v3, v3

    .line 242
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    float-to-int p1, p1

    .line 247
    invoke-interface {v2, v3, p1}, Lcom/auraudio/music/ui/view/LineView$a;->a(II)V

    .line 248
    .line 249
    .line 250
    :cond_9
    iget p1, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 251
    .line 252
    if-lez p1, :cond_d

    .line 253
    .line 254
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 255
    .line 256
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    sub-int/2addr v2, v4

    .line 261
    if-ge p1, v2, :cond_d

    .line 262
    .line 263
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 264
    .line 265
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 266
    .line 267
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    check-cast p1, [F

    .line 272
    .line 273
    aget p1, p1, v5

    .line 274
    .line 275
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 276
    .line 277
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 278
    .line 279
    sub-int/2addr v3, v4

    .line 280
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    check-cast v2, [F

    .line 285
    .line 286
    aget v2, v2, v5

    .line 287
    .line 288
    cmpg-float p1, p1, v2

    .line 289
    .line 290
    if-lez p1, :cond_a

    .line 291
    .line 292
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 293
    .line 294
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 295
    .line 296
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    check-cast p1, [F

    .line 301
    .line 302
    aget p1, p1, v5

    .line 303
    .line 304
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 305
    .line 306
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 307
    .line 308
    add-int/2addr v3, v4

    .line 309
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    check-cast v2, [F

    .line 314
    .line 315
    aget v2, v2, v5

    .line 316
    .line 317
    cmpl-float p1, p1, v2

    .line 318
    .line 319
    if-ltz p1, :cond_d

    .line 320
    .line 321
    :cond_a
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/LineView;->q()V

    .line 322
    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_b
    :goto_1
    iput v9, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 326
    .line 327
    goto :goto_3

    .line 328
    :cond_c
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 329
    .line 330
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 331
    .line 332
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    iput v8, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 336
    .line 337
    iput v9, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 338
    .line 339
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 340
    .line 341
    const-string v2, "\u5f53\u524d\u7684\u70b9======="

    .line 342
    .line 343
    invoke-virtual {p1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 347
    .line 348
    if-eqz p1, :cond_d

    .line 349
    .line 350
    invoke-interface {p1, v5, v5}, Lcom/auraudio/music/ui/view/LineView$a;->a(II)V

    .line 351
    .line 352
    .line 353
    :cond_d
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_4

    .line 357
    .line 358
    :cond_e
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 359
    .line 360
    if-ltz v2, :cond_16

    .line 361
    .line 362
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 363
    .line 364
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    check-cast v2, [F

    .line 369
    .line 370
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    aput v3, v2, v5

    .line 375
    .line 376
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 377
    .line 378
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 379
    .line 380
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    check-cast v2, [F

    .line 385
    .line 386
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 387
    .line 388
    .line 389
    move-result v3

    .line 390
    aput v3, v2, v4

    .line 391
    .line 392
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->c:Landroid/graphics/Paint;

    .line 393
    .line 394
    const/high16 v3, -0x10000

    .line 395
    .line 396
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 397
    .line 398
    .line 399
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 400
    .line 401
    if-ltz v2, :cond_11

    .line 402
    .line 403
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 404
    .line 405
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    check-cast v2, [F

    .line 410
    .line 411
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 412
    .line 413
    .line 414
    move-result v3

    .line 415
    aput v3, v2, v5

    .line 416
    .line 417
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 418
    .line 419
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 420
    .line 421
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v2

    .line 425
    check-cast v2, [F

    .line 426
    .line 427
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 428
    .line 429
    .line 430
    move-result v3

    .line 431
    aput v3, v2, v4

    .line 432
    .line 433
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 438
    .line 439
    .line 440
    move-result v3

    .line 441
    add-float/2addr v2, v3

    .line 442
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->t:I

    .line 443
    .line 444
    int-to-float v3, v3

    .line 445
    cmpg-float v2, v2, v3

    .line 446
    .line 447
    if-lez v2, :cond_f

    .line 448
    .line 449
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 450
    .line 451
    .line 452
    move-result p1

    .line 453
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    add-float/2addr p1, v2

    .line 458
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->b:I

    .line 459
    .line 460
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->t:I

    .line 461
    .line 462
    sub-int/2addr v2, v3

    .line 463
    int-to-float v2, v2

    .line 464
    cmpl-float p1, p1, v2

    .line 465
    .line 466
    if-ltz p1, :cond_10

    .line 467
    .line 468
    :cond_f
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 469
    .line 470
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 471
    .line 472
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    iput v8, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 476
    .line 477
    iput v8, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 478
    .line 479
    iput v9, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 480
    .line 481
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 482
    .line 483
    if-eqz p1, :cond_10

    .line 484
    .line 485
    invoke-interface {p1, v5, v5}, Lcom/auraudio/music/ui/view/LineView$a;->a(II)V

    .line 486
    .line 487
    .line 488
    :cond_10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 489
    .line 490
    .line 491
    :cond_11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 492
    .line 493
    .line 494
    goto/16 :goto_4

    .line 495
    .line 496
    :cond_12
    iget-boolean v2, p0, Lcom/auraudio/music/ui/view/LineView;->i:Z

    .line 497
    .line 498
    if-eqz v2, :cond_16

    .line 499
    .line 500
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 501
    .line 502
    new-instance v3, Ljava/lang/StringBuilder;

    .line 503
    .line 504
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 505
    .line 506
    .line 507
    const-string v6, "\u70b9\u51fb\u539f\u59cb\u4f4d\u7f6egetRawY()="

    .line 508
    .line 509
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 513
    .line 514
    .line 515
    move-result v6

    .line 516
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    .line 519
    const-string v6, "      \u76f8\u5bf9\u4f4d\u7f6egetY()="

    .line 520
    .line 521
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 522
    .line 523
    .line 524
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 525
    .line 526
    .line 527
    move-result v6

    .line 528
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 539
    .line 540
    .line 541
    move-result v2

    .line 542
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 543
    .line 544
    .line 545
    move-result p1

    .line 546
    invoke-virtual {p0, v2, p1}, Lcom/auraudio/music/ui/view/LineView;->a(FF)V

    .line 547
    .line 548
    .line 549
    iget-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 550
    .line 551
    if-eqz p1, :cond_16

    .line 552
    .line 553
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 554
    .line 555
    if-lez v2, :cond_16

    .line 556
    .line 557
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 558
    .line 559
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v2

    .line 563
    check-cast v2, [F

    .line 564
    .line 565
    aget v2, v2, v5

    .line 566
    .line 567
    float-to-int v2, v2

    .line 568
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 569
    .line 570
    iget v5, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 571
    .line 572
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v3

    .line 576
    check-cast v3, [F

    .line 577
    .line 578
    aget v3, v3, v4

    .line 579
    .line 580
    float-to-int v3, v3

    .line 581
    invoke-interface {p1, v2, v3}, Lcom/auraudio/music/ui/view/LineView$a;->a(II)V

    .line 582
    .line 583
    .line 584
    goto :goto_4

    .line 585
    :cond_13
    iput-boolean v5, p0, Lcom/auraudio/music/ui/view/LineView;->i:Z

    .line 586
    .line 587
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 588
    .line 589
    .line 590
    move-result v2

    .line 591
    iget v5, p0, Lcom/auraudio/music/ui/view/LineView;->v:F

    .line 592
    .line 593
    cmpl-float v2, v2, v5

    .line 594
    .line 595
    if-eqz v2, :cond_14

    .line 596
    .line 597
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 598
    .line 599
    .line 600
    move-result v2

    .line 601
    sub-float/2addr v5, v2

    .line 602
    cmpl-float v2, v5, v3

    .line 603
    .line 604
    if-lez v2, :cond_15

    .line 605
    .line 606
    iget v2, p0, Lcom/auraudio/music/ui/view/LineView;->v:F

    .line 607
    .line 608
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 609
    .line 610
    .line 611
    move-result v3

    .line 612
    sub-float/2addr v2, v3

    .line 613
    const/high16 v3, 0x41700000    # 15.0f

    .line 614
    .line 615
    cmpg-float v2, v2, v3

    .line 616
    .line 617
    if-gez v2, :cond_15

    .line 618
    .line 619
    :cond_14
    iput-boolean v4, p0, Lcom/auraudio/music/ui/view/LineView;->i:Z

    .line 620
    .line 621
    :cond_15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 622
    .line 623
    .line 624
    move-result v2

    .line 625
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 626
    .line 627
    .line 628
    move-result v3

    .line 629
    invoke-virtual {p0, v2, v3}, Lcom/auraudio/music/ui/view/LineView;->p(FF)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 633
    .line 634
    .line 635
    move-result v2

    .line 636
    float-to-int v2, v2

    .line 637
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 638
    .line 639
    .line 640
    move-result p1

    .line 641
    float-to-int p1, p1

    .line 642
    invoke-virtual {p0, v2, p1}, Lcom/auraudio/music/ui/view/LineView;->j(II)Z

    .line 643
    .line 644
    .line 645
    move-result p1

    .line 646
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 647
    .line 648
    new-instance v3, Ljava/lang/StringBuilder;

    .line 649
    .line 650
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 651
    .line 652
    .line 653
    const-string v5, "\u5728\u66f2\u7ebf\u4e0a\uff1a"

    .line 654
    .line 655
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 656
    .line 657
    .line 658
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 659
    .line 660
    .line 661
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 662
    .line 663
    .line 664
    move-result-object p1

    .line 665
    invoke-virtual {v2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 666
    .line 667
    .line 668
    :cond_16
    :goto_4
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->x:I

    .line 669
    .line 670
    iput v1, p0, Lcom/auraudio/music/ui/view/LineView;->w:I

    .line 671
    .line 672
    return v4
.end method

.method public final p(FF)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/high16 v1, 0x41f00000    # 30.0f

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-lez v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-ge v0, v4, :cond_1

    .line 21
    .line 22
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, [F

    .line 29
    .line 30
    aget v4, v4, v2

    .line 31
    .line 32
    sub-float/2addr v4, p1

    .line 33
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    cmpg-float v4, v4, v1

    .line 38
    .line 39
    if-gtz v4, :cond_0

    .line 40
    .line 41
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, [F

    .line 48
    .line 49
    aget v4, v4, v3

    .line 50
    .line 51
    sub-float/2addr v4, p2

    .line 52
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    cmpg-float v4, v4, v1

    .line 57
    .line 58
    if-gtz v4, :cond_0

    .line 59
    .line 60
    const/4 p1, -0x1

    .line 61
    iput p1, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 62
    .line 63
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->l:I

    .line 64
    .line 65
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 66
    .line 67
    const-string p2, "Type=\u5b64\u7acb\u70b9"

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/4 v0, 0x0

    .line 77
    :goto_1
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-ge v0, v4, :cond_3

    .line 84
    .line 85
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, [F

    .line 92
    .line 93
    aget v4, v4, v2

    .line 94
    .line 95
    sub-float/2addr v4, p1

    .line 96
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    cmpg-float v4, v4, v1

    .line 101
    .line 102
    if-gtz v4, :cond_2

    .line 103
    .line 104
    iget-object v4, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    check-cast v4, [F

    .line 111
    .line 112
    aget v4, v4, v3

    .line 113
    .line 114
    sub-float/2addr v4, p2

    .line 115
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    cmpg-float v4, v4, v1

    .line 120
    .line 121
    if-gtz v4, :cond_2

    .line 122
    .line 123
    iput v3, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 124
    .line 125
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 126
    .line 127
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 128
    .line 129
    const-string p2, "Type=\u70b9"

    .line 130
    .line 131
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_2
    const/4 v4, 0x2

    .line 136
    iput v4, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 137
    .line 138
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 139
    .line 140
    const-string v5, "Type=\u7ebf"

    .line 141
    .line 142
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    add-int/lit8 v0, v0, 0x1

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    :goto_2
    return-void
.end method

.method public final q()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->u:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 9
    .line 10
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 11
    .line 12
    add-int/2addr v3, v1

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, [F

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 23
    .line 24
    add-int/2addr v0, v1

    .line 25
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/LineView;->k(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, -0x1

    .line 30
    if-ne v0, v2, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->h:Ljava/util/ArrayList;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 35
    .line 36
    iget v3, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 37
    .line 38
    sub-int/2addr v3, v1

    .line 39
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, [F

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget v0, p0, Lcom/auraudio/music/ui/view/LineView;->k:I

    .line 49
    .line 50
    sub-int/2addr v0, v1

    .line 51
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/LineView;->k(I)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    const/4 v0, 0x3

    .line 55
    iput v0, p0, Lcom/auraudio/music/ui/view/LineView;->E:I

    .line 56
    .line 57
    return-void
.end method

.method public final r(FF)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ge v2, v3, :cond_0

    .line 21
    .line 22
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, [F

    .line 29
    .line 30
    aget v4, v3, v0

    .line 31
    .line 32
    add-float/2addr v4, p1

    .line 33
    aput v4, v3, v0

    .line 34
    .line 35
    iget-object v3, p0, Lcom/auraudio/music/ui/view/LineView;->g:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, [F

    .line 42
    .line 43
    aget v4, v3, v1

    .line 44
    .line 45
    add-float/2addr v4, p2

    .line 46
    aput v4, v3, v1

    .line 47
    .line 48
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public setOnPointMoveListener(Lcom/auraudio/music/ui/view/LineView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/LineView;->s:Lcom/auraudio/music/ui/view/LineView$a;

    .line 2
    .line 3
    return-void
.end method
