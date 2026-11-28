.class public final Lcom/auris/widget/player/BusStatusText;
.super Lcom/auris/widget/base/FastTextView;
.source "_"

# interfaces
.implements Lׅ/gx1;
.implements Lׅ/gz;


# instance fields
.field public final w0:Lׅ/mi;

.field public x0:I

.field public final y0:Lׅ/ni;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/widget/player/BusStatusText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 8

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    new-instance v5, Lׅ/mi;

    invoke-direct {v5, p1, p2, p3, p0}, Lׅ/mi;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/auris/widget/base/FastTextView;)V

    iput-object v5, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

    const/4 p1, -0x1

    .line 4
    iput p1, p0, Lcom/auris/widget/player/BusStatusText;->x0:I

    .line 5
    new-instance v1, Lׅ/ni;

    const/4 v2, 0x2

    const/4 v3, 0x0

    .line 6
    const-class v4, Lkotlin/jvm/internal/ArrayIteratorKt;

    const-string v6, "updateMsgs"

    const-string v7, "getUpdateMsgs()[I"

    invoke-direct/range {v1 .. v7}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iput-object v1, p0, Lcom/auris/widget/player/BusStatusText;->y0:Lׅ/ni;

    return-void
.end method


# virtual methods
.method public final C0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final H0(Lׅ/zn1;IZ)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auris/widget/base/FastTextView;->H0(Lׅ/zn1;IZ)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lׅ/mi;->H0(Lׅ/zn1;IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final K()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/widget/player/BusStatusText;->x0:I

    .line 2
    .line 3
    return v0
.end method

.method public final N(Lׅ/zn1;ZII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/auris/widget/base/FastTextView;->N(Lׅ/zn1;ZII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 2
    .line 3
    iget v0, v0, Lׅ/mi;->y:I

    .line 4
    .line 5
    return v0
.end method

.method public final j0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auris/widget/player/BusStatusText;->x0:I

    .line 2
    .line 3
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/auris/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/mi;->A:Z

    .line 8
    .line 9
    return-void
.end method
