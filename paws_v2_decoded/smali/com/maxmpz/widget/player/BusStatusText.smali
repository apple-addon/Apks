.class public final Lcom/maxmpz/widget/player/BusStatusText;
.super Lcom/maxmpz/widget/base/FastTextView;
.source "_"

# interfaces
.implements Lׅ/zw1;
.implements Lׅ/tx;


# instance fields
.field public final w0:Lׅ/mi;

.field public x0:I

.field public final y0:Lׅ/ni;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/BusStatusText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/BusStatusText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    new-instance v0, Lׅ/mi;

    move-object v5, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, Lׅ/mi;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/maxmpz/widget/base/FastTextView;)V

    move-object p1, v5

    iput-object v0, p1, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

    const/4 p2, -0x1

    .line 5
    iput p2, p1, Lcom/maxmpz/widget/player/BusStatusText;->x0:I

    move-object v4, v0

    .line 6
    new-instance v0, Lׅ/ni;

    const/4 v1, 0x2

    const/4 v2, 0x0

    .line 7
    const-class v3, Lkotlin/jvm/internal/ArrayIteratorKt;

    const-string v5, "updateMsgs"

    const-string v6, "getUpdateMsgs()[I"

    invoke-direct/range {v0 .. v6}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iput-object v0, p1, Lcom/maxmpz/widget/player/BusStatusText;->y0:Lׅ/ni;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 9
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/BusStatusText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final D0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final I0(Lׅ/nm1;IZ)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/base/FastTextView;->I0(Lׅ/nm1;IZ)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lׅ/mi;->I0(Lׅ/nm1;IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final K()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->x0:I

    .line 2
    .line 3
    return v0
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastTextView;->Q(Lׅ/nm1;ZII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 2
    .line 3
    iget v0, v0, Lׅ/mi;->y:I

    .line 4
    .line 5
    return v0
.end method

.method public final k0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/player/BusStatusText;->x0:I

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/BusStatusText;->w0:Lׅ/mi;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/mi;->A:Z

    .line 8
    .line 9
    return-void
.end method
