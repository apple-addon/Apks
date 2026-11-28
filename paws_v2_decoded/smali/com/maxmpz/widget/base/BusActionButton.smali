.class public Lcom/maxmpz/widget/base/BusActionButton;
.super Lcom/maxmpz/widget/base/FastButton;
.source "_"

# interfaces
.implements Lׅ/ig;
.implements Lׅ/tu0;
.implements Lׅ/zw1;
.implements Lׅ/hi;
.implements Lׅ/tx;


# instance fields
.field public A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

.field public B0:Z

.field public C0:I

.field public D0:Z

.field public E0:Z

.field public F0:I

.field public final z0:Lcom/maxmpz/widget/base/BusActionBehavior;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const/16 v6, 0x1c

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 8

    .line 2
    const/16 v6, 0x18

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 8

    .line 3
    const/16 v6, 0x10

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V
    .locals 8

    .line 4
    invoke-direct/range {p0 .. p4}, Lcom/maxmpz/widget/base/FastButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    new-instance v0, Lcom/maxmpz/widget/base/BusActionBehavior;

    const/4 v6, 0x0

    move-object v5, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move v7, p5

    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    move-object v1, v0

    .line 6
    iput-object v1, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    const/4 v2, 0x1

    .line 7
    iput-boolean v2, p0, Lcom/maxmpz/widget/base/BusActionButton;->D0:Z

    const/4 v2, -0x1

    .line 8
    iput v2, p0, Lcom/maxmpz/widget/base/BusActionButton;->F0:I

    .line 9
    iget-boolean v1, v1, Lcom/maxmpz/widget/base/BusActionBehavior;->o:Z

    if-eqz v1, :cond_0

    const/4 v5, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    .line 10
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/widget/base/BusActionButton;->V(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    iput-object v1, p0, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 12
    invoke-super {p0}, Landroid/view/View;->getVisibility()I

    move-result v1

    iput v1, p0, Lcom/maxmpz/widget/base/BusActionButton;->C0:I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p7, p6, 0x4

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_1

    const/4 p4, 0x0

    :cond_1
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_2

    const/4 p5, 0x1

    const/4 p6, 0x1

    :goto_0
    move p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_2
    move p6, p5

    goto :goto_0

    .line 13
    :goto_1
    invoke-direct/range {p1 .. p6}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    return-void
.end method


# virtual methods
.method public final D0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->E0:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput-boolean v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->D0:Z

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/BusActionButton;->setEnabled(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->E0:Z

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    iget-boolean p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->D0:Z

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/BusActionButton;->setEnabled(Z)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final I()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 2
    .line 3
    iget v0, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 4
    .line 5
    return v0
.end method

.method public final K()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->F0:I

    .line 2
    .line 3
    return v0
.end method

.method public final K0(ZZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->E0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->D0:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->K0(ZZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public S(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->S(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final S0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 2
    .line 3
    iput p1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 4
    .line 5
    return-void
.end method

.method public V(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;
    .locals 8

    .line 1
    new-instance v0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    move-object v5, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move v7, p5

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final W(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->B0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x8

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->C0:I

    .line 12
    .line 13
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final Y()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/widget/base/BusActionButton;->V(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, v1, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 20
    .line 21
    return-void
.end method

.method public getStateBusId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->x:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final getVisibility()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->B0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    invoke-super {p0}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public final k0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->F0:I

    .line 2
    .line 3
    return-void
.end method

.method public final o0(Ljava/lang/Class;)Lׅ/jg;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->В()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->A0:Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/BusDisabledForStateBehavior;->B()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->B:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->isEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_2

    .line 10
    .line 11
    iget-object v2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->e:Lׅ/xb1;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2, v1, p1}, Lׅ/xb1;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    iget v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    .line 19
    .line 20
    const/4 v2, -0x1

    .line 21
    if-eq v1, v2, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x1

    .line 28
    if-eq v1, v2, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    if-eq v1, v2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->X:I

    .line 35
    .line 36
    iget v2, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->K:I

    .line 37
    .line 38
    iget-boolean v9, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->i:Z

    .line 39
    .line 40
    const/4 v12, 0x0

    .line 41
    const/4 v13, 0x1

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    const/4 v10, 0x0

    .line 49
    const/4 v11, 0x0

    .line 50
    invoke-virtual/range {v0 .. v13}, Lcom/maxmpz/widget/base/BusActionBehavior;->А(IIZIZIZLjava/lang/Object;ZIIIZ)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1
.end method

.method public performClick()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->E0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastButton;->performClick()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v1, v2, v2, v2}, Lcom/maxmpz/widget/base/BusActionBehavior;->B(Lcom/maxmpz/widget/base/BusActionBehavior;ZZI)Z

    .line 18
    .line 19
    .line 20
    return v0
.end method

.method public final performLongClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastButton;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/maxmpz/widget/base/BusActionButton;->E0:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 11
    .line 12
    invoke-virtual {v1, p0}, Lcom/maxmpz/widget/base/BusActionBehavior;->onLongClick(Landroid/view/View;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 24
    return v0
.end method

.method public final s()Lcom/maxmpz/widget/base/BusActionBehavior;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setEnabled(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->E0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->D0:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setPressed(Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->setPressed(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setVisibility(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/base/BusActionButton;->C0:I

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/BusActionButton;->B0:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x8

    .line 8
    .line 9
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
