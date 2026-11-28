.class public Lg7/e;
.super Lg7/d;
.source "SourceFile"


# instance fields
.field public k:F

.field public l:F

.field public m:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg7/d;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eq p1, v1, :cond_3

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    if-eq p1, v2, :cond_0

    .line 13
    .line 14
    const/4 p2, 0x3

    .line 15
    if-eq p1, p2, :cond_3

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0}, Lg7/d;->h()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    int-to-float v2, v2

    .line 27
    sub-float/2addr p1, v2

    .line 28
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {p0}, Lg7/d;->g()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    int-to-float v3, v3

    .line 37
    sub-float/2addr v2, v3

    .line 38
    iget v3, p0, Lg7/e;->k:F

    .line 39
    .line 40
    sub-float/2addr p1, v3

    .line 41
    iget v3, p0, Lg7/e;->l:F

    .line 42
    .line 43
    sub-float/2addr v2, v3

    .line 44
    const/4 v3, 0x0

    .line 45
    cmpg-float v4, p1, v3

    .line 46
    .line 47
    if-gez v4, :cond_1

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    :cond_1
    cmpg-float v4, v2, v3

    .line 51
    .line 52
    if-gez v4, :cond_2

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    :cond_2
    invoke-virtual {p0, p1, v2}, Lg7/d;->p(FF)V

    .line 56
    .line 57
    .line 58
    iget-boolean p1, p0, Lg7/e;->m:Z

    .line 59
    .line 60
    if-nez p1, :cond_5

    .line 61
    .line 62
    iget p1, p0, Lg7/e;->k:F

    .line 63
    .line 64
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    iget v3, p0, Lg7/e;->l:F

    .line 69
    .line 70
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    invoke-virtual {p0, p1, v2, v3, p2}, Lg7/d;->j(FFFF)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_5

    .line 79
    .line 80
    iput-boolean v1, p0, Lg7/e;->m:Z

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    iget-boolean p1, p0, Lg7/e;->m:Z

    .line 84
    .line 85
    return p1

    .line 86
    :cond_4
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    iput p1, p0, Lg7/e;->k:F

    .line 91
    .line 92
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    iput p1, p0, Lg7/e;->l:F

    .line 97
    .line 98
    iput-boolean v0, p0, Lg7/e;->m:Z

    .line 99
    .line 100
    :cond_5
    :goto_0
    return v0
.end method
