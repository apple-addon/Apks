.class public abstract Lcom/maxmpz/widget/base/В;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/rl;
.implements Lׅ/ol;
.implements Lׅ/i51;
.implements Lׅ/lw0;
.implements Lׅ/k61;
.implements Lׅ/tx;
.implements Lׅ/hm1;
.implements Lׅ/gz0;


# static fields
.field public static final g0:Lׅ/у;


# instance fields
.field public D:Z

.field public final E:I

.field public final F:I

.field public G:Z

.field public I:I

.field public J:Lׅ/yd;

.field public L:Lׅ/o51;

.field public M:I

.field public N:F

.field public Q:F

.field public R:Z

.field public S:Z

.field public T:Lׅ/r72;

.field public U:Z

.field public V:Lcom/maxmpz/widget/player/SleepTimerBehavior;

.field public W:Z

.field public a0:Z

.field public b0:Z

.field public c0:I

.field public d0:Z

.field public e0:I

.field public final f0:Lׅ/xd;

.field public t:Lׅ/lg;

.field public final u:I

.field public final v:Landroid/graphics/drawable/Drawable;

.field public w:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/у;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lׅ/у;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/maxmpz/widget/base/В;->g0:Lׅ/у;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/m91;->X:[I

    .line 5
    .line 6
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x2

    .line 11
    const/16 p3, 0x96

    .line 12
    .line 13
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    iput p2, p0, Lcom/maxmpz/widget/base/В;->u:I

    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    const/4 p3, 0x0

    .line 21
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    .line 27
    move-result-object p4

    .line 28
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    if-eq v0, p4, :cond_9

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v1, p0, Lcom/maxmpz/widget/base/В;->t:Lׅ/lg;

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1, p2, p2}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {v0, p3, p3}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 48
    .line 49
    .line 50
    :cond_1
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iput-object p4, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    if-eqz p4, :cond_8

    .line 60
    .line 61
    instance-of v0, p4, Landroid/graphics/drawable/RippleDrawable;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    move-object v0, p4

    .line 66
    check-cast v0, Landroid/graphics/drawable/RippleDrawable;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->В(Landroid/graphics/drawable/RippleDrawable;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    invoke-virtual {p4, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p4, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_6

    .line 95
    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_5

    .line 101
    .line 102
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    goto :goto_0

    .line 110
    :cond_5
    const/4 v0, 0x0

    .line 111
    :goto_0
    invoke-virtual {p4, v0, p3}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 112
    .line 113
    .line 114
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    if-nez p4, :cond_7

    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 121
    .line 122
    .line 123
    move-result-object p4

    .line 124
    sget-object v0, Landroid/view/ViewOutlineProvider;->BACKGROUND:Landroid/view/ViewOutlineProvider;

    .line 125
    .line 126
    if-ne p4, v0, :cond_7

    .line 127
    .line 128
    sget-object p4, Lcom/maxmpz/widget/base/В;->g0:Lׅ/у;

    .line 129
    .line 130
    invoke-virtual {p0, p4}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 131
    .line 132
    .line 133
    :cond_7
    invoke-virtual {p0, p3}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 134
    .line 135
    .line 136
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 137
    .line 138
    .line 139
    :cond_9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 140
    .line 141
    .line 142
    const p1, 0x7f0d013e

    .line 143
    .line 144
    .line 145
    iput p1, p0, Lcom/maxmpz/widget/base/В;->E:I

    .line 146
    .line 147
    const p1, 0x7f0d013d

    .line 148
    .line 149
    .line 150
    iput p1, p0, Lcom/maxmpz/widget/base/В;->F:I

    .line 151
    .line 152
    iput p3, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 153
    .line 154
    const/4 p1, -0x1

    .line 155
    iput p1, p0, Lcom/maxmpz/widget/base/В;->M:I

    .line 156
    .line 157
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/В;->U:Z

    .line 158
    .line 159
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/В;->W:Z

    .line 160
    .line 161
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/В;->a0:Z

    .line 162
    .line 163
    const/16 p1, 0x32

    .line 164
    .line 165
    iput p1, p0, Lcom/maxmpz/widget/base/В;->c0:I

    .line 166
    .line 167
    new-instance p1, Lׅ/xd;

    .line 168
    .line 169
    invoke-direct {p1, p0, p3}, Lׅ/xd;-><init>(Landroid/view/ViewGroup;I)V

    .line 170
    .line 171
    .line 172
    iput-object p1, p0, Lcom/maxmpz/widget/base/В;->f0:Lׅ/xd;

    .line 173
    .line 174
    return-void
.end method


# virtual methods
.method public abstract A1()V
.end method

.method public final B1(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    int-to-float v1, v1

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final C1(ZIIII)V
    .locals 8

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/base/FastLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object v0, p1, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iget v1, p1, Lcom/maxmpz/widget/base/В;->w:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget v3, p1, Lcom/maxmpz/widget/base/В;->z:I

    .line 15
    .line 16
    if-eqz v3, :cond_2

    .line 17
    .line 18
    if-ne v1, p2, :cond_0

    .line 19
    .line 20
    if-eq v3, p4, :cond_2

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    iget-boolean v1, p1, Lcom/maxmpz/widget/base/В;->D:Z

    .line 35
    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    iget v1, p1, Lcom/maxmpz/widget/base/В;->w:I

    .line 39
    .line 40
    sub-int v1, p2, v1

    .line 41
    .line 42
    iget-object v3, p1, Lcom/maxmpz/widget/base/В;->t:Lׅ/lg;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {v3}, Lׅ/e5;->B()Lׅ/e5;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance v3, Lׅ/lg;

    .line 51
    .line 52
    invoke-direct {v3, p0}, Lׅ/lg;-><init>(Lcom/maxmpz/widget/base/В;)V

    .line 53
    .line 54
    .line 55
    iput-object v3, p1, Lcom/maxmpz/widget/base/В;->t:Lׅ/lg;

    .line 56
    .line 57
    :goto_0
    iget v4, p1, Lcom/maxmpz/widget/base/В;->z:I

    .line 58
    .line 59
    iget v5, p1, Lcom/maxmpz/widget/base/В;->w:I

    .line 60
    .line 61
    sub-int/2addr v4, v5

    .line 62
    sub-int/2addr v4, v1

    .line 63
    sub-int v5, p4, p2

    .line 64
    .line 65
    sub-int v6, v5, v4

    .line 66
    .line 67
    int-to-float v7, v1

    .line 68
    iput v7, v3, Lׅ/lg;->P:F

    .line 69
    .line 70
    int-to-float v6, v6

    .line 71
    iput v6, v3, Lׅ/lg;->р:F

    .line 72
    .line 73
    int-to-float v5, v5

    .line 74
    iput v5, v3, Lׅ/lg;->p:F

    .line 75
    .line 76
    sub-int/2addr p5, p3

    .line 77
    iput p5, v3, Lׅ/lg;->О:I

    .line 78
    .line 79
    neg-int p3, v1

    .line 80
    invoke-virtual {v0, p3, v2, v4, p5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 81
    .line 82
    .line 83
    iget p3, p1, Lcom/maxmpz/widget/base/В;->u:I

    .line 84
    .line 85
    int-to-long v0, p3

    .line 86
    invoke-virtual {v3, v0, v1}, Lׅ/e5;->X(J)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    sub-int v1, p4, p2

    .line 91
    .line 92
    sub-int/2addr p5, p3

    .line 93
    invoke-virtual {v0, v2, v2, v1, p5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 94
    .line 95
    .line 96
    :goto_1
    iget-boolean p3, p1, Lcom/maxmpz/widget/base/В;->D:Z

    .line 97
    .line 98
    if-nez p3, :cond_3

    .line 99
    .line 100
    iput p2, p1, Lcom/maxmpz/widget/base/В;->w:I

    .line 101
    .line 102
    iput p4, p1, Lcom/maxmpz/widget/base/В;->z:I

    .line 103
    .line 104
    :cond_3
    return-void
.end method

.method public final D0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/В;->d0:Z

    .line 2
    .line 3
    return-void
.end method

.method public D1(Landroid/view/View;Lׅ/yd;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/maxmpz/widget/base/В;->I1(Landroid/view/View;Lׅ/yd;Z)Z

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public E1()V
    .locals 0

    .line 1
    return-void
.end method

.method public F1()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract G1(Landroid/view/View;Ljava/lang/Object;)V
.end method

.method public final H1(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    if-eqz v0, :cond_5

    .line 11
    .line 12
    instance-of v1, v0, Landroid/graphics/drawable/LevelListDrawable;

    .line 13
    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Landroid/graphics/drawable/LevelListDrawable;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget v2, p0, Lcom/maxmpz/widget/base/В;->N:F

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget v2, p0, Lcom/maxmpz/widget/base/В;->Q:F

    .line 25
    .line 26
    :goto_1
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 27
    .line 28
    mul-float v2, v2, v3

    .line 29
    .line 30
    float-to-int v2, v2

    .line 31
    invoke-static {v2}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x1

    .line 36
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/DrawableContainer;->setEnterFadeDuration(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/DrawableContainer;->setExitFadeDuration(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/DrawableContainer;->setEnterFadeDuration(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/DrawableContainer;->setExitFadeDuration(I)V

    .line 53
    .line 54
    .line 55
    :cond_3
    :goto_2
    if-eqz p1, :cond_4

    .line 56
    .line 57
    const/16 p1, 0x10

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    const/4 p1, 0x0

    .line 61
    :goto_3
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 62
    .line 63
    .line 64
    :cond_5
    return-void
.end method

.method public final I0(Lׅ/nm1;IZ)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/В;->D:Z

    .line 3
    .line 4
    return-void
.end method

.method public I1(Landroid/view/View;Lׅ/yd;Z)Z
    .locals 4

    .line 1
    iget p3, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p3, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p3, p0, Lcom/maxmpz/widget/base/В;->J:Lׅ/yd;

    .line 8
    .line 9
    if-eq p2, p3, :cond_1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    if-eq p1, p0, :cond_2

    .line 13
    .line 14
    :goto_0
    return v0

    .line 15
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->A1()V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Lׅ/j72;->х(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    check-cast p3, Landroid/view/ViewGroup;

    .line 26
    .line 27
    invoke-virtual {p3, p1}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    iget p3, p2, Lׅ/yd;->А:I

    .line 31
    .line 32
    iget-object v1, p2, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-lt p3, v1, :cond_3

    .line 39
    .line 40
    const/4 p3, -0x1

    .line 41
    :cond_3
    iget-object v1, p2, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 42
    .line 43
    iget-object v2, p2, Lׅ/yd;->A:Landroid/view/ViewGroup$LayoutParams;

    .line 44
    .line 45
    invoke-virtual {v1, p1, p3, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 46
    .line 47
    .line 48
    iput v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 49
    .line 50
    const/4 p3, 0x1

    .line 51
    invoke-virtual {p0, p3}, Landroid/view/View;->setLongClickable(Z)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, Lׅ/j72;->A(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p2, Lׅ/yd;->B:Lׅ/mm1;

    .line 58
    .line 59
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/В;->W:Z

    .line 60
    .line 61
    if-eqz v1, :cond_4

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    iget-boolean v1, p2, Lׅ/yd;->Х:Z

    .line 66
    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    move-object v1, p1

    .line 70
    check-cast v1, Lׅ/rm1;

    .line 71
    .line 72
    iget v2, v1, Lׅ/rm1;->f:I

    .line 73
    .line 74
    if-lez v2, :cond_4

    .line 75
    .line 76
    sub-int/2addr v2, p3

    .line 77
    iput v2, v1, Lׅ/rm1;->f:I

    .line 78
    .line 79
    if-nez v2, :cond_4

    .line 80
    .line 81
    iget-boolean v2, v1, Lׅ/rm1;->g:Z

    .line 82
    .line 83
    if-eqz v2, :cond_4

    .line 84
    .line 85
    iget-object v2, v1, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 86
    .line 87
    invoke-virtual {v2}, Landroid/view/View;->requestLayout()V

    .line 88
    .line 89
    .line 90
    iput-boolean v0, v1, Lׅ/rm1;->g:Z

    .line 91
    .line 92
    :cond_4
    iget v1, p2, Lׅ/yd;->х:I

    .line 93
    .line 94
    if-eqz p1, :cond_5

    .line 95
    .line 96
    check-cast p1, Lׅ/rm1;

    .line 97
    .line 98
    iget v2, p1, Lׅ/rm1;->X:I

    .line 99
    .line 100
    if-eq v2, v1, :cond_5

    .line 101
    .line 102
    iget-object v1, p2, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    invoke-virtual {p1, v1, v2, p3, v3}, Lׅ/rm1;->g(Landroid/view/ViewGroup;IZLׅ/bx;)Z

    .line 106
    .line 107
    .line 108
    :cond_5
    invoke-virtual {p0, v0}, Landroid/view/View;->setPressed(Z)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p2, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 112
    .line 113
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p2, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 117
    .line 118
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 119
    .line 120
    .line 121
    return p3
.end method

.method public J0(Landroid/view/View;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->V:Lcom/maxmpz/widget/player/SleepTimerBehavior;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/player/SleepTimerBehavior;->J0(Landroid/view/View;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    if-eq v0, v2, :cond_2

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-ne v0, v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    throw p1

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    :cond_2
    :goto_0
    if-eqz v1, :cond_3

    .line 23
    .line 24
    return v0

    .line 25
    :cond_3
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    if-ne v0, v1, :cond_6

    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->U:Z

    .line 31
    .line 32
    if-eqz v0, :cond_5

    .line 33
    .line 34
    instance-of v0, p1, Lׅ/zd;

    .line 35
    .line 36
    if-eqz v0, :cond_4

    .line 37
    .line 38
    check-cast p1, Lׅ/zd;

    .line 39
    .line 40
    check-cast p1, Lcom/maxmpz/widget/player/DSPCheckBox;

    .line 41
    .line 42
    iget-boolean p1, p1, Lcom/maxmpz/widget/player/DSPCheckBox;->Q0:Z

    .line 43
    .line 44
    if-nez p1, :cond_5

    .line 45
    .line 46
    :cond_4
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->v1()V

    .line 47
    .line 48
    .line 49
    :cond_5
    const/4 p1, 0x2

    .line 50
    return p1

    .line 51
    :cond_6
    return v1
.end method

.method public final K()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/В;->e0:I

    .line 2
    .line 3
    return v0
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/В;->D:Z

    .line 3
    .line 4
    iget-object p2, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    invoke-virtual {p2, p1, p1, p3, p4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 17
    .line 18
    .line 19
    iput p1, p0, Lcom/maxmpz/widget/base/В;->w:I

    .line 20
    .line 21
    iput p1, p0, Lcom/maxmpz/widget/base/В;->z:I

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final U0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final W0(Lׅ/nm1;F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Y()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final jumpDrawablesToCurrentState()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final k0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/base/В;->e0:I

    .line 2
    .line 3
    return-void
.end method

.method public l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->t:Lׅ/lg;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1, v1}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/В;->B1(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/gn1;->b(Landroid/graphics/Canvas;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onFinishTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 6
    .line 7
    return-void
.end method

.method public final onGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/gn1;->A:Lׅ/m0;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lׅ/m0;->В(Landroid/view/MotionEvent;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/gn1;->y(Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 10

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/maxmpz/widget/base/В;->C1(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object v1, p0

    .line 5
    iget-object v0, v1, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v8, -0x1

    .line 10
    const/4 v9, -0x1

    .line 11
    const/4 v6, -0x1

    .line 12
    const/4 v7, -0x1

    .line 13
    move v2, p2

    .line 14
    move v3, p3

    .line 15
    move v4, p4

    .line 16
    move v5, p5

    .line 17
    invoke-virtual/range {v0 .. v9}, Lׅ/gn1;->onLayoutChange(Landroid/view/View;IIIIIIII)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz p3, :cond_1

    .line 7
    .line 8
    iget-object p4, p0, Lcom/maxmpz/widget/base/В;->t:Lׅ/lg;

    .line 9
    .line 10
    if-eqz p4, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p4, v0, v0}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 p4, 0x0

    .line 17
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public onStartTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onStartTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 6
    .line 7
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0, p1}, Lׅ/gn1;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public performClick()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->d0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->y1()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->w1()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->performClick()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public final performLongClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/В;->d0:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->z1()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-static {p0, v0}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->w1()V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    :cond_0
    return v0
.end method

.method public final requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3}, Lׅ/gn1;->d(Landroid/view/View;Landroid/graphics/Rect;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/base/FastLayout;->requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final setVisibility(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setVisibility(I)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/widget/base/В;->t:Lׅ/lg;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p1, v0, v0}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public u1(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public v1()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->J:Lׅ/yd;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->x1()Lׅ/o51;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {v0, v1}, Lׅ/o51;->B(Z)V

    .line 19
    .line 20
    .line 21
    :cond_2
    :goto_0
    return-void
.end method

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public final w1()V
    .locals 13

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :goto_0
    move-object v2, p0

    .line 6
    goto/16 :goto_3

    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/view/ViewGroup;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->x1()Lׅ/o51;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_3
    invoke-virtual {v1}, Lׅ/o51;->В()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_4

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_4
    iget-object v2, v1, Lׅ/o51;->X:Lcom/maxmpz/widget/base/MenuPlaceholderLayout;

    .line 39
    .line 40
    iget-object v2, v2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 41
    .line 42
    iget v2, v2, Lׅ/rm1;->X:I

    .line 43
    .line 44
    if-eqz v2, :cond_5

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_5
    new-instance v10, Lׅ/yd;

    .line 48
    .line 49
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v10, p0, Lcom/maxmpz/widget/base/В;->J:Lׅ/yd;

    .line 53
    .line 54
    iput-object v0, v10, Lׅ/yd;->В:Landroid/view/ViewGroup;

    .line 55
    .line 56
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iput v2, v10, Lׅ/yd;->А:I

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iput-object v2, v10, Lׅ/yd;->A:Landroid/view/ViewGroup$LayoutParams;

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    iput-boolean v2, v10, Lׅ/yd;->Х:Z

    .line 70
    .line 71
    invoke-static {p0}, Lׅ/yn1;->у(Landroid/view/ViewGroup;)Lׅ/mm1;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    iput-object v3, v10, Lׅ/yd;->B:Lׅ/mm1;

    .line 76
    .line 77
    const/4 v12, 0x1

    .line 78
    if-eqz v3, :cond_8

    .line 79
    .line 80
    check-cast v3, Lׅ/rm1;

    .line 81
    .line 82
    iget v4, v3, Lׅ/rm1;->X:I

    .line 83
    .line 84
    iput v4, v10, Lׅ/yd;->х:I

    .line 85
    .line 86
    iget-boolean v4, p0, Lcom/maxmpz/widget/base/В;->W:Z

    .line 87
    .line 88
    if-eqz v4, :cond_8

    .line 89
    .line 90
    iget-object v4, v3, Lׅ/rm1;->P:Landroid/view/ViewGroup;

    .line 91
    .line 92
    if-eq v4, v0, :cond_7

    .line 93
    .line 94
    const-class v0, Lׅ/cm1;

    .line 95
    .line 96
    invoke-static {p0, v0, v4}, Lcom/maxmpz/utils/AUtils;->O(Landroid/view/View;Ljava/lang/Class;Landroid/view/ViewGroup;)Landroid/view/ViewGroup;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    const/4 v0, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_6
    const/4 v0, 0x0

    .line 105
    :goto_1
    iput-boolean v0, v10, Lׅ/yd;->Х:Z

    .line 106
    .line 107
    :cond_7
    iget-boolean v0, v10, Lׅ/yd;->Х:Z

    .line 108
    .line 109
    if-nez v0, :cond_8

    .line 110
    .line 111
    iget v0, v3, Lׅ/rm1;->f:I

    .line 112
    .line 113
    add-int/2addr v0, v12

    .line 114
    iput v0, v3, Lׅ/rm1;->f:I

    .line 115
    .line 116
    :cond_8
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->G:Z

    .line 117
    .line 118
    if-eqz v0, :cond_9

    .line 119
    .line 120
    const v2, 0x7f0d03b7

    .line 121
    .line 122
    .line 123
    const v5, 0x7f0d03b7

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_9
    const/4 v5, 0x0

    .line 128
    :goto_2
    iget-boolean v7, p0, Lcom/maxmpz/widget/base/В;->a0:Z

    .line 129
    .line 130
    iget v8, p0, Lcom/maxmpz/widget/base/В;->N:F

    .line 131
    .line 132
    iget v9, p0, Lcom/maxmpz/widget/base/В;->Q:F

    .line 133
    .line 134
    iget-object v11, p0, Lcom/maxmpz/widget/base/В;->f0:Lׅ/xd;

    .line 135
    .line 136
    iget v3, p0, Lcom/maxmpz/widget/base/В;->E:I

    .line 137
    .line 138
    iget v4, p0, Lcom/maxmpz/widget/base/В;->F:I

    .line 139
    .line 140
    const/4 v6, 0x1

    .line 141
    move-object v2, p0

    .line 142
    invoke-virtual/range {v1 .. v11}, Lׅ/o51;->А(Landroid/view/View;IIIZZFFLjava/lang/Object;Lׅ/xd;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_a

    .line 147
    .line 148
    :goto_3
    return-void

    .line 149
    :cond_a
    invoke-virtual {p0, p0, v10, v12}, Lcom/maxmpz/widget/base/В;->I1(Landroid/view/View;Lׅ/yd;Z)Z

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final x1()Lׅ/o51;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->L:Lׅ/o51;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/widget/base/В;->M:I

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v1, p0, Lcom/maxmpz/widget/base/В;->M:I

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v1, v0, Lׅ/n51;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    check-cast v0, Lׅ/n51;

    .line 25
    .line 26
    check-cast v0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/maxmpz/widget/base/MenuPlaceholderLayout;->v:Lׅ/o51;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/maxmpz/widget/base/В;->L:Lׅ/o51;

    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->L:Lׅ/o51;

    .line 33
    .line 34
    return-object v0
.end method

.method public abstract y1()Z
.end method

.method public abstract z1()Z
.end method

.method public final А(Lׅ/l61;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lׅ/gn1;->А(Lׅ/l61;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final В(FFZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget p1, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 8
    .line 9
    const/4 p3, 0x1

    .line 10
    if-ne p1, p3, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p3, 0x0

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, p3, p2, v0}, Lׅ/gn1;->у(FFI)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final К(I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/В;->H1(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final О(I)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 3
    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->S:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setOverScrollMode(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, p1}, Landroid/view/View;->scrollTo(II)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/gn1;->C()V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, Lcom/maxmpz/widget/base/В;->T:Lׅ/r72;

    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/В;->H1(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
