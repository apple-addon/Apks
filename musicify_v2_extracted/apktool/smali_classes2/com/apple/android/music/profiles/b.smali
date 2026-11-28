.class public final Lcom/apple/android/music/profiles/b;
.super LBf/f;
.source "MusicApp"


# instance fields
.field public a:F


# virtual methods
.method public final a(FFFLBf/m;)V
    .locals 3

    .line 1
    const-string v0, "shapePath"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/profiles/b;->a:F

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    cmpg-float v1, p0, v0

    .line 10
    .line 11
    if-gez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p2, p0

    .line 15
    :goto_0
    mul-float p0, v0, p3

    .line 16
    .line 17
    sub-float v1, p2, p0

    .line 18
    .line 19
    invoke-virtual {p4, v1, v0}, LBf/m;->e(FF)V

    .line 20
    .line 21
    .line 22
    const/high16 v1, 0x40400000    # 3.0f

    .line 23
    .line 24
    sub-float v1, p2, v1

    .line 25
    .line 26
    const/high16 v2, -0x80000000

    .line 27
    .line 28
    mul-float/2addr v2, p3

    .line 29
    invoke-virtual {p4, v1, v2}, LBf/m;->e(FF)V

    .line 30
    .line 31
    .line 32
    const/4 p3, 0x3

    .line 33
    int-to-float p3, p3

    .line 34
    add-float/2addr p3, p2

    .line 35
    invoke-virtual {p4, p3, v2}, LBf/m;->e(FF)V

    .line 36
    .line 37
    .line 38
    add-float/2addr p0, p2

    .line 39
    invoke-virtual {p4, p0, v0}, LBf/m;->e(FF)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p4, p1, v0}, LBf/m;->e(FF)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
