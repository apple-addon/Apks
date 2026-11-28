.class public final Lcom/auris/widget/base/BusActionPopupLayout;
.super Lׅ/p61;
.source "_"


# instance fields
.field public final l0:Lcom/auris/widget/base/BusActionBehavior;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/16 v0, 0x1c

    invoke-direct {p0, p1, p2, v0}, Lcom/auris/widget/base/BusActionPopupLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 8

    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_0

    const/4 p3, 0x0

    const/4 v3, 0x0

    goto :goto_0

    :cond_0
    const p3, 0x7f010866

    const v3, 0x7f010866

    :goto_0
    const/4 v4, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v3, v4}, Lׅ/p61;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    iget-boolean p3, p0, Lׅ/p61;->i0:Z

    if-nez p3, :cond_1

    .line 4
    new-instance v0, Lcom/auris/widget/base/BusActionBehavior;

    const/4 v6, 0x0

    const/4 v7, 0x1

    move-object v5, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v7}, Lcom/auris/widget/base/BusActionBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    iput-object v0, v5, Lcom/auris/widget/base/BusActionPopupLayout;->l0:Lcom/auris/widget/base/BusActionBehavior;

    return-void

    :cond_1
    move-object v5, p0

    return-void
.end method


# virtual methods
.method public final performClick()Z
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/auris/widget/base/В;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lcom/auris/widget/base/BusActionPopupLayout;->l0:Lcom/auris/widget/base/BusActionBehavior;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-static {v2, v1, v1, v1}, Lcom/auris/widget/base/BusActionBehavior;->B(Lcom/auris/widget/base/BusActionBehavior;ZZI)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-nez v2, :cond_2

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    return v1

    .line 22
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 23
    return v0
.end method
