.class public Leightbitlab/com/blurview/BlurView;
.super Landroid/widget/FrameLayout;
.source "MusicApp"


# instance fields
.field public a:Lnh/a;

.field public b:I

.field public final c:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, LH1/a;

    const/16 v0, 0x8

    .line 3
    invoke-direct {p1, v0}, LH1/a;-><init>(I)V

    .line 4
    iput-object p1, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Leightbitlab/com/blurview/BlurView;->c:Z

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, v0}, Leightbitlab/com/blurview/BlurView;->a(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 7
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    new-instance p1, LH1/a;

    const/16 v0, 0x8

    .line 9
    invoke-direct {p1, v0}, LH1/a;-><init>(I)V

    .line 10
    iput-object p1, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Leightbitlab/com/blurview/BlurView;->c:Z

    const/4 p1, 0x0

    .line 12
    invoke-virtual {p0, p2, p1}, Leightbitlab/com/blurview/BlurView;->a(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 13
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 14
    new-instance p1, LH1/a;

    const/16 v0, 0x8

    .line 15
    invoke-direct {p1, v0}, LH1/a;-><init>(I)V

    .line 16
    iput-object p1, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Leightbitlab/com/blurview/BlurView;->c:Z

    .line 18
    invoke-virtual {p0, p2, p3}, Leightbitlab/com/blurview/BlurView;->a(Landroid/util/AttributeSet;I)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/util/AttributeSet;I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lgd/a;->a:[I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, p1, v1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iput p2, p0, Leightbitlab/com/blurview/BlurView;->b:I

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final b(Leightbitlab/com/blurview/BlurTarget;)Lnh/a;
    .locals 3

    .line 1
    sget-boolean v0, Leightbitlab/com/blurview/BlurTarget;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v1, Lnh/g;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v1, v2}, Lnh/g;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object v2, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 17
    .line 18
    invoke-interface {v2}, Lnh/a;->destroy()V

    .line 19
    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    new-instance v0, Lnh/f;

    .line 24
    .line 25
    iget v1, p0, Leightbitlab/com/blurview/BlurView;->b:I

    .line 26
    .line 27
    invoke-direct {v0, p0, p1, v1}, Lnh/f;-><init>(Leightbitlab/com/blurview/BlurView;Leightbitlab/com/blurview/BlurTarget;I)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    new-instance v0, Lnh/d;

    .line 34
    .line 35
    iget v2, p0, Leightbitlab/com/blurview/BlurView;->b:I

    .line 36
    .line 37
    invoke-direct {v0, p0, p1, v2, v1}, Lnh/d;-><init>(Leightbitlab/com/blurview/BlurView;Leightbitlab/com/blurview/BlurTarget;ILnh/g;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 41
    .line 42
    :goto_1
    iget-object p0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 43
    .line 44
    return-object p0
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-object v0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lnh/a;->f(Landroid/graphics/Canvas;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 12
    .line 13
    iget-boolean p0, p0, Leightbitlab/com/blurview/BlurView;->c:Z

    .line 14
    .line 15
    invoke-interface {v0, p0}, Lnh/a;->b(Z)Lnh/a;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-interface {p0, v0}, Lnh/a;->b(Z)Lnh/a;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 5
    .line 6
    invoke-interface {p0}, Lnh/a;->e()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setRotation(F)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setRotation(F)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Leightbitlab/com/blurview/BlurView;->a:Lnh/a;

    .line 5
    .line 6
    instance-of v0, p0, Lnh/f;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lnh/f;

    .line 11
    .line 12
    iget-object p0, p0, Lnh/f;->e:Landroid/graphics/RenderNode;

    .line 13
    .line 14
    neg-float p1, p1

    .line 15
    invoke-virtual {p0, p1}, Landroid/graphics/RenderNode;->setRotationZ(F)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
