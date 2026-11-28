.class public final Lcom/maxmpz/widget/base/BusStateEnabledActionButton;
.super Lcom/maxmpz/widget/base/BusActionButton;
.source "_"


# instance fields
.field public final G0:Lׅ/ki;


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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 14

    const/16 v6, 0x10

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    .line 3
    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 4
    new-instance v8, Lׅ/ki;

    move-object v13, p0

    move-object v9, p1

    move-object/from16 v10, p2

    move/from16 v11, p3

    move/from16 v12, p4

    invoke-direct/range {v8 .. v13}, Lׅ/ki;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V

    iput-object v8, p0, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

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

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final S(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ki;->S(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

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
    invoke-super {p0}, Lcom/maxmpz/widget/base/BusActionButton;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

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
    iget-object v0, p0, Lcom/maxmpz/widget/base/BusStateEnabledActionButton;->G0:Lׅ/ki;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ki;->B()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/maxmpz/widget/base/BusActionButton;->onDetachedFromWindow()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
