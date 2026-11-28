.class public final synthetic Lcom/apple/android/music/player/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/CustomTextView;

.field public final synthetic b:F

.field public final synthetic c:[F


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/views/CustomTextView;F[F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/h;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/h;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/h;->c:[F

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Float;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    check-cast p3, Ljava/lang/Float;

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    check-cast p4, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p4

    .line 25
    const/4 v0, 0x1

    .line 26
    int-to-float v0, v0

    .line 27
    sub-float/2addr p1, v0

    .line 28
    mul-float/2addr p1, p3

    .line 29
    add-float/2addr p1, v0

    .line 30
    iget-object v1, p0, Lcom/apple/android/music/player/h;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Landroid/view/View;->setScaleX(F)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Landroid/view/View;->setScaleY(F)V

    .line 36
    .line 37
    .line 38
    int-to-float p2, p2

    .line 39
    mul-float/2addr p3, p2

    .line 40
    invoke-static {p3}, Lqi/a;->b(F)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/16 p3, 0xff

    .line 45
    .line 46
    invoke-static {p2, p3, p3, p3}, Landroid/graphics/Color;->argb(IIII)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    const/4 p3, 0x0

    .line 51
    iget v2, p0, Lcom/apple/android/music/player/h;->b:F

    .line 52
    .line 53
    invoke-virtual {v1, v2, p3, p3, p2}, Landroid/widget/TextView;->setShadowLayer(FFFI)V

    .line 54
    .line 55
    .line 56
    sub-float/2addr p1, v0

    .line 57
    new-instance p2, Landroid/graphics/Rect;

    .line 58
    .line 59
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-virtual {v1}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v1}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    const/4 v2, 0x0

    .line 83
    invoke-virtual {p3, v0, v2, v1, p2}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    int-to-float p2, p2

    .line 91
    mul-float/2addr p1, p2

    .line 92
    const/4 p2, 0x2

    .line 93
    int-to-float p2, p2

    .line 94
    div-float/2addr p1, p2

    .line 95
    iget-object p0, p0, Lcom/apple/android/music/player/h;->c:[F

    .line 96
    .line 97
    aput p1, p0, p4

    .line 98
    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
