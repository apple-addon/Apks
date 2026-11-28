.class public final Lcom/apple/android/music/player/g1$c;
.super Landroid/graphics/drawable/ShapeDrawable$ShaderFactory;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/g1;->a(Landroid/view/TextureView;Landroid/view/View;Landroid/view/View;Landroid/graphics/Bitmap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:[I

.field public final b:[F


# direct methods
.method public constructor <init>(I)V
    .locals 6

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/ShapeDrawable$ShaderFactory;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    new-array v1, v0, [I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput v2, v1, v2

    .line 9
    .line 10
    const/high16 v3, 0x434c0000    # 204.0f

    .line 11
    .line 12
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-static {p1, v3}, Ln2/a;->i(II)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x1

    .line 21
    aput v3, v1, v4

    .line 22
    .line 23
    const v3, 0x43724000    # 242.25f

    .line 24
    .line 25
    .line 26
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-static {p1, v3}, Ln2/a;->i(II)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v5, 0x2

    .line 35
    aput v3, v1, v5

    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    aput p1, v1, v3

    .line 39
    .line 40
    iput-object v1, p0, Lcom/apple/android/music/player/g1$c;->a:[I

    .line 41
    .line 42
    new-array p1, v0, [F

    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    aput v0, p1, v2

    .line 46
    .line 47
    const v0, 0x3f333333    # 0.7f

    .line 48
    .line 49
    .line 50
    aput v0, p1, v4

    .line 51
    .line 52
    const v0, 0x3f666666    # 0.9f

    .line 53
    .line 54
    .line 55
    aput v0, p1, v5

    .line 56
    .line 57
    const/high16 v0, 0x3f800000    # 1.0f

    .line 58
    .line 59
    aput v0, p1, v3

    .line 60
    .line 61
    iput-object p1, p0, Lcom/apple/android/music/player/g1$c;->b:[F

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final resize(II)Landroid/graphics/Shader;
    .locals 8

    .line 1
    new-instance v0, Landroid/graphics/LinearGradient;

    .line 2
    .line 3
    int-to-float p1, p2

    .line 4
    const p2, 0x3ecccccd    # 0.4f

    .line 5
    .line 6
    .line 7
    mul-float v4, p1, p2

    .line 8
    .line 9
    iget-object v6, p0, Lcom/apple/android/music/player/g1$c;->b:[F

    .line 10
    .line 11
    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    iget-object v5, p0, Lcom/apple/android/music/player/g1$c;->a:[I

    .line 17
    .line 18
    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method
