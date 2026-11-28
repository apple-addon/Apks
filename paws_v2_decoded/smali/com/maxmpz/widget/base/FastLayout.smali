.class public Lcom/maxmpz/widget/base/FastLayout;
.super Landroid/view/ViewGroup;
.source "_"

# interfaces
.implements Lׅ/p61;
.implements Lׅ/ty0;
.implements Lׅ/wa2;
.implements Lׅ/d80;


# static fields
.field public static final r:I

.field public static final s:Landroid/graphics/RectF;


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public H:I

.field public K:I

.field public O:Lׅ/gn1;

.field public P:I

.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:Lׅ/bx;

.field public g:Lׅ/bx;

.field public h:[Lׅ/e30;

.field public i:Ljava/lang/Object;

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:Landroid/view/WindowInsets;

.field public o:I

.field public p:Lׅ/gn1;

.field public q:Lׅ/xt;

.field public x:I

.field public y:I

.field public О:Lׅ/uy0;

.field public Р:I

.field public С:I

.field public о:I

.field public р:I

.field public с:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-static {v0}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    sput v0, Lcom/maxmpz/widget/base/FastLayout;->r:I

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/RectF;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/maxmpz/widget/base/FastLayout;->s:Landroid/graphics/RectF;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, 0x1

    .line 4
    iput p1, p0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lcom/maxmpz/widget/base/FastLayout;->K:I

    const/high16 p1, -0x80000000

    .line 6
    iput p1, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    return-void
.end method

.method public static i1(Landroid/view/View;I)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v1, :cond_3

    .line 9
    .line 10
    and-int/lit16 p1, p1, 0x80

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    instance-of p1, p0, Lׅ/c30;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p0, Lׅ/c30;

    .line 20
    .line 21
    invoke-interface {p0}, Lׅ/c30;->y0()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    instance-of p1, p0, Landroid/widget/TextView;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    check-cast p0, Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/widget/TextView;->length()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    :goto_0
    if-eqz p0, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    return v0

    .line 45
    :cond_3
    :goto_1
    return v2
.end method

.method public static n1(IIIIZZII)I
    .locals 1

    .line 1
    and-int/lit8 p0, p0, 0x7

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_3

    .line 5
    .line 6
    const/4 v0, 0x5

    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    if-nez p4, :cond_0

    .line 10
    .line 11
    if-nez p5, :cond_0

    .line 12
    .line 13
    add-int/2addr p2, p6

    .line 14
    :cond_0
    return p2

    .line 15
    :cond_1
    if-nez p4, :cond_2

    .line 16
    .line 17
    sub-int/2addr p3, p1

    .line 18
    if-nez p5, :cond_2

    .line 19
    .line 20
    sub-int/2addr p3, p7

    .line 21
    :cond_2
    return p3

    .line 22
    :cond_3
    if-nez p4, :cond_5

    .line 23
    .line 24
    sub-int/2addr p3, p2

    .line 25
    sub-int/2addr p3, p1

    .line 26
    div-int/lit8 p3, p3, 0x2

    .line 27
    .line 28
    add-int/2addr p3, p2

    .line 29
    if-nez p5, :cond_4

    .line 30
    .line 31
    sub-int/2addr p6, p7

    .line 32
    add-int/2addr p6, p3

    .line 33
    return p6

    .line 34
    :cond_4
    return p3

    .line 35
    :cond_5
    sub-int/2addr p3, p2

    .line 36
    div-int/lit8 p3, p3, 0x2

    .line 37
    .line 38
    add-int/2addr p3, p2

    .line 39
    return p3
.end method

.method public static o1(IIIIZZII)I
    .locals 1

    .line 1
    and-int/lit8 p0, p0, 0x70

    .line 2
    .line 3
    const/16 v0, 0x10

    .line 4
    .line 5
    if-eq p0, v0, :cond_3

    .line 6
    .line 7
    const/16 v0, 0x50

    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    if-nez p4, :cond_0

    .line 12
    .line 13
    if-nez p5, :cond_0

    .line 14
    .line 15
    add-int/2addr p2, p6

    .line 16
    :cond_0
    return p2

    .line 17
    :cond_1
    if-nez p4, :cond_2

    .line 18
    .line 19
    sub-int/2addr p3, p1

    .line 20
    if-nez p5, :cond_2

    .line 21
    .line 22
    sub-int/2addr p3, p7

    .line 23
    :cond_2
    return p3

    .line 24
    :cond_3
    if-nez p4, :cond_5

    .line 25
    .line 26
    sub-int/2addr p3, p2

    .line 27
    sub-int/2addr p3, p1

    .line 28
    div-int/lit8 p3, p3, 0x2

    .line 29
    .line 30
    add-int/2addr p3, p2

    .line 31
    if-nez p5, :cond_4

    .line 32
    .line 33
    sub-int/2addr p6, p7

    .line 34
    add-int/2addr p6, p3

    .line 35
    return p6

    .line 36
    :cond_4
    return p3

    .line 37
    :cond_5
    sub-int/2addr p3, p2

    .line 38
    div-int/lit8 p3, p3, 0x2

    .line 39
    .line 40
    add-int/2addr p3, p2

    .line 41
    return p3
.end method

.method public static s1(IIZF)I
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    int-to-float p0, p0

    .line 4
    mul-float p0, p0, p3

    .line 5
    .line 6
    const/high16 p2, 0x3f000000    # 0.5f

    .line 7
    .line 8
    add-float/2addr p0, p2

    .line 9
    float-to-int p0, p0

    .line 10
    :cond_0
    sget p2, Lcom/maxmpz/widget/base/FastLayout;->r:I

    .line 11
    .line 12
    not-int p3, p2

    .line 13
    and-int/2addr p0, p3

    .line 14
    and-int/2addr p1, p2

    .line 15
    or-int/2addr p0, p1

    .line 16
    return p0
.end method

.method public static t1(Landroid/view/View;Lׅ/f30;IIIIII)V
    .locals 1

    .line 1
    const/high16 v0, 0x300000

    .line 2
    .line 3
    and-int/2addr v0, p2

    .line 4
    if-eqz v0, :cond_7

    .line 5
    .line 6
    const/high16 v0, 0x200000

    .line 7
    .line 8
    and-int/2addr p2, v0

    .line 9
    const/high16 v0, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-eqz p2, :cond_3

    .line 12
    .line 13
    const/16 p2, 0xa

    .line 14
    .line 15
    and-int/lit8 p3, p7, 0xa

    .line 16
    .line 17
    if-eq p3, p2, :cond_7

    .line 18
    .line 19
    invoke-static {p4}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-ne p2, v0, :cond_7

    .line 24
    .line 25
    invoke-static {p4}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    add-int/2addr p3, p2

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    add-int/2addr p2, p3

    .line 39
    iget p3, p1, Lׅ/f30;->P:I

    .line 40
    .line 41
    if-le p2, p3, :cond_0

    .line 42
    .line 43
    :goto_0
    move p2, p3

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    iget p3, p1, Lׅ/f30;->p:I

    .line 46
    .line 47
    if-ge p2, p3, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :goto_1
    iget p3, p1, Lׅ/f30;->g:I

    .line 51
    .line 52
    sub-int/2addr p5, p3

    .line 53
    iget p1, p1, Lׅ/f30;->i:I

    .line 54
    .line 55
    sub-int/2addr p5, p1

    .line 56
    if-le p2, p5, :cond_2

    .line 57
    .line 58
    move p2, p5

    .line 59
    :cond_2
    or-int p6, p2, v0

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_3
    const/4 p2, 0x5

    .line 63
    and-int/lit8 p5, p7, 0x5

    .line 64
    .line 65
    if-eq p5, p2, :cond_7

    .line 66
    .line 67
    invoke-static {p6}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-ne p2, v0, :cond_7

    .line 72
    .line 73
    invoke-static {p6}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 78
    .line 79
    .line 80
    move-result p4

    .line 81
    add-int/2addr p4, p2

    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    add-int/2addr p2, p4

    .line 87
    iget p4, p1, Lׅ/f30;->Р:I

    .line 88
    .line 89
    if-le p2, p4, :cond_4

    .line 90
    .line 91
    :goto_2
    move p2, p4

    .line 92
    goto :goto_3

    .line 93
    :cond_4
    iget p4, p1, Lׅ/f30;->р:I

    .line 94
    .line 95
    if-ge p2, p4, :cond_5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    :goto_3
    iget p4, p1, Lׅ/f30;->f:I

    .line 99
    .line 100
    sub-int/2addr p3, p4

    .line 101
    iget p1, p1, Lׅ/f30;->h:I

    .line 102
    .line 103
    sub-int/2addr p3, p1

    .line 104
    if-le p2, p3, :cond_6

    .line 105
    .line 106
    move p2, p3

    .line 107
    :cond_6
    or-int p4, p2, v0

    .line 108
    .line 109
    :cond_7
    :goto_4
    invoke-virtual {p0, p4, p6}, Landroid/view/View;->measure(II)V

    .line 110
    .line 111
    .line 112
    return-void
.end method


# virtual methods
.method public T()Landroid/view/WindowInsets;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->n:Landroid/view/WindowInsets;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Lׅ/wa2;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    check-cast v0, Lׅ/wa2;

    .line 15
    .line 16
    invoke-interface {v0}, Lׅ/wa2;->T()Landroid/view/WindowInsets;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/f30;

    .line 2
    .line 3
    return p1
.end method

.method public final computeHorizontalScrollExtent()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/ViewGroup;->computeHorizontalScrollExtent()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, v0, Lׅ/gn1;->р:I

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    iget v0, v0, Lׅ/gn1;->K:I

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sub-int/2addr v1, v0

    .line 20
    :cond_0
    return v1

    .line 21
    :cond_1
    invoke-super {p0}, Landroid/view/ViewGroup;->computeHorizontalScrollExtent()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public final computeHorizontalScrollOffset()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :cond_0
    return v0
.end method

.method public final computeHorizontalScrollRange()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 2
    .line 3
    return v0
.end method

.method public final computeVerticalScrollExtent()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/ViewGroup;->computeVerticalScrollExtent()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, v0, Lׅ/gn1;->р:I

    .line 10
    .line 11
    const/16 v3, 0x1000

    .line 12
    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    iget v0, v0, Lׅ/gn1;->K:I

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sub-int/2addr v1, v0

    .line 22
    :cond_0
    return v1

    .line 23
    :cond_1
    invoke-super {p0}, Landroid/view/ViewGroup;->computeVerticalScrollExtent()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    return v0
.end method

.method public final computeVerticalScrollOffset()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :cond_0
    return v0
.end method

.method public final computeVerticalScrollRange()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 2
    .line 3
    return v0
.end method

.method public final d1(Landroid/view/View;Lׅ/f30;IIIII)Z
    .locals 14

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    move/from16 v0, p3

    .line 4
    .line 5
    const v2, -0xa001

    .line 6
    .line 7
    .line 8
    and-int v3, v0, v2

    .line 9
    .line 10
    iput v3, v1, Lׅ/f30;->C:I

    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/maxmpz/widget/base/FastLayout;->i1(Landroid/view/View;I)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x1

    .line 17
    const/4 v9, 0x0

    .line 18
    if-eqz v3, :cond_2

    .line 19
    .line 20
    iget v5, v1, Lׅ/f30;->С:I

    .line 21
    .line 22
    and-int/lit8 v5, v5, 0x8

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    const/16 v5, 0x2000

    .line 27
    .line 28
    const/4 v6, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const v5, 0xa000

    .line 31
    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    :goto_0
    iget v7, v1, Lׅ/f30;->C:I

    .line 35
    .line 36
    or-int/2addr v5, v7

    .line 37
    iput v5, v1, Lׅ/f30;->C:I

    .line 38
    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v5, 0x0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :goto_1
    const/4 v5, 0x1

    .line 45
    :goto_2
    and-int/lit16 v0, v0, 0x1000

    .line 46
    .line 47
    if-nez v0, :cond_9

    .line 48
    .line 49
    iget v10, v1, Lׅ/f30;->C:I

    .line 50
    .line 51
    and-int v4, v10, v2

    .line 52
    .line 53
    iput v4, v1, Lׅ/f30;->C:I

    .line 54
    .line 55
    if-nez v5, :cond_3

    .line 56
    .line 57
    iput v9, v1, Lׅ/f30;->f:I

    .line 58
    .line 59
    iput v9, v1, Lׅ/f30;->g:I

    .line 60
    .line 61
    iput v9, v1, Lׅ/f30;->i:I

    .line 62
    .line 63
    iput v9, v1, Lׅ/f30;->h:I

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    iget v0, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iput v0, v1, Lׅ/f30;->f:I

    .line 73
    .line 74
    iget v0, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    iput v0, v1, Lׅ/f30;->g:I

    .line 81
    .line 82
    iget v0, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 83
    .line 84
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iput v0, v1, Lׅ/f30;->i:I

    .line 89
    .line 90
    iget v0, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    iput v0, v1, Lׅ/f30;->h:I

    .line 97
    .line 98
    :goto_3
    iget v5, p0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 99
    .line 100
    iget v11, p0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 101
    .line 102
    iget v6, p0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 103
    .line 104
    iget v12, p0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 105
    .line 106
    if-nez v3, :cond_4

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    move-object v0, p0

    .line 110
    move-object v8, p1

    .line 111
    move/from16 v2, p4

    .line 112
    .line 113
    move/from16 v3, p5

    .line 114
    .line 115
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/widget/base/FastLayout;->h1(Lׅ/f30;IIIIIZLandroid/view/View;)I

    .line 116
    .line 117
    .line 118
    move-result v13

    .line 119
    move-object/from16 v1, p2

    .line 120
    .line 121
    move/from16 v2, p6

    .line 122
    .line 123
    move/from16 v3, p7

    .line 124
    .line 125
    move v5, v11

    .line 126
    move v6, v12

    .line 127
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->g1(Lׅ/f30;IIIIIZ)I

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    move-object v0, p1

    .line 132
    move/from16 v3, p4

    .line 133
    .line 134
    move/from16 v5, p6

    .line 135
    .line 136
    move v2, v4

    .line 137
    move v4, v13

    .line 138
    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->t1(Landroid/view/View;Lׅ/f30;IIIIII)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    goto :goto_4

    .line 150
    :cond_4
    const/4 p1, 0x0

    .line 151
    const/4 v0, 0x0

    .line 152
    :goto_4
    iput v0, v1, Lׅ/f30;->l:I

    .line 153
    .line 154
    iput p1, v1, Lׅ/f30;->m:I

    .line 155
    .line 156
    iget v2, v1, Lׅ/f30;->f:I

    .line 157
    .line 158
    add-int/2addr v2, v0

    .line 159
    iget v0, v1, Lׅ/f30;->h:I

    .line 160
    .line 161
    add-int/2addr v2, v0

    .line 162
    and-int/lit16 v0, v10, 0x400

    .line 163
    .line 164
    if-eqz v0, :cond_5

    .line 165
    .line 166
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 167
    .line 168
    add-int/2addr v0, v2

    .line 169
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_5
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 173
    .line 174
    add-int/2addr v0, v2

    .line 175
    iget v2, p0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 176
    .line 177
    if-le v0, v2, :cond_6

    .line 178
    .line 179
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 180
    .line 181
    :cond_6
    :goto_5
    iget v0, v1, Lׅ/f30;->g:I

    .line 182
    .line 183
    add-int/2addr v0, p1

    .line 184
    iget p1, v1, Lׅ/f30;->i:I

    .line 185
    .line 186
    add-int/2addr v0, p1

    .line 187
    and-int/lit16 p1, v10, 0x800

    .line 188
    .line 189
    if-eqz p1, :cond_7

    .line 190
    .line 191
    iget p1, p0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 192
    .line 193
    add-int/2addr p1, v0

    .line 194
    iput p1, p0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 195
    .line 196
    return v9

    .line 197
    :cond_7
    iget p1, p0, Lcom/maxmpz/widget/base/FastLayout;->с:I

    .line 198
    .line 199
    add-int/2addr p1, v0

    .line 200
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 201
    .line 202
    if-le p1, v0, :cond_8

    .line 203
    .line 204
    iput p1, p0, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 205
    .line 206
    :cond_8
    return v9

    .line 207
    :cond_9
    xor-int/lit8 p1, v3, 0x1

    .line 208
    .line 209
    return p1
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->p:Lׅ/gn1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/gn1;->b(Landroid/graphics/Canvas;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final e1(Lׅ/f30;IIIIIII)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p7

    .line 6
    .line 7
    const/high16 v3, 0x800000

    .line 8
    .line 9
    and-int v3, p2, v3

    .line 10
    .line 11
    const/4 v4, 0x5

    .line 12
    const/high16 v5, 0x1000000

    .line 13
    .line 14
    const/high16 v7, 0x80000

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    if-eqz v3, :cond_4

    .line 18
    .line 19
    or-int v3, p2, v5

    .line 20
    .line 21
    sub-int v9, p4, p3

    .line 22
    .line 23
    if-lez p5, :cond_1

    .line 24
    .line 25
    if-ge v9, v2, :cond_1

    .line 26
    .line 27
    iget v9, v1, Lׅ/f30;->X:I

    .line 28
    .line 29
    and-int/lit8 v9, v9, 0x7

    .line 30
    .line 31
    if-eq v9, v4, :cond_0

    .line 32
    .line 33
    iget v9, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 34
    .line 35
    iput v9, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 36
    .line 37
    iget v10, v1, Lׅ/f30;->f:I

    .line 38
    .line 39
    add-int/2addr v9, v10

    .line 40
    iput v9, v1, Lׅ/f30;->j:I

    .line 41
    .line 42
    add-int/2addr v9, v2

    .line 43
    iput v9, v1, Lׅ/f30;->l:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget v9, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 47
    .line 48
    iput v9, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 49
    .line 50
    iget v10, v1, Lׅ/f30;->h:I

    .line 51
    .line 52
    add-int/2addr v9, v10

    .line 53
    iput v9, v1, Lׅ/f30;->l:I

    .line 54
    .line 55
    sub-int/2addr v9, v2

    .line 56
    iput v9, v1, Lׅ/f30;->j:I

    .line 57
    .line 58
    :goto_0
    iget v9, v0, Lcom/maxmpz/widget/base/FastLayout;->x:I

    .line 59
    .line 60
    iget v10, v1, Lׅ/f30;->g:I

    .line 61
    .line 62
    add-int/2addr v10, v9

    .line 63
    iput v10, v1, Lׅ/f30;->k:I

    .line 64
    .line 65
    add-int v10, v10, p8

    .line 66
    .line 67
    iput v10, v1, Lׅ/f30;->m:I

    .line 68
    .line 69
    iput v9, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 70
    .line 71
    :cond_1
    and-int v9, v3, v7

    .line 72
    .line 73
    if-nez v9, :cond_2

    .line 74
    .line 75
    const/4 v9, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    const/4 v9, 0x0

    .line 78
    :goto_1
    iget v10, v1, Lׅ/f30;->m:I

    .line 79
    .line 80
    if-eqz v9, :cond_3

    .line 81
    .line 82
    iget v9, v1, Lׅ/f30;->i:I

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    const/4 v9, 0x0

    .line 86
    :goto_2
    add-int/2addr v10, v9

    .line 87
    iget v9, v0, Lcom/maxmpz/widget/base/FastLayout;->x:I

    .line 88
    .line 89
    if-le v10, v9, :cond_5

    .line 90
    .line 91
    iput v10, v0, Lcom/maxmpz/widget/base/FastLayout;->x:I

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move/from16 v3, p2

    .line 95
    .line 96
    :cond_5
    :goto_3
    iget v9, v1, Lׅ/f30;->l:I

    .line 97
    .line 98
    const/high16 v10, -0x80000000

    .line 99
    .line 100
    if-eq v9, v10, :cond_6

    .line 101
    .line 102
    iget v11, v1, Lׅ/f30;->h:I

    .line 103
    .line 104
    add-int/2addr v11, v9

    .line 105
    iget v12, v0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 106
    .line 107
    if-le v11, v12, :cond_7

    .line 108
    .line 109
    iput v11, v0, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_6
    const/4 v11, 0x0

    .line 113
    :cond_7
    :goto_4
    iget v12, v1, Lׅ/f30;->m:I

    .line 114
    .line 115
    if-eq v12, v10, :cond_9

    .line 116
    .line 117
    and-int v13, v3, v7

    .line 118
    .line 119
    if-nez v13, :cond_8

    .line 120
    .line 121
    iget v13, v1, Lׅ/f30;->i:I

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_8
    const/4 v13, 0x0

    .line 125
    :goto_5
    add-int/2addr v13, v12

    .line 126
    iget v14, v0, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 127
    .line 128
    if-le v13, v14, :cond_a

    .line 129
    .line 130
    iput v13, v0, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_9
    const/4 v13, 0x0

    .line 134
    :cond_a
    :goto_6
    const/high16 v14, -0x780000

    .line 135
    .line 136
    and-int/2addr v14, v3

    .line 137
    if-eqz v14, :cond_39

    .line 138
    .line 139
    and-int/2addr v7, v3

    .line 140
    if-nez v7, :cond_b

    .line 141
    .line 142
    const/4 v14, 0x1

    .line 143
    goto :goto_7

    .line 144
    :cond_b
    const/4 v14, 0x0

    .line 145
    :goto_7
    const/high16 v15, 0x10000000

    .line 146
    .line 147
    and-int/2addr v15, v3

    .line 148
    const/high16 v16, 0x1000000

    .line 149
    .line 150
    const/4 v5, -0x1

    .line 151
    if-eqz v15, :cond_c

    .line 152
    .line 153
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 154
    .line 155
    iput v2, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 156
    .line 157
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 158
    .line 159
    iput v2, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 160
    .line 161
    goto/16 :goto_f

    .line 162
    .line 163
    :cond_c
    const/high16 v15, 0x4000000

    .line 164
    .line 165
    and-int/2addr v15, v3

    .line 166
    if-eqz v15, :cond_f

    .line 167
    .line 168
    iget v2, v1, Lׅ/f30;->X:I

    .line 169
    .line 170
    and-int/lit8 v2, v2, 0x7

    .line 171
    .line 172
    if-eq v2, v4, :cond_e

    .line 173
    .line 174
    iget v2, v1, Lׅ/f30;->B:I

    .line 175
    .line 176
    if-ne v2, v5, :cond_d

    .line 177
    .line 178
    and-int/lit8 v2, v3, 0x1

    .line 179
    .line 180
    if-nez v2, :cond_d

    .line 181
    .line 182
    iget v2, v1, Lׅ/f30;->A:I

    .line 183
    .line 184
    if-ne v2, v5, :cond_e

    .line 185
    .line 186
    and-int/lit8 v2, v3, 0x2

    .line 187
    .line 188
    if-eqz v2, :cond_d

    .line 189
    .line 190
    goto :goto_8

    .line 191
    :cond_d
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 192
    .line 193
    iput v2, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 194
    .line 195
    goto :goto_f

    .line 196
    :cond_e
    :goto_8
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 197
    .line 198
    iput v2, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 199
    .line 200
    goto :goto_f

    .line 201
    :cond_f
    and-int v15, v3, v16

    .line 202
    .line 203
    if-eqz v15, :cond_17

    .line 204
    .line 205
    iget v15, v1, Lׅ/f30;->X:I

    .line 206
    .line 207
    and-int/lit8 v15, v15, 0x7

    .line 208
    .line 209
    if-eq v15, v4, :cond_12

    .line 210
    .line 211
    iget v15, v1, Lׅ/f30;->B:I

    .line 212
    .line 213
    if-ne v15, v5, :cond_10

    .line 214
    .line 215
    and-int/lit8 v15, v3, 0x1

    .line 216
    .line 217
    if-nez v15, :cond_10

    .line 218
    .line 219
    iget v15, v1, Lׅ/f30;->A:I

    .line 220
    .line 221
    if-ne v15, v5, :cond_12

    .line 222
    .line 223
    and-int/lit8 v15, v3, 0x2

    .line 224
    .line 225
    if-eqz v15, :cond_10

    .line 226
    .line 227
    goto :goto_a

    .line 228
    :cond_10
    if-eqz v14, :cond_11

    .line 229
    .line 230
    move v15, v11

    .line 231
    goto :goto_9

    .line 232
    :cond_11
    move v15, v9

    .line 233
    :goto_9
    iput v15, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 234
    .line 235
    const/4 v6, 0x1

    .line 236
    goto :goto_c

    .line 237
    :cond_12
    :goto_a
    iget v15, v1, Lׅ/f30;->j:I

    .line 238
    .line 239
    if-eqz v14, :cond_13

    .line 240
    .line 241
    iget v6, v1, Lׅ/f30;->f:I

    .line 242
    .line 243
    goto :goto_b

    .line 244
    :cond_13
    const/4 v6, 0x0

    .line 245
    :goto_b
    sub-int/2addr v15, v6

    .line 246
    iput v15, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 247
    .line 248
    const/4 v6, 0x0

    .line 249
    :goto_c
    and-int v15, v3, v10

    .line 250
    .line 251
    if-eqz v15, :cond_16

    .line 252
    .line 253
    iget v15, v0, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 254
    .line 255
    sub-int/2addr v15, v2

    .line 256
    iput v15, v0, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 257
    .line 258
    if-eqz v14, :cond_14

    .line 259
    .line 260
    iget v2, v1, Lׅ/f30;->f:I

    .line 261
    .line 262
    iget v6, v1, Lׅ/f30;->h:I

    .line 263
    .line 264
    add-int/2addr v2, v6

    .line 265
    sub-int/2addr v15, v2

    .line 266
    iput v15, v0, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 267
    .line 268
    goto :goto_e

    .line 269
    :cond_14
    if-eqz v6, :cond_15

    .line 270
    .line 271
    iget v2, v1, Lׅ/f30;->f:I

    .line 272
    .line 273
    goto :goto_d

    .line 274
    :cond_15
    iget v2, v1, Lׅ/f30;->h:I

    .line 275
    .line 276
    :goto_d
    sub-int/2addr v15, v2

    .line 277
    iput v15, v0, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 278
    .line 279
    :goto_e
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 280
    .line 281
    if-gez v2, :cond_16

    .line 282
    .line 283
    iput v8, v0, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 284
    .line 285
    :cond_16
    const/4 v2, 0x1

    .line 286
    goto :goto_10

    .line 287
    :cond_17
    :goto_f
    const/4 v2, 0x0

    .line 288
    :goto_10
    const/high16 v6, 0x20000000

    .line 289
    .line 290
    and-int/2addr v6, v3

    .line 291
    const/16 v15, 0x50

    .line 292
    .line 293
    if-eqz v6, :cond_18

    .line 294
    .line 295
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->b:I

    .line 296
    .line 297
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 298
    .line 299
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->с:I

    .line 300
    .line 301
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 302
    .line 303
    goto/16 :goto_18

    .line 304
    .line 305
    :cond_18
    const/high16 v6, 0x8000000

    .line 306
    .line 307
    and-int/2addr v6, v3

    .line 308
    if-eqz v6, :cond_1b

    .line 309
    .line 310
    iget v6, v1, Lׅ/f30;->X:I

    .line 311
    .line 312
    and-int/lit8 v6, v6, 0x70

    .line 313
    .line 314
    if-eq v6, v15, :cond_1a

    .line 315
    .line 316
    iget v6, v1, Lׅ/f30;->А:I

    .line 317
    .line 318
    if-ne v6, v5, :cond_19

    .line 319
    .line 320
    and-int/lit8 v6, v3, 0x4

    .line 321
    .line 322
    if-nez v6, :cond_19

    .line 323
    .line 324
    iget v6, v1, Lׅ/f30;->х:I

    .line 325
    .line 326
    if-ne v6, v5, :cond_1a

    .line 327
    .line 328
    and-int/lit8 v6, v3, 0x8

    .line 329
    .line 330
    if-eqz v6, :cond_19

    .line 331
    .line 332
    goto :goto_11

    .line 333
    :cond_19
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->с:I

    .line 334
    .line 335
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 336
    .line 337
    goto/16 :goto_18

    .line 338
    .line 339
    :cond_1a
    :goto_11
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->b:I

    .line 340
    .line 341
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 342
    .line 343
    goto :goto_18

    .line 344
    :cond_1b
    const/high16 v6, 0x2000000

    .line 345
    .line 346
    and-int/2addr v6, v3

    .line 347
    if-eqz v6, :cond_22

    .line 348
    .line 349
    iget v6, v1, Lׅ/f30;->X:I

    .line 350
    .line 351
    and-int/lit8 v6, v6, 0x70

    .line 352
    .line 353
    if-eq v6, v15, :cond_1e

    .line 354
    .line 355
    iget v6, v1, Lׅ/f30;->А:I

    .line 356
    .line 357
    if-ne v6, v5, :cond_1c

    .line 358
    .line 359
    and-int/lit8 v6, v3, 0x4

    .line 360
    .line 361
    if-nez v6, :cond_1c

    .line 362
    .line 363
    iget v6, v1, Lׅ/f30;->х:I

    .line 364
    .line 365
    if-ne v6, v5, :cond_1e

    .line 366
    .line 367
    and-int/lit8 v6, v3, 0x8

    .line 368
    .line 369
    if-eqz v6, :cond_1c

    .line 370
    .line 371
    goto :goto_13

    .line 372
    :cond_1c
    if-eqz v14, :cond_1d

    .line 373
    .line 374
    move v6, v13

    .line 375
    goto :goto_12

    .line 376
    :cond_1d
    move v6, v12

    .line 377
    :goto_12
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 378
    .line 379
    const/high16 p2, -0x80000000

    .line 380
    .line 381
    const/4 v6, 0x1

    .line 382
    goto :goto_15

    .line 383
    :cond_1e
    :goto_13
    iget v6, v1, Lׅ/f30;->k:I

    .line 384
    .line 385
    const/high16 p2, -0x80000000

    .line 386
    .line 387
    if-eqz v14, :cond_1f

    .line 388
    .line 389
    iget v10, v1, Lׅ/f30;->g:I

    .line 390
    .line 391
    goto :goto_14

    .line 392
    :cond_1f
    const/4 v10, 0x0

    .line 393
    :goto_14
    sub-int/2addr v6, v10

    .line 394
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 395
    .line 396
    const/4 v6, 0x0

    .line 397
    :goto_15
    and-int v10, v3, p2

    .line 398
    .line 399
    if-eqz v10, :cond_22

    .line 400
    .line 401
    iget v10, v0, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 402
    .line 403
    sub-int v10, v10, p8

    .line 404
    .line 405
    iput v10, v0, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 406
    .line 407
    if-eqz v14, :cond_20

    .line 408
    .line 409
    iget v6, v1, Lׅ/f30;->g:I

    .line 410
    .line 411
    iget v14, v1, Lׅ/f30;->i:I

    .line 412
    .line 413
    add-int/2addr v6, v14

    .line 414
    sub-int/2addr v10, v6

    .line 415
    iput v10, v0, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 416
    .line 417
    goto :goto_17

    .line 418
    :cond_20
    if-eqz v6, :cond_21

    .line 419
    .line 420
    iget v6, v1, Lׅ/f30;->g:I

    .line 421
    .line 422
    goto :goto_16

    .line 423
    :cond_21
    iget v6, v1, Lׅ/f30;->i:I

    .line 424
    .line 425
    :goto_16
    sub-int/2addr v10, v6

    .line 426
    iput v10, v0, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 427
    .line 428
    :goto_17
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 429
    .line 430
    if-gez v6, :cond_22

    .line 431
    .line 432
    iput v8, v0, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 433
    .line 434
    :cond_22
    :goto_18
    const/high16 v6, 0x40000000    # 2.0f

    .line 435
    .line 436
    and-int/2addr v6, v3

    .line 437
    if-eqz v6, :cond_39

    .line 438
    .line 439
    iget v6, v1, Lׅ/f30;->j:I

    .line 440
    .line 441
    iget v10, v1, Lׅ/f30;->f:I

    .line 442
    .line 443
    add-int/2addr v10, v6

    .line 444
    iget v14, v1, Lׅ/f30;->k:I

    .line 445
    .line 446
    iget v8, v1, Lׅ/f30;->g:I

    .line 447
    .line 448
    add-int/2addr v8, v14

    .line 449
    if-nez v7, :cond_23

    .line 450
    .line 451
    const/16 v16, 0x1

    .line 452
    .line 453
    goto :goto_19

    .line 454
    :cond_23
    const/16 v16, 0x0

    .line 455
    .line 456
    :goto_19
    if-eqz v2, :cond_2e

    .line 457
    .line 458
    iget v2, v1, Lׅ/f30;->X:I

    .line 459
    .line 460
    and-int/lit8 v6, v2, 0x7

    .line 461
    .line 462
    if-eq v6, v4, :cond_29

    .line 463
    .line 464
    iget v4, v1, Lׅ/f30;->B:I

    .line 465
    .line 466
    if-ne v4, v5, :cond_24

    .line 467
    .line 468
    and-int/lit8 v4, v3, 0x1

    .line 469
    .line 470
    if-nez v4, :cond_24

    .line 471
    .line 472
    iget v4, v1, Lׅ/f30;->A:I

    .line 473
    .line 474
    if-ne v4, v5, :cond_29

    .line 475
    .line 476
    and-int/lit8 v4, v3, 0x2

    .line 477
    .line 478
    if-eqz v4, :cond_24

    .line 479
    .line 480
    goto :goto_1b

    .line 481
    :cond_24
    iget v4, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 482
    .line 483
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 484
    .line 485
    add-int v7, v6, p5

    .line 486
    .line 487
    add-int/lit8 v7, v7, -0x2

    .line 488
    .line 489
    if-lt v4, v7, :cond_39

    .line 490
    .line 491
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 492
    .line 493
    and-int/lit8 v2, v2, 0x70

    .line 494
    .line 495
    if-eq v2, v15, :cond_27

    .line 496
    .line 497
    iget v2, v1, Lׅ/f30;->А:I

    .line 498
    .line 499
    if-ne v2, v5, :cond_25

    .line 500
    .line 501
    and-int/lit8 v2, v3, 0x4

    .line 502
    .line 503
    if-nez v2, :cond_25

    .line 504
    .line 505
    iget v1, v1, Lׅ/f30;->х:I

    .line 506
    .line 507
    if-ne v1, v5, :cond_27

    .line 508
    .line 509
    and-int/lit8 v1, v3, 0x8

    .line 510
    .line 511
    if-eqz v1, :cond_25

    .line 512
    .line 513
    goto :goto_1a

    .line 514
    :cond_25
    if-eqz v16, :cond_26

    .line 515
    .line 516
    move v12, v13

    .line 517
    :cond_26
    iput v12, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 518
    .line 519
    return-void

    .line 520
    :cond_27
    :goto_1a
    if-eqz v16, :cond_28

    .line 521
    .line 522
    move v14, v8

    .line 523
    :cond_28
    iput v14, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 524
    .line 525
    return-void

    .line 526
    :cond_29
    :goto_1b
    iget v4, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 527
    .line 528
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 529
    .line 530
    add-int/lit8 v6, v6, -0x2

    .line 531
    .line 532
    if-gt v4, v6, :cond_39

    .line 533
    .line 534
    iget v4, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 535
    .line 536
    iput v4, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 537
    .line 538
    and-int/lit8 v2, v2, 0x70

    .line 539
    .line 540
    if-eq v2, v15, :cond_2c

    .line 541
    .line 542
    iget v2, v1, Lׅ/f30;->А:I

    .line 543
    .line 544
    if-ne v2, v5, :cond_2a

    .line 545
    .line 546
    and-int/lit8 v2, v3, 0x4

    .line 547
    .line 548
    if-nez v2, :cond_2a

    .line 549
    .line 550
    iget v1, v1, Lׅ/f30;->х:I

    .line 551
    .line 552
    if-ne v1, v5, :cond_2c

    .line 553
    .line 554
    and-int/lit8 v1, v3, 0x8

    .line 555
    .line 556
    if-eqz v1, :cond_2a

    .line 557
    .line 558
    goto :goto_1c

    .line 559
    :cond_2a
    if-eqz v16, :cond_2b

    .line 560
    .line 561
    move v12, v13

    .line 562
    :cond_2b
    iput v12, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 563
    .line 564
    return-void

    .line 565
    :cond_2c
    :goto_1c
    if-eqz v16, :cond_2d

    .line 566
    .line 567
    move v14, v8

    .line 568
    :cond_2d
    iput v14, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 569
    .line 570
    return-void

    .line 571
    :cond_2e
    iget v2, v1, Lׅ/f30;->X:I

    .line 572
    .line 573
    and-int/lit8 v7, v2, 0x70

    .line 574
    .line 575
    if-eq v7, v15, :cond_34

    .line 576
    .line 577
    iget v7, v1, Lׅ/f30;->А:I

    .line 578
    .line 579
    if-ne v7, v5, :cond_2f

    .line 580
    .line 581
    and-int/lit8 v7, v3, 0x4

    .line 582
    .line 583
    if-nez v7, :cond_2f

    .line 584
    .line 585
    iget v7, v1, Lׅ/f30;->х:I

    .line 586
    .line 587
    if-ne v7, v5, :cond_34

    .line 588
    .line 589
    and-int/lit8 v7, v3, 0x8

    .line 590
    .line 591
    if-eqz v7, :cond_2f

    .line 592
    .line 593
    goto :goto_1e

    .line 594
    :cond_2f
    iget v7, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 595
    .line 596
    iget v8, v0, Lcom/maxmpz/widget/base/FastLayout;->с:I

    .line 597
    .line 598
    add-int v12, v8, p6

    .line 599
    .line 600
    add-int/lit8 v12, v12, -0x2

    .line 601
    .line 602
    if-lt v7, v12, :cond_39

    .line 603
    .line 604
    iput v8, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 605
    .line 606
    and-int/lit8 v2, v2, 0x7

    .line 607
    .line 608
    if-eq v2, v4, :cond_32

    .line 609
    .line 610
    iget v2, v1, Lׅ/f30;->B:I

    .line 611
    .line 612
    if-ne v2, v5, :cond_30

    .line 613
    .line 614
    and-int/lit8 v2, v3, 0x1

    .line 615
    .line 616
    if-nez v2, :cond_30

    .line 617
    .line 618
    iget v1, v1, Lׅ/f30;->A:I

    .line 619
    .line 620
    if-ne v1, v5, :cond_32

    .line 621
    .line 622
    and-int/lit8 v1, v3, 0x2

    .line 623
    .line 624
    if-eqz v1, :cond_30

    .line 625
    .line 626
    goto :goto_1d

    .line 627
    :cond_30
    if-eqz v16, :cond_31

    .line 628
    .line 629
    move v9, v11

    .line 630
    :cond_31
    iput v9, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 631
    .line 632
    return-void

    .line 633
    :cond_32
    :goto_1d
    if-eqz v16, :cond_33

    .line 634
    .line 635
    move v6, v10

    .line 636
    :cond_33
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 637
    .line 638
    return-void

    .line 639
    :cond_34
    :goto_1e
    iget v7, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 640
    .line 641
    iget v8, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 642
    .line 643
    add-int/lit8 v8, v8, -0x2

    .line 644
    .line 645
    if-gt v7, v8, :cond_39

    .line 646
    .line 647
    iget v7, v0, Lcom/maxmpz/widget/base/FastLayout;->b:I

    .line 648
    .line 649
    iput v7, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 650
    .line 651
    and-int/lit8 v2, v2, 0x7

    .line 652
    .line 653
    if-eq v2, v4, :cond_37

    .line 654
    .line 655
    iget v2, v1, Lׅ/f30;->B:I

    .line 656
    .line 657
    if-ne v2, v5, :cond_35

    .line 658
    .line 659
    and-int/lit8 v2, v3, 0x1

    .line 660
    .line 661
    if-nez v2, :cond_35

    .line 662
    .line 663
    iget v1, v1, Lׅ/f30;->A:I

    .line 664
    .line 665
    if-ne v1, v5, :cond_37

    .line 666
    .line 667
    and-int/lit8 v1, v3, 0x2

    .line 668
    .line 669
    if-eqz v1, :cond_35

    .line 670
    .line 671
    goto :goto_1f

    .line 672
    :cond_35
    if-eqz v16, :cond_36

    .line 673
    .line 674
    move v9, v11

    .line 675
    :cond_36
    iput v9, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 676
    .line 677
    return-void

    .line 678
    :cond_37
    :goto_1f
    if-eqz v16, :cond_38

    .line 679
    .line 680
    move v6, v10

    .line 681
    :cond_38
    iput v6, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 682
    .line 683
    :cond_39
    return-void
.end method

.method public final f1()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->T()Landroid/view/WindowInsets;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->m:I

    .line 17
    .line 18
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->l:I

    .line 19
    .line 20
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->k:I

    .line 21
    .line 22
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    .line 27
    const/16 v3, 0x1e

    .line 28
    .line 29
    if-lt v1, v3, :cond_2

    .line 30
    .line 31
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    or-int/2addr v1, v3

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lׅ/jc;->х(Landroid/graphics/Insets;)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 49
    .line 50
    invoke-static {v0}, Lׅ/jc;->у(Landroid/graphics/Insets;)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->k:I

    .line 55
    .line 56
    invoke-static {v0}, Lׅ/jc;->K(Landroid/graphics/Insets;)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->l:I

    .line 61
    .line 62
    invoke-static {v0}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->m:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const/16 v3, 0x1d

    .line 70
    .line 71
    if-lt v1, v3, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsets()Landroid/graphics/Insets;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {v0}, Lׅ/jc;->х(Landroid/graphics/Insets;)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 82
    .line 83
    invoke-static {v0}, Lׅ/jc;->у(Landroid/graphics/Insets;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->k:I

    .line 88
    .line 89
    invoke-static {v0}, Lׅ/jc;->K(Landroid/graphics/Insets;)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->l:I

    .line 94
    .line 95
    invoke-static {v0}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->m:I

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 107
    .line 108
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->k:I

    .line 113
    .line 114
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    iput v1, p0, Lcom/maxmpz/widget/base/FastLayout;->l:I

    .line 119
    .line 120
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->m:I

    .line 125
    .line 126
    :goto_0
    return v2
.end method

.method public final forceLayout()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 6
    .line 7
    invoke-super {p0}, Landroid/view/ViewGroup;->forceLayout()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g1(Lׅ/f30;IIIIIZ)I
    .locals 6

    .line 1
    iget v0, p1, Lׅ/f30;->g:I

    .line 2
    .line 3
    iget v1, p1, Lׅ/f30;->i:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    and-int/lit8 v1, p4, 0x20

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/high16 v3, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    int-to-float p2, p2

    .line 14
    iget p3, p1, Lׅ/f30;->H:F

    .line 15
    .line 16
    mul-float p2, p2, p3

    .line 17
    .line 18
    const/high16 p3, 0x3f000000    # 0.5f

    .line 19
    .line 20
    add-float/2addr p2, p3

    .line 21
    float-to-int p2, p2

    .line 22
    iget p3, p1, Lׅ/f30;->С:I

    .line 23
    .line 24
    const/high16 p4, 0x400000

    .line 25
    .line 26
    and-int/2addr p3, p4

    .line 27
    if-nez p3, :cond_0

    .line 28
    .line 29
    sub-int/2addr p2, v0

    .line 30
    :cond_0
    :goto_0
    const/high16 p3, 0x40000000    # 2.0f

    .line 31
    .line 32
    goto :goto_4

    .line 33
    :cond_1
    iget v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 34
    .line 35
    if-ltz v1, :cond_2

    .line 36
    .line 37
    const v4, 0xffff

    .line 38
    .line 39
    .line 40
    if-gt v1, v4, :cond_2

    .line 41
    .line 42
    move p2, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v4, -0x1

    .line 45
    const/high16 v5, -0x80000000

    .line 46
    .line 47
    if-ne v1, v4, :cond_4

    .line 48
    .line 49
    if-eq p6, v5, :cond_3

    .line 50
    .line 51
    sub-int/2addr p6, p5

    .line 52
    sub-int p2, p6, v0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    sub-int/2addr p2, v0

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    const/4 p2, -0x2

    .line 58
    if-ne v1, p2, :cond_8

    .line 59
    .line 60
    if-ne p6, v5, :cond_5

    .line 61
    .line 62
    const p2, 0x3fffffff    # 1.9999999f

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_5
    sub-int/2addr p6, p5

    .line 67
    and-int/lit8 p2, p4, 0x40

    .line 68
    .line 69
    if-nez p2, :cond_6

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_6
    const/4 v0, 0x0

    .line 73
    :goto_1
    sub-int/2addr p6, v0

    .line 74
    move p2, p6

    .line 75
    :goto_2
    iget p4, p1, Lׅ/f30;->С:I

    .line 76
    .line 77
    and-int/lit8 p4, p4, 0x4

    .line 78
    .line 79
    if-nez p4, :cond_7

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_7
    const/4 p3, 0x0

    .line 83
    goto :goto_4

    .line 84
    :cond_8
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastLayout;->q:Lׅ/xt;

    .line 85
    .line 86
    if-nez p2, :cond_a

    .line 87
    .line 88
    const-class p2, Lׅ/yt;

    .line 89
    .line 90
    invoke-static {p0, p2}, Lcom/maxmpz/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    check-cast p2, Lׅ/yt;

    .line 95
    .line 96
    if-eqz p2, :cond_9

    .line 97
    .line 98
    check-cast p2, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 99
    .line 100
    iget-object p2, p2, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->Q:Lׅ/X;

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_9
    sget-object p2, Lׅ/xt;->Х:Lׅ/kx;

    .line 104
    .line 105
    :goto_3
    iput-object p2, p0, Lcom/maxmpz/widget/base/FastLayout;->q:Lׅ/xt;

    .line 106
    .line 107
    :cond_a
    invoke-interface {p2, v1}, Lׅ/xt;->А(I)I

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    goto :goto_0

    .line 112
    :goto_4
    iget p4, p1, Lׅ/f30;->P:I

    .line 113
    .line 114
    if-le p2, p4, :cond_b

    .line 115
    .line 116
    :goto_5
    move v2, p4

    .line 117
    goto :goto_6

    .line 118
    :cond_b
    iget p4, p1, Lׅ/f30;->p:I

    .line 119
    .line 120
    if-ge p2, p4, :cond_c

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_c
    if-gez p2, :cond_d

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_d
    move v2, p2

    .line 127
    :goto_6
    iget p1, p1, Lׅ/f30;->O:F

    .line 128
    .line 129
    invoke-static {v2, p3, p7, p1}, Lcom/maxmpz/widget/base/FastLayout;->s1(IIZF)I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    return p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->m1(Landroid/util/AttributeSet;)Lׅ/f30;

    move-result-object p1

    return-object p1
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 2
    new-instance v0, Lׅ/f30;

    invoke-direct {v0, p1}, Lׅ/f30;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public final getDrawingRect(Landroid/graphics/Rect;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    float-to-int v0, v0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    float-to-int v1, v1

    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Rect;->offset(II)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public getStateBusId()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public h1(Lׅ/f30;IIIIIZLandroid/view/View;)I
    .locals 6

    .line 1
    iget v0, p1, Lׅ/f30;->f:I

    .line 2
    .line 3
    iget v1, p1, Lׅ/f30;->h:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    and-int/lit8 v1, p4, 0x10

    .line 7
    .line 8
    const/high16 v2, 0x40000000    # 2.0f

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    int-to-float p2, p2

    .line 13
    iget p3, p1, Lׅ/f30;->Н:F

    .line 14
    .line 15
    mul-float p2, p2, p3

    .line 16
    .line 17
    const/high16 p3, 0x3f000000    # 0.5f

    .line 18
    .line 19
    add-float/2addr p2, p3

    .line 20
    float-to-int p2, p2

    .line 21
    iget p3, p1, Lׅ/f30;->С:I

    .line 22
    .line 23
    const/high16 p4, 0x200000

    .line 24
    .line 25
    and-int/2addr p3, p4

    .line 26
    if-nez p3, :cond_0

    .line 27
    .line 28
    sub-int/2addr p2, v0

    .line 29
    :cond_0
    :goto_0
    const/high16 p3, 0x40000000    # 2.0f

    .line 30
    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :cond_1
    iget v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 34
    .line 35
    const v3, 0xffff

    .line 36
    .line 37
    .line 38
    if-ltz v1, :cond_2

    .line 39
    .line 40
    if-gt v1, v3, :cond_2

    .line 41
    .line 42
    move p2, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v4, -0x1

    .line 45
    const/high16 v5, -0x80000000

    .line 46
    .line 47
    if-ne v1, v4, :cond_4

    .line 48
    .line 49
    if-eq p6, v5, :cond_3

    .line 50
    .line 51
    sub-int/2addr p6, p5

    .line 52
    sub-int p2, p6, v0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    sub-int/2addr p2, v0

    .line 56
    goto/16 :goto_5

    .line 57
    .line 58
    :cond_4
    const/4 v4, -0x2

    .line 59
    if-ne v1, v4, :cond_9

    .line 60
    .line 61
    and-int/lit8 p8, p4, 0x40

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    if-nez p8, :cond_5

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_5
    const/4 v0, 0x0

    .line 68
    :goto_1
    const/high16 p8, 0x800000

    .line 69
    .line 70
    and-int/2addr p4, p8

    .line 71
    if-eqz p4, :cond_6

    .line 72
    .line 73
    sub-int/2addr p2, v0

    .line 74
    goto :goto_2

    .line 75
    :cond_6
    if-ne p6, v5, :cond_7

    .line 76
    .line 77
    const p2, 0x3fffffff    # 1.9999999f

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_7
    sub-int/2addr p6, p5

    .line 82
    sub-int/2addr p6, v0

    .line 83
    move p2, p6

    .line 84
    :goto_2
    iget p4, p1, Lׅ/f30;->С:I

    .line 85
    .line 86
    and-int/lit8 p4, p4, 0x4

    .line 87
    .line 88
    if-nez p4, :cond_8

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_8
    const/4 p3, 0x0

    .line 92
    goto :goto_5

    .line 93
    :cond_9
    if-gt v1, v3, :cond_b

    .line 94
    .line 95
    const p2, -0xffff

    .line 96
    .line 97
    .line 98
    if-ge v1, p2, :cond_a

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    .line 102
    .line 103
    new-instance p2, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    const-string p3, "bad width="

    .line 106
    .line 107
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string p3, " for child="

    .line 114
    .line 115
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, p8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p1

    .line 129
    :cond_b
    :goto_3
    iget-object p2, p0, Lcom/maxmpz/widget/base/FastLayout;->q:Lׅ/xt;

    .line 130
    .line 131
    if-nez p2, :cond_d

    .line 132
    .line 133
    const-class p2, Lׅ/yt;

    .line 134
    .line 135
    invoke-static {p0, p2}, Lcom/maxmpz/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    check-cast p2, Lׅ/yt;

    .line 140
    .line 141
    if-eqz p2, :cond_c

    .line 142
    .line 143
    check-cast p2, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 144
    .line 145
    iget-object p2, p2, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->Q:Lׅ/X;

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_c
    sget-object p2, Lׅ/xt;->Х:Lׅ/kx;

    .line 149
    .line 150
    :goto_4
    iput-object p2, p0, Lcom/maxmpz/widget/base/FastLayout;->q:Lׅ/xt;

    .line 151
    .line 152
    :cond_d
    invoke-interface {p2, v1}, Lׅ/xt;->А(I)I

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    goto :goto_0

    .line 157
    :goto_5
    iget p4, p1, Lׅ/f30;->Р:I

    .line 158
    .line 159
    if-le p2, p4, :cond_e

    .line 160
    .line 161
    move p2, p4

    .line 162
    :cond_e
    iget p4, p1, Lׅ/f30;->р:I

    .line 163
    .line 164
    if-ge p2, p4, :cond_f

    .line 165
    .line 166
    move p2, p4

    .line 167
    :cond_f
    iget p1, p1, Lׅ/f30;->O:F

    .line 168
    .line 169
    invoke-static {p2, p3, p7, p1}, Lcom/maxmpz/widget/base/FastLayout;->s1(IIZF)I

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    return p1
.end method

.method public hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final j1(I)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ne v3, p1, :cond_0

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return-object p1
.end method

.method public final k1(I)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ne v3, p1, :cond_0

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return-object p1
.end method

.method public final l1(I)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ne v3, p1, :cond_0

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 23
    .line 24
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->i(Landroid/view/View;I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public m1(Landroid/util/AttributeSet;)Lׅ/f30;
    .locals 3

    .line 1
    new-instance v0, Lׅ/f30;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, p1, v2, v2}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->K:I

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->requestLayout()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->q:Lׅ/xt;

    .line 6
    .line 7
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->О:Lׅ/uy0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/uy0;->y(Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x0

    .line 6
    :goto_0
    if-ge p2, p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {p3}, Landroid/view/View;->getVisibility()I

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    const/16 p5, 0x8

    .line 17
    .line 18
    if-eq p4, p5, :cond_0

    .line 19
    .line 20
    invoke-virtual {p3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object p4

    .line 24
    check-cast p4, Lׅ/f30;

    .line 25
    .line 26
    iget p5, p4, Lׅ/f30;->j:I

    .line 27
    .line 28
    iget v0, p4, Lׅ/f30;->k:I

    .line 29
    .line 30
    iget v1, p4, Lׅ/f30;->n:I

    .line 31
    .line 32
    iget p4, p4, Lׅ/f30;->q:I

    .line 33
    .line 34
    invoke-virtual {p3, p5, v0, v1, p4}, Landroid/view/View;->layout(IIII)V

    .line 35
    .line 36
    .line 37
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-void
.end method

.method public onMeasure(II)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v12, p1

    .line 4
    .line 5
    move/from16 v13, p2

    .line 6
    .line 7
    invoke-static {v12}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v13}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-static {v12}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-static {v13}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    iget v5, v1, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 24
    .line 25
    iget v6, v1, Lcom/maxmpz/widget/base/FastLayout;->K:I

    .line 26
    .line 27
    const/4 v14, 0x1

    .line 28
    const/high16 v7, 0x40000000    # 2.0f

    .line 29
    .line 30
    if-ne v5, v6, :cond_2

    .line 31
    .line 32
    iget v6, v1, Lcom/maxmpz/widget/base/FastLayout;->P:I

    .line 33
    .line 34
    if-ne v12, v6, :cond_0

    .line 35
    .line 36
    iget v6, v1, Lcom/maxmpz/widget/base/FastLayout;->р:I

    .line 37
    .line 38
    if-ne v13, v6, :cond_0

    .line 39
    .line 40
    iget v0, v1, Lcom/maxmpz/widget/base/FastLayout;->H:I

    .line 41
    .line 42
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->Р:I

    .line 43
    .line 44
    invoke-virtual {v1, v0, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    if-ne v3, v7, :cond_1

    .line 49
    .line 50
    iget v6, v1, Lcom/maxmpz/widget/base/FastLayout;->H:I

    .line 51
    .line 52
    if-ne v0, v6, :cond_1

    .line 53
    .line 54
    if-ne v4, v7, :cond_1

    .line 55
    .line 56
    iget v8, v1, Lcom/maxmpz/widget/base/FastLayout;->Р:I

    .line 57
    .line 58
    if-ne v2, v8, :cond_1

    .line 59
    .line 60
    invoke-virtual {v1, v6, v8}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    add-int/2addr v5, v14

    .line 65
    iput v5, v1, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 66
    .line 67
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 72
    .line 73
    .line 74
    move-result v15

    .line 75
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 76
    .line 77
    .line 78
    move-result v10

    .line 79
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 80
    .line 81
    .line 82
    move-result v16

    .line 83
    const/high16 v5, -0x80000000

    .line 84
    .line 85
    if-nez v3, :cond_3

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    const/4 v11, 0x0

    .line 89
    goto :goto_0

    .line 90
    :cond_3
    sub-int v8, v0, v9

    .line 91
    .line 92
    sub-int/2addr v8, v15

    .line 93
    if-gez v8, :cond_4

    .line 94
    .line 95
    const/4 v8, 0x0

    .line 96
    :cond_4
    const/high16 v11, -0x80000000

    .line 97
    .line 98
    :goto_0
    if-nez v4, :cond_5

    .line 99
    .line 100
    const/4 v14, 0x0

    .line 101
    const/16 v17, 0x0

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_5
    sub-int v17, v2, v10

    .line 105
    .line 106
    sub-int v17, v17, v16

    .line 107
    .line 108
    if-gez v17, :cond_6

    .line 109
    .line 110
    const/4 v14, 0x0

    .line 111
    :goto_1
    const/high16 v17, -0x80000000

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    move/from16 v14, v17

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :goto_2
    if-eq v3, v5, :cond_8

    .line 118
    .line 119
    if-ne v3, v7, :cond_7

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_7
    const/high16 v0, -0x80000000

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_8
    :goto_3
    sub-int/2addr v0, v15

    .line 126
    if-ge v0, v9, :cond_9

    .line 127
    .line 128
    move v0, v9

    .line 129
    :cond_9
    :goto_4
    if-eq v4, v5, :cond_b

    .line 130
    .line 131
    if-ne v4, v7, :cond_a

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_a
    move/from16 v18, v11

    .line 135
    .line 136
    const/high16 v2, -0x80000000

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_b
    :goto_5
    sub-int v2, v2, v16

    .line 140
    .line 141
    if-ge v2, v10, :cond_c

    .line 142
    .line 143
    move v2, v10

    .line 144
    :cond_c
    move/from16 v18, v11

    .line 145
    .line 146
    :goto_6
    iget v11, v1, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 147
    .line 148
    invoke-virtual {v1}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    invoke-virtual {v1}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    sub-int v6, v5, v15

    .line 157
    .line 158
    iput v6, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 159
    .line 160
    if-gez v6, :cond_d

    .line 161
    .line 162
    const/4 v6, 0x0

    .line 163
    iput v6, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 164
    .line 165
    :cond_d
    sub-int v6, v7, v16

    .line 166
    .line 167
    iput v6, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 168
    .line 169
    if-gez v6, :cond_e

    .line 170
    .line 171
    const/4 v6, 0x0

    .line 172
    iput v6, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 173
    .line 174
    goto :goto_7

    .line 175
    :cond_e
    const/4 v6, 0x0

    .line 176
    :goto_7
    iput v10, v1, Lcom/maxmpz/widget/base/FastLayout;->x:I

    .line 177
    .line 178
    const/high16 v6, 0x40000000    # 2.0f

    .line 179
    .line 180
    if-ne v3, v6, :cond_10

    .line 181
    .line 182
    iget v6, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 183
    .line 184
    if-le v8, v6, :cond_f

    .line 185
    .line 186
    iput v8, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 187
    .line 188
    :cond_f
    const/high16 v6, 0x40000000    # 2.0f

    .line 189
    .line 190
    :cond_10
    if-ne v4, v6, :cond_11

    .line 191
    .line 192
    iget v6, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 193
    .line 194
    if-le v14, v6, :cond_11

    .line 195
    .line 196
    iput v14, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 197
    .line 198
    :cond_11
    iput v9, v1, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 199
    .line 200
    iput v10, v1, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 201
    .line 202
    iput v0, v1, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 203
    .line 204
    iput v2, v1, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 205
    .line 206
    iput v9, v1, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 207
    .line 208
    iput v10, v1, Lcom/maxmpz/widget/base/FastLayout;->с:I

    .line 209
    .line 210
    iput v0, v1, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 211
    .line 212
    iput v2, v1, Lcom/maxmpz/widget/base/FastLayout;->b:I

    .line 213
    .line 214
    iput v8, v1, Lcom/maxmpz/widget/base/FastLayout;->d:I

    .line 215
    .line 216
    iput v14, v1, Lcom/maxmpz/widget/base/FastLayout;->e:I

    .line 217
    .line 218
    const/high16 v0, -0x80000000

    .line 219
    .line 220
    iput v0, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 221
    .line 222
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    const/4 v6, 0x0

    .line 227
    const/16 v19, 0x0

    .line 228
    .line 229
    :goto_8
    if-ge v6, v2, :cond_14

    .line 230
    .line 231
    invoke-virtual {v1, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 232
    .line 233
    .line 234
    move-result-object v20

    .line 235
    invoke-virtual/range {v20 .. v20}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, Lׅ/f30;

    .line 240
    .line 241
    iget v1, v0, Lׅ/f30;->r:I

    .line 242
    .line 243
    if-eq v1, v11, :cond_13

    .line 244
    .line 245
    :try_start_0
    iget v1, v0, Lׅ/f30;->C:I
    :try_end_0
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_2

    .line 246
    .line 247
    and-int/lit16 v1, v1, 0xc00

    .line 248
    .line 249
    if-eqz v1, :cond_12

    .line 250
    .line 251
    if-nez v19, :cond_12

    .line 252
    .line 253
    move/from16 v1, v18

    .line 254
    .line 255
    move/from16 v18, v2

    .line 256
    .line 257
    move v2, v6

    .line 258
    move/from16 v6, v17

    .line 259
    .line 260
    move/from16 v17, v15

    .line 261
    .line 262
    move v15, v7

    .line 263
    move v7, v8

    .line 264
    move v8, v14

    .line 265
    move v14, v5

    .line 266
    move v5, v1

    .line 267
    move-object/from16 v1, p0

    .line 268
    .line 269
    :try_start_1
    invoke-virtual/range {v1 .. v11}, Lcom/maxmpz/widget/base/FastLayout;->r1(IIIIIIIIII)V
    :try_end_1
    .catch Ljava/lang/StackOverflowError; {:try_start_1 .. :try_end_1} :catch_0

    .line 270
    .line 271
    .line 272
    move/from16 v21, v9

    .line 273
    .line 274
    move v9, v4

    .line 275
    move v4, v5

    .line 276
    move v5, v6

    .line 277
    move v6, v11

    .line 278
    move v11, v10

    .line 279
    move/from16 v10, v21

    .line 280
    .line 281
    move/from16 v23, v2

    .line 282
    .line 283
    move/from16 v21, v7

    .line 284
    .line 285
    move/from16 v22, v8

    .line 286
    .line 287
    move v8, v3

    .line 288
    const/16 v19, 0x1

    .line 289
    .line 290
    move-object/from16 v1, p0

    .line 291
    .line 292
    goto/16 :goto_b

    .line 293
    .line 294
    :catch_0
    move-exception v0

    .line 295
    move/from16 v21, v9

    .line 296
    .line 297
    move v9, v4

    .line 298
    move v4, v5

    .line 299
    move v5, v6

    .line 300
    move v6, v11

    .line 301
    move v11, v10

    .line 302
    move/from16 v10, v21

    .line 303
    .line 304
    move/from16 v23, v2

    .line 305
    .line 306
    move/from16 v21, v7

    .line 307
    .line 308
    move/from16 v22, v8

    .line 309
    .line 310
    move v8, v3

    .line 311
    move-object/from16 v1, p0

    .line 312
    .line 313
    :goto_9
    move-object/from16 v2, v20

    .line 314
    .line 315
    goto :goto_a

    .line 316
    :cond_12
    move/from16 v23, v6

    .line 317
    .line 318
    move/from16 v21, v8

    .line 319
    .line 320
    move v6, v11

    .line 321
    move/from16 v22, v14

    .line 322
    .line 323
    move v8, v3

    .line 324
    move v14, v5

    .line 325
    move v11, v10

    .line 326
    move/from16 v5, v17

    .line 327
    .line 328
    move v10, v9

    .line 329
    move/from16 v17, v15

    .line 330
    .line 331
    move v9, v4

    .line 332
    move v15, v7

    .line 333
    move/from16 v4, v18

    .line 334
    .line 335
    move/from16 v18, v2

    .line 336
    .line 337
    const/4 v7, 0x0

    .line 338
    move-object/from16 v1, p0

    .line 339
    .line 340
    move-object v3, v0

    .line 341
    move-object/from16 v2, v20

    .line 342
    .line 343
    :try_start_2
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V
    :try_end_2
    .catch Ljava/lang/StackOverflowError; {:try_start_2 .. :try_end_2} :catch_1

    .line 344
    .line 345
    .line 346
    goto/16 :goto_b

    .line 347
    .line 348
    :catch_1
    move-exception v0

    .line 349
    goto :goto_a

    .line 350
    :catch_2
    move-exception v0

    .line 351
    move-object/from16 v1, p0

    .line 352
    .line 353
    move/from16 v23, v6

    .line 354
    .line 355
    move/from16 v21, v8

    .line 356
    .line 357
    move v6, v11

    .line 358
    move/from16 v22, v14

    .line 359
    .line 360
    move v8, v3

    .line 361
    move v14, v5

    .line 362
    move v11, v10

    .line 363
    move/from16 v5, v17

    .line 364
    .line 365
    move v10, v9

    .line 366
    move/from16 v17, v15

    .line 367
    .line 368
    move v9, v4

    .line 369
    move v15, v7

    .line 370
    move/from16 v4, v18

    .line 371
    .line 372
    move/from16 v18, v2

    .line 373
    .line 374
    goto :goto_9

    .line 375
    :goto_a
    new-instance v3, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    const-string v7, "failed child="

    .line 378
    .line 379
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    const-string v2, " me="

    .line 386
    .line 387
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    const-string v3, "FastLayout"

    .line 398
    .line 399
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 400
    .line 401
    .line 402
    goto :goto_b

    .line 403
    :cond_13
    move-object/from16 v1, p0

    .line 404
    .line 405
    move/from16 v23, v6

    .line 406
    .line 407
    move/from16 v21, v8

    .line 408
    .line 409
    move v6, v11

    .line 410
    move/from16 v22, v14

    .line 411
    .line 412
    move v8, v3

    .line 413
    move v14, v5

    .line 414
    move v11, v10

    .line 415
    move/from16 v5, v17

    .line 416
    .line 417
    move v10, v9

    .line 418
    move/from16 v17, v15

    .line 419
    .line 420
    move v9, v4

    .line 421
    move v15, v7

    .line 422
    move/from16 v4, v18

    .line 423
    .line 424
    move/from16 v18, v2

    .line 425
    .line 426
    :goto_b
    add-int/lit8 v0, v23, 0x1

    .line 427
    .line 428
    move v3, v8

    .line 429
    move v7, v15

    .line 430
    move/from16 v15, v17

    .line 431
    .line 432
    move/from16 v2, v18

    .line 433
    .line 434
    move/from16 v8, v21

    .line 435
    .line 436
    move/from16 v18, v4

    .line 437
    .line 438
    move/from16 v17, v5

    .line 439
    .line 440
    move v4, v9

    .line 441
    move v9, v10

    .line 442
    move v10, v11

    .line 443
    move v5, v14

    .line 444
    move/from16 v14, v22

    .line 445
    .line 446
    move v11, v6

    .line 447
    move v6, v0

    .line 448
    goto/16 :goto_8

    .line 449
    .line 450
    :cond_14
    move v14, v5

    .line 451
    move v6, v11

    .line 452
    move/from16 v17, v15

    .line 453
    .line 454
    move v15, v7

    .line 455
    iget v0, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 456
    .line 457
    add-int v5, v0, v17

    .line 458
    .line 459
    iput v5, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 460
    .line 461
    iget v0, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 462
    .line 463
    add-int v7, v0, v16

    .line 464
    .line 465
    iput v7, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 466
    .line 467
    if-le v14, v5, :cond_15

    .line 468
    .line 469
    move v5, v14

    .line 470
    :cond_15
    if-le v15, v7, :cond_16

    .line 471
    .line 472
    move v7, v15

    .line 473
    :cond_16
    const/4 v2, 0x0

    .line 474
    invoke-static {v5, v12, v2}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    iput v0, v1, Lcom/maxmpz/widget/base/FastLayout;->H:I

    .line 479
    .line 480
    invoke-static {v7, v13, v2}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    iput v0, v1, Lcom/maxmpz/widget/base/FastLayout;->Р:I

    .line 485
    .line 486
    iput v6, v1, Lcom/maxmpz/widget/base/FastLayout;->K:I

    .line 487
    .line 488
    iput v12, v1, Lcom/maxmpz/widget/base/FastLayout;->P:I

    .line 489
    .line 490
    iput v13, v1, Lcom/maxmpz/widget/base/FastLayout;->р:I

    .line 491
    .line 492
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->H:I

    .line 493
    .line 494
    invoke-virtual {v1, v2, v0}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 495
    .line 496
    .line 497
    iget-object v0, v1, Lcom/maxmpz/widget/base/FastLayout;->g:Lׅ/bx;

    .line 498
    .line 499
    if-eqz v0, :cond_27

    .line 500
    .line 501
    iget v2, v0, Lׅ/bx;->A:I

    .line 502
    .line 503
    if-nez v2, :cond_17

    .line 504
    .line 505
    goto/16 :goto_14

    .line 506
    .line 507
    :cond_17
    iget-object v3, v1, Lcom/maxmpz/widget/base/FastLayout;->h:[Lׅ/e30;

    .line 508
    .line 509
    if-nez v3, :cond_18

    .line 510
    .line 511
    goto/16 :goto_14

    .line 512
    .line 513
    :cond_18
    sget-object v8, Lׅ/kx1;->B:Landroid/graphics/Rect;

    .line 514
    .line 515
    const/4 v10, 0x0

    .line 516
    :goto_c
    if-ge v10, v2, :cond_25

    .line 517
    .line 518
    iget-object v4, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 519
    .line 520
    aget-object v4, v4, v10

    .line 521
    .line 522
    check-cast v4, Landroid/view/View;

    .line 523
    .line 524
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 525
    .line 526
    .line 527
    move-result-object v4

    .line 528
    move-object v11, v4

    .line 529
    check-cast v11, Lׅ/f30;

    .line 530
    .line 531
    iget v4, v11, Lׅ/f30;->o:I

    .line 532
    .line 533
    if-ltz v4, :cond_24

    .line 534
    .line 535
    const/4 v5, 0x4

    .line 536
    if-lt v4, v5, :cond_19

    .line 537
    .line 538
    goto/16 :goto_12

    .line 539
    .line 540
    :cond_19
    aget-object v12, v3, v4

    .line 541
    .line 542
    if-nez v12, :cond_1a

    .line 543
    .line 544
    goto/16 :goto_12

    .line 545
    .line 546
    :cond_1a
    iget v4, v12, Lׅ/e30;->А:I

    .line 547
    .line 548
    if-nez v4, :cond_1d

    .line 549
    .line 550
    iget v4, v11, Lׅ/f30;->X:I

    .line 551
    .line 552
    iput v4, v12, Lׅ/e30;->А:I

    .line 553
    .line 554
    iget v5, v11, Lׅ/f30;->С:I

    .line 555
    .line 556
    const/high16 v6, 0x800000

    .line 557
    .line 558
    and-int/2addr v5, v6

    .line 559
    if-eqz v5, :cond_1b

    .line 560
    .line 561
    and-int/lit8 v4, v4, -0x8

    .line 562
    .line 563
    :cond_1b
    iget-object v5, v12, Lׅ/e30;->X:Ljava/lang/Object;

    .line 564
    .line 565
    move-object v7, v5

    .line 566
    check-cast v7, Landroid/graphics/Rect;

    .line 567
    .line 568
    iget v5, v11, Lׅ/f30;->x:I

    .line 569
    .line 570
    if-lez v5, :cond_1c

    .line 571
    .line 572
    iget-object v5, v11, Lׅ/f30;->e:Landroid/view/View;

    .line 573
    .line 574
    if-eqz v5, :cond_24

    .line 575
    .line 576
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 577
    .line 578
    .line 579
    move-result-object v5

    .line 580
    check-cast v5, Lׅ/f30;

    .line 581
    .line 582
    iget v6, v5, Lׅ/f30;->j:I

    .line 583
    .line 584
    iget v9, v5, Lׅ/f30;->k:I

    .line 585
    .line 586
    iget v13, v5, Lׅ/f30;->l:I

    .line 587
    .line 588
    iget v5, v5, Lׅ/f30;->m:I

    .line 589
    .line 590
    invoke-virtual {v7, v6, v9, v13, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 591
    .line 592
    .line 593
    :cond_1c
    iget v5, v12, Lׅ/e30;->В:I

    .line 594
    .line 595
    iget v6, v12, Lׅ/e30;->B:I

    .line 596
    .line 597
    const/4 v9, 0x0

    .line 598
    invoke-static/range {v4 .. v9}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;Landroid/graphics/Rect;I)V

    .line 599
    .line 600
    .line 601
    iget v5, v8, Landroid/graphics/Rect;->left:I

    .line 602
    .line 603
    iput v5, v12, Lׅ/e30;->A:I

    .line 604
    .line 605
    iget v5, v8, Landroid/graphics/Rect;->top:I

    .line 606
    .line 607
    iput v5, v12, Lׅ/e30;->Х:I

    .line 608
    .line 609
    iput v4, v12, Lׅ/e30;->А:I

    .line 610
    .line 611
    :cond_1d
    iget v5, v11, Lׅ/f30;->С:I

    .line 612
    .line 613
    and-int/lit8 v5, v5, 0x10

    .line 614
    .line 615
    if-eqz v5, :cond_1e

    .line 616
    .line 617
    const/4 v6, 0x1

    .line 618
    goto :goto_d

    .line 619
    :cond_1e
    const/4 v6, 0x0

    .line 620
    :goto_d
    and-int/lit8 v5, v4, 0x7

    .line 621
    .line 622
    if-eqz v5, :cond_21

    .line 623
    .line 624
    iget v4, v11, Lׅ/f30;->l:I

    .line 625
    .line 626
    iget v5, v11, Lׅ/f30;->j:I

    .line 627
    .line 628
    sub-int/2addr v4, v5

    .line 629
    iget v7, v11, Lׅ/f30;->n:I

    .line 630
    .line 631
    sub-int/2addr v7, v5

    .line 632
    iget v5, v12, Lׅ/e30;->A:I

    .line 633
    .line 634
    if-eqz v6, :cond_1f

    .line 635
    .line 636
    const/4 v9, 0x0

    .line 637
    goto :goto_e

    .line 638
    :cond_1f
    iget v9, v11, Lׅ/f30;->f:I

    .line 639
    .line 640
    :goto_e
    add-int/2addr v5, v9

    .line 641
    iput v5, v11, Lׅ/f30;->j:I

    .line 642
    .line 643
    add-int/2addr v4, v5

    .line 644
    iput v4, v11, Lׅ/f30;->l:I

    .line 645
    .line 646
    add-int/2addr v5, v7

    .line 647
    iput v5, v11, Lׅ/f30;->n:I

    .line 648
    .line 649
    if-eqz v6, :cond_20

    .line 650
    .line 651
    const/4 v6, 0x0

    .line 652
    goto :goto_f

    .line 653
    :cond_20
    iget v6, v11, Lׅ/f30;->h:I

    .line 654
    .line 655
    :goto_f
    add-int/2addr v4, v6

    .line 656
    iput v4, v12, Lׅ/e30;->A:I

    .line 657
    .line 658
    goto :goto_12

    .line 659
    :cond_21
    and-int/lit8 v4, v4, 0x70

    .line 660
    .line 661
    if-eqz v4, :cond_24

    .line 662
    .line 663
    iget v4, v11, Lׅ/f30;->m:I

    .line 664
    .line 665
    iget v5, v11, Lׅ/f30;->k:I

    .line 666
    .line 667
    sub-int/2addr v4, v5

    .line 668
    iget v7, v11, Lׅ/f30;->q:I

    .line 669
    .line 670
    sub-int/2addr v7, v5

    .line 671
    iget v5, v12, Lׅ/e30;->Х:I

    .line 672
    .line 673
    if-eqz v6, :cond_22

    .line 674
    .line 675
    const/4 v9, 0x0

    .line 676
    goto :goto_10

    .line 677
    :cond_22
    iget v9, v11, Lׅ/f30;->g:I

    .line 678
    .line 679
    :goto_10
    add-int/2addr v5, v9

    .line 680
    iput v5, v11, Lׅ/f30;->k:I

    .line 681
    .line 682
    add-int/2addr v4, v5

    .line 683
    iput v4, v11, Lׅ/f30;->m:I

    .line 684
    .line 685
    add-int/2addr v5, v7

    .line 686
    iput v5, v11, Lׅ/f30;->q:I

    .line 687
    .line 688
    if-eqz v6, :cond_23

    .line 689
    .line 690
    const/4 v6, 0x0

    .line 691
    goto :goto_11

    .line 692
    :cond_23
    iget v6, v11, Lׅ/f30;->i:I

    .line 693
    .line 694
    :goto_11
    add-int/2addr v4, v6

    .line 695
    iput v4, v12, Lׅ/e30;->Х:I

    .line 696
    .line 697
    :cond_24
    :goto_12
    add-int/lit8 v10, v10, 0x1

    .line 698
    .line 699
    goto/16 :goto_c

    .line 700
    .line 701
    :cond_25
    invoke-virtual {v0}, Lׅ/bx;->clear()V

    .line 702
    .line 703
    .line 704
    const/4 v6, 0x0

    .line 705
    :goto_13
    array-length v0, v3

    .line 706
    if-ge v6, v0, :cond_27

    .line 707
    .line 708
    aget-object v0, v3, v6

    .line 709
    .line 710
    const/4 v2, 0x0

    .line 711
    if-eqz v0, :cond_26

    .line 712
    .line 713
    iput v2, v0, Lׅ/e30;->В:I

    .line 714
    .line 715
    iput v2, v0, Lׅ/e30;->B:I

    .line 716
    .line 717
    iput v2, v0, Lׅ/e30;->А:I

    .line 718
    .line 719
    iput-boolean v2, v0, Lׅ/e30;->х:Z

    .line 720
    .line 721
    :cond_26
    add-int/lit8 v6, v6, 0x1

    .line 722
    .line 723
    goto :goto_13

    .line 724
    :cond_27
    :goto_14
    return-void
.end method

.method public onScrollChanged(IIII)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onScrollChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->i:Ljava/lang/Object;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move v5, p3

    .line 9
    move-object v1, p0

    .line 10
    move v2, p1

    .line 11
    move v3, p2

    .line 12
    move v4, p3

    .line 13
    invoke-interface/range {v0 .. v5}, Lׅ/yy0;->x(Lcom/maxmpz/widget/base/FastLayout;IIII)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onViewRemoved(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lׅ/f30;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lׅ/f30;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, v0, Lׅ/f30;->c:Landroid/view/View;

    .line 13
    .line 14
    iput-object v1, v0, Lׅ/f30;->с:Landroid/view/View;

    .line 15
    .line 16
    iput-object v1, v0, Lׅ/f30;->a:Landroid/view/View;

    .line 17
    .line 18
    iput-object v1, v0, Lׅ/f30;->b:Landroid/view/View;

    .line 19
    .line 20
    iput-object v1, v0, Lׅ/f30;->d:Landroid/view/View;

    .line 21
    .line 22
    iput-object v1, v0, Lׅ/f30;->e:Landroid/view/View;

    .line 23
    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final p1(I)I
    .locals 1

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    if-gt p1, v0, :cond_0

    .line 5
    .line 6
    const v0, -0xffff

    .line 7
    .line 8
    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->q:Lׅ/xt;

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    const-class v0, Lׅ/yt;

    .line 17
    .line 18
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lׅ/yt;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    check-cast v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->Q:Lׅ/X;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object v0, Lׅ/xt;->Х:Lׅ/kx;

    .line 32
    .line 33
    :goto_0
    iput-object v0, p0, Lcom/maxmpz/widget/base/FastLayout;->q:Lׅ/xt;

    .line 34
    .line 35
    :cond_2
    invoke-interface {v0, p1}, Lׅ/xt;->А(I)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method public final q1(Landroid/view/View;Lׅ/f30;IIII)V
    .locals 36

    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-object/from16 v0, p2

    move/from16 v6, p5

    move/from16 v10, p6

    .line 1
    iget v11, v0, Lׅ/f30;->p:I

    const/16 v12, 0x10

    if-le v10, v12, :cond_0

    .line 2
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "layoutChild CYCLE deep="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " child="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " lp="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " me="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3
    const-string v2, "FastLayout"

    invoke-static {v2, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget v2, v0, Lׅ/f30;->В:I

    iget v13, v0, Lׅ/f30;->р:I

    iget v14, v0, Lׅ/f30;->x:I

    if-eqz v2, :cond_3

    .line 5
    iget-object v3, v0, Lׅ/f30;->d:Landroid/view/View;

    if-eqz v3, :cond_2

    .line 6
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-ne v4, v1, :cond_2

    invoke-virtual {v3}, Landroid/view/View;->getId()I

    move-result v4

    if-eq v4, v2, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    move-object v2, v3

    goto :goto_2

    .line 7
    :cond_2
    :goto_1
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    move-result-object v3

    .line 8
    iput-object v3, v0, Lׅ/f30;->d:Landroid/view/View;

    goto :goto_0

    :goto_2
    if-eqz v2, :cond_3

    .line 9
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, Lׅ/f30;

    .line 10
    iget v4, v3, Lׅ/f30;->r:I

    if-eq v4, v6, :cond_3

    add-int/lit8 v7, v10, 0x1

    move/from16 v4, p3

    move/from16 v5, p4

    .line 11
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V

    .line 12
    :cond_3
    iget v15, v0, Lׅ/f30;->C:I

    const v2, -0xa001

    and-int v8, v15, v2

    iput v8, v0, Lׅ/f30;->C:I

    .line 13
    invoke-static {v9, v8}, Lcom/maxmpz/widget/base/FastLayout;->i1(Landroid/view/View;I)Z

    move-result v16

    const/16 v2, 0x8

    if-eqz v16, :cond_6

    .line 14
    iget v7, v0, Lׅ/f30;->С:I

    and-int/2addr v7, v2

    if-eqz v7, :cond_4

    const/16 v7, 0x2000

    const/16 v17, 0x1

    goto :goto_3

    :cond_4
    const v7, 0xa000

    const/16 v17, 0x0

    .line 15
    :goto_3
    iget v2, v0, Lׅ/f30;->C:I

    or-int/2addr v2, v7

    iput v2, v0, Lׅ/f30;->C:I

    if-eqz v17, :cond_5

    goto :goto_4

    :cond_5
    const/4 v2, 0x0

    goto :goto_5

    :cond_6
    :goto_4
    const/4 v2, 0x1

    .line 16
    :goto_5
    iget v7, v0, Lׅ/f30;->С:I

    const/16 v17, 0x10

    const/4 v12, -0x2

    if-eqz v2, :cond_12

    const/high16 v2, 0x30000

    and-int/2addr v2, v7

    if-eqz v2, :cond_11

    if-eqz v16, :cond_7

    goto/16 :goto_a

    .line 17
    :cond_7
    instance-of v2, v9, Lׅ/d30;

    sget-object v3, Lcom/maxmpz/widget/base/FastLayout;->s:Landroid/graphics/RectF;

    if-eqz v2, :cond_e

    .line 18
    move-object v2, v9

    check-cast v2, Lׅ/d30;

    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 19
    iget v4, v2, Lcom/maxmpz/widget/base/FastTextView;->a:F

    .line 20
    iget-object v5, v2, Lcom/maxmpz/widget/base/FastTextView;->k0:Lׅ/n30;

    if-eqz v5, :cond_d

    .line 21
    iget v5, v2, Lcom/maxmpz/widget/base/FastTextView;->p:I

    if-eq v5, v12, :cond_c

    const/4 v12, -0x1

    if-eq v5, v12, :cond_b

    if-eqz v5, :cond_a

    const/4 v12, 0x1

    if-eq v5, v12, :cond_9

    const/4 v12, 0x2

    if-eq v5, v12, :cond_8

    :goto_6
    const/4 v4, 0x0

    goto/16 :goto_7

    .line 22
    :cond_8
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    move-result v5

    int-to-float v5, v5

    iput v5, v3, Landroid/graphics/RectF;->left:F

    .line 23
    iget v5, v2, Lcom/maxmpz/widget/base/FastTextView;->O:I

    int-to-float v5, v5

    add-float/2addr v5, v4

    iput v5, v3, Landroid/graphics/RectF;->right:F

    .line 24
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v4

    int-to-float v4, v4

    iput v4, v3, Landroid/graphics/RectF;->top:F

    .line 25
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->bottom:F

    goto :goto_6

    :cond_9
    const/4 v12, 0x2

    .line 26
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    move-result v5

    int-to-float v5, v5

    iput v5, v3, Landroid/graphics/RectF;->left:F

    .line 27
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    move-result v5

    int-to-float v5, v5

    iput v5, v3, Landroid/graphics/RectF;->right:F

    .line 28
    iget v5, v2, Lcom/maxmpz/widget/base/FastTextView;->O:I

    int-to-float v5, v5

    add-float/2addr v5, v4

    iput v5, v3, Landroid/graphics/RectF;->top:F

    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->bottom:F

    goto :goto_6

    :cond_a
    const/4 v12, 0x2

    .line 30
    iget v5, v2, Lcom/maxmpz/widget/base/FastTextView;->O:I

    int-to-float v5, v5

    add-float/2addr v5, v4

    iput v5, v3, Landroid/graphics/RectF;->left:F

    .line 31
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    move-result v4

    int-to-float v4, v4

    iput v4, v3, Landroid/graphics/RectF;->right:F

    .line 32
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v4

    int-to-float v4, v4

    iput v4, v3, Landroid/graphics/RectF;->top:F

    .line 33
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->bottom:F

    goto :goto_6

    :cond_b
    const/4 v12, 0x2

    .line 34
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    move-result v5

    int-to-float v5, v5

    add-float/2addr v5, v4

    iput v5, v3, Landroid/graphics/RectF;->left:F

    .line 35
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->right:F

    goto :goto_6

    :cond_c
    const/4 v12, 0x2

    .line 36
    iput v4, v3, Landroid/graphics/RectF;->left:F

    const/4 v4, 0x0

    .line 37
    iput v4, v3, Landroid/graphics/RectF;->right:F

    .line 38
    iput v4, v3, Landroid/graphics/RectF;->top:F

    .line 39
    iput v4, v3, Landroid/graphics/RectF;->bottom:F

    goto :goto_7

    :cond_d
    const/4 v4, 0x0

    const/4 v12, 0x2

    .line 40
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    move-result v5

    int-to-float v5, v5

    iput v5, v3, Landroid/graphics/RectF;->left:F

    .line 41
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    move-result v5

    int-to-float v5, v5

    iput v5, v3, Landroid/graphics/RectF;->right:F

    .line 42
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v5

    int-to-float v5, v5

    iput v5, v3, Landroid/graphics/RectF;->top:F

    .line 43
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->bottom:F

    goto :goto_7

    :cond_e
    const/4 v4, 0x0

    const/4 v12, 0x2

    .line 44
    invoke-virtual {v9}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->left:F

    .line 45
    invoke-virtual {v9}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->right:F

    .line 46
    invoke-virtual {v9}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->top:F

    .line 47
    invoke-virtual {v9}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    int-to-float v2, v2

    iput v2, v3, Landroid/graphics/RectF;->bottom:F

    :goto_7
    const/high16 v2, 0x10000

    and-int/2addr v2, v7

    if-eqz v2, :cond_f

    .line 48
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v2

    iget v5, v3, Landroid/graphics/RectF;->left:F

    iget v4, v0, Lׅ/f30;->О:F

    mul-float v5, v5, v4

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v4

    sub-int/2addr v2, v4

    .line 49
    iget v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v4

    iget v5, v3, Landroid/graphics/RectF;->right:F

    iget v12, v0, Lׅ/f30;->О:F

    mul-float v5, v5, v12

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    sub-int/2addr v4, v5

    goto :goto_8

    .line 50
    :cond_f
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v2

    .line 51
    iget v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v4

    :goto_8
    const/high16 v5, 0x20000

    and-int/2addr v5, v7

    if-eqz v5, :cond_10

    .line 52
    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    invoke-virtual {v1, v5}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v5

    iget v12, v3, Landroid/graphics/RectF;->top:F

    move/from16 v25, v2

    iget v2, v0, Lׅ/f30;->О:F

    mul-float v12, v12, v2

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v2

    sub-int/2addr v5, v2

    .line 53
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v2

    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    iget v12, v0, Lׅ/f30;->О:F

    mul-float v3, v3, v12

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    sub-int/2addr v2, v3

    goto :goto_9

    :cond_10
    move/from16 v25, v2

    .line 54
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v5

    .line 55
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v2

    :goto_9
    move v3, v2

    move/from16 v2, v25

    goto :goto_b

    .line 56
    :cond_11
    :goto_a
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v2

    .line 57
    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v4

    .line 58
    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v5

    .line 59
    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    move-result v3

    goto :goto_b

    :cond_12
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    .line 60
    :goto_b
    iput v2, v0, Lׅ/f30;->f:I

    .line 61
    iput v5, v0, Lׅ/f30;->g:I

    .line 62
    iput v4, v0, Lׅ/f30;->h:I

    .line 63
    iput v3, v0, Lׅ/f30;->i:I

    .line 64
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 65
    iget v3, v1, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 66
    iget v4, v1, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 67
    iget v5, v1, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 68
    iget v12, v1, Lcom/maxmpz/widget/base/FastLayout;->d:I

    move/from16 v25, v2

    .line 69
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->e:I

    const/high16 v26, -0x1000000

    and-int v26, v7, v26

    const/high16 v27, 0x40000000    # 2.0f

    const/high16 v10, -0x80000000

    if-eqz v26, :cond_20

    const/high16 v26, -0x10000000

    and-int v26, v7, v26

    if-eqz v26, :cond_19

    move/from16 v26, v2

    .line 70
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    if-ne v2, v10, :cond_14

    .line 71
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastLayout;->f1()Z

    move-result v2

    if-eqz v2, :cond_13

    goto :goto_d

    :cond_13
    :goto_c
    const/high16 v28, -0x80000000

    goto :goto_f

    :cond_14
    :goto_d
    const/high16 v2, 0x10000000

    and-int/2addr v2, v7

    if-eqz v2, :cond_15

    .line 72
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    add-int v25, v25, v2

    sub-int/2addr v12, v2

    :cond_15
    move/from16 v2, v25

    and-int v25, v7, v27

    const/high16 v28, -0x80000000

    if-eqz v25, :cond_16

    .line 73
    iget v10, v1, Lcom/maxmpz/widget/base/FastLayout;->l:I

    sub-int/2addr v4, v10

    sub-int/2addr v12, v10

    :cond_16
    const/high16 v10, 0x20000000

    and-int/2addr v10, v7

    if-eqz v10, :cond_17

    .line 74
    iget v10, v1, Lcom/maxmpz/widget/base/FastLayout;->k:I

    add-int/2addr v3, v10

    sub-int v10, v26, v10

    goto :goto_e

    :cond_17
    move/from16 v10, v26

    :goto_e
    and-int v25, v7, v28

    if-eqz v25, :cond_18

    move/from16 v25, v2

    .line 75
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->m:I

    sub-int/2addr v5, v2

    sub-int v2, v10, v2

    move v10, v2

    move/from16 v2, v25

    goto :goto_10

    :cond_18
    move/from16 v25, v2

    goto :goto_10

    :cond_19
    move/from16 v26, v2

    goto :goto_c

    :goto_f
    move/from16 v2, v25

    move/from16 v10, v26

    :goto_10
    const/high16 v25, 0xf000000

    and-int v25, v7, v25

    if-eqz v25, :cond_1d

    const/high16 v25, 0x1000000

    and-int v25, v7, v25

    if-eqz v25, :cond_1a

    .line 76
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    move-result v25

    sub-int v2, v2, v25

    add-int v12, v12, v25

    :cond_1a
    const/high16 v25, 0x2000000

    and-int v25, v7, v25

    if-eqz v25, :cond_1b

    .line 77
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    move-result v25

    sub-int v3, v3, v25

    add-int v10, v10, v25

    :cond_1b
    const/high16 v25, 0x4000000

    and-int v25, v7, v25

    if-eqz v25, :cond_1c

    .line 78
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    move-result v25

    add-int v4, v4, v25

    add-int v12, v12, v25

    :cond_1c
    const/high16 v25, 0x8000000

    and-int v25, v7, v25

    if-eqz v25, :cond_1d

    .line 79
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    move-result v25

    add-int v5, v5, v25

    add-int v10, v10, v25

    :cond_1d
    move/from16 v35, v3

    move v3, v2

    move v2, v10

    move v10, v5

    move v5, v4

    move/from16 v4, v35

    if-gez v12, :cond_1e

    const/4 v12, 0x0

    :cond_1e
    if-gez v2, :cond_1f

    move/from16 v25, v3

    move v2, v10

    move v3, v12

    const/4 v10, 0x0

    :goto_11
    move v12, v4

    goto :goto_12

    :cond_1f
    move/from16 v25, v10

    move v10, v2

    move/from16 v2, v25

    move/from16 v25, v3

    move v3, v12

    goto :goto_11

    :cond_20
    move/from16 v26, v2

    const/high16 v28, -0x80000000

    move v2, v12

    move v12, v3

    move v3, v2

    move v2, v5

    move/from16 v10, v26

    move v5, v4

    .line 80
    :goto_12
    iget v4, v0, Lׅ/f30;->B:I

    const/high16 v26, 0x400000

    const/high16 v29, 0x3f000000    # 0.5f

    move/from16 v30, v2

    const/4 v2, -0x1

    if-eq v4, v2, :cond_2b

    if-lez v4, :cond_28

    .line 81
    iget-object v2, v0, Lׅ/f30;->c:Landroid/view/View;

    if-eqz v2, :cond_22

    move-object/from16 v31, v2

    .line 82
    invoke-virtual/range {v31 .. v31}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-ne v2, v1, :cond_22

    invoke-virtual/range {v31 .. v31}, Landroid/view/View;->getId()I

    move-result v2

    if-eq v2, v4, :cond_21

    goto :goto_13

    :cond_21
    move-object/from16 v2, v31

    goto :goto_14

    .line 83
    :cond_22
    :goto_13
    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    move-result-object v2

    .line 84
    iput-object v2, v0, Lׅ/f30;->c:Landroid/view/View;

    :goto_14
    if-eqz v2, :cond_27

    .line 85
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, Lׅ/f30;

    .line 86
    iget v1, v4, Lׅ/f30;->r:I

    if-eq v1, v6, :cond_23

    move v1, v7

    add-int/lit8 v7, p6, 0x1

    move/from16 v18, v1

    move/from16 v20, v8

    move/from16 v31, v12

    move/from16 v22, v14

    move/from16 v21, v15

    move/from16 v15, v30

    const/16 v14, 0x2000

    const/16 v30, 0x0

    move-object/from16 v1, p0

    move v12, v3

    move-object v3, v4

    move v8, v5

    move/from16 v4, p3

    move/from16 v5, p4

    .line 87
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V

    goto :goto_15

    :cond_23
    move-object/from16 v1, p0

    move/from16 v18, v7

    move/from16 v20, v8

    move/from16 v31, v12

    move/from16 v22, v14

    move/from16 v21, v15

    move/from16 v15, v30

    const/16 v14, 0x2000

    const/16 v30, 0x0

    move v12, v3

    move-object v3, v4

    move v8, v5

    .line 88
    :goto_15
    iget v2, v0, Lׅ/f30;->С:I

    and-int/lit16 v2, v2, 0x100

    if-nez v2, :cond_25

    .line 89
    iget v2, v3, Lׅ/f30;->C:I

    and-int/2addr v2, v14

    if-nez v2, :cond_24

    .line 90
    iget v2, v3, Lׅ/f30;->l:I

    iget v3, v3, Lׅ/f30;->h:I

    add-int/2addr v2, v3

    iget v3, v0, Lׅ/f30;->f:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->j:I

    :goto_16
    const/16 v33, 0x1

    goto/16 :goto_18

    :cond_24
    and-int v2, v21, v26

    if-nez v2, :cond_2a

    .line 91
    iget v2, v3, Lׅ/f30;->l:I

    iget v3, v0, Lׅ/f30;->f:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->j:I

    goto :goto_16

    .line 92
    :cond_25
    iget v2, v0, Lׅ/f30;->у:F

    cmpl-float v4, v2, v30

    if-eqz v4, :cond_26

    .line 93
    iget v4, v3, Lׅ/f30;->j:I

    iget v5, v0, Lׅ/f30;->f:I

    add-int/2addr v5, v4

    iget v3, v3, Lׅ/f30;->l:I

    sub-int/2addr v3, v4

    int-to-float v3, v3

    mul-float v3, v3, v2

    add-float v3, v3, v29

    float-to-int v2, v3

    add-int/2addr v5, v2

    iput v5, v0, Lׅ/f30;->j:I

    goto :goto_16

    .line 94
    :cond_26
    iget v2, v3, Lׅ/f30;->j:I

    iget v3, v0, Lׅ/f30;->f:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->j:I

    goto :goto_16

    :cond_27
    move/from16 v18, v7

    move/from16 v20, v8

    move/from16 v31, v12

    move/from16 v22, v14

    move/from16 v21, v15

    move/from16 v15, v30

    const/16 v14, 0x2000

    const/16 v30, 0x0

    move v12, v3

    move v8, v5

    goto :goto_17

    :cond_28
    move/from16 v18, v7

    move/from16 v20, v8

    move/from16 v31, v12

    move/from16 v22, v14

    move/from16 v21, v15

    move/from16 v15, v30

    const/4 v2, -0x2

    const/16 v14, 0x2000

    const/16 v30, 0x0

    move v12, v3

    move v8, v5

    if-ne v4, v2, :cond_2a

    .line 95
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    const/high16 v3, -0x80000000

    if-ne v2, v3, :cond_29

    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastLayout;->f1()Z

    move-result v2

    if-eqz v2, :cond_2a

    .line 96
    :cond_29
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    iget v3, v0, Lׅ/f30;->f:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->j:I

    goto :goto_16

    .line 97
    :cond_2a
    :goto_17
    iget v2, v0, Lׅ/f30;->f:I

    add-int v2, v25, v2

    iput v2, v0, Lׅ/f30;->j:I

    goto :goto_16

    :cond_2b
    move/from16 v18, v7

    move/from16 v20, v8

    move/from16 v31, v12

    move/from16 v22, v14

    move/from16 v21, v15

    move/from16 v15, v30

    const/16 v14, 0x2000

    const/16 v30, 0x0

    move v12, v3

    move v8, v5

    and-int/lit8 v2, v21, 0x1

    if-eqz v2, :cond_2c

    int-to-float v2, v12

    .line 98
    iget v3, v0, Lׅ/f30;->у:F

    mul-float v2, v2, v3

    float-to-int v2, v2

    add-int v2, v25, v2

    iget v3, v0, Lׅ/f30;->f:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->j:I

    goto/16 :goto_16

    :cond_2c
    const/4 v2, 0x0

    .line 99
    iput v2, v0, Lׅ/f30;->j:I

    const/16 v33, 0x0

    .line 100
    :goto_18
    iget v2, v0, Lׅ/f30;->А:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_36

    if-lez v2, :cond_33

    .line 101
    iget-object v4, v0, Lׅ/f30;->с:Landroid/view/View;

    if-eqz v4, :cond_2e

    .line 102
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    if-ne v5, v1, :cond_2e

    invoke-virtual {v4}, Landroid/view/View;->getId()I

    move-result v5

    if-eq v5, v2, :cond_2d

    goto :goto_1a

    :cond_2d
    :goto_19
    move-object v2, v4

    goto :goto_1b

    .line 103
    :cond_2e
    :goto_1a
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    move-result-object v4

    .line 104
    iput-object v4, v0, Lׅ/f30;->с:Landroid/view/View;

    goto :goto_19

    :goto_1b
    if-eqz v2, :cond_35

    .line 105
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, Lׅ/f30;

    .line 106
    iget v5, v4, Lׅ/f30;->r:I

    if-eq v5, v6, :cond_2f

    add-int/lit8 v7, p6, 0x1

    move/from16 v5, p4

    move-object v3, v4

    move/from16 v4, p3

    .line 107
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V

    goto :goto_1c

    :cond_2f
    move-object v3, v4

    .line 108
    :goto_1c
    iget v2, v0, Lׅ/f30;->С:I

    and-int/lit16 v2, v2, 0x400

    if-nez v2, :cond_31

    .line 109
    iget v2, v3, Lׅ/f30;->C:I

    and-int/2addr v2, v14

    if-nez v2, :cond_30

    .line 110
    iget v2, v3, Lׅ/f30;->m:I

    iget v3, v3, Lׅ/f30;->i:I

    add-int/2addr v2, v3

    iget v3, v0, Lׅ/f30;->g:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->k:I

    :goto_1d
    const/4 v2, 0x0

    const/4 v4, 0x2

    goto :goto_1e

    :cond_30
    and-int v2, v21, v26

    if-nez v2, :cond_35

    .line 111
    iget v2, v3, Lׅ/f30;->k:I

    iget v3, v0, Lׅ/f30;->g:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->k:I

    goto :goto_1d

    .line 112
    :cond_31
    iget v2, v0, Lׅ/f30;->y:F

    cmpl-float v4, v2, v30

    if-eqz v4, :cond_32

    .line 113
    iget v4, v3, Lׅ/f30;->k:I

    iget v5, v0, Lׅ/f30;->g:I

    add-int/2addr v5, v4

    iget v3, v3, Lׅ/f30;->m:I

    sub-int/2addr v3, v4

    int-to-float v3, v3

    mul-float v3, v3, v2

    add-float v3, v3, v29

    float-to-int v2, v3

    add-int/2addr v5, v2

    iput v5, v0, Lׅ/f30;->k:I

    goto :goto_1d

    .line 114
    :cond_32
    iget v2, v3, Lׅ/f30;->k:I

    iget v3, v0, Lׅ/f30;->g:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->k:I

    goto :goto_1d

    :cond_33
    const/4 v3, -0x2

    if-ne v2, v3, :cond_35

    .line 115
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    const/high16 v3, -0x80000000

    if-ne v2, v3, :cond_34

    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastLayout;->f1()Z

    move-result v2

    if-eqz v2, :cond_35

    .line 116
    :cond_34
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->k:I

    iget v3, v0, Lׅ/f30;->g:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->k:I

    goto :goto_1d

    .line 117
    :cond_35
    iget v2, v0, Lׅ/f30;->g:I

    add-int v2, v31, v2

    iput v2, v0, Lׅ/f30;->k:I

    goto :goto_1d

    :cond_36
    and-int/lit8 v2, v21, 0x4

    if-eqz v2, :cond_37

    int-to-float v2, v10

    .line 118
    iget v3, v0, Lׅ/f30;->y:F

    mul-float v2, v2, v3

    float-to-int v2, v2

    add-int v2, v31, v2

    iget v3, v0, Lׅ/f30;->g:I

    add-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->k:I

    goto :goto_1d

    :cond_37
    const/4 v2, 0x0

    .line 119
    iput v2, v0, Lׅ/f30;->k:I

    const/4 v4, 0x0

    :goto_1e
    or-int v19, v33, v4

    .line 120
    iget v3, v0, Lׅ/f30;->A:I

    const v5, 0x7fffffff

    const/4 v7, -0x1

    if-eq v3, v7, :cond_46

    if-lez v3, :cond_41

    .line 121
    iget-object v2, v0, Lׅ/f30;->a:Landroid/view/View;

    if-eqz v2, :cond_38

    .line 122
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-ne v4, v1, :cond_38

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v4

    if-eq v4, v3, :cond_39

    .line 123
    :cond_38
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    move-result-object v2

    .line 124
    iput-object v2, v0, Lׅ/f30;->a:Landroid/view/View;

    :cond_39
    if-eqz v2, :cond_3e

    .line 125
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, Lׅ/f30;

    .line 126
    iget v4, v3, Lׅ/f30;->r:I

    if-eq v4, v6, :cond_3a

    const/16 v34, -0x1

    add-int/lit8 v7, p6, 0x1

    move/from16 v4, p3

    move/from16 v5, p4

    const/16 v23, 0x0

    .line 127
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V

    goto :goto_1f

    :cond_3a
    const/16 v23, 0x0

    .line 128
    :goto_1f
    iget v2, v0, Lׅ/f30;->С:I

    and-int/lit16 v2, v2, 0x200

    if-nez v2, :cond_3c

    .line 129
    iget v2, v3, Lׅ/f30;->C:I

    and-int/2addr v2, v14

    if-nez v2, :cond_3b

    .line 130
    iget v2, v3, Lׅ/f30;->j:I

    iget v3, v3, Lׅ/f30;->f:I

    sub-int/2addr v2, v3

    iget v3, v0, Lׅ/f30;->h:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->l:I

    :goto_20
    or-int/lit8 v2, v19, 0x4

    move v3, v2

    const/4 v2, -0x3

    :goto_21
    const/high16 v4, -0x80000000

    goto/16 :goto_24

    :cond_3b
    and-int v2, v21, v26

    if-nez v2, :cond_3f

    .line 131
    iget v2, v3, Lׅ/f30;->j:I

    iget v3, v0, Lׅ/f30;->h:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->l:I

    goto :goto_20

    .line 132
    :cond_3c
    iget v2, v0, Lׅ/f30;->К:F

    cmpl-float v4, v2, v30

    if-eqz v4, :cond_3d

    .line 133
    iget v4, v3, Lׅ/f30;->l:I

    iget v5, v0, Lׅ/f30;->h:I

    sub-int v5, v4, v5

    iget v3, v3, Lׅ/f30;->j:I

    sub-int/2addr v4, v3

    int-to-float v3, v4

    mul-float v3, v3, v2

    add-float v3, v3, v29

    float-to-int v2, v3

    sub-int/2addr v5, v2

    iput v5, v0, Lׅ/f30;->l:I

    goto :goto_20

    .line 134
    :cond_3d
    iget v2, v3, Lׅ/f30;->l:I

    iget v3, v0, Lׅ/f30;->h:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->l:I

    goto :goto_20

    :cond_3e
    const/16 v23, 0x0

    :cond_3f
    const/4 v2, -0x3

    :cond_40
    const/high16 v3, -0x80000000

    goto :goto_23

    :cond_41
    const/4 v2, -0x2

    const/16 v23, 0x0

    if-ne v3, v2, :cond_43

    .line 135
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    const/high16 v3, -0x80000000

    if-ne v2, v3, :cond_42

    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastLayout;->f1()Z

    move-result v2

    if-eqz v2, :cond_3f

    .line 136
    :cond_42
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->l:I

    sub-int v5, v8, v2

    iget v2, v0, Lׅ/f30;->h:I

    sub-int/2addr v5, v2

    iput v5, v0, Lׅ/f30;->l:I

    goto :goto_20

    :cond_43
    const/4 v2, -0x3

    if-ne v3, v2, :cond_40

    .line 137
    iget v3, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    iget v4, v0, Lׅ/f30;->h:I

    sub-int/2addr v3, v4

    iput v3, v0, Lׅ/f30;->l:I

    :goto_22
    or-int/lit8 v3, v19, 0x4

    goto :goto_21

    :goto_23
    if-eq v8, v3, :cond_44

    .line 138
    iget v3, v0, Lׅ/f30;->h:I

    sub-int v5, v8, v3

    iput v5, v0, Lׅ/f30;->l:I

    goto :goto_22

    .line 139
    :cond_44
    iget v3, v0, Lׅ/f30;->f:I

    add-int v3, v25, v3

    iput v3, v0, Lׅ/f30;->j:I

    or-int/lit8 v3, v19, 0x1

    const/high16 v4, -0x80000000

    .line 140
    iput v4, v0, Lׅ/f30;->l:I

    .line 141
    :goto_24
    iget v5, v0, Lׅ/f30;->B:I

    const/4 v7, -0x1

    if-ne v5, v7, :cond_45

    and-int/lit8 v5, v21, 0x1

    if-nez v5, :cond_45

    .line 142
    iput v4, v0, Lׅ/f30;->j:I

    :cond_45
    :goto_25
    move v4, v3

    const v3, 0x7fffffff

    goto :goto_28

    :cond_46
    const/4 v2, -0x3

    const/16 v23, 0x0

    and-int/lit8 v3, v21, 0x2

    if-eqz v3, :cond_48

    int-to-float v3, v12

    .line 143
    iget v4, v0, Lׅ/f30;->К:F

    mul-float v3, v3, v4

    float-to-int v3, v3

    add-int v3, v25, v3

    iget v4, v0, Lׅ/f30;->h:I

    sub-int/2addr v3, v4

    iput v3, v0, Lׅ/f30;->l:I

    or-int/lit8 v3, v19, 0x4

    .line 144
    iget v4, v0, Lׅ/f30;->B:I

    if-ne v4, v7, :cond_47

    and-int/lit8 v4, v21, 0x1

    if-nez v4, :cond_47

    const/high16 v4, -0x80000000

    .line 145
    iput v4, v0, Lׅ/f30;->j:I

    goto :goto_25

    :cond_47
    const/high16 v4, -0x80000000

    goto :goto_25

    :cond_48
    const/high16 v4, -0x80000000

    .line 146
    iget v3, v0, Lׅ/f30;->B:I

    if-ne v3, v7, :cond_4b

    and-int/lit8 v3, v21, 0x1

    if-nez v3, :cond_4b

    if-ne v8, v4, :cond_49

    if-lez v22, :cond_4a

    .line 147
    iget v3, v0, Lׅ/f30;->X:I

    and-int/lit8 v3, v3, 0x7

    if-eqz v3, :cond_4a

    const/high16 v4, -0x80000000

    :cond_49
    const v3, 0x7fffffff

    goto :goto_26

    .line 148
    :cond_4a
    iget v3, v0, Lׅ/f30;->f:I

    add-int v3, v25, v3

    iput v3, v0, Lׅ/f30;->j:I

    or-int/lit8 v3, v19, 0x1

    const/high16 v4, -0x80000000

    .line 149
    iput v4, v0, Lׅ/f30;->l:I

    goto :goto_25

    .line 150
    :goto_26
    iput v3, v0, Lׅ/f30;->j:I

    .line 151
    iput v4, v0, Lׅ/f30;->l:I

    :goto_27
    move/from16 v4, v19

    goto :goto_28

    :cond_4b
    const v3, 0x7fffffff

    .line 152
    iput v4, v0, Lׅ/f30;->l:I

    goto :goto_27

    :goto_28
    or-int v19, v19, v4

    .line 153
    iget v4, v0, Lׅ/f30;->х:I

    if-eq v4, v7, :cond_59

    if-lez v4, :cond_53

    .line 154
    iget-object v2, v0, Lׅ/f30;->b:Landroid/view/View;

    if-eqz v2, :cond_4c

    .line 155
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    if-ne v5, v1, :cond_4c

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v5

    if-eq v5, v4, :cond_4d

    .line 156
    :cond_4c
    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    move-result-object v2

    .line 157
    iput-object v2, v0, Lׅ/f30;->b:Landroid/view/View;

    :cond_4d
    if-eqz v2, :cond_52

    .line 158
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, Lׅ/f30;

    .line 159
    iget v5, v4, Lׅ/f30;->r:I

    if-eq v5, v6, :cond_4e

    const/16 v34, -0x1

    add-int/lit8 v7, p6, 0x1

    move/from16 v5, p4

    move-object v3, v4

    move/from16 v4, p3

    .line 160
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V

    goto :goto_29

    :cond_4e
    move-object v3, v4

    .line 161
    :goto_29
    iget v2, v0, Lׅ/f30;->С:I

    and-int/lit16 v2, v2, 0x800

    if-nez v2, :cond_50

    .line 162
    iget v2, v3, Lׅ/f30;->C:I

    and-int/2addr v2, v14

    if-nez v2, :cond_4f

    .line 163
    iget v2, v3, Lׅ/f30;->k:I

    iget v3, v3, Lׅ/f30;->g:I

    sub-int/2addr v2, v3

    iget v3, v0, Lׅ/f30;->i:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->m:I

    :goto_2a
    or-int/lit8 v2, v19, 0x8

    const/high16 v3, -0x80000000

    goto/16 :goto_2c

    :cond_4f
    and-int v2, v21, v26

    if-nez v2, :cond_52

    .line 164
    iget v2, v3, Lׅ/f30;->k:I

    iget v3, v0, Lׅ/f30;->i:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->m:I

    goto :goto_2a

    .line 165
    :cond_50
    iget v2, v0, Lׅ/f30;->K:F

    cmpl-float v4, v2, v30

    if-eqz v4, :cond_51

    .line 166
    iget v4, v3, Lׅ/f30;->m:I

    iget v5, v0, Lׅ/f30;->i:I

    sub-int v5, v4, v5

    iget v3, v3, Lׅ/f30;->k:I

    sub-int/2addr v4, v3

    int-to-float v3, v4

    mul-float v3, v3, v2

    add-float v3, v3, v29

    float-to-int v2, v3

    sub-int/2addr v5, v2

    iput v5, v0, Lׅ/f30;->m:I

    goto :goto_2a

    .line 167
    :cond_51
    iget v2, v3, Lׅ/f30;->m:I

    iget v3, v0, Lׅ/f30;->i:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->m:I

    goto :goto_2a

    :cond_52
    const/high16 v3, -0x80000000

    goto :goto_2b

    :cond_53
    const/4 v3, -0x2

    if-ne v4, v3, :cond_55

    .line 168
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->j:I

    const/high16 v3, -0x80000000

    if-ne v2, v3, :cond_54

    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastLayout;->f1()Z

    move-result v2

    if-eqz v2, :cond_52

    .line 169
    :cond_54
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->m:I

    sub-int v2, v15, v2

    iget v3, v0, Lׅ/f30;->i:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->m:I

    goto :goto_2a

    :cond_55
    if-ne v4, v2, :cond_52

    .line 170
    iget v2, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    iget v3, v0, Lׅ/f30;->i:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->m:I

    goto :goto_2a

    :goto_2b
    if-eq v15, v3, :cond_56

    .line 171
    iget v2, v0, Lׅ/f30;->i:I

    sub-int v2, v15, v2

    iput v2, v0, Lׅ/f30;->m:I

    goto :goto_2a

    :cond_56
    and-int/lit8 v2, v19, 0x2

    if-eqz v2, :cond_57

    .line 172
    iget v2, v0, Lׅ/f30;->g:I

    add-int v2, v31, v2

    iput v2, v0, Lׅ/f30;->k:I

    or-int/lit8 v2, v19, 0x2

    const/high16 v3, -0x80000000

    .line 173
    iput v3, v0, Lׅ/f30;->m:I

    goto :goto_2c

    :cond_57
    const/high16 v3, -0x80000000

    .line 174
    iput v3, v0, Lׅ/f30;->m:I

    move/from16 v2, v19

    .line 175
    :goto_2c
    iget v4, v0, Lׅ/f30;->А:I

    const/4 v14, -0x1

    if-ne v4, v14, :cond_58

    and-int/lit8 v4, v21, 0x4

    if-nez v4, :cond_58

    and-int/lit8 v4, v2, 0x2

    if-nez v4, :cond_58

    .line 176
    iput v3, v0, Lׅ/f30;->k:I

    :cond_58
    :goto_2d
    move v3, v2

    const v2, 0x7fffffff

    goto :goto_30

    :cond_59
    const/4 v14, -0x1

    and-int/lit8 v2, v21, 0x8

    if-eqz v2, :cond_5b

    int-to-float v2, v10

    .line 177
    iget v3, v0, Lׅ/f30;->K:F

    mul-float v2, v2, v3

    float-to-int v2, v2

    add-int v2, v31, v2

    iget v3, v0, Lׅ/f30;->i:I

    sub-int/2addr v2, v3

    iput v2, v0, Lׅ/f30;->m:I

    or-int/lit8 v2, v19, 0x8

    .line 178
    iget v3, v0, Lׅ/f30;->А:I

    if-ne v3, v14, :cond_5a

    and-int/lit8 v3, v21, 0x4

    if-nez v3, :cond_5a

    const/high16 v3, -0x80000000

    .line 179
    iput v3, v0, Lׅ/f30;->k:I

    goto :goto_2d

    :cond_5a
    const/high16 v3, -0x80000000

    goto :goto_2d

    :cond_5b
    const/high16 v3, -0x80000000

    .line 180
    iget v2, v0, Lׅ/f30;->А:I

    if-ne v2, v14, :cond_5e

    and-int/lit8 v2, v21, 0x4

    if-nez v2, :cond_5e

    if-ne v15, v3, :cond_5d

    if-lez v22, :cond_5c

    .line 181
    iget v2, v0, Lׅ/f30;->X:I

    and-int/lit8 v2, v2, 0x70

    if-eqz v2, :cond_5c

    const/high16 v3, -0x80000000

    goto :goto_2e

    .line 182
    :cond_5c
    iget v2, v0, Lׅ/f30;->g:I

    add-int v2, v31, v2

    iput v2, v0, Lׅ/f30;->k:I

    or-int/lit8 v2, v19, 0x2

    const/high16 v3, -0x80000000

    .line 183
    iput v3, v0, Lׅ/f30;->m:I

    goto :goto_2d

    .line 184
    :cond_5d
    :goto_2e
    iput v3, v0, Lׅ/f30;->m:I

    const v2, 0x7fffffff

    .line 185
    iput v2, v0, Lׅ/f30;->k:I

    :goto_2f
    move/from16 v3, v19

    goto :goto_30

    :cond_5e
    const v2, 0x7fffffff

    .line 186
    iput v3, v0, Lׅ/f30;->m:I

    goto :goto_2f

    :goto_30
    or-int v19, v19, v3

    and-int/lit8 v3, v18, 0x2

    if-eqz v3, :cond_5f

    const/4 v4, 0x1

    :goto_31
    const/16 v32, 0x1

    goto :goto_32

    :cond_5f
    const/4 v4, 0x0

    goto :goto_31

    :goto_32
    and-int/lit8 v3, v18, 0x1

    if-nez v3, :cond_60

    const/16 v18, 0x1

    goto :goto_33

    :cond_60
    const/16 v18, 0x0

    :goto_33
    if-nez v16, :cond_6f

    and-int/lit8 v3, v19, 0x5

    const/4 v5, 0x5

    if-ne v3, v5, :cond_63

    .line 187
    iget v3, v0, Lׅ/f30;->l:I

    iget v6, v0, Lׅ/f30;->j:I

    sub-int/2addr v3, v6

    if-eqz v18, :cond_62

    .line 188
    iget v6, v0, Lׅ/f30;->Р:I

    if-le v3, v6, :cond_61

    and-int/lit8 v19, v19, -0x5

    const/high16 v7, -0x80000000

    .line 189
    iput v7, v0, Lׅ/f30;->l:I

    move v3, v6

    goto :goto_34

    :cond_61
    const/high16 v7, -0x80000000

    if-ge v3, v13, :cond_62

    and-int/lit8 v19, v19, -0x5

    .line 190
    iput v7, v0, Lׅ/f30;->l:I

    move v3, v13

    .line 191
    :cond_62
    :goto_34
    iget v6, v0, Lׅ/f30;->O:F

    const/high16 v7, 0x40000000    # 2.0f

    invoke-static {v3, v7, v4, v6}, Lcom/maxmpz/widget/base/FastLayout;->s1(IIZF)I

    move-result v3

    move-object v2, v0

    move v9, v8

    move/from16 v24, v12

    move/from16 v5, v20

    const/4 v0, 0x5

    move/from16 v12, p5

    move/from16 v20, v3

    move v8, v4

    goto :goto_35

    :cond_63
    move-object v2, v0

    move v7, v8

    move v3, v12

    move/from16 v5, v20

    move/from16 v6, v25

    const/4 v0, 0x5

    move/from16 v12, p5

    move v8, v4

    move/from16 v4, p3

    .line 192
    invoke-virtual/range {v1 .. v9}, Lcom/maxmpz/widget/base/FastLayout;->h1(Lׅ/f30;IIIIIZLandroid/view/View;)I

    move-result v20

    move/from16 v24, v3

    move v9, v7

    :goto_35
    and-int/lit8 v1, v19, 0xa

    const/16 v3, 0xa

    if-ne v1, v3, :cond_66

    .line 193
    iget v1, v2, Lׅ/f30;->m:I

    iget v4, v2, Lׅ/f30;->k:I

    sub-int/2addr v1, v4

    if-eqz v18, :cond_65

    .line 194
    iget v4, v2, Lׅ/f30;->P:I

    if-le v1, v4, :cond_64

    and-int/lit8 v19, v19, -0x9

    const/high16 v7, -0x80000000

    .line 195
    iput v7, v2, Lׅ/f30;->m:I

    move v1, v4

    goto :goto_36

    :cond_64
    const/high16 v7, -0x80000000

    if-ge v1, v11, :cond_65

    and-int/lit8 v19, v19, -0x9

    .line 196
    iput v7, v2, Lׅ/f30;->m:I

    move v1, v11

    .line 197
    :cond_65
    :goto_36
    iget v4, v2, Lׅ/f30;->O:F

    const/high16 v7, 0x40000000    # 2.0f

    invoke-static {v1, v7, v8, v4}, Lcom/maxmpz/widget/base/FastLayout;->s1(IIZF)I

    move-result v1

    move v6, v1

    move-object v1, v2

    move v2, v5

    move/from16 v32, v8

    move v5, v10

    move/from16 v30, v15

    const/16 v10, 0xa

    move-object/from16 v8, p0

    move-object/from16 v0, p1

    move/from16 v7, v19

    move/from16 v4, v20

    move/from16 v3, v24

    const/4 v15, 0x5

    goto :goto_37

    :cond_66
    move-object/from16 v1, p0

    move/from16 v4, p4

    move v3, v10

    move v7, v15

    move/from16 v6, v31

    const/16 v10, 0xa

    .line 198
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/widget/base/FastLayout;->g1(Lׅ/f30;IIIIIZ)I

    move-result v15

    move/from16 v30, v7

    move/from16 v32, v8

    move-object v8, v1

    move-object/from16 v1, p2

    move v2, v5

    move v6, v15

    move v5, v3

    move-object/from16 v0, p1

    move/from16 v7, v19

    move/from16 v4, v20

    const/4 v15, 0x5

    move/from16 v3, v24

    .line 199
    :goto_37
    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->t1(Landroid/view/View;Lׅ/f30;IIIIII)V

    move-object v0, v1

    move/from16 v20, v2

    move/from16 v24, v3

    move/from16 v26, v5

    move/from16 v19, v7

    .line 200
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v1

    .line 201
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v2

    if-eqz v18, :cond_6b

    if-ge v1, v13, :cond_67

    goto :goto_38

    .line 202
    :cond_67
    iget v13, v0, Lׅ/f30;->Р:I

    if-le v1, v13, :cond_68

    goto :goto_38

    :cond_68
    move v13, v1

    :goto_38
    if-ge v2, v11, :cond_69

    :goto_39
    move v4, v13

    goto :goto_3a

    .line 203
    :cond_69
    iget v11, v0, Lׅ/f30;->P:I

    if-le v2, v11, :cond_6a

    goto :goto_39

    :cond_6a
    move v11, v2

    goto :goto_39

    :cond_6b
    move v4, v1

    move v11, v2

    :goto_3a
    if-eqz v32, :cond_6e

    int-to-float v1, v4

    .line 204
    iget v2, v0, Lׅ/f30;->О:F

    mul-float v1, v1, v2

    add-float v1, v1, v29

    float-to-int v1, v1

    int-to-float v3, v11

    mul-float v3, v3, v2

    add-float v3, v3, v29

    float-to-int v2, v3

    and-int/lit8 v3, v19, 0x5

    if-ne v3, v15, :cond_6c

    .line 205
    iget v3, v0, Lׅ/f30;->j:I

    add-int/2addr v3, v1

    iput v3, v0, Lׅ/f30;->l:I

    :cond_6c
    and-int/lit8 v3, v19, 0xa

    if-ne v3, v10, :cond_6d

    .line 206
    iget v3, v0, Lׅ/f30;->k:I

    add-int/2addr v3, v2

    iput v3, v0, Lׅ/f30;->m:I

    :cond_6d
    move v10, v1

    move v13, v4

    move v15, v11

    move v11, v2

    goto :goto_3b

    :cond_6e
    move v10, v4

    move v13, v10

    move v15, v11

    goto :goto_3b

    :cond_6f
    move v9, v8

    move/from16 v26, v10

    move/from16 v24, v12

    move/from16 v30, v15

    move/from16 v12, p5

    move-object v8, v1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    .line 207
    :goto_3b
    iget v1, v0, Lׅ/f30;->Х:I

    if-eq v1, v14, :cond_70

    .line 208
    invoke-virtual {v8, v1}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_71

    .line 209
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v1

    const/16 v2, 0x8

    if-ne v1, v2, :cond_70

    goto :goto_3c

    :cond_70
    const v1, 0x7fffffff

    goto :goto_3f

    :cond_71
    :goto_3c
    and-int/lit8 v1, v21, 0x3

    if-nez v1, :cond_72

    .line 210
    iget v1, v0, Lׅ/f30;->B:I

    if-ne v1, v14, :cond_72

    iget v1, v0, Lׅ/f30;->A:I

    if-eq v1, v14, :cond_73

    :cond_72
    const v1, 0x7fffffff

    goto :goto_3d

    :cond_73
    const v1, 0x7fffffff

    goto :goto_3e

    .line 211
    :goto_3d
    iput v1, v0, Lׅ/f30;->j:I

    const/high16 v3, -0x80000000

    .line 212
    iput v3, v0, Lׅ/f30;->l:I

    :goto_3e
    and-int/lit8 v2, v21, 0xc

    if-nez v2, :cond_74

    .line 213
    iget v2, v0, Lׅ/f30;->А:I

    if-ne v2, v14, :cond_74

    iget v2, v0, Lׅ/f30;->х:I

    if-eq v2, v14, :cond_75

    .line 214
    :cond_74
    iput v1, v0, Lׅ/f30;->k:I

    const/high16 v3, -0x80000000

    .line 215
    iput v3, v0, Lׅ/f30;->m:I

    :cond_75
    :goto_3f
    if-lez v22, :cond_7d

    .line 216
    iget-object v2, v0, Lׅ/f30;->e:Landroid/view/View;

    if-eqz v2, :cond_76

    .line 217
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    if-ne v3, v8, :cond_76

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v3

    move/from16 v4, v22

    if-eq v3, v4, :cond_77

    goto :goto_40

    :cond_76
    move/from16 v4, v22

    .line 218
    :goto_40
    invoke-virtual {v8, v4}, Lcom/maxmpz/widget/base/FastLayout;->k1(I)Landroid/view/View;

    move-result-object v2

    iput-object v2, v0, Lׅ/f30;->e:Landroid/view/View;

    :cond_77
    if-eqz v2, :cond_7d

    .line 219
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, Lׅ/f30;

    .line 220
    iget v4, v3, Lׅ/f30;->r:I

    if-eq v4, v12, :cond_78

    const/4 v14, 0x1

    add-int/lit8 v7, p6, 0x1

    move/from16 v4, p3

    move/from16 v5, p4

    move-object v1, v8

    move v6, v12

    const v8, 0x7fffffff

    .line 221
    :try_start_0
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->q1(Landroid/view/View;Lׅ/f30;IIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_41

    :catchall_0
    move-exception v0

    throw v0

    :cond_78
    const v8, 0x7fffffff

    const/4 v14, 0x1

    .line 222
    :goto_41
    iget v1, v0, Lׅ/f30;->C:I

    and-int/lit16 v2, v1, 0x300

    if-eqz v2, :cond_7a

    and-int/lit16 v4, v1, 0x100

    if-eqz v4, :cond_79

    goto :goto_42

    :cond_79
    move v5, v9

    move/from16 v4, v25

    goto :goto_43

    .line 223
    :cond_7a
    :goto_42
    iget v4, v3, Lׅ/f30;->j:I

    .line 224
    iget v5, v3, Lׅ/f30;->l:I

    :goto_43
    if-eqz v2, :cond_7c

    and-int/lit16 v1, v1, 0x200

    if-eqz v1, :cond_7b

    goto :goto_45

    :cond_7b
    :goto_44
    move v2, v4

    move v3, v5

    goto :goto_46

    .line 225
    :cond_7c
    :goto_45
    iget v1, v3, Lׅ/f30;->k:I

    .line 226
    iget v2, v3, Lׅ/f30;->m:I

    move/from16 v31, v1

    move/from16 v30, v2

    goto :goto_44

    :cond_7d
    const v8, 0x7fffffff

    const/4 v14, 0x1

    move v3, v9

    move/from16 v2, v25

    .line 227
    :goto_46
    iget v1, v0, Lׅ/f30;->С:I

    and-int/lit8 v1, v1, 0x10

    if-eqz v1, :cond_7e

    const/4 v5, 0x1

    goto :goto_47

    :cond_7e
    const/4 v5, 0x0

    .line 228
    :goto_47
    iget v1, v0, Lׅ/f30;->j:I

    if-ne v1, v8, :cond_7f

    iget v4, v0, Lׅ/f30;->k:I

    if-ne v4, v8, :cond_7f

    .line 229
    iget v1, v0, Lׅ/f30;->X:I

    iget v6, v0, Lׅ/f30;->f:I

    iget v7, v0, Lׅ/f30;->h:I

    move-object v8, v0

    move v0, v1

    move v1, v10

    move/from16 v4, v16

    move-object/from16 v10, p1

    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->n1(IIIIZZII)I

    move-result v0

    move/from16 v16, v1

    iput v0, v8, Lׅ/f30;->j:I

    .line 230
    iget v0, v8, Lׅ/f30;->X:I

    iget v6, v8, Lׅ/f30;->g:I

    iget v7, v8, Lׅ/f30;->i:I

    move v1, v11

    move/from16 v3, v30

    move/from16 v2, v31

    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->o1(IIIIZZII)I

    move-result v0

    iput v0, v8, Lׅ/f30;->k:I

    move-object v14, v8

    const/high16 v3, -0x80000000

    move v11, v4

    goto :goto_49

    :cond_7f
    move/from16 v4, v16

    move/from16 v16, v10

    move-object/from16 v10, p1

    if-ne v1, v8, :cond_80

    .line 231
    iget v1, v0, Lׅ/f30;->X:I

    iget v6, v0, Lׅ/f30;->f:I

    iget v7, v0, Lׅ/f30;->h:I

    move-object v14, v0

    move v0, v1

    move/from16 v1, v16

    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->n1(IIIIZZII)I

    move-result v0

    iput v0, v14, Lׅ/f30;->j:I

    goto :goto_48

    :cond_80
    move-object v14, v0

    const/high16 v3, -0x80000000

    if-ne v1, v3, :cond_81

    .line 232
    iget v0, v14, Lׅ/f30;->l:I

    sub-int v0, v0, v16

    iput v0, v14, Lׅ/f30;->j:I

    .line 233
    :cond_81
    :goto_48
    iget v0, v14, Lׅ/f30;->k:I

    if-ne v0, v8, :cond_82

    .line 234
    iget v0, v14, Lׅ/f30;->X:I

    iget v6, v14, Lׅ/f30;->g:I

    iget v7, v14, Lׅ/f30;->i:I

    move v1, v11

    move/from16 v3, v30

    move/from16 v2, v31

    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->o1(IIIIZZII)I

    move-result v0

    move v11, v4

    iput v0, v14, Lׅ/f30;->k:I

    const/high16 v3, -0x80000000

    goto :goto_49

    :cond_82
    move v1, v11

    const/high16 v3, -0x80000000

    move v11, v4

    if-ne v0, v3, :cond_83

    .line 235
    iget v0, v14, Lׅ/f30;->m:I

    sub-int/2addr v0, v1

    iput v0, v14, Lׅ/f30;->k:I

    .line 236
    :cond_83
    :goto_49
    iget v0, v14, Lׅ/f30;->l:I

    if-ne v0, v3, :cond_84

    .line 237
    iget v0, v14, Lׅ/f30;->j:I

    add-int v0, v0, v16

    iput v0, v14, Lׅ/f30;->l:I

    .line 238
    :cond_84
    iget v0, v14, Lׅ/f30;->m:I

    if-ne v0, v3, :cond_85

    .line 239
    iget v0, v14, Lׅ/f30;->k:I

    add-int/2addr v0, v1

    iput v0, v14, Lׅ/f30;->m:I

    :cond_85
    if-nez v11, :cond_86

    move v5, v9

    move-object v2, v14

    move/from16 v8, v16

    move/from16 v3, v20

    move/from16 v6, v24

    move/from16 v4, v25

    move/from16 v7, v26

    move v9, v1

    move-object/from16 v1, p0

    .line 240
    invoke-virtual/range {v1 .. v9}, Lcom/maxmpz/widget/base/FastLayout;->e1(Lׅ/f30;IIIIIII)V

    goto :goto_4a

    :cond_86
    move-object/from16 v1, p0

    move-object v2, v14

    .line 241
    :goto_4a
    iget v0, v2, Lׅ/f30;->j:I

    add-int/2addr v0, v13

    iput v0, v2, Lׅ/f30;->n:I

    .line 242
    iget v0, v2, Lׅ/f30;->k:I

    add-int/2addr v0, v15

    iput v0, v2, Lׅ/f30;->q:I

    .line 243
    iput v12, v2, Lׅ/f30;->r:I

    if-nez v11, :cond_8f

    .line 244
    iget v0, v2, Lׅ/f30;->o:I

    if-ltz v0, :cond_8f

    const/4 v3, 0x4

    if-ge v0, v3, :cond_8f

    .line 245
    iget-object v4, v1, Lcom/maxmpz/widget/base/FastLayout;->h:[Lׅ/e30;

    if-nez v4, :cond_87

    .line 246
    new-array v4, v3, [Lׅ/e30;

    iput-object v4, v1, Lcom/maxmpz/widget/base/FastLayout;->h:[Lׅ/e30;

    :cond_87
    if-ltz v0, :cond_8f

    if-lt v0, v3, :cond_88

    goto :goto_4f

    .line 247
    :cond_88
    aget-object v3, v4, v0

    if-nez v3, :cond_89

    .line 248
    new-instance v3, Lׅ/e30;

    .line 249
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 250
    new-instance v5, Landroid/graphics/Rect;

    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    iput-object v5, v3, Lׅ/e30;->X:Ljava/lang/Object;

    .line 251
    aput-object v3, v4, v0

    .line 252
    :cond_89
    iget-boolean v0, v3, Lׅ/e30;->х:Z

    if-nez v0, :cond_8a

    .line 253
    iget-object v0, v3, Lׅ/e30;->X:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Rect;

    iget v4, v1, Lcom/maxmpz/widget/base/FastLayout;->о:I

    iget v5, v1, Lcom/maxmpz/widget/base/FastLayout;->o:I

    iget v6, v1, Lcom/maxmpz/widget/base/FastLayout;->C:I

    iget v7, v1, Lcom/maxmpz/widget/base/FastLayout;->С:I

    invoke-virtual {v0, v4, v5, v6, v7}, Landroid/graphics/Rect;->set(IIII)V

    const/4 v12, 0x1

    .line 254
    iput-boolean v12, v3, Lׅ/e30;->х:Z

    goto :goto_4b

    :cond_8a
    const/4 v12, 0x1

    .line 255
    :goto_4b
    iget-object v0, v1, Lcom/maxmpz/widget/base/FastLayout;->g:Lׅ/bx;

    if-nez v0, :cond_8b

    .line 256
    new-instance v0, Lׅ/bx;

    invoke-direct {v0}, Lׅ/bx;-><init>()V

    iput-object v0, v1, Lcom/maxmpz/widget/base/FastLayout;->g:Lׅ/bx;

    .line 257
    :cond_8b
    invoke-virtual {v0, v10}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 258
    iget v0, v2, Lׅ/f30;->С:I

    and-int/lit8 v0, v0, 0x10

    if-eqz v0, :cond_8c

    const/4 v4, 0x1

    goto :goto_4c

    :cond_8c
    const/4 v4, 0x0

    .line 259
    :goto_4c
    iget v0, v3, Lׅ/e30;->В:I

    iget v5, v2, Lׅ/f30;->l:I

    iget v6, v2, Lׅ/f30;->j:I

    sub-int/2addr v5, v6

    if-eqz v4, :cond_8d

    const/4 v6, 0x0

    goto :goto_4d

    :cond_8d
    iget v6, v2, Lׅ/f30;->f:I

    iget v7, v2, Lׅ/f30;->h:I

    add-int/2addr v6, v7

    :goto_4d
    add-int/2addr v5, v6

    add-int/2addr v5, v0

    iput v5, v3, Lׅ/e30;->В:I

    .line 260
    iget v0, v3, Lׅ/e30;->B:I

    iget v5, v2, Lׅ/f30;->m:I

    iget v6, v2, Lׅ/f30;->k:I

    sub-int/2addr v5, v6

    if-eqz v4, :cond_8e

    const/4 v4, 0x0

    goto :goto_4e

    :cond_8e
    iget v4, v2, Lׅ/f30;->g:I

    iget v2, v2, Lׅ/f30;->i:I

    add-int/2addr v4, v2

    :goto_4e
    add-int/2addr v5, v4

    add-int/2addr v5, v0

    iput v5, v3, Lׅ/e30;->B:I

    :cond_8f
    :goto_4f
    return-void
.end method

.method public final r1(IIIIIIIIII)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v9, p8

    .line 4
    .line 5
    move/from16 v10, p9

    .line 6
    .line 7
    iget-object v1, v0, Lcom/maxmpz/widget/base/FastLayout;->f:Lׅ/bx;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Lׅ/bx;

    .line 12
    .line 13
    invoke-direct {v1}, Lׅ/bx;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, v0, Lcom/maxmpz/widget/base/FastLayout;->f:Lׅ/bx;

    .line 17
    .line 18
    :goto_0
    move-object v11, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {v1}, Lׅ/bx;->clear()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    move/from16 v2, p1

    .line 29
    .line 30
    :goto_2
    if-ge v2, v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Lׅ/f30;

    .line 41
    .line 42
    iget v4, v4, Lׅ/f30;->C:I

    .line 43
    .line 44
    and-int/lit16 v4, v4, 0xc00

    .line 45
    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    invoke-virtual {v11, v3}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    iget v12, v11, Lׅ/bx;->A:I

    .line 55
    .line 56
    const/4 v13, 0x0

    .line 57
    if-lez v12, :cond_9

    .line 58
    .line 59
    iget-object v1, v11, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 60
    .line 61
    aget-object v1, v1, v13

    .line 62
    .line 63
    check-cast v1, Landroid/view/View;

    .line 64
    .line 65
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lׅ/f30;

    .line 70
    .line 71
    iget v1, v1, Lׅ/f30;->C:I

    .line 72
    .line 73
    and-int/lit16 v1, v1, 0x4000

    .line 74
    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    add-int/lit8 v1, v12, -0x1

    .line 78
    .line 79
    move v8, v1

    .line 80
    const/4 v14, 0x0

    .line 81
    const/4 v15, 0x0

    .line 82
    :goto_3
    if-ltz v8, :cond_5

    .line 83
    .line 84
    iget-object v1, v11, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 85
    .line 86
    aget-object v1, v1, v8

    .line 87
    .line 88
    check-cast v1, Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Lׅ/f30;

    .line 95
    .line 96
    iget v3, v2, Lׅ/f30;->C:I

    .line 97
    .line 98
    move/from16 v5, p4

    .line 99
    .line 100
    move/from16 v7, p5

    .line 101
    .line 102
    move/from16 v4, p6

    .line 103
    .line 104
    move/from16 v6, p7

    .line 105
    .line 106
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->d1(Landroid/view/View;Lׅ/f30;IIIII)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_4

    .line 111
    .line 112
    and-int/lit16 v0, v3, 0x800

    .line 113
    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    add-int/lit8 v14, v14, 0x1

    .line 117
    .line 118
    :cond_3
    and-int/lit16 v0, v3, 0x400

    .line 119
    .line 120
    if-eqz v0, :cond_4

    .line 121
    .line 122
    add-int/lit8 v15, v15, 0x1

    .line 123
    .line 124
    :cond_4
    add-int/lit8 v8, v8, -0x1

    .line 125
    .line 126
    move-object/from16 v0, p0

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_5
    move-object/from16 v0, p0

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_6
    const/4 v8, 0x0

    .line 133
    const/4 v14, 0x0

    .line 134
    const/4 v15, 0x0

    .line 135
    :goto_4
    if-ge v8, v12, :cond_5

    .line 136
    .line 137
    iget-object v0, v11, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 138
    .line 139
    aget-object v0, v0, v8

    .line 140
    .line 141
    move-object v1, v0

    .line 142
    check-cast v1, Landroid/view/View;

    .line 143
    .line 144
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    move-object v2, v0

    .line 149
    check-cast v2, Lׅ/f30;

    .line 150
    .line 151
    iget v3, v2, Lׅ/f30;->C:I

    .line 152
    .line 153
    move-object/from16 v0, p0

    .line 154
    .line 155
    move/from16 v5, p4

    .line 156
    .line 157
    move/from16 v7, p5

    .line 158
    .line 159
    move/from16 v4, p6

    .line 160
    .line 161
    move/from16 v6, p7

    .line 162
    .line 163
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->d1(Landroid/view/View;Lׅ/f30;IIIII)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-eqz v1, :cond_8

    .line 168
    .line 169
    and-int/lit16 v1, v3, 0x800

    .line 170
    .line 171
    if-eqz v1, :cond_7

    .line 172
    .line 173
    add-int/lit8 v14, v14, 0x1

    .line 174
    .line 175
    :cond_7
    and-int/lit16 v1, v3, 0x400

    .line 176
    .line 177
    if-eqz v1, :cond_8

    .line 178
    .line 179
    add-int/lit8 v15, v15, 0x1

    .line 180
    .line 181
    :cond_8
    add-int/lit8 v8, v8, 0x1

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_9
    const/4 v14, 0x0

    .line 185
    const/4 v15, 0x0

    .line 186
    :goto_5
    iget v1, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 187
    .line 188
    sub-int/2addr v1, v9

    .line 189
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 190
    .line 191
    sub-int/2addr v2, v10

    .line 192
    sub-int v1, p6, v1

    .line 193
    .line 194
    sub-int v2, p7, v2

    .line 195
    .line 196
    if-gez v1, :cond_a

    .line 197
    .line 198
    const/4 v1, 0x0

    .line 199
    :cond_a
    if-gez v2, :cond_b

    .line 200
    .line 201
    const/4 v2, 0x0

    .line 202
    :cond_b
    const/16 v24, 0x1

    .line 203
    .line 204
    if-gtz v15, :cond_c

    .line 205
    .line 206
    const/4 v15, 0x1

    .line 207
    :cond_c
    if-gtz v14, :cond_d

    .line 208
    .line 209
    const/4 v14, 0x1

    .line 210
    :cond_d
    int-to-float v1, v1

    .line 211
    int-to-float v3, v15

    .line 212
    div-float v15, v1, v3

    .line 213
    .line 214
    int-to-float v1, v2

    .line 215
    int-to-float v2, v14

    .line 216
    div-float v14, v1, v2

    .line 217
    .line 218
    const/4 v1, 0x0

    .line 219
    :goto_6
    if-ge v1, v12, :cond_1c

    .line 220
    .line 221
    iget-object v2, v11, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 222
    .line 223
    aget-object v2, v2, v1

    .line 224
    .line 225
    move-object v8, v2

    .line 226
    check-cast v8, Landroid/view/View;

    .line 227
    .line 228
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    check-cast v2, Lׅ/f30;

    .line 233
    .line 234
    iget v4, v2, Lׅ/f30;->C:I

    .line 235
    .line 236
    and-int/lit16 v3, v4, 0x1000

    .line 237
    .line 238
    if-eqz v3, :cond_1a

    .line 239
    .line 240
    iget v3, v2, Lׅ/f30;->о:F

    .line 241
    .line 242
    const v5, 0x8000

    .line 243
    .line 244
    .line 245
    and-int/2addr v5, v4

    .line 246
    if-eqz v5, :cond_e

    .line 247
    .line 248
    iget v5, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 249
    .line 250
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    iput v5, v2, Lׅ/f30;->f:I

    .line 255
    .line 256
    iget v5, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 257
    .line 258
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    iput v5, v2, Lׅ/f30;->g:I

    .line 263
    .line 264
    iget v5, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 265
    .line 266
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    iput v5, v2, Lׅ/f30;->i:I

    .line 271
    .line 272
    iget v5, v2, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 273
    .line 274
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 275
    .line 276
    .line 277
    move-result v5

    .line 278
    iput v5, v2, Lׅ/f30;->h:I

    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_e
    iput v13, v2, Lׅ/f30;->f:I

    .line 282
    .line 283
    iput v13, v2, Lׅ/f30;->g:I

    .line 284
    .line 285
    iput v13, v2, Lׅ/f30;->i:I

    .line 286
    .line 287
    iput v13, v2, Lׅ/f30;->h:I

    .line 288
    .line 289
    :goto_7
    iget v5, v0, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 290
    .line 291
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 292
    .line 293
    move v7, v6

    .line 294
    iget v6, v0, Lcom/maxmpz/widget/base/FastLayout;->C:I

    .line 295
    .line 296
    iget v13, v0, Lcom/maxmpz/widget/base/FastLayout;->С:I

    .line 297
    .line 298
    and-int/lit16 v0, v4, 0x2000

    .line 299
    .line 300
    if-eqz v0, :cond_f

    .line 301
    .line 302
    move-object/from16 v13, p0

    .line 303
    .line 304
    move/from16 v25, v1

    .line 305
    .line 306
    move-object v1, v2

    .line 307
    const/4 v0, 0x0

    .line 308
    const/4 v2, 0x0

    .line 309
    goto/16 :goto_f

    .line 310
    .line 311
    :cond_f
    sget v0, Lcom/maxmpz/widget/base/FastLayout;->r:I

    .line 312
    .line 313
    const/high16 v16, 0x3f000000    # 0.5f

    .line 314
    .line 315
    if-eqz p4, :cond_13

    .line 316
    .line 317
    if-eqz p6, :cond_13

    .line 318
    .line 319
    move/from16 v17, v1

    .line 320
    .line 321
    and-int/lit16 v1, v4, 0x400

    .line 322
    .line 323
    if-eqz v1, :cond_12

    .line 324
    .line 325
    mul-float v1, v15, v3

    .line 326
    .line 327
    add-float v1, v1, v16

    .line 328
    .line 329
    float-to-int v1, v1

    .line 330
    iget v5, v2, Lׅ/f30;->f:I

    .line 331
    .line 332
    sub-int/2addr v1, v5

    .line 333
    iget v5, v2, Lׅ/f30;->h:I

    .line 334
    .line 335
    sub-int/2addr v1, v5

    .line 336
    iget v5, v2, Lׅ/f30;->Р:I

    .line 337
    .line 338
    if-le v1, v5, :cond_10

    .line 339
    .line 340
    :goto_8
    move v1, v5

    .line 341
    goto :goto_9

    .line 342
    :cond_10
    iget v5, v2, Lׅ/f30;->р:I

    .line 343
    .line 344
    if-ge v1, v5, :cond_11

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :cond_11
    :goto_9
    not-int v5, v0

    .line 348
    and-int/2addr v1, v5

    .line 349
    and-int v5, p2, v0

    .line 350
    .line 351
    or-int/2addr v1, v5

    .line 352
    move/from16 v20, v1

    .line 353
    .line 354
    move-object v1, v2

    .line 355
    move/from16 v18, v7

    .line 356
    .line 357
    move/from16 v19, v13

    .line 358
    .line 359
    move/from16 v25, v17

    .line 360
    .line 361
    move v13, v0

    .line 362
    move/from16 v17, v3

    .line 363
    .line 364
    goto :goto_c

    .line 365
    :cond_12
    :goto_a
    move v1, v7

    .line 366
    goto :goto_b

    .line 367
    :cond_13
    move/from16 v17, v1

    .line 368
    .line 369
    goto :goto_a

    .line 370
    :goto_b
    const/4 v7, 0x0

    .line 371
    move/from16 v18, v1

    .line 372
    .line 373
    move-object v1, v2

    .line 374
    move/from16 v19, v13

    .line 375
    .line 376
    move/from16 v25, v17

    .line 377
    .line 378
    move/from16 v2, p6

    .line 379
    .line 380
    move v13, v0

    .line 381
    move/from16 v17, v3

    .line 382
    .line 383
    move-object/from16 v0, p0

    .line 384
    .line 385
    move/from16 v3, p4

    .line 386
    .line 387
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/widget/base/FastLayout;->h1(Lׅ/f30;IIIIIZLandroid/view/View;)I

    .line 388
    .line 389
    .line 390
    move-result v5

    .line 391
    move/from16 v20, v5

    .line 392
    .line 393
    :goto_c
    if-eqz p5, :cond_16

    .line 394
    .line 395
    if-eqz p7, :cond_16

    .line 396
    .line 397
    and-int/lit16 v0, v4, 0x800

    .line 398
    .line 399
    if-eqz v0, :cond_16

    .line 400
    .line 401
    mul-float v3, v14, v17

    .line 402
    .line 403
    add-float v3, v3, v16

    .line 404
    .line 405
    float-to-int v0, v3

    .line 406
    iget v2, v1, Lׅ/f30;->g:I

    .line 407
    .line 408
    sub-int/2addr v0, v2

    .line 409
    iget v2, v1, Lׅ/f30;->i:I

    .line 410
    .line 411
    sub-int/2addr v0, v2

    .line 412
    iget v2, v1, Lׅ/f30;->P:I

    .line 413
    .line 414
    if-le v0, v2, :cond_14

    .line 415
    .line 416
    move v0, v2

    .line 417
    goto :goto_d

    .line 418
    :cond_14
    if-gez v0, :cond_15

    .line 419
    .line 420
    const/4 v0, 0x0

    .line 421
    :cond_15
    :goto_d
    not-int v2, v13

    .line 422
    and-int/2addr v0, v2

    .line 423
    and-int v2, p3, v13

    .line 424
    .line 425
    or-int/2addr v0, v2

    .line 426
    move-object/from16 v13, p0

    .line 427
    .line 428
    move/from16 v22, v0

    .line 429
    .line 430
    goto :goto_e

    .line 431
    :cond_16
    const/4 v7, 0x0

    .line 432
    move-object/from16 v0, p0

    .line 433
    .line 434
    move/from16 v3, p5

    .line 435
    .line 436
    move/from16 v2, p7

    .line 437
    .line 438
    move/from16 v5, v18

    .line 439
    .line 440
    move/from16 v6, v19

    .line 441
    .line 442
    invoke-virtual/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->g1(Lׅ/f30;IIIIIZ)I

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    move-object v13, v0

    .line 447
    move/from16 v22, v5

    .line 448
    .line 449
    :goto_e
    const/16 v23, 0x0

    .line 450
    .line 451
    move/from16 v19, p6

    .line 452
    .line 453
    move/from16 v21, p7

    .line 454
    .line 455
    move-object/from16 v17, v1

    .line 456
    .line 457
    move/from16 v18, v4

    .line 458
    .line 459
    move-object/from16 v16, v8

    .line 460
    .line 461
    invoke-static/range {v16 .. v23}, Lcom/maxmpz/widget/base/FastLayout;->t1(Landroid/view/View;Lׅ/f30;IIIIII)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 465
    .line 466
    .line 467
    move-result v0

    .line 468
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredHeight()I

    .line 469
    .line 470
    .line 471
    move-result v2

    .line 472
    :goto_f
    iput v0, v1, Lׅ/f30;->l:I

    .line 473
    .line 474
    iput v2, v1, Lׅ/f30;->m:I

    .line 475
    .line 476
    and-int/lit16 v3, v4, 0x400

    .line 477
    .line 478
    if-eqz v3, :cond_17

    .line 479
    .line 480
    goto :goto_10

    .line 481
    :cond_17
    iget v3, v1, Lׅ/f30;->f:I

    .line 482
    .line 483
    add-int/2addr v3, v0

    .line 484
    iget v0, v1, Lׅ/f30;->h:I

    .line 485
    .line 486
    add-int/2addr v3, v0

    .line 487
    iget v0, v13, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 488
    .line 489
    add-int/2addr v0, v3

    .line 490
    iget v3, v13, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 491
    .line 492
    if-le v0, v3, :cond_18

    .line 493
    .line 494
    iput v0, v13, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 495
    .line 496
    :cond_18
    :goto_10
    and-int/lit16 v0, v4, 0x800

    .line 497
    .line 498
    if-eqz v0, :cond_19

    .line 499
    .line 500
    goto :goto_11

    .line 501
    :cond_19
    iget v0, v1, Lׅ/f30;->g:I

    .line 502
    .line 503
    add-int/2addr v0, v2

    .line 504
    iget v1, v1, Lׅ/f30;->i:I

    .line 505
    .line 506
    add-int/2addr v0, v1

    .line 507
    iget v1, v13, Lcom/maxmpz/widget/base/FastLayout;->с:I

    .line 508
    .line 509
    add-int/2addr v1, v0

    .line 510
    iget v0, v13, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 511
    .line 512
    if-le v1, v0, :cond_1b

    .line 513
    .line 514
    iput v1, v13, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 515
    .line 516
    goto :goto_11

    .line 517
    :cond_1a
    move-object v13, v0

    .line 518
    move/from16 v25, v1

    .line 519
    .line 520
    :cond_1b
    :goto_11
    add-int/lit8 v1, v25, 0x1

    .line 521
    .line 522
    move-object v0, v13

    .line 523
    const/4 v13, 0x0

    .line 524
    goto/16 :goto_6

    .line 525
    .line 526
    :cond_1c
    move-object v13, v0

    .line 527
    iget v0, v13, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 528
    .line 529
    iget v1, v13, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 530
    .line 531
    if-le v0, v1, :cond_1d

    .line 532
    .line 533
    iput v0, v13, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 534
    .line 535
    :cond_1d
    iget v0, v13, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 536
    .line 537
    iget v1, v13, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 538
    .line 539
    if-le v0, v1, :cond_1e

    .line 540
    .line 541
    iput v0, v13, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 542
    .line 543
    :cond_1e
    iput v9, v13, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 544
    .line 545
    iput v10, v13, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 546
    .line 547
    const/4 v8, 0x0

    .line 548
    :goto_12
    if-ge v8, v12, :cond_25

    .line 549
    .line 550
    iget-object v0, v11, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 551
    .line 552
    aget-object v0, v0, v8

    .line 553
    .line 554
    check-cast v0, Landroid/view/View;

    .line 555
    .line 556
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    move-object v14, v0

    .line 561
    check-cast v14, Lׅ/f30;

    .line 562
    .line 563
    iget v15, v14, Lׅ/f30;->C:I

    .line 564
    .line 565
    and-int/lit16 v0, v15, 0x2000

    .line 566
    .line 567
    if-eqz v0, :cond_1f

    .line 568
    .line 569
    const/4 v4, 0x1

    .line 570
    goto :goto_13

    .line 571
    :cond_1f
    const/4 v4, 0x0

    .line 572
    :goto_13
    iget v1, v14, Lׅ/f30;->l:I

    .line 573
    .line 574
    iget v0, v14, Lׅ/f30;->m:I

    .line 575
    .line 576
    iget v2, v14, Lׅ/f30;->С:I

    .line 577
    .line 578
    and-int/lit8 v2, v2, 0x10

    .line 579
    .line 580
    if-eqz v2, :cond_20

    .line 581
    .line 582
    const/4 v5, 0x1

    .line 583
    goto :goto_14

    .line 584
    :cond_20
    const/4 v5, 0x0

    .line 585
    :goto_14
    and-int/lit16 v2, v15, 0x400

    .line 586
    .line 587
    if-eqz v2, :cond_21

    .line 588
    .line 589
    iget v2, v13, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 590
    .line 591
    iget v3, v14, Lׅ/f30;->f:I

    .line 592
    .line 593
    add-int/2addr v2, v3

    .line 594
    iput v2, v14, Lׅ/f30;->j:I

    .line 595
    .line 596
    add-int/2addr v2, v1

    .line 597
    iput v2, v14, Lׅ/f30;->n:I

    .line 598
    .line 599
    iput v2, v14, Lׅ/f30;->l:I

    .line 600
    .line 601
    iget v1, v14, Lׅ/f30;->h:I

    .line 602
    .line 603
    add-int/2addr v2, v1

    .line 604
    iput v2, v13, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 605
    .line 606
    move v9, v0

    .line 607
    goto :goto_15

    .line 608
    :cond_21
    move v2, v0

    .line 609
    iget v0, v14, Lׅ/f30;->X:I

    .line 610
    .line 611
    iget v3, v13, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 612
    .line 613
    iget v6, v14, Lׅ/f30;->f:I

    .line 614
    .line 615
    iget v7, v14, Lׅ/f30;->h:I

    .line 616
    .line 617
    move/from16 v26, v9

    .line 618
    .line 619
    move v9, v2

    .line 620
    move/from16 v2, v26

    .line 621
    .line 622
    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->n1(IIIIZZII)I

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    iput v0, v14, Lׅ/f30;->j:I

    .line 627
    .line 628
    add-int/2addr v0, v1

    .line 629
    iput v0, v14, Lׅ/f30;->n:I

    .line 630
    .line 631
    iput v0, v14, Lׅ/f30;->l:I

    .line 632
    .line 633
    :goto_15
    and-int/lit16 v0, v15, 0x800

    .line 634
    .line 635
    if-eqz v0, :cond_22

    .line 636
    .line 637
    iget v0, v13, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 638
    .line 639
    iget v1, v14, Lׅ/f30;->g:I

    .line 640
    .line 641
    add-int/2addr v0, v1

    .line 642
    iput v0, v14, Lׅ/f30;->k:I

    .line 643
    .line 644
    add-int/2addr v0, v9

    .line 645
    iput v0, v14, Lׅ/f30;->q:I

    .line 646
    .line 647
    iput v0, v14, Lׅ/f30;->m:I

    .line 648
    .line 649
    iget v1, v14, Lׅ/f30;->i:I

    .line 650
    .line 651
    add-int/2addr v0, v1

    .line 652
    iput v0, v13, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 653
    .line 654
    move/from16 v9, p8

    .line 655
    .line 656
    :goto_16
    move/from16 v0, p10

    .line 657
    .line 658
    goto :goto_17

    .line 659
    :cond_22
    iget v0, v14, Lׅ/f30;->X:I

    .line 660
    .line 661
    iget v3, v13, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 662
    .line 663
    iget v6, v14, Lׅ/f30;->g:I

    .line 664
    .line 665
    iget v7, v14, Lׅ/f30;->i:I

    .line 666
    .line 667
    move v1, v9

    .line 668
    move v2, v10

    .line 669
    move/from16 v9, p8

    .line 670
    .line 671
    invoke-static/range {v0 .. v7}, Lcom/maxmpz/widget/base/FastLayout;->o1(IIIIZZII)I

    .line 672
    .line 673
    .line 674
    move-result v0

    .line 675
    iput v0, v14, Lׅ/f30;->k:I

    .line 676
    .line 677
    add-int/2addr v0, v1

    .line 678
    iput v0, v14, Lׅ/f30;->q:I

    .line 679
    .line 680
    iput v0, v14, Lׅ/f30;->m:I

    .line 681
    .line 682
    goto :goto_16

    .line 683
    :goto_17
    iput v0, v14, Lׅ/f30;->r:I

    .line 684
    .line 685
    iget v1, v13, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 686
    .line 687
    iget v2, v13, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 688
    .line 689
    if-le v1, v2, :cond_23

    .line 690
    .line 691
    iput v1, v13, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 692
    .line 693
    :cond_23
    iget v1, v13, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 694
    .line 695
    iget v2, v13, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 696
    .line 697
    if-le v1, v2, :cond_24

    .line 698
    .line 699
    iput v1, v13, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 700
    .line 701
    :cond_24
    add-int/lit8 v8, v8, 0x1

    .line 702
    .line 703
    goto/16 :goto_12

    .line 704
    .line 705
    :cond_25
    iput v9, v13, Lcom/maxmpz/widget/base/FastLayout;->о:I

    .line 706
    .line 707
    iput v10, v13, Lcom/maxmpz/widget/base/FastLayout;->o:I

    .line 708
    .line 709
    invoke-virtual {v11}, Lׅ/bx;->clear()V

    .line 710
    .line 711
    .line 712
    return-void
.end method

.method public requestChildFocus(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-class v0, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 4
    .line 5
    const v1, 0x7f0d03b6

    .line 6
    .line 7
    .line 8
    invoke-static {v0, p0, v1}, Lׅ/tt0;->р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object v0, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 17
    .line 18
    invoke-virtual {p2, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, p2, v0, v1}, Lcom/maxmpz/widget/base/FastLayout;->requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->requestChildFocus(Landroid/view/View;Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z
    .locals 2

    .line 1
    const-class v0, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 2
    .line 3
    const v1, 0x7f0d03b6

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0, v1}, Lׅ/tt0;->р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1, p2, p3}, Lׅ/gn1;->d(Landroid/view/View;Landroid/graphics/Rect;Z)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public requestLayout()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 6
    .line 7
    invoke-super {p0}, Landroid/view/ViewGroup;->requestLayout()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public u(Landroid/util/AttributeSet;II)Lׅ/f30;
    .locals 2

    .line 1
    new-instance v0, Lׅ/f30;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2, p3}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
