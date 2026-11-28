.class public abstract Lׅ/b72;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static B(Landroid/view/View;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setScrollIndicators(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static В(Landroid/view/View;)Lׅ/ua2;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-static {v1, v0}, Lׅ/ua2;->X(Landroid/view/View;Landroid/view/WindowInsets;)Lׅ/ua2;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, v0, Lׅ/ua2;->В:Lׅ/ta2;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lׅ/ta2;->K(Lׅ/ua2;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v1, p0}, Lׅ/ta2;->A(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method
