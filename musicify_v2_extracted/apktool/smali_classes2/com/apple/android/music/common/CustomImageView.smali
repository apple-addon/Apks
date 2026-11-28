.class public Lcom/apple/android/music/common/CustomImageView;
.super Lq/o;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/views/f0$a;
.implements Lcom/apple/android/music/common/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/CustomImageView$c;,
        Lcom/apple/android/music/common/CustomImageView$d;
    }
.end annotation


# instance fields
.field public H:Lcom/apple/android/music/common/views/c0;

.field public L:Leb/a;

.field public M:Lcom/apple/android/music/common/views/e0;

.field public Q:Ljava/util/ArrayList;

.field public T:I

.field public final U:I

.field public V:Z

.field public W:LL8/a;

.field public a0:I

.field public final b0:F

.field public c0:Lcom/apple/android/music/common/views/f0$a;

.field public d:F

.field public d0:Li7/k$a;

.field public e:Landroid/graphics/drawable/Drawable;

.field public e0:Lcom/apple/android/music/common/CustomImageView$a;

.field public f:Z

.field public final g:Z

.field public h:LL8/a;

.field public j:Z

.field public k:Lcom/apple/android/music/common/CustomImageView$c;

.field public final l:Landroid/graphics/PorterDuffColorFilter;

.field public final x:Z

