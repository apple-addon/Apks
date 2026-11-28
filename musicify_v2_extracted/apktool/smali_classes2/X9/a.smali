.class public final LX9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/animation/Interpolator;


# static fields
.field public static final c:[F


# instance fields
.field public final a:[F

.field public final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x61

    .line 2
    .line 3
    new-array v0, v0, [F

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LX9/a;->c:[F

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x0
        0x3a03126f    # 5.0E-4f
        0x3b03126f    # 0.002f
        0x3b83126f    # 0.004f
        0x3be56042    # 0.007f
        0x3c23d70a    # 0.01f
        0x3c621965    # 0.0138f
        0x3ca3d70a    # 0.02f
        0x3cd4fdf4    # 0.026f
        0x3d03126f    # 0.032f
        0x3d1fbe77    # 0.039f
        0x3d449ba6    # 0.048f
        0x3d6d9168    # 0.058f
        0x3d916873    # 0.071f
        0x3db020c5    # 0.086f
        0x3dd0e560    # 0.102f
        0x3df3b646    # 0.119f
        0x3e0a3d71    # 0.135f
        0x3e1cac08    # 0.153f
        0x3e3020c5    # 0.172f
        0x3e46a7f0    # 0.194f
        0x3e5c28f6    # 0.215f
        0x3e6f9db2    # 0.234f
        0x3e839581    # 0.257f
        0x3e8ed917    # 0.279f
        0x3e991687    # 0.299f
        0x3ea3d70a    # 0.32f
        0x3eae147b    # 0.34f
        0x3eb74bc7    # 0.358f
        0x3ebef9db    # 0.373f
        0x3ec72b02    # 0.389f
        0x3eced917    # 0.404f
        0x3ed60419    # 0.418f
        0x3edc28f6    # 0.43f
        0x3ee147ae    # 0.44f
        0x3ee66666    # 0.45f
        0x3eea7efa    # 0.458f
        0x3eee978d    # 0.466f
        0x3ef22d0e    # 0.473f
        0x3ef53f7d    # 0.479f
        0x3ef74bc7    # 0.483f
        0x3ef9999a    # 0.4875f
        0x3efb645a    # 0.491f
        0x3efced91    # 0.494f
        0x3efdf3b6    # 0.496f
        0x3efef9db    # 0.498f
        0x3eff7cee    # 0.499f
        0x3effbe77    # 0.4995f
        0x3f000000    # 0.5f
        0x3f0020c5    # 0.5005f
        0x3f008312    # 0.502f
        0x3f010625    # 0.504f
        0x3f01cac1    # 0.507f
        0x3f028f5c    # 0.51f
        0x3f038866    # 0.5138f
        0x3f051eb8    # 0.52f
        0x3f06a7f0    # 0.526f
        0x3f083127    # 0.532f
        0x3f09fbe7    # 0.539f
        0x3f0c49ba    # 0.548f
        0x3f0ed917    # 0.558f
        0x3f122d0e    # 0.571f
        0x3f160419    # 0.586f
        0x3f1a1cac    # 0.602f
        0x3f1e76c9    # 0.619f
        0x3f228f5c    # 0.635f
        0x3f272b02    # 0.653f
        0x3f2c0831    # 0.672f
        0x3f31a9fc    # 0.694f
        0x3f370a3d    # 0.715f
        0x3f3be76d    # 0.734f
        0x3f41cac1    # 0.757f
        0x3f476c8b    # 0.779f
        0x3f4c8b44    # 0.799f
        0x3f51eb85    # 0.82f
        0x3f570a3d    # 0.84f
        0x3f5ba5e3    # 0.858f
        0x3f5f7cee    # 0.873f
        0x3f639581    # 0.889f
        0x3f676c8b    # 0.904f
        0x3f6b020c    # 0.918f
        0x3f6e147b    # 0.93f
        0x3f70a3d7    # 0.94f
        0x3f733333    # 0.95f
        0x3f753f7d    # 0.958f
        0x3f774bc7    # 0.966f
        0x3f791687    # 0.973f
        0x3f7a9fbe    # 0.979f
        0x3f7ba5e3    # 0.983f
        0x3f7ccccd    # 0.9875f
        0x3f7db22d    # 0.991f
        0x3f7e76c9    # 0.994f
        0x3f7ef9db    # 0.996f
        0x3f7f7cee    # 0.998f
        0x3f7fbe77    # 0.999f
        0x3f7fdf3b    # 0.9995f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, LX9/a;->c:[F

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LX9/a;->a:[F

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    add-int/lit8 v0, v0, -0x1

    .line 10
    .line 11
    int-to-float v0, v0

    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    div-float/2addr v1, v0

    .line 15
    iput v1, p0, LX9/a;->b:F

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final getInterpolation(F)F
    .locals 3

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpl-float v1, p1, v0

    .line 4
    .line 5
    if-ltz v1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    cmpg-float v1, p1, v0

    .line 10
    .line 11
    if-gtz v1, :cond_1

    .line 12
    .line 13
    return v0

    .line 14
    :cond_1
    iget-object v0, p0, LX9/a;->a:[F

    .line 15
    .line 16
    array-length v1, v0

    .line 17
    add-int/lit8 v1, v1, -0x1

    .line 18
    .line 19
    int-to-float v1, v1

    .line 20
    mul-float/2addr v1, p1

    .line 21
    float-to-int v1, v1

    .line 22
    array-length v2, v0

    .line 23
    add-int/lit8 v2, v2, -0x2

    .line 24
    .line 25
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    int-to-float v2, v1

    .line 30
    iget p0, p0, LX9/a;->b:F

    .line 31
    .line 32
    mul-float/2addr v2, p0

    .line 33
    sub-float/2addr p1, v2

    .line 34
    div-float/2addr p1, p0

    .line 35
    aget p0, v0, v1

    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    aget v0, v0, v1

    .line 40
    .line 41
    invoke-static {v0, p0, p1, p0}, LI6/P;->a(FFFF)F

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0
.end method
