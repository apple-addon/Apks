.class public final Lcom/maxmpz/widget/base/ScrollingBehavior;
.super Lׅ/gn1;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final a:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    move-object v0, p5

    .line 7
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->isHorizontalScrollBarEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    new-instance v2, Lׅ/z12;

    .line 14
    .line 15
    new-instance v3, Lׅ/fc;

    .line 16
    .line 17
    new-instance v4, Lׅ/qo;

    .line 18
    .line 19
    invoke-direct {v4, p1}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/View;->isHorizontalScrollBarEnabled()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    invoke-direct {v3, v4, v5}, Lׅ/fc;-><init>(Lׅ/qo;Z)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v2, v3}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, v0, v1, v2}, Lׅ/gn1;-><init>(Landroid/view/View;ZLׅ/m0;)V

    .line 33
    .line 34
    .line 35
    sget-object v1, Lׅ/m91;->x0:[I

    .line 36
    .line 37
    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 p2, 0x4

    .line 42
    invoke-virtual {p0, p1, p2}, Lׅ/gn1;->h(Landroid/content/res/TypedArray;I)V

    .line 43
    .line 44
    .line 45
    const/4 p2, 0x2

    .line 46
    const/4 p3, 0x0

    .line 47
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    iput-boolean p2, p0, Lׅ/gn1;->C:Z

    .line 52
    .line 53
    const/4 p2, 0x3

    .line 54
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    iput-boolean p2, p0, Lׅ/gn1;->Р:Z

    .line 59
    .line 60
    const/high16 p2, -0x1000000

    .line 61
    .line 62
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    iput p2, p0, Lׅ/gn1;->o:I

    .line 67
    .line 68
    const/4 p2, 0x5

    .line 69
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    iput p2, p0, Lcom/maxmpz/widget/base/ScrollingBehavior;->a:I

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 76
    .line 77
    .line 78
    iput-object p0, v0, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

    .line 79
    .line 80
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 84
    .line 85
    .line 86
    iput-object p0, v0, Lcom/maxmpz/widget/base/FastLayout;->p:Lׅ/gn1;

    .line 87
    .line 88
    iput-object p0, v0, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 89
    .line 90
    iput-object p0, v0, Lcom/maxmpz/widget/base/FastLayout;->i:Ljava/lang/Object;

    .line 91
    .line 92
    invoke-virtual {p0, p3}, Lׅ/gn1;->g(I)V

    .line 93
    .line 94
    .line 95
    const p1, 0x7f0d03b6

    .line 96
    .line 97
    .line 98
    invoke-virtual {p5, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p5, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    if-eqz p2, :cond_0

    .line 105
    .line 106
    invoke-virtual {v0, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 107
    .line 108
    .line 109
    :cond_0
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    check-cast p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v2

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget v1, p0, Lcom/maxmpz/widget/base/ScrollingBehavior;->a:I

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    move-object v2, v0

    .line 27
    check-cast v2, Lcom/maxmpz/widget/list/ListScrollerView;

    .line 28
    .line 29
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v1, "scrollerView="

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, " parent="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v0, "ScrollingBehavior"

    .line 56
    .line 57
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v2}, Lׅ/gn1;->f(Lcom/maxmpz/widget/list/ListScrollerView;)V

    .line 61
    .line 62
    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    const/4 p1, -0x1

    .line 66
    invoke-virtual {v2, p1}, Lcom/maxmpz/widget/list/ListScrollerView;->y(I)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lׅ/gn1;->f(Lcom/maxmpz/widget/list/ListScrollerView;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
