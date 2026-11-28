.class public final Lla/q0;
.super LV0/d0;
.source "MusicApp"


# instance fields
.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:Ljava/util/ArrayList;

.field public final synthetic f:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(FFLjava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    iput p1, p0, Lla/q0;->c:F

    .line 2
    .line 3
    iput p2, p0, Lla/q0;->d:F

    .line 4
    .line 5
    iput-object p3, p0, Lla/q0;->e:Ljava/util/ArrayList;

    .line 6
    .line 7
    iput-object p4, p0, Lla/q0;->f:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {p0}, LV0/d0;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final b(J)Landroid/graphics/Shader;
    .locals 9

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v1, p1, v0

    .line 4
    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/high16 v2, 0x3f000000    # 0.5f

    .line 11
    .line 12
    mul-float/2addr v1, v2

    .line 13
    const/high16 v2, 0x40000000    # 2.0f

    .line 14
    .line 15
    div-float/2addr v1, v2

    .line 16
    const-wide v3, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr p1, v3

    .line 22
    long-to-int p1, p1

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iget v5, p0, Lla/q0;->c:F

    .line 28
    .line 29
    mul-float/2addr p2, v5

    .line 30
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    int-to-long v5, v1

    .line 35
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    int-to-long v7, p2

    .line 40
    shl-long v0, v5, v0

    .line 41
    .line 42
    and-long/2addr v3, v7

    .line 43
    or-long/2addr v0, v3

    .line 44
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iget p2, p0, Lla/q0;->d:F

    .line 49
    .line 50
    mul-float/2addr p1, p2

    .line 51
    const/high16 p2, 0x3f800000    # 1.0f

    .line 52
    .line 53
    cmpg-float v3, p1, p2

    .line 54
    .line 55
    if-gez v3, :cond_0

    .line 56
    .line 57
    move p1, p2

    .line 58
    :cond_0
    iget-object v3, p0, Lla/q0;->e:Ljava/util/ArrayList;

    .line 59
    .line 60
    iget-object p0, p0, Lla/q0;->f:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-static {p1, v0, v1, p0, v3}, LQd/b;->e(FJLjava/util/ArrayList;Ljava/util/List;)Landroid/graphics/RadialGradient;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    new-instance p1, Landroid/graphics/Matrix;

    .line 67
    .line 68
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v2, p2}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 75
    .line 76
    .line 77
    return-object p0
.end method
