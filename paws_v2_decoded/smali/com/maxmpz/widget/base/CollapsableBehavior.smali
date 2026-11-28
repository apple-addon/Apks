.class public Lcom/maxmpz/widget/base/CollapsableBehavior;
.super Lׅ/hm;
.source "_"

# interfaces
.implements Lׅ/jg;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 8

    .line 1
    instance-of v0, p5, Lׅ/dm;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lׅ/dm;

    .line 7
    .line 8
    :goto_0
    move-object v1, p0

    .line 9
    move-object v2, p1

    .line 10
    move-object v3, p2

    .line 11
    move v4, p3

    .line 12
    move v5, p4

    .line 13
    move-object v6, p5

    .line 14
    move-object v7, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    goto :goto_0

    .line 18
    :goto_1
    invoke-direct/range {v1 .. v7}, Lׅ/hm;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Lׅ/dm;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v6, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v6, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
