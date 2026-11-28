.class public final Lׅ/px0;
.super Lׅ/aj0;
.source "_"


# instance fields
.field public final P:Landroid/content/Context;

.field public final p:Lׅ/s51;

.field public final О:[Lׅ/s51;

.field public р:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0}, Lׅ/aj0;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lׅ/px0;->P:Landroid/content/Context;

    .line 9
    .line 10
    new-instance p1, Lׅ/s51;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p1, v0}, Lׅ/s51;-><init>(Z)V

    .line 14
    .line 15
    .line 16
    const/4 v1, -0x4

    .line 17
    iput v1, p1, Lׅ/s51;->В:I

    .line 18
    .line 19
    iput-object p1, p0, Lׅ/px0;->p:Lׅ/s51;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    new-array v1, v1, [Lׅ/s51;

    .line 23
    .line 24
    aput-object p1, v1, v0

    .line 25
    .line 26
    iput-object v1, p0, Lׅ/px0;->О:[Lׅ/s51;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final e()[Lׅ/s51;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/px0;->О:[Lׅ/s51;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(IIIILׅ/ej0;)V
    .locals 4

    .line 1
    iget-boolean p2, p0, Lׅ/px0;->р:Z

    .line 2
    .line 3
    iget-object p3, p0, Lׅ/px0;->p:Lׅ/s51;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    new-instance p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 8
    .line 9
    iget-object p4, p0, Lׅ/px0;->P:Landroid/content/Context;

    .line 10
    .line 11
    const/4 p5, 0x0

    .line 12
    const v0, 0x7f01037a

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {p2, p4, p5, v0, v1}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 17
    .line 18
    .line 19
    const v0, 0x7f0d01a7

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v0}, Landroid/view/View;->setId(I)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Lcom/maxmpz/widget/base/ProgressBar;

    .line 26
    .line 27
    const v2, 0x7f01037e

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, p4, p5, v2, v1}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lׅ/f30;

    .line 34
    .line 35
    invoke-direct {v3, p4, p5, v2, v1}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 39
    .line 40
    .line 41
    const p4, 0x7f040069

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, p2, p4}, Lׅ/s51;->A(Landroid/view/View;I)V

    .line 45
    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    iput-boolean p2, p0, Lׅ/px0;->р:Z

    .line 49
    .line 50
    :cond_0
    invoke-virtual {p3, p1}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object p2, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 55
    .line 56
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 57
    .line 58
    iget p4, p2, Landroid/graphics/Rect;->top:I

    .line 59
    .line 60
    iget p5, p2, Landroid/graphics/Rect;->right:I

    .line 61
    .line 62
    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    .line 63
    .line 64
    invoke-virtual {p1, p3, p4, p5, p2}, Lׅ/bj0;->у(IIII)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
