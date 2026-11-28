.class public Lׅ/j7;
.super Landroid/widget/RadioButton;
.source "_"

# interfaces
.implements Lׅ/s12;


# instance fields
.field public final A:Lׅ/e3;

.field public final B:Lׅ/i6;

.field public final x:Lׅ/d8;

.field public y:Lׅ/i7;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lׅ/p12;->В(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f01006a

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/RadioButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p0, p1}, Lׅ/z02;->В(Landroid/view/View;Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Lׅ/i6;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lׅ/i6;-><init>(Landroid/widget/TextView;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/j7;->B:Lׅ/i6;

    .line 23
    .line 24
    invoke-virtual {p1, p2, v0}, Lׅ/i6;->B(Landroid/util/AttributeSet;I)V

    .line 25
    .line 26
    .line 27
    new-instance p1, Lׅ/e3;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lׅ/e3;-><init>(Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lׅ/j7;->A:Lׅ/e3;

    .line 33
    .line 34
    invoke-virtual {p1, p2, v0}, Lׅ/e3;->у(Landroid/util/AttributeSet;I)V

    .line 35
    .line 36
    .line 37
    new-instance p1, Lׅ/d8;

    .line 38
    .line 39
    invoke-direct {p1, p0}, Lׅ/d8;-><init>(Landroid/widget/TextView;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lׅ/j7;->x:Lׅ/d8;

    .line 43
    .line 44
    invoke-virtual {p1, p2, v0}, Lׅ/d8;->A(Landroid/util/AttributeSet;I)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lׅ/j7;->y:Lׅ/i7;

    .line 48
    .line 49
    if-nez p1, :cond_0

    .line 50
    .line 51
    new-instance p1, Lׅ/i7;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Lׅ/i7;-><init>(Landroid/widget/TextView;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lׅ/j7;->y:Lׅ/i7;

    .line 57
    .line 58
    :cond_0
    iget-object p1, p0, Lׅ/j7;->y:Lׅ/i7;

    .line 59
    .line 60
    invoke-virtual {p1, p2, v0}, Lׅ/i7;->с(Landroid/util/AttributeSet;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final B(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j7;->x:Lׅ/d8;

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
    invoke-super {p0}, Landroid/widget/RadioButton;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/j7;->A:Lׅ/e3;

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
    iget-object v0, p0, Lׅ/j7;->x:Lׅ/d8;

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
    invoke-super {p0, p1}, Landroid/widget/RadioButton;->setAllCaps(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/j7;->y:Lׅ/i7;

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
    iput-object v0, p0, Lׅ/j7;->y:Lׅ/i7;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lׅ/j7;->y:Lׅ/i7;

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
    invoke-super {p0, p1}, Landroid/widget/RadioButton;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/j7;->A:Lׅ/e3;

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
    invoke-super {p0, p1}, Landroid/widget/RadioButton;->setBackgroundResource(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/j7;->A:Lׅ/e3;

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

.method public final setButtonDrawable(I)V
    .locals 1

    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lׅ/cy0;->О(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lׅ/j7;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final setButtonDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/widget/RadioButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    iget-object p1, p0, Lׅ/j7;->B:Lׅ/i6;

    if-eqz p1, :cond_8

    .line 3
    iget-boolean v0, p1, Lׅ/i6;->А:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p1, Lׅ/i6;->А:Z

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p1, Lׅ/i6;->А:Z

    .line 6
    iget-object v1, p1, Lׅ/i6;->A:Landroid/widget/TextView;

    check-cast v1, Landroid/widget/CompoundButton;

    .line 7
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x17

    const/4 v4, 0x0

    if-lt v2, v3, :cond_1

    .line 8
    invoke-static {v1}, Lׅ/l2;->Р(Landroid/widget/CompoundButton;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_1

    .line 9
    :cond_1
    sget-boolean v2, Lׅ/u31;->О:Z

    const-string v3, "CompoundButtonCompat"

    if-nez v2, :cond_2

    .line 10
    :try_start_0
    const-class v2, Landroid/widget/CompoundButton;

    const-string v5, "mButtonDrawable"

    invoke-virtual {v2, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    sput-object v2, Lׅ/u31;->p:Ljava/lang/reflect/Field;

    .line 11
    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    .line 12
    const-string v5, "Failed to retrieve mButtonDrawable field"

    invoke-static {v3, v5, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    :goto_0
    sput-boolean v0, Lׅ/u31;->О:Z

    .line 14
    :cond_2
    sget-object v0, Lׅ/u31;->p:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_3

    .line 15
    :try_start_1
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    .line 16
    const-string v2, "Failed to get button drawable via reflection"

    invoke-static {v3, v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 17
    sput-object v4, Lׅ/u31;->p:Ljava/lang/reflect/Field;

    :cond_3
    move-object v0, v4

    :goto_1
    if-eqz v0, :cond_8

    .line 18
    iget-boolean v2, p1, Lׅ/i6;->В:Z

    if-nez v2, :cond_4

    iget-boolean v2, p1, Lׅ/i6;->B:Z

    if-eqz v2, :cond_8

    .line 19
    :cond_4
    invoke-static {v0}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 21
    iget-boolean v2, p1, Lׅ/i6;->В:Z

    if-eqz v2, :cond_5

    .line 22
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 23
    :cond_5
    iget-boolean p1, p1, Lׅ/i6;->B:Z

    if-eqz p1, :cond_6

    .line 24
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 25
    :cond_6
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result p1

    if-eqz p1, :cond_7

    .line 26
    invoke-virtual {v1}, Landroid/view/View;->getDrawableState()[I

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 27
    :cond_7
    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_8
    return-void
.end method

.method public final setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/RadioButton;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/j7;->x:Lׅ/d8;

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
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/RadioButton;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/j7;->x:Lׅ/d8;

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
    iget-object v0, p0, Lׅ/j7;->y:Lׅ/i7;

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
    iput-object v0, p0, Lׅ/j7;->y:Lׅ/i7;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/j7;->y:Lׅ/i7;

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
    invoke-super {p0, p1}, Landroid/widget/RadioButton;->setFilters([Landroid/text/InputFilter;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final А(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j7;->x:Lׅ/d8;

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
