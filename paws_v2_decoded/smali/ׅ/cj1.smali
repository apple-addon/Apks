.class public final Lׅ/cj1;
.super Landroid/graphics/drawable/Drawable;
.source "_"

# interfaces
.implements Lׅ/lt1;
.implements Lׅ/i12;


# instance fields
.field public B:Lׅ/bj1;


# direct methods
.method public constructor <init>(Lׅ/bj1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/bj1;->B:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/sp0;->draw(Landroid/graphics/Canvas;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOpacity()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 v0, -0x3

    .line 9
    return v0
.end method

.method public final isStateful()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final mutate()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    new-instance v0, Lׅ/bj1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/bj1;-><init>(Lׅ/bj1;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 9
    .line 10
    return-object p0
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 5
    .line 6
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onStateChange([I)Z
    .locals 9

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onStateChange([I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/bj1;->В:Lׅ/sp0;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    :cond_0
    sget-object v1, Lׅ/dj1;->В:[I

    .line 18
    .line 19
    array-length v1, p1

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    :goto_0
    if-ge v4, v1, :cond_5

    .line 25
    .line 26
    aget v7, p1, v4

    .line 27
    .line 28
    const v8, 0x101009e

    .line 29
    .line 30
    .line 31
    if-ne v7, v8, :cond_1

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    const v8, 0x101009c

    .line 36
    .line 37
    .line 38
    if-ne v7, v8, :cond_2

    .line 39
    .line 40
    :goto_1
    const/4 v6, 0x1

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const v8, 0x10100a7

    .line 43
    .line 44
    .line 45
    if-ne v7, v8, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    const v8, 0x1010367

    .line 49
    .line 50
    .line 51
    if-ne v7, v8, :cond_4

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_5
    if-eqz v5, :cond_6

    .line 58
    .line 59
    if-eqz v6, :cond_6

    .line 60
    .line 61
    const/4 v3, 0x1

    .line 62
    :cond_6
    iget-object p1, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 63
    .line 64
    iget-boolean v1, p1, Lׅ/bj1;->B:Z

    .line 65
    .line 66
    if-eq v1, v3, :cond_7

    .line 67
    .line 68
    iput-boolean v3, p1, Lׅ/bj1;->B:Z

    .line 69
    .line 70
    return v2

    .line 71
    :cond_7
    return v0
.end method

.method public final setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/sp0;->setAlpha(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/sp0;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setTint(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/sp0;->setTint(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/sp0;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/sp0;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final В(Lׅ/at1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cj1;->B:Lׅ/bj1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bj1;->В:Lׅ/sp0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/sp0;->В(Lׅ/at1;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
