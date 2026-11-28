.class public final Lׅ/k71;
.super Landroid/graphics/drawable/LayerDrawable;
.source "_"


# instance fields
.field public final B:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    aput-object p1, v2, v0

    .line 9
    .line 10
    aput-object p2, v2, v1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-array v2, v1, [Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    aput-object p1, v2, v0

    .line 16
    .line 17
    :goto_0
    invoke-direct {p0, v2}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lׅ/k71;->B:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Landroid/graphics/drawable/LayerDrawable;->setPaddingMode(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
