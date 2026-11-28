.class public final Lcom/maxmpz/widget/base/AAScrollingBehavior;
.super Lׅ/z;
.source "_"

# interfaces
.implements Lׅ/jg;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p5, Lcom/maxmpz/widget/base/FastLayout;

    .line 7
    .line 8
    invoke-direct {p0, p5}, Lׅ/z;-><init>(Lcom/maxmpz/widget/base/FastLayout;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lׅ/m91;->A:[I

    .line 12
    .line 13
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x1

    .line 18
    invoke-virtual {p0, p1, p2}, Lׅ/gn1;->h(Landroid/content/res/TypedArray;I)V

    .line 19
    .line 20
    .line 21
    const/high16 p2, -0x1000000

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    iput p2, p0, Lׅ/gn1;->o:I

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 31
    .line 32
    .line 33
    iput-object p0, p5, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

    .line 34
    .line 35
    invoke-virtual {p5, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 39
    .line 40
    .line 41
    iput-object p0, p5, Lcom/maxmpz/widget/base/FastLayout;->p:Lׅ/gn1;

    .line 42
    .line 43
    iput-object p0, p5, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 44
    .line 45
    invoke-virtual {p0, p3}, Lׅ/gn1;->g(I)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
