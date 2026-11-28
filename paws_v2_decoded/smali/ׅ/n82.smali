.class public abstract Lׅ/n82;
.super Lcom/maxmpz/widget/base/NonOverlappingView;
.source "_"

# interfaces
.implements Lׅ/v10;


# instance fields
.field public A:Z

.field public final B:Lׅ/w10;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/w10;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/w10;-><init>(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/n82;->B:Lׅ/w10;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public i0(IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/n82;->B:Lׅ/w10;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v1, v0, Lׅ/w10;->A:Lׅ/cx;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget v1, v1, Lׅ/cx;->B:I

    .line 17
    .line 18
    :goto_0
    add-int/2addr v1, p1

    .line 19
    invoke-super {p0, v1}, Landroid/view/View;->onCreateDrawableState(I)[I

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Lׅ/w10;->B([I)[I

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final z(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/n82;->B:Lׅ/w10;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lׅ/w10;->z(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public о(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->A:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lׅ/n82;->A:Z

    .line 6
    .line 7
    xor-int/lit8 v0, p1, 0x1

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 10
    .line 11
    .line 12
    const v0, 0x7f010c0a

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, Lׅ/n82;->z(IZ)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
