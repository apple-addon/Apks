.class public final Lcom/apple/android/music/utils/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/F$a;,
        Lcom/apple/android/music/utils/F$b;,
        Lcom/apple/android/music/utils/F$c;,
        Lcom/apple/android/music/utils/F$d;,
        Lcom/apple/android/music/utils/F$e;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/utils/F;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/F;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f060101

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static a(IIZ)I
    .locals 7

    .line 1
    shr-int/lit8 v0, p1, 0x18

    .line 2
    .line 3
    const/16 v1, 0xff

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    int-to-float v0, v0

    .line 7
    const/high16 v2, 0x437f0000    # 255.0f

    .line 8
    .line 9
    div-float/2addr v0, v2

    .line 10
    sget-object v3, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    int-to-float p2, p2

    .line 22
    div-float/2addr p2, v2

    .line 23
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    int-to-float v3, v3

    .line 28
    div-float/2addr v3, v2

    .line 29
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    int-to-float v4, v4

    .line 34
    div-float/2addr v4, v2

    .line 35
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    int-to-float v5, v5

    .line 44
    div-float/2addr v5, v2

    .line 45
    mul-float/2addr v5, v0

    .line 46
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    int-to-float v6, v6

    .line 51
    div-float/2addr v6, v2

    .line 52
    mul-float/2addr v6, v0

    .line 53
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    int-to-float p1, p1

    .line 58
    div-float/2addr p1, v2

    .line 59
    mul-float/2addr p1, v0

    .line 60
    add-float/2addr p2, v5

    .line 61
    const/high16 v0, 0x3f800000    # 1.0f

    .line 62
    .line 63
    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    add-float/2addr v3, v6

    .line 68
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    add-float/2addr v4, p1

    .line 73
    invoke-static {v0, v4}, Ljava/lang/Math;->min(FF)F

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    int-to-float v0, v1

    .line 78
    mul-float/2addr p2, v0

    .line 79
    float-to-int p2, p2

    .line 80
    mul-float/2addr v2, v0

    .line 81
    float-to-int v1, v2

    .line 82
    mul-float/2addr p1, v0

    .line 83
    float-to-int p1, p1

    .line 84
    invoke-static {p0, p2, v1, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    return p0

    .line 89
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/utils/F;->l(FII)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    return p0
.end method

.method public static b(I)F
    .locals 4

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->n(I)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->n(I)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->n(I)F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/4 v2, 0x3

    .line 26
    new-array v2, v2, [F

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    aput v0, v2, v3

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    aput v1, v2, v0

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    aput p0, v2, v1

    .line 36
    .line 37
    aget p0, v2, v3

    .line 38
    .line 39
    const v3, 0x3e63d5c8

    .line 40
    .line 41
    .line 42
    mul-float/2addr p0, v3

    .line 43
    aget v0, v2, v0

    .line 44
    .line 45
    const v3, 0x3f37866f

    .line 46
    .line 47
    .line 48
    mul-float/2addr v0, v3

    .line 49
    add-float/2addr v0, p0

    .line 50
    aget p0, v2, v1

    .line 51
    .line 52
    const v1, 0x3d7841f0

    .line 53
    .line 54
    .line 55
    mul-float/2addr p0, v1

    .line 56
    add-float/2addr p0, v0

    .line 57
    return p0
.end method

.method public static c(I)F
    .locals 2

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    mul-int/lit16 v0, v0, 0x12b

    .line 14
    .line 15
    mul-int/lit16 v1, v1, 0x24b

    .line 16
    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/lit16 p0, p0, 0x90

    .line 19
    .line 20
    add-int/2addr p0, v1

    .line 21
    int-to-float p0, p0

    .line 22
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 23
    .line 24
    div-float/2addr p0, v0

    .line 25
    return p0
.end method

.method public static d(II)F
    .locals 5

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sub-int/2addr v4, v0

    .line 34
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    sub-int/2addr v0, v1

    .line 43
    add-int/2addr v0, v4

    .line 44
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    sub-int/2addr v1, p0

    .line 53
    add-int/2addr v1, v0

    .line 54
    int-to-float p0, v1

    .line 55
    return p0
.end method

.method public static final e(FI)I
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    mul-float/2addr v0, p0

    .line 7
    const/high16 p0, 0x437f0000    # 255.0f

    .line 8
    .line 9
    invoke-static {v0, p0}, Ljava/lang/Math;->min(FF)F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    float-to-int p0, p0

    .line 14
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-static {p0, v0, v1, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method public static final f(FI)I
    .locals 5

    .line 1
    const/high16 v0, -0x1000000

    .line 2
    .line 3
    invoke-static {v0}, Landroid/graphics/Color;->red(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    sub-int/2addr v1, v2

    .line 12
    invoke-static {v0}, Landroid/graphics/Color;->green(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    sub-int/2addr v2, v3

    .line 21
    invoke-static {v0}, Landroid/graphics/Color;->blue(I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    sub-int/2addr v3, v4

    .line 30
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    sub-int/2addr v0, v4

    .line 39
    int-to-float v1, v1

    .line 40
    mul-float/2addr v1, p0

    .line 41
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    int-to-float v4, v4

    .line 46
    add-float/2addr v1, v4

    .line 47
    float-to-int v1, v1

    .line 48
    int-to-float v2, v2

    .line 49
    mul-float/2addr v2, p0

    .line 50
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    int-to-float v4, v4

    .line 55
    add-float/2addr v2, v4

    .line 56
    float-to-int v2, v2

    .line 57
    int-to-float v3, v3

    .line 58
    mul-float/2addr v3, p0

    .line 59
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    int-to-float v4, v4

    .line 64
    add-float/2addr v3, v4

    .line 65
    float-to-int v3, v3

    .line 66
    int-to-float v0, v0

    .line 67
    mul-float/2addr v0, p0

    .line 68
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    int-to-float p0, p0

    .line 73
    add-float/2addr v0, p0

    .line 74
    float-to-int p0, v0

    .line 75
    invoke-static {p0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    return p0
.end method

.method public static final g(I)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "%08X"

    .line 15
    .line 16
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static h(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ln2/a;->e(I)D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide v2, 0x3fc70a3d80000000L    # 0.18000000715255737

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmpg-double p0, v0, v2

    .line 15
    .line 16
    if-gez p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public static final i(I)Z
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->c(I)F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->c(I)F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    sub-float/2addr v0, v2

    .line 16
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    float-to-int v0, v0

    .line 21
    invoke-static {p0, v1}, Lcom/apple/android/music/utils/F;->d(II)F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    float-to-int v1, v1

    .line 26
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->c(I)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/high16 v3, -0x1000000

    .line 31
    .line 32
    invoke-static {v3}, Lcom/apple/android/music/utils/F;->c(I)F

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    sub-float/2addr v2, v4

    .line 37
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    float-to-int v2, v2

    .line 42
    invoke-static {p0, v3}, Lcom/apple/android/music/utils/F;->d(II)F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    float-to-int p0, p0

    .line 47
    add-int/2addr v0, v1

    .line 48
    add-int/2addr v2, p0

    .line 49
    if-lt v0, v2, :cond_0

    .line 50
    .line 51
    const/4 p0, 0x1

    .line 52
    return p0

    .line 53
    :cond_0
    const/4 p0, 0x0

    .line 54
    return p0
.end method

.method public static final j(J)Ljava/lang/String;
    .locals 2

    .line 1
    const-wide/32 v0, 0xffffff

    .line 2
    .line 3
    .line 4
    and-long/2addr p0, v0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "%06X"

    .line 19
    .line 20
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static k(Lcom/apple/android/music/utils/F$d;)Lcom/apple/android/music/utils/F$e;
    .locals 12

    .line 1
    const v0, 0x40490fdb    # (float)Math.PI

    .line 2
    .line 3
    .line 4
    iget v1, p0, Lcom/apple/android/music/utils/F$d;->c:F

    .line 5
    .line 6
    mul-float/2addr v1, v0

    .line 7
    const/high16 v0, 0x43340000    # 180.0f

    .line 8
    .line 9
    div-float/2addr v1, v0

    .line 10
    iget v0, p0, Lcom/apple/android/music/utils/F$d;->b:F

    .line 11
    .line 12
    float-to-double v1, v1

    .line 13
    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    double-to-float v3, v3

    .line 18
    mul-float/2addr v0, v3

    .line 19
    iget v3, p0, Lcom/apple/android/music/utils/F$d;->b:F

    .line 20
    .line 21
    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    double-to-float v1, v1

    .line 26
    mul-float/2addr v3, v1

    .line 27
    iget p0, p0, Lcom/apple/android/music/utils/F$d;->a:F

    .line 28
    .line 29
    const v1, 0x3ecaecc9

    .line 30
    .line 31
    .line 32
    mul-float/2addr v1, v0

    .line 33
    add-float/2addr v1, p0

    .line 34
    const v2, 0x3e5cfba9

    .line 35
    .line 36
    .line 37
    mul-float/2addr v2, v3

    .line 38
    add-float/2addr v2, v1

    .line 39
    const v1, 0x3dd8308c

    .line 40
    .line 41
    .line 42
    mul-float/2addr v1, v0

    .line 43
    sub-float v1, p0, v1

    .line 44
    .line 45
    const v4, 0x3d82c5fa

    .line 46
    .line 47
    .line 48
    mul-float/2addr v4, v3

    .line 49
    sub-float/2addr v1, v4

    .line 50
    const v4, 0x3db7437b

    .line 51
    .line 52
    .line 53
    mul-float/2addr v0, v4

    .line 54
    sub-float/2addr p0, v0

    .line 55
    const v0, 0x3fa54f66

    .line 56
    .line 57
    .line 58
    mul-float/2addr v3, v0

    .line 59
    sub-float/2addr p0, v3

    .line 60
    mul-float v0, v2, v2

    .line 61
    .line 62
    mul-float/2addr v0, v2

    .line 63
    mul-float v2, v1, v1

    .line 64
    .line 65
    mul-float/2addr v2, v1

    .line 66
    mul-float v1, p0, p0

    .line 67
    .line 68
    mul-float/2addr v1, p0

    .line 69
    const p0, 0x408274ab

    .line 70
    .line 71
    .line 72
    mul-float/2addr p0, v0

    .line 73
    const v3, 0x4053b18c

    .line 74
    .line 75
    .line 76
    mul-float/2addr v3, v2

    .line 77
    sub-float/2addr p0, v3

    .line 78
    const v3, 0x3e6c8362

    .line 79
    .line 80
    .line 81
    mul-float/2addr v3, v1

    .line 82
    add-float/2addr v3, p0

    .line 83
    const p0, -0x405da3d3

    .line 84
    .line 85
    .line 86
    mul-float/2addr p0, v0

    .line 87
    const v4, 0x40270644

    .line 88
    .line 89
    .line 90
    mul-float/2addr v4, v2

    .line 91
    add-float/2addr v4, p0

    .line 92
    const p0, 0x3eaec16a

    .line 93
    .line 94
    .line 95
    mul-float/2addr p0, v1

    .line 96
    sub-float/2addr v4, p0

    .line 97
    const p0, -0x447680ad

    .line 98
    .line 99
    .line 100
    mul-float/2addr v0, p0

    .line 101
    const p0, 0x3f34133e

    .line 102
    .line 103
    .line 104
    mul-float/2addr v2, p0

    .line 105
    sub-float/2addr v0, v2

    .line 106
    const p0, 0x3fda931e

    .line 107
    .line 108
    .line 109
    mul-float/2addr v1, p0

    .line 110
    add-float/2addr v1, v0

    .line 111
    const p0, 0x3b4d2e1c    # 0.0031308f

    .line 112
    .line 113
    .line 114
    cmpg-float v0, v3, p0

    .line 115
    .line 116
    const v2, 0x3d6147ae    # 0.055f

    .line 117
    .line 118
    .line 119
    const v5, 0x3ed55555

    .line 120
    .line 121
    .line 122
    const v6, 0x3f870a3d    # 1.055f

    .line 123
    .line 124
    .line 125
    const v7, 0x414eb852    # 12.92f

    .line 126
    .line 127
    .line 128
    if-gtz v0, :cond_0

    .line 129
    .line 130
    mul-float/2addr v3, v7

    .line 131
    goto :goto_0

    .line 132
    :cond_0
    float-to-double v8, v3

    .line 133
    float-to-double v10, v5

    .line 134
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->pow(DD)D

    .line 135
    .line 136
    .line 137
    move-result-wide v8

    .line 138
    double-to-float v0, v8

    .line 139
    mul-float/2addr v0, v6

    .line 140
    sub-float v3, v0, v2

    .line 141
    .line 142
    :goto_0
    cmpg-float v0, v4, p0

    .line 143
    .line 144
    if-gtz v0, :cond_1

    .line 145
    .line 146
    mul-float/2addr v4, v7

    .line 147
    goto :goto_1

    .line 148
    :cond_1
    float-to-double v8, v4

    .line 149
    float-to-double v10, v5

    .line 150
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->pow(DD)D

    .line 151
    .line 152
    .line 153
    move-result-wide v8

    .line 154
    double-to-float v0, v8

    .line 155
    mul-float/2addr v0, v6

    .line 156
    sub-float v4, v0, v2

    .line 157
    .line 158
    :goto_1
    cmpg-float p0, v1, p0

    .line 159
    .line 160
    if-gtz p0, :cond_2

    .line 161
    .line 162
    mul-float/2addr v1, v7

    .line 163
    goto :goto_2

    .line 164
    :cond_2
    float-to-double v0, v1

    .line 165
    float-to-double v7, v5

    .line 166
    invoke-static {v0, v1, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 167
    .line 168
    .line 169
    move-result-wide v0

    .line 170
    double-to-float p0, v0

    .line 171
    mul-float/2addr p0, v6

    .line 172
    sub-float v1, p0, v2

    .line 173
    .line 174
    :goto_2
    new-instance p0, Lcom/apple/android/music/utils/F$e;

    .line 175
    .line 176
    const/4 v0, 0x0

    .line 177
    invoke-static {v0, v3}, Ljava/lang/Math;->max(FF)F

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    const/high16 v3, 0x3f800000    # 1.0f

    .line 182
    .line 183
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    const/16 v5, 0xff

    .line 188
    .line 189
    int-to-float v5, v5

    .line 190
    mul-float/2addr v2, v5

    .line 191
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    invoke-static {v0, v4}, Ljava/lang/Math;->max(FF)F

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    invoke-static {v4, v3}, Ljava/lang/Math;->min(FF)F

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    mul-float/2addr v4, v5

    .line 204
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    mul-float/2addr v0, v5

    .line 217
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-direct {p0, v2, v4, v0}, Lcom/apple/android/music/utils/F$e;-><init>(III)V

    .line 222
    .line 223
    .line 224
    return-object p0
.end method

.method public static final l(FII)I
    .locals 6

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    const/high16 v1, 0x437f0000    # 255.0f

    .line 7
    .line 8
    div-float/2addr v0, v1

    .line 9
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    int-to-float v2, v2

    .line 14
    div-float/2addr v2, v1

    .line 15
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    int-to-float v3, v3

    .line 20
    div-float/2addr v3, v1

    .line 21
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-static {p2}, Landroid/graphics/Color;->red(I)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    int-to-float v4, v4

    .line 30
    div-float/2addr v4, v1

    .line 31
    mul-float/2addr v4, p0

    .line 32
    invoke-static {p2}, Landroid/graphics/Color;->green(I)I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    int-to-float v5, v5

    .line 37
    div-float/2addr v5, v1

    .line 38
    mul-float/2addr v5, p0

    .line 39
    invoke-static {p2}, Landroid/graphics/Color;->blue(I)I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    int-to-float p2, p2

    .line 44
    div-float/2addr p2, v1

    .line 45
    mul-float/2addr p2, p0

    .line 46
    add-float/2addr v0, v4

    .line 47
    sub-float/2addr v0, p0

    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    add-float/2addr v2, v5

    .line 54
    sub-float/2addr v2, p0

    .line 55
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    add-float/2addr v3, p2

    .line 60
    sub-float/2addr v3, p0

    .line 61
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    const/16 p2, 0xff

    .line 66
    .line 67
    int-to-float v1, p2

    .line 68
    mul-float/2addr v0, v1

    .line 69
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-static {v0, v3, p2}, Lui/j;->h(III)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    mul-float/2addr v2, v1

    .line 79
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    invoke-static {v2, v3, p2}, Lui/j;->h(III)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    mul-float/2addr p0, v1

    .line 88
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    invoke-static {p0, v3, p2}, Lui/j;->h(III)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    invoke-static {p1, v0, v2, p0}, Landroid/graphics/Color;->argb(IIII)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    return p0
.end method

.method public static m(Lcom/apple/android/music/utils/F$e;)Lcom/apple/android/music/utils/F$d;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/utils/F$e;->a:I

    .line 7
    .line 8
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->n(I)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget v1, p0, Lcom/apple/android/music/utils/F$e;->b:I

    .line 13
    .line 14
    invoke-static {v1}, Lcom/apple/android/music/utils/F;->n(I)F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget p0, p0, Lcom/apple/android/music/utils/F$e;->c:I

    .line 19
    .line 20
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->n(I)F

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const v2, 0x3ed30eb1

    .line 25
    .line 26
    .line 27
    mul-float/2addr v2, v0

    .line 28
    const v3, 0x3f094d17

    .line 29
    .line 30
    .line 31
    mul-float/2addr v3, v1

    .line 32
    add-float/2addr v3, v2

    .line 33
    const v2, 0x3d52b909

    .line 34
    .line 35
    .line 36
    mul-float/2addr v2, p0

    .line 37
    add-float/2addr v2, v3

    .line 38
    const v3, 0x3e58fd3b

    .line 39
    .line 40
    .line 41
    mul-float/2addr v3, v0

    .line 42
    const v4, 0x3f2e4253

    .line 43
    .line 44
    .line 45
    mul-float/2addr v4, v1

    .line 46
    add-float/2addr v4, v3

    .line 47
    const v3, 0x3ddbf2f0

    .line 48
    .line 49
    .line 50
    mul-float/2addr v3, p0

    .line 51
    add-float/2addr v3, v4

    .line 52
    const v4, 0x3db4d7ec

    .line 53
    .line 54
    .line 55
    mul-float/2addr v0, v4

    .line 56
    const v4, 0x3e903d74

    .line 57
    .line 58
    .line 59
    mul-float/2addr v1, v4

    .line 60
    add-float/2addr v1, v0

    .line 61
    const v0, 0x3f214649

    .line 62
    .line 63
    .line 64
    mul-float/2addr p0, v0

    .line 65
    add-float/2addr p0, v1

    .line 66
    invoke-static {v2}, LMf/e;->d(F)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-static {v3}, LMf/e;->d(F)F

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-static {p0}, LMf/e;->d(F)F

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    const v2, 0x3e578152

    .line 79
    .line 80
    .line 81
    mul-float/2addr v2, v0

    .line 82
    const v3, 0x3f4b2a89

    .line 83
    .line 84
    .line 85
    mul-float/2addr v3, v1

    .line 86
    add-float/2addr v3, v2

    .line 87
    const v2, 0x3b856ece

    .line 88
    .line 89
    .line 90
    mul-float/2addr v2, p0

    .line 91
    sub-float/2addr v3, v2

    .line 92
    const v2, 0x3ffd2f0e

    .line 93
    .line 94
    .line 95
    mul-float/2addr v2, v0

    .line 96
    const v4, 0x401b6e0e

    .line 97
    .line 98
    .line 99
    mul-float/2addr v4, v1

    .line 100
    sub-float/2addr v2, v4

    .line 101
    const v4, 0x3ee6b438

    .line 102
    .line 103
    .line 104
    mul-float/2addr v4, p0

    .line 105
    add-float/2addr v4, v2

    .line 106
    const v2, 0x3cd434b4

    .line 107
    .line 108
    .line 109
    mul-float/2addr v0, v2

    .line 110
    const v2, 0x3f4863bb

    .line 111
    .line 112
    .line 113
    mul-float/2addr v1, v2

    .line 114
    add-float/2addr v1, v0

    .line 115
    const v0, 0x3f4f0560

    .line 116
    .line 117
    .line 118
    mul-float/2addr p0, v0

    .line 119
    sub-float/2addr v1, p0

    .line 120
    mul-float p0, v4, v4

    .line 121
    .line 122
    mul-float v0, v1, v1

    .line 123
    .line 124
    add-float/2addr v0, p0

    .line 125
    float-to-double v5, v0

    .line 126
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 127
    .line 128
    .line 129
    move-result-wide v5

    .line 130
    double-to-float p0, v5

    .line 131
    float-to-double v0, v1

    .line 132
    float-to-double v4, v4

    .line 133
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->atan2(DD)D

    .line 134
    .line 135
    .line 136
    move-result-wide v0

    .line 137
    double-to-float v0, v0

    .line 138
    const/high16 v1, 0x43340000    # 180.0f

    .line 139
    .line 140
    mul-float/2addr v0, v1

    .line 141
    const v1, 0x40490fdb    # (float)Math.PI

    .line 142
    .line 143
    .line 144
    div-float/2addr v0, v1

    .line 145
    const/4 v1, 0x0

    .line 146
    cmpg-float v1, v0, v1

    .line 147
    .line 148
    if-gez v1, :cond_0

    .line 149
    .line 150
    const/high16 v1, 0x43b40000    # 360.0f

    .line 151
    .line 152
    add-float/2addr v0, v1

    .line 153
    :cond_0
    new-instance v1, Lcom/apple/android/music/utils/F$d;

    .line 154
    .line 155
    invoke-direct {v1, v3, p0, v0}, Lcom/apple/android/music/utils/F$d;-><init>(FFF)V

    .line 156
    .line 157
    .line 158
    return-object v1
.end method

.method public static n(I)F
    .locals 4

    .line 1
    int-to-float p0, p0

    .line 2
    const/high16 v0, 0x437f0000    # 255.0f

    .line 3
    .line 4
    div-float/2addr p0, v0

    .line 5
    const v0, 0x3d25aee6    # 0.04045f

    .line 6
    .line 7
    .line 8
    cmpg-float v0, p0, v0

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    const v0, 0x414eb852    # 12.92f

    .line 13
    .line 14
    .line 15
    div-float/2addr p0, v0

    .line 16
    return p0

    .line 17
    :cond_0
    const v0, 0x3d6147ae    # 0.055f

    .line 18
    .line 19
    .line 20
    add-float/2addr p0, v0

    .line 21
    const v0, 0x3f870a3d    # 1.055f

    .line 22
    .line 23
    .line 24
    div-float/2addr p0, v0

    .line 25
    float-to-double v0, p0

    .line 26
    const p0, 0x4019999a    # 2.4f

    .line 27
    .line 28
    .line 29
    float-to-double v2, p0

    .line 30
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    double-to-float p0, v0

    .line 35
    return p0
.end method

.method public static final o(Ljava/lang/String;)I
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-string v0, "#"

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p0, v0, v1}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    :try_start_0
    invoke-static {p0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    return p0

    .line 28
    :catch_0
    :goto_1
    const/4 p0, -0x1

    .line 29
    return p0
.end method
