.class public Lcom/auris/widget/base/FastCheckBox;
.super Lcom/auris/widget/base/FastTextView;
.source "_"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lׅ/gz;


# instance fields
.field public A0:Z

.field public w0:Z

.field public x0:Z

.field public y0:Ljava/lang/Object;

.field public z0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/FastCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/auris/widget/base/FastCheckBox;->z0:I

    .line 4
    sget-object v0, Lׅ/wa1;->l:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/auris/widget/base/FastTextView;->b0:Z

    const/4 p2, 0x0

    .line 6
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    .line 7
    invoke-virtual {p0, p3, p2}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 8
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 9
    iput-boolean p2, p0, Lcom/auris/widget/base/FastTextView;->b0:Z

    return-void
.end method


# virtual methods
.method public final C0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auris/widget/base/FastCheckBox;->A0:Z

    .line 2
    .line 3
    return-void
.end method

.method public final K()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/widget/base/FastCheckBox;->z0:I

    .line 2
    .line 3
    return v0
.end method

.method public V(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0, p1, p2}, Lׅ/l40;->onCheckedChanged(Landroid/view/View;ZZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public W(ZZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 8
    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/auris/widget/base/FastCheckBox;->x0:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/auris/widget/base/FastCheckBox;->x0:Z

    .line 17
    .line 18
    iget-boolean p1, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 19
    .line 20
    invoke-virtual {p0, p1, p2}, Lcom/auris/widget/base/FastCheckBox;->V(ZZ)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput-boolean p1, p0, Lcom/auris/widget/base/FastCheckBox;->x0:Z

    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "com.auris.widget.base.FastCheckBox"

    .line 2
    .line 3
    return-object v0
.end method

.method public final isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auris/widget/base/FastCheckBox;->z0:I

    .line 2
    .line 3
    return-void
.end method

.method public onCreateDrawableState(I)[I
    .locals 2

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-boolean v0, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    array-length v0, p1

    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    const v1, 0x10100a0

    .line 15
    .line 16
    .line 17
    aput v1, p1, v0

    .line 18
    .line 19
    :cond_0
    return-object p1
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auris/widget/base/FastTextView;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x17

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const-string v0, "com.auris.widget.base.FastCheckBox"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 17
    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public performClick()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/base/FastCheckBox;->A0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-boolean v0, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 8
    .line 9
    xor-int/2addr v0, v1

    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Landroid/view/View;->performClick()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p0, v2}, Landroid/view/View;->playSoundEffect(I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-static {p0}, Lׅ/cy0;->С(Landroid/view/View;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    return v0

    .line 30
    :cond_2
    :goto_0
    return v1
.end method

.method public performLongClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/auris/widget/base/FastCheckBox;->A0:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p0, v1}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    :cond_1
    invoke-static {p0}, Lׅ/cy0;->c(Landroid/view/View;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    return v0

    .line 23
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 24
    return v0
.end method

.method public final setChecked(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final toggle()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, v1}, Lcom/auris/widget/base/FastCheckBox;->W(ZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
