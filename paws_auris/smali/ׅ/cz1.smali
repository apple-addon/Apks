.class public final Lׅ/cz1;
.super Landroid/widget/TextView;
.source "_"


# instance fields
.field public final synthetic A:Lcom/viewpagerindicator/TabPageIndicator;

.field public B:I


# direct methods
.method public constructor <init>(Lcom/viewpagerindicator/TabPageIndicator;Landroid/content/Context;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/cz1;->A:Lcom/viewpagerindicator/TabPageIndicator;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    const v0, 0x7f010cbc

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p2, p1, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onMeasure(II)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/TextView;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/cz1;->A:Lcom/viewpagerindicator/TabPageIndicator;

    .line 5
    .line 6
    iget v0, p1, Lcom/viewpagerindicator/TabPageIndicator;->H:I

    .line 7
    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget p1, p1, Lcom/viewpagerindicator/TabPageIndicator;->H:I

    .line 15
    .line 16
    if-le v0, p1, :cond_0

    .line 17
    .line 18
    const/high16 v0, 0x40000000    # 2.0f

    .line 19
    .line 20
    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-super {p0, p1, p2}, Landroid/widget/TextView;->onMeasure(II)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
