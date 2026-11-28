.class public Lcom/maxmpz/widget/player/list/TextItemView;
.super Lcom/maxmpz/widget/player/list/AAItemView;
.source "_"

# interfaces
.implements Lׅ/h61;
.implements Lׅ/g61;


# instance fields
.field public n0:Z

.field public o0:Lcom/maxmpz/widget/base/LoadableBehavior;

.field public p0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/widget/player/list/AAItemView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/player/list/AAItemView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/widget/player/list/AAItemView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    return-void
.end method


# virtual methods
.method public final A1(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->o0:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget v0, v0, Lcom/maxmpz/widget/base/LoadableBehavior;->x:I

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->p0:Z

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    if-ne p1, v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/TextItemView;->C1()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/TextItemView;->C1()V

    .line 21
    .line 22
    .line 23
    :cond_2
    if-ne p1, v2, :cond_3

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->p0:Z

    .line 27
    .line 28
    return-void

    .line 29
    :cond_3
    const-class v0, Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 30
    .line 31
    invoke-static {v0, p0, p1}, Lׅ/tt0;->р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->o0:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 38
    .line 39
    if-eqz p1, :cond_4

    .line 40
    .line 41
    invoke-virtual {p1, v2}, Lcom/maxmpz/widget/base/LoadableBehavior;->А(I)V

    .line 42
    .line 43
    .line 44
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->p0:Z

    .line 45
    .line 46
    :cond_4
    return-void
.end method

.method public final B1(JILjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->o0:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->p0:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/TextItemView;->C1()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-wide p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 13
    .line 14
    iput p3, p0, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    .line 15
    .line 16
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1, p4}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1, p5}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 31
    .line 32
    instance-of p2, p1, Lׅ/xg0;

    .line 33
    .line 34
    const/4 p3, 0x0

    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    check-cast p1, Lׅ/xg0;

    .line 38
    .line 39
    check-cast p1, Lcom/maxmpz/widget/player/list/IconView;

    .line 40
    .line 41
    invoke-virtual {p1, p6, p3}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 42
    .line 43
    .line 44
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    invoke-virtual {p1, p3}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 51
    .line 52
    .line 53
    :cond_4
    const/4 p1, 0x1

    .line 54
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    .line 55
    .line 56
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 57
    .line 58
    if-eqz p2, :cond_5

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 61
    .line 62
    .line 63
    :cond_5
    invoke-virtual {p0, p3, p3}, Lcom/maxmpz/widget/player/list/TextItemView;->Q0(ZZ)Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p3}, Landroid/view/View;->setActivated(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final C1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->p0:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->o0:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/LoadableBehavior;->х()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->o0:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final H(IZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/player/list/AAItemView;->H(IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final Q0(ZZ)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/player/list/AAItemView;->Q0(ZZ)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final b1(Lׅ/s51;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/player/list/AAItemView;->b1(Lׅ/s51;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->p0:Z

    .line 6
    .line 7
    return-void
.end method

.method public final g()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/player/list/AAItemView;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/TextItemView;->C1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onFinishInflate()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/player/list/AAItemView;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final r(JLjava/lang/String;Ljava/lang/String;IIZ)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 2
    .line 3
    iput p5, p0, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    .line 4
    .line 5
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, p4}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    const/4 p3, 0x0

    .line 23
    invoke-interface {p1, p2, p6, p3}, Lׅ/yg0;->F0(Landroid/graphics/Bitmap;IZ)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1, p3}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/TextItemView;->n0:Z

    .line 37
    .line 38
    iget-object p2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 39
    .line 40
    if-eqz p2, :cond_3

    .line 41
    .line 42
    invoke-virtual {p2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 43
    .line 44
    .line 45
    :cond_3
    invoke-virtual {p0, p3, p3}, Lcom/maxmpz/widget/player/list/TextItemView;->Q0(ZZ)Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p7}, Landroid/view/View;->setActivated(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Landroid/view/ViewGroup;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v2, " title="

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 23
    .line 24
    invoke-static {v0}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0

    .line 36
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public final u1(I)Z
    .locals 1

    .line 1
    const v0, 0x7f0d0289

    .line 2
    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x7f0d028a

    .line 7
    .line 8
    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x7f0d027d

    .line 12
    .line 13
    .line 14
    if-eq p1, v0, :cond_1

    .line 15
    .line 16
    const v0, 0x7f0d04f4

    .line 17
    .line 18
    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public final w1(Lׅ/j;II)V
    .locals 0

    .line 1
    return-void
.end method
