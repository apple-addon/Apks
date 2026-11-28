.class public Lcom/auris/widget/player/BusStatusTextButton;
.super Lcom/auris/widget/base/BusActionButton;
.source "_"


# instance fields
.field public final G0:Lׅ/mi;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auris/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lׅ/mi;

    .line 8
    .line 9
    invoke-direct {v0, p1, p2, v1, p0}, Lׅ/mi;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/auris/widget/base/FastTextView;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final H0(Lׅ/zn1;IZ)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auris/widget/base/FastTextView;->H0(Lׅ/zn1;IZ)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lׅ/mi;->H0(Lׅ/zn1;IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final N(Lׅ/zn1;ZII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/auris/widget/base/FastTextView;->N(Lׅ/zn1;ZII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/mi;->N(Lׅ/zn1;ZII)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final R(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/mi;->R(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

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
    invoke-super {p0}, Lcom/auris/widget/base/BusActionButton;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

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
    invoke-super {p0}, Lcom/auris/widget/base/BusActionButton;->onDetachedFromWindow()V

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusTextButton;->G0:Lׅ/mi;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/mi;->A:Z

    .line 8
    .line 9
    return-void
.end method
