.class public final Lcom/maxmpz/widget/base/BusActionPopupLayout;
.super Lׅ/l51;
.source "_"


# instance fields
.field public final l0:Lcom/maxmpz/widget/base/BusActionBehavior;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const/16 v6, 0x1c

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionPopupLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 8

    .line 2
    const/16 v6, 0x18

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionPopupLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 8

    .line 3
    const/16 v6, 0x10

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionPopupLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V
    .locals 9

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/l51;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    iget-boolean v0, p0, Lׅ/l51;->i0:Z

    if-nez v0, :cond_0

    .line 6
    new-instance v1, Lcom/maxmpz/widget/base/BusActionBehavior;

    const/4 v7, 0x0

    move-object v6, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    move v8, p5

    invoke-direct/range {v1 .. v8}, Lcom/maxmpz/widget/base/BusActionBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    iput-object v1, v6, Lcom/maxmpz/widget/base/BusActionPopupLayout;->l0:Lcom/maxmpz/widget/base/BusActionBehavior;

    return-void

    :cond_0
    move-object v6, p0

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p7, p6, 0x4

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_1

    const/4 p4, 0x0

    :cond_1
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_2

    const/4 p5, 0x1

    const/4 p6, 0x1

    :goto_0
    move p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_2
    move p6, p5

    goto :goto_0

    .line 7
    :goto_1
    invoke-direct/range {p1 .. p6}, Lcom/maxmpz/widget/base/BusActionPopupLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V

    return-void
.end method


# virtual methods
.method public final performClick()Z
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lcom/maxmpz/widget/base/BusActionPopupLayout;->l0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-static {v2, v1, v1, v1}, Lcom/maxmpz/widget/base/BusActionBehavior;->B(Lcom/maxmpz/widget/base/BusActionBehavior;ZZI)Z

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
