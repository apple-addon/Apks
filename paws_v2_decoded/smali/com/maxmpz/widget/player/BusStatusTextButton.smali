.class public Lcom/maxmpz/widget/player/BusStatusTextButton;
.super Lcom/maxmpz/widget/base/BusActionButton;
.source "_"


# instance fields
.field public final G0:Lׅ/mi;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/BusStatusTextButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    new-instance v0, Lׅ/mi;

    move-object v5, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, Lׅ/mi;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/maxmpz/widget/base/FastTextView;)V

    iput-object v0, v5, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    return-void
.end method


# virtual methods
.method public final I0(Lׅ/nm1;IZ)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/base/FastTextView;->I0(Lׅ/nm1;IZ)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lׅ/mi;->I0(Lׅ/nm1;IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastTextView;->Q(Lׅ/nm1;ZII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/mi;->Q(Lׅ/nm1;ZII)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final S(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/mi;->S(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 2
    .line 3
    iget v0, v0, Lׅ/mi;->y:I

    .line 4
    .line 5
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/BusActionButton;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    iget-boolean v1, v0, Lׅ/mi;->A:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/mi;->В()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/mi;->A()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/mi;->A:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/mi;->B()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/BusActionButton;->onDetachedFromWindow()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onFinishTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lׅ/mi;->A:Z

    .line 8
    .line 9
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onStartTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/mi;->A:Z

    .line 8
    .line 9
    return-void
.end method
