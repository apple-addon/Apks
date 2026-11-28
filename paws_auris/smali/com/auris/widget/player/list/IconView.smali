.class public final Lcom/auris/widget/player/list/IconView;
.super Lcom/auris/widget/base/FastTextView;
.source "_"

# interfaces
.implements Lׅ/ph0;
.implements Lׅ/oh0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final B()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final C()V
    .locals 0

    .line 1
    return-void
.end method

.method public final E0(Landroid/graphics/Bitmap;IZ)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/auris/widget/base/FastTextView;->d0(I)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/auris/widget/base/FastTextView;->z(Landroid/graphics/drawable/Drawable;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final L()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final M()V
    .locals 0

    .line 1
    return-void
.end method

.method public final O0(Lׅ/j;IJII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c0(Lׅ/uu0;Lׅ/f71;)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    iput p2, p1, Lׅ/uu0;->B:I

    .line 3
    .line 4
    return-void
.end method

.method public final u0()V
    .locals 0

    .line 1
    return-void
.end method
