.class public final Leb/a;
.super Lcom/apple/android/music/common/views/H;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Leb/a$a;
    }
.end annotation


# static fields
.field public static final n:Lad/h;


# instance fields
.field public b:Landroid/graphics/Paint;

.field public c:Landroid/graphics/Paint;

.field public d:I

.field public e:I

.field public f:I

.field public g:Ljava/util/ArrayList;

.field public h:Landroid/content/Context;

.field public i:Lcom/apple/android/music/model/CollectionItemView;

.field public j:Landroid/view/View;

.field public k:Landroid/widget/TextView;

.field public l:I

.field public m:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lad/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lad/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LRc/m;->b:LRc/m$c;

    .line 7
    .line 8
    new-instance v2, LRc/k;

    .line 9
    .line 10
    invoke-direct {v2}, LRc/f;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lad/a;->F(LRc/m;LRc/f;)Lad/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lad/h;

    .line 18
    .line 19
    sput-object v0, Leb/a;->n:Lad/h;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Leb/a;->l:I

    .line 3
    .line 4
    if-eqz v1, :cond_4

    .line 5
    .line 6
    iget v1, p0, Leb/a;->m:I

    .line 7
    .line 8
    if-eqz v1, :cond_4

    .line 9
    .line 10
    iget-object v1, p0, Leb/a;->g:Ljava/util/ArrayList;

    .line 11
    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_4

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    move v2, v1

    .line 22
    :goto_0
    iget-object v3, p0, Leb/a;->g:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-ge v2, v3, :cond_4

    .line 29
    .line 30
    iget-object v3, p0, Leb/a;->g:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Leb/a$a;

    .line 37
    .line 38
    iget v4, p0, Leb/a;->f:I

    .line 39
    .line 40
    mul-int/2addr v4, v2

    .line 41
    iget v5, p0, Leb/a;->l:I

    .line 42
    .line 43
    iget v6, p0, Leb/a;->e:I

    .line 44
    .line 45
    sub-int/2addr v5, v6

    .line 46
    iget v7, p0, Leb/a;->d:I

    .line 47
    .line 48
    sub-int/2addr v5, v7

    .line 49
    sub-int/2addr v5, v4

    .line 50
    iget v8, p0, Leb/a;->m:I

    .line 51
    .line 52
    sub-int/2addr v8, v6

    .line 53
    sub-int/2addr v8, v7

    .line 54
    iget-object v6, v3, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    if-nez v6, :cond_2

    .line 57
    .line 58
    iget-object v6, v3, Leb/a$a;->c:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v6, :cond_2

    .line 61
    .line 62
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-nez v6, :cond_2

    .line 67
    .line 68
    iget v6, p0, Leb/a;->d:I

    .line 69
    .line 70
    const/4 v7, 0x2

    .line 71
    mul-int/2addr v6, v7

    .line 72
    iget-object v9, p0, Leb/a;->j:Landroid/view/View;

    .line 73
    .line 74
    if-nez v9, :cond_0

    .line 75
    .line 76
    new-instance v9, Landroid/widget/FrameLayout;

    .line 77
    .line 78
    iget-object v10, p0, Leb/a;->h:Landroid/content/Context;

    .line 79
    .line 80
    invoke-direct {v9, v10}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    new-instance v10, Landroid/view/ViewGroup$LayoutParams;

    .line 84
    .line 85
    iget v11, p0, Leb/a;->d:I

    .line 86
    .line 87
    mul-int/2addr v11, v7

    .line 88
    invoke-direct {v10, v11, v11}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v9, v10}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 92
    .line 93
    .line 94
    iget-object v10, p0, Leb/a;->h:Landroid/content/Context;

    .line 95
    .line 96
    invoke-static {v10}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    const v11, 0x7f0d0796

    .line 101
    .line 102
    .line 103
    invoke-virtual {v10, v11, v9, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    iput-object v9, p0, Leb/a;->j:Landroid/view/View;

    .line 108
    .line 109
    const v10, 0x7f0a07a6

    .line 110
    .line 111
    .line 112
    invoke-virtual {v9, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    check-cast v9, Landroid/widget/TextView;

    .line 117
    .line 118
    iput-object v9, p0, Leb/a;->k:Landroid/widget/TextView;

    .line 119
    .line 120
    :cond_0
    iget-object v9, v3, Leb/a$a;->c:Ljava/lang/String;

    .line 121
    .line 122
    sget v10, Lcom/apple/android/music/common/views/Monogram;->f:I

    .line 123
    .line 124
    invoke-static {v9}, Lcom/apple/android/music/utils/i;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 129
    .line 130
    .line 131
    move-result v10

    .line 132
    invoke-static {v10, v7}, Ljava/lang/Math;->min(II)I

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    iget-object v10, p0, Leb/a;->k:Landroid/widget/TextView;

    .line 137
    .line 138
    invoke-virtual {v9, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    invoke-virtual {v10, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    iget-object v7, p0, Leb/a;->j:Landroid/view/View;

    .line 146
    .line 147
    invoke-static {v6, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    invoke-static {v6, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 152
    .line 153
    .line 154
    move-result v10

    .line 155
    invoke-virtual {v7, v9, v10}, Landroid/view/View;->measure(II)V

    .line 156
    .line 157
    .line 158
    iget-object v7, p0, Leb/a;->j:Landroid/view/View;

    .line 159
    .line 160
    invoke-virtual {v7, v1, v1, v6, v6}, Landroid/view/View;->layout(IIII)V

    .line 161
    .line 162
    .line 163
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 164
    .line 165
    invoke-static {v6, v6, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    new-instance v7, Landroid/graphics/Canvas;

    .line 170
    .line 171
    invoke-direct {v7, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 172
    .line 173
    .line 174
    iget-object v9, p0, Leb/a;->j:Landroid/view/View;

    .line 175
    .line 176
    invoke-virtual {v9, v7}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 177
    .line 178
    .line 179
    iget-object v7, v3, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 180
    .line 181
    if-eqz v7, :cond_1

    .line 182
    .line 183
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 184
    .line 185
    .line 186
    move-result v7

    .line 187
    if-nez v7, :cond_1

    .line 188
    .line 189
    iget-object v7, v3, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 190
    .line 191
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->recycle()V

    .line 192
    .line 193
    .line 194
    :cond_1
    iput-object v6, v3, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 195
    .line 196
    :cond_2
    iget-object v6, v3, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 197
    .line 198
    if-eqz v6, :cond_3

    .line 199
    .line 200
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    if-nez v6, :cond_3

    .line 205
    .line 206
    iget v6, p0, Leb/a;->l:I

    .line 207
    .line 208
    iget v7, p0, Leb/a;->e:I

    .line 209
    .line 210
    sub-int/2addr v6, v7

    .line 211
    sub-int/2addr v6, v4

    .line 212
    int-to-float v6, v6

    .line 213
    iget v9, p0, Leb/a;->m:I

    .line 214
    .line 215
    sub-int/2addr v9, v7

    .line 216
    int-to-float v7, v9

    .line 217
    iget v9, p0, Leb/a;->d:I

    .line 218
    .line 219
    int-to-float v9, v9

    .line 220
    iget-object v10, p0, Leb/a;->b:Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-virtual {p1, v6, v7, v9, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 223
    .line 224
    .line 225
    iget-object v3, v3, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 226
    .line 227
    int-to-float v5, v5

    .line 228
    int-to-float v6, v8

    .line 229
    const/4 v7, 0x0

    .line 230
    invoke-virtual {p1, v3, v5, v6, v7}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 231
    .line 232
    .line 233
    iget v3, p0, Leb/a;->l:I

    .line 234
    .line 235
    iget v5, p0, Leb/a;->e:I

    .line 236
    .line 237
    sub-int/2addr v3, v5

    .line 238
    sub-int/2addr v3, v4

    .line 239
    int-to-float v3, v3

    .line 240
    iget v4, p0, Leb/a;->m:I

    .line 241
    .line 242
    sub-int/2addr v4, v5

    .line 243
    int-to-float v4, v4

    .line 244
    iget v5, p0, Leb/a;->d:I

    .line 245
    .line 246
    int-to-float v5, v5

    .line 247
    iget-object v6, p0, Leb/a;->c:Landroid/graphics/Paint;

    .line 248
    .line 249
    invoke-virtual {p1, v3, v4, v5, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 250
    .line 251
    .line 252
    :cond_3
    add-int/2addr v2, v0

    .line 253
    goto/16 :goto_0

    .line 254
    .line 255
    :cond_4
    return-void
.end method

.method public final c()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final d(II)V
    .locals 1

    .line 1
    iget v0, p0, Leb/a;->l:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_1

    .line 4
    .line 5
    iget v0, p0, Leb/a;->m:I

    .line 6
    .line 7
    if-eq v0, p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    iput p1, p0, Leb/a;->l:I

    .line 12
    .line 13
    iput p2, p0, Leb/a;->m:I

    .line 14
    .line 15
    iget-object p1, p0, Leb/a;->i:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Leb/a;->f(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final e(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    iput-object p3, p0, Leb/a;->h:Landroid/content/Context;

    .line 2
    .line 3
    iput p1, p0, Leb/a;->l:I

    .line 4
    .line 5
    iput p2, p0, Leb/a;->m:I

    .line 6
    .line 7
    iget-object p1, p0, Leb/a;->b:Landroid/graphics/Paint;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Leb/a;->b:Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const v0, 0x7f060370

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Leb/a;->b:Landroid/graphics/Paint;

    .line 33
    .line 34
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 37
    .line 38
    .line 39
    new-instance p1, Landroid/graphics/Paint;

    .line 40
    .line 41
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Leb/a;->c:Landroid/graphics/Paint;

    .line 45
    .line 46
    const/high16 p2, 0x40000000    # 2.0f

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Leb/a;->c:Landroid/graphics/Paint;

    .line 52
    .line 53
    const/4 p2, -0x1

    .line 54
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Leb/a;->c:Landroid/graphics/Paint;

    .line 58
    .line 59
    sget-object p2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Leb/a;->c:Landroid/graphics/Paint;

    .line 65
    .line 66
    const/4 p2, 0x1

    .line 67
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const p2, 0x7f0705b3

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    iput p1, p0, Leb/a;->d:I

    .line 82
    .line 83
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const p2, 0x7f0705ae

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    iput p1, p0, Leb/a;->f:I

    .line 95
    .line 96
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const p2, 0x7f0705ab

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    iget p2, p0, Leb/a;->d:I

    .line 108
    .line 109
    add-int/2addr p1, p2

    .line 110
    iput p1, p0, Leb/a;->e:I

    .line 111
    .line 112
    :cond_0
    invoke-virtual {p0, p4}, Leb/a;->f(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public final f(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 7

    .line 1
    iput-object p1, p0, Leb/a;->i:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Leb/a;->g:Ljava/util/ArrayList;

    .line 5
    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_4

    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Leb/a;->g:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    instance-of v1, v0, Lcom/apple/android/music/model/SocialProfile;

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    move-object v1, v0

    .line 44
    check-cast v1, Lcom/apple/android/music/model/SocialProfile;

    .line 45
    .line 46
    new-instance v2, Leb/a$a;

    .line 47
    .line 48
    invoke-direct {v2, p0}, Leb/a$a;-><init>(Leb/a;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/model/SocialProfile;->getSubTitle()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    :cond_2
    iput-object v3, v2, Leb/a$a;->c:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v1, p0, Leb/a;->g:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    iget v1, p0, Leb/a;->d:I

    .line 75
    .line 76
    mul-int/lit8 v1, v1, 0x2

    .line 77
    .line 78
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    invoke-static {v3, v4}, Li7/a;->i(J)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    sget-object v4, Leb/a;->n:Lad/h;

    .line 87
    .line 88
    if-eqz v3, :cond_3

    .line 89
    .line 90
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 91
    .line 92
    .line 93
    move-result-wide v5

    .line 94
    invoke-static {v5, v6}, Li7/a;->f(J)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v3, Li7/e$c;

    .line 99
    .line 100
    invoke-direct {v3, v0, v1, v1, v2}, Li7/e$c;-><init>(Ljava/lang/String;IILbd/g;)V

    .line 101
    .line 102
    .line 103
    iput-object v4, v3, Li7/e$c;->d:Lad/h;

    .line 104
    .line 105
    invoke-static {v3}, Li7/e;->f(Li7/e$c;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    if-eqz v3, :cond_0

    .line 114
    .line 115
    new-instance v3, Li7/e$c;

    .line 116
    .line 117
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-direct {v3, v0, v1, v1, v2}, Li7/e$c;-><init>(Ljava/lang/String;IILbd/g;)V

    .line 122
    .line 123
    .line 124
    iput-object v4, v3, Li7/e$c;->d:Lad/h;

    .line 125
    .line 126
    invoke-static {v3}, Li7/e;->f(Li7/e$c;)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_4
    return-void
.end method
