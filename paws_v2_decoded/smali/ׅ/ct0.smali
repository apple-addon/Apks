.class public final Lׅ/ct0;
.super Lׅ/r6;
.source "_"

# interfaces
.implements Landroid/view/MenuItem;


# instance fields
.field public final X:Lׅ/ys0;

.field public x:Ljava/lang/reflect/Method;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/ys0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/r6;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string p2, "Wrapped Object can not be null."

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method


# virtual methods
.method public final collapseActionView()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->collapseActionView()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final expandActionView()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->expandActionView()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getActionProvider()Landroid/view/ActionProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ys0;->i:Lׅ/zs0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/zs0;->B:Landroid/view/ActionProvider;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public final getActionView()Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->getActionView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lׅ/at0;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lׅ/at0;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/at0;->B:Landroid/view/CollapsibleActionView;

    .line 14
    .line 15
    check-cast v0, Landroid/view/View;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public final getAlphabeticModifiers()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ys0;->p:I

    .line 4
    .line 5
    return v0
.end method

.method public final getAlphabeticShortcut()C
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-char v0, v0, Lׅ/ys0;->р:C

    .line 4
    .line 5
    return v0
.end method

.method public final getContentDescription()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ys0;->С:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getGroupId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ys0;->A:I

    .line 4
    .line 5
    return v0
.end method

.method public final getIcon()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getIconTintList()Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ys0;->с:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getIconTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ys0;->a:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getIntent()Landroid/content/Intent;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ys0;->H:Landroid/content/Intent;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getItemId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ys0;->B:I

    .line 4
    .line 5
    return v0
.end method

.method public final getMenuInfo()Landroid/view/ContextMenu$ContextMenuInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return-object v0
.end method

.method public final getNumericModifiers()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ys0;->P:I

    .line 4
    .line 5
    return v0
.end method

.method public final getNumericShortcut()C
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-char v0, v0, Lׅ/ys0;->Р:C

    .line 4
    .line 5
    return v0
.end method

.method public final getOrder()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ys0;->X:I

    .line 4
    .line 5
    return v0
.end method

.method public final getSubMenu()Landroid/view/SubMenu;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->getSubMenu()Landroid/view/SubMenu;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getTitle()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ys0;->y:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getTitleCondensed()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->getTitleCondensed()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getTooltipText()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ys0;->c:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object v0
.end method

.method public final hasSubMenu()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->hasSubMenu()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isActionViewExpanded()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return v0
.end method

.method public final isCheckable()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->isCheckable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isChecked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isEnabled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isVisible()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ys0;->isVisible()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final setActionProvider(Landroid/view/ActionProvider;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    new-instance v0, Lׅ/zs0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lׅ/zs0;-><init>(Lׅ/ct0;Landroid/view/ActionProvider;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object p1, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lׅ/ys0;->A(Lׅ/zs0;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final setActionView(I)Landroid/view/MenuItem;
    .locals 2

    .line 4
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setActionView(I)Landroid/view/MenuItem;

    .line 5
    invoke-virtual {v0}, Lׅ/ys0;->getActionView()Landroid/view/View;

    move-result-object p1

    .line 6
    instance-of v1, p1, Landroid/view/CollapsibleActionView;

    if-eqz v1, :cond_0

    .line 7
    new-instance v1, Lׅ/at0;

    invoke-direct {v1, p1}, Lׅ/at0;-><init>(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Lׅ/ys0;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    :cond_0
    return-object p0
.end method

.method public final setActionView(Landroid/view/View;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/view/CollapsibleActionView;

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lׅ/at0;

    invoke-direct {v0, p1}, Lׅ/at0;-><init>(Landroid/view/View;)V

    move-object p1, v0

    .line 3
    :cond_0
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setAlphabeticShortcut(C)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setAlphabeticShortcut(C)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setAlphabeticShortcut(CI)Landroid/view/MenuItem;
    .locals 1

    .line 2
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1, p2}, Lׅ/ys0;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setCheckable(Z)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setCheckable(Z)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final setChecked(Z)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setChecked(Z)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final setContentDescription(Ljava/lang/CharSequence;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/ys0;->С:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iget-object p1, v0, Lׅ/ys0;->о:Lׅ/ts0;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Lׅ/ts0;->H(Z)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final setEnabled(Z)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setEnabled(Z)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final setIcon(I)Landroid/view/MenuItem;
    .locals 1

    .line 2
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setIcon(I)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final setIntent(Landroid/content/Intent;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/ys0;->H:Landroid/content/Intent;

    .line 4
    .line 5
    return-object p0
.end method

.method public final setNumericShortcut(C)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setNumericShortcut(C)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setNumericShortcut(CI)Landroid/view/MenuItem;
    .locals 1

    .line 2
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1, p2}, Lׅ/ys0;->setNumericShortcut(CI)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setOnActionExpandListener(Landroid/view/MenuItem$OnActionExpandListener;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lׅ/bt0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lׅ/bt0;-><init>(Lׅ/ct0;Landroid/view/MenuItem$OnActionExpandListener;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object p1, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 11
    .line 12
    iput-object v0, p1, Lׅ/ys0;->j:Landroid/view/MenuItem$OnActionExpandListener;

    .line 13
    .line 14
    return-object p0
.end method

.method public final setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lׅ/ny1;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lׅ/ny1;-><init>(Lׅ/ct0;Landroid/view/MenuItem$OnMenuItemClickListener;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object p1, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 11
    .line 12
    iput-object v0, p1, Lׅ/ys0;->C:Landroid/view/MenuItem$OnMenuItemClickListener;

    .line 13
    .line 14
    return-object p0
.end method

.method public final setShortcut(CC)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1, p2}, Lׅ/ys0;->setShortcut(CC)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setShortcut(CCII)Landroid/view/MenuItem;
    .locals 1

    .line 2
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/ys0;->setShortcut(CCII)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setShowAsAction(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setShowAsAction(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setShowAsActionFlags(I)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setShowAsActionFlags(I)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final setTitle(I)Landroid/view/MenuItem;
    .locals 1

    .line 2
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setTitle(I)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setTitle(Ljava/lang/CharSequence;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    invoke-virtual {v0, p1}, Lׅ/ys0;->setTitle(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final setTooltipText(Ljava/lang/CharSequence;)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/ys0;->c:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iget-object p1, v0, Lׅ/ys0;->о:Lׅ/ts0;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Lׅ/ts0;->H(Z)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final setVisible(Z)Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ct0;->X:Lׅ/ys0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ys0;->setVisible(Z)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
