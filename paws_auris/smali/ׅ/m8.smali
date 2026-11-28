.class public final Lׅ/m8;
.super Landroid/widget/ToggleButton;
.source "_"

# interfaces
.implements Lׅ/s12;


# instance fields
.field public final A:Lׅ/d8;

.field public final B:Lׅ/e3;

.field public x:Lׅ/i7;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const v0, 0x101004b

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/ToggleButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1}, Lׅ/z02;->В(Landroid/view/View;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lׅ/e3;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lׅ/e3;-><init>(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lׅ/m8;->B:Lׅ/e3;

    .line 20
    .line 21
    invoke-virtual {p1, p2, v0}, Lׅ/e3;->у(Landroid/util/AttributeSet;I)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Lׅ/d8;

    .line 25
    .line 26
    invoke-direct {p1, p0}, Lׅ/d8;-><init>(Landroid/widget/TextView;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lׅ/m8;->A:Lׅ/d8;

    .line 30
    .line 31
    invoke-virtual {p1, p2, v0}, Lׅ/d8;->A(Landroid/util/AttributeSet;I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 35
    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    new-instance p1, Lׅ/i7;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Lׅ/i7;-><init>(Landroid/widget/TextView;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 46
    .line 47
    invoke-virtual {p1, p2, v0}, Lׅ/i7;->с(Landroid/util/AttributeSet;I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final B(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m8;->A:Lׅ/d8;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/d8;->К(Landroid/graphics/PorterDuff$Mode;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/d8;->B()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/ToggleButton;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/m8;->B:Lׅ/e3;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/e3;->В()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/m8;->A:Lׅ/d8;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/d8;->B()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final setAllCaps(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ToggleButton;->setAllCaps(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lׅ/i7;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lׅ/i7;-><init>(Landroid/widget/TextView;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lׅ/i7;->g(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ToggleButton;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/m8;->B:Lׅ/e3;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/e3;->K()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final setBackgroundResource(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ToggleButton;->setBackgroundResource(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/m8;->B:Lׅ/e3;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/e3;->Н(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ToggleButton;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/m8;->A:Lׅ/d8;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/d8;->B()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ToggleButton;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/m8;->A:Lׅ/d8;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/d8;->B()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final setFilters([Landroid/text/InputFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/i7;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/i7;-><init>(Landroid/widget/TextView;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/m8;->x:Lׅ/i7;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/i7;->X:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lׅ/c5;

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lׅ/lp1;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lׅ/lp1;->р([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-super {p0, p1}, Landroid/widget/ToggleButton;->setFilters([Landroid/text/InputFilter;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final А(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m8;->A:Lׅ/d8;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/d8;->у(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/d8;->B()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
