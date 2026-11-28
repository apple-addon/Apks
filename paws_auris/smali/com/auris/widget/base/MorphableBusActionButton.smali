.class public final Lcom/auris/widget/base/MorphableBusActionButton;
.super Lcom/auris/widget/base/BusActionButton;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/widget/base/MorphableBusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/16 v0, 0x10

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auris/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final V(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)Lcom/auris/widget/base/BusDisabledForStateBehavior;
    .locals 8

    .line 1
    new-instance v0, Lcom/auris/widget/base/MorphableBusStateBehavior;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    move-object v5, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move v7, p5

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/auris/widget/base/MorphableBusStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
