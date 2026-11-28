.class public final Lׅ/ny1;
.super Lׅ/ot0;
.source "_"

# interfaces
.implements Landroid/view/SubMenu;


# instance fields
.field public final g:Lׅ/ot0;

.field public final h:Lׅ/tt0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/ot0;Lׅ/tt0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/ot0;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/ny1;->h:Lׅ/tt0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A(Lׅ/tt0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ot0;->A(Lׅ/tt0;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final H()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ot0;->H()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getItem()Landroid/view/MenuItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->h:Lׅ/tt0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setGroupDividerEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ot0;->setGroupDividerEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setHeaderIcon(I)Landroid/view/SubMenu;
    .locals 6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p0

    move v3, p1

    .line 2
    invoke-virtual/range {v0 .. v5}, Lׅ/ot0;->O(ILjava/lang/CharSequence;ILandroid/graphics/drawable/Drawable;Landroid/view/View;)V

    return-object v0
.end method

.method public final setHeaderIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/SubMenu;
    .locals 6

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p0

    move-object v4, p1

    .line 1
    invoke-virtual/range {v0 .. v5}, Lׅ/ot0;->O(ILjava/lang/CharSequence;ILandroid/graphics/drawable/Drawable;Landroid/view/View;)V

    return-object v0
.end method

.method public final setHeaderTitle(I)Landroid/view/SubMenu;
    .locals 6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move v1, p1

    .line 2
    invoke-virtual/range {v0 .. v5}, Lׅ/ot0;->O(ILjava/lang/CharSequence;ILandroid/graphics/drawable/Drawable;Landroid/view/View;)V

    return-object v0
.end method

.method public final setHeaderTitle(Ljava/lang/CharSequence;)Landroid/view/SubMenu;
    .locals 6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v2, p1

    .line 1
    invoke-virtual/range {v0 .. v5}, Lׅ/ot0;->O(ILjava/lang/CharSequence;ILandroid/graphics/drawable/Drawable;Landroid/view/View;)V

    return-object v0
.end method

.method public final setHeaderView(Landroid/view/View;)Landroid/view/SubMenu;
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-object v5, p1

    .line 7
    invoke-virtual/range {v0 .. v5}, Lׅ/ot0;->O(ILjava/lang/CharSequence;ILandroid/graphics/drawable/Drawable;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final setIcon(I)Landroid/view/SubMenu;
    .locals 1

    .line 2
    iget-object v0, p0, Lׅ/ny1;->h:Lׅ/tt0;

    invoke-virtual {v0, p1}, Lׅ/tt0;->setIcon(I)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/SubMenu;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->h:Lׅ/tt0;

    invoke-virtual {v0, p1}, Lׅ/tt0;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    return-object p0
.end method

.method public final setQwertyMode(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ot0;->setQwertyMode(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final К()Lׅ/ot0;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ot0;->К()Lׅ/ot0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final Н()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ot0;->Н()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final Х(Lׅ/tt0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ot0;->Х(Lׅ/tt0;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final у()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ny1;->h:Lׅ/tt0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/tt0;->B:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-nez v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_1
    const-string v1, "android:menu:actionviewstates:"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final х(Lׅ/ot0;Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/ot0;->х(Lׅ/ot0;Landroid/view/MenuItem;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/ny1;->g:Lׅ/ot0;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, Lׅ/ot0;->х(Lׅ/ot0;Landroid/view/MenuItem;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method
