.class public Lcom/google/android/material/drawable/ScaledDrawableWrapper;
.super Li/c;
.source "SourceFile"


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# instance fields
.field private final height:I

.field private final width:I


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;II)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Li/c;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/google/android/material/drawable/ScaledDrawableWrapper;->width:I

    .line 5
    .line 6
    iput p3, p0, Lcom/google/android/material/drawable/ScaledDrawableWrapper;->height:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getIntrinsicHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/drawable/ScaledDrawableWrapper;->height:I

    .line 2
    .line 3
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/drawable/ScaledDrawableWrapper;->width:I

    .line 2
    .line 3
    return v0
.end method
