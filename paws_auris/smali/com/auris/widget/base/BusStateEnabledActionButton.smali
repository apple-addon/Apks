.class public final Lcom/auris/widget/base/BusStateEnabledActionButton;
.super Lcom/auris/widget/base/BusActionButton;
.source "_"


# instance fields
.field public final G0:Lׅ/ki;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    const/4 v4, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v4, v0}, Lcom/auris/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lׅ/ki;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    move-object v6, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    invoke-direct/range {v1 .. v6}, Lׅ/ki;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, v6, Lcom/auris/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final R(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ki;->R(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ki;->x:I

    .line 4
    .line 5
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auris/widget/base/BusActionButton;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/ki;->В()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ki;->B()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/auris/widget/base/BusActionButton;->onDetachedFromWindow()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
