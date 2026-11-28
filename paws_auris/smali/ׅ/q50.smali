.class public final Lׅ/q50;
.super Lׅ/px;
.source "_"


# instance fields
.field public final A:Landroid/graphics/drawable/Drawable;

.field public final X:I

.field public final x:I


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/px;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/q50;->A:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    iput p2, p0, Lׅ/q50;->X:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/q50;->x:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getIntrinsicHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/q50;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public final getIntrinsicWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/q50;->X:I

    .line 2
    .line 3
    return v0
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/q50;->A:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
