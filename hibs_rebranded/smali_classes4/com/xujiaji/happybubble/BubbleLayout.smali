.class public Lcom/xujiaji/happybubble/BubbleLayout;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/xujiaji/happybubble/BubbleLayout$c;,
        Lcom/xujiaji/happybubble/BubbleLayout$b;
    }
.end annotation


# instance fields
.field public a:Landroid/graphics/Paint;

.field public b:Landroid/graphics/Path;

.field public c:Lcom/xujiaji/happybubble/BubbleLayout$b;

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:Lcom/xujiaji/happybubble/BubbleLayout$c;

.field public u:Landroid/graphics/Region;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/xujiaji/happybubble/BubbleLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/xujiaji/happybubble/BubbleLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    iput-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->u:Landroid/graphics/Region;

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 7
    sget-object v1, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout:[I

    invoke-virtual {p1, p2, v1, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/xujiaji/happybubble/BubbleLayout;->a(Landroid/content/res/TypedArray;)V

    .line 8
    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x5

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->a:Landroid/graphics/Paint;

    .line 9
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 10
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 11
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/BubbleLayout;->c()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)V
    .locals 3

    .line 1
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_lookAt:I

    .line 2
    .line 3
    sget-object v1, Lcom/xujiaji/happybubble/BubbleLayout$b;->e:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 4
    .line 5
    iget v1, v1, Lcom/xujiaji/happybubble/BubbleLayout$b;->a:I

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Lcom/xujiaji/happybubble/BubbleLayout$b;->a(I)Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 16
    .line 17
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_lookPosition:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->k:I

    .line 25
    .line 26
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_lookWidth:I

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const/high16 v2, 0x41880000    # 17.0f

    .line 33
    .line 34
    invoke-static {v1, v2}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 43
    .line 44
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_lookLength:I

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1, v2}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 59
    .line 60
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_shadowRadius:I

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const v2, 0x40533333    # 3.3f

    .line 67
    .line 68
    .line 69
    invoke-static {v1, v2}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->o:I

    .line 78
    .line 79
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_shadowX:I

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const/high16 v2, 0x3f800000    # 1.0f

    .line 86
    .line 87
    invoke-static {v1, v2}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->p:I

    .line 96
    .line 97
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_shadowY:I

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v1, v2}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->q:I

    .line 112
    .line 113
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_bubbleRadius:I

    .line 114
    .line 115
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    const/high16 v2, 0x40e00000    # 7.0f

    .line 120
    .line 121
    invoke-static {v1, v2}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->r:I

    .line 130
    .line 131
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_bubblePadding:I

    .line 132
    .line 133
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const/high16 v2, 0x41000000    # 8.0f

    .line 138
    .line 139
    invoke-static {v1, v2}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->d:I

    .line 148
    .line 149
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_shadowColor:I

    .line 150
    .line 151
    const v1, -0x777778

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->n:I

    .line 159
    .line 160
    sget v0, Lcom/xujiaji/happybubble/R$styleable;->BubbleLayout_bubbleColor:I

    .line 161
    .line 162
    const/4 v1, -0x1

    .line 163
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->s:I

    .line 168
    .line 169
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 170
    .line 171
    .line 172
    return-void
.end method

