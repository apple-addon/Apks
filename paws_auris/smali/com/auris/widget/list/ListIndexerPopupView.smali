.class public final Lcom/auris/widget/list/ListIndexerPopupView;
.super Lcom/auris/widget/base/FastTextView;
.source "_"

# interfaces
.implements Lׅ/il0;
.implements Lׅ/xn1;


# instance fields
.field public final A0:I

.field public final B0:I

.field public C0:Z

.field public w0:I

.field public x0:Lcom/auris/widget/list/PowerList;

.field public y0:I

.field public final z0:Landroid/database/CharArrayBuffer;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    iput v1, p0, Lcom/auris/widget/list/ListIndexerPopupView;->y0:I

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lׅ/wa1;->L:[I

    .line 12
    .line 13
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1, v0, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iput p2, p0, Lcom/auris/widget/list/ListIndexerPopupView;->A0:I

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lcom/auris/widget/list/ListIndexerPopupView;->B0:I

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 31
    .line 32
    .line 33
    new-instance p1, Landroid/database/CharArrayBuffer;

    .line 34
    .line 35
    invoke-direct {p1, p2}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/auris/widget/list/ListIndexerPopupView;->z0:Landroid/database/CharArrayBuffer;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final V(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lׅ/pn1;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    check-cast v0, Lׅ/pn1;

    .line 10
    .line 11
    check-cast v0, Lcom/auris/widget/base/SceneFastLayout;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 14
    .line 15
    iget v1, p0, Lcom/auris/widget/list/ListIndexerPopupView;->w0:I

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const v1, 0x7f0d0134

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lׅ/bo1;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    iget-object v1, v1, Lׅ/bo1;->А:Lׅ/ex1;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iput v3, v1, Lׅ/ex1;->K:F

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iput v3, v1, Lׅ/ex1;->H:F

    .line 49
    .line 50
    :cond_0
    if-eqz p1, :cond_1

    .line 51
    .line 52
    new-array p1, v2, [I

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    const v2, 0x7f0d0146

    .line 56
    .line 57
    .line 58
    aput v2, p1, v1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const/4 p1, 0x0

    .line 62
    :goto_0
    const/high16 v1, 0x3e800000    # 0.25f

    .line 63
    .line 64
    invoke-virtual {v0, p0, p1, v1}, Lׅ/do1;->К(Landroid/view/View;[IF)Z

    .line 65
    .line 66
    .line 67
    :cond_2
    return-void
.end method
