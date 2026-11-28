.class public final Lׅ/mu0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/text/style/LeadingMarginSpan;


# instance fields
.field public final A:I

.field public final B:I

.field public final X:I

.field public final x:I


# direct methods
.method public constructor <init>(IF)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x40800000    # 4.0f

    .line 5
    .line 6
    mul-float v0, v0, p2

    .line 7
    .line 8
    const/high16 v1, 0x3f000000    # 0.5f

    .line 9
    .line 10
    add-float/2addr v0, v1

    .line 11
    float-to-int v0, v0

    .line 12
    iput v0, p0, Lׅ/mu0;->B:I

    .line 13
    .line 14
    const/high16 v0, 0x40000000    # 2.0f

    .line 15
    .line 16
    mul-float p2, p2, v0

    .line 17
    .line 18
    add-float/2addr p2, v1

    .line 19
    float-to-int p2, p2

    .line 20
    iput p2, p0, Lׅ/mu0;->A:I

    .line 21
    .line 22
    iput p2, p0, Lׅ/mu0;->x:I

    .line 23
    .line 24
    iput p1, p0, Lׅ/mu0;->X:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final drawLeadingMargin(Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIIILjava/lang/CharSequence;IIZLandroid/text/Layout;)V
    .locals 0

    .line 1
    check-cast p8, Landroid/text/Spanned;

    .line 2
    .line 3
    invoke-interface {p8, p0}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p6

    .line 7
    if-ne p6, p9, :cond_3

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    .line 12
    move-result-object p6

    .line 13
    sget p8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 p9, 0x17

    .line 16
    .line 17
    const/4 p10, 0x1

    .line 18
    if-lt p8, p9, :cond_1

    .line 19
    .line 20
    const/16 p9, 0x19

    .line 21
    .line 22
    if-gt p8, p9, :cond_1

    .line 23
    .line 24
    const/4 p3, 0x0

    .line 25
    if-ne p4, p10, :cond_0

    .line 26
    .line 27
    invoke-virtual {p12, p3}, Landroid/text/Layout;->getParagraphLeft(I)I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p12, p3}, Landroid/text/Layout;->getParagraphRight(I)I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    :cond_1
    :goto_0
    iget p8, p0, Lׅ/mu0;->A:I

    .line 37
    .line 38
    iget p9, p0, Lׅ/mu0;->X:I

    .line 39
    .line 40
    if-le p9, p10, :cond_2

    .line 41
    .line 42
    sub-int/2addr p9, p10

    .line 43
    mul-int/lit8 p10, p8, 0x2

    .line 44
    .line 45
    iget p11, p0, Lׅ/mu0;->x:I

    .line 46
    .line 47
    add-int/2addr p10, p11

    .line 48
    iget p11, p0, Lׅ/mu0;->B:I

    .line 49
    .line 50
    add-int/2addr p10, p11

    .line 51
    mul-int p10, p10, p9

    .line 52
    .line 53
    add-int/2addr p10, p8

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move p10, p8

    .line 56
    :goto_1
    sget-object p9, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 57
    .line 58
    invoke-virtual {p2, p9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 59
    .line 60
    .line 61
    mul-int p4, p4, p10

    .line 62
    .line 63
    add-int/2addr p4, p3

    .line 64
    int-to-float p3, p4

    .line 65
    add-int/2addr p5, p7

    .line 66
    int-to-float p4, p5

    .line 67
    const/high16 p5, 0x40000000    # 2.0f

    .line 68
    .line 69
    div-float/2addr p4, p5

    .line 70
    int-to-float p5, p8

    .line 71
    invoke-virtual {p1, p3, p4, p5, p2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    return-void
.end method

.method public final getLeadingMargin(Z)I
    .locals 1

    .line 1
    iget p1, p0, Lׅ/mu0;->X:I

    .line 2
    .line 3
    if-lez p1, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lׅ/mu0;->x:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget v0, p0, Lׅ/mu0;->A:I

    .line 10
    .line 11
    mul-int/lit8 v0, v0, 0x2

    .line 12
    .line 13
    add-int/2addr v0, p1

    .line 14
    iget p1, p0, Lׅ/mu0;->B:I

    .line 15
    .line 16
    add-int/2addr v0, p1

    .line 17
    return v0
.end method
