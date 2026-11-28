.class public final Lׅ/d62;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "_"


# instance fields
.field public A:Landroid/graphics/PorterDuff$Mode;

.field public B:Lׅ/c62;

.field public K:Landroid/graphics/Paint;

.field public X:Landroid/content/res/ColorStateList;

.field public x:Landroid/graphics/PorterDuff$Mode;

.field public y:I

.field public А:Landroid/content/res/ColorStateList;

.field public В:I

.field public К:Z

.field public Х:Landroid/graphics/Bitmap;

.field public у:Z

.field public х:Z


# virtual methods
.method public getChangingConfigurations()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/d62;->В:I

    .line 2
    .line 3
    return v0
.end method

.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    new-instance v0, Lׅ/f62;

    invoke-direct {v0, p0}, Lׅ/f62;-><init>(Lׅ/d62;)V

    return-object v0
.end method

.method public final newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 2
    new-instance p1, Lׅ/f62;

    invoke-direct {p1, p0}, Lׅ/f62;-><init>(Lׅ/d62;)V

    return-object p1
.end method