.method public final b()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->a:Landroid/graphics/Paint;

    .line 2
    .line 3
    new-instance v1, Landroid/graphics/CornerPathEffect;

    .line 4
    .line 5
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->r:I

    .line 6
    .line 7
    int-to-float v2, v2

    .line 8
    invoke-direct {v1, v2}, Landroid/graphics/CornerPathEffect;-><init>(F)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->a:Landroid/graphics/Paint;

    .line 15
    .line 16
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->o:I

    .line 17
    .line 18
    int-to-float v1, v1

    .line 19
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->p:I

    .line 20
    .line 21
    int-to-float v2, v2

    .line 22
    iget v3, p0, Lcom/xujiaji/happybubble/BubbleLayout;->q:I

    .line 23
    .line 24
    int-to-float v3, v3

    .line 25
    iget v4, p0, Lcom/xujiaji/happybubble/BubbleLayout;->n:I

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 28
    .line 29
    .line 30
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->d:I

    .line 31
    .line 32
    iget-object v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 33
    .line 34
    sget-object v2, Lcom/xujiaji/happybubble/BubbleLayout$b;->b:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    if-ne v1, v2, :cond_0

    .line 38
    .line 39
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v2, 0x0

    .line 43
    :goto_0
    add-int/2addr v2, v0

    .line 44
    iput v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 45
    .line 46
    sget-object v2, Lcom/xujiaji/happybubble/BubbleLayout$b;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 47
    .line 48
    if-ne v1, v2, :cond_1

    .line 49
    .line 50
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v2, 0x0

    .line 54
    :goto_1
    add-int/2addr v2, v0

    .line 55
    iput v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 56
    .line 57
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->e:I

    .line 58
    .line 59
    sub-int/2addr v2, v0

    .line 60
    sget-object v4, Lcom/xujiaji/happybubble/BubbleLayout$b;->d:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 61
    .line 62
    if-ne v1, v4, :cond_2

    .line 63
    .line 64
    iget v4, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    const/4 v4, 0x0

    .line 68
    :goto_2
    sub-int/2addr v2, v4

    .line 69
    iput v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 70
    .line 71
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->f:I

    .line 72
    .line 73
    sub-int/2addr v2, v0

    .line 74
    sget-object v0, Lcom/xujiaji/happybubble/BubbleLayout$b;->e:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 75
    .line 76
    if-ne v1, v0, :cond_3

    .line 77
    .line 78
    iget v3, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 79
    .line 80
    :cond_3
    sub-int/2addr v2, v3

    .line 81
    iput v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 82
    .line 83
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->a:Landroid/graphics/Paint;

    .line 84
    .line 85
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->s:I

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 93
    .line 94
    .line 95
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->k:I

    .line 96
    .line 97
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 98
    .line 99
    add-int v2, v0, v1

    .line 100
    .line 101
    iget v3, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 102
    .line 103
    if-le v2, v3, :cond_4

    .line 104
    .line 105
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 106
    .line 107
    sub-int/2addr v3, v2

    .line 108
    goto :goto_3

    .line 109
    :cond_4
    move v3, v0

    .line 110
    :goto_3
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->d:I

    .line 111
    .line 112
    if-le v3, v2, :cond_5

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_5
    move v3, v2

    .line 116
    :goto_4
    add-int/2addr v1, v0

    .line 117
    iget v4, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 118
    .line 119
    if-le v1, v4, :cond_6

    .line 120
    .line 121
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 122
    .line 123
    sub-int v0, v4, v0

    .line 124
    .line 125
    :cond_6
    if-le v0, v2, :cond_7

    .line 126
    .line 127
    move v2, v0

    .line 128
    :cond_7
    sget-object v0, Lcom/xujiaji/happybubble/BubbleLayout$a;->a:[I

    .line 129
    .line 130
    iget-object v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    aget v0, v0, v1

    .line 137
    .line 138
    const/4 v1, 0x1

    .line 139
    const/4 v4, 0x2

    .line 140
    if-eq v0, v1, :cond_b

    .line 141
    .line 142
    if-eq v0, v4, :cond_a

    .line 143
    .line 144
    const/4 v1, 0x3

    .line 145
    if-eq v0, v1, :cond_9

    .line 146
    .line 147
    const/4 v1, 0x4

    .line 148
    if-eq v0, v1, :cond_8

    .line 149
    .line 150
    goto/16 :goto_5

    .line 151
    .line 152
    :cond_8
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 153
    .line 154
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 155
    .line 156
    int-to-float v1, v1

    .line 157
    int-to-float v2, v3

    .line 158
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 162
    .line 163
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 164
    .line 165
    int-to-float v1, v1

    .line 166
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 167
    .line 168
    div-int/2addr v2, v4

    .line 169
    int-to-float v2, v2

    .line 170
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 171
    .line 172
    .line 173
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 174
    .line 175
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 176
    .line 177
    neg-int v1, v1

    .line 178
    int-to-float v1, v1

    .line 179
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 180
    .line 181
    div-int/2addr v2, v4

    .line 182
    int-to-float v2, v2

    .line 183
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 184
    .line 185
    .line 186
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 187
    .line 188
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 189
    .line 190
    int-to-float v1, v1

    .line 191
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 192
    .line 193
    int-to-float v2, v2

    .line 194
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 198
    .line 199
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 200
    .line 201
    int-to-float v1, v1

    .line 202
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 203
    .line 204
    int-to-float v2, v2

    .line 205
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 209
    .line 210
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 211
    .line 212
    int-to-float v1, v1

    .line 213
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 214
    .line 215
    int-to-float v2, v2

    .line 216
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 217
    .line 218
    .line 219
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 220
    .line 221
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 222
    .line 223
    int-to-float v1, v1

    .line 224
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 225
    .line 226
    int-to-float v2, v2

    .line 227
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 228
    .line 229
    .line 230
    goto/16 :goto_5

    .line 231
    .line 232
    :cond_9
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 233
    .line 234
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 235
    .line 236
    int-to-float v1, v1

    .line 237
    int-to-float v2, v3

    .line 238
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 239
    .line 240
    .line 241
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 242
    .line 243
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 244
    .line 245
    neg-int v1, v1

    .line 246
    int-to-float v1, v1

    .line 247
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 248
    .line 249
    div-int/2addr v2, v4

    .line 250
    int-to-float v2, v2

    .line 251
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 252
    .line 253
    .line 254
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 255
    .line 256
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 257
    .line 258
    int-to-float v1, v1

    .line 259
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 260
    .line 261
    div-int/2addr v2, v4

    .line 262
    int-to-float v2, v2

    .line 263
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 264
    .line 265
    .line 266
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 267
    .line 268
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 269
    .line 270
    int-to-float v1, v1

    .line 271
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 272
    .line 273
    int-to-float v2, v2

    .line 274
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 275
    .line 276
    .line 277
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 278
    .line 279
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 280
    .line 281
    int-to-float v1, v1

    .line 282
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 283
    .line 284
    int-to-float v2, v2

    .line 285
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 286
    .line 287
    .line 288
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 289
    .line 290
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 291
    .line 292
    int-to-float v1, v1

    .line 293
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 294
    .line 295
    int-to-float v2, v2

    .line 296
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 297
    .line 298
    .line 299
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 300
    .line 301
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 302
    .line 303
    int-to-float v1, v1

    .line 304
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 305
    .line 306
    int-to-float v2, v2

    .line 307
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 308
    .line 309
    .line 310
    goto/16 :goto_5

    .line 311
    .line 312
    :cond_a
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 313
    .line 314
    int-to-float v1, v2

    .line 315
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 316
    .line 317
    int-to-float v2, v2

    .line 318
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 319
    .line 320
    .line 321
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 322
    .line 323
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 324
    .line 325
    div-int/2addr v1, v4

    .line 326
    int-to-float v1, v1

    .line 327
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 328
    .line 329
    neg-int v2, v2

    .line 330
    int-to-float v2, v2

    .line 331
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 332
    .line 333
    .line 334
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 335
    .line 336
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 337
    .line 338
    div-int/2addr v1, v4

    .line 339
    int-to-float v1, v1

    .line 340
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 341
    .line 342
    int-to-float v2, v2

    .line 343
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 344
    .line 345
    .line 346
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 347
    .line 348
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 349
    .line 350
    int-to-float v1, v1

    .line 351
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 352
    .line 353
    int-to-float v2, v2

    .line 354
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 355
    .line 356
    .line 357
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 358
    .line 359
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 360
    .line 361
    int-to-float v1, v1

    .line 362
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 363
    .line 364
    int-to-float v2, v2

    .line 365
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 366
    .line 367
    .line 368
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 369
    .line 370
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 371
    .line 372
    int-to-float v1, v1

    .line 373
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 374
    .line 375
    int-to-float v2, v2

    .line 376
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 377
    .line 378
    .line 379
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 380
    .line 381
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 382
    .line 383
    int-to-float v1, v1

    .line 384
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 385
    .line 386
    int-to-float v2, v2

    .line 387
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 388
    .line 389
    .line 390
    goto :goto_5

    .line 391
    :cond_b
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 392
    .line 393
    int-to-float v1, v2

    .line 394
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 395
    .line 396
    int-to-float v2, v2

    .line 397
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 398
    .line 399
    .line 400
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 401
    .line 402
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 403
    .line 404
    div-int/2addr v1, v4

    .line 405
    int-to-float v1, v1

    .line 406
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 407
    .line 408
    int-to-float v2, v2

    .line 409
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 410
    .line 411
    .line 412
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 413
    .line 414
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 415
    .line 416
    div-int/2addr v1, v4

    .line 417
    int-to-float v1, v1

    .line 418
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 419
    .line 420
    neg-int v2, v2

    .line 421
    int-to-float v2, v2

    .line 422
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 423
    .line 424
    .line 425
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 426
    .line 427
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 428
    .line 429
    int-to-float v1, v1

    .line 430
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 431
    .line 432
    int-to-float v2, v2

    .line 433
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 434
    .line 435
    .line 436
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 437
    .line 438
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 439
    .line 440
    int-to-float v1, v1

    .line 441
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 442
    .line 443
    int-to-float v2, v2

    .line 444
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 445
    .line 446
    .line 447
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 448
    .line 449
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 450
    .line 451
    int-to-float v1, v1

    .line 452
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 453
    .line 454
    int-to-float v2, v2

    .line 455
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 456
    .line 457
    .line 458
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 459
    .line 460
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 461
    .line 462
    int-to-float v1, v1

    .line 463
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 464
    .line 465
    int-to-float v2, v2

    .line 466
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 467
    .line 468
    .line 469
    :goto_5
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 470
    .line 471
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 472
    .line 473
    .line 474
    return-void
.end method

.method public c()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->d:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    mul-int/lit8 v0, v0, 0x2

    .line 5
    .line 6
    sget-object v2, Lcom/xujiaji/happybubble/BubbleLayout$a;->a:[I

    .line 7
    .line 8
    iget-object v3, p0, Lcom/xujiaji/happybubble/BubbleLayout;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    aget v2, v2, v3

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-eq v2, v3, :cond_3

    .line 18
    .line 19
    if-eq v2, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq v2, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    if-eq v2, v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 29
    .line 30
    add-int/2addr v1, v0

    .line 31
    invoke-virtual {p0, v0, v0, v1, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 36
    .line 37
    add-int/2addr v1, v0

    .line 38
    invoke-virtual {p0, v1, v0, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 43
    .line 44
    add-int/2addr v1, v0

    .line 45
    invoke-virtual {p0, v0, v1, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    iget v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 50
    .line 51
    add-int/2addr v1, v0

    .line 52
    invoke-virtual {p0, v0, v0, v0, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method public getBubbleColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->s:I

    .line 2
    .line 3
    return v0
.end method

.method public getBubbleRadius()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public getLook()Lcom/xujiaji/happybubble/BubbleLayout$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLookLength()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public getLookPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public getLookWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public getPaint()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->a:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Landroid/graphics/Path;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShadowColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->n:I

    .line 2
    .line 3
    return v0
.end method

.method public getShadowRadius()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->o:I

    .line 2
    .line 3
    return v0
.end method

.method public getShadowX()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->p:I

    .line 2
    .line 3
    return v0
.end method

.method public getShadowY()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->q:I

    .line 2
    .line 3
    return v0
.end method

.method public invalidate()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/BubbleLayout;->b()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/widget/FrameLayout;->invalidate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->a:Landroid/graphics/Paint;

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/os/Bundle;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Landroid/os/Bundle;

    .line 6
    .line 7
    const-string v0, "mLookPosition"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->k:I

    .line 14
    .line 15
    const-string v0, "mLookWidth"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 22
    .line 23
    const-string v0, "mLookLength"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 30
    .line 31
    const-string v0, "mShadowColor"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->n:I

    .line 38
    .line 39
    const-string v0, "mShadowRadius"

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->o:I

    .line 46
    .line 47
    const-string v0, "mShadowX"

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->p:I

    .line 54
    .line 55
    const-string v0, "mShadowY"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->q:I

    .line 62
    .line 63
    const-string v0, "mBubbleRadius"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->r:I

    .line 70
    .line 71
    const-string v0, "mWidth"

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->e:I

    .line 78
    .line 79
    const-string v0, "mHeight"

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->f:I

    .line 86
    .line 87
    const-string v0, "mLeft"

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 94
    .line 95
    const-string v0, "mTop"

    .line 96
    .line 97
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 102
    .line 103
    const-string v0, "mRight"

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 110
    .line 111
    const-string v0, "mBottom"

    .line 112
    .line 113
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iput v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 118
    .line 119
    const-string v0, "instanceState"

    .line 120
    .line 121
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "instanceState"

    .line 7
    .line 8
    invoke-super {p0}, Landroid/widget/FrameLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "mLookPosition"

    .line 16
    .line 17
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->k:I

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const-string v1, "mLookWidth"

    .line 23
    .line 24
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    const-string v1, "mLookLength"

    .line 30
    .line 31
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    const-string v1, "mShadowColor"

    .line 37
    .line 38
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->n:I

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    const-string v1, "mShadowRadius"

    .line 44
    .line 45
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->o:I

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    const-string v1, "mShadowX"

    .line 51
    .line 52
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->p:I

    .line 53
    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    const-string v1, "mShadowY"

    .line 58
    .line 59
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->q:I

    .line 60
    .line 61
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    const-string v1, "mBubbleRadius"

    .line 65
    .line 66
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->r:I

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    const-string v1, "mWidth"

    .line 72
    .line 73
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->e:I

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    const-string v1, "mHeight"

    .line 79
    .line 80
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->f:I

    .line 81
    .line 82
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    const-string v1, "mLeft"

    .line 86
    .line 87
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->g:I

    .line 88
    .line 89
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 90
    .line 91
    .line 92
    const-string v1, "mTop"

    .line 93
    .line 94
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->h:I

    .line 95
    .line 96
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    const-string v1, "mRight"

    .line 100
    .line 101
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->i:I

    .line 102
    .line 103
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 104
    .line 105
    .line 106
    const-string v1, "mBottom"

    .line 107
    .line 108
    iget v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->j:I

    .line 109
    .line 110
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 111
    .line 112
    .line 113
    return-object v0
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->e:I

    .line 5
    .line 6
    iput p2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->f:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/BubbleLayout;->b()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/graphics/RectF;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v1, v0, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->u:Landroid/graphics/Region;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/xujiaji/happybubble/BubbleLayout;->b:Landroid/graphics/Path;

    .line 21
    .line 22
    new-instance v3, Landroid/graphics/Region;

    .line 23
    .line 24
    iget v4, v0, Landroid/graphics/RectF;->left:F

    .line 25
    .line 26
    float-to-int v4, v4

    .line 27
    iget v5, v0, Landroid/graphics/RectF;->top:F

    .line 28
    .line 29
    float-to-int v5, v5

    .line 30
    iget v6, v0, Landroid/graphics/RectF;->right:F

    .line 31
    .line 32
    float-to-int v6, v6

    .line 33
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 34
    .line 35
    float-to-int v0, v0

    .line 36
    invoke-direct {v3, v4, v5, v6, v0}, Landroid/graphics/Region;-><init>(IIII)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->u:Landroid/graphics/Region;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    float-to-int v1, v1

    .line 49
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    float-to-int v2, v2

    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Region;->contains(II)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_0

    .line 59
    .line 60
    iget-object v0, p0, Lcom/xujiaji/happybubble/BubbleLayout;->t:Lcom/xujiaji/happybubble/BubbleLayout$c;

    .line 61
    .line 62
    invoke-interface {v0}, Lcom/xujiaji/happybubble/BubbleLayout$c;->a()V

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    return p1
.end method

.method public postInvalidate()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/BubbleLayout;->b()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/widget/FrameLayout;->postInvalidate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setBubbleColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->s:I

    .line 2
    .line 3
    return-void
.end method

.method public setBubbleRadius(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public setLook(Lcom/xujiaji/happybubble/BubbleLayout$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 2
    .line 3
    return-void
.end method

.method public setLookLength(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->m:I

    .line 2
    .line 3
    return-void
.end method

.method public setLookPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public setLookWidth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->l:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnClickEdgeListener(Lcom/xujiaji/happybubble/BubbleLayout$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->t:Lcom/xujiaji/happybubble/BubbleLayout$c;

    .line 2
    .line 3
    return-void
.end method

.method public setShadowColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->n:I

    .line 2
    .line 3
    return-void
.end method

.method public setShadowRadius(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->o:I

    .line 2
    .line 3
    return-void
.end method

.method public setShadowX(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->p:I

    .line 2
    .line 3
    return-void
.end method

.method public setShadowY(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/BubbleLayout;->q:I

    .line 2
    .line 3
    return-void
.end method
