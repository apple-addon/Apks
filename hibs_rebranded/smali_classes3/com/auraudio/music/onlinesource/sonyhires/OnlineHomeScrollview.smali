.class public Lcom/auraudio/music/onlinesource/sonyhires/OnlineHomeScrollview;
.super Landroid/widget/ScrollView;
.source "SourceFile"


# instance fields
.field public a:F

.field public b:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/OnlineHomeScrollview;->a:F

    .line 6
    .line 7
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/OnlineHomeScrollview;->b:F

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    and-int/lit16 v2, v2, 0xff

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    if-eq v2, p1, :cond_2

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-eq v2, v4, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/OnlineHomeScrollview;->a:F

    .line 26
    .line 27
    sub-float v2, v0, v2

    .line 28
    .line 29
    iget v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/OnlineHomeScrollview;->b:F

    .line 30
    .line 31
    sub-float v4, v1, v4

    .line 32
    .line 33
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    float-to-double v5, v2

    .line 38
    float-to-double v7, v4

    .line 39
    const-wide v9, 0x3ff3333333333333L    # 1.2

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    mul-double v7, v7, v9

    .line 45
    .line 46
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    .line 47
    .line 48
    .line 49
    move-result-wide v7

    .line 50
    cmpg-double v2, v5, v7

    .line 51
    .line 52
    if-gez v2, :cond_2

    .line 53
    .line 54
    const/4 v3, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {p0, v3}, Landroid/widget/ScrollView;->fling(I)V

    .line 57
    .line 58
    .line 59
    invoke-super {p0, p1}, Landroid/widget/ScrollView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_0
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/OnlineHomeScrollview;->a:F

    .line 63
    .line 64
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/OnlineHomeScrollview;->b:F

    .line 65
    .line 66
    return v3
.end method
