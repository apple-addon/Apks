.class public Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;
.super Landroid/widget/ListView;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$e;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$i;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$m;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$g;,
        Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;
    }
.end annotation


# static fields
.field public static final I4:I = 0x1

.field public static final R4:I = 0x2

.field public static final R8:I = 0x1

.field public static final Sa:I = 0x4

.field public static final Ta:I = 0x8

.field public static final Ua:I = 0x0

.field public static final Va:I = 0x1

.field public static final Wa:I = 0x2

.field public static final Xa:I = 0x3

.field public static final ba:I = 0x2

.field public static final h4:I = 0x0

.field public static final h5:I = 0x3

.field public static final h6:I = 0x4


# instance fields
.field public C:[Landroid/view/View;

.field public C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

.field public C2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;

.field public D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

.field public E:F

.field public H:F

.field public I:I

.field public I1:Landroid/view/MotionEvent;

.field public I2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$m;

.field public K:I

.field public L:F

.field public M:F

.field public O:F

.field public Q:F

.field public T:F

.field public T1:I

.field public V1:F

.field public V2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$i;

.field public V3:Z

.field public a:Landroid/view/View;

.field public b:Landroid/graphics/Point;

.field public b1:I

.field public b2:F

.field public b4:Z

.field public c:Landroid/graphics/Point;

.field public d:I

.field public e:Z

.field public f:Landroid/database/DataSetObserver;

.field public g:F

.field public g1:I

.field public g2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;

.field public h:F

.field public h1:I

.field public h2:Z

.field public h3:Z

.field public i:I

.field public j:I

.field public k:I

.field public k0:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$e;

.field public k1:I

.field public l:Z

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public p1:I

.field public p2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;

.field public q:I

.field public q1:I

.field public q2:Z

.field public q3:F

.field public r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;

.field public s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

.field public t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

.field public u:Z

.field public v:I

.field public w:I

.field public x:I

.field public x1:Z

.field public x2:Z

.field public y:I

.field public y1:Z

.field public y2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 26

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    invoke-direct/range {p0 .. p2}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Landroid/graphics/Point;

    .line 9
    .line 10
    invoke-direct {v1}, Landroid/graphics/Point;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 14
    .line 15
    new-instance v1, Landroid/graphics/Point;

    .line 16
    .line 17
    invoke-direct {v1}, Landroid/graphics/Point;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->c:Landroid/graphics/Point;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e:Z

    .line 24
    .line 25
    const/high16 v2, 0x3f800000    # 1.0f

    .line 26
    .line 27
    iput v2, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g:F

    .line 28
    .line 29
    iput v2, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h:F

    .line 30
    .line 31
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->l:Z

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    iput-boolean v3, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 35
    .line 36
    iput v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 37
    .line 38
    iput v3, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w:I

    .line 39
    .line 40
    iput v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->z:I

    .line 41
    .line 42
    new-array v4, v3, [Landroid/view/View;

    .line 43
    .line 44
    iput-object v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C:[Landroid/view/View;

    .line 45
    .line 46
    const v4, 0x3eaaaaab

    .line 47
    .line 48
    .line 49
    iput v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->E:F

    .line 50
    .line 51
    iput v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->H:F

    .line 52
    .line 53
    const/high16 v8, 0x3f000000    # 0.5f

    .line 54
    .line 55
    iput v8, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T:F

    .line 56
    .line 57
    new-instance v4, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$a;

    .line 58
    .line 59
    invoke-direct {v4, v7}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 60
    .line 61
    .line 62
    iput-object v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k0:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$e;

    .line 63
    .line 64
    iput v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q1:I

    .line 65
    .line 66
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x1:Z

    .line 67
    .line 68
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    iput-object v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 72
    .line 73
    iput v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T1:I

    .line 74
    .line 75
    const/high16 v4, 0x3e800000    # 0.25f

    .line 76
    .line 77
    iput v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V1:F

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    iput v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b2:F

    .line 81
    .line 82
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h2:Z

    .line 83
    .line 84
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q2:Z

    .line 85
    .line 86
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x2:Z

    .line 87
    .line 88
    new-instance v5, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;

    .line 89
    .line 90
    const/4 v6, 0x3

    .line 91
    invoke-direct {v5, v7, v6}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;I)V

    .line 92
    .line 93
    .line 94
    iput-object v5, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;

    .line 95
    .line 96
    iput v4, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q3:F

    .line 97
    .line 98
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V3:Z

    .line 99
    .line 100
    iput-boolean v1, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b4:Z

    .line 101
    .line 102
    const/16 v5, 0x96

    .line 103
    .line 104
    if-eqz v0, :cond_3

    .line 105
    .line 106
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    sget-object v10, Lcom/auraudio/music/R$styleable;->DragSortListView:[I

    .line 111
    .line 112
    invoke-virtual {v9, v0, v10, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    invoke-virtual {v9, v3, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    iput v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w:I

    .line 125
    .line 126
    const/16 v0, 0x10

    .line 127
    .line 128
    invoke-virtual {v9, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    iput-boolean v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h2:Z

    .line 133
    .line 134
    if-eqz v0, :cond_0

    .line 135
    .line 136
    new-instance v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;

    .line 137
    .line 138
    invoke-direct {v0, v7}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 139
    .line 140
    .line 141
    iput-object v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->p2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;

    .line 142
    .line 143
    :cond_0
    const/16 v0, 0x8

    .line 144
    .line 145
    iget v10, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g:F

    .line 146
    .line 147
    invoke-virtual {v9, v0, v10}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    iput v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g:F

    .line 152
    .line 153
    iput v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h:F

    .line 154
    .line 155
    const/4 v0, 0x2

    .line 156
    iget-boolean v10, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 157
    .line 158
    invoke-virtual {v9, v0, v10}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    iput-boolean v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 163
    .line 164
    const/16 v0, 0xe

    .line 165
    .line 166
    const/high16 v10, 0x3f400000    # 0.75f

    .line 167
    .line 168
    invoke-virtual {v9, v0, v10}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    sub-float v0, v2, v0

    .line 173
    .line 174
    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    invoke-static {v4, v0}, Ljava/lang/Math;->max(FF)F

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    iput v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V1:F

    .line 183
    .line 184
    cmpl-float v0, v0, v4

    .line 185
    .line 186
    if-lez v0, :cond_1

    .line 187
    .line 188
    const/4 v0, 0x1

    .line 189
    goto :goto_0

    .line 190
    :cond_1
    const/4 v0, 0x0

    .line 191
    :goto_0
    iput-boolean v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->l:Z

    .line 192
    .line 193
    const/4 v0, 0x4

    .line 194
    iget v2, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->E:F

    .line 195
    .line 196
    invoke-virtual {v9, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    invoke-virtual {v7, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragScrollStart(F)V

    .line 201
    .line 202
    .line 203
    const/16 v0, 0xa

    .line 204
    .line 205
    iget v2, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T:F

    .line 206
    .line 207
    invoke-virtual {v9, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    iput v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T:F

    .line 212
    .line 213
    const/16 v0, 0xb

    .line 214
    .line 215
    invoke-virtual {v9, v0, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    const/4 v0, 0x6

    .line 220
    invoke-virtual {v9, v0, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 221
    .line 222
    .line 223
    move-result v11

    .line 224
    const/16 v0, 0x11

    .line 225
    .line 226
    invoke-virtual {v9, v0, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_2

    .line 231
    .line 232
    const/16 v0, 0xc

    .line 233
    .line 234
    invoke-virtual {v9, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 235
    .line 236
    .line 237
    move-result v12

    .line 238
    const/16 v0, 0xd

    .line 239
    .line 240
    invoke-virtual {v9, v0, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    const/16 v0, 0xf

    .line 245
    .line 246
    invoke-virtual {v9, v0, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    const/4 v0, 0x5

    .line 251
    invoke-virtual {v9, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    invoke-virtual {v9, v6, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    const/4 v0, 0x7

    .line 260
    invoke-virtual {v9, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    invoke-virtual {v9, v1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    const/16 v0, 0x9

    .line 269
    .line 270
    const/high16 v1, -0x1000000

    .line 271
    .line 272
    invoke-virtual {v9, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 273
    .line 274
    .line 275
    move-result v14

    .line 276
    new-instance v15, LR6/a;

    .line 277
    .line 278
    move-object v0, v15

    .line 279
    move-object/from16 v1, p0

    .line 280
    .line 281
    invoke-direct/range {v0 .. v6}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;IIIII)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v15, v12}, LR6/a;->v(Z)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v15, v13}, LR6/a;->x(Z)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v15, v14}, Lcom/auraudio/music/ui/widgets/dragsortlistview/a;->d(I)V

    .line 291
    .line 292
    .line 293
    iput-object v15, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 294
    .line 295
    invoke-virtual {v7, v15}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 296
    .line 297
    .line 298
    :cond_2
    invoke-virtual {v9}, Landroid/content/res/TypedArray;->recycle()V

    .line 299
    .line 300
    .line 301
    move v5, v10

    .line 302
    goto :goto_1

    .line 303
    :cond_3
    const/16 v11, 0x96

    .line 304
    .line 305
    :goto_1
    new-instance v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 306
    .line 307
    invoke-direct {v0, v7}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 308
    .line 309
    .line 310
    iput-object v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 311
    .line 312
    if-lez v5, :cond_4

    .line 313
    .line 314
    new-instance v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;

    .line 315
    .line 316
    invoke-direct {v0, v7, v8, v5}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;FI)V

    .line 317
    .line 318
    .line 319
    iput-object v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;

    .line 320
    .line 321
    :cond_4
    if-lez v11, :cond_5

    .line 322
    .line 323
    new-instance v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$i;

    .line 324
    .line 325
    invoke-direct {v0, v7, v8, v11}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$i;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;FI)V

    .line 326
    .line 327
    .line 328
    iput-object v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$i;

    .line 329
    .line 330
    :cond_5
    const/16 v24, 0x0

    .line 331
    .line 332
    const/16 v25, 0x0

    .line 333
    .line 334
    const-wide/16 v12, 0x0

    .line 335
    .line 336
    const-wide/16 v14, 0x0

    .line 337
    .line 338
    const/16 v16, 0x3

    .line 339
    .line 340
    const/16 v17, 0x0

    .line 341
    .line 342
    const/16 v18, 0x0

    .line 343
    .line 344
    const/16 v19, 0x0

    .line 345
    .line 346
    const/16 v20, 0x0

    .line 347
    .line 348
    const/16 v21, 0x0

    .line 349
    .line 350
    const/16 v22, 0x0

    .line 351
    .line 352
    const/16 v23, 0x0

    .line 353
    .line 354
    invoke-static/range {v12 .. v25}, Landroid/view/MotionEvent;->obtain(JJIFFFFIFFII)Landroid/view/MotionEvent;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    iput-object v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I1:Landroid/view/MotionEvent;

    .line 359
    .line 360
    new-instance v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$b;

    .line 361
    .line 362
    invoke-direct {v0, v7}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$b;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 363
    .line 364
    .line 365
    iput-object v0, v7, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->f:Landroid/database/DataSetObserver;

    .line 366
    .line 367
    return-void
.end method

.method public static synthetic A(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->o:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic B(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k1:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic C(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->o:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic D(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;II)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h0(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic E(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic F(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)Landroid/graphics/Point;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g1:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic H(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Y(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic J(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 2
    .line 3
    return p0
.end method

.method public static P(Landroid/util/SparseBooleanArray;II[I[I)I
    .locals 8

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d0(Landroid/util/SparseBooleanArray;II)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return v2

    .line 10
    :cond_0
    invoke-virtual {p0, v0}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/lit8 v3, v1, 0x1

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    add-int/2addr v0, v4

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseBooleanArray;->size()I

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    if-ge v0, v6, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-ge v6, p2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/util/SparseBooleanArray;->valueAt(I)Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    if-nez v7, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    if-ne v6, v3, :cond_2

    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    aput v1, p3, v5

    .line 44
    .line 45
    aput v3, p4, v5

    .line 46
    .line 47
    add-int/lit8 v5, v5, 0x1

    .line 48
    .line 49
    add-int/lit8 v1, v6, 0x1

    .line 50
    .line 51
    move v3, v1

    .line 52
    move v1, v6

    .line 53
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    if-ne v3, p2, :cond_4

    .line 57
    .line 58
    move v3, p1

    .line 59
    :cond_4
    aput v1, p3, v5

    .line 60
    .line 61
    aput v3, p4, v5

    .line 62
    .line 63
    add-int/lit8 p0, v5, 0x1

    .line 64
    .line 65
    if-le p0, v4, :cond_5

    .line 66
    .line 67
    aget p2, p3, v2

    .line 68
    .line 69
    if-ne p2, p1, :cond_5

    .line 70
    .line 71
    aget p2, p4, v5

    .line 72
    .line 73
    if-ne p2, p1, :cond_5

    .line 74
    .line 75
    aget p0, p3, v5

    .line 76
    .line 77
    aput p0, p3, v2

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_5
    move v5, p0

    .line 81
    :goto_2
    return v5
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 2
    .line 3
    return p1
.end method

.method public static d0(Landroid/util/SparseBooleanArray;II)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/util/SparseBooleanArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i0(Landroid/util/SparseBooleanArray;I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    :goto_0
    if-ge p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge v1, p2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/util/SparseBooleanArray;->valueAt(I)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-eq p1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-lt p0, p2, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    return p1

    .line 36
    :cond_2
    :goto_1
    const/4 p0, -0x1

    .line 37
    return p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->c0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic i(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h3:Z

    .line 2
    .line 3
    return p0
.end method

.method public static i0(Landroid/util/SparseBooleanArray;I)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/util/SparseBooleanArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    sub-int v2, v0, v1

    .line 7
    .line 8
    if-lez v2, :cond_1

    .line 9
    .line 10
    add-int v2, v1, v0

    .line 11
    .line 12
    shr-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    invoke-virtual {p0, v2}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v3, p1, :cond_0

    .line 19
    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    move v1, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return v1
.end method

.method public static synthetic j(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q3:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic k(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q3:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic l(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;F)F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q3:F

    .line 2
    .line 3
    add-float/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q3:F

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;ILandroid/view/View;Z)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->f0(ILandroid/view/View;Z)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic o(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Z()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;ILandroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->M(ILandroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic r(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->M:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic s(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->O:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic t(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k0:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->L:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic v(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Q:F

    .line 2
    .line 3
    return p0
.end method

.method public static v0(IIII)I
    .locals 1

    .line 1
    sub-int v0, p3, p2

    add-int/2addr p0, p1

    if-ge p0, p2, :cond_0

    add-int/2addr p0, v0

    goto :goto_0

    :cond_0
    if-lt p0, p3, :cond_1

    sub-int/2addr p0, v0

    :cond_1
    :goto_0
    return p0
.end method

.method public static synthetic w(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q2:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic x(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;ILandroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->X(ILandroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g0(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic z(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e0(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public A0(Z)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h3:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->B0(ZF)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public B0(ZF)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->d(Z)V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sub-int/2addr p1, v0

    .line 20
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u0(IF)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$i;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;->e()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->c0()V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h2:Z

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->p2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;->d()V

    .line 42
    .line 43
    .line 44
    :cond_2
    return v1

    .line 45
    :cond_3
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public C0(ZF)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h3:Z

    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->B0(ZF)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public final D0()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->c:Landroid/graphics/Point;

    .line 6
    .line 7
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b1:I

    .line 8
    .line 9
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g1:I

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Point;->set(II)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->c:Landroid/graphics/Point;

    .line 21
    .line 22
    invoke-interface {v0, v1, v2, v3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;->c(Landroid/view/View;Landroid/graphics/Point;Landroid/graphics/Point;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 26
    .line 27
    iget v1, v0, Landroid/graphics/Point;->x:I

    .line 28
    .line 29
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iget v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q1:I

    .line 36
    .line 37
    and-int/lit8 v4, v3, 0x1

    .line 38
    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    if-le v1, v2, :cond_1

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 44
    .line 45
    iput v2, v1, Landroid/graphics/Point;->x:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    and-int/lit8 v3, v3, 0x2

    .line 49
    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    if-ge v1, v2, :cond_2

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 55
    .line 56
    iput v2, v1, Landroid/graphics/Point;->x:I

    .line 57
    .line 58
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p0}, Landroid/widget/ListView;->getFooterViewsCount()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-ge v3, v1, :cond_3

    .line 79
    .line 80
    sub-int/2addr v1, v3

    .line 81
    add-int/lit8 v1, v1, -0x1

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    :cond_3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q1:I

    .line 92
    .line 93
    and-int/lit8 v1, v1, 0x8

    .line 94
    .line 95
    if-nez v1, :cond_5

    .line 96
    .line 97
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 98
    .line 99
    if-gt v3, v1, :cond_5

    .line 100
    .line 101
    sub-int/2addr v1, v3

    .line 102
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-nez v1, :cond_4

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 110
    .line 111
    sub-int/2addr v1, v3

    .line 112
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    :cond_5
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    sub-int/2addr v1, v6

    .line 133
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    sub-int/2addr v6, v2

    .line 138
    add-int/lit8 v6, v6, -0x1

    .line 139
    .line 140
    if-lt v4, v6, :cond_6

    .line 141
    .line 142
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    sub-int/2addr v1, v2

    .line 147
    add-int/lit8 v1, v1, -0x1

    .line 148
    .line 149
    sub-int/2addr v1, v3

    .line 150
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    :cond_6
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q1:I

    .line 159
    .line 160
    and-int/lit8 v2, v2, 0x4

    .line 161
    .line 162
    if-nez v2, :cond_8

    .line 163
    .line 164
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 165
    .line 166
    if-lt v4, v2, :cond_8

    .line 167
    .line 168
    sub-int/2addr v2, v3

    .line 169
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    if-nez v2, :cond_7

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_7
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 177
    .line 178
    sub-int/2addr v2, v3

    .line 179
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    :cond_8
    :goto_2
    if-ge v0, v5, :cond_9

    .line 192
    .line 193
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 194
    .line 195
    iput v5, v0, Landroid/graphics/Point;->y:I

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_9
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 199
    .line 200
    add-int/2addr v0, v2

    .line 201
    if-le v0, v1, :cond_a

    .line 202
    .line 203
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 204
    .line 205
    sub-int/2addr v1, v2

    .line 206
    iput v1, v0, Landroid/graphics/Point;->y:I

    .line 207
    .line 208
    :cond_a
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 209
    .line 210
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 211
    .line 212
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y:I

    .line 213
    .line 214
    add-int/2addr v0, v1

    .line 215
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 216
    .line 217
    return-void
.end method

.method public final E0()Z
    .locals 13

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 6
    .line 7
    sub-int v2, v1, v0

    .line 8
    .line 9
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    div-int/lit8 v1, v1, 0x2

    .line 20
    .line 21
    add-int/2addr v1, v0

    .line 22
    sub-int v0, v1, v0

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :cond_0
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h0(II)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {p0}, Landroid/widget/ListView;->getDividerHeight()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 45
    .line 46
    if-ge v5, v3, :cond_4

    .line 47
    .line 48
    :goto_0
    if-ltz v1, :cond_3

    .line 49
    .line 50
    add-int/lit8 v1, v1, -0x1

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g0(I)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-nez v1, :cond_1

    .line 57
    .line 58
    sub-int/2addr v0, v4

    .line 59
    sub-int/2addr v0, v2

    .line 60
    :goto_1
    move v12, v3

    .line 61
    move v3, v0

    .line 62
    move v0, v12

    .line 63
    goto :goto_3

    .line 64
    :cond_1
    add-int/2addr v2, v4

    .line 65
    sub-int/2addr v0, v2

    .line 66
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h0(II)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 71
    .line 72
    if-lt v5, v2, :cond_2

    .line 73
    .line 74
    move v0, v3

    .line 75
    move v3, v2

    .line 76
    goto :goto_3

    .line 77
    :cond_2
    move v3, v2

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    move v0, v3

    .line 80
    goto :goto_3

    .line 81
    :cond_4
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    :goto_2
    if-ge v1, v5, :cond_3

    .line 86
    .line 87
    add-int/lit8 v6, v5, -0x1

    .line 88
    .line 89
    if-ne v1, v6, :cond_5

    .line 90
    .line 91
    add-int/2addr v0, v4

    .line 92
    add-int/2addr v0, v2

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    add-int/2addr v2, v4

    .line 95
    add-int/2addr v0, v2

    .line 96
    add-int/lit8 v2, v1, 0x1

    .line 97
    .line 98
    invoke-virtual {p0, v2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g0(I)I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    invoke-virtual {p0, v2, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h0(II)I

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    iget v8, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 107
    .line 108
    if-ge v8, v7, :cond_6

    .line 109
    .line 110
    move v0, v3

    .line 111
    move v3, v7

    .line 112
    goto :goto_3

    .line 113
    :cond_6
    move v1, v2

    .line 114
    move v2, v6

    .line 115
    move v3, v7

    .line 116
    goto :goto_2

    .line 117
    :goto_3
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    invoke-virtual {p0}, Landroid/widget/ListView;->getFooterViewsCount()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 126
    .line 127
    iget v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 128
    .line 129
    iget v7, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b2:F

    .line 130
    .line 131
    iget-boolean v8, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->l:Z

    .line 132
    .line 133
    if-eqz v8, :cond_a

    .line 134
    .line 135
    sub-int v8, v3, v0

    .line 136
    .line 137
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    iget v9, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 142
    .line 143
    if-ge v9, v3, :cond_7

    .line 144
    .line 145
    move v12, v3

    .line 146
    move v3, v0

    .line 147
    move v0, v12

    .line 148
    :cond_7
    iget v10, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V1:F

    .line 149
    .line 150
    const/high16 v11, 0x3f000000    # 0.5f

    .line 151
    .line 152
    mul-float v10, v10, v11

    .line 153
    .line 154
    int-to-float v8, v8

    .line 155
    mul-float v10, v10, v8

    .line 156
    .line 157
    float-to-int v8, v10

    .line 158
    int-to-float v10, v8

    .line 159
    add-int/2addr v3, v8

    .line 160
    sub-int v8, v0, v8

    .line 161
    .line 162
    if-ge v9, v3, :cond_8

    .line 163
    .line 164
    add-int/lit8 v0, v1, -0x1

    .line 165
    .line 166
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 167
    .line 168
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 169
    .line 170
    sub-int/2addr v3, v9

    .line 171
    int-to-float v0, v3

    .line 172
    mul-float v0, v0, v11

    .line 173
    .line 174
    div-float/2addr v0, v10

    .line 175
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b2:F

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_8
    if-ge v9, v8, :cond_9

    .line 179
    .line 180
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 181
    .line 182
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_9
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 186
    .line 187
    add-int/lit8 v3, v1, 0x1

    .line 188
    .line 189
    iput v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 190
    .line 191
    sub-int/2addr v0, v9

    .line 192
    int-to-float v0, v0

    .line 193
    div-float/2addr v0, v10

    .line 194
    const/high16 v3, 0x3f800000    # 1.0f

    .line 195
    .line 196
    add-float/2addr v0, v3

    .line 197
    mul-float v0, v0, v11

    .line 198
    .line 199
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b2:F

    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_a
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 203
    .line 204
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 205
    .line 206
    :goto_4
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 207
    .line 208
    const/4 v3, 0x1

    .line 209
    if-ge v0, v2, :cond_b

    .line 210
    .line 211
    iput v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 212
    .line 213
    iput v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 214
    .line 215
    move v1, v2

    .line 216
    goto :goto_5

    .line 217
    :cond_b
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 218
    .line 219
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    sub-int/2addr v8, v4

    .line 224
    if-lt v0, v8, :cond_c

    .line 225
    .line 226
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    sub-int/2addr v0, v4

    .line 231
    add-int/lit8 v1, v0, -0x1

    .line 232
    .line 233
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 234
    .line 235
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 236
    .line 237
    :cond_c
    :goto_5
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 238
    .line 239
    if-ne v0, v5, :cond_e

    .line 240
    .line 241
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 242
    .line 243
    if-ne v0, v6, :cond_e

    .line 244
    .line 245
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b2:F

    .line 246
    .line 247
    cmpl-float v0, v0, v7

    .line 248
    .line 249
    if-eqz v0, :cond_d

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_d
    const/4 v0, 0x0

    .line 253
    goto :goto_7

    .line 254
    :cond_e
    :goto_6
    const/4 v0, 0x1

    .line 255
    :goto_7
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 256
    .line 257
    if-eq v1, v4, :cond_10

    .line 258
    .line 259
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;

    .line 260
    .line 261
    if-eqz v0, :cond_f

    .line 262
    .line 263
    sub-int/2addr v4, v2

    .line 264
    sub-int v2, v1, v2

    .line 265
    .line 266
    invoke-interface {v0, v4, v2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;->a(II)V

    .line 267
    .line 268
    .line 269
    :cond_f
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_10
    move v3, v0

    .line 273
    :goto_8
    return v3
.end method

.method public final F0()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v1, v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    sub-int/2addr v1, v2

    .line 15
    int-to-float v2, v1

    .line 16
    int-to-float v3, v0

    .line 17
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->E:F

    .line 18
    .line 19
    mul-float v4, v4, v2

    .line 20
    .line 21
    add-float/2addr v4, v3

    .line 22
    iput v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->M:F

    .line 23
    .line 24
    const/high16 v5, 0x3f800000    # 1.0f

    .line 25
    .line 26
    iget v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->H:F

    .line 27
    .line 28
    sub-float/2addr v5, v6

    .line 29
    mul-float v5, v5, v2

    .line 30
    .line 31
    add-float/2addr v5, v3

    .line 32
    iput v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->L:F

    .line 33
    .line 34
    float-to-int v2, v4

    .line 35
    iput v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I:I

    .line 36
    .line 37
    float-to-int v2, v5

    .line 38
    iput v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->K:I

    .line 39
    .line 40
    sub-float/2addr v4, v3

    .line 41
    iput v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->O:F

    .line 42
    .line 43
    add-int/2addr v0, v1

    .line 44
    int-to-float v0, v0

    .line 45
    sub-float/2addr v0, v5

    .line 46
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Q:F

    .line 47
    .line 48
    return-void
.end method

.method public final K()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sub-int/2addr v2, v0

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    sub-int/2addr v1, v0

    .line 20
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    add-int/lit8 v4, v4, -0x1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/widget/ListView;->getFooterViewsCount()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    sub-int/2addr v4, v5

    .line 31
    sub-int/2addr v4, v0

    .line 32
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    :goto_0
    if-gt v2, v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    if-eqz v4, :cond_0

    .line 43
    .line 44
    add-int v5, v0, v2

    .line 45
    .line 46
    invoke-virtual {p0, v5, v4, v3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->M(ILandroid/view/View;Z)V

    .line 47
    .line 48
    .line 49
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-void
.end method

.method public final L(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-int v0, p1, v0

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->M(ILandroid/view/View;Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final M(ILandroid/view/View;Z)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 6
    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 10
    .line 11
    if-eq p1, v1, :cond_0

    .line 12
    .line 13
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 14
    .line 15
    if-eq p1, v1, :cond_0

    .line 16
    .line 17
    const/4 p3, -0x2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->R(ILandroid/view/View;Z)I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    :goto_0
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 24
    .line 25
    if-eq p3, v1, :cond_1

    .line 26
    .line 27
    iput p3, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget p3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 33
    .line 34
    if-eq p1, p3, :cond_2

    .line 35
    .line 36
    iget p3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 37
    .line 38
    if-ne p1, p3, :cond_4

    .line 39
    .line 40
    :cond_2
    iget p3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 41
    .line 42
    if-ge p1, p3, :cond_3

    .line 43
    .line 44
    move-object p3, p2

    .line 45
    check-cast p3, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortItemView;

    .line 46
    .line 47
    const/16 v0, 0x50

    .line 48
    .line 49
    invoke-virtual {p3, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortItemView;->setGravity(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    if-le p1, p3, :cond_4

    .line 54
    .line 55
    move-object p3, p2

    .line 56
    check-cast p3, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortItemView;

    .line 57
    .line 58
    const/16 v0, 0x30

    .line 59
    .line 60
    invoke-virtual {p3, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortItemView;->setGravity(I)V

    .line 61
    .line 62
    .line 63
    :cond_4
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 68
    .line 69
    if-ne p1, v0, :cond_5

    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 72
    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    const/4 p1, 0x4

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    const/4 p1, 0x0

    .line 78
    :goto_2
    if-eq p1, p3, :cond_6

    .line 79
    .line 80
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    :cond_6
    return-void
.end method

.method public final N()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 6
    .line 7
    if-ge v1, v0, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    sub-int/2addr v1, v2

    .line 27
    invoke-virtual {p0, v0, v1}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final O(ILandroid/view/View;II)I
    .locals 7

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e0(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Q(II)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 14
    .line 15
    if-eq p1, v2, :cond_0

    .line 16
    .line 17
    sub-int v3, p2, v0

    .line 18
    .line 19
    sub-int v0, v1, v0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v3, p2

    .line 23
    move v0, v1

    .line 24
    :goto_0
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 25
    .line 26
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 27
    .line 28
    if-eq v2, v5, :cond_1

    .line 29
    .line 30
    iget v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 31
    .line 32
    if-eq v2, v6, :cond_1

    .line 33
    .line 34
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w:I

    .line 35
    .line 36
    sub-int/2addr v4, v2

    .line 37
    :cond_1
    const/4 v2, 0x0

    .line 38
    if-gt p1, p3, :cond_2

    .line 39
    .line 40
    if-le p1, v5, :cond_6

    .line 41
    .line 42
    sub-int v3, v4, v0

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    if-ne p1, p4, :cond_4

    .line 46
    .line 47
    if-gt p1, v5, :cond_3

    .line 48
    .line 49
    sub-int/2addr v3, v4

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget p3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 52
    .line 53
    if-ne p1, p3, :cond_7

    .line 54
    .line 55
    sub-int v3, p2, v1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    if-gt p1, v5, :cond_5

    .line 59
    .line 60
    rsub-int/lit8 v3, v4, 0x0

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_5
    iget p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 64
    .line 65
    if-ne p1, p2, :cond_6

    .line 66
    .line 67
    rsub-int/lit8 v3, v0, 0x0

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_6
    const/4 v3, 0x0

    .line 71
    :cond_7
    :goto_1
    return v3
.end method

.method public final Q(II)I
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/widget/ListView;->getDividerHeight()I

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->l:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 18
    .line 19
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w:I

    .line 20
    .line 21
    sub-int v3, v1, v2

    .line 22
    .line 23
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b2:F

    .line 24
    .line 25
    int-to-float v5, v3

    .line 26
    mul-float v4, v4, v5

    .line 27
    .line 28
    float-to-int v4, v4

    .line 29
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 30
    .line 31
    if-ne p1, v5, :cond_4

    .line 32
    .line 33
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 34
    .line 35
    if-ne v5, p1, :cond_2

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    add-int p2, v4, v2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move p2, v1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 45
    .line 46
    if-ne v5, p1, :cond_3

    .line 47
    .line 48
    sub-int p2, v1, v4

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    move p2, v2

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 54
    .line 55
    if-ne p1, v1, :cond_6

    .line 56
    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    add-int/2addr p2, v4

    .line 60
    goto :goto_1

    .line 61
    :cond_5
    add-int/2addr p2, v3

    .line 62
    goto :goto_1

    .line 63
    :cond_6
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 64
    .line 65
    if-ne p1, v0, :cond_7

    .line 66
    .line 67
    add-int/2addr p2, v3

    .line 68
    sub-int/2addr p2, v4

    .line 69
    :cond_7
    :goto_1
    return p2
.end method

.method public final R(ILandroid/view/View;Z)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->f0(ILandroid/view/View;Z)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Q(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public S()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->d(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->K()V

    .line 19
    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 31
    .line 32
    :cond_1
    :goto_0
    return-void
.end method

.method public final T()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 7
    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 9
    .line 10
    return-void
.end method

.method public final U(II)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->n:I

    .line 4
    .line 5
    sub-int/2addr p1, v1

    .line 6
    iput p1, v0, Landroid/graphics/Point;->x:I

    .line 7
    .line 8
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->o:I

    .line 9
    .line 10
    sub-int p1, p2, p1

    .line 11
    .line 12
    iput p1, v0, Landroid/graphics/Point;->y:I

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Y(Z)V

    .line 16
    .line 17
    .line 18
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 19
    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y:I

    .line 21
    .line 22
    add-int/2addr v0, v1

    .line 23
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->d:I

    .line 28
    .line 29
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y:I

    .line 30
    .line 31
    sub-int/2addr v1, v2

    .line 32
    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->a()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k1:I

    .line 43
    .line 44
    const/4 v3, -0x1

    .line 45
    if-le v0, v2, :cond_1

    .line 46
    .line 47
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->K:I

    .line 48
    .line 49
    if-le v0, v4, :cond_1

    .line 50
    .line 51
    if-eq v1, p1, :cond_1

    .line 52
    .line 53
    if-eq v1, v3, :cond_0

    .line 54
    .line 55
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->d(Z)V

    .line 58
    .line 59
    .line 60
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 61
    .line 62
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->c(I)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    if-ge p2, v2, :cond_3

    .line 67
    .line 68
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I:I

    .line 69
    .line 70
    if-ge p2, v2, :cond_3

    .line 71
    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    if-eq v1, v3, :cond_2

    .line 75
    .line 76
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->d(Z)V

    .line 79
    .line 80
    .line 81
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 82
    .line 83
    const/4 p2, 0x0

    .line 84
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->c(I)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I:I

    .line 89
    .line 90
    if-lt p2, v1, :cond_4

    .line 91
    .line 92
    iget p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->K:I

    .line 93
    .line 94
    if-gt v0, p2, :cond_4

    .line 95
    .line 96
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 97
    .line 98
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->b()Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_4

    .line 103
    .line 104
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;

    .line 105
    .line 106
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$f;->d(Z)V

    .line 107
    .line 108
    .line 109
    :cond_4
    :goto_0
    return-void
.end method

.method public final V()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;->a(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final W()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T1:I

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 12
    .line 13
    :cond_0
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g:F

    .line 14
    .line 15
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h:F

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V3:Z

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;->b()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final X(ILandroid/view/View;Z)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q2:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->D0()V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->E0()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->K()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->O(ILandroid/view/View;II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    add-int/2addr p2, v0

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sub-int/2addr p2, v0

    .line 34
    invoke-virtual {p0, p1, p2}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->layoutChildren()V

    .line 38
    .line 39
    .line 40
    :cond_0
    if-nez v2, :cond_1

    .line 41
    .line 42
    if-eqz p3, :cond_2

    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 45
    .line 46
    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q2:Z

    .line 49
    .line 50
    return-void
.end method

.method public final Y(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    div-int/lit8 v1, v1, 0x2

    .line 10
    .line 11
    add-int/2addr v0, v1

    .line 12
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    div-int/lit8 v1, v1, 0x2

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p0, v0, v1, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->X(ILandroid/view/View;Z)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final Z()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sub-int/2addr v0, v1

    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a0(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final a0(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;->remove(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->N()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T()V

    .line 18
    .line 19
    .line 20
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x3

    .line 25
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public final b0(ILandroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/widget/ListView;->getDivider()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/widget/ListView;->getDividerHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    sub-int v2, p1, v2

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Landroid/view/ViewGroup;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    sub-int/2addr v4, v5

    .line 40
    const/4 v5, 0x0

    .line 41
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    iget v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 50
    .line 51
    if-le p1, v6, :cond_0

    .line 52
    .line 53
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    add-int/2addr p1, v5

    .line 58
    add-int/2addr v1, p1

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    sub-int/2addr p1, v5

    .line 65
    sub-int v1, p1, v1

    .line 66
    .line 67
    move v7, v1

    .line 68
    move v1, p1

    .line 69
    move p1, v7

    .line 70
    :goto_0
    invoke-virtual {p2}, Landroid/graphics/Canvas;->save()I

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v3, p1, v4, v1}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v3, p1, v4, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Landroid/graphics/Canvas;->restore()V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void
.end method

.method public final c0()V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 9
    .line 10
    if-ltz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 23
    .line 24
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 25
    .line 26
    sub-int/2addr v2, v0

    .line 27
    iget v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 28
    .line 29
    sub-int/2addr v3, v0

    .line 30
    invoke-interface {v1, v2, v3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;->b(II)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->N()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->K()V

    .line 43
    .line 44
    .line 45
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    const/4 v0, 0x3

    .line 50
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v0, 0x0

    .line 54
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ListView;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b0(ILandroid/graphics/Canvas;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 18
    .line 19
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 20
    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 24
    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b0(ILandroid/graphics/Canvas;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 31
    .line 32
    if-eqz v0, :cond_4

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 45
    .line 46
    iget v2, v2, Landroid/graphics/Point;->x:I

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-gez v2, :cond_2

    .line 53
    .line 54
    neg-int v2, v2

    .line 55
    :cond_2
    if-ge v2, v3, :cond_3

    .line 56
    .line 57
    sub-int v2, v3, v2

    .line 58
    .line 59
    int-to-float v2, v2

    .line 60
    int-to-float v3, v3

    .line 61
    div-float/2addr v2, v3

    .line 62
    mul-float v2, v2, v2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 v2, 0x0

    .line 66
    :goto_0
    const/high16 v3, 0x437f0000    # 255.0f

    .line 67
    .line 68
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h:F

    .line 69
    .line 70
    mul-float v4, v4, v3

    .line 71
    .line 72
    mul-float v4, v4, v2

    .line 73
    .line 74
    float-to-int v10, v4

    .line 75
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 79
    .line 80
    iget v3, v2, Landroid/graphics/Point;->x:I

    .line 81
    .line 82
    int-to-float v3, v3

    .line 83
    iget v2, v2, Landroid/graphics/Point;->y:I

    .line 84
    .line 85
    int-to-float v2, v2

    .line 86
    invoke-virtual {p1, v3, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 87
    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    invoke-virtual {p1, v2, v2, v0, v1}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 91
    .line 92
    .line 93
    int-to-float v8, v0

    .line 94
    int-to-float v9, v1

    .line 95
    const/16 v11, 0x1f

    .line 96
    .line 97
    const/4 v6, 0x0

    .line 98
    const/4 v7, 0x0

    .line 99
    move-object v5, p1

    .line 100
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Canvas;->saveLayerAlpha(FFFFII)I

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 104
    .line 105
    invoke-virtual {v0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 112
    .line 113
    .line 114
    :cond_4
    return-void
.end method

.method public final e0(I)I
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sub-int v0, p1, v0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->f0(ILandroid/view/View;Z)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;->c(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, -0x1

    .line 31
    if-eq v0, v1, :cond_2

    .line 32
    .line 33
    return v0

    .line 34
    :cond_2
    invoke-virtual {p0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0, p1}, Landroid/widget/Adapter;->getItemViewType(I)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-interface {v0}, Landroid/widget/Adapter;->getViewTypeCount()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C:[Landroid/view/View;

    .line 47
    .line 48
    array-length v3, v3

    .line 49
    if-eq v2, v3, :cond_3

    .line 50
    .line 51
    new-array v2, v2, [Landroid/view/View;

    .line 52
    .line 53
    iput-object v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C:[Landroid/view/View;

    .line 54
    .line 55
    :cond_3
    const/4 v2, 0x0

    .line 56
    if-ltz v1, :cond_5

    .line 57
    .line 58
    iget-object v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C:[Landroid/view/View;

    .line 59
    .line 60
    aget-object v3, v3, v1

    .line 61
    .line 62
    if-nez v3, :cond_4

    .line 63
    .line 64
    invoke-interface {v0, p1, v2, p0}, Landroid/widget/Adapter;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C:[Landroid/view/View;

    .line 69
    .line 70
    aput-object v0, v2, v1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    invoke-interface {v0, p1, v3, p0}, Landroid/widget/Adapter;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    goto :goto_0

    .line 78
    :cond_5
    invoke-interface {v0, p1, v2, p0}, Landroid/widget/Adapter;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_0
    const/4 v1, 0x1

    .line 83
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->f0(ILandroid/view/View;Z)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;

    .line 88
    .line 89
    invoke-virtual {v1, p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$l;->a(II)V

    .line 90
    .line 91
    .line 92
    return v0
.end method

.method public final f0(ILandroid/view/View;Z)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lt p1, v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, Landroid/widget/ListView;->getFooterViewsCount()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sub-int/2addr v0, v2

    .line 22
    if-lt p1, v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    check-cast p2, Landroid/view/ViewGroup;

    .line 26
    .line 27
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :cond_2
    :goto_0
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget p1, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 38
    .line 39
    if-lez p1, :cond_3

    .line 40
    .line 41
    return p1

    .line 42
    :cond_3
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    if-eqz p3, :cond_5

    .line 49
    .line 50
    :cond_4
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->n0(Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    :cond_5
    return p1
.end method

.method public final g0(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-int v0, p1, v0

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e0(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->Q(II)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public getFloatAlpha()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h:F

    .line 2
    .line 3
    return v0
.end method

.method public getInputAdapter()Landroid/widget/ListAdapter;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;->a()Landroid/widget/ListAdapter;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final h0(II)I
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/widget/ListView;->getFooterViewsCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-le p1, v0, :cond_7

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getCount()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sub-int/2addr v0, v1

    .line 16
    if-lt p1, v0, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/widget/ListView;->getDividerHeight()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 24
    .line 25
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w:I

    .line 26
    .line 27
    sub-int/2addr v1, v2

    .line 28
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e0(I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g0(I)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    iget v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 37
    .line 38
    iget v5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 39
    .line 40
    if-gt v4, v5, :cond_3

    .line 41
    .line 42
    if-ne p1, v4, :cond_2

    .line 43
    .line 44
    iget v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 45
    .line 46
    if-eq v6, v4, :cond_2

    .line 47
    .line 48
    if-ne p1, v5, :cond_1

    .line 49
    .line 50
    add-int/2addr p2, v3

    .line 51
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 52
    .line 53
    :goto_0
    sub-int/2addr p2, v1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    sub-int/2addr v3, v2

    .line 56
    add-int/2addr p2, v3

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    if-le p1, v4, :cond_5

    .line 59
    .line 60
    if-gt p1, v5, :cond_5

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    if-le p1, v5, :cond_4

    .line 64
    .line 65
    iget v6, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 66
    .line 67
    if-gt p1, v6, :cond_4

    .line 68
    .line 69
    add-int/2addr p2, v1

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    if-ne p1, v4, :cond_5

    .line 72
    .line 73
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 74
    .line 75
    if-eq v1, v4, :cond_5

    .line 76
    .line 77
    sub-int/2addr v3, v2

    .line 78
    add-int/2addr p2, v3

    .line 79
    :cond_5
    :goto_1
    if-gt p1, v5, :cond_6

    .line 80
    .line 81
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 82
    .line 83
    sub-int/2addr v1, v0

    .line 84
    add-int/lit8 p1, p1, -0x1

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e0(I)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    sub-int/2addr v1, p1

    .line 91
    div-int/lit8 v1, v1, 0x2

    .line 92
    .line 93
    add-int/2addr p2, v1

    .line 94
    goto :goto_2

    .line 95
    :cond_6
    sub-int/2addr v2, v0

    .line 96
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 97
    .line 98
    sub-int/2addr v2, p1

    .line 99
    div-int/lit8 v2, v2, 0x2

    .line 100
    .line 101
    add-int/2addr p2, v2

    .line 102
    :cond_7
    :goto_2
    return p2
.end method

.method public final j0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b4:Z

    .line 3
    .line 4
    return-void
.end method

.method public k0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 2
    .line 3
    return v0
.end method

.method public l0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V3:Z

    .line 2
    .line 3
    return v0
.end method

.method public layoutChildren()V
    .locals 4

    .line 1
    :try_start_0
    invoke-super {p0}, Landroid/widget/ListView;->layoutChildren()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->isLayoutRequested()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e:Z

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m0()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual {v0, v3, v3, v1, v2}, Landroid/view/View;->layout(IIII)V

    .line 35
    .line 36
    .line 37
    iput-boolean v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    :catch_0
    :cond_1
    return-void
.end method

.method public final m0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->n0(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x:I

    .line 15
    .line 16
    div-int/lit8 v0, v0, 0x2

    .line 17
    .line 18
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y:I

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final n0(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/widget/AbsListView$LayoutParams;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    const/4 v2, -0x2

    .line 11
    invoke-direct {v0, v1, v2}, Landroid/widget/AbsListView$LayoutParams;-><init>(II)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->z:I

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/widget/AbsListView;->getListPaddingLeft()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, Landroid/widget/AbsListView;->getListPaddingRight()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    add-int/2addr v2, v3

    .line 28
    iget v3, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 29
    .line 30
    invoke-static {v1, v2, v3}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 35
    .line 36
    if-lez v0, :cond_1

    .line 37
    .line 38
    const/high16 v2, 0x40000000    # 2.0f

    .line 39
    .line 40
    invoke-static {v0, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v0, 0x0

    .line 46
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    :goto_0
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->measure(II)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public o0(II)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/widget/AbsListView;->getCheckedItemPositions()Landroid/util/SparseBooleanArray;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ge p2, p1, :cond_0

    .line 6
    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v2, p1

    .line 11
    move v1, p2

    .line 12
    :goto_0
    const/4 v3, 0x1

    .line 13
    add-int/2addr v1, v3

    .line 14
    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->size()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    new-array v4, v4, [I

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->size()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    new-array v5, v5, [I

    .line 25
    .line 26
    invoke-static {v0, v2, v1, v4, v5}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->P(Landroid/util/SparseBooleanArray;II[I[I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v6, 0x0

    .line 31
    if-ne v0, v3, :cond_1

    .line 32
    .line 33
    aget v7, v4, v6

    .line 34
    .line 35
    aget v8, v5, v6

    .line 36
    .line 37
    if-ne v7, v8, :cond_1

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    if-ge p1, p2, :cond_2

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    :goto_1
    if-eq p1, v0, :cond_3

    .line 44
    .line 45
    aget p2, v4, p1

    .line 46
    .line 47
    const/4 v7, -0x1

    .line 48
    invoke-static {p2, v7, v2, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v0(IIII)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    invoke-virtual {p0, p2, v3}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 53
    .line 54
    .line 55
    aget p2, v5, p1

    .line 56
    .line 57
    invoke-static {p2, v7, v2, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v0(IIII)I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    invoke-virtual {p0, p2, v6}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 62
    .line 63
    .line 64
    add-int/lit8 p1, p1, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const/4 p1, 0x0

    .line 68
    :goto_2
    if-eq p1, v0, :cond_3

    .line 69
    .line 70
    aget p2, v4, p1

    .line 71
    .line 72
    invoke-virtual {p0, p2, v6}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 73
    .line 74
    .line 75
    aget p2, v5, p1

    .line 76
    .line 77
    invoke-virtual {p0, p2, v3}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 p1, p1, 0x1

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ListView;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h2:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->p2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;->a()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/ListView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w0(Landroid/view/MotionEvent;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x1:Z

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    and-int/lit16 v1, v1, 0xff

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    iget v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x2:Z

    .line 29
    .line 30
    return v0

    .line 31
    :cond_1
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 32
    .line 33
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 34
    .line 35
    const/4 v3, 0x3

    .line 36
    const/4 v4, 0x0

    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    invoke-super {p0, p1}, Landroid/widget/ListView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_4

    .line 46
    .line 47
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->V3:Z

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_4
    const/4 p1, 0x0

    .line 52
    :goto_0
    if-eq v1, v0, :cond_6

    .line 53
    .line 54
    if-eq v1, v3, :cond_6

    .line 55
    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T1:I

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_5
    const/4 v2, 0x2

    .line 62
    iput v2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T1:I

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_6
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->W()V

    .line 66
    .line 67
    .line 68
    :goto_1
    if-eq v1, v0, :cond_7

    .line 69
    .line 70
    if-ne v1, v3, :cond_8

    .line 71
    .line 72
    :cond_7
    iput-boolean v4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 73
    .line 74
    :cond_8
    return p1
.end method

.method public onMeasure(II)V
    .locals 0

    .line 1
    :try_start_0
    invoke-super {p0, p1, p2}, Landroid/widget/ListView;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/View;->isLayoutRequested()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m0()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    const/4 p2, 0x1

    .line 21
    iput-boolean p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->e:Z

    .line 22
    .line 23
    :cond_1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->z:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :goto_2
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ListView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->F0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x2:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x2:Z

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-super {p0, p1}, Landroid/widget/ListView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x1:Z

    .line 19
    .line 20
    iput-boolean v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x1:Z

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->w0(Landroid/view/MotionEvent;)V

    .line 25
    .line 26
    .line 27
    :cond_2
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    const/4 v3, 0x1

    .line 31
    if-ne v0, v2, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q0(Landroid/view/MotionEvent;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    if-nez v0, :cond_4

    .line 38
    .line 39
    invoke-super {p0, p1}, Landroid/widget/ListView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    and-int/lit16 p1, p1, 0xff

    .line 51
    .line 52
    if-eq p1, v3, :cond_5

    .line 53
    .line 54
    const/4 v0, 0x3

    .line 55
    if-eq p1, v0, :cond_5

    .line 56
    .line 57
    if-eqz v1, :cond_6

    .line 58
    .line 59
    iput v3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T1:I

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->W()V

    .line 63
    .line 64
    .line 65
    :cond_6
    :goto_0
    move v3, v1

    .line 66
    :goto_1
    return v3
.end method

.method public p0(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->getInputAdapter()Landroid/widget/ListAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/widget/Adapter;->getCount()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    if-ge p1, v0, :cond_0

    .line 16
    .line 17
    if-ltz p2, :cond_0

    .line 18
    .line 19
    if-ge p2, v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 22
    .line 23
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;->b(II)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public q0(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    and-int/lit16 v0, v0, 0xff

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v0, v2, :cond_3

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-eq v0, v3, :cond_2

    .line 16
    .line 17
    const/4 p1, 0x3

    .line 18
    if-eq v0, p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 22
    .line 23
    if-ne p1, v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->S()V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->W()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    float-to-int v0, v0

    .line 37
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    float-to-int p1, p1

    .line 42
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->U(II)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 47
    .line 48
    if-ne p1, v1, :cond_4

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->A0(Z)Z

    .line 52
    .line 53
    .line 54
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->W()V

    .line 55
    .line 56
    .line 57
    :goto_0
    return v2
.end method

.method public final r0()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "mSrcPos="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, " mFirstExpPos="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, " mSecondExpPos="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "mobeta"

    .line 41
    .line 42
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q2:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/widget/ListView;->requestLayout()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public s0(I)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/widget/AbsListView;->getCheckedItemPositions()Landroid/util/SparseBooleanArray;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    new-array v1, v1, [I

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    new-array v2, v2, [I

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/util/SparseBooleanArray;->size()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x1

    .line 29
    sub-int/2addr v3, v4

    .line 30
    invoke-virtual {v0, v3}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    add-int/2addr v3, v4

    .line 35
    invoke-static {v0, p1, v3, v1, v2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->P(Landroid/util/SparseBooleanArray;II[I[I)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    :goto_0
    if-eq v6, v0, :cond_3

    .line 42
    .line 43
    aget v7, v1, v6

    .line 44
    .line 45
    const/4 v8, -0x1

    .line 46
    if-eq v7, p1, :cond_2

    .line 47
    .line 48
    aget v9, v2, v6

    .line 49
    .line 50
    if-ge v9, v7, :cond_1

    .line 51
    .line 52
    if-gt v9, p1, :cond_2

    .line 53
    .line 54
    :cond_1
    invoke-static {v7, v8, p1, v3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v0(IIII)I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    invoke-virtual {p0, v7, v4}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 59
    .line 60
    .line 61
    :cond_2
    aget v7, v2, v6

    .line 62
    .line 63
    invoke-static {v7, v8, p1, v3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v0(IIII)I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    invoke-virtual {p0, v7, v5}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v6, v6, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    return-void
.end method

.method public bridge synthetic setAdapter(Landroid/widget/Adapter;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/widget/ListAdapter;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public setAdapter(Landroid/widget/ListAdapter;)V
    .locals 1

    if-eqz p1, :cond_2

    .line 2
    new-instance v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;Landroid/widget/ListAdapter;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->f:Landroid/database/DataSetObserver;

    invoke-interface {p1, v0}, Landroid/widget/Adapter;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 4
    instance-of v0, p1, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    check-cast v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V

    .line 6
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;

    if-eqz v0, :cond_1

    .line 7
    move-object v0, p1

    check-cast v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;

    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;)V

    .line 8
    :cond_1
    instance-of v0, p1, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    if-eqz v0, :cond_3

    .line 9
    check-cast p1, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;

    .line 11
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$c;

    invoke-super {p0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public setDragEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDragListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;

    .line 2
    .line 3
    return-void
.end method

.method public setDragScrollProfile(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$e;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k0:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$e;

    .line 4
    .line 5
    :cond_0
    return-void
.end method

.method public setDragScrollStart(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->x0(FF)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setDragSortListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$d;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 2
    .line 3
    return-void
.end method

.method public setEnableDeleteItem(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 2
    .line 3
    check-cast v0, LR6/a;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LR6/a;->t(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setFloatAlpha(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h:F

    .line 2
    .line 3
    return-void
.end method

.method public setFloatViewManager(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 2
    .line 3
    return-void
.end method

.method public setMaxScrollSpeed(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T:F

    .line 2
    .line 3
    return-void
.end method

.method public setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->t:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 2
    .line 3
    return-void
.end method

.method public t0(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h3:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u0(IF)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public u0(IF)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    if-ne v0, v1, :cond_6

    .line 7
    .line 8
    :cond_0
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/2addr v0, p1

    .line 15
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 20
    .line 21
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    sub-int/2addr v0, v2

    .line 28
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    const/4 v0, 0x1

    .line 38
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 39
    .line 40
    iput p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q3:F

    .line 41
    .line 42
    iget-boolean p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 43
    .line 44
    if-eqz p2, :cond_4

    .line 45
    .line 46
    iget p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T1:I

    .line 47
    .line 48
    if-eq p2, v0, :cond_3

    .line 49
    .line 50
    const/4 v0, 0x2

    .line 51
    if-eq p2, v0, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I1:Landroid/view/MotionEvent;

    .line 55
    .line 56
    invoke-super {p0, p2}, Landroid/widget/ListView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I1:Landroid/view/MotionEvent;

    .line 61
    .line 62
    invoke-super {p0, p2}, Landroid/widget/ListView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 63
    .line 64
    .line 65
    :cond_4
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$n;

    .line 66
    .line 67
    if-eqz p2, :cond_5

    .line 68
    .line 69
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;->e()V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a0(I)V

    .line 74
    .line 75
    .line 76
    :cond_6
    :goto_1
    return-void
.end method

.method public final w0(Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit16 v0, v0, 0xff

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b1:I

    .line 10
    .line 11
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h1:I

    .line 12
    .line 13
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g1:I

    .line 14
    .line 15
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k1:I

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    float-to-int v1, v1

    .line 22
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b1:I

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    float-to-int v1, v1

    .line 29
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g1:I

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b1:I

    .line 34
    .line 35
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h1:I

    .line 36
    .line 37
    iput v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k1:I

    .line 38
    .line 39
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    float-to-int v0, v0

    .line 44
    iget v1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b1:I

    .line 45
    .line 46
    sub-int/2addr v0, v1

    .line 47
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->p:I

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    float-to-int p1, p1

    .line 54
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g1:I

    .line 55
    .line 56
    sub-int/2addr p1, v0

    .line 57
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q:I

    .line 58
    .line 59
    return-void
.end method

.method public x0(FF)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    cmpl-float v1, p2, v0

    .line 4
    .line 5
    if-lez v1, :cond_0

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->H:F

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->H:F

    .line 11
    .line 12
    :goto_0
    cmpl-float p2, p1, v0

    .line 13
    .line 14
    if-lez p2, :cond_1

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->E:F

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->E:F

    .line 20
    .line 21
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->F0()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public y0(IIII)Z
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C1:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;->b(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    if-nez v4, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    move-object v2, p0

    .line 19
    move v3, p1

    .line 20
    move v5, p2

    .line 21
    move v6, p3

    .line 22
    move v7, p4

    .line 23
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->z0(ILandroid/view/View;III)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_2
    :goto_0
    return v1
.end method

.method public z0(ILandroid/view/View;III)Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 2
    .line 3
    if-nez v0, :cond_7

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y1:Z

    .line 6
    .line 7
    if-eqz v0, :cond_7

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 10
    .line 11
    if-nez v0, :cond_7

    .line 12
    .line 13
    if-eqz p2, :cond_7

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->u:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    add-int/2addr p1, v0

    .line 39
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->j:I

    .line 40
    .line 41
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k:I

    .line 42
    .line 43
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 44
    .line 45
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->i:I

    .line 46
    .line 47
    const/4 p1, 0x4

    .line 48
    iput p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->v:I

    .line 49
    .line 50
    iput p3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->q1:I

    .line 51
    .line 52
    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->a:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m0()V

    .line 55
    .line 56
    .line 57
    iput p4, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->n:I

    .line 58
    .line 59
    iput p5, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->o:I

    .line 60
    .line 61
    iget p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->g1:I

    .line 62
    .line 63
    iput p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->p1:I

    .line 64
    .line 65
    iget-object p3, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b:Landroid/graphics/Point;

    .line 66
    .line 67
    iget v0, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->b1:I

    .line 68
    .line 69
    sub-int/2addr v0, p4

    .line 70
    iput v0, p3, Landroid/graphics/Point;->x:I

    .line 71
    .line 72
    sub-int/2addr p2, p5

    .line 73
    iput p2, p3, Landroid/graphics/Point;->y:I

    .line 74
    .line 75
    iget p2, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->m:I

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    sub-int/2addr p2, p3

    .line 82
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    if-eqz p2, :cond_2

    .line 87
    .line 88
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 89
    .line 90
    .line 91
    :cond_2
    iget-boolean p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->h2:Z

    .line 92
    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->p2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$h;->c()V

    .line 98
    .line 99
    .line 100
    :cond_3
    iget p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->T1:I

    .line 101
    .line 102
    if-eq p1, v1, :cond_5

    .line 103
    .line 104
    const/4 p2, 0x2

    .line 105
    if-eq p1, p2, :cond_4

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I1:Landroid/view/MotionEvent;

    .line 109
    .line 110
    invoke-super {p0, p1}, Landroid/widget/ListView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I1:Landroid/view/MotionEvent;

    .line 115
    .line 116
    invoke-super {p0, p1}, Landroid/widget/ListView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 117
    .line 118
    .line 119
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->requestLayout()V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->I2:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$m;

    .line 123
    .line 124
    if-eqz p1, :cond_6

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$p;->e()V

    .line 127
    .line 128
    .line 129
    :cond_6
    return v1

    .line 130
    :cond_7
    :goto_1
    const/4 p1, 0x0

    .line 131
    return p1
.end method
