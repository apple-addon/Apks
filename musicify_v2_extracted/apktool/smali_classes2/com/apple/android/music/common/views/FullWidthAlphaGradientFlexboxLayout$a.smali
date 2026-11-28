.class public final Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Landroid/graphics/Rect;

.field public final f:Landroid/graphics/Paint;

.field public g:[I

.field public h:[F

.field public i:F

.field public j:Z

.field public final synthetic k:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->k:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a:I

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->c:I

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->d:I

    .line 13
    .line 14
    new-instance p1, Landroid/graphics/Rect;

    .line 15
    .line 16
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->e:Landroid/graphics/Rect;

    .line 20
    .line 21
    new-instance p1, Landroid/graphics/Paint;

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 25
    .line 26
    .line 27
    new-instance p3, Landroid/graphics/PorterDuffXfermode;

    .line 28
    .line 29
    sget-object p4, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    .line 30
    .line 31
    invoke-direct {p3, p4}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->f:Landroid/graphics/Paint;

    .line 38
    .line 39
    sget-object p1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->W:[I

    .line 40
    .line 41
    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->g:[I

    .line 42
    .line 43
    iput-boolean p2, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->j:Z

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/high16 p1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    iput p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->i:F

    .line 8
    .line 9
    return-void
.end method

.method public final b([I[FLjava/lang/Float;)V
    .locals 2

    .line 1
    const-string v0, "colors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x2

    .line 8
    if-lt v0, v1, :cond_3

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    array-length v0, p1

    .line 13
    array-length v1, p2

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string p1, "color and position arrays must be of equal length"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->g:[I

    .line 26
    .line 27
    iput-object p2, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->h:[F

    .line 28
    .line 29
    if-eqz p3, :cond_2

    .line 30
    .line 31
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iput p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->i:F

    .line 36
    .line 37
    :cond_2
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->j:Z

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->k:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    const-string p1, "needs >= 2 number of colors"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0
.end method