.field public y:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/CustomImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/CustomImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 5

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lq/o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    iput v0, p0, Lcom/apple/android/music/common/CustomImageView;->d:F

    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Lcom/apple/android/music/common/CustomImageView;->g:Z

    const/4 v2, 0x0

    .line 6
    iput-boolean v2, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    .line 7
    iput-boolean v1, p0, Lcom/apple/android/music/common/CustomImageView;->x:Z

    .line 8
    iput-boolean v1, p0, Lcom/apple/android/music/common/CustomImageView;->V:Z

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v3

    sget-object v4, Lcom/apple/android/music/P0;->e:[I

    invoke-virtual {v3, p2, v4, p3, v2}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 10
    invoke-virtual {p2, v2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p3

    iput p3, p0, Lcom/apple/android/music/common/CustomImageView;->d:F

    const/4 p3, 0x5

    .line 11
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/apple/android/music/common/CustomImageView;->x:Z

    const/16 p3, 0x9

    .line 12
    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/apple/android/music/common/CustomImageView;->y:Z

    .line 13
    invoke-virtual {p2, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    const/4 p3, 0x6

    .line 14
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/apple/android/music/common/CustomImageView;->g:Z

    const/4 v0, 0x7

    const/high16 v3, -0x40800000    # -1.0f

    .line 15
    invoke-virtual {p2, v0, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/CustomImageView;->b0:F

    const v0, 0x7f0603ed

    .line 16
    invoke-virtual {p1, v0}, Landroid/content/Context;->getColor(I)I

    move-result p1

    const/16 v0, 0x8

    .line 17
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/common/CustomImageView;->U:I

    .line 18
    new-instance p1, Landroid/graphics/PorterDuffColorFilter;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v3, 0x7f060410

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {p1, v0, v3}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    iput-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->l:Landroid/graphics/PorterDuffColorFilter;

    const/4 p1, 0x4

    .line 19
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/common/CustomImageView;->T:I

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->getImageViewTarget()Lcom/apple/android/music/common/CustomImageView$c;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->k:Lcom/apple/android/music/common/CustomImageView$c;

    const/4 p1, 0x3

    .line 21
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 22
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->k:Lcom/apple/android/music/common/CustomImageView$c;

    .line 23
    iput-boolean v1, p1, Lcom/apple/android/music/common/CustomImageView$c;->k:Z

    .line 24
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const v0, 0x7f06002e

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/common/CustomImageView;->a0:I

    .line 26
    iput-boolean v1, p0, Lcom/apple/android/music/common/CustomImageView;->f:Z

    .line 27
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-nez p1, :cond_1

    if-eqz p3, :cond_1

    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->l()V

    :cond_1
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/common/CustomImageView;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView$d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setTranslationStyleInternal(Lcom/apple/android/music/common/CustomImageView$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setBitmap(Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-super {p0, p1}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/CustomImageView;->g:Z

    .line 9
    .line 10
    if-eqz v0, :cond_5

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->h:LL8/a;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, LL8/a;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-boolean v2, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    .line 23
    .line 24
    invoke-direct {v0, p1, v1, v2}, LL8/a;-><init>(Landroid/graphics/Bitmap;Landroid/content/res/Resources;Z)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->h:LL8/a;

    .line 28
    .line 29
    iget p1, p0, Lcom/apple/android/music/common/CustomImageView;->b0:F

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    cmpl-float v1, p1, v1

    .line 33
    .line 34
    if-lez v1, :cond_4

    .line 35
    .line 36
    iget-boolean v1, v0, LL8/a;->k:Z

    .line 37
    .line 38
    if-nez v1, :cond_4

    .line 39
    .line 40
    iput p1, v0, LL8/a;->j:F

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-boolean v1, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    .line 47
    .line 48
    iget-boolean v2, v0, LL8/a;->k:Z

    .line 49
    .line 50
    if-eq v2, v1, :cond_3

    .line 51
    .line 52
    iput-boolean v1, v0, LL8/a;->k:Z

    .line 53
    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    iget v1, v0, LL8/a;->c:I

    .line 57
    .line 58
    iget v2, v0, LL8/a;->d:I

    .line 59
    .line 60
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    int-to-float v1, v1

    .line 65
    const/high16 v2, 0x40000000    # 2.0f

    .line 66
    .line 67
    div-float/2addr v1, v2

    .line 68
    iput v1, v0, LL8/a;->j:F

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    iget v1, v0, LL8/a;->i:F

    .line 72
    .line 73
    iput v1, v0, LL8/a;->j:F

    .line 74
    .line 75
    :goto_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 76
    .line 77
    .line 78
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->h:LL8/a;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, p1}, LL8/a;->a(Landroid/graphics/Bitmap;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->h:LL8/a;

    .line 87
    .line 88
    iget v0, p0, Lcom/apple/android/music/common/CustomImageView;->U:I

    .line 89
    .line 90
    iget-object p1, p1, LL8/a;->h:Landroid/graphics/Paint;

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->h:LL8/a;

    .line 96
    .line 97
    invoke-super {p0, p1}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_5
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 102
    .line 103
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-direct {v0, v1, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 108
    .line 109
    .line 110
    invoke-super {p0, v0}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method private setTranslationStyleInternal(Lcom/apple/android/music/common/CustomImageView$d;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/CustomImageView$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    int-to-float p1, p1

    .line 18
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->c0:Lcom/apple/android/music/common/views/f0$a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/common/views/f0$a;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final d(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->c0:Lcom/apple/android/music/common/views/f0$a;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lcom/apple/android/music/common/views/f0$a;->d(Landroid/graphics/Bitmap;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 1

    .line 1
    invoke-super {p0}, Lq/o;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/apple/android/music/common/CustomImageView;->y:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->l:Landroid/graphics/PorterDuffColorFilter;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/CustomImageView;->T:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/common/CustomImageView;->V:Z

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Lcom/apple/android/music/common/CustomImageView;->T:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_4

    .line 20
    .line 21
    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 22
    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-boolean v1, p0, Lcom/apple/android/music/common/CustomImageView;->g:Z

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->W:LL8/a;

    .line 36
    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    new-instance v1, LL8/a;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-boolean v3, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    .line 46
    .line 47
    invoke-direct {v1, v0, v2, v3}, LL8/a;-><init>(Landroid/graphics/Bitmap;Landroid/content/res/Resources;Z)V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->W:LL8/a;

    .line 51
    .line 52
    iget v0, p0, Lcom/apple/android/music/common/CustomImageView;->b0:F

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    cmpl-float v2, v0, v2

    .line 56
    .line 57
    if-lez v2, :cond_1

    .line 58
    .line 59
    iget-boolean v2, v1, LL8/a;->k:Z

    .line 60
    .line 61
    if-nez v2, :cond_1

    .line 62
    .line 63
    iput v0, v1, LL8/a;->j:F

    .line 64
    .line 65
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-virtual {v1, v0}, LL8/a;->a(Landroid/graphics/Bitmap;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->W:LL8/a;

    .line 73
    .line 74
    iget v1, p0, Lcom/apple/android/music/common/CustomImageView;->U:I

    .line 75
    .line 76
    iget-object v0, v0, LL8/a;->h:Landroid/graphics/Paint;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->W:LL8/a;

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Lq/o;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 88
    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-direct {v1, v2, v0}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v1}, Lq/o;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    invoke-virtual {p0, v0}, Lq/o;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 101
    .line 102
    .line 103
    :goto_1
    const/4 v0, 0x0

    .line 104
    iput-boolean v0, p0, Lcom/apple/android/music/common/CustomImageView;->V:Z

    .line 105
    .line 106
    :cond_4
    return-void
.end method

.method public final f(Lad/h;Lj7/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Li7/e$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->k:Lcom/apple/android/music/common/CustomImageView$c;

    .line 4
    .line 5
    invoke-direct {v0, p3, p0, v1}, Li7/e$c;-><init>(Ljava/lang/String;Landroid/view/View;Lbd/i;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Li7/e$c;->d:Lad/h;

    .line 9
    .line 10
    iput-object p2, v0, Li7/e$c;->e:Lj7/a;

    .line 11
    .line 12
    iput-object p4, v0, Li7/e$c;->j:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Li7/e;->f(Li7/e$c;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final varargs g(Lad/h;[Ljava/lang/String;)V
    .locals 4

    .line 1
    if-eqz p2, :cond_4

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    array-length v3, p2

    .line 11
    if-ge v1, v3, :cond_2

    .line 12
    .line 13
    aget-object v3, p2, v1

    .line 14
    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->l()V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    if-ge v2, v1, :cond_3

    .line 27
    .line 28
    aget-object p2, p2, v0

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0, p1, v0, p2}, Lcom/apple/android/music/common/CustomImageView;->h(Lad/h;Lj7/a;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_3
    new-instance v0, Lcom/apple/android/music/common/H;

    .line 36
    .line 37
    invoke-direct {v0, p0, p1, p2}, Lcom/apple/android/music/common/H;-><init>(Lcom/apple/android/music/common/CustomImageView;Lad/h;[Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0, v0}, Li7/e;->d(Landroid/view/View;Lbd/h;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->e()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public getBackgroundColor()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/CustomImageView;->a0:I

    .line 2
    .line 3
    return p0
.end method

.method public getFourUpLayer()Lcom/apple/android/music/common/views/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->H:Lcom/apple/android/music/common/views/c0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/common/views/c0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/views/c0;-><init>(Lcom/apple/android/music/common/CustomImageView;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->H:Lcom/apple/android/music/common/views/c0;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->H:Lcom/apple/android/music/common/views/c0;

    .line 13
    .line 14
    return-object p0
.end method

.method public getImageViewTarget()Lcom/apple/android/music/common/CustomImageView$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->k:Lcom/apple/android/music/common/CustomImageView$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/common/CustomImageView$c;

    .line 6
    .line 7
    invoke-direct {v0, p0, p0}, Lcom/apple/android/music/common/CustomImageView$c;-><init>(Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->k:Lcom/apple/android/music/common/CustomImageView$c;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->k:Lcom/apple/android/music/common/CustomImageView$c;

    .line 13
    .line 14
    return-object p0
.end method

.method public getRadius()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->h:LL8/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget p0, p0, LL8/a;->j:F

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public getRoundedCornerRadius()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/CustomImageView;->b0:F

    .line 2
    .line 3
    return p0
.end method

.method public final h(Lad/h;Lj7/a;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Li7/e$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->k:Lcom/apple/android/music/common/CustomImageView$c;

    .line 4
    .line 5
    invoke-direct {v0, p3, p0, v1}, Li7/e$c;-><init>(Ljava/lang/String;Landroid/view/View;Lbd/i;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Li7/e$c;->d:Lad/h;

    .line 9
    .line 10
    iput-object p2, v0, Li7/e$c;->e:Lj7/a;

    .line 11
    .line 12
    invoke-static {v0}, Li7/e;->f(Li7/e$c;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final k()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/bumptech/glide/c;->d(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->getImageViewTarget()Lcom/apple/android/music/common/CustomImageView$c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/l;->n(Lbd/i;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->getFourUpLayer()Lcom/apple/android/music/common/views/f0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/common/views/c0;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/c0;->e()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->M:Lcom/apple/android/music/common/views/e0;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->M:Lcom/apple/android/music/common/views/e0;

    .line 42
    .line 43
    :cond_0
    invoke-static {p0}, Li7/k;->a(Landroid/view/View;)Li7/k$a;

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->d0:Li7/k$a;

    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final l()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/CustomImageView;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const v0, 0x7f080372

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const v0, 0x7f080373

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->e:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    instance-of v1, v0, Landroid/graphics/drawable/GradientDrawable;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    check-cast v0, Landroid/graphics/drawable/GradientDrawable;

    .line 35
    .line 36
    iget v1, p0, Lcom/apple/android/music/common/CustomImageView;->a0:I

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    iget v2, p0, Lcom/apple/android/music/common/CustomImageView;->b0:F

    .line 43
    .line 44
    cmpl-float v1, v2, v1

    .line 45
    .line 46
    if-lez v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->e:Landroid/graphics/drawable/Drawable;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->d0:Li7/k$a;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    const v0, 0x7f0a0b5b

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Li7/k;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    check-cast v0, Li7/k;

    .line 20
    .line 21
    iget-object v1, v0, Li7/k;->b:Li7/k$a;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->d0:Li7/k$a;

    .line 27
    .line 28
    iput-object v1, v0, Li7/k;->b:Li7/k$a;

    .line 29
    .line 30
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->d0:Li7/k$a;

    .line 32
    .line 33
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 34
    .line 35
    if-nez v0, :cond_3

    .line 36
    .line 37
    new-instance v0, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 43
    .line 44
    :cond_3
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->getImageViewTarget()Lcom/apple/android/music/common/CustomImageView$c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, v0, Lbd/k;->d:Lbd/j;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v1, Lbd/j;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Lbd/j;-><init>(Lcom/apple/android/music/common/CustomImageView$c;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lbd/k;->d:Lbd/j;

    .line 19
    .line 20
    invoke-virtual {v0}, Lbd/k;->c()V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-static {p0}, Li7/k;->a(Landroid/view/View;)Li7/k$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    check-cast v1, Li7/e$b;

    .line 31
    .line 32
    iget-boolean v1, v1, Li7/e$b;->a:Z

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->d0:Li7/k$a;

    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 59
    .line 60
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->H:Lcom/apple/android/music/common/views/c0;

    .line 61
    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/c0;->e()V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->H:Lcom/apple/android/music/common/views/c0;

    .line 68
    .line 69
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->L:Leb/a;

    .line 70
    .line 71
    if-eqz v0, :cond_5

    .line 72
    .line 73
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->L:Leb/a;

    .line 74
    .line 75
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->M:Lcom/apple/android/music/common/views/e0;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->M:Lcom/apple/android/music/common/views/e0;

    .line 80
    .line 81
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 82
    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 86
    .line 87
    .line 88
    :cond_7
    iput-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->c0:Lcom/apple/android/music/common/views/f0$a;

    .line 89
    .line 90
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/apple/android/music/common/views/f0;

    .line 44
    .line 45
    invoke-interface {v0}, Lcom/apple/android/music/common/views/f0;->c()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-interface {v0, p1}, Lcom/apple/android/music/common/views/f0;->a(Landroid/graphics/Canvas;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    :goto_1
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lcom/apple/android/music/common/views/f0;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result p4

    .line 30
    invoke-interface {p2, p3, p4}, Lcom/apple/android/music/common/views/f0;->d(II)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/CustomImageView;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget v0, p0, Lcom/apple/android/music/common/CustomImageView;->d:F

    .line 10
    .line 11
    invoke-static {v0, p1, p2}, LW7/e;->a(FII)Landroid/util/Pair;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p2, Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Ljava/lang/Integer;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-super {p0, p2, p1}, Landroid/view/View;->onMeasure(II)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public setAspectRatio(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 3
    .line 4
    if-lez v0, :cond_1

    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/common/CustomImageView;->d:F

    .line 7
    .line 8
    cmpl-float v1, p1, v0

    .line 9
    .line 10
    if-gtz v1, :cond_0

    .line 11
    .line 12
    cmpg-float v0, p1, v0

    .line 13
    .line 14
    if-gez v0, :cond_1

    .line 15
    .line 16
    :cond_0
    iput p1, p0, Lcom/apple/android/music/common/CustomImageView;->d:F

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1}, Landroid/view/View;->setBottom(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public setBackgroundColor(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/apple/android/music/common/CustomImageView;->a0:I

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->e:Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->l()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->L:Leb/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Leb/a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/views/H;-><init>(Lcom/apple/android/music/common/views/f0$a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->L:Leb/a;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->L:Leb/a;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-virtual {v0, v2, p0, v1, p1}, Leb/a;->e(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public setCircularImage(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/common/CustomImageView;->d:F

    .line 4
    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpl-float p1, p1, v0

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->e:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->l()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    iput-boolean p1, p0, Lcom/apple/android/music/common/CustomImageView;->j:Z

    .line 24
    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public setDefaultBackgroundVisible(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/CustomImageView;->f:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->e:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    if-eq v0, p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->l()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->e:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    if-ne v0, p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public setExtraImageLoadCallback(Lcom/apple/android/music/common/views/f0$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->c0:Lcom/apple/android/music/common/views/f0$a;

    .line 2
    .line 3
    return-void
.end method

.method public setGradientMask(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->M:Lcom/apple/android/music/common/views/e0;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/apple/android/music/common/views/e0;

    .line 8
    .line 9
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/views/H;-><init>(Lcom/apple/android/music/common/views/f0$a;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->M:Lcom/apple/android/music/common/views/e0;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const v1, 0x7f070065

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p1, Lcom/apple/android/music/common/views/e0;->f:I

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->Q:Ljava/util/ArrayList;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->M:Lcom/apple/android/music/common/views/e0;

    .line 41
    .line 42
    invoke-virtual {p1, v0, p0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-super {p0, p1}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setPlaceholderId(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/CustomImageView;->T:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/common/CustomImageView;->T:I

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/common/CustomImageView;->V:Z

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setSmallBadgeSize(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->L:Leb/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Leb/a;->h:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const v0, 0x7f0705b4

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, p0, Leb/a;->d:I

    .line 19
    .line 20
    iget-object p1, p0, Leb/a;->h:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const v0, 0x7f0705b5

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, Leb/a;->f:I

    .line 34
    .line 35
    iget-object p1, p0, Leb/a;->h:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const v0, 0x7f0705a8

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iget v0, p0, Leb/a;->d:I

    .line 49
    .line 50
    add-int/2addr p1, v0

    .line 51
    iput p1, p0, Leb/a;->e:I

    .line 52
    .line 53
    iget-object p1, p0, Leb/a;->i:Lcom/apple/android/music/model/CollectionItemView;

    .line 54
    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Leb/a;->f(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method

.method public setSuppressClickState(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/CustomImageView;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public setTranslationStyle(Lcom/apple/android/music/common/CustomImageView$d;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setTranslationStyleInternal(Lcom/apple/android/music/common/CustomImageView$d;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 39
    .line 40
    :cond_3
    new-instance v0, Lcom/apple/android/music/common/CustomImageView$a;

    .line 41
    .line 42
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/CustomImageView$a;-><init>(Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView$d;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->e0:Lcom/apple/android/music/common/CustomImageView$a;

    .line 52
    .line 53
    invoke-virtual {p1, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
