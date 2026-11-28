.class public LJ8/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(I)Z
    .locals 6

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    mul-int v0, v0, v1

    .line 10
    .line 11
    int-to-double v0, v0

    .line 12
    const-wide v2, 0x3fced916872b020cL    # 0.241

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    mul-double v0, v0, v2

    .line 18
    .line 19
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    mul-int v2, v2, v3

    .line 28
    .line 29
    int-to-double v2, v2

    .line 30
    const-wide v4, 0x3fe61cac083126e9L    # 0.691

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    mul-double v2, v2, v4

    .line 36
    .line 37
    add-double/2addr v0, v2

    .line 38
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    mul-int v2, v2, p0

    .line 47
    .line 48
    int-to-double v2, v2

    .line 49
    const-wide v4, 0x3fb16872b020c49cL    # 0.068

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    mul-double v2, v2, v4

    .line 55
    .line 56
    add-double/2addr v0, v2

    .line 57
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    const-wide v2, 0x4060400000000000L    # 130.0

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    cmpl-double p0, v0, v2

    .line 67
    .line 68
    if-lez p0, :cond_0

    .line 69
    .line 70
    const/4 p0, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    const/4 p0, 0x0

    .line 73
    :goto_0
    return p0
.end method
